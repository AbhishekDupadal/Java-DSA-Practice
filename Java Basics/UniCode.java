 class KannadaLetters {
    public static void main(String[] args) {

        for (char ch = '\u0C80'; ch <= '\u0CFF'; ch++) {
            System.out.print(ch + " ");
        }
    }
}