package model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;

public class FileManager {

    private static String baseDirectory = ".";

    public static void setBaseDirectory(String directory) {
        baseDirectory = directory;
        File dir = new File(baseDirectory);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public static String getBaseDirectory() {
        return baseDirectory;
    }

    private static File file(String fileName) {
        return new File(baseDirectory, fileName);
    }

    private static String safe(String value) {
        return value == null ? "" : value.replace("|", " ").trim();
    }

    // -------------------- STUDENTS --------------------
    public static void saveStudents(ArrayList<Student> students) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file("students.txt")))) {
            for (Student s : students) {
                pw.println(safe(s.getStudentId()) + "|" + safe(s.getName()));
            }
        } catch (IOException e) {
            System.out.println("Unable to save students: " + e.getMessage());
        }
    }

    public static ArrayList<Student> loadStudents() {
        ArrayList<Student> list = new ArrayList<>();
        File f = file("students.txt");
        if (!f.exists()) {
            return list;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.contains("|") ? line.split("\\|", -1) : line.split(",", -1);
                if (data.length >= 2) {
                    list.add(new Student(data[0].trim(), data[1].trim()));
                }
            }
        } catch (IOException e) {
            System.out.println("Unable to load students: " + e.getMessage());
        }
        return list;
    }

    // -------------------- UNITS --------------------
    public static void saveUnits(ArrayList<Unit> units) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file("units.txt")))) {
            for (Unit u : units) {
                pw.println(safe(u.getCode()) + "|" + safe(u.getName()) + "|" + u.getCredits() + "|" +
                        safe(u.getDescription()) + "|" + safe(u.getPrerequisites()));
            }
        } catch (IOException e) {
            System.out.println("Unable to save units: " + e.getMessage());
        }
    }

    public static ArrayList<Unit> loadUnits() {
        ArrayList<Unit> list = new ArrayList<>();
        File f = file("units.txt");
        if (!f.exists()) {
            return list;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.contains("|") ? line.split("\\|", -1) : line.split(",", -1);
                if (data.length >= 5) {
                    list.add(new Unit(data[0].trim(), data[1].trim(), parseInt(data[2], 0), data[3].trim(), data[4].trim()));
                } else if (data.length >= 2) {
                    list.add(new Unit(data[0].trim(), data[1].trim(), 0, "", "None"));
                }
            }
        } catch (IOException e) {
            System.out.println("Unable to load units: " + e.getMessage());
        }
        return list;
    }

    // -------------------- INSTRUCTORS --------------------
    public static void saveInstructors(ArrayList<Instructor> instructors) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file("instructors.txt")))) {
            for (Instructor i : instructors) {
                pw.println(safe(i.getInstructorId()) + "|" + safe(i.getName()));
            }
        } catch (IOException e) {
            System.out.println("Unable to save instructors: " + e.getMessage());
        }
    }

    public static ArrayList<Instructor> loadInstructors() {
        ArrayList<Instructor> list = new ArrayList<>();
        File f = file("instructors.txt");
        if (!f.exists()) {
            return list;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.contains("|") ? line.split("\\|", -1) : line.split(",", -1);
                if (data.length >= 2) {
                    list.add(new Instructor(data[0].trim(), data[1].trim()));
                }
            }
        } catch (IOException e) {
            System.out.println("Unable to load instructors: " + e.getMessage());
        }
        return list;
    }

    // -------------------- TERMS --------------------
    public static void saveTerms(ArrayList<Term> terms) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file("terms.txt")))) {
            for (Term t : terms) {
                pw.println(safe(t.getTermId()) + "|" + safe(t.getTermName()) + "|" + t.getYear());
            }
        } catch (IOException e) {
            System.out.println("Unable to save terms: " + e.getMessage());
        }
    }

    public static ArrayList<Term> loadTerms() {
        ArrayList<Term> list = new ArrayList<>();
        File f = file("terms.txt");
        if (!f.exists()) {
            return list;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.contains("|") ? line.split("\\|", -1) : line.split(",", -1);
                if (data.length >= 3) {
                    list.add(new Term(data[0].trim(), data[1].trim(), parseInt(data[2], 2026)));
                }
            }
        } catch (IOException e) {
            System.out.println("Unable to load terms: " + e.getMessage());
        }
        return list;
    }

    // -------------------- UNIT OFFERINGS --------------------
    public static void saveUnitOfferings(ArrayList<UnitOffering> offerings) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file("unit_offerings.txt")))) {
            for (UnitOffering o : offerings) {
                pw.println(safe(o.getOfferingId()) + "|" + safe(o.getUnit().getCode()) + "|" +
                        safe(o.getInstructor().getInstructorId()) + "|" + safe(o.getTerm().getTermId()) + "|" + o.getCapacity());
            }
        } catch (IOException e) {
            System.out.println("Unable to save unit offerings: " + e.getMessage());
        }
    }

    public static ArrayList<UnitOffering> loadUnitOfferings(ArrayList<Unit> units, ArrayList<Instructor> instructors, ArrayList<Term> terms) {
        ArrayList<UnitOffering> list = new ArrayList<>();
        File f = file("unit_offerings.txt");
        if (!f.exists()) {
            return list;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split("\\|", -1);
                if (data.length >= 5) {
                    Unit unit = findUnit(units, data[1].trim());
                    Instructor instructor = findInstructor(instructors, data[2].trim());
                    Term term = findTerm(terms, data[3].trim());
                    if (unit != null && instructor != null && term != null) {
                        list.add(new UnitOffering(data[0].trim(), unit, instructor, term, parseInt(data[4], 30)));
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Unable to load unit offerings: " + e.getMessage());
        }
        return list;
    }

    // -------------------- ENROLLMENTS --------------------
    public static void saveEnrollments(ArrayList<Enrollment> enrollments) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file("enrollments.txt")))) {
            for (Enrollment e : enrollments) {
                pw.println(safe(e.getEnrollmentId()) + "|" + safe(e.getStudent().getStudentId()) + "|" +
                        safe(e.getUnitOffering().getOfferingId()) + "|" + e.getEnrollmentDate());
            }
        } catch (IOException e) {
            System.out.println("Unable to save enrollments: " + e.getMessage());
        }
    }

    public static ArrayList<Enrollment> loadEnrollments(ArrayList<Student> students, ArrayList<UnitOffering> offerings) {
        ArrayList<Enrollment> list = new ArrayList<>();
        File f = file("enrollments.txt");
        if (!f.exists()) {
            return list;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split("\\|", -1);
                if (data.length >= 4) {
                    Student student = findStudent(students, data[1].trim());
                    UnitOffering offering = findOffering(offerings, data[2].trim());
                    if (student != null && offering != null) {
                        list.add(new Enrollment(data[0].trim(), student, offering, LocalDate.parse(data[3].trim())));
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Unable to load enrollments: " + e.getMessage());
        }
        return list;
    }

    private static int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value.trim());
        } catch (Exception e) {
            return defaultValue;
        }
    }

    private static Student findStudent(ArrayList<Student> students, String id) {
        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    private static Unit findUnit(ArrayList<Unit> units, String code) {
        for (Unit u : units) {
            if (u.getCode().equalsIgnoreCase(code)) return u;
        }
        return null;
    }

    private static Instructor findInstructor(ArrayList<Instructor> instructors, String id) {
        for (Instructor i : instructors) {
            if (i.getInstructorId().equalsIgnoreCase(id)) return i;
        }
        return null;
    }

    private static Term findTerm(ArrayList<Term> terms, String id) {
        for (Term t : terms) {
            if (t.getTermId().equalsIgnoreCase(id)) return t;
        }
        return null;
    }

    private static UnitOffering findOffering(ArrayList<UnitOffering> offerings, String id) {
        for (UnitOffering o : offerings) {
            if (o.getOfferingId().equalsIgnoreCase(id)) return o;
        }
        return null;
    }
}
