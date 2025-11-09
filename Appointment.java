public class Appointment {
    // 实例变量
    private String patientName;
    private String patientMobile;
    private String timeSlot;  // 时间槽，如 "08:00", "10:00", "14:30"
    private HealthProfessional selectedDoctor;  // 使用基类类型实现多态

    // 默认构造函数
    public Appointment() {
        this.patientName = "Unknown";
        this.patientMobile = "0000000000";
        this.timeSlot = "09:00";
        this.selectedDoctor = null;
    }

    // 带参数的构造函数
    public Appointment(String patientName, String patientMobile,
                       String timeSlot, HealthProfessional selectedDoctor) {
        this.patientName = patientName;
        this.patientMobile = patientMobile;
        this.timeSlot = timeSlot;
        this.selectedDoctor = selectedDoctor;
    }

    // 打印所有实例变量
    public void printAppointmentDetails() {
        System.out.println("Appointment Details:");
        System.out.println("  Patient Name: " + patientName);
        System.out.println("  Patient Mobile: " + patientMobile);
        System.out.println("  Time Slot: " + timeSlot);
        System.out.println("  Doctor: " + (selectedDoctor != null ? selectedDoctor.getName() : "Not assigned"));
        if (selectedDoctor != null) {
            System.out.println("  Doctor Type: " + selectedDoctor.getClass().getSimpleName());
        }
    }

    // Getter 和 Setter 方法
    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientMobile() {
        return patientMobile;
    }

    public void setPatientMobile(String patientMobile) {
        this.patientMobile = patientMobile;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public HealthProfessional getSelectedDoctor() {
        return selectedDoctor;
    }

    public void setSelectedDoctor(HealthProfessional selectedDoctor) {
        this.selectedDoctor = selectedDoctor;
    }
}