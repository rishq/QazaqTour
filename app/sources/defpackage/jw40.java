package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jw40 extends gw40 {
    public static final Unsafe b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new c3((byte) 2));
            }
            try {
                d = unsafe.objectFieldOffset(nw40.class.getDeclaredField(DateTokenConverter.CONVERTER_KEY));
                c = unsafe.objectFieldOffset(nw40.class.getDeclaredField("c"));
                e = unsafe.objectFieldOffset(nw40.class.getDeclaredField("b"));
                f = unsafe.objectFieldOffset(kw40.class.getDeclaredField("a"));
                g = unsafe.objectFieldOffset(kw40.class.getDeclaredField("b"));
                b = unsafe;
            } catch (NoSuchFieldException e2) {
                i1f.q(e2);
            }
        } catch (PrivilegedActionException e3) {
            rbc.i("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override // defpackage.gw40
    public final yv40 b(z450 z450Var) {
        yv40 yv40Var;
        yv40 yv40Var2 = yv40.d;
        do {
            yv40Var = z450Var.c;
            if (yv40Var2 == yv40Var) {
                break;
            }
        } while (!i(z450Var, yv40Var, yv40Var2));
        return yv40Var;
    }

    @Override // defpackage.gw40
    public final kw40 d(z450 z450Var) {
        kw40 kw40Var;
        kw40 kw40Var2 = kw40.c;
        do {
            kw40Var = z450Var.d;
            if (kw40Var2 == kw40Var) {
                break;
            }
        } while (!k(z450Var, kw40Var, kw40Var2));
        return kw40Var;
    }

    @Override // defpackage.gw40
    public final void f(kw40 kw40Var, kw40 kw40Var2) {
        b.putObject(kw40Var, g, kw40Var2);
    }

    @Override // defpackage.gw40
    public final void h(kw40 kw40Var, Thread thread) {
        b.putObject(kw40Var, f, thread);
    }

    @Override // defpackage.gw40
    public final boolean i(z450 z450Var, yv40 yv40Var, yv40 yv40Var2) {
        return ox40.c(b, z450Var, c, yv40Var, yv40Var2);
    }

    @Override // defpackage.gw40
    public final boolean j(nw40 nw40Var, Object obj, Object obj2) {
        return ox40.c(b, nw40Var, e, obj, obj2);
    }

    @Override // defpackage.gw40
    public final boolean k(nw40 nw40Var, kw40 kw40Var, kw40 kw40Var2) {
        return ox40.c(b, nw40Var, d, kw40Var, kw40Var2);
    }
}
