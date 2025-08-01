import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o primeiro parâmetro: ");
        var parametro1 = scanner.nextInt();
        System.out.println("Digite o segundo parâmetro: ");
        var parametro2 = scanner.nextInt();
        
        try {
            contar(parametro1, parametro2);
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    static void contar(int parametro1, int parametro2) throws ParametrosInvalidosException {
        if(parametro1 < parametro2){
            for(var i = 0; i < (parametro2 - parametro1); i++){
                System.out.println(i + 1);
            }
        }
        else{
            throw new ParametrosInvalidosException("O segundo parâmetro deve ser maior que o primeiro");
        }
        
    }

}

