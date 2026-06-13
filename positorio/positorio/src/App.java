import java.util.ArrayList;
import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
        int opcaoLista = 0;
        int opcao = 0;
        String novoItem = "";
        ArrayList<String> listaCompras = new ArrayList<>();

        Scanner leitor = new Scanner(System.in);
        
        listaCompras.add("açucar");
        System.out.println("Itens atuais: " + listaCompras);
        

        do {
            try {
                System.out.println("""
                        bem vindo ao programa lista de compras

                        escolha a opçao desejada

                        1 - criar nova lista de compras
                        2 - sair
                        """);
                        
    
                opcaoLista = leitor.nextInt();
                leitor.nextLine();

                switch (opcaoLista) {
                    case 1 -> {
                        System.out.println("Lista de compras criada com sucesso!");
                       
                        do {
                            System.out.println("""
                                    Escolha  desejada
                                    1 - Adicionar 
                                    2 - Ver a sua lista
                                    """);
                            opcao = leitor.nextInt();
                            leitor.nextLine();
                        } while (opcao != 2); 
                    }
                    case 2 -> System.out.println("obrigado por usar o nosso sistema");
                    default -> System.out.println("Opção inválida!");
                }
        
            } catch (Exception erro) {
               
                System.out.println("Erro!!! Estrada invalida");
                
                leitor.nextLine();
                switch(opcao){
                    case 1-> {
                        System.out.println("Voce escolheu adicionar um novao ntem a linha");
                        System.out.println("Digite o nome do produto");

                        novoItem = leitor.nextLine();
                        listaCompras.add(novoItem);

                    }
                    case 2 -> {
                        System.out.println("voce escolheu ver lista");
                        for(String item : listaCompras){
                            System.out.printf("%s \n", item);
                        }
                    }
                }
            }
        } while(opcaoLista != 5); 
        
        leitor.close();
    }
}