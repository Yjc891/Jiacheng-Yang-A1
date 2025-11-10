public class AssignmentOne {
    public static void main(String[] args) {
        // Part 3 – Using classes and objects
        System.out.println("Part 3 – Using classes and objects");
        
        // 创建三个 GeneralPractitioner 对象 - 使用5个参数
        GeneralPractitioner gp1 = new GeneralPractitioner(101, "张明医生", "家庭医学科", true, 25);
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "李华医生", "初级保健科", false, 30);
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "王芳医生", "社区健康中心", true, 20);
        
        // 创建两个 Cardiologist 对象
        Cardiologist cardio1 = new Cardiologist(201, "刘伟医生", "心脏病科", "介入心脏病学", true);
        Cardiologist cardio2 = new Cardiologist(202, "陈静医生", "心脏外科", "心脏电生理学", false);
        
        // 打印所有健康专业人士的详细信息
        System.out.println("=== 打印所有健康专业人士详情 ===");
        gp1.printDetails();
        gp2.printDetails();
        gp3.printDetails();
        cardio1.printDetails();
        cardio2.printDetails();
        
        System.out.println("---");
    }
}