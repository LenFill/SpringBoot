package salamatov.springboot_lr5.service;

import org.springframework.stereotype.Service;
import salamatov.springboot_lr5.model.Positions;
import java.time.Year;

@Service
public class AnnualBonusServiceImpl implements AnnualBonusService {

    @Override
    public double calculate(Positions positions, double salary, double bonus, int workDays) {
        int daysInYear = Year.now().length();
        return salary * bonus * daysInYear * positions.getPositionCoefficient() / workDays;
    }
    @Override
    public double calculateQuarterly(Positions position, double salary, double bonus, int workDays) {
        if (!position.isManager()) {
            return 0;
        }
        return calculate(position, salary, bonus, workDays) / 4;
    }
}
