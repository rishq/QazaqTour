package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fn5 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b;
    public static final /* synthetic */ long c;
    public static final /* synthetic */ long d;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = rp.a;
        c = unsafe.objectFieldOffset(fn5.class.getDeclaredField("_next$volatile"));
        b = AtomicReferenceFieldUpdater.newUpdater(fn5.class, Object.class, "_prev$volatile");
        d = unsafe.objectFieldOffset(fn5.class.getDeclaredField("_prev$volatile"));
    }

    public fn5(nbv nbvVar) {
        this._prev$volatile = nbvVar;
    }

    public final void b() {
        rp.a.putObjectVolatile(this, d, (Object) null);
    }

    public final fn5 c() {
        Object objectVolatile = rp.a.getObjectVolatile(this, c);
        if (objectVolatile == cn1.b) {
            return null;
        }
        return (fn5) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        Unsafe unsafe;
        Object objectVolatile;
        fn5 fn5VarC;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = rp.a;
            long j = d;
            fn5 fn5Var = (fn5) unsafe2.getObjectVolatile(this, j);
            while (fn5Var != null && fn5Var.d()) {
                fn5Var = (fn5) rp.a.getObjectVolatile(fn5Var, j);
            }
            fn5 fn5VarC2 = c();
            fn5VarC2.getClass();
            while (fn5VarC2.d() && (fn5VarC = fn5VarC2.c()) != null) {
                fn5VarC2 = fn5VarC;
            }
            do {
                unsafe = rp.a;
                objectVolatile = unsafe.getObjectVolatile(fn5VarC2, j);
            } while (!sh5.z(fn5VarC2, objectVolatile, ((fn5) objectVolatile) == null ? null : fn5Var));
            if (fn5Var != null) {
                unsafe.putObjectVolatile(fn5Var, c, fn5VarC2);
            }
            if (!fn5VarC2.d() || fn5VarC2.c() == null) {
                if (fn5Var == null || !fn5Var.d()) {
                    return;
                }
            }
        }
    }
}
