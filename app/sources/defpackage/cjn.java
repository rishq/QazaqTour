package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cjn extends AtomicReference implements mzn, cj9 {
    public static final zin[] f = new zin[0];
    public static final zin[] g = new zin[0];
    public final bjn b;
    public boolean c;
    public final AtomicReference d = new AtomicReference(f);
    public final AtomicBoolean e = new AtomicBoolean();

    public cjn(bjn bjnVar) {
        this.b = bjnVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (this.c) {
            return;
        }
        this.c = true;
        bjn bjnVar = this.b;
        bjnVar.f();
        for (zin zinVar : (zin[]) this.d.getAndSet(g)) {
            bjnVar.d(zinVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(zin zinVar) {
        zin[] zinVarArr;
        while (true) {
            AtomicReference atomicReference = this.d;
            zin[] zinVarArr2 = (zin[]) atomicReference.get();
            int length = zinVarArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (zinVarArr2[i].equals(zinVar)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                zinVarArr = f;
            } else {
                zin[] zinVarArr3 = new zin[length - 1];
                System.arraycopy(zinVarArr2, 0, zinVarArr3, 0, i);
                System.arraycopy(zinVarArr2, i + 1, zinVarArr3, i, (length - i) - 1);
                zinVarArr = zinVarArr3;
            }
            while (!atomicReference.compareAndSet(zinVarArr2, zinVarArr)) {
                if (atomicReference.get() != zinVarArr2) {
                }
            }
            return;
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.setOnce(this, cj9Var)) {
            for (zin zinVar : (zin[]) this.d.get()) {
                this.b.d(zinVar);
            }
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.d.set(g);
        jj9.dispose(this);
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        if (this.c) {
            return;
        }
        bjn bjnVar = this.b;
        bjnVar.k(obj);
        for (zin zinVar : (zin[]) this.d.get()) {
            bjnVar.d(zinVar);
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.d.get() == g;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        if (this.c) {
            eo1.E(th);
            return;
        }
        this.c = true;
        bjn bjnVar = this.b;
        bjnVar.error(th);
        for (zin zinVar : (zin[]) this.d.getAndSet(g)) {
            bjnVar.d(zinVar);
        }
    }
}
