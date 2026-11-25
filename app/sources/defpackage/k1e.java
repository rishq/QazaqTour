package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k1e {
    public final tfj a;

    public k1e(tfj tfjVar) {
        tfjVar.getClass();
        this.a = tfjVar;
    }

    public final l1e a(x20 x20Var) {
        tfj.i(this.a, "FreeTrialCopyEngine.GetUpsellTimelineCopy", "Getting copy for " + x20Var, null, 12);
        n20 n20Var = x20Var.c;
        m10 m10Var = x20Var.b;
        if (coi.v(1, n20Var.a)) {
            return zi3.z(x20Var);
        }
        if (coi.v(2, n20Var.a)) {
            return new l1e(new xoy(R.string.mod_upsell_timeline_start_trial), new xoy(R.string.mod_upsell_timeline_trial14d_reminder), new voy(R.string.mod_upsell_timeline_trial14d_end, (cpy[]) Arrays.copyOf(new cpy[]{new apy(m10Var.b.c)}, 1)));
        }
        return yqk.s(n20Var.a, new t10(1)) ? new l1e(new xoy(R.string.mod_upsell_timeline_start_trial), new xoy(R.string.mod_upsell_timeline_trial1m_reminder), new voy(R.string.mod_upsell_timeline_trial1m_end, (cpy[]) Arrays.copyOf(new cpy[]{new apy(m10Var.b.c)}, 1))) : zi3.z(x20Var);
    }
}
