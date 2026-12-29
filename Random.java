public class Random {
    public static void main(String[] args) {
        java.util.Random random = new java.util.Random();
        int number;
        boolean isHeads;

        number = random.nextInt(1, 7);
        isHeads = random.nextBoolean();

        System.out.println(number);

        if (isHeads) {
            System.out.println("HEADS");
        } else {
            System.out.println("TAILS");
        }
    }
}
