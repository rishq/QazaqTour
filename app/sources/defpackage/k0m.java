package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k0m extends g1m {
    public final String d;

    public k0m(z1m z1mVar) {
        super(tom.Activity, z1mVar.b, R.string.navigator_bottom_sheet_action_activity);
        this.d = z1mVar.a;
    }

    @Override // defpackage.g1m
    public final void a(uiy uiyVar, rk5 rk5Var, int i) {
        int i2;
        uiyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1162144671);
        if ((i & 6) == 0) {
            i2 = (wceVar.f(uiyVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(this) ? 32 : 16;
        }
        byte b = 18;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zti.n(this.d, uiyVar, wceVar, (i2 << 3) & SyslogConstants.LOG_ALERT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(this, uiyVar, i, b);
        }
    }
}
