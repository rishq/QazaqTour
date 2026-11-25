package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class oz50 {
    public static void a(int i, int i2) {
        String strB;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strB = b060.b("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    k530.l(fbu.f(i2, "negative size: "));
                    return;
                }
                strB = b060.b("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strB);
        }
    }

    public static void c(int i, int i2) {
        if (i < 0 || i > i2) {
            wg3.m(p(i, i2, "index"));
        }
    }

    public static void e(Object obj, String str) {
        if (obj != null) {
            return;
        }
        k530.j(str);
    }

    public static void i(boolean z) {
        if (z) {
            return;
        }
        qfu.e();
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        k530.l(str);
    }

    public static void l(long j, String str, boolean z) {
        if (z) {
            return;
        }
        k530.l(b060.b(str, Long.valueOf(j)));
    }

    public static void m(String str, Object obj, boolean z) {
        if (z) {
            return;
        }
        k530.l(b060.b(str, obj));
    }

    public static void n(int i, int i2, int i3) {
        String strP;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strP = p(i, i3, "start index");
            } else {
                strP = (i2 < 0 || i2 > i3) ? p(i2, i3, "end index") : b060.b("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strP);
        }
    }

    public static void o(String str, boolean z) {
        if (z) {
            return;
        }
        k530.f(str);
    }

    public static String p(int i, int i2, String str) {
        if (i < 0) {
            return b060.b("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return b060.b("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        k530.l(fbu.f(i2, "negative size: "));
        return null;
    }

    public void b(tr60 tr60Var, Thread thread) {
        qr60.a.lazySet(tr60Var, thread);
    }

    public void d(tr60 tr60Var, tr60 tr60Var2) {
        qr60.b.lazySet(tr60Var, tr60Var2);
    }

    public boolean f(xr60 xr60Var, tr60 tr60Var, tr60 tr60Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = qr60.c;
        while (!atomicReferenceFieldUpdater.compareAndSet(xr60Var, tr60Var, tr60Var2)) {
            if (atomicReferenceFieldUpdater.get(xr60Var) != tr60Var) {
                return false;
            }
        }
        return true;
    }

    public tr60 g(xr60 xr60Var) {
        return (tr60) qr60.c.getAndSet(xr60Var, tr60.c);
    }

    public gp60 h(xr60 xr60Var) {
        return (gp60) qr60.d.getAndSet(xr60Var, gp60.b);
    }

    public boolean k(xr60 xr60Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = qr60.e;
        while (!atomicReferenceFieldUpdater.compareAndSet(xr60Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(xr60Var) != obj) {
                return false;
            }
        }
        return true;
    }
}
