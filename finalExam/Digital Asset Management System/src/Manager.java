public class Manager {
    //소유한 디지털 자산
    private int totalPhoneCnt = 0;
    private int totalTabletCnt = 0;
    private int totalLaptopCnt = 0;
    private int totalAiCnt = 0;

    public void setTotalDevice(int phone, int tablet, int laptop, int ai) {
        totalPhoneCnt += phone;
        totalTabletCnt += tablet;
        totalLaptopCnt += laptop;
        totalAiCnt += ai;
    }

    public void giveAsset(Student student) {
        int[] studentsAssets = student.getDeivceNum();
        int phoneCnt = studentsAssets[0];
        int tabletCnt = studentsAssets[1];
        int laptopCnt = studentsAssets[2];
        int aiCnt = studentsAssets[3];

        //디지털 자산 돌려주기
        if (student.done == true) {
            System.out.println("[매니저] 자산을 돌려줍니다.");
            student.setCurrentDeviceNum(-phoneCnt, -tabletCnt, -laptopCnt, -aiCnt);
        } else {
            System.out.println("[매니저] 학생은 시험 중 입니다.");
        }
}
}
