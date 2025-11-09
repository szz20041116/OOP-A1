import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

/**
 * 主类 - 包含main方法和程序入口
 * 交互式健康服务预约系统
 */
public class AssignmentOne {

    // 存储预约的ArrayList
    private static ArrayList<Appointment> appointments = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    // 预定义的医生列表
    private static ArrayList<HealthProfessional> doctors = new ArrayList<>();

    public static void main(String[] args) {
        initializeDoctors(); // 初始化医生数据
        showMainMenu(); // 显示主菜单
    }

    /**
     * 初始化医生数据
     */
    private static void initializeDoctors() {
        // 创建三个全科医生对象
        doctors.add(new GeneralPractitioner(101, "Dr. Smith", "Family Medicine", 25, true));
        doctors.add(new GeneralPractitioner(102, "Dr. Johnson", "General Practice", 30, false));
        doctors.add(new GeneralPractitioner(103, "Dr. Brown", "Primary Care", 20, true));

        // 创建两个心脏科医生对象
        doctors.add(new Cardiologist(201, "Dr. Wilson", "Cardiology", true, "Advanced"));
        doctors.add(new Cardiologist(202, "Dr. Davis", "Interventional Cardiology", false, "Expert"));

        System.out.println("Doctor data initialization completed！");
    }

    /**
     * 显示主菜单
     */
    private static void showMainMenu() {
        while (true) {
            System.out.println("\n=== Health service reservation system ===");
            System.out.println("1. View all doctors");
            System.out.println("2. Create a new appointment");
            System.out.println("3. View all reservations");
            System.out.println("4. cancel the reservation");
            System.out.println("5. Presentation task requirements section");
            System.out.println("0. Log out");
            System.out.print("Select an option: ");

            int choice = getIntInput();

            switch (choice) {
                case 1:
                    showAllDoctors();
                    break;
                case 2:
                    createNewAppointment();
                    break;
                case 3:
                    showAllAppointments();
                    break;
                case 4:
                    cancelAppointment();
                    break;
                case 5:
                    demonstrateAssignmentRequirements();
                    break;
                case 0:
                    System.out.println("Thank you for using the health service reservation system！");
                    return;
                default:
                    System.out.println("Invalid selection. Try again.");
            }
        }
    }

    /**
     * 显示所有医生信息
     */
    private static void showAllDoctors() {
        System.out.println("\n=== All Doctor Information ===");
        System.out.println("--- Doctors ---");
        for (HealthProfessional doctor : doctors) {
            if (doctor instanceof GeneralPractitioner) {
                ((GeneralPractitioner) doctor).printDetails();
                System.out.println();
            }
        }

        System.out.println("--- Cardiologist ---");
        for (HealthProfessional doctor : doctors) {
            if (doctor instanceof Cardiologist) {
                ((Cardiologist) doctor).printDetails();
                System.out.println();
            }
        }
    }

    /**
     * 创建新预约（交互式）
     */
    private static void createNewAppointment() {
        System.out.println("\n=== Create a new appointment ===");

        // 获取患者信息
        System.out.print("Enter the patient name: ");
        String patientName = scanner.nextLine();

        System.out.print("Enter the patient's phone number: ");
        String patientMobile = scanner.nextLine();

        // 显示可用的时间槽
        System.out.println("\nAvailable time slots:");
        String[] timeSlots = {"08:00", "09:00", "10:00", "11:00", "14:00", "15:00", "16:00"};
        for (int i = 0; i < timeSlots.length; i++) {
            System.out.println((i + 1) + ". " + timeSlots[i]);
        }
        System.out.print("Select a time slot (1-7): ");
        int timeChoice = getIntInput();

        if (timeChoice < 1 || timeChoice > 7) {
            System.out.println("Invalid time selection！");
            return;
        }
        String timeSlot = timeSlots[timeChoice - 1];

        // 显示医生列表供选择
        System.out.println("\nSelect a doctor:");
        for (int i = 0; i < doctors.size(); i++) {
            HealthProfessional doctor = doctors.get(i);
            String type = doctor instanceof GeneralPractitioner ? "Doctor" : "Cardiologist";
            System.out.println((i + 1) + ". " + doctor.getName() + " (" + type + ")");
        }
        System.out.print("Select a doctor (1-" + doctors.size() + "): ");
        int doctorChoice = getIntInput();

        if (doctorChoice < 1 || doctorChoice > doctors.size()) {
            System.out.println("Invalid doctor selection！");
            return;
        }
        HealthProfessional selectedDoctor = doctors.get(doctorChoice - 1);

        // 创建预约
        createAppointment(patientName, patientMobile, timeSlot, selectedDoctor);
    }

    /**
     * 显示所有预约
     */
    private static void showAllAppointments() {
        System.out.println("\n=== All reservations ===");
        printExistingAppointments();
    }

    /**
     * 取消预约（交互式）
     */
    private static void cancelAppointment() {
        System.out.println("\n=== Cancel the reservation ===");

        if (appointments.isEmpty()) {
            System.out.println("No reservations are available to cancel。");
            return;
        }

        System.out.print("Enter the patient's phone number to cancel the appointment: ");
        String mobile = scanner.nextLine();

        cancelBooking(mobile);
    }

    /**
     * 演示作业要求的部分
     */
    private static void demonstrateAssignmentRequirements() {
        // Part 3 – Using classes and objects
        System.out.println("=== Part 3 – Using classes and objects ===");

        // 创建医生对象（使用预定义的）
        GeneralPractitioner gp1 = (GeneralPractitioner) doctors.get(0);
        GeneralPractitioner gp2 = (GeneralPractitioner) doctors.get(1);
        GeneralPractitioner gp3 = (GeneralPractitioner) doctors.get(2);
        Cardiologist cardio1 = (Cardiologist) doctors.get(3);
        Cardiologist cardio2 = (Cardiologist) doctors.get(4);

        // 打印所有健康专业人士的详细信息
        System.out.println("\n--- General Practitioners ---");
        gp1.printDetails();
        System.out.println();
        gp2.printDetails();
        System.out.println();
        gp3.printDetails();

        System.out.println("\n--- Cardiologists ---");
        cardio1.printDetails();
        System.out.println();
        cardio2.printDetails();

        System.out.println("---");

        // Part 5 – Collection of appointments
        System.out.println("\n=== Part 5 – Collection of appointments ===");

        // 清空现有预约，重新创建演示数据
        appointments.clear();

        // 创建预约
        createAppointment("John Doe", "0412345678", "09:00", gp1);
        createAppointment("Jane Smith", "0498765432", "10:30", gp2);
        createAppointment("Bob Wilson", "0432145689", "14:00", cardio1);
        createAppointment("Alice Brown", "0456789123", "11:15", cardio2);

        // 打印现有预约
        System.out.println("\n--- All Appointments ---");
        printExistingAppointments();

        // 取消一个预约
        System.out.println("\n--- Cancelling Appointment ---");
        cancelBooking("0498765432");

        // 再次打印现有预约以展示更新后的集合
        System.out.println("\n--- Updated Appointments ---");
        printExistingAppointments();

        System.out.println("---");

        System.out.println("\nPresentation complete. Press Enter to return to the main menu...");
        scanner.nextLine();
    }

    /**
     * 创建新预约并添加到ArrayList
     * 使用多态处理不同类型的健康专业人士
     */
    public static void createAppointment(String patientName, String patientMobile,
                                         String timeSlot, HealthProfessional doctor) {
        // 验证必需信息
        if (patientName == null || patientName.trim().isEmpty() ||
                patientMobile == null || patientMobile.trim().isEmpty() ||
                timeSlot == null || timeSlot.trim().isEmpty() ||
                doctor == null) {
            System.out.println("Error: All appointment details are required. The appointment was not created.");
            return;
        }

        // 检查时间冲突
        for (Appointment appointment : appointments) {
            if (appointment.getTimeSlot().equals(timeSlot) &&
                    appointment.getSelectedDoctor().equals(doctor)) {
                System.out.println("Error: This doctor is already booked for this time slot!");
                return;
            }
        }

        // 创建新预约
        Appointment newAppointment = new Appointment(patientName, patientMobile, timeSlot, doctor);
        appointments.add(newAppointment);
        System.out.println("成功为 " + patientName + " 创建与 " + doctor.getName() + " 的预约");
    }

    /**
     * 显示ArrayList中的现有预约
     * 如果没有预约，显示消息
     */
    public static void printExistingAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("没有现有预约。");
            return;
        }

        System.out.println("总预约数: " + appointments.size());
        for (int i = 0; i < appointments.size(); i++) {
            System.out.println("\n预约 #" + (i + 1) + ":");
            appointments.get(i).printAppointmentDetails();
        }
    }

    /**
     * 使用患者手机号取消预约
     * 如果手机号不存在，显示错误消息
     */
    public static void cancelBooking(String patientMobile) {
        if (appointments.isEmpty()) {
            System.out.println("No reservations can be canceled。");
            return;
        }

        Iterator<Appointment> iterator = appointments.iterator();
        boolean found = false;

        while (iterator.hasNext()) {
            Appointment appointment = iterator.next();
            if (appointment.getPatientMobile().equals(patientMobile)) {
                System.out.println("Canceling " + appointment.getPatientName() + "reservation");
                iterator.remove();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("错误：未找到手机号为 " + patientMobile + " 的预约");
        } else {
            System.out.println("Reservation canceled successfully.");
        }
    }

    /**
     * 获取整数输入，处理输入错误
     */
    private static int getIntInput() {
        while (true) {
            try {
                int input = Integer.parseInt(scanner.nextLine());
                return input;
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a number: ");
            }
        }
    }
}