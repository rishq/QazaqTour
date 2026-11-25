package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class bwu {
    public static final String a = tgj.f("Schedulers");

    public static void a(x930 x930Var, zgx zgxVar, ArrayList arrayList) {
        if (arrayList.size() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                x930Var.o(jCurrentTimeMillis, ((t930) it.next()).a);
            }
        }
    }

    public static void b(kt5 kt5Var, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        x930 x930VarE = workDatabase.E();
        workDatabase.c();
        try {
            ArrayList arrayListG = x930VarE.g();
            a(x930VarE, kt5Var.c, arrayListG);
            ArrayList arrayListF = x930VarE.f();
            a(x930VarE, kt5Var.c, arrayListF);
            arrayListF.addAll(arrayListG);
            ArrayList arrayListE = x930VarE.e();
            workDatabase.x();
            workDatabase.t();
            if (arrayListF.size() > 0) {
                t930[] t930VarArr = (t930[]) arrayListF.toArray(new t930[arrayListF.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    rvu rvuVar = (rvu) it.next();
                    if (rvuVar.e()) {
                        rvuVar.c(t930VarArr);
                    }
                }
            }
            if (arrayListE.size() > 0) {
                t930[] t930VarArr2 = (t930[]) arrayListE.toArray(new t930[arrayListE.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    rvu rvuVar2 = (rvu) it2.next();
                    if (!rvuVar2.e()) {
                        rvuVar2.c(t930VarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.t();
            throw th;
        }
    }
}
