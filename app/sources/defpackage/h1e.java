package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h1e {
    public final tfj a;
    public final k1e b;

    public h1e(tfj tfjVar, k1e k1eVar) {
        tfjVar.getClass();
        k1eVar.getClass();
        this.a = tfjVar;
        this.b = k1eVar;
    }

    public final uoy a(x20 x20Var) {
        tfj.i(this.a, "FreeTrialCopyEngine.GetSpotlightUpsellTrialCopy", "Getting pricing text for " + x20Var, null, 12);
        n20 n20Var = x20Var.c;
        m10 m10Var = x20Var.b;
        boolean zV = coi.v(1, n20Var.a);
        int i = R.string.spotlight_upsell_sticky_footer_trial_pricing_text;
        if (!zV) {
            if (coi.v(2, n20Var.a)) {
                i = R.string.spotlight_upsell_sticky_footer_trial14_pricing_text;
            } else if (yqk.s(n20Var.a, new t10(1))) {
                i = R.string.spotlight_upsell_sticky_footer_trial1m_pricing_text;
            }
        }
        return new uoy(i, dpy.f(m10Var.b.c), new apy(mri.H(m10Var)));
    }

    public final cpy b(x20 x20Var, boolean z, bpy bpyVar) {
        bpy bpyVar2;
        x20Var.getClass();
        tfj.i(this.a, "FreeTrialCopyEngine.GetSpotlightUpsellTrialCopy", "Getting title text for " + x20Var, null, 12);
        y20.Companion.getClass();
        if (b20.c(x20Var.a()) instanceof lnx) {
            bpyVar2 = new bpy(R.string.spotlight_upsell_peak_generic_trial_title);
        } else {
            n20 n20Var = x20Var.c;
            if (coi.v(1, n20Var.a)) {
                bpyVar2 = new bpy(R.string.mod_upsell_title_free_trial7_offer);
            } else if (coi.v(2, n20Var.a)) {
                bpyVar2 = new bpy(R.string.mod_upsell_title_free_trial14_offer);
            } else {
                bpyVar2 = yqk.s(n20Var.a, new t10(1)) ? new bpy(R.string.mod_upsell_title_free_trial1m_offer) : new bpy(R.string.mod_upsell_title_free_trial7_offer);
            }
        }
        return z ? bpyVar2 : bpyVar;
    }
}
