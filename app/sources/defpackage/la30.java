package defpackage;

import android.content.Context;
import android.database.Cursor;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class la30 implements Runnable {
    public static final String s = tgj.f("WorkerWrapper");
    public final Context b;
    public final String c;
    public final c9j d;
    public final t930 e;
    public qpi f;
    public final i930 g;
    public final kt5 i;
    public final wbr j;
    public final WorkDatabase k;
    public final x930 l;
    public final s39 m;
    public final ArrayList n;
    public String o;
    public ppi h = new mpi();
    public final puv p = new puv();
    public final puv q = new puv();
    public volatile int r = -256;

    public la30(dr5 dr5Var) {
        this.b = (Context) dr5Var.a;
        this.g = (i930) dr5Var.c;
        this.j = (wbr) dr5Var.b;
        t930 t930Var = (t930) dr5Var.f;
        this.e = t930Var;
        this.c = t930Var.a;
        this.d = (c9j) dr5Var.h;
        this.f = null;
        this.i = (kt5) dr5Var.d;
        WorkDatabase workDatabase = (WorkDatabase) dr5Var.e;
        this.k = workDatabase;
        this.l = workDatabase.E();
        this.m = workDatabase.z();
        this.n = (ArrayList) dr5Var.g;
    }

    public final void a(ppi ppiVar) {
        boolean z = ppiVar instanceof opi;
        t930 t930Var = this.e;
        String str = s;
        if (!z) {
            if (ppiVar instanceof npi) {
                tgj.d().e(str, "Worker result RETRY for " + this.o);
                c();
                return;
            }
            tgj.d().e(str, "Worker result FAILURE for " + this.o);
            if (t930Var.c()) {
                d();
                return;
            } else {
                g();
                return;
            }
        }
        tgj.d().e(str, "Worker result SUCCESS for " + this.o);
        if (t930Var.c()) {
            d();
            return;
        }
        s39 s39Var = this.m;
        String str2 = this.c;
        x930 x930Var = this.l;
        WorkDatabase workDatabase = this.k;
        workDatabase.c();
        try {
            x930Var.s(t830.SUCCEEDED, str2);
            x930Var.r(((opi) this.h).a, str2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str3 : s39Var.B(str2)) {
                if (x930Var.j(str3) == t830.BLOCKED) {
                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) s39Var.c;
                    ivt ivtVarA = ivt.a(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                    if (str3 == null) {
                        ivtVarA.t(1);
                    } else {
                        ivtVarA.r0(1, str3);
                    }
                    workDatabase_Impl.b();
                    Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVarA, false);
                    try {
                        boolean z2 = cursorA0.moveToFirst() && cursorA0.getInt(0) != 0;
                        cursorA0.close();
                        ivtVarA.b();
                        if (z2) {
                            tgj.d().e(str, "Setting status to enqueued for " + str3);
                            x930Var.s(t830.ENQUEUED, str3);
                            x930Var.q(jCurrentTimeMillis, str3);
                        }
                    } catch (Throwable th) {
                        cursorA0.close();
                        ivtVarA.b();
                        throw th;
                    }
                }
            }
            workDatabase.x();
            workDatabase.t();
            e(false);
        } catch (Throwable th2) {
            workDatabase.t();
            e(false);
            throw th2;
        }
    }

    public final void b() {
        if (h()) {
            return;
        }
        this.k.c();
        try {
            t830 t830VarJ = this.l.j(this.c);
            m930 m930VarD = this.k.D();
            String str = this.c;
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) m930VarD.b;
            workDatabase_Impl.b();
            p3y p3yVar = (p3y) m930VarD.d;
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
                workDatabase_Impl.t();
                p3yVar.p(y0eVarB);
                if (t830VarJ == null) {
                    e(false);
                } else if (t830VarJ == t830.RUNNING) {
                    a(this.h);
                } else if (!t830VarJ.isFinished()) {
                    this.r = -512;
                    c();
                }
                this.k.x();
                this.k.t();
            } catch (Throwable th) {
                workDatabase_Impl.t();
                p3yVar.p(y0eVarB);
                throw th;
            }
        } catch (Throwable th2) {
            this.k.t();
            throw th2;
        }
    }

    public final void c() {
        String str = this.c;
        x930 x930Var = this.l;
        WorkDatabase workDatabase = this.k;
        workDatabase.c();
        try {
            x930Var.s(t830.ENQUEUED, str);
            x930Var.q(System.currentTimeMillis(), str);
            x930Var.p(this.e.v, str);
            x930Var.o(-1L, str);
            workDatabase.x();
        } finally {
            workDatabase.t();
            e(true);
        }
    }

    public final void d() {
        String str = this.c;
        x930 x930Var = this.l;
        WorkDatabase workDatabase = this.k;
        workDatabase.c();
        try {
            x930Var.q(System.currentTimeMillis(), str);
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) x930Var.a;
            x930Var.s(t830.ENQUEUED, str);
            workDatabase_Impl.b();
            p3y p3yVar = (p3y) x930Var.j;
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
                workDatabase_Impl.t();
                p3yVar.p(y0eVarB);
                x930Var.p(this.e.v, str);
                workDatabase_Impl.b();
                p3y p3yVar2 = (p3y) x930Var.f;
                y0e y0eVarB2 = p3yVar2.b();
                if (str == null) {
                    y0eVarB2.t(1);
                } else {
                    y0eVarB2.r0(1, str);
                }
                workDatabase_Impl.c();
                try {
                    y0eVarB2.c();
                    workDatabase_Impl.x();
                    workDatabase_Impl.t();
                    p3yVar2.p(y0eVarB2);
                    x930Var.o(-1L, str);
                    workDatabase.x();
                    workDatabase.t();
                    e(false);
                } catch (Throwable th) {
                    workDatabase_Impl.t();
                    p3yVar2.p(y0eVarB2);
                    throw th;
                }
            } catch (Throwable th2) {
                workDatabase_Impl.t();
                p3yVar.p(y0eVarB);
                throw th2;
            }
        } catch (Throwable th3) {
            workDatabase.t();
            e(false);
            throw th3;
        }
    }

    public final void e(boolean z) {
        this.k.c();
        try {
            x930 x930VarE = this.k.E();
            x930VarE.getClass();
            ivt ivtVarA = ivt.a(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) x930VarE.a;
            workDatabase_Impl.b();
            Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVarA, false);
            try {
                boolean z2 = cursorA0.moveToFirst() && cursorA0.getInt(0) != 0;
                cursorA0.close();
                ivtVarA.b();
                if (!z2) {
                    rro.a(this.b, RescheduleReceiver.class, false);
                }
                if (z) {
                    this.l.s(t830.ENQUEUED, this.c);
                    this.l.t(this.r, this.c);
                    this.l.o(-1L, this.c);
                }
                this.k.x();
                this.k.t();
                this.p.h(Boolean.valueOf(z));
            } catch (Throwable th) {
                cursorA0.close();
                ivtVarA.b();
                throw th;
            }
        } catch (Throwable th2) {
            this.k.t();
            throw th2;
        }
    }

    public final void f() {
        x930 x930Var = this.l;
        String str = this.c;
        t830 t830VarJ = x930Var.j(str);
        t830 t830Var = t830.RUNNING;
        String str2 = s;
        if (t830VarJ == t830Var) {
            tgj.d().a(str2, "Status for " + str + " is RUNNING; not doing any work and rescheduling for later execution");
            e(true);
            return;
        }
        tgj.d().a(str2, "Status for " + str + " is " + t830VarJ + " ; not doing any work");
        e(false);
    }

    public final void g() {
        String str = this.c;
        WorkDatabase workDatabase = this.k;
        workDatabase.c();
        try {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            while (true) {
                boolean zIsEmpty = linkedList.isEmpty();
                x930 x930Var = this.l;
                if (zIsEmpty) {
                    z58 z58Var = ((mpi) this.h).a;
                    x930Var.p(this.e.v, str);
                    x930Var.r(z58Var, str);
                    workDatabase.x();
                    return;
                }
                String str2 = (String) linkedList.remove();
                if (x930Var.j(str2) != t830.CANCELLED) {
                    x930Var.s(t830.FAILED, str2);
                }
                linkedList.addAll(this.m.B(str2));
            }
        } finally {
            workDatabase.t();
            e(false);
        }
    }

    public final boolean h() {
        if (this.r == -256) {
            return false;
        }
        tgj.d().a(s, "Work interrupted for " + this.o);
        t830 t830VarJ = this.l.j(this.c);
        if (t830VarJ == null) {
            e(false);
        } else {
            e(!t830VarJ.isFinished());
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0098 A[Catch: all -> 0x0084, TryCatch #1 {all -> 0x0084, blocks: (B:14:0x005a, B:17:0x0062, B:22:0x0087, B:24:0x008d, B:35:0x00c6, B:30:0x0098, B:32:0x00a4), top: B:108:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a4 A[Catch: all -> 0x0084, TRY_LEAVE, TryCatch #1 {all -> 0x0084, blocks: (B:14:0x005a, B:17:0x0062, B:22:0x0087, B:24:0x008d, B:35:0x00c6, B:30:0x0098, B:32:0x00a4), top: B:108:0x005a }] */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00a4, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        jng jngVar;
        ivt ivtVar;
        z58 z58VarA;
        boolean z;
        boolean z2;
        StringBuilder sb = new StringBuilder("Work [ id=");
        String str = this.c;
        sb.append(str);
        sb.append(", tags={ ");
        ArrayList<String> arrayList = this.n;
        boolean z3 = true;
        for (String str2 : arrayList) {
            if (z3) {
                z3 = false;
            } else {
                sb.append(", ");
            }
            sb.append(str2);
        }
        sb.append(" } ]");
        this.o = sb.toString();
        i930 i930Var = this.g;
        Executor executor = i930Var.d;
        t930 t930Var = this.e;
        String str3 = t930Var.d;
        int i = t930Var.k;
        String str4 = t930Var.c;
        if (h()) {
            return;
        }
        WorkDatabase workDatabase = this.k;
        workDatabase.c();
        try {
            t830 t830Var = t930Var.b;
            t830 t830Var2 = t830.ENQUEUED;
            String str5 = s;
            if (t830Var != t830Var2) {
                f();
                workDatabase.x();
                tgj.d().a(str5, str4 + " is not in ENQUEUED state. Nothing more to do");
                workDatabase.t();
                return;
            }
            if (!t930Var.c()) {
                if (t930Var.b == t830Var2 && i > 0) {
                    if (System.currentTimeMillis() < t930Var.a()) {
                        tgj.d().a(str5, "Delaying execution for " + str4 + " because it is being executed before schedule.");
                        e(true);
                        workDatabase.x();
                        workDatabase.t();
                        return;
                    }
                }
            } else if (System.currentTimeMillis() < t930Var.a()) {
                tgj.d().a(str5, "Delaying execution for " + str4 + " because it is being executed before schedule.");
                e(true);
                workDatabase.x();
                workDatabase.t();
                return;
            }
            workDatabase.x();
            workDatabase.t();
            boolean zC = t930Var.c();
            x930 x930Var = this.l;
            if (zC) {
                z58VarA = t930Var.e;
            } else {
                str3.getClass();
                String str6 = kng.a;
                try {
                    Object objNewInstance = Class.forName(str3).getDeclaredConstructor(null).newInstance(null);
                    objNewInstance.getClass();
                    jngVar = (jng) objNewInstance;
                } catch (Exception e) {
                    tgj.d().c(kng.a, "Trouble instantiating ".concat(str3), e);
                    jngVar = null;
                }
                if (jngVar == null) {
                    tgj.d().b(str5, "Could not create Input Merger " + str3);
                    g();
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(t930Var.e);
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) x930Var.a;
                ivt ivtVarA = ivt.a(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                if (str == null) {
                    ivtVarA.t(1);
                } else {
                    ivtVarA.r0(1, str);
                }
                workDatabase_Impl.b();
                Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVarA, false);
                try {
                    ivtVar = ivtVarA;
                    try {
                        ArrayList arrayList3 = new ArrayList(cursorA0.getCount());
                        while (cursorA0.moveToNext()) {
                            arrayList3.add(z58.a(cursorA0.isNull(0) ? null : cursorA0.getBlob(0)));
                        }
                        cursorA0.close();
                        ivtVar.b();
                        arrayList2.addAll(arrayList3);
                        z58VarA = jngVar.a(arrayList2);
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
            UUID uuidFromString = UUID.fromString(str);
            kt5 kt5Var = this.i;
            ExecutorService executorService = kt5Var.a;
            ga30 ga30Var = kt5Var.d;
            n930 n930Var = new n930(workDatabase, i930Var);
            q830 q830Var = new q830(workDatabase, this.j, i930Var);
            WorkerParameters workerParameters = new WorkerParameters();
            workerParameters.a = uuidFromString;
            workerParameters.b = z58VarA;
            workerParameters.c = new HashSet(arrayList);
            workerParameters.d = this.d;
            workerParameters.e = i;
            workerParameters.f = executorService;
            workerParameters.g = i930Var;
            workerParameters.h = ga30Var;
            workerParameters.i = n930Var;
            workerParameters.j = q830Var;
            qpi qpiVarB = this.f;
            if (qpiVarB == null) {
                qpiVarB = ga30Var.b(this.b, str4, workerParameters);
                this.f = qpiVarB;
            }
            if (qpiVarB == null) {
                tgj.d().b(str5, "Could not create Worker " + str4);
                g();
                return;
            }
            if (qpiVarB.isUsed()) {
                tgj.d().b(str5, "Received an already-used Worker " + str4 + "; Worker Factory should return new instances");
                g();
                return;
            }
            this.f.setUsed();
            workDatabase.c();
            try {
                if (x930Var.j(str) == t830.ENQUEUED) {
                    x930Var.s(t830.RUNNING, str);
                    WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) x930Var.a;
                    workDatabase_Impl2.b();
                    p3y p3yVar = (p3y) x930Var.i;
                    y0e y0eVarB = p3yVar.b();
                    if (str == null) {
                        z2 = true;
                        y0eVarB.t(1);
                    } else {
                        z2 = true;
                        y0eVarB.r0(1, str);
                    }
                    workDatabase_Impl2.c();
                    try {
                        y0eVarB.c();
                        workDatabase_Impl2.x();
                        workDatabase_Impl2.t();
                        p3yVar.p(y0eVarB);
                        x930Var.t(-256, str);
                        z = z2;
                    } catch (Throwable th3) {
                        workDatabase_Impl2.t();
                        p3yVar.p(y0eVarB);
                        throw th3;
                    }
                } else {
                    z = false;
                }
                workDatabase.x();
                workDatabase.t();
                if (!z) {
                    f();
                    return;
                }
                if (h()) {
                    return;
                }
                o830 o830Var = new o830(this.b, t930Var, this.f, q830Var, i930Var);
                executor.execute(o830Var);
                puv puvVar = o830Var.b;
                z21 z21Var = new z21(this, puvVar, (byte) 26);
                og9 og9Var = new og9((byte) 2);
                puv puvVar2 = this.q;
                puvVar2.k(z21Var, og9Var);
                boolean z4 = false;
                puvVar.k(new g050(this, puvVar, z4, (byte) 6), executor);
                puvVar2.k(new g050(this, this.o, z4, (byte) 7), i930Var.a);
            } catch (Throwable th4) {
                workDatabase.t();
                throw th4;
            }
        } catch (Throwable th5) {
            workDatabase.t();
            throw th5;
        }
    }
}
