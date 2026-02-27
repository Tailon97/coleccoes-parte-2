import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NomeClassy {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Pessoa> listaGeral = new ArrayList<>();
        List<Pessoa> grupoMasculino = new ArrayList<>();
        List<Pessoa> grupoFeminino = new ArrayList<>();

        System.out.println("Quantas pessoas deseja cadastrar?");
        int total = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < total; i++) {
            System.out.print("Nome: ");
            String nome = scanner.nextLine();
            System.out.print("Sexo (M/F): ");
            String sexo = scanner.nextLine().trim().toUpperCase();

            Pessoa p = new Pessoa(nome, sexo);

            listaGeral.add(p);

            if (sexo.equals("M")) {
                grupoMasculino.add(p);
            } else if (sexo.equals("F")) {
                grupoFeminino.add(p);
            }
        }

        System.out.println("\n--- Lista de Homens (Total: " + grupoMasculino.size() + ") ---");
        grupoMasculino.forEach(p -> System.out.println("Nome: " + p.getNome() + " Sexo: " + p.getSexo()));

        System.out.println("\n--- Lista de Mulheres (Total: " + grupoFeminino.size() + ") ---");
        grupoFeminino.forEach(p -> System.out.println("Nome: " + p.getNome() + " Sexo: " + p.getSexo()));

        scanner.close();
    }
}