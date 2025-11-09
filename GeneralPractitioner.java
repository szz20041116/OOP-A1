public class GeneralPractitioner extends HealthProfessional {
    // 特有实例变量 - 区分全科医生和其他健康专业人士
    private int maxPatientsPerDay;  // 每天最大患者数量
    private boolean providesHomeVisits;  // 是否提供上门服务

    // 默认构造函数
    public GeneralPractitioner() {
        super();  // 调用父类默认构造函数
        this.maxPatientsPerDay = 20;
        this.providesHomeVisits = false;
    }

    // 带参数的构造函数
    public GeneralPractitioner(int id, String name, String specialization,
                               int maxPatientsPerDay, boolean providesHomeVisits) {
        super(id, name, specialization);  // 调用父类构造函数
        this.maxPatientsPerDay = maxPatientsPerDay;
        this.providesHomeVisits = providesHomeVisits;
    }

    // 打印健康专业人士详情（重写父类方法）
    public void printDetails() {
        System.out.println("The health professional details are:");
        System.out.println("  Type: General Practitioner");
        System.out.println("  ID: " + getId());
        System.out.println("  Name: " + getName());
        System.out.println("  Specialization: " + getSpecialization());
        System.out.println("  Max Patients Per Day: " + maxPatientsPerDay);
        System.out.println("  Provides Home Visits: " + (providesHomeVisits ? "Yes" : "No"));
    }

    // 特有方法
    public void conductHealthCheck() {
        System.out.println(getName() + " is conducting a general health check.");
    }

    // Getter 和 Setter 方法
    public int getMaxPatientsPerDay() {
        return maxPatientsPerDay;
    }

    public void setMaxPatientsPerDay(int maxPatientsPerDay) {
        this.maxPatientsPerDay = maxPatientsPerDay;
    }

    public boolean isProvidesHomeVisits() {
        return providesHomeVisits;
    }

    public void setProvidesHomeVisits(boolean providesHomeVisits) {
        this.providesHomeVisits = providesHomeVisits;
    }
}