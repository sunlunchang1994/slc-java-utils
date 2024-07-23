package android.slc.db_backup.properties;

import android.slc.db_backup.entity.BackupDTO;

import java.util.List;

//yml文件配置
//backup:
//  taskList:
//    - type: MySQL
//      ip: 127.0.0.1
//      db: chat
//      username: root
//      password: 123456
//      location: E:\backup
//      cron: '*/30 * * * * ?'
//      run-at-start-up: Y
//      enable: Y
//    - type: MySQL
//      ip: 127.0.0.1
//      db: house
//      username: root
//      password: 123456
//      location: E:\backup
//      cron: '*/10 * * * * ?'
//      run-at-start-up: N
//      enable: N
//    - type: Oracle
//      db: orcl
//      username: XXNG
//      password: 123456
//      location: dpdata1
//      tablespace: XXNG
//      cron: '*/10 * 12 * * ?'
//      run-at-start-up: N
//      enable: N
/*@Component
@ConfigurationProperties(prefix = "db_backup")
public class BackupProperties {
    private String mysqlBinPath;
    private List<BackupDTO> taskList;

    public String getMysqlBinPath() {
        return mysqlBinPath;
    }

    public void setMysqlBinPath(String mysqlBinPath) {
        this.mysqlBinPath = mysqlBinPath;
    }

    public List<BackupDTO> getTaskList() {
        return taskList;
    }

    public void setTaskList(List<BackupDTO> taskList) {
        this.taskList = taskList;
    }
}*/
