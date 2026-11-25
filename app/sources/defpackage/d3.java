package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d3 extends d0f {
    public static final Unsafe l;
    public static final long m;
    public static final long n;
    public static final long o;
    public static final long p;
    public static final long q;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new c3((byte) 0));
            }
            try {
                n = unsafe.objectFieldOffset(g3.class.getDeclaredField(DateTokenConverter.CONVERTER_KEY));
                m = unsafe.objectFieldOffset(g3.class.getDeclaredField("c"));
                o = unsafe.objectFieldOffset(g3.class.getDeclaredField("b"));
                p = unsafe.objectFieldOffset(e3.class.getDeclaredField("a"));
                q = unsafe.objectFieldOffset(e3.class.getDeclaredField("b"));
                l = unsafe;
            } catch (NoSuchFieldException e) {
                i1f.q(e);
            }
        } catch (PrivilegedActionException e2) {
            rbc.i("Could not initialize intrinsics", e2.getCause());
        }
    }

    @Override // defpackage.d0f
    public final boolean F(g3 g3Var, t2 t2Var, t2 t2Var2) {
        while (true) {
            Unsafe unsafe = l;
            long j = m;
            g3 g3Var2 = g3Var;
            t2 t2Var3 = t2Var;
            t2 t2Var4 = t2Var2;
            if (unsafe.compareAndSwapObject(g3Var2, j, t2Var3, t2Var4)) {
                return true;
            }
            if (unsafe.getObject(g3Var2, j) != t2Var3) {
                return false;
            }
            g3Var = g3Var2;
            t2Var = t2Var3;
            t2Var2 = t2Var4;
        }
    }

    @Override // defpackage.d0f
    public final boolean G(g3 g3Var, Object obj, Object obj2) {
        while (true) {
            Unsafe unsafe = l;
            long j = o;
            g3 g3Var2 = g3Var;
            Object obj3 = obj;
            Object obj4 = obj2;
            if (unsafe.compareAndSwapObject(g3Var2, j, obj3, obj4)) {
                return true;
            }
            if (unsafe.getObject(g3Var2, j) != obj3) {
                return false;
            }
            g3Var = g3Var2;
            obj = obj3;
            obj2 = obj4;
        }
    }

    @Override // defpackage.d0f
    public final boolean H(g3 g3Var, e3 e3Var, e3 e3Var2) {
        while (true) {
            Unsafe unsafe = l;
            long j = n;
            g3 g3Var2 = g3Var;
            e3 e3Var3 = e3Var;
            e3 e3Var4 = e3Var2;
            if (unsafe.compareAndSwapObject(g3Var2, j, e3Var3, e3Var4)) {
                return true;
            }
            if (unsafe.getObject(g3Var2, j) != e3Var3) {
                return false;
            }
            g3Var = g3Var2;
            e3Var = e3Var3;
            e3Var2 = e3Var4;
        }
    }

    @Override // defpackage.d0f
    public final t2 S(g3 g3Var) {
        t2 t2Var;
        t2 t2Var2 = t2.d;
        do {
            t2Var = g3Var.c;
            if (t2Var2 == t2Var) {
                break;
            }
        } while (!F(g3Var, t2Var, t2Var2));
        return t2Var;
    }

    @Override // defpackage.d0f
    public final void S0(e3 e3Var, e3 e3Var2) {
        l.putObject(e3Var, q, e3Var2);
    }

    @Override // defpackage.d0f
    public final e3 T(g3 g3Var) {
        e3 e3Var;
        e3 e3Var2 = e3.c;
        do {
            e3Var = g3Var.d;
            if (e3Var2 == e3Var) {
                break;
            }
        } while (!H(g3Var, e3Var, e3Var2));
        return e3Var;
    }

    @Override // defpackage.d0f
    public final void T0(e3 e3Var, Thread thread) {
        l.putObject(e3Var, p, thread);
    }
}
