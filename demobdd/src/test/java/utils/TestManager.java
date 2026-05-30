package utils;

import java.util.*;

public class TestManager {

    public static ThreadLocal<Map<String, Object>> testData = ThreadLocal.withInitial(HashMap::new);

    public static void setData(String key, Object value){
            testData.get().put(key, value);
    }

    public static Object getData(String key){
       return testData.get().get(key);
    }

    public static void clearThread(){
            testData.remove();
    }

}
