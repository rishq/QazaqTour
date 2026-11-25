package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o270 implements p470 {
    public final g260 b;
    public long c;

    public o270(List list, List list2) {
        m160 m160Var = o160.c;
        v060.a(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i = 0;
        i150.d(list.size() == list2.size());
        int i2 = 0;
        while (i < list.size()) {
            n270 n270Var = new n270((p470) list.get(i), (List) list2.get(i));
            int length = objArrCopyOf.length;
            int i3 = i2 + 1;
            int iD = i160.d(length, i3);
            if (iD > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
            }
            objArrCopyOf[i2] = n270Var;
            i++;
            i2 = i3;
        }
        this.b = o160.s(i2, objArrCopyOf);
        this.c = -9223372036854775807L;
    }

    @Override // defpackage.p470
    public final long g() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            g260 g260Var = this.b;
            if (i >= g260Var.e) {
                break;
            }
            n270 n270Var = (n270) g260Var.get(i);
            long jG = n270Var.b.g();
            o160 o160Var = n270Var.c;
            if ((o160Var.contains(1) || o160Var.contains(2) || o160Var.contains(4)) && jG != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jG);
            }
            if (jG != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jG);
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

    @Override // defpackage.p470
    public final boolean h(hs60 hs60Var) {
        boolean zH;
        boolean z = false;
        do {
            long jI = i();
            if (jI == Long.MIN_VALUE) {
                break;
            }
            int i = 0;
            zH = false;
            while (true) {
                g260 g260Var = this.b;
                if (i >= g260Var.e) {
                    break;
                }
                long jI2 = ((n270) g260Var.get(i)).b.i();
                boolean z2 = jI2 != Long.MIN_VALUE && jI2 <= hs60Var.a;
                if (jI2 == jI || z2) {
                    zH |= ((n270) g260Var.get(i)).b.h(hs60Var);
                }
                i++;
            }
            z |= zH;
        } while (zH);
        return z;
    }

    @Override // defpackage.p470
    public final long i() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            g260 g260Var = this.b;
            if (i >= g260Var.e) {
                break;
            }
            long jI = ((n270) g260Var.get(i)).b.i();
            if (jI != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jI);
            }
            i++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // defpackage.p470
    public final void l(long j) {
        int i = 0;
        while (true) {
            g260 g260Var = this.b;
            if (i >= g260Var.e) {
                return;
            }
            ((n270) g260Var.get(i)).l(j);
            i++;
        }
    }

    @Override // defpackage.p470
    public final boolean s() {
        int i = 0;
        while (true) {
            g260 g260Var = this.b;
            if (i >= g260Var.e) {
                return false;
            }
            if (((n270) g260Var.get(i)).b.s()) {
                return true;
            }
            i++;
        }
    }
}
