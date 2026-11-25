package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nl5 implements rlv {
    public final cqs b;
    public long c;

    public nl5(List list, List list2) {
        nfg nfgVarS = sfg.s();
        ln1.w(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            nfgVarS.b(new ml5((rlv) list.get(i), (List) list2.get(i)));
        }
        this.b = nfgVarS.g();
        this.c = -9223372036854775807L;
    }

    @Override // defpackage.rlv
    public final long c() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            cqs cqsVar = this.b;
            if (i >= cqsVar.e) {
                break;
            }
            long jC = ((ml5) cqsVar.get(i)).b.c();
            if (jC != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jC);
            }
            i++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // defpackage.rlv
    public final boolean f() {
        int i = 0;
        while (true) {
            cqs cqsVar = this.b;
            if (i >= cqsVar.e) {
                return false;
            }
            if (((ml5) cqsVar.get(i)).b.f()) {
                return true;
            }
            i++;
        }
    }

    @Override // defpackage.rlv
    public final boolean q(m2j m2jVar) {
        boolean zQ;
        boolean z = false;
        do {
            long jC = c();
            if (jC == Long.MIN_VALUE) {
                return z;
            }
            int i = 0;
            zQ = false;
            while (true) {
                cqs cqsVar = this.b;
                if (i >= cqsVar.e) {
                    break;
                }
                long jC2 = ((ml5) cqsVar.get(i)).b.c();
                boolean z2 = jC2 != Long.MIN_VALUE && jC2 <= m2jVar.a;
                if (jC2 == jC || z2) {
                    zQ |= ((ml5) cqsVar.get(i)).b.q(m2jVar);
                }
                i++;
            }
            z |= zQ;
        } while (zQ);
        return z;
    }

    @Override // defpackage.rlv
    public final long r() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            cqs cqsVar = this.b;
            if (i >= cqsVar.e) {
                break;
            }
            ml5 ml5Var = (ml5) cqsVar.get(i);
            long jR = ml5Var.b.r();
            sfg sfgVar = ml5Var.c;
            if ((sfgVar.contains(1) || sfgVar.contains(2) || sfgVar.contains(4)) && jR != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jR);
            }
            if (jR != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jR);
            }
            i++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.c = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j = this.c;
        return j != -9223372036854775807L ? j : jMin2;
    }

    @Override // defpackage.rlv
    public final void t(long j) {
        int i = 0;
        while (true) {
            cqs cqsVar = this.b;
            if (i >= cqsVar.e) {
                return;
            }
            ((ml5) cqsVar.get(i)).t(j);
            i++;
        }
    }
}
