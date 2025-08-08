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
    }
}