package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d1l implements t17 {
    public static final nm5 b = new nm5(new rq3(new rqk((byte) 7), jml.b), new rq3(new rqk((byte) 8), zdt.b));
    public final ArrayList a = new ArrayList();

    @Override // defpackage.t17
    public final boolean a(u17 u17Var, long j) {
        long j2 = u17Var.b;
        ln1.w(j2 != -9223372036854775807L);
        ln1.w(u17Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < u17Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((u17) arrayList.get(size)).b) {
                arrayList.add(size + 1, u17Var);
                return z;
            }
        }
        arrayList.add(0, u17Var);
        return z;
    }

    @Override // defpackage.t17
    public final sfg b(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((u17) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    u17 u17Var = (u17) arrayList.get(i);
                    if (j >= u17Var.b && j < u17Var.d) {
                        arrayList2.add(u17Var);
                    }
                    if (j < u17Var.b) {
                        break;
                    }
                }
                cqs cqsVarB = sfg.B(b, arrayList2);
                nfg nfgVarS = sfg.s();
                for (int i2 = 0; i2 < cqsVarB.e; i2++) {
                    nfgVarS.d(((u17) cqsVarB.get(i2)).a);
                }
                return nfgVarS.g();
            }
        }
        ofg ofgVar = sfg.c;
        return cqs.f;
    }

    @Override // defpackage.t17
    public final long c(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((u17) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long jMax = ((u17) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j2 = ((u17) arrayList.get(i)).b;
            long j3 = ((u17) arrayList.get(i)).d;
            if (j3 > j) {
                if (j2 > j) {
                    break;
                }
                jMax = Math.max(jMax, j2);
            } else {
                jMax = Math.max(jMax, j3);
            }
        }
        return jMax;
    }

    @Override // defpackage.t17
    public final void clear() {
        this.a.clear();
    }

    @Override // defpackage.t17
    public final long d(long j) {
        int i = 0;
        long jMin = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j2 = ((u17) arrayList.get(i)).b;
            long j3 = ((u17) arrayList.get(i)).d;
            if (j < j2) {
                if (jMin != -9223372036854775807L) {
                    jMin = Math.min(jMin, j2);
                    break;
                }
                jMin = j2;
                break;
            }
            if (j < j3) {
                jMin = jMin == -9223372036854775807L ? j3 : Math.min(jMin, j3);
            }
            i++;
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.t17
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((u17) arrayList.get(i)).b;
            if (j > j2 && j > ((u17) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
