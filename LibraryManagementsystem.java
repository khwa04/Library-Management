import java.util.ArrayList;
import java.util.Scanner;

class Book {

    int bookId;
    String bookName;
    String authorName;
    boolean isIssued;

    Book(int bookId,
         String bookName,
         String authorName) {

        this.bookId = bookId;
        this.bookName = bookName;
        this.authorName = authorName;
        this.isIssued = false;
    }
}

class Student {

    int studentId;
    String studentName;
    String department;

    Student(int studentId,
            String studentName,
            String department) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
    }
}

class Librarian {

    int librarianId;
    String librarianName;

    Librarian(int librarianId,
              String librarianName) {

        this.librarianId = librarianId;
        this.librarianName = librarianName;
    }
}

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Book> books =
                new ArrayList<>();

        ArrayList<Student> students =
                new ArrayList<>();

        ArrayList<Librarian> librarians =
                new ArrayList<>();

        books.add(new Book(
                1,
                "Java Programming",
                "Herbert Schildt"));

        books.add(new Book(
                2,
                "Data Structures",
                "Mark Allen"));

        books.add(new Book(
                3,
                "Operating System",
                "Galvin"));

        books.add(new Book(
                4,
                "Database Management",
                "Korth"));

        books.add(new Book(
                5,
                "Computer Networks",
                "Andrew Tanenbaum"));

        librarians.add(new Librarian(
                101,
                "Rahul"));

        librarians.add(new Librarian(
                102,
                "Aman"));

        librarians.add(new Librarian(
                103,
                "Rohit"));

        System.out.println(
                "====================================");

        System.out.println(
                "     LIBRARY MANAGEMENT SYSTEM");

        System.out.println(
                "====================================");

        int choice;

        do {

            System.out.println(
                    "\n========== MAIN MENU ==========");

            System.out.println(
                    "1. View Available Books");

            System.out.println(
                    "2. Add Student");

            System.out.println(
                    "3. Issue Book");

            System.out.println(
                    "4. Return Book");

            System.out.println(
                    "5. View Students");

            System.out.println(
                    "6. View Librarians");

            System.out.println(
                    "7. Exit");

            System.out.print(
                    "Enter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println(
                            "\n====== AVAILABLE BOOKS ======");

                    for (Book book : books) {

                        System.out.println(
                                "\nBook ID    : " +
                                book.bookId);

                        System.out.println(
                                "Book Name  : " +
                                book.bookName);

                        System.out.println(
                                "Author     : " +
                                book.authorName);

                        if (book.isIssued) {

                            System.out.println(
                                    "Status     : Issued");
                        }

                        else {

                            System.out.println(
                                    "Status     : Available");
                        }

                        System.out.println(
                                "---------------------------");
                    }

                    break;

                case 2:

                    System.out.print(
                            "Enter Student ID: ");

                    int studentId =
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                            "Enter Student Name: ");

                    String studentName =
                            sc.nextLine();

                    System.out.print(
                            "Enter Department: ");

                    String department =
                            sc.nextLine();

                    students.add(
                            new Student(
                                    studentId,
                                    studentName,
                                    department));

                    System.out.println(
                            "Student Added Successfully");

                    break;

                case 3:

                    System.out.print(
                            "Enter Book ID To Issue: ");

                    int issueId =
                            sc.nextInt();

                    boolean found =
                            false;

                    for (Book book : books) {

                        if (book.bookId ==
                                issueId) {

                            if (!book.isIssued) {

                                book.isIssued = true;

                                System.out.println(
                                        "Book Issued Successfully");
                            }

                            else {

                                System.out.println(
                                        "Book Already Issued");
                            }

                            found = true;
                            break;
                        }
                    }

                    if (!found) {

                        System.out.println(
                                "Invalid Book ID");
                    }

                    break;

                case 4:

                    System.out.print(
                            "Enter Book ID To Return: ");

                    int returnId =
                            sc.nextInt();

                    boolean returned =
                            false;

                    for (Book book : books) {

                        if (book.bookId ==
                                returnId) {

                            if (book.isIssued) {

                                book.isIssued = false;

                                System.out.println(
                                        "Book Returned Successfully");
                            }

                            else {

                                System.out.println(
                                        "Book Was Not Issued");
                            }

                            returned = true;
                            break;
                        }
                    }

                    if (!returned) {

                        System.out.println(
                                "Invalid Book ID");
                    }

                    break;

                case 5:

                    System.out.println(
                            "\n====== STUDENT DETAILS ======");

                    if (students.size() == 0) {

                        System.out.println(
                                "No Students Added");
                    }

                    else {

                        for (Student student :
                                students) {

                            System.out.println(
                                    "\nStudent ID : " +
                                    student.studentId);

                            System.out.println(
                                    "Name       : " +
                                    student.studentName);

                            System.out.println(
                                    "Department : " +
                                    student.department);

                            System.out.println(
                                    "-------------------------");
                        }
                    }

                    break;

                case 6:

                    System.out.println(
                            "\n====== LIBRARIAN DETAILS ======");

                    for (Librarian librarian :
                            librarians) {

                        System.out.println(
                                "\nLibrarian ID : " +
                                librarian.librarianId);

                        System.out.println(
                                "Name         : " +
                                librarian.librarianName);

                        System.out.println(
                                "-----------------------------");
                    }

                    break;

                case 7:

                    System.out.println(
                            "\nThank You For Using LMS");

                    break;

                default:

                    System.out.println(
                            "Invalid Choice");
            }

        } while (choice != 7);

        sc.close();
    }
}