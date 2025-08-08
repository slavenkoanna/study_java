import java.util.LinkedList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class App {
    public static void main(String[] args) {

        Person person = new Person();

        Product product = new Product();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите продукты, которые покупает клиент. Для завершения программы введите END. Пример: Павел Андреевич - Хлеб");
        String delimiter = " - "; //разделитель для покупок
        int rest = 0; // остаток на счету (в кошельке) покупателя
        String customersCount = ""; //собираем в одну строку всех покупателей, совершающих покупки, для дальнейшего подсчета
        LinkedList<String> result = new LinkedList<>();
        int res=-1;
        String resultStr = "";

        while(scanner.hasNext()) {
            String productBuy = ""; // какой продукт был куплен
            int productCost = 0; // стоимость купленного продукта
            String customer = ""; // кто совершил покупку
            String lineEntered = scanner.nextLine();
            if(lineEntered.equals("END")){
                break;
            }else{
                String[] saleEntered = lineEntered.split(delimiter);
                String personEntered = person.getPersonArray();
                String[] personEnteredArray = personEntered.split(";");
                res = res +1;
                for(int i=0; i< personEnteredArray.length;i++){
                    String[] personArrayForPrepare = personEnteredArray[i].split(" = ");
                    for(int j=0; j<personArrayForPrepare.length-1; j++){
                        if(saleEntered[0].trim().toLowerCase().replaceAll(" ","").hashCode() == person.hashCode(personArrayForPrepare[j].trim().toLowerCase().replaceAll(" ",""))){
                            customer = personArrayForPrepare[j];
                            int occurrences = countOccurrences(customersCount, customer);
                            if(occurrences == 0){
                                rest = Integer.parseInt(personArrayForPrepare[j+1]);
                                resultStr = resultStr + personArrayForPrepare[j].trim() + " - ";
                            }else{
                                // rest = rest;
                                resultStr = resultStr + "";
                            }
                            customersCount = customersCount + customer  + ";";
                            //customersCount = customersCount + customer  + "/" + rest + ";";
                            res = res +1;
                            //System.out.println("Пользователь введен " + occurrences + " раз" + " rest = " + rest + " customersCount = " + customersCount);
                            break;
                        }
                    }
                }//end for person

                String productEntered = product.getProductArray();
                String[] productEnteredArray = productEntered.split(";");
                for(int i=0; i< productEnteredArray.length;i++){
                    String[] productArrayForPrepare = productEnteredArray[i].split(" = ");
                    for(int j=0; j<productArrayForPrepare.length-1; j++){
                        if(saleEntered[1].trim().toLowerCase().replaceAll(" ","").hashCode() == product.hashCode(productArrayForPrepare[j].trim().toLowerCase().replaceAll(" ",""))){
                            productBuy = productArrayForPrepare[j];
                            productCost = Integer.parseInt(productArrayForPrepare[j+1]);
                            rest = rest - productCost;
                            // resultStr = rest>0 ? resultStr + productArrayForPrepare[j].trim() + ", " : resultStr + "";
                            break;
                        }
                    }
                }//end for product


                String resStr = "";
                if(productBuy.isBlank()){
                    System.out.println("Невозможно идентифицировать покупку");
                }else if(customer.isBlank()){
                    System.out.println("Невозможно идентифицировать покупателя");
                }else if(customer.length()<3){
                    System.out.println("Имя покупателя меньше 3 символов");
                }
                else if(rest >= 0){
                    System.out.println(customer + " " + getEnding(customer) + " " + productBuy + " стоимостью " + productCost + " рублей. В кошельке осталось " + rest + " рублей");
                    resultStr = resultStr + productBuy + ", ";
                    resStr = customer + " - " + productBuy;
                    result.add(resStr);
                }else{
                    int customerNeed = 0-rest;
                    System.out.println("Покупатель " + customer + " не может позволить себе " + productBuy.toLowerCase() + ". Стоимость товара составляет " + productCost + ", что на " + customerNeed + " рублей превывышает оставшуюся в кошельке сумму.");
                    resultStr =   customer + " - Ничего не куплено";
                    resStr = customer + " - " + " Ничего не куплено";
                    result.add(resStr);
                }
                //  resStr = resStr + customer + " - " + productBuy;
                //result.add(resStr);
            }
        }

        System.out.println("result = " + result);
        //  System.out.println("resultStr:" + resultStr);
        System.out.println("Работа программы завершена");
    }

    //подсчет количества вхождений подстроки в строку
    public static int countOccurrences(String text, String subString) {
        int count = 0;
        int fromIndex = 0;
        while ((fromIndex = text.indexOf(subString, fromIndex)) != -1) {
            count++;
            fromIndex += subString.length();
        }
        return count;
    }

    public static String getEnding(String customer){
        String ends = "";
        if(customer.endsWith("а") || customer.endsWith("А")){
            ends = "купила";
        }else{
            ends = "купил";
        }
        return ends;
    }



}