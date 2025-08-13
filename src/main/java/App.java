import com.google.gson.Gson;
import model.Pessoa;

public class App {

    public static void main(String[] args) {
        Gson gson = new Gson();
        Pessoa pessoa = new Pessoa("111.111.111-01", "João",
                20);
        Pessoa pessoa1 = new Pessoa();
        String json = gson.toJson(pessoa);

        Pessoa pessoa2 = gson.fromJson(json, Pessoa.class);

        System.out.println(pessoa.equals(pessoa2));

        pessoa2.setCpf("222.222.222-02");
        System.out.println(pessoa2.getCpf());


    }

}
