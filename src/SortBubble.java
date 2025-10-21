public class SortBubble {

    
    public SortBubble() {
    }

    
    public void sortAscendente(int[] numeros) {
        int n = numeros.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                }
            }
        }
    }

   
    public void sortDescendente(int[] numeros) {
        int n = numeros.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (numeros[j] < numeros[j + 1]) {
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                }
            }
        }
    }

    
    public void printArray(int[] numeros) {
        for (int num : numeros) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

   
    public static void main(String[] args) {
        SortBubble sb = new SortBubble();
        int[] numeros = {5, 3, 8, 1, 2};

        System.out.println("Original:");
        sb.printArray(numeros);

        sb.sortAscendente(numeros);
        System.out.println("Ascendente:");
        sb.printArray(numeros);

        sb.sortDescendente(numeros);
        System.out.println("Descendente:");
        sb.printArray(numeros);
    }
}
