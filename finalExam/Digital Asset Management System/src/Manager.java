public class Manager {
    //소유한 디지털 자산
    private int totalPhoneCnt = 0;
    private int totalTabletCnt = 0;
    private int totalLaptopCnt = 0;
    private int totalAiCnt = 0;

    public void giveAsset(Student student) {
        int[] studentsAssets = student.getDeivceNum();
        int phoneCnt = studentsAssets[0];
        int tabletCnt = studentsAssets[1];
        int laptopCnt = studentsAssets[2];
        int aiCnt = studentsAssets[3];

        //디지털 자산 돌려주기

        //시험 중 판단 코드 작성해야함.

        student.setCurrentDeviceNum(-phoneCnt, -tabletCnt, -laptopCnt, -aiCnt);
    }
}
