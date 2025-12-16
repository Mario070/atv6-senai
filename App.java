import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
public class App {
    
 static ArrayList<Presente> presentes = new ArrayList<>();

 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     cadastrarPresentes();

     System.out.print("Informe a idade da criança: ");
     int idade = sc.nextInt();
     sc.nextLine();

     System.out.print("Informe o sexo da criança (M/F): ");
     String sexo = sc.nextLine().toUpperCase();

     sortearPresente(idade, sexo);

     sc.close();
 }

 static void cadastrarPresentes() {
     presentes.add(new Presente("Carrinho", 3, 6, "M"));
     presentes.add(new Presente("Boneca", 3, 6, "F"));
     presentes.add(new Presente("Quebra-cabeça", 4, 8, "U"));
     presentes.add(new Presente("Bola", 5, 10, "U"));
     presentes.add(new Presente("Livro de colorir", 3, 7, "U"));
     presentes.add(new Presente("Jogo da memória", 4, 8, "U"));
     presentes.add(new Presente("Caminhão", 4, 7, "M"));
     presentes.add(new Presente("Cozinha infantil", 5, 9, "F"));
     presentes.add(new Presente("Dinossauro", 5, 10, "M"));
     presentes.add(new Presente("Kit de artes", 6, 12, "U"));

     presentes.add(new Presente("Patins", 7, 12, "U"));
     presentes.add(new Presente("Bicicleta", 6, 12, "U"));
     presentes.add(new Presente("Jogo educativo", 6, 10, "U"));
     presentes.add(new Presente("Pelúcia", 3, 8, "U"));
     presentes.add(new Presente("Super-herói", 5, 10, "M"));
     presentes.add(new Presente("Princesa", 5, 10, "F"));
     presentes.add(new Presente("Jogo de tabuleiro", 8, 14, "U"));
     presentes.add(new Presente("Blocos de montar", 3, 8, "U"));
     presentes.add(new Presente("Carrinho de controle remoto", 7, 14, "M"));
     presentes.add(new Presente("Diário infantil", 8, 14, "F"));
 }

 static void sortearPresente(int idade, String sexoCrianca) {
     ArrayList<Presente> candidatos = new ArrayList<>();

     for (Presente p : presentes) {
         if (p.atende(idade, sexoCrianca)) {
             candidatos.add(p);
         }
     }

     if (candidatos.isEmpty()) {
         System.out.println("❌ Nenhum presente disponível para essa idade e sexo.");
     } else {
         Random random = new Random();
         Presente sorteado = candidatos.get(random.nextInt(candidatos.size()));

         System.out.println("\n🎁 PRESENTE SORTEADO:");
         System.out.println("Nome: " + sorteado.nome);
         System.out.println("Faixa etária: " + sorteado.idadeMin + " a " + sorteado.idadeMax + " anos");
         System.out.println("Sexo: " + (sorteado.sexo.equals("U") ? "Unissex" : sorteado.sexo));
     }
 }

}
