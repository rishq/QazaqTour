package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.location.Location;
import ch.qos.logback.core.joran.action.Action;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fe20 implements zd20, xj20, j33, iys, wk6 {
    public final /* synthetic */ byte b;
    public Object c;

    public fe20(float f, float f2, af1 af1Var) {
        this.b = (byte) 0;
        int[] iArr = xd20.a;
        this.c = new q3y(af1Var != null ? new c6j(f, f2, af1Var) : new c6j(f, f2));
    }

    public static void a(q0e q0eVar) {
        SQLiteDatabase sQLiteDatabase = q0eVar.b;
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
    }

    public static evt d(q0e q0eVar) {
        HashMap map = new HashMap(2);
        map.put("work_spec_id", new o5y(1, 1, "work_spec_id", "TEXT", null, true));
        map.put("prerequisite_id", new o5y(2, 1, "prerequisite_id", "TEXT", null, true));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new p5y("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        hashSet.add(new p5y("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new q5y("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        hashSet2.add(new q5y("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
        r5y r5yVar = new r5y("Dependency", map, hashSet, hashSet2);
        r5y r5yVarA = r5y.a(q0eVar, "Dependency");
        if (!r5yVar.equals(r5yVarA)) {
            return new evt((byte) 1, n830.f("Dependency(androidx.work.impl.model.Dependency).\n Expected:\n", r5yVar, "\n Found:\n", r5yVarA), false);
        }
        HashMap map2 = new HashMap(30);
        map2.put("id", new o5y(1, 1, "id", "TEXT", null, true));
        map2.put("state", new o5y(0, 1, "state", "INTEGER", null, true));
        map2.put("worker_class_name", new o5y(0, 1, "worker_class_name", "TEXT", null, true));
        map2.put("input_merger_class_name", new o5y(0, 1, "input_merger_class_name", "TEXT", null, true));
        map2.put("input", new o5y(0, 1, "input", "BLOB", null, true));
        map2.put("output", new o5y(0, 1, "output", "BLOB", null, true));
        map2.put("initial_delay", new o5y(0, 1, "initial_delay", "INTEGER", null, true));
        map2.put("interval_duration", new o5y(0, 1, "interval_duration", "INTEGER", null, true));
        map2.put("flex_duration", new o5y(0, 1, "flex_duration", "INTEGER", null, true));
        map2.put("run_attempt_count", new o5y(0, 1, "run_attempt_count", "INTEGER", null, true));
        map2.put("backoff_policy", new o5y(0, 1, "backoff_policy", "INTEGER", null, true));
        map2.put("backoff_delay_duration", new o5y(0, 1, "backoff_delay_duration", "INTEGER", null, true));
        map2.put("last_enqueue_time", new o5y(0, 1, "last_enqueue_time", "INTEGER", "-1", true));
        map2.put("minimum_retention_duration", new o5y(0, 1, "minimum_retention_duration", "INTEGER", null, true));
        map2.put("schedule_requested_at", new o5y(0, 1, "schedule_requested_at", "INTEGER", null, true));
        map2.put("run_in_foreground", new o5y(0, 1, "run_in_foreground", "INTEGER", null, true));
        map2.put("out_of_quota_policy", new o5y(0, 1, "out_of_quota_policy", "INTEGER", null, true));
        map2.put("period_count", new o5y(0, 1, "period_count", "INTEGER", "0", true));
        map2.put("generation", new o5y(0, 1, "generation", "INTEGER", "0", true));
        map2.put("next_schedule_time_override", new o5y(0, 1, "next_schedule_time_override", "INTEGER", "9223372036854775807", true));
        map2.put("next_schedule_time_override_generation", new o5y(0, 1, "next_schedule_time_override_generation", "INTEGER", "0", true));
        map2.put("stop_reason", new o5y(0, 1, "stop_reason", "INTEGER", "-256", true));
        map2.put("required_network_type", new o5y(0, 1, "required_network_type", "INTEGER", null, true));
        map2.put("requires_charging", new o5y(0, 1, "requires_charging", "INTEGER", null, true));
        map2.put("requires_device_idle", new o5y(0, 1, "requires_device_idle", "INTEGER", null, true));
        map2.put("requires_battery_not_low", new o5y(0, 1, "requires_battery_not_low", "INTEGER", null, true));
        map2.put("requires_storage_not_low", new o5y(0, 1, "requires_storage_not_low", "INTEGER", null, true));
        map2.put("trigger_content_update_delay", new o5y(0, 1, "trigger_content_update_delay", "INTEGER", null, true));
        map2.put("trigger_max_content_delay", new o5y(0, 1, "trigger_max_content_delay", "INTEGER", null, true));
        map2.put("content_uri_triggers", new o5y(0, 1, "content_uri_triggers", "BLOB", null, true));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new q5y("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
        hashSet4.add(new q5y("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
        r5y r5yVar2 = new r5y("WorkSpec", map2, hashSet3, hashSet4);
        r5y r5yVarA2 = r5y.a(q0eVar, "WorkSpec");
        if (!r5yVar2.equals(r5yVarA2)) {
            return new evt((byte) 1, n830.f("WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n", r5yVar2, "\n Found:\n", r5yVarA2), false);
        }
        HashMap map3 = new HashMap(2);
        map3.put("tag", new o5y(1, 1, "tag", "TEXT", null, true));
        map3.put("work_spec_id", new o5y(2, 1, "work_spec_id", "TEXT", null, true));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new p5y("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new q5y("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        r5y r5yVar3 = new r5y("WorkTag", map3, hashSet5, hashSet6);
        r5y r5yVarA3 = r5y.a(q0eVar, "WorkTag");
        if (!r5yVar3.equals(r5yVarA3)) {
            return new evt((byte) 1, n830.f("WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n", r5yVar3, "\n Found:\n", r5yVarA3), false);
        }
        HashMap map4 = new HashMap(3);
        map4.put("work_spec_id", new o5y(1, 1, "work_spec_id", "TEXT", null, true));
        map4.put("generation", new o5y(2, 1, "generation", "INTEGER", "0", true));
        map4.put("system_id", new o5y(0, 1, "system_id", "INTEGER", null, true));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new p5y("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        r5y r5yVar4 = new r5y("SystemIdInfo", map4, hashSet7, new HashSet(0));
        r5y r5yVarA4 = r5y.a(q0eVar, "SystemIdInfo");
        if (!r5yVar4.equals(r5yVarA4)) {
            return new evt((byte) 1, n830.f("SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n", r5yVar4, "\n Found:\n", r5yVarA4), false);
        }
        HashMap map5 = new HashMap(2);
        map5.put("name", new o5y(1, 1, "name", "TEXT", null, true));
        map5.put("work_spec_id", new o5y(2, 1, "work_spec_id", "TEXT", null, true));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new p5y("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new q5y("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        r5y r5yVar5 = new r5y("WorkName", map5, hashSet8, hashSet9);
        r5y r5yVarA5 = r5y.a(q0eVar, "WorkName");
        if (!r5yVar5.equals(r5yVarA5)) {
            return new evt((byte) 1, n830.f("WorkName(androidx.work.impl.model.WorkName).\n Expected:\n", r5yVar5, "\n Found:\n", r5yVarA5), false);
        }
        HashMap map6 = new HashMap(2);
        map6.put("work_spec_id", new o5y(1, 1, "work_spec_id", "TEXT", null, true));
        map6.put("progress", new o5y(0, 1, "progress", "BLOB", null, true));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new p5y("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        r5y r5yVar6 = new r5y("WorkProgress", map6, hashSet10, new HashSet(0));
        r5y r5yVarA6 = r5y.a(q0eVar, "WorkProgress");
        if (!r5yVar6.equals(r5yVarA6)) {
            return new evt((byte) 1, n830.f("WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n", r5yVar6, "\n Found:\n", r5yVarA6), false);
        }
        HashMap map7 = new HashMap(2);
        map7.put(Action.KEY_ATTRIBUTE, new o5y(1, 1, Action.KEY_ATTRIBUTE, "TEXT", null, true));
        map7.put("long_value", new o5y(0, 1, "long_value", "INTEGER", null, false));
        r5y r5yVar7 = new r5y("Preference", map7, new HashSet(0), new HashSet(0));
        r5y r5yVarA7 = r5y.a(q0eVar, "Preference");
        return !r5yVar7.equals(r5yVarA7) ? new evt((byte) 1, n830.f("Preference(androidx.work.impl.model.Preference).\n Expected:\n", r5yVar7, "\n Found:\n", r5yVarA7), false) : new evt((byte) 1, null, true);
    }

    public static fe20 e(hz50 hz50Var) {
        return new fe20(new vp40((Object) hz50Var, (byte) 12), (byte) 10);
    }

    @Override // defpackage.zd20, defpackage.wd20
    public boolean b() {
        return false;
    }

    @Override // defpackage.wd20
    public long c(af1 af1Var, af1 af1Var2, af1 af1Var3) {
        return ((q3y) this.c).c(af1Var, af1Var2, af1Var3);
    }

    public List f(CharSequence charSequence) {
        charSequence.getClass();
        Iterator itD = ((zz50) this.c).d(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            yz50 yz50Var = (yz50) itD;
            if (!yz50Var.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) yz50Var.next());
        }
    }

    public void g(int i, Object obj, zg60 zg60Var) {
        yk50 yk50Var = (yk50) this.c;
        yk50Var.m(i, 3);
        zg60Var.g((lb50) obj, yk50Var.a);
        yk50Var.m(i, 4);
    }

    public void h(int i, Object obj, zg60 zg60Var) {
        lb50 lb50Var = (lb50) obj;
        yk50 yk50Var = (yk50) this.c;
        yk50Var.o((i << 3) | 2);
        yk50Var.o(lb50Var.b(zg60Var));
        zg60Var.g(lb50Var, yk50Var.a);
    }

    @Override // defpackage.wk6
    public Object l(Task task) {
        switch (this.b) {
            case 7:
                hey heyVar = (hey) this.c;
                if (task.isSuccessful()) {
                    heyVar.d((Location) task.getResult());
                    return null;
                }
                Exception exception = task.getException();
                Objects.requireNonNull(exception);
                heyVar.c(exception);
                return null;
            default:
                k930 k930Var = (k930) this.c;
                if (task.isSuccessful() || task.isCanceled()) {
                    return task;
                }
                Exception exception2 = task.getException();
                if (!(exception2 instanceof ApiException)) {
                    return task;
                }
                int i = ((ApiException) exception2).b.b;
                if (i == 43001 || i == 43002 || i == 43003 || i == 17) {
                    return ((rt60) k930Var.d).getAppSetIdInfo();
                }
                if (i == 43000) {
                    return Tasks.c(new Exception("Failed to get app set ID due to an internal error. Please try again later."));
                }
                return i != 15 ? task : Tasks.c(new Exception("The operation to get app set ID timed out. Please try again later."));
        }
    }

    @Override // defpackage.j33
    public void l0(ConnectionResult connectionResult) {
        ((s4o) this.c).l0(connectionResult);
    }

    @Override // defpackage.wd20
    public af1 m(af1 af1Var, af1 af1Var2, af1 af1Var3) {
        return ((q3y) this.c).m(af1Var, af1Var2, af1Var3);
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        switch (this.b) {
            case 5:
                ((jq60) mh1Var).c(new ym60((Object) heyVar, (byte) 1), (e140) this.c);
                break;
            case 6:
                ((zg50) mh1Var).d((LastLocationRequest) this.c, heyVar);
                break;
            default:
                ((d270) ((zg50) mh1Var).getService()).E3((LocationSettingsRequest) this.c, new v450(heyVar, (byte) 0));
                break;
        }
    }

    @Override // defpackage.wd20
    public af1 o(long j, af1 af1Var, af1 af1Var2, af1 af1Var3) {
        return ((q3y) this.c).o(j, af1Var, af1Var2, af1Var3);
    }

    @Override // defpackage.wd20
    public af1 u(long j, af1 af1Var, af1 af1Var2, af1 af1Var3) {
        return ((q3y) this.c).u(j, af1Var, af1Var2, af1Var3);
    }

    @Override // defpackage.xj20
    public Function0 v(b2 b2Var) {
        return u9z.c(b2Var, (m7i) this.c);
    }

    public /* synthetic */ fe20(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public fe20(yk50 yk50Var) {
        this.b = (byte) 9;
        Charset charset = ex50.a;
        this.c = yk50Var;
        yk50Var.a = this;
    }

    public fe20(l8i l8iVar) {
        this.b = (byte) 1;
        this.c = l8iVar.getLifecycle();
    }
}
