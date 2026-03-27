public class Main {
    public static void main(String[] args) {
        System.out.println("Hello JavaDev!))))");

        // Создаём двух студентов
        Student s1 = new Student("Анна", 20);
        Student s2 = new Student("Анна", 20);
        Student s3 = new Student("Иван", 22);

        // Проверяем equals
        System.out.println("s1.equals(s2): " + s1.equals(s2)); // true
        System.out.println("s1.equals(s3): " + s1.equals(s3)); // false

        // Проверяем hashCode
        System.out.println("s1.hashCode(): " + s1.hashCode());
        System.out.println("s2.hashCode(): " + s2.hashCode());
        System.out.println("s3.hashCode(): " + s3.hashCode());
    }
}