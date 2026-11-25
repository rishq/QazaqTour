package defpackage;

import io.ktor.http.LinkHeader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ly10 {
    public final py10 a;

    public ly10(py10 py10Var) {
        py10Var.getClass();
        this.a = py10Var;
    }

    public final fy10 a(long j) {
        m020 m020VarB = this.a.b(j);
        if (m020VarB != null) {
            return m020VarB.c();
        }
        return null;
    }

    public final ArrayList b(final long j, fy10.b bVar) {
        bVar.getClass();
        final s320 s320VarA = l020.a(bVar);
        final py10 py10Var = this.a;
        py10Var.getClass();
        s320VarA.getClass();
        List list = (List) khg.x0(py10Var.a, true, false, new Function1() { // from class: my10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Exception {
                long j2 = j;
                py10 py10Var2 = py10Var;
                s320 s320Var = s320VarA;
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("\n        SELECT * FROM userlists \n        WHERE user_id = ? AND \n            type = ? AND\n            isMarkedForDeletion = 0\n        ORDER BY sort_order DESC,\n            created_at DESC\n    ");
                try {
                    ufuVarI1.p(1, j2);
                    s7x s7xVar = py10Var2.c;
                    ufuVarI1.I(2, s7x.c(s320Var));
                    int iT = iyi.t(ufuVarI1, "_id");
                    int iT2 = iyi.t(ufuVarI1, "remote_id");
                    int iT3 = iyi.t(ufuVarI1, "created_at");
                    int iT4 = iyi.t(ufuVarI1, "updated_at");
                    int iT5 = iyi.t(ufuVarI1, "user_id");
                    int iT6 = iyi.t(ufuVarI1, "name");
                    int iT7 = iyi.t(ufuVarI1, "description");
                    int iT8 = iyi.t(ufuVarI1, LinkHeader.Parameters.Type);
                    int iT9 = iyi.t(ufuVarI1, "needs_reorder");
                    int iT10 = iyi.t(ufuVarI1, "sort_order");
                    int iT11 = iyi.t(ufuVarI1, "privacy_level");
                    int iT12 = iyi.t(ufuVarI1, "isCollaborative");
                    int iT13 = iyi.t(ufuVarI1, "isMarkedForSync");
                    int iT14 = iyi.t(ufuVarI1, "isMarkedForDeletion");
                    int iT15 = iyi.t(ufuVarI1, "ownerId");
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        long j3 = ufuVarI1.getLong(iT);
                        long j4 = ufuVarI1.getLong(iT2);
                        int i = iT;
                        int i2 = iT2;
                        int i3 = iT15;
                        arrayList.add(new m020(j3, j4, ufuVarI1.isNull(iT3) ? null : ufuVarI1.Q0(iT3), ufuVarI1.isNull(iT4) ? null : ufuVarI1.Q0(iT4), ufuVarI1.getLong(iT5), ufuVarI1.Q0(iT6), ufuVarI1.isNull(iT7) ? null : ufuVarI1.Q0(iT7), s7x.f(ufuVarI1.Q0(iT8)), ((int) ufuVarI1.getLong(iT9)) != 0, ufuVarI1.isNull(iT10) ? null : Integer.valueOf((int) ufuVarI1.getLong(iT10)), l7r.b(ufuVarI1.Q0(iT11)), ((int) ufuVarI1.getLong(iT12)) != 0, ((int) ufuVarI1.getLong(iT13)) != 0, ((int) ufuVarI1.getLong(iT14)) != 0, ufuVarI1.getLong(i3)));
                        iT3 = iT3;
                        iT15 = i3;
                        iT = i;
                        iT2 = i2;
                    }
                    return arrayList;
                } finally {
                    ufuVarI1.close();
                }
            }
        });
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((m020) it.next()).c());
        }
        return arrayList;
    }

    public final fy10 c(long j, long j2) {
        m020 m020VarA = this.a.a(j2, j);
        if (m020VarA != null) {
            return m020VarA.c();
        }
        return null;
    }

    public final long d(fy10 fy10Var) {
        fy10Var.getClass();
        try {
            py10 py10Var = this.a;
            m020 m020VarA = n020.a(fy10Var);
            py10Var.getClass();
            return ((Number) khg.x0(py10Var.a, false, true, new um2(py10Var, m020VarA, (byte) 26))).longValue();
        } catch (IOException e) {
            y.b("UserListDao", "Exception while inserting user list entry", e);
            return -1L;
        }
    }

    public final void e(fy10 fy10Var) {
        Object fctVar;
        fy10Var.getClass();
        try {
            ect ectVar = gct.c;
            py10 py10Var = this.a;
            m020 m020VarA = n020.a(fy10Var);
            py10Var.getClass();
            fctVar = Long.valueOf(((Number) khg.x0(py10Var.a, false, true, new zd00(py10Var, m020VarA, (byte) 26))).longValue());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            ((Number) fctVar).longValue();
            return;
        }
        y.i("UserListDao", "Failed to update user list: " + fy10Var, thB);
    }
}
