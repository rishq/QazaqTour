package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sr60 extends oz50 {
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
                unsafe = (Unsafe) AccessController.doPrivileged(c3.b);
            }
            try {
                c = unsafe.objectFieldOffset(xr60.class.getDeclaredField(DateTokenConverter.CONVERTER_KEY));
                b = unsafe.objectFieldOffset(xr60.class.getDeclaredField("c"));
                d = unsafe.objectFieldOffset(xr60.class.getDeclaredField("b"));
                e = unsafe.objectFieldOffset(tr60.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(tr60.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                i1f.q(e2);
            }
        } catch (PrivilegedActionException e3) {
            rbc.i("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override // defpackage.oz50
    public final void b(tr60 tr60Var, Thread thread) {
        a.putObject(tr60Var, e, thread);
    }

    @Override // defpackage.oz50
    public final void d(tr60 tr60Var, tr60 tr60Var2) {
        a.putObject(tr60Var, f, tr60Var2);
    }

    @Override // defpackage.oz50
    public final boolean f(xr60 xr60Var, tr60 tr60Var, tr60 tr60Var2) {
        while (true) {
            Unsafe unsafe = a;
            long j = c;
            xr60 xr60Var2 = xr60Var;
            tr60 tr60Var3 = tr60Var;
            tr60 tr60Var4 = tr60Var2;
            if (unsafe.compareAndSwapObject(xr60Var2, j, tr60Var3, tr60Var4)) {
                return true;
            }
            if (unsafe.getObject(xr60Var2, j) != tr60Var3) {
                return false;
            }
            xr60Var = xr60Var2;
            tr60Var = tr60Var3;
            tr60Var2 = tr60Var4;
        }
    }

    @Override // defpackage.oz50
    public final tr60 g(xr60 xr60Var) {
        tr60 tr60Var;
        tr60 tr60Var2 = tr60.c;
        do {
            tr60Var = xr60Var.d;
            if (tr60Var2 == tr60Var) {
                break;
            }
        } while (!f(xr60Var, tr60Var, tr60Var2));
        return tr60Var;
    }

    @Override // defpackage.oz50
    public final gp60 h(xr60 xr60Var) {
        gp60 gp60Var;
        gp60 gp60Var2 = gp60.b;
        loop0: while (true) {
            gp60Var = xr60Var.c;
            if (gp60Var2 != gp60Var) {
                Unsafe unsafe = a;
                long j = b;
                xr60 xr60Var2 = xr60Var;
                while (!unsafe.compareAndSwapObject(xr60Var2, j, gp60Var, gp60Var2)) {
                    if (unsafe.getObject(xr60Var2, j) != gp60Var) {
                        xr60Var = xr60Var2;
                    }
                }
                break loop0;
            }
            break;
        }
        return gp60Var;
    }

    @Override // defpackage.oz50
    public final boolean k(xr60 xr60Var, Object obj, Object obj2) {
        while (true) {
            Unsafe unsafe = a;
            long j = d;
            xr60 xr60Var2 = xr60Var;
            Object obj3 = obj;
            Object obj4 = obj2;
            if (unsafe.compareAndSwapObject(xr60Var2, j, obj3, obj4)) {
                return true;
            }
            if (unsafe.getObject(xr60Var2, j) != obj3) {
                return false;
            }
            xr60Var = xr60Var2;
            obj = obj3;
            obj2 = obj4;
        }
    }
}
