package salamatov.springboot_lr1.hello;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

import java.util.HashMap;

@RestController
public class HelloController {
    private ArrayList<String> arrayList;
    private HashMap<Integer, String> hashMap;
    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name",
                                    defaultValue = "World") String name){
        return String.format("Hello %s!", name);
    }
    @GetMapping("/update-array")
    public String updateArrayList(@RequestParam("s") String s){

        if(arrayList == null){
            arrayList = new ArrayList<>();
        }
        arrayList.add(s);
        return "Added: " + s;
    }
    @GetMapping("/show-array")
    public ArrayList<String> showArrayList(){
        if (arrayList == null){
            return new  ArrayList<>();
        }
        return  arrayList;
    }
    @GetMapping("/update-map")
    public String updateHashMap(@RequestParam("s") String s){
        if(hashMap == null){
            hashMap = new HashMap<>();
        }
        hashMap.put(hashMap.size()+1, s);
        return  "Added: " + s;
    }
    @GetMapping("/show-map")
    public HashMap<Integer, String> showHashMap(){
        if(hashMap == null){
            return new HashMap<>();
        }
        return hashMap;
    }
    @GetMapping("/show-all-lenght")
    public String showAllLength(){
        int arraySize = 0;
        int mapSize = 0;

        if(arrayList != null){
            arraySize = arrayList.size();
        }

        if(hashMap != null){
            mapSize = hashMap.size();
        }
        return "ArrayList: " + arraySize + " HashMap: " + mapSize;
    }

}
