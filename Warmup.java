package cafe_inventory;

public class Warmup {
    public static void main(String[] args) {
        int a = (int) 7.9;   //this is narrowing
        int x = 5;
        double d = x;  //this is widening
        int n = 130;
        byte b = (byte) n; //this is narrowing and byte range is -128 to 127 so it will wrap around
        System.out.println(a + " " + d + " " + b);// 7.9 5 -126
        int day = 2;
        switch (day) {
            case 1: System.out.println("One");
            case 2: System.out.println("Two");
            case 3: System.out.println("Three");
        }
    }
}
