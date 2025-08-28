public class fibinocci2 {
  public static void main(String[] args) {
    int n = 5;
    int a = 0, b = 1, c;
    System.out.println("Fibonacci Series up to " + n + " terms:");
    for (int i = 1; i <= n; i++) {
      System.out.print(a + " ");
      c = a + b;
      a = b;
      b = c;
      }
      System.out.println();
  }
}