package android.slc.db_backup.factory.impl;

import android.slc.db_backup.constant.Command;
import android.slc.db_backup.entity.BackupDTO;
import android.slc.db_backup.factory.BackupHandler;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.RuntimeUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.log.Log;
import org.apache.commons.collections4.IteratorUtils;
import org.apache.commons.lang3.StringUtils;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MySQLBackupHandler implements BackupHandler {

    @Override
    public void backup(BackupDTO backupDTO) {
        Log.get().info("开始执行{}的定时任务..", backupDTO.toString());
        if (backupDTO.isCheckLocation()) {
            File dir = new File(backupDTO.getLocation());
            if (!dir.exists()) {
                Log.get().info("目录不存在，创建目录..");
                dir.mkdirs();
            }
        }
        String file = backupDTO.getLocation() + File.separator + backupDTO.getDb() + DateUtil.format(new Date(), "_yyyyMMdd_HHmmss") + ".sql";
        String command = StrUtil.trim(Command.MYSQL_COMMAND
                .replaceAll("#\\{execBasePath}", StrUtil.emptyToDefault(backupDTO.getExecBasePath(), ""))
                .replaceAll("#\\{ip}", backupDTO.getIp())
                .replaceAll("#\\{port}", backupDTO.getPort())
                .replaceAll("#\\{username}", backupDTO.getUsername())
                .replaceAll("#\\{password}", backupDTO.getPassword())
                .replaceAll("#\\{db}", backupDTO.getDb())
                .replaceAll("#\\{file}", file));
        Log.get().info(command);
        try {
            List<String> stringList = RuntimeUtil.execForLines(command);
            CollectionUtil.forEach(stringList, new CollUtil.Consumer<String>() {
                @Override
                public void accept(String value, int index) {
                    Log.get().info(value);
                }
            });
        } catch (Exception e) {
            Log.get().error("发生异常：", e);
        }
        Log.get().info("备份结束..");

    }
}
