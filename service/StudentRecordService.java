package com.wipro.srms.service;

import java.util.ArrayList;

import com.wipro.srms.entity.Student;
import com.wipro.srms.entity.AcademicRecord;
import com.wipro.srms.entity.AttendanceRecord;

import com.wipro.srms.util.InvalidStudentException;
import com.wipro.srms.util.RecordNotFoundException;
import com.wipro.srms.util.DuplicateRecordException;

public class StudentRecordService {

	private ArrayList<Student> students;
	private ArrayList<AcademicRecord> academicRecords;
	private ArrayList<AttendanceRecord> attendanceRecords;

	public StudentRecordService(ArrayList<Student> students, ArrayList<AcademicRecord> academicRecords,
			ArrayList<AttendanceRecord> attendanceRecords) {

		this.students = students;
		this.academicRecords = academicRecords;
		this.attendanceRecords = attendanceRecords;
	}

	public boolean validateStudent(String studentId) throws InvalidStudentException {

		if (studentId == null || studentId.equals("")) {
			throw new InvalidStudentException();
		}

		for (int i = 0; i < students.size(); i++) {

			Student s = students.get(i);

			if (s.getStudentId().equals(studentId)) {
				return true;
			}

		}

		throw new InvalidStudentException();
	}

	public void addAcademicRecord(AcademicRecord record) throws InvalidStudentException, DuplicateRecordException {

		validateStudent(record.getStudentId());

		for (int i = 0; i < academicRecords.size(); i++) {

			AcademicRecord a = academicRecords.get(i);

			if (a.getStudentId().equals(record.getStudentId()) && a.getSemester() == record.getSemester()
					&& a.getSubjectCode().equals(record.getSubjectCode())) {

				throw new DuplicateRecordException();

			}

		}

		academicRecords.add(record);

	}

	public void updateAcademicMarks(String recordId, double newInternalMarks, double newExternalMarks)
			throws RecordNotFoundException {

		boolean found = false;

		for (int i = 0; i < academicRecords.size(); i++) {

			AcademicRecord a = academicRecords.get(i);

			if (a.getRecordId().equals(recordId)) {

				a.setInternalMarks(newInternalMarks);
				a.setExternalMarks(newExternalMarks);

				double total = newInternalMarks + newExternalMarks;
				a.setTotalMarks(total);

				found = true;
				break;
			}

		}

		if (!found) {
			throw new RecordNotFoundException();
		}
	}

	public void addOrUpdateAttendance(AttendanceRecord newRecord) throws InvalidStudentException {

		validateStudent(newRecord.getStudentId());

		boolean found = false;

		for (int i = 0; i < attendanceRecords.size(); i++) {

			AttendanceRecord a = attendanceRecords.get(i);

			if (a.getStudentId().equals(newRecord.getStudentId()) && a.getSemester() == newRecord.getSemester()
					&& a.getSubjectCode().equals(newRecord.getSubjectCode())) {

				a.setTotalClasses(newRecord.getTotalClasses());
				a.setAttendedClasses(newRecord.getAttendedClasses());

				found = true;
				break;
			}

		}

		if (!found) {
			attendanceRecords.add(newRecord);
		}

	}

	public double calculateAttendancePercentage(String studentId, int semester)
			throws InvalidStudentException, RecordNotFoundException {

		validateStudent(studentId);

		int totalClasses = 0;
		int attendedClasses = 0;

		for (int i = 0; i < attendanceRecords.size(); i++) {

			AttendanceRecord a = attendanceRecords.get(i);

			if (a.getStudentId().equals(studentId) && a.getSemester() == semester) {

				totalClasses = totalClasses + a.getTotalClasses();
				attendedClasses = attendedClasses + a.getAttendedClasses();

			}

		}

		if (totalClasses == 0) {
			throw new RecordNotFoundException();
		}

		return (double) attendedClasses * 100 / totalClasses;

	}

	public double calculateSemesterAverage(String studentId, int semester)
			throws InvalidStudentException, RecordNotFoundException {

		validateStudent(studentId);

		double totalMarks = 0;
		int count = 0;

		for (int i = 0; i < academicRecords.size(); i++) {

			AcademicRecord a = academicRecords.get(i);

			if (a.getStudentId().equals(studentId) && a.getSemester() == semester) {

				totalMarks = totalMarks + a.getTotalMarks();
				count++;

			}

		}

		if (count == 0) {
			throw new RecordNotFoundException();
		}

		return totalMarks / count;

	}

	public String generateStudentSummary(String studentId, int semester)
			throws InvalidStudentException, RecordNotFoundException {

		validateStudent(studentId);

		Student student = null;

		for (int i = 0; i < students.size(); i++) {

			if (students.get(i).getStudentId().equals(studentId)) {
				student = students.get(i);
				break;
			}

		}

		double average = calculateSemesterAverage(studentId, semester);
		double attendance = calculateAttendancePercentage(studentId, semester);

		String summary = "";

		summary = summary + "Student ID : " + student.getStudentId() + "\n";
		summary = summary + "Name : " + student.getName() + "\n";
		summary = summary + "Program : " + student.getProgram() + "\n";
		summary = summary + "Semester : " + semester + "\n";
		summary = summary + "Average Marks : " + average + "\n";
		summary = summary + "Attendance : " + attendance + "%";

		return summary;

	}

}
