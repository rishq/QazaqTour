package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import ch.qos.logback.core.CoreConstants;
import defpackage.a96;
import defpackage.hzg;
import defpackage.ivt;
import defpackage.jiz;
import defpackage.k930;
import defpackage.khg;
import defpackage.l0n;
import defpackage.oc9;
import defpackage.ppi;
import defpackage.q3y;
import defpackage.t830;
import defpackage.t930;
import defpackage.tgj;
import defpackage.vco;
import defpackage.x930;
import defpackage.y830;
import defpackage.yy2;
import defpackage.z58;
import defpackage.z930;
import defpackage.zgx;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // androidx.work.Worker
    public final ppi doWork() throws Throwable {
        ivt ivtVar;
        q3y q3yVar;
        k930 k930Var;
        z930 z930Var;
        y830 y830VarD = y830.d(getApplicationContext());
        y830VarD.getClass();
        WorkDatabase workDatabase = y830VarD.c;
        workDatabase.getClass();
        x930 x930VarE = workDatabase.E();
        k930 k930VarC = workDatabase.C();
        z930 z930VarF = workDatabase.F();
        q3y q3yVarB = workDatabase.B();
        zgx zgxVar = y830VarD.b.c;
        long jCurrentTimeMillis = System.currentTimeMillis() - CoreConstants.MILLIS_IN_ONE_DAY;
        x930VarE.getClass();
        ivt ivtVarA = ivt.a(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        ivtVarA.p(1, jCurrentTimeMillis);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) x930VarE.a;
        workDatabase_Impl.b();
        Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVarA, false);
        try {
            int iU = hzg.u(cursorA0, "id");
            int iU2 = hzg.u(cursorA0, "state");
            int iU3 = hzg.u(cursorA0, "worker_class_name");
            int iU4 = hzg.u(cursorA0, "input_merger_class_name");
            int iU5 = hzg.u(cursorA0, "input");
            int iU6 = hzg.u(cursorA0, "output");
            int iU7 = hzg.u(cursorA0, "initial_delay");
            int iU8 = hzg.u(cursorA0, "interval_duration");
            int iU9 = hzg.u(cursorA0, "flex_duration");
            int iU10 = hzg.u(cursorA0, "run_attempt_count");
            int iU11 = hzg.u(cursorA0, "backoff_policy");
            ivtVar = ivtVarA;
            try {
                int iU12 = hzg.u(cursorA0, "backoff_delay_duration");
                int iU13 = hzg.u(cursorA0, "last_enqueue_time");
                int iU14 = hzg.u(cursorA0, "minimum_retention_duration");
                int iU15 = hzg.u(cursorA0, "schedule_requested_at");
                int iU16 = hzg.u(cursorA0, "run_in_foreground");
                int iU17 = hzg.u(cursorA0, "out_of_quota_policy");
                int iU18 = hzg.u(cursorA0, "period_count");
                int iU19 = hzg.u(cursorA0, "generation");
                int iU20 = hzg.u(cursorA0, "next_schedule_time_override");
                int iU21 = hzg.u(cursorA0, "next_schedule_time_override_generation");
                int iU22 = hzg.u(cursorA0, "stop_reason");
                int iU23 = hzg.u(cursorA0, "required_network_type");
                int iU24 = hzg.u(cursorA0, "requires_charging");
                int iU25 = hzg.u(cursorA0, "requires_device_idle");
                int iU26 = hzg.u(cursorA0, "requires_battery_not_low");
                int iU27 = hzg.u(cursorA0, "requires_storage_not_low");
                int iU28 = hzg.u(cursorA0, "trigger_content_update_delay");
                int iU29 = hzg.u(cursorA0, "trigger_max_content_delay");
                int iU30 = hzg.u(cursorA0, "content_uri_triggers");
                int i = iU14;
                ArrayList arrayList = new ArrayList(cursorA0.getCount());
                while (cursorA0.moveToNext()) {
                    byte[] blob = null;
                    String string = cursorA0.isNull(iU) ? null : cursorA0.getString(iU);
                    t830 t830VarG = jiz.g(cursorA0.getInt(iU2));
                    String string2 = cursorA0.isNull(iU3) ? null : cursorA0.getString(iU3);
                    String string3 = cursorA0.isNull(iU4) ? null : cursorA0.getString(iU4);
                    z58 z58VarA = z58.a(cursorA0.isNull(iU5) ? null : cursorA0.getBlob(iU5));
                    z58 z58VarA2 = z58.a(cursorA0.isNull(iU6) ? null : cursorA0.getBlob(iU6));
                    long j = cursorA0.getLong(iU7);
                    long j2 = cursorA0.getLong(iU8);
                    long j3 = cursorA0.getLong(iU9);
                    int i2 = cursorA0.getInt(iU10);
                    yy2 yy2VarD = jiz.d(cursorA0.getInt(iU11));
                    long j4 = cursorA0.getLong(iU12);
                    long j5 = cursorA0.getLong(iU13);
                    int i3 = i;
                    long j6 = cursorA0.getLong(i3);
                    int i4 = iU9;
                    int i5 = iU15;
                    long j7 = cursorA0.getLong(i5);
                    iU15 = i5;
                    int i6 = iU16;
                    boolean z = cursorA0.getInt(i6) != 0;
                    iU16 = i6;
                    int i7 = iU17;
                    vco vcoVarF = jiz.f(cursorA0.getInt(i7));
                    iU17 = i7;
                    int i8 = iU18;
                    int i9 = cursorA0.getInt(i8);
                    iU18 = i8;
                    int i10 = iU19;
                    int i11 = cursorA0.getInt(i10);
                    iU19 = i10;
                    int i12 = iU20;
                    long j8 = cursorA0.getLong(i12);
                    iU20 = i12;
                    int i13 = iU21;
                    int i14 = cursorA0.getInt(i13);
                    iU21 = i13;
                    int i15 = iU22;
                    int i16 = cursorA0.getInt(i15);
                    iU22 = i15;
                    int i17 = iU23;
                    l0n l0nVarE = jiz.e(cursorA0.getInt(i17));
                    iU23 = i17;
                    int i18 = iU24;
                    boolean z2 = cursorA0.getInt(i18) != 0;
                    iU24 = i18;
                    int i19 = iU25;
                    boolean z3 = cursorA0.getInt(i19) != 0;
                    iU25 = i19;
                    int i20 = iU26;
                    boolean z4 = cursorA0.getInt(i20) != 0;
                    iU26 = i20;
                    int i21 = iU27;
                    boolean z5 = cursorA0.getInt(i21) != 0;
                    iU27 = i21;
                    int i22 = iU28;
                    long j9 = cursorA0.getLong(i22);
                    iU28 = i22;
                    int i23 = iU29;
                    long j10 = cursorA0.getLong(i23);
                    iU29 = i23;
                    int i24 = iU30;
                    if (!cursorA0.isNull(i24)) {
                        blob = cursorA0.getBlob(i24);
                    }
                    iU30 = i24;
                    arrayList.add(new t930(string, t830VarG, string2, string3, z58VarA, z58VarA2, j, j2, j3, new a96(l0nVarE, z2, z3, z4, z5, j9, j10, jiz.b(blob)), i2, yy2VarD, j4, j5, j6, j7, z, vcoVarF, i9, i11, j8, i14, i16));
                    iU9 = i4;
                    i = i3;
                }
                cursorA0.close();
                ivtVar.b();
                ArrayList arrayListH = x930VarE.h();
                ArrayList arrayListE = x930VarE.e();
                if (arrayList.isEmpty()) {
                    q3yVar = q3yVarB;
                    k930Var = k930VarC;
                    z930Var = z930VarF;
                } else {
                    tgj tgjVarD = tgj.d();
                    String str = oc9.a;
                    tgjVarD.e(str, "Recently completed work:\n\n");
                    q3yVar = q3yVarB;
                    k930Var = k930VarC;
                    z930Var = z930VarF;
                    tgj.d().e(str, oc9.a(k930Var, z930Var, q3yVar, arrayList));
                }
                if (!arrayListH.isEmpty()) {
                    tgj tgjVarD2 = tgj.d();
                    String str2 = oc9.a;
                    tgjVarD2.e(str2, "Running work:\n\n");
                    tgj.d().e(str2, oc9.a(k930Var, z930Var, q3yVar, arrayListH));
                }
                if (!arrayListE.isEmpty()) {
                    tgj tgjVarD3 = tgj.d();
                    String str3 = oc9.a;
                    tgjVarD3.e(str3, "Enqueued work:\n\n");
                    tgj.d().e(str3, oc9.a(k930Var, z930Var, q3yVar, arrayListE));
                }
                return ppi.a();
            } catch (Throwable th) {
                th = th;
                cursorA0.close();
                ivtVar.b();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            ivtVar = ivtVarA;
        }
    }
}
