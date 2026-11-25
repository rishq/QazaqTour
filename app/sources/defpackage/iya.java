package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class iya {
    public final va0 a;
    public final AtomicInteger b;
    public final anc c;
    public final a4c d;
    public final dax e;
    public final to6 f;
    public final ch4 g;
    public final ch4 h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final AtomicInteger l;
    public final v2y m;

    public iya(va0 va0Var) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        anc ancVar = new anc(va0Var.a, va0Var.f());
        a4c a4cVar = new a4c();
        dax daxVarG = va0Var.g();
        to6 to6Var = va0Var.c;
        sm3 sm3VarI = ut3.I(Integer.MAX_VALUE, null, null, 6);
        sm3 sm3VarI2 = ut3.I(Integer.MAX_VALUE, null, null, 6);
        daxVarG.getClass();
        this.a = va0Var;
        this.b = atomicInteger;
        this.c = ancVar;
        this.d = a4cVar;
        this.e = daxVarG;
        this.f = to6Var;
        this.g = sm3VarI;
        this.h = sm3VarI2;
        byte b = 1;
        this.l = new AtomicInteger(1);
        this.m = myh.b(new ca6(this, (byte) 11));
        this.i = false;
        this.j = false;
        try {
            Runtime.getRuntime().addShutdownHook(new sa0(new WeakReference(this), b));
        } catch (IllegalStateException unused) {
        }
    }
}
