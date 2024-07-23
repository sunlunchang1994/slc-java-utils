package android.slc.db_backup.factory;

import android.slc.db_backup.entity.BackupDb;

public interface BackupHandler {
    void backup(BackupDb backupDb);
}
