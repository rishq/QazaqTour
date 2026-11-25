package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class raz implements paz {
    public final qaz a;
    public final xp30 b;
    public final ud5 c;

    public raz(qaz qazVar, xp30 xp30Var, ud5 ud5Var) {
        xp30Var.getClass();
        this.a = qazVar;
        this.b = xp30Var;
        this.c = ud5Var;
    }

    @Override // defpackage.paz
    public final wtw a(String str, qi6 qi6Var, suw suwVar, Long l) {
        tuw tuwVar;
        ri6 uboVar;
        suwVar.getClass();
        long jLongValue = l != null ? l.longValue() : this.b.E();
        ztw ztwVarA = this.a.a(str);
        int i = uuw.a[suwVar.ordinal()];
        if (i == 1) {
            tuwVar = tuw.INTERNAL;
        } else if (i == 2) {
            tuwVar = tuw.CLIENT;
        } else if (i == 3) {
            tuwVar = tuw.SERVER;
        } else if (i == 4) {
            tuwVar = tuw.PRODUCER;
        } else {
            if (i != 5) {
                k530.a();
                return null;
            }
            tuwVar = tuw.CONSUMER;
        }
        ztw ztwVarH = ztwVarA.m(tuwVar).h(jLongValue);
        if (qi6Var != null) {
            si6 si6Var = qi6Var instanceof si6 ? (si6) qi6Var : null;
            if (si6Var == null || (uboVar = si6Var.a) == null) {
                uboVar = new ubo(qi6Var);
            }
            ztwVarH.t(uboVar);
        } else {
            ztwVarH.c();
        }
        vtw vtwVarB = ztwVarH.b();
        vtwVarB.getClass();
        ytw ytwVar = new ytw(vtwVarB, this.b, qi6Var != null ? new ubo(qi6Var) : ri6.current(), suwVar, this.c);
        vtwVarB.d(str);
        return ytwVar;
    }
}
