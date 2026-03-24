public class TestJava {
    public static void main(String[] args) {
        System.out.println("Hello from Java 20! ✅");
        int[] numbers = {10, 20, 5, 30, 15};
        int max = numbers[0];
        
        for(int num : numbers) {
            if(num > max) {
                max = num;
            }
        }
        System.out.println("Max number is: " + max);
    }
}
