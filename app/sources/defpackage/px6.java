package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class px6 {
    public static qx6 a(tfg tfgVar, tfg tfgVar2, n3l n3lVar, n3l n3lVar2, wu9 wu9Var, vok vokVar, pr4 pr4Var) {
        Integer numValueOf;
        Integer numValueOf2;
        wu9 wu9Var2;
        boolean z;
        long jF0;
        long jF1;
        tfgVar.getClass();
        tfgVar2.getClass();
        vokVar.getClass();
        tfg tfgVar3 = tfgVar.b.isEmpty() ? null : tfgVar;
        if (tfgVar3 != null) {
            Iterator it = tfgVar3.b.iterator();
            int length = 0;
            while (it.hasNext()) {
                length += ((cuq) it.next()).a.length;
            }
            numValueOf = Integer.valueOf(length);
        } else {
            numValueOf = null;
        }
        tfg tfgVar4 = tfgVar2.b.isEmpty() ? null : tfgVar2;
        if (tfgVar4 != null) {
            Iterator it2 = tfgVar4.b.iterator();
            int length2 = 0;
            while (it2.hasNext()) {
                length2 += ((cuq) it2.next()).a.length;
            }
            numValueOf2 = Integer.valueOf(length2);
        } else {
            numValueOf2 = null;
        }
        n3l n3lVar3 = tfgVar2.equals(tfgVar) ? n3lVar2 : n3lVar;
        if (numValueOf == null || numValueOf2 == null || wu9Var == null) {
            wu9Var2 = null;
        } else {
            long j = wu9Var.b;
            int iIntValue = numValueOf2.intValue();
            int iIntValue2 = numValueOf.intValue();
            double d = iIntValue;
            int iA = gmk.a(d);
            if (iA == d) {
                jF0 = wu9.o(iA, j);
            } else {
                cv9 cv9VarJ = wu9.j(j);
                jF0 = bb20.F0(wu9.p(j, cv9VarJ) * d, cv9VarJ);
            }
            double d2 = iIntValue2;
            int iA2 = gmk.a(d2);
            if (iA2 != d2 || iA2 == 0) {
                cv9 cv9VarJ2 = wu9.j(jF0);
                jF1 = bb20.F0(wu9.p(jF0, cv9VarJ2) / d2, cv9VarJ2);
            } else if (iA2 == 0) {
                if (wu9.l(jF0)) {
                    jF1 = wu9.d;
                } else {
                    if (jF0 >= 0) {
                        k530.l("Dividing zero duration by zero yields an undefined result.");
                        return null;
                    }
                    jF1 = wu9.e;
                }
            } else if ((((int) jF0) & 1) == 0) {
                jF1 = bb20.F((jF0 >> 1) / ((long) iA2));
            } else if (wu9.k(jF0)) {
                jF1 = wu9.o(Integer.signum(iA2), jF0);
            } else {
                long j2 = jF0 >> 1;
                long j3 = iA2;
                long j4 = j2 / j3;
                if (-4611686018426L > j4 || j4 >= 4611686018427L) {
                    jF1 = bb20.D(j4);
                } else {
                    jF1 = bb20.F((j4 * 1000000) + (((j2 - (j4 * j3)) * 1000000) / j3));
                }
            }
            wu9Var2 = new wu9(jF1);
        }
        or4 or4Var = (numValueOf == null || numValueOf.intValue() < 2) ? new or4(0.0f, 1.0f) : new or4(0.0f, numValueOf.intValue() - 1.0f);
        pr4 pr4Var2 = pr4Var == null ? or4Var : pr4Var;
        int iIntValue3 = numValueOf != null ? numValueOf.intValue() : 0;
        int i = ox6.a[vokVar.ordinal()];
        if (i == 1) {
            z = true;
        } else {
            if (i != 2) {
                k530.a();
                return null;
            }
            z = false;
        }
        return new qx6(wu9Var2, n3lVar3, or4Var, pr4Var2, iIntValue3, z);
    }
}
