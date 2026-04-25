import com.mycompany.aula10.Animais.Animal;
import com.mycompany.aula10.escola.Aluno;
import com.mycompany.aula10.escola.Professor;
import com.mycompany.aula10.meuPacote.Saudacoes;




import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Pessoa> pessoas = new ArrayList<>();

        Pessoa p1 = new Pessoa("Matheus", 22);
        Pessoa p2 = new Pessoa("Tiago", 22);
        Pessoa p3 = new Pessoa("Christian", 22);
        Pessoa p4 = new Pessoa("Rafa", 22);

        pessoas.add(p1);
        pessoas.add(p2);
        pessoas.add(p3);
        pessoas.add(p4);


        System.out.println(pessoas.contains(new Pessoa("Matheus", 22)));

        if (p1.equals(p2)) {
            System.out.println("a");
        }

        //--HASHSET
        Set<Pessoa> setPessoas = new HashSet<>();
        setPessoas.add(p1);
        setPessoas.add(p2);
        setPessoas.add(p3);
        setPessoas.add(p4);



        //-- HASMAP
        Map<String, Pessoa> mapPessoas = new HashMap<>();
        mapPessoas.put("$" + p1.getNome(), p1);
        mapPessoas.put("$" +p2.getNome(), p2);
        mapPessoas.put("$" +p3.getNome(), p3);
        mapPessoas.put("$" +p4.getNome(), p4);

        System.out.println(mapPessoas);
        System.out.println(mapPessoas.get("$Matheus"));

        Saudacoes s = new Saudacoes();




        Animal a = new Animal();
        a.especie = "Cobra";
        //a.id = 9123;
        //a.peso = 12;
        //a.patas = 0;


        Professor pr = new Professor("Ludovica");
            Aluno aa = new Aluno("João");



    }
}