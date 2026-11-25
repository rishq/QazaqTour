package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j1e {
    public final tfj a;

    public j1e(tfj tfjVar) {
        tfjVar.getClass();
        this.a = tfjVar;
    }

    public final voy a(x20 x20Var) {
        tfj.i(this.a, "FreeTrialCopyEngine.GetUpsellUpsellPricingText", "Getting copy for " + x20Var, null, 12);
        n20 n20Var = x20Var.c;
        m10 m10Var = x20Var.b;
        boolean zV = coi.v(1, n20Var.a);
        int i = R.string.mod_upsell_default_pricing_trial7free_monthly_offer;
        if (!zV) {
            if (coi.v(2, n20Var.a)) {
                i = R.string.mod_upsell_default_pricing_trial14free_monthly_offer;
            } else if (yqk.s(n20Var.a, new t10(1))) {
                i = R.string.mod_upsell_default_pricing_trial1mfree_monthly_offer;
            }
        }
        return new voy(i, new apy(m10Var.b.c), new apy(mri.H(m10Var)));
    }
}
