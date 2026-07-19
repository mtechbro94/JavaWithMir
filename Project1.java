public class Project1 {

	static class Employee {
		int empNo;
		String name;
		String joinDate;
		char desigCode;
		String dept;
		int basic;
		int hra;
		int it;

		Employee(int empNo, String name, String joinDate, char desigCode, String dept, int basic, int hra, int it) {
			this.empNo = empNo;
			this.name = name;
			this.joinDate = joinDate;
			this.desigCode = desigCode;
			this.dept = dept;
			this.basic = basic;
			this.hra = hra;
			this.it = it;
		}

		int getDA() {
			switch (Character.toUpperCase(desigCode)) {
				case 'E': return 20000;
				case 'C': return 32000;
				case 'K': return 12000;
				case 'R': return 15000;
				case 'M': return 40000;
				default: return 0;
			}
		}

		String getDesignation() {
			switch (Character.toUpperCase(desigCode)) {
				case 'E': return "Engineer";
				case 'C': return "Consultant";
				case 'K': return "Clerk";
				case 'R': return "Receptionist";
				case 'M': return "Manager";
				default: return "";
			}
		}

		int getSalary() {
			return basic + hra + getDA() - it;
		}
	}

	public static void main(String[] args) {
		if (args.length < 1) {
			System.out.println("Please provide employee id");
			return;
		}

		int lookup;
		try {
			lookup = Integer.parseInt(args[0]);
		} catch (NumberFormatException e) {
			System.out.println("Invalid employee id");
			return;
		}

		Employee[] emps = new Employee[] {
			new Employee(1001, "Ashish", "01/04/2009", 'e', "R&D", 20000, 8000, 3000),
			new Employee(1002, "Sushma", "23/08/2012", 'c', "PM", 30000, 12000, 9000),
			new Employee(1003, "Rahul", "12/11/2008", 'k', "Acct", 10000, 8000, 1000),
			new Employee(1004, "Chahat", "29/01/2013", 'r', "Front Desk", 12000, 6000, 2000),
			new Employee(1005, "Ranjan", "16/07/2005", 'm', "Engg", 50000, 20000, 20000),
			new Employee(1006, "Suman", "1/1/2000", 'e', "Manufacturing", 23000, 9000, 4400),
			new Employee(1007, "Tanmay", "12/06/2006", 'c', "PM", 29000, 12000, 10000)
		};

		Employee found = null;
		for (Employee e : emps) {
			if (e.empNo == lookup) { found = e; break; }
		}

		if (found == null) {
			System.out.println("There is no employee with empid : " + lookup);
			return;
		}

		System.out.println("Emp No. Emp Name Department Designation Salary");
		System.out.printf("%d %s %s %s %d\n", found.empNo, found.name, found.dept, found.getDesignation(), found.getSalary());
	}
}
