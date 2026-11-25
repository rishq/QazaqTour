package defpackage;

import androidx.compose.runtime.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f3i extends n7l implements fm5, w0f {
    public t61 p;
    public x5i q;
    public lly r;
    public final uhl s = b.d(null, vlf.t);

    public f3i(t61 t61Var, x5i x5iVar, lly llyVar) {
        this.p = t61Var;
        this.q = x5iVar;
        this.r = llyVar;
    }

    @Override // defpackage.w0f
    public final void J(w4n w4nVar) {
        ((nqw) this.s).setValue(w4nVar);
    }

    @Override // defpackage.n7l
    public final void U0() {
        t61 t61Var = this.p;
        if (t61Var.a != null) {
            jmg.c("Expected textInputModifierNode to be null");
        }
        t61Var.a = this;
    }

    @Override // defpackage.n7l
    public final void V0() {
        this.p.k(this);
    }
}
