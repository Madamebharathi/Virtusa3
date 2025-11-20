public class ArrayEx1 {

        public void show() {
            int[] a = new int[]{423,44,22,234,221};
//        for(int i=0;i<a.length;i++) {
//            System.out.println(a[i]);
//        }
            for(int i : a) {
                System.out.println(i);
            }
        }
        public static void main(String[] args) {
            ArrayEx1 obj = new ArrayEx1();
            obj.show();
        }
    }
