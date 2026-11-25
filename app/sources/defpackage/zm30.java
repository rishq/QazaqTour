package defpackage;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zm30 extends bp30 {
    public final o52 g;
    public final o1f h;

    public zm30(g8i g8iVar, o1f o1fVar, GoogleApiAvailability googleApiAvailability) {
        super(g8iVar, googleApiAvailability);
        this.g = new o52(0);
        this.h = o1fVar;
        g8iVar.g("ConnectionlessLifecycleHelper", this);
    }

    @Override // defpackage.q7i
    public final void f() {
        if (this.g.isEmpty()) {
            return;
        }
        this.h.e(this);
    }

    @Override // defpackage.bp30, defpackage.q7i
    public final void h() {
        this.c = true;
        if (this.g.isEmpty()) {
            return;
        }
        this.h.e(this);
    }

    @Override // defpackage.bp30, defpackage.q7i
    public final void i() {
        this.c = false;
        o1f o1fVar = this.h;
        o1fVar.getClass();
        synchronized (o1f.s) {
            try {
                if (o1fVar.l == this) {
                    o1fVar.l = null;
                    o1fVar.m.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.bp30
    public final void j(ConnectionResult connectionResult, int i) {
        this.h.h(connectionResult, i);
    }

    @Override // defpackage.bp30
    public final void k() {
        ap30 ap30Var = this.h.o;
        ap30Var.sendMessage(ap30Var.obtainMessage(3));
    }
}
