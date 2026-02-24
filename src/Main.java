class Main  {

    static void main(String[] args) {
        System.out.println(revString("Hey!"));
}

public static String revString(String string) {
    if (string.isEmpty()) {
        return string;
    } else {
        return revString(string.substring(1)) + string.charAt(0);

    }
}
}