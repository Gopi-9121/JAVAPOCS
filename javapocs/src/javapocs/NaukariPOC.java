package javapocs;

import java.util.Scanner;

public class NaukariPOC {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("*********************");
		System.out.println("  NAUKRI JOB PROFILE");
		System.out.println("*********************");

		System.out.println("Enter your Name :");
		String name = sc.nextLine();

		System.out.println("Enter your Age :");
		int age = sc.nextInt();
		sc.nextLine();

		System.out.println("Enter Qualification :");
		String qualification = sc.nextLine();

		System.out.println("Enter Graduation Percentage :");
		double percentage = sc.nextDouble();
		sc.nextLine();

		System.out.println("Enter Job Role :");
		String jobRole = sc.nextLine();

		System.out.println("Enter Experience (Years) :");
		int experience = sc.nextInt();
		sc.nextLine();

		System.out.println("Enter Preferred Location :");
		String location = sc.nextLine();

		System.out.println("Enter Expected Salary :");
		double expectedSalary = sc.nextDouble();

		System.out.println("Enter Offered Salary :");
		double offeredSalary = sc.nextDouble();

		System.out.println("Resume Uploaded? (true / false) :");
		boolean resume = sc.nextBoolean();

		System.out.println("*********************");
		System.out.println("  CANDIDATE PROFILE");
		System.out.println("*********************");

		System.out.println("Candidate Name : " + name);
		System.out.println("Age : " + age);
		System.out.println("Qualification : " + qualification);
		System.out.println("Graduation Percentage : " + percentage);
		System.out.println("Experience : " + experience + " Years");
		System.out.println("Preferred Location : " + location);
		System.out.println("Job Role : " + jobRole);
		System.out.println("Expected Salary : " + expectedSalary);
		System.out.println("Offered Salary : " + offeredSalary);
		System.out.println("Resume Uploaded : " + resume);

		sc.close();

		// 1. Age Eligibility
		if (age >= 18) {
			System.out.println("Eligible");
		} else {
			System.out.println("Not Eligible");
		}

		// 2. Qualification
		if (qualification.equalsIgnoreCase("B.Tech") || qualification.equalsIgnoreCase("BCA")) {
			System.out.println("Qualified");
		} else {
			System.out.println("Qualification Not Accepted");
		}

		// 3. Graduation Percentage
		if (percentage >= 60) {
			System.out.println("Eligible");
		} else {
			System.out.println("Not Eligible");
		}

		// 4. Experience
		if (experience >= 2) {
			System.out.println("Experienced Candidate");
		} else {
			System.out.println("Fresher/Junior Candidate");
		}

		// 5. Salary
		if (offeredSalary >= expectedSalary) {
			System.out.println("Salary Accepted");
		} else {
			System.out.println("Negotiation Required");
		}

		// 6. Location
		String jobLocation = "Hyderabad";

		if (location.equalsIgnoreCase(jobLocation)) {
			System.out.println("Location Matched");
		} else {
			System.out.println("Location Mismatch");
		}

		// 7. Resume
		if (resume == true) {
			System.out.println("Application Can Be Submitted");
		} else {
			System.out.println("Upload Resume");
		}

		// 8. Final Application Status
		if (age >= 18 && (qualification.equalsIgnoreCase("B.Tech") || qualification.equalsIgnoreCase("BCA"))
				&& percentage >= 60 && resume) {
			System.out.println("Application Submitted");
		} else {
			System.out.println("Application Rejected");
		}

	}
}