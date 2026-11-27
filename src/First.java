public class First {

    public static void main(String[] args) {
        displayAddress();


        int rezultat = calculeazaSuma(20, 30);
        System.out.println(rezultat);
    }

    public static void displayAddress() {
        System.out.println("Compania ABC");
        System.out.println("str. Columna 140, MD-2004");
        System.out.println("Chisinau, Republica Moldova");
    }

    public static int calculeazaSuma(int a, int b) {
        return a + b;
    }

}
