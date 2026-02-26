public class Math {
  public static int min(int a, int b) {
    if(a<b){
      return a;
    } else {
      return b;
    }
  }

  public static int max(int a, int b) {
    if(a>b){
      return a;
    } else {
      return b;
    }
  }

  public static int sum(int[] array) {
    int count = 0;
    for (int i : array){
      count += i;
    }
    return count;
  }

  public static void main(String[] args) {
   System.out.println(Math.min(5, 10));
   System.out.println(Math.max(5, 10));
   System.out.println(Math.sum(new int[] {5, 10, 12, 9}));
  }
}
