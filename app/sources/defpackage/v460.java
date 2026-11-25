package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v460 extends a050 {
    public static final Unsafe a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new c3((byte) 4));
            }
            try {
                c = unsafe.objectFieldOffset(x460.class.getDeclaredField(DateTokenConverter.CONVERTER_KEY));
                b = unsafe.objectFieldOffset(x460.class.getDeclaredField("c"));
                d = unsafe.objectFieldOffset(x460.class.getDeclaredField("b"));
                e = unsafe.objectFieldOffset(w460.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(w460.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                i1f.q(e2);
            }
        } catch (PrivilegedActionException e3) {
            rbc.i("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override // defpackage.a050
    public final q460 a(x460 x460Var) {
        q460 q460Var;
        q460 q460Var2 = q460.d;
        do {
            q460Var = x460Var.c;
            if (q460Var2 == q460Var) {
                break;
            }
        } while (!g(x460Var, q460Var, q460Var2));
        return q460Var;
    }

    @Override // defpackage.a050
    public final w460 c(x460 x460Var) {
        w460 w460Var;
        w460 w460Var2 = w460.c;
        do {
            w460Var = x460Var.d;
            if (w460Var2 == w460Var) {
                break;
            }
        } while (!i(x460Var, w460Var, w460Var2));
        return w460Var;
    }

    @Override // defpackage.a050
    public final void e(w460 w460Var, w460 w460Var2) {
        a.putObject(w460Var, f, w460Var2);
    }

    @Override // defpackage.a050
    public final void f(w460 w460Var, Thread thread) {
        a.putObject(w460Var, e, thread);
    }

    @Override // defpackage.a050
    public final boolean g(x460 x460Var, q460 q460Var, q460 q460Var2) {
        return e350.b(a, x460Var, b, q460Var, q460Var2);
    }

    @Override // defpackage.a050
    public final boolean h(x460 x460Var, Object obj, Object obj2) {
        return e350.b(a, x460Var, d, obj, obj2);
    }

    @Override // defpackage.a050
    public final boolean i(x460 x460Var, w460 w460Var, w460 w460Var2) {
        return e350.b(a, x460Var, c, w460Var, w460Var2);
    }
}
