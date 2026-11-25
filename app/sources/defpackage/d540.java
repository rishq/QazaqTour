package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d540 implements Callable {
    public final k440 b;
    public final String c;
    public final String d;
    public final z140 e;
    public Method f;
    public final int g;
    public final byte h;

    /* JADX WARN: Multi-variable type inference failed */
    public d540(k440 k440Var, String str, String str2, z140 z140Var, int i, int i2) {
        this.b = k440Var;
        this.c = str;
        this.d = str2;
        this.e = z140Var;
        this.g = i;
        this.h = i2;
    }

    public abstract void a();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i;
        k440 k440Var = this.b;
        try {
            long jNanoTime = System.nanoTime();
            Method methodD = k440Var.d(this.c, this.d);
            this.f = methodD;
            if (methodD == null) {
                return null;
            }
            a();
            p340 p340Var = k440Var.k;
            if (p340Var == null || (i = this.g) == Integer.MIN_VALUE) {
                return null;
            }
            p340Var.a(this.h, i, (System.nanoTime() - jNanoTime) / 1000, null, null);
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }
}
