package defpackage;

import android.content.Context;
import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tin implements mzn {
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public tin(Context context, String str, jsx jsxVar, boolean z, boolean z2) {
        context.getClass();
        jsxVar.getClass();
        this.d = context;
        this.e = str;
        this.f = jsxVar;
        this.b = z;
        this.c = z2;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public void a() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b = true;
        ((mzn) this.d).a();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
        jj9.replace((e74) this.f, cj9Var);
    }

    @Override // defpackage.mzn
    public void g(Object obj) {
        if (this.c) {
            return;
        }
        ((mzn) this.d).g(obj);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void onError(Throwable th) {
        mzn mznVar = (mzn) this.d;
        if (this.b) {
            if (this.c) {
                eo1.E(th);
                return;
            } else {
                mznVar.onError(th);
                return;
            }
        }
        this.b = true;
        try {
            njn njnVar = (njn) ((x3e) this.e).apply(th);
            if (njnVar != null) {
                njnVar.b(this);
                return;
            }
            NullPointerException nullPointerException = new NullPointerException("Observable is null");
            nullPointerException.initCause(th);
            mznVar.onError(nullPointerException);
        } catch (Throwable th2) {
            hvo.K(th2);
            mznVar.onError(new CompositeException(th, th2));
        }
    }

    public tin(mzn mznVar, x3e x3eVar) {
        this.d = mznVar;
        this.e = x3eVar;
        this.f = new e74((byte) 3);
    }
}
