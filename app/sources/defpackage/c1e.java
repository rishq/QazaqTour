package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c1e {
    public final tfj a;
    public final k1e b;
    public final j1e c;

    public c1e(tfj tfjVar, k1e k1eVar, j1e j1eVar) {
        tfjVar.getClass();
        k1eVar.getClass();
        j1eVar.getClass();
        this.a = tfjVar;
        this.b = k1eVar;
        this.c = j1eVar;
    }

    public final bpy a(x20 x20Var) {
        tfj.i(this.a, "FreeTrialCopyEngine.GetGenericUpsellCopy", "Getting copy for " + x20Var, null, 12);
        n20 n20Var = x20Var.c;
        if (coi.v(1, n20Var.a)) {
            return new bpy(R.string.mod_upsell_title_free_trial7_offer);
        }
        if (coi.v(2, n20Var.a)) {
            return new bpy(R.string.mod_upsell_title_free_trial14_offer);
        }
        return yqk.s(n20Var.a, new t10(1)) ? new bpy(R.string.mod_upsell_title_free_trial1m_offer) : new bpy(R.string.mod_upsell_title_free_trial7_offer);
    }
}
