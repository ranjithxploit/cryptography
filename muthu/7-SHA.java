import java.security.MessageDigest;
import java.util.Scanner;

class SHA {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter message: ");
        String msg = sc.nextLine();

        System.out.println("\n1. SHA-256");
        System.out.println("2. SHA-1");
        System.out.print("Choose: ");
        int ch = sc.nextInt();

        String algo = (ch == 1) ? "SHA-256" : "SHA-1";

        MessageDigest md = MessageDigest.getInstance(algo);
        byte[] hash = md.digest(msg.getBytes());

        System.out.print("\nHash: ");
        for (byte b : hash) {
            System.out.print(String.format("%02x", b));
        }
        System.out.println();

        sc.close();
    }
}
