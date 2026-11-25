package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qdu {
    public final t230 a;
    public final ArrayList b = new ArrayList();

    public qdu(t230 t230Var) {
        this.a = null;
        this.a = t230Var;
    }

    public static long c(u39 u39Var, long j) {
        t230 t230Var = u39Var.d;
        ArrayList arrayList = u39Var.k;
        if (t230Var instanceof jnf) {
            return j;
        }
        int size = arrayList.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            q39 q39Var = (q39) arrayList.get(i);
            if (q39Var instanceof u39) {
                u39 u39Var2 = (u39) q39Var;
                if (u39Var2.d != t230Var) {
                    jMin = Math.min(jMin, c(u39Var2, ((long) u39Var2.f) + j));
                }
            }
        }
        u39 u39Var3 = t230Var.i;
        u39 u39Var4 = t230Var.h;
        if (u39Var != u39Var3) {
            return jMin;
        }
        long j2 = j - t230Var.j();
        return Math.min(Math.min(jMin, c(u39Var4, j2)), j2 - ((long) u39Var4.f));
    }

    public static long d(u39 u39Var, long j) {
        t230 t230Var = u39Var.d;
        ArrayList arrayList = u39Var.k;
        if (t230Var instanceof jnf) {
            return j;
        }
        int size = arrayList.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            q39 q39Var = (q39) arrayList.get(i);
            if (q39Var instanceof u39) {
                u39 u39Var2 = (u39) q39Var;
                if (u39Var2.d != t230Var) {
                    jMax = Math.max(jMax, d(u39Var2, ((long) u39Var2.f) + j));
                }
            }
        }
        u39 u39Var3 = t230Var.h;
        u39 u39Var4 = t230Var.i;
        if (u39Var != u39Var3) {
            return jMax;
        }
        long j2 = t230Var.j() + j;
        return Math.max(Math.max(jMax, d(u39Var4, j2)), j2 - ((long) u39Var4.f));
    }

    public final void a(t230 t230Var) {
        this.b.add(t230Var);
    }

    public final long b(x86 x86Var, int i) {
        float f;
        long j;
        t230 t230Var = this.a;
        if (!(t230Var instanceof cd4) ? i != 0 ? (t230Var instanceof fg20) : (t230Var instanceof y0g) : ((cd4) t230Var).f == i) {
            return 0L;
        }
        u39 u39Var = (i == 0 ? x86Var.d : x86Var.e).h;
        u39 u39Var2 = (i == 0 ? x86Var.d : x86Var.e).i;
        u39 u39Var3 = t230Var.h;
        u39 u39Var4 = t230Var.h;
        u39 u39Var5 = t230Var.i;
        boolean zContains = u39Var3.l.contains(u39Var);
        boolean zContains2 = u39Var5.l.contains(u39Var2);
        long j2 = t230Var.j();
        if (!zContains || !zContains2) {
            if (zContains) {
                return Math.max(d(u39Var4, u39Var4.f), ((long) u39Var4.f) + j2);
            }
            if (zContains2) {
                return Math.max(-c(u39Var5, u39Var5.f), ((long) (-u39Var5.f)) + j2);
            }
            return (t230Var.j() + ((long) u39Var4.f)) - ((long) u39Var5.f);
        }
        long jD = d(u39Var4, 0L);
        long jC = c(u39Var5, 0L);
        long j3 = jD - j2;
        int i2 = u39Var5.f;
        if (j3 >= (-i2)) {
            j3 += (long) i2;
        }
        long j4 = u39Var4.f;
        long j5 = ((-jC) - j2) - j4;
        if (j5 >= j4) {
            j5 -= j4;
        }
        w86 w86Var = t230Var.b;
        if (i == 0) {
            f = w86Var.f0;
        } else if (i == 1) {
            f = w86Var.g0;
        } else {
            w86Var.getClass();
            f = -1.0f;
        }
        if (f > 0.0f) {
            j = (long) ((j3 / (1.0f - f)) + (j5 / f));
        } else {
            j = 0;
        }
        float f2 = j;
        return (((long) u39Var4.f) + ((((long) ((f2 * f) + 0.5f)) + j2) + ((long) u.a(1.0f, f, f2, 0.5f)))) - ((long) u39Var5.f);
    }
}
