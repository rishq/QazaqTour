package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g37 implements m7v {
    public static final g37 a = new g37();
    public static final i2z b = i2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_profile;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Current User Toolbox", "current user", "user", "entitlements", "account");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(f47 f47Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(797031277);
        int i2 = (wceVar.j(f47Var) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            sao.u(f47Var, wceVar, (i2 & 14) | 8);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(this, f47Var, i, (byte) 23);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Current User Toolbox";
    }
}
