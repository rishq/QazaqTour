package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ci40 {
    public static final cg40 a = new cg40();

    static {
        int i = vi50.a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
    }

    public int a(Object obj) {
        return -1;
    }

    public int b() {
        return 0;
    }

    public int c() {
        return 0;
    }

    public tg40 d(int i, tg40 tg40Var, boolean z) {
        throw new IndexOutOfBoundsException();
    }

    public nh40 e(int i, nh40 nh40Var, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final boolean equals(Object obj) {
        int iH;
        if (this != obj) {
            if (obj instanceof ci40) {
                ci40 ci40Var = (ci40) obj;
                if (ci40Var.c() == c() && ci40Var.b() == b()) {
                    nh40 nh40Var = new nh40();
                    tg40 tg40Var = new tg40();
                    nh40 nh40Var2 = new nh40();
                    tg40 tg40Var2 = new tg40();
                    for (int i = 0; i < c(); i++) {
                        if (e(i, nh40Var, 0L).equals(ci40Var.e(i, nh40Var2, 0L))) {
                        }
                    }
                    for (int i2 = 0; i2 < b(); i2++) {
                        if (d(i2, tg40Var, true).equals(ci40Var.d(i2, tg40Var2, true))) {
                        }
                    }
                    int iG = g(true);
                    if (iG == ci40Var.g(true) && (iH = h(true)) == ci40Var.h(true)) {
                        while (iG != iH) {
                            int iJ = j(iG, 0, true);
                            if (iJ == ci40Var.j(iG, 0, true)) {
                                iG = iJ;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public Object f(int i) {
        throw new IndexOutOfBoundsException();
    }

    public int g(boolean z) {
        return o() ? -1 : 0;
    }

    public int h(boolean z) {
        if (o()) {
            return -1;
        }
        return c() - 1;
    }

    public final int hashCode() {
        int i;
        nh40 nh40Var = new nh40();
        tg40 tg40Var = new tg40();
        int iC = c() + 217;
        int i2 = 0;
        while (true) {
            i = iC * 31;
            if (i2 >= c()) {
                break;
            }
            iC = i + e(i2, nh40Var, 0L).hashCode();
            i2++;
        }
        int iB = b() + i;
        for (int i3 = 0; i3 < b(); i3++) {
            iB = (iB * 31) + d(i3, tg40Var, true).hashCode();
        }
        int iG = g(true);
        while (iG != -1) {
            iB = (iB * 31) + iG;
            iG = j(iG, 0, true);
        }
        return iB;
    }

    public final int i(int i, tg40 tg40Var, nh40 nh40Var, int i2, boolean z) {
        int i3 = d(i, tg40Var, false).c;
        if (e(i3, nh40Var, 0L).l != i) {
            return i + 1;
        }
        int iJ = j(i3, i2, z);
        if (iJ == -1) {
            return -1;
        }
        return e(iJ, nh40Var, 0L).k;
    }

    public int j(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == h(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == h(z) ? g(z) : i + 1;
        }
        ea20.q();
        return 0;
    }

    public int k(int i) {
        if (i == g(false)) {
            return -1;
        }
        return i - 1;
    }

    public final Pair l(nh40 nh40Var, tg40 tg40Var, int i, long j) {
        Pair pairM = m(nh40Var, tg40Var, i, j, 0L);
        pairM.getClass();
        return pairM;
    }

    public final Pair m(nh40 nh40Var, tg40 tg40Var, int i, long j, long j2) {
        i150.a(i, c());
        e(i, nh40Var, j2);
        if (j == -9223372036854775807L) {
            nh40Var.getClass();
            j = 0;
        }
        int i2 = nh40Var.k;
        d(i2, tg40Var, false);
        while (i2 < nh40Var.l) {
            tg40Var.getClass();
            if (j == 0) {
                break;
            }
            int i3 = i2 + 1;
            d(i3, tg40Var, false).getClass();
            if (j < 0) {
                break;
            }
            i2 = i3;
        }
        d(i2, tg40Var, true);
        tg40Var.getClass();
        long j3 = tg40Var.d;
        if (j3 != -9223372036854775807L) {
            j = Math.min(j, j3 - 1);
        }
        long jMax = Math.max(0L, j);
        Object obj = tg40Var.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public tg40 n(Object obj, tg40 tg40Var) {
        return d(a(obj), tg40Var, true);
    }

    public final boolean o() {
        return c() == 0;
    }
}
