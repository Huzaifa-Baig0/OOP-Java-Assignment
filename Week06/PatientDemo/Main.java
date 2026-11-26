package Week06.PatientDemo;

import java.util.HashSet;
import java.util.Set;


public class Main {
    public static void main(String[] args) {
        Patient p1 = new Patient();
        Patient p2 = new Patient();
        Patient p3 = new Patient("Prime", "Minister", 123);

        System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
        System.out.println(p1.equals(p1));
        System.out.println(p1.equals(p2));
        System.out.println(p1.equals(p3));

        Patient s1 = new Patient("Sara", "Khan", 101);
        Patient s2 = new Patient("Sara", "Khan", 101);

        System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
        System.out.println("s1 == s2 ---> " + (s1 == s2));
        System.out.println("s1.equals(s2) ---> " + (s1.equals(s2)));

        System.out.println("Sara 1 Hashcode: " + s1.hashCode());
        System.out.println("Sara 2 Hashcode: " + s2.hashCode());

        System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxx JFC : Hash-Set xxxxxxxxxxxxxxxxxxxxxxxx");

        Set<Patient> patients = new HashSet<>();
        patients.add(s1);
        patients.add(s2);
        System.out.println("HashSet size: " + patients.size());

        Patient searchPatient = new Patient("Sara", "Khan", 101);
        System.out.println("Patients found: " + patients.contains(searchPatient));
        System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxx Hash-Set xxxxxxxxxxxxxxxxxxxxxxxxxxx");

    }
}
