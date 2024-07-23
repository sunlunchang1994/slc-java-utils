package android.slc.db_backup;

import android.slc.db_backup.entity.BackupDTO;
import android.slc.db_backup.thread.BackupThread;
import cn.hutool.log.Log;

import java.util.Objects;

/**
 * @author slc
 * @date 2024/7/23
 **/
public class DbBackupUtils {
    public static void main(String[] args) throws InterruptedException {
        BackupDTO backupDTO = new BackupDTO();
        backupDTO.setEnable("Y");
        backupDTO.setType("MySQL");
        backupDTO.setExecBasePath("");
        backupDTO.setIp("192.18.0.174");
        backupDTO.setPort("3306");
        backupDTO.setUsername("root");
        backupDTO.setPassword("123456@jrkj");
        backupDTO.setDb("office-901");
        backupDTO.setLocation("/Users/jrkj");
        exec(backupDTO);
    }
    public static boolean exec(BackupDTO backupDTO) throws InterruptedException {
        if (Objects.equals(backupDTO.getEnable(), "Y")) {
            BackupThread backupThread = new BackupThread(backupDTO);
            //是否程序启动时运行
            Log.get().info("{}启动时运行..", backupDTO.toString());
            backupThread.run();
            Thread.sleep(20000);
            return true;
        }
        return false;
    }
}
