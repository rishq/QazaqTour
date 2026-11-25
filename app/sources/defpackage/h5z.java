package defpackage;

import com.qazaqtour.shared.tooltips.domain.Tooltip;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h5z extends bl20 {
    public final ozq c;
    public final ok9 d;
    public final zk9 e;
    public final m8y f;
    public final k98 g;
    public final ly6 h;
    public final e6x i;
    public final g1s j;

    public h5z(ozq ozqVar, ok9 ok9Var, zk9 zk9Var, m8y m8yVar, k98 k98Var, ly6 ly6Var) {
        ozqVar.getClass();
        m8yVar.getClass();
        k98Var.getClass();
        this.c = ozqVar;
        this.d = ok9Var;
        this.e = zk9Var;
        this.f = m8yVar;
        this.g = k98Var;
        this.h = ly6Var;
        e6x e6xVarO = al6.O(y9a.b);
        this.i = e6xVarO;
        this.j = oo3.s(e6xVarO);
        C6();
    }

    public final void B6(Tooltip tooltip, boolean z) {
        tooltip.getClass();
        bg8 bg8VarA = h4z.a(tooltip);
        if (bg8VarA != null) {
            this.c.f(bg8VarA, Boolean.TRUE, kzq.Apply);
            if (tooltip instanceof Tooltip.RecordingDetail.CropRecording) {
                ly6 ly6Var = this.h;
                v0s v0sVar = ly6Var.b;
                dgh[] dghVarArr = ly6.g;
                v0sVar.setValue(ly6Var, dghVarArr[0], 0);
                ly6Var.c.setValue(ly6Var, dghVarArr[1], 0);
                ly6Var.d.setValue(ly6Var, dghVarArr[2], 0L);
                ly6Var.e.setValue(ly6Var, dghVarArr[3], Boolean.FALSE);
            }
        }
        if (z) {
            C6();
        }
    }

    public final void C6() {
        ln1.f0(a930.G(this), null, null, new g5z(this, null), 3);
    }
}
