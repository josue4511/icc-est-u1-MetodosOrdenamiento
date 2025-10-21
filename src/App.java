public class App {
    public static void main(String[] args) {
        
        SortBubble sortBubble = new SortBubble();

        
        int[] numeros = {10, 0, -5, 5, 12, 2};

        System.out.println("Arreglo original:");
        sortBubble.printArray(numeros);

       
        sortBubble.sortAscendente(numeros);
        System.out.println("Orden ascendente:");
        sortBubble.printArray(numeros);

        
        sortBubble.sortDescendente(numeros);
        System.out.println("Orden descendente:");
        sortBubble.printArray(numeros);
    }
}