package defpackage;

import android.database.Cursor;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class poa implements Runnable {
    public static final String d = tgj.f("EnqueueRunnable");
    public final l830 b;
    public final k930 c;

    public poa(l830 l830Var) {
        k930 k930Var = new k930((byte) 1);
        this.b = l830Var;
        this.c = k930Var;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01f3  */
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(l830 l830Var) throws Throwable {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        int i3;
        int i4;
        int i5;
        List<l830> list = l830Var.g;
        String str = d;
        if (list != null) {
            i = 0;
            for (l830 l830Var2 : list) {
                if (l830Var2.h) {
                    tgj.d().g(str, "Already enqueued work ids (" + TextUtils.join(", ", l830Var2.e) + ")");
                } else {
                    i |= a(l830Var2) ? 1 : 0;
                }
            }
        } else {
            i = 0;
        }
        HashSet hashSetC = l830.c(l830Var);
        y830 y830Var = l830Var.a;
        List<o8o> list2 = l830Var.d;
        String[] strArr = (String[]) hashSetC.toArray(new String[0]);
        String str2 = l830Var.b;
        v1b v1bVar = l830Var.c;
        zgx zgxVar = y830Var.b.c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabase = y830Var.c;
        boolean z5 = strArr != null && strArr.length > 0;
        if (z5) {
            int length = strArr.length;
            int i6 = 0;
            z2 = false;
            z3 = false;
            z = true;
            while (true) {
                if (i6 < length) {
                    String str3 = strArr[i6];
                    t930 t930VarM = workDatabase.E().m(str3);
                    if (t930VarM == null) {
                        tgj.d().b(str, "Prerequisite " + str3 + " doesn't exist; not enqueuing");
                    } else {
                        t830 t830Var = t930VarM.b;
                        z &= t830Var == t830.SUCCEEDED;
                        if (t830Var == t830.FAILED) {
                            z3 = true;
                        } else if (t830Var == t830.CANCELLED) {
                            z2 = true;
                        }
                        i6++;
                    }
                }
                i2 = i;
                i5 = 0;
                l830Var.h = true;
                return i2 | i5;
            }
        }
        z = true;
        z2 = false;
        z3 = false;
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        if (zIsEmpty || z5) {
            z4 = zIsEmpty;
            i2 = i;
            i3 = 0;
            i4 = i3;
        } else {
            ArrayList arrayListN = workDatabase.E().n(str2);
            if (arrayListN.isEmpty()) {
                z4 = zIsEmpty;
                i2 = i;
                i3 = 0;
            } else if (v1bVar == v1b.APPEND || v1bVar == v1b.APPEND_OR_REPLACE) {
                s39 s39VarZ = workDatabase.z();
                ArrayList arrayList = new ArrayList();
                Iterator it = arrayListN.iterator();
                while (it.hasNext()) {
                    r930 r930Var = (r930) it.next();
                    String str4 = r930Var.a;
                    boolean z6 = zIsEmpty;
                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) s39VarZ.c;
                    Iterator it2 = it;
                    int i7 = i;
                    ivt ivtVarA = ivt.a(1, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                    if (str4 == null) {
                        ivtVarA.t(1);
                    } else {
                        ivtVarA.r0(1, str4);
                    }
                    workDatabase_Impl.b();
                    Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVarA, false);
                    try {
                        boolean z7 = cursorA0.moveToFirst() && cursorA0.getInt(0) != 0;
                        cursorA0.close();
                        ivtVarA.b();
                        if (!z7) {
                            t830 t830Var2 = r930Var.b;
                            boolean z8 = z & (t830Var2 == t830.SUCCEEDED);
                            if (t830Var2 == t830.FAILED) {
                                z3 = true;
                            } else if (t830Var2 == t830.CANCELLED) {
                                z2 = true;
                            }
                            arrayList.add(r930Var.a);
                            z = z8;
                        }
                        zIsEmpty = z6;
                        it = it2;
                        i = i7;
                    } catch (Throwable th) {
                        cursorA0.close();
                        ivtVarA.b();
                        throw th;
                    }
                }
                z4 = zIsEmpty;
                i2 = i;
                i3 = 0;
                List list3 = arrayList;
                list3 = arrayList;
                if (v1bVar == v1b.APPEND_OR_REPLACE && (z2 || z3)) {
                    x930 x930VarE = workDatabase.E();
                    Iterator it3 = x930VarE.n(str2).iterator();
                    while (it3.hasNext()) {
                        x930VarE.c(((r930) it3.next()).a);
                    }
                    z2 = false;
                    z3 = false;
                    list3 = Collections.EMPTY_LIST;
                }
                strArr = (String[]) list3.toArray(strArr);
                z5 = strArr.length > 0;
            } else {
                if (v1bVar == v1b.KEEP) {
                    Iterator it4 = arrayListN.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            t830 t830Var3 = ((r930) it4.next()).b;
                            if (t830Var3 == t830.ENQUEUED || t830Var3 == t830.RUNNING) {
                                i2 = i;
                                i5 = 0;
                                l830Var.h = true;
                                return i2 | i5;
                            }
                        }
                    }
                }
                new x64(y830Var, str2, false).run();
                x930 x930VarE2 = workDatabase.E();
                Iterator it5 = arrayListN.iterator();
                while (it5.hasNext()) {
                    x930VarE2.c(((r930) it5.next()).a);
                }
                z4 = zIsEmpty;
                i2 = i;
                i3 = 0;
                i4 = 1;
            }
            i4 = i3;
        }
        for (o8o o8oVar : list2) {
            t930 t930Var = o8oVar.b;
            UUID uuid = o8oVar.a;
            if (!z5 || z) {
                t930Var.n = jCurrentTimeMillis;
            } else if (z3) {
                t930Var.b = t830.FAILED;
            } else if (z2) {
                t930Var.b = t830.CANCELLED;
            } else {
                t930Var.b = t830.BLOCKED;
            }
            if (t930Var.b == t830.ENQUEUED) {
                i4 = 1;
            }
            x930 x930VarE3 = workDatabase.E();
            y830Var.e.getClass();
            WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) x930VarE3.a;
            workDatabase_Impl2.b();
            workDatabase_Impl2.c();
            try {
                ((r39) x930VarE3.b).t(t930Var);
                workDatabase_Impl2.x();
                workDatabase_Impl2.t();
                if (z5) {
                    int length2 = strArr.length;
                    int i8 = i3;
                    while (i8 < length2) {
                        String str5 = strArr[i8];
                        String[] strArr2 = strArr;
                        String string = uuid.toString();
                        string.getClass();
                        o39 o39Var = new o39(string, str5);
                        s39 s39VarZ2 = workDatabase.z();
                        WorkDatabase_Impl workDatabase_Impl3 = (WorkDatabase_Impl) s39VarZ2.c;
                        workDatabase_Impl3.b();
                        workDatabase_Impl3.c();
                        try {
                            ((r39) s39VarZ2.d).t(o39Var);
                            workDatabase_Impl3.x();
                            workDatabase_Impl3.t();
                            i8++;
                            strArr = strArr2;
                        } catch (Throwable th2) {
                            workDatabase_Impl3.t();
                            throw th2;
                        }
                    }
                }
                String[] strArr3 = strArr;
                z930 z930VarF = workDatabase.F();
                String string2 = uuid.toString();
                string2.getClass();
                Set set = o8oVar.c;
                z930VarF.getClass();
                Iterator it6 = set.iterator();
                while (it6.hasNext()) {
                    y930 y930Var = new y930((String) it6.next(), string2);
                    WorkDatabase_Impl workDatabase_Impl4 = (WorkDatabase_Impl) z930VarF.c;
                    workDatabase_Impl4.b();
                    workDatabase_Impl4.c();
                    try {
                        ((r39) z930VarF.d).t(y930Var);
                        workDatabase_Impl4.x();
                        workDatabase_Impl4.t();
                    } catch (Throwable th3) {
                        workDatabase_Impl4.t();
                        throw th3;
                    }
                }
                if (!z4) {
                    k930 k930VarC = workDatabase.C();
                    String string3 = uuid.toString();
                    string3.getClass();
                    j930 j930Var = new j930(str2, string3);
                    WorkDatabase_Impl workDatabase_Impl5 = (WorkDatabase_Impl) k930VarC.c;
                    workDatabase_Impl5.b();
                    workDatabase_Impl5.c();
                    try {
                        ((r39) k930VarC.d).t(j930Var);
                        workDatabase_Impl5.x();
                        workDatabase_Impl5.t();
                    } catch (Throwable th4) {
                        workDatabase_Impl5.t();
                        throw th4;
                    }
                }
                strArr = strArr3;
                i3 = 0;
            } catch (Throwable th5) {
                workDatabase_Impl2.t();
                throw th5;
            }
        }
        i5 = i4;
        l830Var.h = true;
        return i2 | i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k930 k930Var = this.c;
        l830 l830Var = this.b;
        y830 y830Var = l830Var.a;
        try {
            if (l830.b(l830Var, new HashSet())) {
                throw new IllegalStateException("WorkContinuation has cycles (" + l830Var + ")");
            }
            WorkDatabase workDatabase = y830Var.c;
            workDatabase.c();
            try {
                cn1.r(workDatabase, y830Var.b, l830Var);
                boolean zA = a(l830Var);
                workDatabase.x();
                workDatabase.t();
                if (zA) {
                    rro.a(y830Var.a, RescheduleReceiver.class, true);
                    bwu.b(y830Var.b, y830Var.c, y830Var.e);
                }
                k930Var.w(k930.e);
            } catch (Throwable th) {
                workDatabase.t();
                throw th;
            }
        } catch (Throwable th2) {
            k930Var.w(new gao(th2));
        }
    }
}
