package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class me5 extends AtomicReference implements oe5, cj9, Runnable, hfw {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;
    public Object e;

    public me5(hfw hfwVar, ddw ddwVar) {
        this.b = (byte) 2;
        this.c = hfwVar;
        this.e = ddwVar;
        this.d = new e74((byte) 3);
    }

    @Override // defpackage.oe5, defpackage.hnk
    public void a() {
        switch (this.b) {
            case 0:
                jj9.replace(this, ((qvu) this.d).c(this));
                break;
            default:
                ((oe5) this.c).a();
                break;
        }
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        switch (this.b) {
            case 0:
                if (jj9.setOnce(this, cj9Var)) {
                    ((oe5) this.c).c(this);
                }
                break;
            case 1:
                jj9.setOnce(this, cj9Var);
                break;
            default:
                jj9.setOnce(this, cj9Var);
                break;
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                jj9.dispose(this);
                break;
            case 1:
                jj9.dispose(this);
                jj9.dispose((e74) obj);
                break;
            default:
                jj9.dispose(this);
                jj9.dispose((e74) obj);
                break;
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
        }
        return jj9.isDisposed((cj9) get());
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        switch (this.b) {
            case 0:
                this.e = th;
                jj9.replace(this, ((qvu) this.d).c(this));
                break;
            case 1:
                ((oe5) this.c).onError(th);
                break;
            default:
                ((hfw) this.c).onError(th);
                break;
        }
    }

    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        ((hfw) this.c).onSuccess(obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                oe5 oe5Var = (oe5) this.c;
                Throwable th = (Throwable) this.e;
                if (th == null) {
                    oe5Var.a();
                } else {
                    this.e = null;
                    oe5Var.onError(th);
                }
                break;
            case 1:
                ((xd5) this.e).i(this);
                break;
            default:
                ((ddw) this.e).j(this);
                break;
        }
    }

    public me5(oe5 oe5Var, qvu qvuVar) {
        this.b = (byte) 0;
        this.c = oe5Var;
        this.d = qvuVar;
    }

    public me5(oe5 oe5Var, xd5 xd5Var) {
        this.b = (byte) 1;
        this.c = oe5Var;
        this.e = xd5Var;
        this.d = new e74((byte) 3);
    }
}
