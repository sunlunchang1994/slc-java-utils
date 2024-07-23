package android.slc.db_backup.config;

/*
import android.slc.db_backup.entity.BackupDTO;
import android.slc.db_backup.properties.BackupProperties;
import android.slc.db_backup.thread.BackupThread;
import cn.hutool.log.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.config.CronTask;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;

import java.util.List;
import java.util.Objects;

@Configuration
@EnableScheduling
public class AutoBackupTaskConfig implements SchedulingConfigurer {
    @Autowired
    BackupProperties backupProperties;
    
    @Override
    public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
        List<BackupDTO> backupTaskList = backupProperties.getTaskList();
        for (BackupDTO backupDTO : backupTaskList) {
            //是否启用
            if(Objects.equals(backupDTO.getEnable(),"Y")){
                String cron = backupDTO.getCron();
                BackupThread backupThread = new BackupThread(backupDTO);
                //是否程序启动时运行
                if(Objects.equals(backupDTO.getRunAtStartUp(),"Y")){
                    Log.get().info("{}启动时运行..",backupDTO.toString());
                    backupThread.run();
                }
                //注册定时任务
                CronTask cronTask=new CronTask(backupThread,cron);
                taskRegistrar.addCronTask(cronTask);
            }
        }
    }
}
*/