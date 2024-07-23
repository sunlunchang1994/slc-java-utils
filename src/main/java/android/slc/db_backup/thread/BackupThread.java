package android.slc.db_backup.thread;

import android.slc.db_backup.entity.BackupDTO;
import android.slc.db_backup.factory.BackUpHandlerFactory;
import android.slc.db_backup.factory.BackupHandler;

public class BackupThread implements Runnable{

    BackupDTO backupDTO;

    public BackupThread() {
    }

    public BackupThread(BackupDTO backupDTO) {
        this.backupDTO = backupDTO;
    }

    @Override
    public void run() {
        BackupHandler backUpHandler = BackUpHandlerFactory.getBackUpHandler(backupDTO);
        backUpHandler.backup(backupDTO);
    }

}
