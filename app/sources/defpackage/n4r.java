package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n4r implements pgn {
    public final i34 a;
    public final mgl b;
    public t4r c;
    public final v4r d;
    public u5e e;
    public boolean f = false;

    public n4r(i34 i34Var, mgl mglVar, v4r v4rVar) {
        this.a = i34Var;
        this.b = mglVar;
        this.d = v4rVar;
        synchronized (this) {
            this.c = (t4r) mglVar.d();
        }
    }

    @Override // defpackage.pgn
    public final void a(Object obj) {
        j34 j34Var = (j34) obj;
        byte b = 0;
        if (j34Var == j34.CLOSING || j34Var == j34.CLOSED || j34Var == j34.RELEASING || j34Var == j34.RELEASED) {
            b(t4r.IDLE);
            if (this.f) {
                this.f = false;
                u5e u5eVar = this.e;
                if (u5eVar != null) {
                    u5eVar.cancel(false);
                    this.e = null;
                    return;
                }
                return;
            }
            return;
        }
        if ((j34Var == j34.OPENING || j34Var == j34.OPEN || j34Var == j34.PENDING_OPEN) && !this.f) {
            i34 i34Var = this.a;
            b(t4r.IDLE);
            ArrayList arrayList = new ArrayList();
            tw3 tw3Var = new tw3();
            tw3Var.c = new k8t();
            ww3 ww3Var = new ww3(tw3Var);
            tw3Var.b = ww3Var;
            tw3Var.a = cy3.class;
            try {
                hy3 hy3Var = new hy3(tw3Var, i34Var);
                arrayList.add(hy3Var);
                i34Var.m(pg9.b(), hy3Var);
                tw3Var.a = "waitForCaptureResult";
            } catch (Exception e) {
                ww3Var.a(e);
            }
            ed4 ed4VarC0 = k4q.c0(u5e.a(ww3Var), new m4r(this), pg9.b());
            m4r m4rVar = new m4r(this);
            ed4 ed4VarC1 = k4q.c0(ed4VarC0, new ox50(m4rVar, (byte) 26), pg9.b());
            this.e = ed4VarC1;
            vge vgeVar = new vge(this, arrayList, i34Var);
            ed4VarC1.k(new b6e(ed4VarC1, vgeVar, b), pg9.b());
            this.f = true;
        }
    }

    public final void b(t4r t4rVar) {
        synchronized (this) {
            try {
                if (this.c.equals(t4rVar)) {
                    return;
                }
                this.c = t4rVar;
                chj.D("StreamStateObserver", "Update Preview stream state to " + t4rVar);
                this.b.i(t4rVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.pgn
    public final void onError(Throwable th) {
        u5e u5eVar = this.e;
        if (u5eVar != null) {
            u5eVar.cancel(false);
            this.e = null;
        }
        b(t4r.IDLE);
    }
}
