package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class avy {
    public static final ruy a = new ruy();

    static {
        va20.L(0);
        va20.L(1);
        va20.L(2);
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public int b(Object obj) {
        return obj == tkk.e ? 0 : -1;
    }

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, suy suyVar, tuy tuyVar, int i2, boolean z) {
        int i3 = f(i, suyVar, false).c;
        if (m(i3, tuyVar, 0L).n != i) {
            return i + 1;
        }
        int iE = e(i3, i2, z);
        if (iE == -1) {
            return -1;
        }
        return m(iE, tuyVar, 0L).m;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == c(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == c(z) ? a(z) : i + 1;
        }
        ea20.q();
        return 0;
    }

    public boolean equals(Object obj) {
        int iC;
        if (this != obj) {
            if (obj instanceof avy) {
                avy avyVar = (avy) obj;
                if (avyVar.o() == o() && avyVar.h() == h()) {
                    tuy tuyVar = new tuy();
                    suy suyVar = new suy();
                    tuy tuyVar2 = new tuy();
                    suy suyVar2 = new suy();
                    for (int i = 0; i < o(); i++) {
                        if (m(i, tuyVar, 0L).equals(avyVar.m(i, tuyVar2, 0L))) {
                        }
                    }
                    for (int i2 = 0; i2 < h(); i2++) {
                        if (f(i2, suyVar, true).equals(avyVar.f(i2, suyVar2, true))) {
                        }
                    }
                    int iA = a(true);
                    if (iA == avyVar.a(true) && (iC = c(true)) == avyVar.c(true)) {
                        while (iA != iC) {
                            int iE = e(iA, 0, true);
                            if (iE == avyVar.e(iA, 0, true)) {
                                iA = iE;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public suy f(int i, suy suyVar, boolean z) {
        Integer num = z ? 0 : null;
        Object obj = z ? tkk.e : null;
        so soVar = so.c;
        suyVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return suyVar;
    }

    public suy g(Object obj, suy suyVar) {
        return f(b(obj), suyVar, true);
    }

    public int h() {
        return 1;
    }

    public int hashCode() {
        tuy tuyVar = new tuy();
        suy suyVar = new suy();
        int iO = o() + 217;
        for (int i = 0; i < o(); i++) {
            iO = (iO * 31) + m(i, tuyVar, 0L).hashCode();
        }
        int iH = h() + (iO * 31);
        for (int i2 = 0; i2 < h(); i2++) {
            iH = (iH * 31) + f(i2, suyVar, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            iH = (iH * 31) + iA;
            iA = e(iA, 0, true);
        }
        return iH;
    }

    public final Pair i(tuy tuyVar, suy suyVar, int i, long j) {
        Pair pairJ = j(tuyVar, suyVar, i, j, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair j(tuy tuyVar, suy suyVar, int i, long j, long j2) {
        ln1.z(i, o());
        m(i, tuyVar, j2);
        if (j == -9223372036854775807L) {
            j = tuyVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = tuyVar.m;
        f(i2, suyVar, false);
        while (i2 < tuyVar.n && suyVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, suyVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, suyVar, true);
        long jMin = j - suyVar.e;
        long j3 = suyVar.d;
        if (j3 != -9223372036854775807L) {
            jMin = Math.min(jMin, j3 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = suyVar.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == a(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == a(z) ? c(z) : i - 1;
        }
        ea20.q();
        return 0;
    }

    public Object l(int i) {
        return tkk.e;
    }

    public tuy m(int i, tuy tuyVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, tuy tuyVar) {
        m(i, tuyVar, 0L);
    }

    public int o() {
        return 1;
    }

    public final boolean p() {
        return o() == 0;
    }
}
