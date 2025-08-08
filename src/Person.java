import java.util.*;

public class Person {

    private String personName;
    private int personMoneyCount;
    //private Product personBasket;
    private Map<String, String> personList = new HashMap<>();
    private String personEntered;
    private String[] personArray;

    public Person() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите покупателя и количество его денег. Пример: Павел Андреевич = 10000; Анна Петровна = 2000; Борис = 10");
        personEntered = scanner.nextLine();

        String delimiter = "; ";
        //System.out.println("!!!" + personEntered.split(delimiter).toString());
        personArray = personEntered.split(delimiter);

        for(int i = 0; i < personArray.length; i++){
            String[] parts = personArray[i].split(" = ");

            if (parts.length == 2) {
                String firstPart = parts[0];
                String secondPart = parts[1];
                try {
                    if (firstPart.length() < 3) {
                        System.out.println("Имя не может быть меньше трех символов!" + firstPart);
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Ошибка!");
                }

                try {
                    if (firstPart.isBlank() || firstPart.isEmpty()) {
                        System.out.println("Не введено имя покупателя!" + firstPart);
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Ошибка!");
                }

                try {
                    int number = Integer.parseInt(secondPart);
                    if (number < 0) {
                        System.out.println("Деньги не могут быть отрицательными!" + number);
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Ведено не число!");
                }

            } else {
                System.err.println("Строка не содержит разделитель или содержит более одного разделителя.");
            }
        }

    }

    public String toString() {
        String str="";
        for(int i =0; i<personArray.length;i++){
            str = str + personArray[i] + ";";
        };
        return str;
    }

    public String getPersonArray(){
        String str="";
        for(int i =0; i<personArray.length;i++){
            str = str + personArray[i] + ";";
        };
        return str;
    }

    public static int hashCode(String o) {
        return o != null ? o.hashCode() : 0;
    }

    public static boolean equals(String a, String b) {
        return (a == b) || (a != null && a.equals(b));
    }
}
