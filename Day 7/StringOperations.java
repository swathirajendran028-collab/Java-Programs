public class StringOperations {
    public static void main(String[]args) {

        String str = "Hello World!";
        String str2 = "Good";
        String str3 = " Morning";

        System.out.println(str.toLowerCase());
        System.out.println(str.toUpperCase());
        System.out.println(str.trim());
        System.out.println(str.length());
        System.out.println(str.substring(6));
        System.out.println(str2.concat(str3));
    }
}