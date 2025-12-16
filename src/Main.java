public class Main {
    public static void main(String[] args) {

        Course c1 = new Course("Calculus", 5);
        Course c2 = new Course("Calculus", 5);

        Professor p1 = new Professor("Shamil", "CS");
        Professor p2 = new Professor("Ali", "Math");

        University u1 = new University("AITU", "Astana");
        University u2 = new University("NU", "Astana");

        c1.show();
        c2.show();

        p1.show();
        p2.show();

        u1.show();
        u2.show();

        System.out.println(c1.equals(c2));
        System.out.println(p1.equals(p2));
        System.out.println(u1.equals(u2));
    }
}
