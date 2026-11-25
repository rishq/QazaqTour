package defpackage;

import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class su3 {
    public final int a;
    public final String b;
    public final TreeSet c = new TreeSet();
    public final ArrayList d = new ArrayList();
    public xl8 e;

    public su3(int i, String str, xl8 xl8Var) {
        this.a = i;
        this.b = str;
        this.e = xl8Var;
    }

    public final long a(long j, long j2) {
        ln1.w(j >= 0);
        ln1.w(j2 >= 0);
        ubw ubwVarB = b(j, j2);
        long j3 = ubwVarB.d;
        if (!ubwVarB.e) {
            if (j3 == -1) {
                j3 = Long.MAX_VALUE;
            }
            return -Math.min(j3, j2);
        }
        long j4 = j + j2;
        long j5 = j4 >= 0 ? j4 : Long.MAX_VALUE;
        long jMax = ubwVarB.c + j3;
        if (jMax < j5) {
            for (ubw ubwVar : this.c.tailSet(ubwVarB, false)) {
                long j6 = ubwVar.c;
                if (j6 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j6 + ubwVar.d);
                if (jMax >= j5) {
                    break;
                }
            }
        }
        return Math.min(jMax - j, j2);
    }

    public final ubw b(long j, long j2) {
        long jMin = j2;
        ubw ubwVar = new ubw(this.b, j, -1L, -9223372036854775807L, null);
        TreeSet treeSet = this.c;
        ubw ubwVar2 = (ubw) treeSet.floor(ubwVar);
        if (ubwVar2 != null && ubwVar2.c + ubwVar2.d > j) {
            return ubwVar2;
        }
        ubw ubwVar3 = (ubw) treeSet.ceiling(ubwVar);
        if (ubwVar3 != null) {
            long j3 = ubwVar3.c - j;
            jMin = jMin == -1 ? j3 : Math.min(j3, jMin);
        }
        return new ubw(this.b, j, jMin, -9223372036854775807L, null);
    }

    public final boolean c(long j, long j2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return false;
            }
            ru3 ru3Var = (ru3) arrayList.get(i);
            long j3 = ru3Var.a;
            long j4 = ru3Var.b;
            if (j4 == -1) {
                if (j >= j3) {
                    return true;
                }
            } else if (j2 != -1 && j3 <= j && j + j2 <= j3 + j4) {
                return true;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || su3.class != obj.getClass()) {
            return false;
        }
        su3 su3Var = (su3) obj;
        return this.a == su3Var.a && this.b.equals(su3Var.b) && this.c.equals(su3Var.c) && this.e.equals(su3Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a(this.a * 31, 31, this.b);
    }
}
