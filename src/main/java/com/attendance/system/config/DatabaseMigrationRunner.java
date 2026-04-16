package com.attendance.system.config;

import java.util.List;
import java.util.Locale;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseMigrationRunner implements CommandLineRunner {

    private final JdbcTemplate jdbcTemplate;

    public DatabaseMigrationRunner(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(String... args) {
        if (!isMySqlDatabase()) {
            return;
        }
        repairForeignKey("leave_request", "student_id");
        repairForeignKey("attendance", "student_id");
        createNotificationTableIfMissing();
    }

    private boolean isMySqlDatabase() {
        String databaseName = jdbcTemplate.execute(
                (ConnectionCallback<String>) connection -> connection.getMetaData().getDatabaseProductName());
        return databaseName != null && databaseName.toLowerCase(Locale.ROOT).contains("mysql");
    }

    private void repairForeignKey(String tableName, String columnName) {
        List<String> constraintNames = jdbcTemplate.queryForList(
                "select constraint_name from information_schema.key_column_usage " +
                        "where table_schema = database() and table_name = ? and column_name = ? " +
                        "and referenced_table_name is not null and referenced_table_name <> 'app_user'",
                String.class,
                tableName,
                columnName);

        for (String constraintName : constraintNames) {
            jdbcTemplate.execute("alter table " + tableName + " drop foreign key " + constraintName);
        }

        Integer count = jdbcTemplate.queryForObject(
                "select count(*) from information_schema.key_column_usage " +
                        "where table_schema = database() and table_name = ? and column_name = ? " +
                        "and referenced_table_name = 'app_user'",
                Integer.class,
                tableName,
                columnName);

        if (count != null && count == 0) {
            jdbcTemplate.execute("alter table " + tableName +
                    " add constraint fk_" + tableName + "_" + columnName +
                    " foreign key (" + columnName + ") references app_user(id)");
        }
    }

    private void createNotificationTableIfMissing() {
        jdbcTemplate.execute("create table if not exists app_notification (" +
                "id bigint not null auto_increment, " +
                "message varchar(255), " +
                "sent_at datetime(6), " +
                "read_flag bit not null, " +
                "student_id bigint, " +
                "primary key (id), " +
                "constraint fk_app_notification_student foreign key (student_id) references app_user(id)" +
                ") engine=InnoDB");
    }
}