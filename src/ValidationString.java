public class ValidationTest() {

public void validateInputString() {

    String input = "()[]{}";
    Hashmap<Integer, String> inputMap = new HashMap<>();

    for(i =0; i<= input.lenth();i++) {

        if (input[i].equals("(")) {
            inputMap.put(i, "(");
        }
        else if(input[i].equals("{")) {
            inputMap.put(i, "{");
        }
        else if(input[i].equals("[")) {
            inputMap.put(i, "[");
        }

        if((input[i].equals(")") || input[i].equals("}") || input[i].equals("]")) && inputMap.equals(i)) {
            inputMap.contains(input[i]);
        }

    }
}

}