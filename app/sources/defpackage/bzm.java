package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bzm implements m7v {
    public static final bzm a = new bzm();
    public static final s2z b = s2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_service;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Network Toolbox", "Show Bandwidth Overlay", "Satellite Tools", "Api Switcher", "Force Bandwidth Constrained Network", "Force T-Mobile Carrier Name", "Reset Satellite IAM", "Slow down or error out on specific endpoints:", "Open Network Overrides", "[Use with Low Bandwidth] Network Tier Override", "Clear bandwidth overrides");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(k0n k0nVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1081296845);
        int i2 = (wceVar.j(k0nVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            fzm.g(k0nVar, wceVar, (i2 & 14) | 8);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(this, k0nVar, i, (byte) 16);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Network Toolbox";
    }
}
