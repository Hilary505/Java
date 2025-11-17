import java.util.List;
import java.util.ArrayList;

public class ListSearchIndex {
    public static Integer findLastIndex(List<Integer> list, Integer value) {
        if (list == null){
            return null;
        }
        for(int i = list.size()-1; i >= 0; i--){
            if(list.get(i).equals(value)){
                return i;
            }
        }
        return null;
    }
    public static Integer findFirstIndex(List<Integer> list, Integer value) {
        if (list == null){
            return null;
        }
        for(int i = 0; i < list.size(); i++){
            if(list.get(i).equals(value)){
                return i;
            }
        }
        return null;
    }
    public static List<Integer> findAllIndexes(List<Integer> list, Integer value) {
        List<Integer> result = new ArrayList<>();
        if (list == null){
            return result;
        }
        for(int i = 0; i < list.size(); i++){
            if(list.get(i).equals(value)){
                result.add(i);
            }
        }
        return result;
    }
}