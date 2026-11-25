package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class kgd extends AtomicReference implements vid {
    public final jgd b;
    public final int c;
    public final int d;
    public final int e;
    public int f;

    public kgd(jgd jgdVar, int i, int i2) {
        this.b = jgdVar;
        this.c = i;
        this.d = i2;
        this.e = i2 - (i2 >> 2);
    }

    @Override // defpackage.xhx
    public final void a() {
        int i;
        jgd jgdVar = this.b;
        int i2 = this.c;
        synchronized (jgdVar) {
            try {
                Object[] objArr = jgdVar.f;
                if (objArr[i2] != null && (i = jgdVar.i + 1) != objArr.length) {
                    jgdVar.i = i;
                } else {
                    jgdVar.l = true;
                    jgdVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        int i = this.f + 1;
        if (i != this.e) {
            this.f = i;
        } else {
            this.f = 0;
            ((bix) get()).request(i);
        }
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        zjx.setOnce(this, bixVar, this.d);
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        boolean z;
        jgd jgdVar = this.b;
        int i = this.c;
        synchronized (jgdVar) {
            try {
                Object[] objArr = jgdVar.f;
                int i2 = jgdVar.h;
                if (objArr[i] == null) {
                    i2++;
                    jgdVar.h = i2;
                }
                objArr[i] = obj;
                if (objArr.length == i2) {
                    jgdVar.e.a(jgdVar.d[i], objArr.clone());
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            jgdVar.d[i].b();
        } else {
            jgdVar.f();
        }
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        jgd jgdVar = this.b;
        if (!jza.a(jgdVar.m, th)) {
            eo1.E(th);
            return;
        }
        jgdVar.b();
        jgdVar.l = true;
        jgdVar.f();
    }
}
