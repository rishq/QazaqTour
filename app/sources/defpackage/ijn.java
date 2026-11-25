package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ijn implements mzn, cj9 {
    public final /* synthetic */ byte b = 1;
    public Object c;
    public cj9 d;
    public boolean e;
    public final Object f;
    public Object g;

    public ijn(mzn mznVar, ga3 ga3Var, Object obj) {
        this.f = mznVar;
        this.g = ga3Var;
        this.c = obj;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        byte b = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (!this.e) {
                    this.e = true;
                    ((mzn) obj).a();
                    break;
                }
                break;
            default:
                if (!this.e) {
                    this.e = true;
                    Object obj2 = this.g;
                    this.g = null;
                    if (obj2 == null) {
                        obj2 = this.c;
                    }
                    hfw hfwVar = (hfw) obj;
                    if (obj2 == null) {
                        hfwVar.onError(new NoSuchElementException());
                    } else {
                        hfwVar.onSuccess(obj2);
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        byte b = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                mzn mznVar = (mzn) obj;
                if (jj9.validate(this.d, cj9Var)) {
                    this.d = cj9Var;
                    mznVar.c(this);
                    mznVar.g(this.c);
                }
                break;
            default:
                if (jj9.validate(this.d, cj9Var)) {
                    this.d = cj9Var;
                    ((hfw) obj).c(this);
                }
                break;
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        switch (this.b) {
            case 0:
                this.d.dispose();
                break;
            default:
                this.d.dispose();
                break;
        }
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        byte b = this.b;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                if (!this.e) {
                    try {
                        Object objApply = ((ga3) this.g).apply(this.c, obj);
                        cn1.d0(objApply, "The accumulator returned a null value");
                        this.c = objApply;
                        ((mzn) obj2).g(objApply);
                    } catch (Throwable th) {
                        hvo.K(th);
                        this.d.dispose();
                        onError(th);
                        return;
                    }
                    break;
                }
                break;
            default:
                if (!this.e) {
                    if (this.g == null) {
                        this.g = obj;
                    } else {
                        this.e = true;
                        this.d.dispose();
                        ((hfw) obj2).onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.d.isDisposed();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        switch (this.b) {
            case 0:
                if (!this.e) {
                    this.e = true;
                    ((mzn) this.f).onError(th);
                } else {
                    eo1.E(th);
                }
                break;
            default:
                if (!this.e) {
                    this.e = true;
                    ((hfw) this.f).onError(th);
                } else {
                    eo1.E(th);
                }
                break;
        }
    }

    public ijn(hfw hfwVar, Object obj) {
        this.f = hfwVar;
        this.c = obj;
    }
}
