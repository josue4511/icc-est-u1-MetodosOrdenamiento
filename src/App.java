public class App {
    public static void main(String[] args) {
        System.out.println("Estudiante: Josue Calle");
        int[] numeros = {10, 0, -5, 5, 12, 2};

        SortBubble sort = new SortBubble();

        System.out.println("Arreglo original:");
        sort.printArray(numeros);

        // Orden ascendente
        sort.sortBubleAscendente(numeros);
        System.out.println("Orden Ascendente:");
        sort.printArray(numeros);

        // Orden Desendente
        sort.sortBubleDesendente(numeros);
        System.out.println("Orden Descendente:");
        sort.printArray(numeros);

        System.out.println("Orden ascedente clase SortSlection");
        new SortSelection().sortAscendente(numeros);
        sort.printArray(numeros);
    }
}