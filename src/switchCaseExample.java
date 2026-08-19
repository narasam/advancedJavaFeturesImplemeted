public class switchCaseExample {

    public static void main(String args[]) {

        String day = "Saturday";

        switch (day)
        {
            case "Sunday", "Saturday" -> System.out.println("6am");

            case "Monday" -> System.out.println("8am");

            default -> System.out.println("4am");
        }


        String result = "";

        switch (day)
        {
            case "Sunday", "Saturday" -> result = "6am";
            case "Monday" -> result = "8am";
            default -> result = "4am";
        }

        System.out.println(result);

        result = switch (day)
        {
            case "Sunday", "Saturday" ->  "6am";
            case "Monday" -> "8am";
            default -> "4am";
        };
        System.out.println(result);


        result = switch (day)
        {
            case "Sunday", "Saturday": yield  "6am";
            case "Monday": yield "8am";
            default : yield "4am";
        };
        System.out.println(result);
    }

}
