package salamatov.springboot_lr6.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import salamatov.springboot_lr6.entity.Discipline;
import salamatov.springboot_lr6.service.DisciplineService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class DisciplineController {

    @Autowired
    private DisciplineService disciplineService;

    @GetMapping("/disciplines")
    public ResponseEntity<List<Discipline>> allDisciplines() {
        List<Discipline> allDisciplines = disciplineService.getAllDisciplines();
        return ResponseEntity.ok(allDisciplines);
    }

    @GetMapping("/disciplines/{id}")
    public ResponseEntity<Discipline> getDiscipline(@PathVariable("id") int id) {
        Discipline discipline = disciplineService.getDiscipline(id);
        if (discipline == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(discipline);
    }

    @PostMapping("/disciplines")
    public ResponseEntity<Discipline> saveDiscipline(@RequestBody Discipline discipline) {
        if (discipline.getId() != 0) {
            return ResponseEntity.badRequest().build();
        }
        Discipline savedDiscipline = disciplineService.saveDiscipline(discipline);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDiscipline);
    }

    @PutMapping("/disciplines")
    public ResponseEntity<Discipline> updateDiscipline(@RequestBody Discipline discipline) {
        if (disciplineService.getDiscipline(discipline.getId()) == null) {
            return ResponseEntity.notFound().build();
        }
        Discipline updatedDiscipline = disciplineService.saveDiscipline(discipline);
        return ResponseEntity.ok(updatedDiscipline);
    }

    @DeleteMapping("/disciplines/{id}")
    public ResponseEntity<Void> deleteDiscipline(@PathVariable("id") int id) {
        if (disciplineService.getDiscipline(id) == null) {
            return ResponseEntity.notFound().build();
        }
        disciplineService.deleteDiscipline(id);
        return ResponseEntity.noContent().build();
    }
}
