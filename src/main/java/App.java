import com.google.gson.Gson;
import model.Pessoa;

import java.time.LocalDate;


public class App {

    public static void main(String[] args) {
        Gson gson = new Gson();
        Pessoa pessoa = new Pessoa("111.111.111-01", "João",
                20);
        System.out.println(gson.toJson(pessoa));
    }

}
