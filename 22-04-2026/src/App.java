public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("\n====Polimorfismo com Animais====");
        Animal animais[] = new Animal[10];
        Animal macaco = new Animal("Macaco", 3, 0.5,0); //Instanciamento 1 objeto na classe
        
        // Associar objto a posição do array
        animais[0] = macaco;
        // Utilizando objeto de um array
        animais[0].mover();
    }
}
