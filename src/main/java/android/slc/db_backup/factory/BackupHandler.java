package android.slc.db_backup.factory;

import android.slc.db_backup.entity.BackupDTO;

public interface BackupHandler {
    void backup(BackupDTO backupDTO);
}
