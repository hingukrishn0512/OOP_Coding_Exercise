interface Exam {
    boolean isPassed(int marks);
}

interface Classify2 {
    String getDivision(double avg);
}

class Result2 implements Exam, Classify2 {
    public boolean isPassed(int marks) {
        return marks >= 35;
    }

    public String getDivision(double avg) {
        return avg >= 60 ? "First" : "Second";
    }

    public static void main(String[] args) {
        Result2 r = new Result2();
        System.out.println(r.isPassed(40));
        System.out.println(r.getDivision(65));
    }
}