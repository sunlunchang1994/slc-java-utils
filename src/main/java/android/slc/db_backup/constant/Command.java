package android.slc.db_backup.constant;

public class Command {
    public static final String MYSQL_COMMAND = "#{execBasePath} mysqldump -h#{ip}  -P#{port} -u#{username} -p#{password} --databases #{db}  -r #{file}";
}
