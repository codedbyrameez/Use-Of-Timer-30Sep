import java.util.Scanner;

public class Main {
            public static void main(String[] args) throws InterruptedException {
                Scanner scanner = new Scanner(System.in);

                System.out.print("Enter age: ");
                int age = scanner.nextInt();
                System.out.println("**************");

                System.out.print("Enter marks: ");
                double marks = scanner.nextDouble();
                System.out.println("**************");

                System.out.printf("Age: %d | Marks: %.1f\n", age, marks);

                if (age < 18) {
                    System.out.println("Below (18) cannot check grade in class");
                } else if (age >= 18) {
                    System.out.println("Checking your grade...");

                    for (int i = 3; i >= 0; i--) {
                        System.out.println("⏳ " + i);
                        Thread.sleep(1000);
                    }
                        System.out.println("✅ Done! Grade checked.");
                    }if (marks >= 90) {
                    System.out.println("A+");
                } else if (marks >= 70 && marks < 90) {
                    System.out.println("B");
                } else if (marks >= 50 && marks < 70) {
                    System.out.println("C");
                } else {
                    System.out.println("Fail");
                }
            }
            }