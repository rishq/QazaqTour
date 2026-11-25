package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class x930 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;
    public final Object n;

    public x930(WorkDatabase_Impl workDatabase_Impl) {
        this.a = workDatabase_Impl;
        byte b = 5;
        this.b = new r39(workDatabase_Impl, false, b);
        new p3y(workDatabase_Impl, (byte) 12);
        this.c = new p3y(workDatabase_Impl, HttpConstants.CR);
        this.d = new p3y(workDatabase_Impl, (byte) 14);
        this.e = new p3y(workDatabase_Impl, (byte) 15);
        this.f = new p3y(workDatabase_Impl, (byte) 16);
        this.g = new p3y(workDatabase_Impl, (byte) 17);
        this.h = new p3y(workDatabase_Impl, (byte) 18);
        this.i = new p3y(workDatabase_Impl, (byte) 19);
        this.j = new p3y(workDatabase_Impl, (byte) 4);
        new p3y(workDatabase_Impl, b);
        this.k = new p3y(workDatabase_Impl, (byte) 6);
        this.l = new p3y(workDatabase_Impl, (byte) 7);
        this.m = new p3y(workDatabase_Impl, (byte) 8);
        new p3y(workDatabase_Impl, (byte) 9);
        new p3y(workDatabase_Impl, (byte) 10);
        this.n = new p3y(workDatabase_Impl, (byte) 11);
    }

    public void a(HashMap map) {
        int i;
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            HashMap map2 = new HashMap(999);
            Iterator it = setKeySet.iterator();
            loop0: while (true) {
                i = 0;
                do {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    String str = (String) it.next();
                    map2.put(str, (ArrayList) map.get(str));
                    i++;
                } while (i != 999);
                a(map2);
                map2 = new HashMap(999);
            }
            if (i > 0) {
                a(map2);
                return;
            }
            return;
        }
        StringBuilder sbN = coi.n("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        p45.l(size, sbN);
        sbN.append(")");
        ivt ivtVarA = ivt.a(size, sbN.toString());
        int i2 = 1;
        for (String str2 : setKeySet) {
            if (str2 == null) {
                ivtVarA.t(i2);
            } else {
                ivtVarA.r0(i2, str2);
            }
            i2++;
        }
        Cursor cursorA0 = khg.A0((WorkDatabase_Impl) this.a, ivtVarA, false);
        try {
            int iT = hzg.t(cursorA0, "work_spec_id");
            if (iT == -1) {
                return;
            }
            while (cursorA0.moveToNext()) {
                ArrayList arrayList = (ArrayList) map.get(cursorA0.getString(iT));
                if (arrayList != null) {
                    arrayList.add(z58.a(cursorA0.isNull(0) ? null : cursorA0.getBlob(0)));
                }
            }
        } finally {
            cursorA0.close();
        }
    }

    public void b(HashMap map) {
        int i;
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            HashMap map2 = new HashMap(999);
            Iterator it = setKeySet.iterator();
            loop0: while (true) {
                i = 0;
                do {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    String str = (String) it.next();
                    map2.put(str, (ArrayList) map.get(str));
                    i++;
                } while (i != 999);
                b(map2);
                map2 = new HashMap(999);
            }
            if (i > 0) {
                b(map2);
                return;
            }
            return;
        }
        StringBuilder sbN = coi.n("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        p45.l(size, sbN);
        sbN.append(")");
        ivt ivtVarA = ivt.a(size, sbN.toString());
        int i2 = 1;
        for (String str2 : setKeySet) {
            if (str2 == null) {
                ivtVarA.t(i2);
            } else {
                ivtVarA.r0(i2, str2);
            }
            i2++;
        }
        Cursor cursorA0 = khg.A0((WorkDatabase_Impl) this.a, ivtVarA, false);
        try {
            int iT = hzg.t(cursorA0, "work_spec_id");
            if (iT == -1) {
                return;
            }
            while (cursorA0.moveToNext()) {
                ArrayList arrayList = (ArrayList) map.get(cursorA0.getString(iT));
                if (arrayList != null) {
                    arrayList.add(cursorA0.isNull(0) ? null : cursorA0.getString(0));
                }
            }
        } finally {
            cursorA0.close();
        }
    }

    public void c(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        p3y p3yVar = (p3y) this.c;
        y0e y0eVarB = p3yVar.b();
        if (str == null) {
            y0eVarB.t(1);
        } else {
            y0eVarB.r0(1, str);
        }
        workDatabase_Impl.c();
        try {
            y0eVarB.c();
            workDatabase_Impl.x();
        } finally {
            workDatabase_Impl.t();
            p3yVar.p(y0eVarB);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        if (r8 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0073, code lost:
    
        if (r8 == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(defpackage.yk6 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.kv6
            if (r0 == 0) goto L13
            r0 = r8
            kv6 r0 = (defpackage.kv6) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            kv6 r0 = new kv6
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L3c
            if (r2 == r5) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2e
            defpackage.hzg.W(r8)
            goto L76
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r6
        L34:
            defpackage.hzg.W(r8)
            goto L61
        L38:
            defpackage.hzg.W(r8)
            goto L4c
        L3c:
            defpackage.hzg.W(r8)
            java.lang.Object r8 = r7.l
            w17 r8 = (defpackage.w17) r8
            r0.j = r5
            java.lang.Object r8 = r8.a(r0)
            if (r8 != r1) goto L4c
            goto L75
        L4c:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L69
            java.lang.Object r7 = r7.k
            tuc r7 = (defpackage.tuc) r7
            r0.j = r4
            java.lang.Object r8 = r7.L(r0)
            if (r8 != r1) goto L61
            goto L75
        L61:
            ruc r8 = (defpackage.ruc) r8
            zu6 r7 = new zu6
            r7.<init>(r6, r8, r5)
            return r7
        L69:
            java.lang.Object r7 = r7.j
            ko40 r7 = (defpackage.ko40) r7
            r0.j = r3
            java.lang.Object r8 = defpackage.ko40.w(r7, r0)
            if (r8 != r1) goto L76
        L75:
            return r1
        L76:
            osc r8 = (defpackage.osc) r8
            zu6 r7 = new zu6
            r7.<init>(r8, r6, r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x930.d(yk6):java.lang.Object");
    }

    public ArrayList e() throws Throwable {
        ivt ivtVar;
        ivt ivtVarA = ivt.a(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        ivtVarA.p(1, 200L);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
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
            int iU12 = hzg.u(cursorA0, "backoff_delay_duration");
            int iU13 = hzg.u(cursorA0, "last_enqueue_time");
            int iU14 = hzg.u(cursorA0, "minimum_retention_duration");
            ivtVar = ivtVarA;
            try {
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
                    int i4 = iU13;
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
                    iU13 = i4;
                    i = i3;
                }
                cursorA0.close();
                ivtVar.b();
                return arrayList;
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

    public ArrayList f() throws Throwable {
        ivt ivtVar;
        ivt ivtVarA = ivt.a(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
        ivtVarA.p(1, 20L);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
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
            int iU12 = hzg.u(cursorA0, "backoff_delay_duration");
            int iU13 = hzg.u(cursorA0, "last_enqueue_time");
            int iU14 = hzg.u(cursorA0, "minimum_retention_duration");
            ivtVar = ivtVarA;
            try {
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
                    int i4 = iU13;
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
                    iU13 = i4;
                    i = i3;
                }
                cursorA0.close();
                ivtVar.b();
                return arrayList;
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

    public ArrayList g() throws Throwable {
        ivt ivtVar;
        ivt ivtVarA = ivt.a(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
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
            int iU12 = hzg.u(cursorA0, "backoff_delay_duration");
            int iU13 = hzg.u(cursorA0, "last_enqueue_time");
            int iU14 = hzg.u(cursorA0, "minimum_retention_duration");
            ivtVar = ivtVarA;
            try {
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
                    i = i3;
                    int i4 = iU15;
                    long j7 = cursorA0.getLong(i4);
                    iU15 = i4;
                    int i5 = iU16;
                    boolean z = cursorA0.getInt(i5) != 0;
                    iU16 = i5;
                    int i6 = iU17;
                    vco vcoVarF = jiz.f(cursorA0.getInt(i6));
                    iU17 = i6;
                    int i7 = iU18;
                    int i8 = cursorA0.getInt(i7);
                    iU18 = i7;
                    int i9 = iU19;
                    int i10 = cursorA0.getInt(i9);
                    iU19 = i9;
                    int i11 = iU20;
                    long j8 = cursorA0.getLong(i11);
                    iU20 = i11;
                    int i12 = iU21;
                    int i13 = cursorA0.getInt(i12);
                    iU21 = i12;
                    int i14 = iU22;
                    int i15 = cursorA0.getInt(i14);
                    iU22 = i14;
                    int i16 = iU23;
                    l0n l0nVarE = jiz.e(cursorA0.getInt(i16));
                    iU23 = i16;
                    int i17 = iU24;
                    boolean z2 = cursorA0.getInt(i17) != 0;
                    iU24 = i17;
                    int i18 = iU25;
                    boolean z3 = cursorA0.getInt(i18) != 0;
                    iU25 = i18;
                    int i19 = iU26;
                    boolean z4 = cursorA0.getInt(i19) != 0;
                    iU26 = i19;
                    int i20 = iU27;
                    boolean z5 = cursorA0.getInt(i20) != 0;
                    iU27 = i20;
                    int i21 = iU28;
                    long j9 = cursorA0.getLong(i21);
                    iU28 = i21;
                    int i22 = iU29;
                    long j10 = cursorA0.getLong(i22);
                    iU29 = i22;
                    int i23 = iU30;
                    if (!cursorA0.isNull(i23)) {
                        blob = cursorA0.getBlob(i23);
                    }
                    iU30 = i23;
                    arrayList.add(new t930(string, t830VarG, string2, string3, z58VarA, z58VarA2, j, j2, j3, new a96(l0nVarE, z2, z3, z4, z5, j9, j10, jiz.b(blob)), i2, yy2VarD, j4, j5, j6, j7, z, vcoVarF, i8, i10, j8, i13, i15));
                }
                cursorA0.close();
                ivtVar.b();
                return arrayList;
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

    public ArrayList h() throws Throwable {
        ivt ivtVar;
        ivt ivtVarA = ivt.a(0, "SELECT * FROM workspec WHERE state=1");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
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
            int iU12 = hzg.u(cursorA0, "backoff_delay_duration");
            int iU13 = hzg.u(cursorA0, "last_enqueue_time");
            int iU14 = hzg.u(cursorA0, "minimum_retention_duration");
            ivtVar = ivtVarA;
            try {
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
                    i = i3;
                    int i4 = iU15;
                    long j7 = cursorA0.getLong(i4);
                    iU15 = i4;
                    int i5 = iU16;
                    boolean z = cursorA0.getInt(i5) != 0;
                    iU16 = i5;
                    int i6 = iU17;
                    vco vcoVarF = jiz.f(cursorA0.getInt(i6));
                    iU17 = i6;
                    int i7 = iU18;
                    int i8 = cursorA0.getInt(i7);
                    iU18 = i7;
                    int i9 = iU19;
                    int i10 = cursorA0.getInt(i9);
                    iU19 = i9;
                    int i11 = iU20;
                    long j8 = cursorA0.getLong(i11);
                    iU20 = i11;
                    int i12 = iU21;
                    int i13 = cursorA0.getInt(i12);
                    iU21 = i12;
                    int i14 = iU22;
                    int i15 = cursorA0.getInt(i14);
                    iU22 = i14;
                    int i16 = iU23;
                    l0n l0nVarE = jiz.e(cursorA0.getInt(i16));
                    iU23 = i16;
                    int i17 = iU24;
                    boolean z2 = cursorA0.getInt(i17) != 0;
                    iU24 = i17;
                    int i18 = iU25;
                    boolean z3 = cursorA0.getInt(i18) != 0;
                    iU25 = i18;
                    int i19 = iU26;
                    boolean z4 = cursorA0.getInt(i19) != 0;
                    iU26 = i19;
                    int i20 = iU27;
                    boolean z5 = cursorA0.getInt(i20) != 0;
                    iU27 = i20;
                    int i21 = iU28;
                    long j9 = cursorA0.getLong(i21);
                    iU28 = i21;
                    int i22 = iU29;
                    long j10 = cursorA0.getLong(i22);
                    iU29 = i22;
                    int i23 = iU30;
                    if (!cursorA0.isNull(i23)) {
                        blob = cursorA0.getBlob(i23);
                    }
                    iU30 = i23;
                    arrayList.add(new t930(string, t830VarG, string2, string3, z58VarA, z58VarA2, j, j2, j3, new a96(l0nVarE, z2, z3, z4, z5, j9, j10, jiz.b(blob)), i2, yy2VarD, j4, j5, j6, j7, z, vcoVarF, i8, i10, j8, i13, i15));
                }
                cursorA0.close();
                ivtVar.b();
                return arrayList;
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

    public ArrayList i() {
        ivt ivtVar;
        ivt ivtVarA = ivt.a(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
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
            int iU12 = hzg.u(cursorA0, "backoff_delay_duration");
            int iU13 = hzg.u(cursorA0, "last_enqueue_time");
            int iU14 = hzg.u(cursorA0, "minimum_retention_duration");
            ivtVar = ivtVarA;
            try {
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
                    i = i3;
                    int i4 = iU15;
                    long j7 = cursorA0.getLong(i4);
                    iU15 = i4;
                    int i5 = iU16;
                    boolean z = cursorA0.getInt(i5) != 0;
                    iU16 = i5;
                    int i6 = iU17;
                    vco vcoVarF = jiz.f(cursorA0.getInt(i6));
                    iU17 = i6;
                    int i7 = iU18;
                    int i8 = cursorA0.getInt(i7);
                    iU18 = i7;
                    int i9 = iU19;
                    int i10 = cursorA0.getInt(i9);
                    iU19 = i9;
                    int i11 = iU20;
                    long j8 = cursorA0.getLong(i11);
                    iU20 = i11;
                    int i12 = iU21;
                    int i13 = cursorA0.getInt(i12);
                    iU21 = i12;
                    int i14 = iU22;
                    int i15 = cursorA0.getInt(i14);
                    iU22 = i14;
                    int i16 = iU23;
                    l0n l0nVarE = jiz.e(cursorA0.getInt(i16));
                    iU23 = i16;
                    int i17 = iU24;
                    boolean z2 = cursorA0.getInt(i17) != 0;
                    iU24 = i17;
                    int i18 = iU25;
                    boolean z3 = cursorA0.getInt(i18) != 0;
                    iU25 = i18;
                    int i19 = iU26;
                    boolean z4 = cursorA0.getInt(i19) != 0;
                    iU26 = i19;
                    int i20 = iU27;
                    boolean z5 = cursorA0.getInt(i20) != 0;
                    iU27 = i20;
                    int i21 = iU28;
                    long j9 = cursorA0.getLong(i21);
                    iU28 = i21;
                    int i22 = iU29;
                    long j10 = cursorA0.getLong(i22);
                    iU29 = i22;
                    int i23 = iU30;
                    if (!cursorA0.isNull(i23)) {
                        blob = cursorA0.getBlob(i23);
                    }
                    iU30 = i23;
                    arrayList.add(new t930(string, t830VarG, string2, string3, z58VarA, z58VarA2, j, j2, j3, new a96(l0nVarE, z2, z3, z4, z5, j9, j10, jiz.b(blob)), i2, yy2VarD, j4, j5, j6, j7, z, vcoVarF, i8, i10, j8, i13, i15));
                }
                cursorA0.close();
                ivtVar.b();
                return arrayList;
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

    public t830 j(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        ivt ivtVarA = ivt.a(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            ivtVarA.t(1);
        } else {
            ivtVarA.r0(1, str);
        }
        workDatabase_Impl.b();
        Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVarA, false);
        try {
            t830 t830VarG = null;
            if (cursorA0.moveToFirst()) {
                Integer numValueOf = cursorA0.isNull(0) ? null : Integer.valueOf(cursorA0.getInt(0));
                if (numValueOf != null) {
                    t830VarG = jiz.g(numValueOf.intValue());
                }
            }
            return t830VarG;
        } finally {
            cursorA0.close();
            ivtVarA.b();
        }
    }

    public ArrayList k(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        ivt ivtVarA = ivt.a(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            ivtVarA.t(1);
        } else {
            ivtVarA.r0(1, str);
        }
        workDatabase_Impl.b();
        Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVarA, false);
        try {
            ArrayList arrayList = new ArrayList(cursorA0.getCount());
            while (cursorA0.moveToNext()) {
                arrayList.add(cursorA0.isNull(0) ? null : cursorA0.getString(0));
            }
            return arrayList;
        } finally {
            cursorA0.close();
            ivtVarA.b();
        }
    }

    public ArrayList l(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        ivt ivtVarA = ivt.a(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
        ivtVarA.r0(1, str);
        workDatabase_Impl.b();
        Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVarA, false);
        try {
            ArrayList arrayList = new ArrayList(cursorA0.getCount());
            while (cursorA0.moveToNext()) {
                arrayList.add(cursorA0.isNull(0) ? null : cursorA0.getString(0));
            }
            return arrayList;
        } finally {
            cursorA0.close();
            ivtVarA.b();
        }
    }

    public t930 m(String str) throws Throwable {
        ivt ivtVar;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        ivt ivtVarA = ivt.a(1, "SELECT * FROM workspec WHERE id=?");
        if (str == null) {
            ivtVarA.t(1);
        } else {
            ivtVarA.r0(1, str);
        }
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
            int iU12 = hzg.u(cursorA0, "backoff_delay_duration");
            int iU13 = hzg.u(cursorA0, "last_enqueue_time");
            int iU14 = hzg.u(cursorA0, "minimum_retention_duration");
            ivtVar = ivtVarA;
            try {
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
                t930 t930Var = null;
                byte[] blob = null;
                if (cursorA0.moveToFirst()) {
                    String string = cursorA0.isNull(iU) ? null : cursorA0.getString(iU);
                    t830 t830VarG = jiz.g(cursorA0.getInt(iU2));
                    String string2 = cursorA0.isNull(iU3) ? null : cursorA0.getString(iU3);
                    String string3 = cursorA0.isNull(iU4) ? null : cursorA0.getString(iU4);
                    z58 z58VarA = z58.a(cursorA0.isNull(iU5) ? null : cursorA0.getBlob(iU5));
                    z58 z58VarA2 = z58.a(cursorA0.isNull(iU6) ? null : cursorA0.getBlob(iU6));
                    long j = cursorA0.getLong(iU7);
                    long j2 = cursorA0.getLong(iU8);
                    long j3 = cursorA0.getLong(iU9);
                    int i = cursorA0.getInt(iU10);
                    yy2 yy2VarD = jiz.d(cursorA0.getInt(iU11));
                    long j4 = cursorA0.getLong(iU12);
                    long j5 = cursorA0.getLong(iU13);
                    long j6 = cursorA0.getLong(iU14);
                    long j7 = cursorA0.getLong(iU15);
                    boolean z = cursorA0.getInt(iU16) != 0;
                    vco vcoVarF = jiz.f(cursorA0.getInt(iU17));
                    int i2 = cursorA0.getInt(iU18);
                    int i3 = cursorA0.getInt(iU19);
                    long j8 = cursorA0.getLong(iU20);
                    int i4 = cursorA0.getInt(iU21);
                    int i5 = cursorA0.getInt(iU22);
                    l0n l0nVarE = jiz.e(cursorA0.getInt(iU23));
                    boolean z2 = cursorA0.getInt(iU24) != 0;
                    boolean z3 = cursorA0.getInt(iU25) != 0;
                    boolean z4 = cursorA0.getInt(iU26) != 0;
                    boolean z5 = cursorA0.getInt(iU27) != 0;
                    long j9 = cursorA0.getLong(iU28);
                    long j10 = cursorA0.getLong(iU29);
                    if (!cursorA0.isNull(iU30)) {
                        blob = cursorA0.getBlob(iU30);
                    }
                    t930Var = new t930(string, t830VarG, string2, string3, z58VarA, z58VarA2, j, j2, j3, new a96(l0nVarE, z2, z3, z4, z5, j9, j10, jiz.b(blob)), i, yy2VarD, j4, j5, j6, j7, z, vcoVarF, i2, i3, j8, i4, i5);
                }
                cursorA0.close();
                ivtVar.b();
                return t930Var;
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

    public ArrayList n(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        ivt ivtVarA = ivt.a(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            ivtVarA.t(1);
        } else {
            ivtVarA.r0(1, str);
        }
        workDatabase_Impl.b();
        Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVarA, false);
        try {
            ArrayList arrayList = new ArrayList(cursorA0.getCount());
            while (cursorA0.moveToNext()) {
                String string = cursorA0.isNull(0) ? null : cursorA0.getString(0);
                t830 t830VarG = jiz.g(cursorA0.getInt(1));
                string.getClass();
                t830VarG.getClass();
                r930 r930Var = new r930();
                r930Var.a = string;
                r930Var.b = t830VarG;
                arrayList.add(r930Var);
            }
            return arrayList;
        } finally {
            cursorA0.close();
            ivtVarA.b();
        }
    }

    public void o(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        p3y p3yVar = (p3y) this.l;
        y0e y0eVarB = p3yVar.b();
        y0eVarB.p(1, j);
        if (str == null) {
            y0eVarB.t(2);
        } else {
            y0eVarB.r0(2, str);
        }
        workDatabase_Impl.c();
        try {
            y0eVarB.c();
            workDatabase_Impl.x();
        } finally {
            workDatabase_Impl.t();
            p3yVar.p(y0eVarB);
        }
    }

    public void p(int i, String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        p3y p3yVar = (p3y) this.k;
        y0e y0eVarB = p3yVar.b();
        if (str == null) {
            y0eVarB.t(1);
        } else {
            y0eVarB.r0(1, str);
        }
        y0eVarB.p(2, i);
        workDatabase_Impl.c();
        try {
            y0eVarB.c();
            workDatabase_Impl.x();
        } finally {
            workDatabase_Impl.t();
            p3yVar.p(y0eVarB);
        }
    }

    public void q(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        p3y p3yVar = (p3y) this.h;
        y0e y0eVarB = p3yVar.b();
        y0eVarB.p(1, j);
        if (str == null) {
            y0eVarB.t(2);
        } else {
            y0eVarB.r0(2, str);
        }
        workDatabase_Impl.c();
        try {
            y0eVarB.c();
            workDatabase_Impl.x();
        } finally {
            workDatabase_Impl.t();
            p3yVar.p(y0eVarB);
        }
    }

    public void r(z58 z58Var, String str) throws Throwable {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        p3y p3yVar = (p3y) this.g;
        y0e y0eVarB = p3yVar.b();
        byte[] bArrE = z58.e(z58Var);
        if (bArrE == null) {
            y0eVarB.t(1);
        } else {
            y0eVarB.G0(1, bArrE);
        }
        if (str == null) {
            y0eVarB.t(2);
        } else {
            y0eVarB.r0(2, str);
        }
        workDatabase_Impl.c();
        try {
            y0eVarB.c();
            workDatabase_Impl.x();
        } finally {
            workDatabase_Impl.t();
            p3yVar.p(y0eVarB);
        }
    }

    public void s(t830 t830Var, String str) {
        int i;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        p3y p3yVar = (p3y) this.d;
        y0e y0eVarB = p3yVar.b();
        t830Var.getClass();
        switch (ca30.a[t830Var.ordinal()]) {
            case 1:
                i = 0;
                break;
            case 2:
                i = 1;
                break;
            case 3:
                i = 2;
                break;
            case 4:
                i = 3;
                break;
            case 5:
                i = 4;
                break;
            case 6:
                i = 5;
                break;
            default:
                k530.a();
                return;
        }
        y0eVarB.p(1, i);
        if (str == null) {
            y0eVarB.t(2);
        } else {
            y0eVarB.r0(2, str);
        }
        workDatabase_Impl.c();
        try {
            y0eVarB.c();
            workDatabase_Impl.x();
        } finally {
            workDatabase_Impl.t();
            p3yVar.p(y0eVarB);
        }
    }

    public void t(int i, String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.b();
        p3y p3yVar = (p3y) this.n;
        y0e y0eVarB = p3yVar.b();
        y0eVarB.p(1, i);
        if (str == null) {
            y0eVarB.t(2);
        } else {
            y0eVarB.r0(2, str);
        }
        workDatabase_Impl.c();
        try {
            y0eVarB.c();
            workDatabase_Impl.x();
        } finally {
            workDatabase_Impl.t();
            p3yVar.p(y0eVarB);
        }
    }

    public x930(io6 io6Var, tbb tbbVar, a4y a4yVar, dne dneVar, iek iekVar, iu iuVar, tfj tfjVar, qsb qsbVar, nvb nvbVar, ko40 ko40Var, tuc tucVar, w17 w17Var, k3s k3sVar, g4y g4yVar) {
        io6Var.getClass();
        tbbVar.getClass();
        dneVar.getClass();
        iekVar.getClass();
        tfjVar.getClass();
        qsbVar.getClass();
        nvbVar.getClass();
        k3sVar.getClass();
        g4yVar.getClass();
        this.a = io6Var;
        this.b = tbbVar;
        this.c = a4yVar;
        this.d = dneVar;
        this.e = iekVar;
        this.f = iuVar;
        this.g = tfjVar;
        this.h = qsbVar;
        this.i = nvbVar;
        this.j = ko40Var;
        this.k = tucVar;
        this.l = w17Var;
        this.m = k3sVar;
        this.n = g4yVar;
    }
}
