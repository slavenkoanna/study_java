import java.util.Scanner;

public class Product {
    private String productName;
    private int productCost;
    private String productEntered;
    private String[] productArray;


    public Product() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите название продукта и его стоимость. Пример: Хлеб = 40; Молоко = 60; Торт = 1000; Кофе растворимый = 879; Масло = 150");
        productEntered = scanner.nextLine();
        String delimiter = "; ";
        productArray = productEntered.split(delimiter);

        for(int i = 0; i < productArray.length; i++){
            String[] parts = productArray[i].split(" = ");

            if (parts.length == 2) {
                String firstPart = parts[0];
                String secondPart = parts[1];
                try {
                    if (firstPart.isBlank() || firstPart.isEmpty()) {
                        System.out.println("Не введено наименование товара!" + firstPart);
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Ошибка!");
                }

                try {
                    int number = Integer.parseInt(secondPart);
                    if (number < 0) {
                        System.out.println("Стоимость товара не может быть отрицательной!" + number);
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
        for(int i =0; i<productArray.length;i++){
            str = str + productArray[i] + ";";
        };
        return str;
    }

    public String getProductArray(){
        String str="";
        for(int i =0; i<productArray.length;i++){
            str = str + productArray[i] + ";";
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
