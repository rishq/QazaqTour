package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xgn extends AtomicReference implements mzn, hfw {
    public final /* synthetic */ byte b;
    public final int c;
    public final AtomicInteger d;

    public /* synthetic */ xgn(AtomicInteger atomicInteger, int i, byte b) {
        this.b = b;
        this.d = atomicInteger;
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0021 A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:4:0x0007, B:6:0x000b, B:10:0x000f, B:15:0x0019, B:18:0x0023, B:17:0x0021), top: B:25:0x0007 }] */
    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public void a() {
        ygn ygnVar = (ygn) this.d;
        int i = this.c;
        synchronized (ygnVar) {
            try {
                Object[] objArr = ygnVar.e;
                if (objArr == null) {
                    return;
                }
                boolean z = objArr[i] == null;
                if (z) {
                    ygnVar.h = true;
                } else {
                    int i2 = ygnVar.k + 1;
                    ygnVar.k = i2;
                    if (i2 == objArr.length) {
                        ygnVar.h = true;
                    }
                }
                if (z) {
                    ygnVar.a();
                }
                ygnVar.c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        switch (this.b) {
            case 0:
                jj9.setOnce(this, cj9Var);
                break;
            default:
                jj9.setOnce(this, cj9Var);
                break;
        }
    }

    @Override // defpackage.mzn
    public void g(Object obj) {
        boolean z;
        ygn ygnVar = (ygn) this.d;
        int i = this.c;
        synchronized (ygnVar) {
            try {
                Object[] objArr = ygnVar.e;
                if (objArr == null) {
                    return;
                }
                Object obj2 = objArr[i];
                int i2 = ygnVar.j;
                if (obj2 == null) {
                    i2++;
                    ygnVar.j = i2;
                }
                objArr[i] = obj;
                if (i2 == objArr.length) {
                    ygnVar.f.offer(objArr.clone());
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ygnVar.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        byte b = this.b;
        AtomicInteger atomicInteger = this.d;
        switch (b) {
            case 0:
                ygn ygnVar = (ygn) atomicInteger;
                c92 c92Var = ygnVar.i;
                c92Var.getClass();
                if (!jza.a(c92Var, th)) {
                    eo1.E(th);
                } else {
                    ygnVar.a();
                    ygnVar.c();
                }
                break;
            default:
                ((tgw) atomicInteger).a(th, this.c);
                break;
        }
    }

    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        tgw tgwVar = (tgw) this.d;
        hfw hfwVar = tgwVar.b;
        Object[] objArr = tgwVar.e;
        objArr[this.c] = obj;
        if (tgwVar.decrementAndGet() == 0) {
            try {
                Object objApply = tgwVar.c.apply(objArr);
                cn1.d0(objApply, "The zipper returned a null value");
                hfwVar.onSuccess(objApply);
            } catch (Throwable th) {
                hvo.K(th);
                hfwVar.onError(th);
            }
        }
    }
}
