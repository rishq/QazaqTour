package defpackage;

import android.database.Cursor;
import androidx.work.OverwritingInputMerger;
import com.qazaqtour.infra.map.data.offline.DatabaseOfflineTileCache;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t3l extends r3l {
    public static final t3l d = new t3l(11, 12, 0);
    public static final t3l e = new t3l(12, 13, 1);
    public static final t3l f = new t3l(15, 16, 2);
    public static final t3l g = new t3l(16, 17, 3);
    public static final t3l h = new t3l(1, 2, 4);
    public static final t3l i = new t3l(3, 4, 5);
    public static final t3l j = new t3l(4, 5, 6);
    public static final t3l k = new t3l(6, 7, 7);
    public static final t3l l = new t3l(7, 8, 8);
    public static final t3l m = new t3l(8, 9, 9);
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3l() {
        super(19, 20);
        this.c = (byte) 21;
    }

    public static int c(q0e q0eVar) throws IOException {
        Cursor cursorQ = q0eVar.q("SELECT LAYER_UID, X, Y, ZOOM FROM STORE_TILE");
        while (cursorQ.moveToNext()) {
            try {
                y.e("DbOTC.GreenDAOMigration", "StoreTile - " + cursorQ.getString(0) + ServerSentEventKt.SPACE + cursorQ.getInt(1) + ServerSentEventKt.SPACE + cursorQ.getInt(2) + ServerSentEventKt.SPACE + cursorQ.getInt(3));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(cursorQ, th);
                    throw th2;
                }
            }
        }
        int count = cursorQ.getCount();
        cursorQ.close();
        return count;
    }

    @Override // defpackage.r3l
    public final void a(q0e q0eVar) throws IOException {
        String str;
        switch (this.c) {
            case 0:
                q0eVar.getClass();
                q0eVar.g("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
                break;
            case 1:
                q0eVar.getClass();
                q0eVar.g("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
                q0eVar.g("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
                break;
            case 2:
                q0eVar.getClass();
                q0eVar.g("DELETE FROM SystemIdInfo WHERE work_spec_id IN (SELECT work_spec_id FROM SystemIdInfo LEFT JOIN WorkSpec ON work_spec_id = id WHERE WorkSpec.id IS NULL)");
                q0eVar.g("ALTER TABLE `WorkSpec` ADD COLUMN `generation` INTEGER NOT NULL DEFAULT 0");
                q0eVar.g("CREATE TABLE IF NOT EXISTS `_new_SystemIdInfo` (\n            `work_spec_id` TEXT NOT NULL, \n            `generation` INTEGER NOT NULL DEFAULT 0, \n            `system_id` INTEGER NOT NULL, \n            PRIMARY KEY(`work_spec_id`, `generation`), \n            FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) \n                ON UPDATE CASCADE ON DELETE CASCADE )");
                q0eVar.g("INSERT INTO `_new_SystemIdInfo` (`work_spec_id`,`system_id`) SELECT `work_spec_id`,`system_id` FROM `SystemIdInfo`");
                q0eVar.g("DROP TABLE `SystemIdInfo`");
                q0eVar.g("ALTER TABLE `_new_SystemIdInfo` RENAME TO `SystemIdInfo`");
                break;
            case 3:
                q0eVar.getClass();
                q0eVar.g(ndx.c("UPDATE WorkSpec\n                SET input_merger_class_name = '" + OverwritingInputMerger.class.getName() + "'\n                WHERE input_merger_class_name IS NULL\n                "));
                q0eVar.g("CREATE TABLE IF NOT EXISTS `_new_WorkSpec` (\n                `id` TEXT NOT NULL,\n                `state` INTEGER NOT NULL,\n                `worker_class_name` TEXT NOT NULL,\n                `input_merger_class_name` TEXT NOT NULL,\n                `input` BLOB NOT NULL,\n                `output` BLOB NOT NULL,\n                `initial_delay` INTEGER NOT NULL,\n                `interval_duration` INTEGER NOT NULL,\n                `flex_duration` INTEGER NOT NULL,\n                `run_attempt_count` INTEGER NOT NULL,\n                `backoff_policy` INTEGER NOT NULL,\n                `backoff_delay_duration` INTEGER NOT NULL,\n                `last_enqueue_time` INTEGER NOT NULL,\n                `minimum_retention_duration` INTEGER NOT NULL,\n                `schedule_requested_at` INTEGER NOT NULL,\n                `run_in_foreground` INTEGER NOT NULL,\n                `out_of_quota_policy` INTEGER NOT NULL,\n                `period_count` INTEGER NOT NULL DEFAULT 0,\n                `generation` INTEGER NOT NULL DEFAULT 0,\n                `required_network_type` INTEGER NOT NULL,\n                `requires_charging` INTEGER NOT NULL,\n                `requires_device_idle` INTEGER NOT NULL,\n                `requires_battery_not_low` INTEGER NOT NULL,\n                `requires_storage_not_low` INTEGER NOT NULL,\n                `trigger_content_update_delay` INTEGER NOT NULL,\n                `trigger_max_content_delay` INTEGER NOT NULL,\n                `content_uri_triggers` BLOB NOT NULL,\n                PRIMARY KEY(`id`)\n                )");
                q0eVar.g("INSERT INTO `_new_WorkSpec` (\n            `id`,\n            `state`,\n            `worker_class_name`,\n            `input_merger_class_name`,\n            `input`,\n            `output`,\n            `initial_delay`,\n            `interval_duration`,\n            `flex_duration`,\n            `run_attempt_count`,\n            `backoff_policy`,\n            `backoff_delay_duration`,\n            `last_enqueue_time`,\n            `minimum_retention_duration`,\n            `schedule_requested_at`,\n            `run_in_foreground`,\n            `out_of_quota_policy`,\n            `period_count`,\n            `generation`,\n            `required_network_type`,\n            `requires_charging`,\n            `requires_device_idle`,\n            `requires_battery_not_low`,\n            `requires_storage_not_low`,\n            `trigger_content_update_delay`,\n            `trigger_max_content_delay`,\n            `content_uri_triggers`\n            ) SELECT\n            `id`,\n            `state`,\n            `worker_class_name`,\n            `input_merger_class_name`,\n            `input`,\n            `output`,\n            `initial_delay`,\n            `interval_duration`,\n            `flex_duration`,\n            `run_attempt_count`,\n            `backoff_policy`,\n            `backoff_delay_duration`,\n            `last_enqueue_time`,\n            `minimum_retention_duration`,\n            `schedule_requested_at`,\n            `run_in_foreground`,\n            `out_of_quota_policy`,\n            `period_count`,\n            `generation`,\n            `required_network_type`,\n            `requires_charging`,\n            `requires_device_idle`,\n            `requires_battery_not_low`,\n            `requires_storage_not_low`,\n            `trigger_content_update_delay`,\n            `trigger_max_content_delay`,\n            `content_uri_triggers`\n            FROM `WorkSpec`");
                q0eVar.g("DROP TABLE `WorkSpec`");
                q0eVar.g("ALTER TABLE `_new_WorkSpec` RENAME TO `WorkSpec`");
                q0eVar.g("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at`ON `WorkSpec` (`schedule_requested_at`)");
                q0eVar.g("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON`WorkSpec` (`last_enqueue_time`)");
                break;
            case 4:
                q0eVar.getClass();
                q0eVar.g("\n    CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id`\n    INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
                q0eVar.g("\n    INSERT INTO SystemIdInfo(work_spec_id, system_id)\n    SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo\n    ");
                q0eVar.g("DROP TABLE IF EXISTS alarmInfo");
                q0eVar.g("\n                INSERT OR IGNORE INTO worktag(tag, work_spec_id)\n                SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec\n                ");
                break;
            case 5:
                q0eVar.getClass();
                q0eVar.g("\n    UPDATE workspec SET schedule_requested_at = 0\n    WHERE state NOT IN (2, 3, 5)\n        AND schedule_requested_at = -1\n        AND interval_duration <> 0\n    ");
                break;
            case 6:
                q0eVar.getClass();
                q0eVar.g("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
                q0eVar.g("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
                break;
            case 7:
                q0eVar.getClass();
                q0eVar.g("\n    CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress`\n    BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
                break;
            case 8:
                q0eVar.getClass();
                q0eVar.g("\n    CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec`(`period_start_time`)\n    ");
                break;
            case 9:
                q0eVar.getClass();
                q0eVar.g("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
                break;
            case 10:
                q0eVar.getClass();
                String strL = rr4.l("migrate ", q0eVar.i());
                new s5d((byte) 2);
                gvp gvpVar = new gvp("DbOTC.BundleMigration", strL);
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
                lgjVar.f(gvpVar);
                q0eVar.g("CREATE TABLE IF NOT EXISTS `MAP_LAYER_DOWNLOAD_BUNDLE` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mapLayerDownloadId` INTEGER NOT NULL, `mapBundleKey` TEXT NOT NULL, `status` TEXT NOT NULL, `completionFraction` REAL NOT NULL)");
                q0eVar.g("CREATE INDEX IF NOT EXISTS `index_MAP_LAYER_DOWNLOAD_BUNDLE_mapLayerDownloadId` ON `MAP_LAYER_DOWNLOAD_BUNDLE` (`mapLayerDownloadId`)");
                q0eVar.g("CREATE UNIQUE INDEX IF NOT EXISTS `index_MAP_LAYER_DOWNLOAD_BUNDLE_mapBundleKey` ON `MAP_LAYER_DOWNLOAD_BUNDLE` (`mapBundleKey`)");
                ((ykg) lgjVar.o()).g(gvpVar, new ruw("MAP_LAYER_DOWNLOAD_BUNDLE complete", gvpVar.asSpanRoot()), hvw.a("MAP_LAYER_DOWNLOAD_BUNDLE complete"));
                str = StringsKt.T("") ? null : "";
                if (str != null) {
                    ((ykg) lgjVar.o()).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
                }
                lgjVar.c(gvpVar);
                break;
            case 11:
                q0eVar.getClass();
                String strL2 = rr4.l("migrate ", q0eVar.i());
                new s5d((byte) 2);
                gvp gvpVar2 = new gvp("DbOTC.BundleSizeMigration", strL2);
                aaa aaaVar2 = aaa.b;
                aaaVar2.getClass();
                lgj lgjVar2 = new lgj(new anc(new z(aaaVar2), qfj.INFO), (byte) 0);
                lgjVar2.f(gvpVar2);
                q0eVar.g("ALTER TABLE `MAP_LAYER_DOWNLOAD_BUNDLE` ADD COLUMN `size` INTEGER");
                ((ykg) lgjVar2.o()).g(gvpVar2, new ruw("MAP_LAYER_DOWNLOAD_BUNDLE complete", gvpVar2.asSpanRoot()), hvw.a("MAP_LAYER_DOWNLOAD_BUNDLE complete"));
                str = StringsKt.T("") ? null : "";
                if (str != null) {
                    ((ykg) lgjVar2.o()).g(gvpVar2, new ruw(str, gvpVar2.asSpanRoot()), hvw.a(str));
                }
                lgjVar2.c(gvpVar2);
                break;
            case 12:
                q0eVar.getClass();
                Object obj = DatabaseOfflineTileCache.l;
                String strL3 = rr4.l("migrate ", q0eVar.i());
                new s5d((byte) 2);
                gvp gvpVar3 = new gvp("DbOTC.9-10", strL3);
                aaa aaaVar3 = aaa.b;
                aaaVar3.getClass();
                lgj lgjVar3 = new lgj(new anc(new z(aaaVar3), qfj.INFO), (byte) 0);
                lgjVar3.f(gvpVar3);
                q0eVar.g("CREATE TABLE IF NOT EXISTS `MAP_LAYER_DOWNLOAD_METADATA` (\n    `mapLocalId` INTEGER NOT NULL,\n    `mapDownloadedTimestamp` INTEGER NOT NULL,\n    `lastViewedTimestamp` INTEGER NOT NULL,\n    `styleUID` TEXT NOT NULL,\n    PRIMARY KEY(`mapLocalId`, `styleUID`)\n)");
                String strConcat = strL3.concat(" complete");
                ((ykg) lgjVar3.o()).g(gvpVar3, new ruw(strConcat, gvpVar3.asSpanRoot()), hvw.a(strConcat));
                str = StringsKt.T("") ? null : "";
                if (str != null) {
                    ((ykg) lgjVar3.o()).g(gvpVar3, new ruw(str, gvpVar3.asSpanRoot()), hvw.a(str));
                }
                lgjVar3.c(gvpVar3);
                break;
            case 13:
                q0eVar.getClass();
                String strL4 = rr4.l("migrate ", q0eVar.i());
                new s5d((byte) 2);
                gvp gvpVar4 = new gvp("DbOTC.DownloadIdMigration", strL4);
                aaa aaaVar4 = aaa.b;
                aaaVar4.getClass();
                lgj lgjVar4 = new lgj(new anc(new z(aaaVar4), qfj.INFO), (byte) 0);
                lgjVar4.f(gvpVar4);
                q0eVar.g("ALTER TABLE MAP_LAYER_DOWNLOAD ADD analyticsDownloadId TEXT NOT NULL DEFAULT 'UNKNOWN'");
                q0eVar.g("UPDATE MAP_LAYER_DOWNLOAD SET analyticsDownloadId = random() WHERE analyticsDownloadId = 'UNKNOWN'");
                ((ykg) lgjVar4.o()).g(gvpVar4, new ruw("MAP_LAYER_DOWNLOAD complete", gvpVar4.asSpanRoot()), hvw.a("MAP_LAYER_DOWNLOAD complete"));
                str = StringsKt.T("") ? null : "";
                if (str != null) {
                    ((ykg) lgjVar4.o()).g(gvpVar4, new ruw(str, gvpVar4.asSpanRoot()), hvw.a(str));
                }
                lgjVar4.c(gvpVar4);
                break;
            case 14:
                q0eVar.getClass();
                hvp hvpVar = new hvp("DbOTC.GreenDAOMigration", rr4.l("migrate ", q0eVar.i()));
                hvpVar.e("Found " + c(q0eVar) + " STORE_TILE rows to migrate");
                q0eVar.g("DROP TABLE STORE_TILE");
                q0eVar.g("CREATE TABLE IF NOT EXISTS STORE_TILE (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `LAYER_UID` TEXT NOT NULL, `X` INTEGER NOT NULL, `Y` INTEGER NOT NULL, `ZOOM` INTEGER NOT NULL, `SCALE` INTEGER NOT NULL, `DOWNLOAD_STATUS` INTEGER NOT NULL, `DOWNLOAD_FAILURE` INTEGER NOT NULL, `DOWNLOAD_ATTEMPTS` INTEGER NOT NULL, `IMAGE_DATA` BLOB, `IMAGE_BYTE_COUNT` INTEGER NOT NULL, `CREATED_AT` TEXT, `LAST_ACCESSED_AT` TEXT)");
                q0eVar.g("CREATE UNIQUE INDEX `IDX_STORE_TILE_LAYER_UID_X_Y_ZOOM_SCALE` ON STORE_TILE (`LAYER_UID`, `X`, `Y`, `ZOOM`, `SCALE`)");
                hvpVar.e("STORE_TILE complete");
                hvpVar.e(c(q0eVar) + " STORE_TILE rows after migration");
                q0eVar.g("DROP TABLE MAP_LAYER_DOWNLOAD");
                q0eVar.g("CREATE TABLE IF NOT EXISTS `MAP_LAYER_DOWNLOAD` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `MAP_LOCAL_ID` INTEGER NOT NULL, `LAYER_UID` TEXT NOT NULL, `DOWNLOAD_STATUS` INTEGER NOT NULL, `STORE_TYPE` INTEGER NOT NULL, `TOP_LEFT_LATITUDE` REAL NOT NULL, `TOP_LEFT_LONGITUDE` REAL NOT NULL, `BOTTOM_RIGHT_LATITUDE` REAL NOT NULL, `BOTTOM_RIGHT_LONGITUDE` REAL NOT NULL)");
                q0eVar.g("CREATE UNIQUE INDEX `IDX_MAP_LAYER_DOWNLOAD_MAP_LOCAL_ID_LAYER_UID` ON `MAP_LAYER_DOWNLOAD` (`MAP_LOCAL_ID`, `LAYER_UID`)");
                q0eVar.g("CREATE  INDEX `IDX_MAP_LAYER_DOWNLOAD_DOWNLOAD_STATUS` ON `MAP_LAYER_DOWNLOAD` (`DOWNLOAD_STATUS`)");
                hvpVar.e("MAP_LAYER_DOWNLOAD complete");
                q0eVar.g("DROP TABLE MAP_LAYER_DOWNLOAD_TILE");
                q0eVar.g("CREATE TABLE IF NOT EXISTS `MAP_LAYER_DOWNLOAD_TILE` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `TILE_LOCAL_ID` INTEGER NOT NULL, `MAP_LAYER_DOWNLOAD_LOCAL_ID` INTEGER NOT NULL,\nFOREIGN KEY(`MAP_LAYER_DOWNLOAD_LOCAL_ID`) REFERENCES `MAP_LAYER_DOWNLOAD`(`_id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`TILE_LOCAL_ID`) REFERENCES `STORE_TILE`(`_id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q0eVar.g("CREATE  INDEX `IDX_MAP_LAYER_DOWNLOAD_TILE_TILE_LOCAL_ID_MAP_LAYER_DOWNLOAD_LOCAL_ID` ON `MAP_LAYER_DOWNLOAD_TILE` (`TILE_LOCAL_ID`, `MAP_LAYER_DOWNLOAD_LOCAL_ID`)");
                hvpVar.e("MAP_LAYER_DOWNLOAD_TILE complete");
                hvpVar.b("");
                break;
            case 15:
                q0eVar.getClass();
                String strL5 = rr4.l("migrate ", q0eVar.i());
                new s5d((byte) 2);
                gvp gvpVar5 = new gvp("DbOTC.RemoteIdMigration", strL5);
                aaa aaaVar5 = aaa.b;
                aaaVar5.getClass();
                lgj lgjVar5 = new lgj(new anc(new z(aaaVar5), qfj.INFO), (byte) 0);
                lgjVar5.f(gvpVar5);
                q0eVar.g("ALTER TABLE MAP_LAYER_DOWNLOAD ADD mapRemoteId INTEGER");
                ((ykg) lgjVar5.o()).g(gvpVar5, new ruw("MAP_LAYER_DOWNLOAD complete", gvpVar5.asSpanRoot()), hvw.a("MAP_LAYER_DOWNLOAD complete"));
                str = StringsKt.T("") ? null : "";
                if (str != null) {
                    ((ykg) lgjVar5.o()).g(gvpVar5, new ruw(str, gvpVar5.asSpanRoot()), hvw.a(str));
                }
                lgjVar5.c(gvpVar5);
                break;
            case 16:
                q0eVar.getClass();
                String strL6 = rr4.l("migrate ", q0eVar.i());
                new s5d((byte) 2);
                gvp gvpVar6 = new gvp("DbOTC.RetryCountMigration", strL6);
                aaa aaaVar6 = aaa.b;
                aaaVar6.getClass();
                lgj lgjVar6 = new lgj(new anc(new z(aaaVar6), qfj.INFO), (byte) 0);
                lgjVar6.f(gvpVar6);
                q0eVar.g("ALTER TABLE MAP_LAYER_DOWNLOAD ADD attempts INTEGER NOT NULL DEFAULT 0");
                ((ykg) lgjVar6.o()).g(gvpVar6, new ruw("MAP_LAYER_DOWNLOAD complete", gvpVar6.asSpanRoot()), hvw.a("MAP_LAYER_DOWNLOAD complete"));
                str = StringsKt.T("") ? null : "";
                if (str != null) {
                    ((ykg) lgjVar6.o()).g(gvpVar6, new ruw(str, gvpVar6.asSpanRoot()), hvw.a(str));
                }
                lgjVar6.c(gvpVar6);
                break;
            case 17:
                q0eVar.g("CREATE TABLE IF NOT EXISTS `_new_WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
                q0eVar.g("INSERT INTO `_new_WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) SELECT `id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers` FROM `WorkSpec`");
                q0eVar.g("DROP TABLE `WorkSpec`");
                q0eVar.g("ALTER TABLE `_new_WorkSpec` RENAME TO `WorkSpec`");
                q0eVar.g("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
                q0eVar.g("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
                break;
            case 18:
                q0eVar.g("CREATE TABLE IF NOT EXISTS `_new_WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
                q0eVar.g("INSERT INTO `_new_WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) SELECT `id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers` FROM `WorkSpec`");
                q0eVar.g("DROP TABLE `WorkSpec`");
                q0eVar.g("ALTER TABLE `_new_WorkSpec` RENAME TO `WorkSpec`");
                q0eVar.g("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
                q0eVar.g("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
                break;
            case 19:
                q0eVar.g("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807");
                q0eVar.g("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0");
                break;
            case 20:
                q0eVar.g("ALTER TABLE `WorkSpec` ADD COLUMN `stop_reason` INTEGER NOT NULL DEFAULT -256");
                break;
            default:
                q0eVar.g("CREATE TABLE IF NOT EXISTS `_new_WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
                q0eVar.g("INSERT INTO `_new_WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) SELECT `id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers` FROM `WorkSpec`");
                q0eVar.g("DROP TABLE `WorkSpec`");
                q0eVar.g("ALTER TABLE `_new_WorkSpec` RENAME TO `WorkSpec`");
                q0eVar.g("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
                q0eVar.g("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
                q0eVar.g("UPDATE WorkSpec SET `last_enqueue_time` = -1 WHERE `last_enqueue_time` = 0");
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t3l(int i2, int i3, byte b) {
        super(i2, i3);
        this.c = b;
    }
}
