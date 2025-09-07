package hoangtugio.org.h2sql;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;

@SpringBootApplication
public class H2SqlApplication implements CommandLineRunner {

    @Autowired
    private StudentRepository studentRepository;

    public static void main(String[] args) {
        SpringApplication.run(H2SqlApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("HELLO FPT");
        Runtime runtime = Runtime.getRuntime();
        long initialMemory = runtime.totalMemory() / (1024 * 1024); // Chuyển sang MB
        System.out.println("Initial Heap Size: " + initialMemory + " MB");
        long maxMemory = runtime.maxMemory() / (1024 * 1024); // Chuyển sang MB
        System.out.println("Max Heap Size: " + maxMemory + " MB");
        long usedMemory = (runtime.totalMemory() - runtime.freeMemory()) / (1024 * 1024); // MB
        System.out.println("Used Heap: " + usedMemory + " MB");


        // Tạo một số sinh viên mẫu
        studentRepository.save(new Student(0, "Nguyen Van A", LocalDate.of(2004, 1, 1)));
        studentRepository.save(new Student(0, "Tran Thi B", LocalDate.of(2001, 2, 2)));
        studentRepository.save(new Student(0, "Le Van C", LocalDate.of(2002, 3, 3)));
        studentRepository.findAll().forEach(System.out::println);

    }
}
