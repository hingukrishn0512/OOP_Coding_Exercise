import java.util.HashSet;

class Q31 {
    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(10); // duplicate
        set.add(30);

        System.out.println("HashSet elements:");
        for (int i : set) {
            System.out.println(i);
        }
    }
}