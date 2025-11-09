public class Cardiologist extends HealthProfessional {
    // 特有实例变量 - 区分心脏科医生和全科医生
    private boolean performsSurgery;  // 是否进行手术
    private String certificationLevel;  // 认证级别

    // 默认构造函数
    public Cardiologist() {
        super();  // 调用父类默认构造函数
        this.performsSurgery = false;
        this.certificationLevel = "Basic";
    }

    // 带参数的构造函数
    public Cardiologist(int id, String name, String specialization,
                        boolean performsSurgery, String certificationLevel) {
        super(id, name, specialization);  // 调用父类构造函数
        this.performsSurgery = performsSurgery;
        this.certificationLevel = certificationLevel;
    }

    // 打印健康专业人士详情（重写父类方法）
    public void printDetails() {
        System.out.println("The health professional details are:");
        System.out.println("  Type: Cardiologist");
        System.out.println("  ID: " + getId());
        System.out.println("  Name: " + getName());
        System.out.println("  Specialization: " + getSpecialization());
        System.out.println("  Performs Surgery: " + (performsSurgery ? "Yes" : "No"));
        System.out.println("  Certification Level: " + certificationLevel);
    }

    // 特有方法
    public void performEchocardiogram() {
        System.out.println(getName() + " is performing an echocardiogram.");
    }

    // Getter 和 Setter 方法
    public boolean isPerformsSurgery() {
        return performsSurgery;
    }

    public void setPerformsSurgery(boolean performsSurgery) {
        this.performsSurgery = performsSurgery;
    }

    public String getCertificationLevel() {
        return certificationLevel;
    }

    public void setCertificationLevel(String certificationLevel) {
        this.certificationLevel = certificationLevel;
    }
}