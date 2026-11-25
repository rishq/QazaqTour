package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ygn extends AtomicInteger implements cj9 {
    public final mzn b;
    public final x3e c;
    public final xgn[] d;
    public Object[] e;
    public final tzw f;
    public volatile boolean g;
    public volatile boolean h;
    public final c92 i = new c92();
    public int j;
    public int k;

    public ygn(mzn mznVar, x3e x3eVar, int i, int i2) {
        this.b = mznVar;
        this.c = x3eVar;
        this.e = new Object[i];
        xgn[] xgnVarArr = new xgn[i];
        for (int i3 = 0; i3 < i; i3++) {
            xgnVarArr[i3] = new xgn(this, i3, (byte) 0);
        }
        this.d = xgnVarArr;
        this.f = new tzw(i2);
    }

    public final void a() {
        for (xgn xgnVar : this.d) {
            xgnVar.getClass();
            jj9.dispose(xgnVar);
        }
    }

    public final void b(tzw tzwVar) {
        synchronized (this) {
            this.e = null;
        }
        tzwVar.clear();
    }

    public final void c() {
        if (getAndIncrement() != 0) {
            return;
        }
        tzw tzwVar = this.f;
        mzn mznVar = this.b;
        int iAddAndGet = 1;
        while (!this.g) {
            if (this.i.get() != null) {
                a();
                b(tzwVar);
                c92 c92Var = this.i;
                c92Var.getClass();
                mznVar.onError(jza.b(c92Var));
                return;
            }
            boolean z = this.h;
            Object[] objArr = (Object[]) tzwVar.poll();
            boolean z2 = objArr == null;
            if (z && z2) {
                b(tzwVar);
                c92 c92Var2 = this.i;
                c92Var2.getClass();
                Throwable thB = jza.b(c92Var2);
                if (thB == null) {
                    mznVar.a();
                    return;
                } else {
                    mznVar.onError(thB);
                    return;
                }
            }
            if (z2) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                try {
                    Object objApply = this.c.apply(objArr);
                    cn1.d0(objApply, "The combiner returned a null value");
                    mznVar.g(objApply);
                } catch (Throwable th) {
                    hvo.K(th);
                    c92 c92Var3 = this.i;
                    c92Var3.getClass();
                    jza.a(c92Var3, th);
                    a();
                    b(tzwVar);
                    c92 c92Var4 = this.i;
                    c92Var4.getClass();
                    mznVar.onError(jza.b(c92Var4));
                    return;
                }
            }
        }
        b(tzwVar);
    }

    @Override // defpackage.cj9
    public final void dispose() {
        if (this.g) {
            return;
        }
        this.g = true;
        a();
        if (getAndIncrement() == 0) {
            b(this.f);
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.g;
    }
}
