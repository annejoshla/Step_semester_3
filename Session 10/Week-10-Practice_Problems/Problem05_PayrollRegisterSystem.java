public class Problem05_PayrollRegisterSystem {
    static abstract class Staff {
        private final String name;

        protected Staff(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public abstract String getType();

        public abstract long calculatePay();
    }

    static class FullTime extends Staff {
        private final long salary;

        public FullTime(String name, long salary) {
            super(name);
            this.salary = salary;
        }

        @Override
        public String getType() {
            return "FullTime";
        }

        @Override
        public long calculatePay() {
            return salary;
        }
    }

    static class PartTime extends Staff {
        private final int hours;
        private final long hourlyRate;

        public PartTime(String name, int hours, long hourlyRate) {
            super(name);
            this.hours = hours;
            this.hourlyRate = hourlyRate;
        }

        @Override
        public String getType() {
            return "PartTime";
        }

        @Override
        public long calculatePay() {
            return hours * hourlyRate;
        }
    }

    static class Intern extends Staff {
        private final long stipend;

        public Intern(String name, long stipend) {
            super(name);
            this.stipend = stipend;
        }

        @Override
        public String getType() {
            return "Intern";
        }

        @Override
        public long calculatePay() {
            return stipend;
        }
    }

    static class Payslip {
        private final String name;
        private final String type;
        private final long pay;

        public Payslip(Staff staff) {
            name = staff.getName();
            type = staff.getType();
            pay = staff.calculatePay();
        }

        public String getName() {
            return name;
        }

        public long getPay() {
            return pay;
        }

        @Override
        public String toString() {
            return "Payslip[name=" + name
                    + ", type=" + type
                    + ", pay=" + pay + "]";
        }
    }

    public static void main(String[] args) {
        Staff[] staffMembers = {
                new FullTime("Asha", 50000),
                new PartTime("Ravi", 80, 300),
                new Intern("Neha", 15000)
        };

        Payslip[] payslips = new Payslip[staffMembers.length];

        long totalPay = 0;
        Payslip topEarner = null;

        for (int index = 0; index < staffMembers.length; index++) {
            Payslip payslip = new Payslip(staffMembers[index]);
            payslips[index] = payslip;

            totalPay += payslip.getPay();

            if (topEarner == null
                    || payslip.getPay() > topEarner.getPay()) {
                topEarner = payslip;
            }
        }

        for (Payslip payslip : payslips) {
            System.out.println(payslip);
        }

        System.out.println("Total " + totalPay);

        if (topEarner != null) {
            System.out.println("top earner " + topEarner.getName());
        }
    }
}