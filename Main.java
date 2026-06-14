import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== DATA MAHASISWA ===");

        System.out.print("Nama Mahasiswa : ");
        String namaMhs = input.nextLine();

        System.out.print("Alamat Mahasiswa : ");
        String alamatMhs = input.nextLine();

        Student student = new Student(namaMhs, alamatMhs);

        System.out.print("Jumlah Mata Kuliah : ");
        int jmlMK = input.nextInt();
        input.nextLine();

        for (int i = 1; i <= jmlMK; i++) {

            System.out.print("Nama Mata Kuliah " + i + " : ");
            String mk = input.nextLine();

            System.out.print("Nilai : ");
            int nilai = input.nextInt();
            input.nextLine();

            student.addCourseGrade(mk, nilai);
        }

        System.out.println("\n=== DATA DOSEN ===");

        System.out.print("Nama Dosen : ");
        String namaDosen = input.nextLine();

        System.out.print("Alamat Dosen : ");
        String alamatDosen = input.nextLine();

        Teacher teacher = new Teacher(namaDosen, alamatDosen);

        System.out.print("Jumlah Mata Kuliah Diampu : ");
        int jmlAmpu = input.nextInt();
        input.nextLine();

        for (int i = 1; i <= jmlAmpu; i++) {

            System.out.print("Mata Kuliah " + i + " : ");
            String mk = input.nextLine();

            if (teacher.addCourse(mk)) {
                System.out.println("Berhasil ditambahkan");
            } else {
                System.out.println("Mata kuliah sudah ada");
            }
        }

        System.out.println("\n===== HASIL =====");

        System.out.println(student);
        student.printGrades();

        System.out.println("Rata-rata Nilai : "
                + student.getAverageGrade());

        System.out.println();
        System.out.println(teacher);

        input.close();
    }
}