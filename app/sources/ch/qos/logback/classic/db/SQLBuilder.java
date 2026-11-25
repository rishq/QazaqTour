package ch.qos.logback.classic.db;

import ch.qos.logback.classic.db.names.ColumnName;
import ch.qos.logback.classic.db.names.DBNameResolver;
import ch.qos.logback.classic.db.names.TableName;
import defpackage.d6e;
import defpackage.jwo;

/* JADX INFO: loaded from: classes2.dex */
public class SQLBuilder {
    public static String buildCreateExceptionTableSQL(DBNameResolver dBNameResolver) {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS ");
        sb.append(dBNameResolver.getTableName(TableName.LOGGING_EVENT_EXCEPTION));
        sb.append(" (");
        ColumnName columnName = ColumnName.EVENT_ID;
        jwo.u(dBNameResolver, columnName, sb, " BIGINT NOT NULL, ");
        ColumnName columnName2 = ColumnName.I;
        jwo.u(dBNameResolver, columnName2, sb, " SMALLINT NOT NULL, ");
        sb.append(dBNameResolver.getColumnName(ColumnName.TRACE_LINE));
        sb.append(" VARCHAR(254) NOT NULL, PRIMARY KEY (");
        sb.append(dBNameResolver.getColumnName(columnName));
        sb.append(", ");
        sb.append(dBNameResolver.getColumnName(columnName2));
        sb.append("), FOREIGN KEY (");
        jwo.u(dBNameResolver, columnName, sb, ") REFERENCES ");
        sb.append(dBNameResolver.getTableName(TableName.LOGGING_EVENT));
        sb.append(" (");
        sb.append(dBNameResolver.getColumnName(columnName));
        sb.append(")  ON DELETE CASCADE )");
        return sb.toString();
    }

    public static String buildCreateLoggingEventTableSQL(DBNameResolver dBNameResolver) {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS ");
        sb.append(dBNameResolver.getTableName(TableName.LOGGING_EVENT));
        sb.append(" (");
        jwo.u(dBNameResolver, ColumnName.TIMESTMP, sb, " BIGINT NOT NULL, ");
        jwo.u(dBNameResolver, ColumnName.FORMATTED_MESSAGE, sb, " TEXT NOT NULL, ");
        jwo.u(dBNameResolver, ColumnName.LOGGER_NAME, sb, " VARCHAR(254) NOT NULL, ");
        jwo.u(dBNameResolver, ColumnName.LEVEL_STRING, sb, " VARCHAR(254) NOT NULL, ");
        jwo.u(dBNameResolver, ColumnName.THREAD_NAME, sb, " VARCHAR(254), ");
        jwo.u(dBNameResolver, ColumnName.REFERENCE_FLAG, sb, " SMALLINT, ");
        jwo.u(dBNameResolver, ColumnName.ARG0, sb, " VARCHAR(254), ");
        jwo.u(dBNameResolver, ColumnName.ARG1, sb, " VARCHAR(254), ");
        jwo.u(dBNameResolver, ColumnName.ARG2, sb, " VARCHAR(254), ");
        jwo.u(dBNameResolver, ColumnName.ARG3, sb, " VARCHAR(254), ");
        jwo.u(dBNameResolver, ColumnName.CALLER_FILENAME, sb, " VARCHAR(254), ");
        jwo.u(dBNameResolver, ColumnName.CALLER_CLASS, sb, " VARCHAR(254), ");
        jwo.u(dBNameResolver, ColumnName.CALLER_METHOD, sb, " VARCHAR(254), ");
        jwo.u(dBNameResolver, ColumnName.CALLER_LINE, sb, " CHAR(4), ");
        sb.append(dBNameResolver.getColumnName(ColumnName.EVENT_ID));
        sb.append(" INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT)");
        return sb.toString();
    }

    public static String buildCreatePropertyTableSQL(DBNameResolver dBNameResolver) {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS ");
        sb.append(dBNameResolver.getTableName(TableName.LOGGING_EVENT_PROPERTY));
        sb.append(" (");
        ColumnName columnName = ColumnName.EVENT_ID;
        jwo.u(dBNameResolver, columnName, sb, " BIGINT NOT NULL, ");
        ColumnName columnName2 = ColumnName.MAPPED_KEY;
        jwo.u(dBNameResolver, columnName2, sb, " VARCHAR(254) NOT NULL, ");
        sb.append(dBNameResolver.getColumnName(ColumnName.MAPPED_VALUE));
        sb.append(" VARCHAR(254) NOT NULL, PRIMARY KEY (");
        sb.append(dBNameResolver.getColumnName(columnName));
        sb.append(", ");
        sb.append(dBNameResolver.getColumnName(columnName2));
        sb.append("), FOREIGN KEY (");
        jwo.u(dBNameResolver, columnName, sb, ") REFERENCES ");
        sb.append(dBNameResolver.getTableName(TableName.LOGGING_EVENT));
        sb.append(" (");
        sb.append(dBNameResolver.getColumnName(columnName));
        sb.append(")  ON DELETE CASCADE )");
        return sb.toString();
    }

    public static String buildDeleteExpiredLogsSQL(DBNameResolver dBNameResolver, long j) {
        StringBuilder sb = new StringBuilder("DELETE FROM ");
        sb.append(dBNameResolver.getTableName(TableName.LOGGING_EVENT));
        sb.append(" WHERE ");
        jwo.u(dBNameResolver, ColumnName.TIMESTMP, sb, " <= ");
        return d6e.r(sb, ";", j);
    }

    public static String buildInsertExceptionSQL(DBNameResolver dBNameResolver) {
        StringBuilder sb = new StringBuilder("INSERT INTO ");
        sb.append(dBNameResolver.getTableName(TableName.LOGGING_EVENT_EXCEPTION));
        sb.append(" (");
        jwo.u(dBNameResolver, ColumnName.EVENT_ID, sb, ", ");
        jwo.u(dBNameResolver, ColumnName.I, sb, ", ");
        sb.append(dBNameResolver.getColumnName(ColumnName.TRACE_LINE));
        sb.append(") VALUES (?, ?, ?)");
        return sb.toString();
    }

    public static String buildInsertPropertiesSQL(DBNameResolver dBNameResolver) {
        StringBuilder sb = new StringBuilder("INSERT INTO ");
        sb.append(dBNameResolver.getTableName(TableName.LOGGING_EVENT_PROPERTY));
        sb.append(" (");
        jwo.u(dBNameResolver, ColumnName.EVENT_ID, sb, ", ");
        jwo.u(dBNameResolver, ColumnName.MAPPED_KEY, sb, ", ");
        sb.append(dBNameResolver.getColumnName(ColumnName.MAPPED_VALUE));
        sb.append(") VALUES (?, ?, ?)");
        return sb.toString();
    }

    public static String buildInsertSQL(DBNameResolver dBNameResolver) {
        StringBuilder sb = new StringBuilder("INSERT INTO ");
        sb.append(dBNameResolver.getTableName(TableName.LOGGING_EVENT));
        sb.append(" (");
        jwo.u(dBNameResolver, ColumnName.TIMESTMP, sb, ", ");
        jwo.u(dBNameResolver, ColumnName.FORMATTED_MESSAGE, sb, ", ");
        jwo.u(dBNameResolver, ColumnName.LOGGER_NAME, sb, ", ");
        jwo.u(dBNameResolver, ColumnName.LEVEL_STRING, sb, ", ");
        jwo.u(dBNameResolver, ColumnName.THREAD_NAME, sb, ", ");
        jwo.u(dBNameResolver, ColumnName.REFERENCE_FLAG, sb, ", ");
        jwo.u(dBNameResolver, ColumnName.ARG0, sb, ", ");
        jwo.u(dBNameResolver, ColumnName.ARG1, sb, ", ");
        jwo.u(dBNameResolver, ColumnName.ARG2, sb, ", ");
        jwo.u(dBNameResolver, ColumnName.ARG3, sb, ", ");
        jwo.u(dBNameResolver, ColumnName.CALLER_FILENAME, sb, ", ");
        jwo.u(dBNameResolver, ColumnName.CALLER_CLASS, sb, ", ");
        jwo.u(dBNameResolver, ColumnName.CALLER_METHOD, sb, ", ");
        sb.append(dBNameResolver.getColumnName(ColumnName.CALLER_LINE));
        sb.append(") VALUES (?, ?, ? ,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
        return sb.toString();
    }
}
