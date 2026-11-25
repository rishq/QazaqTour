package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class oc9 {
    public static final String a = tgj.f("DiagnosticsWrkr");

    public static final String a(k930 k930Var, z930 z930Var, q3y q3yVar, ArrayList arrayList) {
        StringBuilder sb = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            t930 t930Var = (t930) it.next();
            r830 r830VarC = ghz.c(t930Var);
            String str = t930Var.a;
            o3y o3yVarC = q3yVar.C(r830VarC);
            Integer numValueOf = o3yVarC != null ? Integer.valueOf(o3yVarC.c) : null;
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) k930Var.c;
            ivt ivtVarA = ivt.a(1, "SELECT name FROM workname WHERE work_spec_id=?");
            if (str == null) {
                ivtVarA.t(1);
            } else {
                ivtVarA.r0(1, str);
            }
            workDatabase_Impl.b();
            Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVarA, false);
            try {
                ArrayList arrayList2 = new ArrayList(cursorA0.getCount());
                while (cursorA0.moveToNext()) {
                    arrayList2.add(cursorA0.isNull(0) ? null : cursorA0.getString(0));
                }
                cursorA0.close();
                ivtVarA.b();
                String strB0 = CollectionsKt.b0(arrayList2, ",", null, null, null, 62);
                String strB1 = CollectionsKt.b0(z930Var.m(str), ",", null, null, null, 62);
                StringBuilder sbU = u.u("\n", str, "\t ");
                h18.u(sbU, t930Var.c, "\t ", numValueOf, "\t ");
                sbU.append(t930Var.b.name());
                sbU.append("\t ");
                sbU.append(strB0);
                sbU.append("\t ");
                sbU.append(strB1);
                sbU.append('\t');
                sb.append(sbU.toString());
            } catch (Throwable th) {
                cursorA0.close();
                ivtVarA.b();
                throw th;
            }
        }
        return sb.toString();
    }
}
