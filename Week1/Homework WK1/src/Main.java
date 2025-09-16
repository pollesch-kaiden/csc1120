public class Main {
    public static void main(String[] args) {
        System.out.println(encrypt("ABC", 3));
        System.out.println(encrypt("ABC", 0));
//        System.out.print(encrypt("ABC", -1));
    }
    private static String encrypt(String input, int rotation){
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz ";
        String firstLetter = String.valueOf(input.charAt(0));
        int length = input.length();
        String newFirstLetter = String.valueOf(characters.charAt(characters.indexOf(firstLetter) + rotation));
        StringBuilder builder = new StringBuilder(newFirstLetter);
        if (rotation >= 0) {
            for (int i = 0; i < length - 1; i++) {
                builder.append(characters.charAt(characters.indexOf(newFirstLetter) + i + 1));
            }
        } else {
            for (int i = 0; i < length - 1; i++) {
                builder.append(characters.charAt(characters.indexOf(newFirstLetter) + i + 1));
            }

        }
            return builder.toString();
    }
}