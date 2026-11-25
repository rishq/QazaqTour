package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y7n implements mu5 {
    public final tcn b;

    public y7n(tcn tcnVar) {
        this.b = tcnVar;
    }

    @Override // defpackage.mu5
    public final void U2(v8n v8nVar, hr10 hr10Var) {
        hr10Var.getClass();
        lr10 lr10Var = v8nVar.b;
        ((mu5) this.b.b.h).U2(new v8n(0, lr10Var), hr10Var);
        a(new u8n(lr10Var.b.a, hr10Var, v8nVar.a, lr10Var.e));
    }

    public final void a(u8n u8nVar) {
        rcn rcnVar = this.b.c;
        oe0 oe0Var = oe0.NotificationPage;
        oe0Var.getClass();
        hz0 hz0Var = rcnVar.a;
        hr10 hr10Var = u8nVar.b;
        String string = hr10Var.b.toString();
        long j = u8nVar.c;
        ue0 ue0VarV = pjf.V(hr10Var.b);
        String strValueOf = String.valueOf(rcnVar.c.k.p());
        String strValueOf2 = String.valueOf(u8nVar.a);
        kr10 kr10Var = u8nVar.d;
        ir10 ir10Var = kr10Var.a;
        double d = ir10Var.d;
        hz0Var.b(new g55(string, -1L, rcn.d(kr10Var, rcnVar.d), oe0Var, Long.valueOf(j), ir10Var.a, Double.valueOf(d), ir10Var.c, ue0VarV, strValueOf, strValueOf2));
    }

    public final void b(r7n r7nVar) {
        mr10 mr10VarF;
        tcn tcnVar = this.b;
        k3l k3lVar = tcnVar.b;
        if (r7nVar instanceof g7n) {
            g7n g7nVar = (g7n) r7nVar;
            i7n i7nVar = g7nVar.k;
            if (i7nVar != null) {
                ((b55) ((lnc) k3lVar.c)).h(new ydw(null, false, new vyu(g7nVar.b), i7nVar.a));
                return;
            }
            return;
        }
        if (r7nVar instanceof h7n) {
            i7n i7nVar2 = ((h7n) r7nVar).j;
            if (i7nVar2 != null) {
                k3lVar.v(i7nVar2.a);
                return;
            }
            return;
        }
        if (!(r7nVar instanceof l7n) && !(r7nVar instanceof n7n)) {
            if (r7nVar instanceof k7n) {
                ((b55) ((lnc) tcnVar.b.c)).a.D(((k7n) r7nVar).i.getRemoteId(), null);
                return;
            } else if (r7nVar instanceof o7n) {
                ((b55) ((lnc) k3lVar.c)).e();
                return;
            } else {
                k530.a();
                return;
            }
        }
        p7n p7nVar = r7nVar instanceof p7n ? (p7n) r7nVar : null;
        if (p7nVar == null || (mr10VarF = p7nVar.f()) == null) {
            return;
        }
        lr10 lr10Var = mr10VarF instanceof lr10 ? (lr10) mr10VarF : null;
        if (lr10Var != null) {
            ((b55) ((lnc) tcnVar.b.c)).a.D(lr10Var.b.a, null);
        }
    }
}
