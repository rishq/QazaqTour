package defpackage;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class y64 implements Runnable {
    public final k930 b = new k930((byte) 1);

    public static void a(y830 y830Var, String str) {
        la30 la30VarB;
        WorkDatabase workDatabase = y830Var.c;
        x930 x930VarE = workDatabase.E();
        s39 s39VarZ = workDatabase.z();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            t830 t830VarJ = x930VarE.j(str2);
            if (t830VarJ != t830.SUCCEEDED && t830VarJ != t830.FAILED) {
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) x930VarE.a;
                workDatabase_Impl.b();
                p3y p3yVar = (p3y) x930VarE.e;
                y0e y0eVarB = p3yVar.b();
                if (str2 == null) {
                    y0eVarB.t(1);
                } else {
                    y0eVarB.r0(1, str2);
                }
                workDatabase_Impl.c();
                try {
                    y0eVarB.c();
                    workDatabase_Impl.x();
                    workDatabase_Impl.t();
                    p3yVar.p(y0eVarB);
                } catch (Throwable th) {
                    workDatabase_Impl.t();
                    p3yVar.p(y0eVarB);
                    throw th;
                }
            }
            linkedList.addAll(s39VarZ.B(str2));
        }
        wbr wbrVar = y830Var.f;
        synchronized (wbrVar.k) {
            tgj.d().a(wbr.l, "Processor cancelling " + str);
            wbrVar.i.add(str);
            la30VarB = wbrVar.b(str);
        }
        wbr.d(str, la30VarB, 1);
        Iterator it = y830Var.e.iterator();
        while (it.hasNext()) {
            ((rvu) it.next()).b(str);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        k930 k930Var = this.b;
        try {
            b();
            k930Var.w(k930.e);
        } catch (Throwable th) {
            k930Var.w(new gao(th));
        }
    }
}
