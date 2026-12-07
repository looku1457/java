public class Inspector {
    //회수 한 디지털 자산
    int totalPhoneCnt = 0;
    int totalTabletCnt = 0;
    int totalLaptopCnt = 0;
    int totalAiCnt = 0;

    //회수
    public void confiscate(Student student) {
        int[] devices = student.getCurrentDeviceNum();
        student.setCurrentDeviceNum(devices[0], devices[1], devices[2], devices[3]);

        totalPhoneCnt += devices[0];
        totalTabletCnt += devices[1];
        totalLaptopCnt += devices[2];
        totalAiCnt += devices[3];
    }

    public void giveAssetToManager(Manager manager) {
        manager.setTotalDevice(totalPhoneCnt, totalTabletCnt, totalLaptopCnt, totalAiCnt);
        totalPhoneCnt = 0;
        totalTabletCnt = 0;
        totalLaptopCnt = 0;
        totalAiCnt = 0;
    }
}
