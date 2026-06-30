package com.wipro.srms.main;
import java.util.ArrayList;
import com.wipro.srms.entity.Student;
import com.wipro.srms.entity.AcademicRecord;
import com.wipro.srms.entity.AttendanceRecord;
import com.wipro.srms.service.StudentRecordService;
public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<Student>();
        students.add(new Student("S001", "Rahul Sharma", "B.Sc Computer Science", 3));
        students.add(new Student("S002", "Anita Verma", "B.Com General", 2));
        ArrayList<AcademicRecord> academicRecords = new ArrayList<AcademicRecord>();
        academicRecords.add(new AcademicRecord("AR101", "S001", 3, "CS301", "Data Structures", 18, 62, 80));
        academicRecords.add(new AcademicRecord("AR102", "S001", 3,"CS302", "Operating Systems", 20, 60, 80));
        ArrayList<AttendanceRecord> attendanceRecords = new ArrayList<AttendanceRecord>();
        attendanceRecords.add(new AttendanceRecord("AT201","S001", 3, "CS301", 40, 35));
        attendanceRecords.add(new AttendanceRecord("AT202","S001", 3, "CS302", 38, 34));
        StudentRecordService service = new StudentRecordService(students,academicRecords,attendanceRecords);
        try {
            service.validateStudent("S001");
            AcademicRecord record = new AcademicRecord("AR103", "S001",3,"CS303", "Computer Networks", 19, 61, 80);
            service.addAcademicRecord(record);
            service.updateAcademicMarks("AR101", 20, 63);
            AttendanceRecord attendance =new AttendanceRecord("AT201","S001", 3,"CS301",42,37);
            service.addOrUpdateAttendance(attendance);
            String summary =service.generateStudentSummary("S001", 3);
            System.out.println(summary);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}