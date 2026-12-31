package utility;

public class MessageBox {

    public static void error(String message){

        System.out.println();
        System.out.println("==========================================");
        System.out.println("ERROR");
        System.out.println("------------------------------------------");
        System.out.println(message);
        System.out.println("Operation Cancelled.");
        System.out.println("==========================================");
        System.out.println();

    }

    public static void success(String message){

        System.out.println();
        System.out.println("==========================================");
        System.out.println(message);
        System.out.println("==========================================");
        System.out.println();

    }

    public static void info(String message){

        System.out.println();
        System.out.println("------------------------------------------");
        System.out.println(message);
        System.out.println("------------------------------------------");
        System.out.println();

    }

}