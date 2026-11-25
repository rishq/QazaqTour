package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f1m extends g1m {
    public final boolean d;

    public f1m(boolean z) {
        super(tom.WrongTurnAlerts, R.drawable.ic_denali_add_alert, R.string.navigator_bottom_sheet_action_alerts);
        this.d = z;
    }

    @Override // defpackage.g1m
    public final void a(uiy uiyVar, rk5 rk5Var, int i) {
        int i2;
        uiyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1160016865);
        if ((i & 6) == 0) {
            i2 = (wceVar.f(uiyVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(this) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zti.m(this.d ? R.string.navigator_bottom_sheet_action_on : R.string.navigator_bottom_sheet_action_off, uiyVar, wceVar, (i2 << 3) & SyslogConstants.LOG_ALERT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(this, uiyVar, i, (byte) 22);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f1m) && this.d == ((f1m) obj).d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d);
    }

    public final String toString() {
        return rr4.n("WrongTurnAlerts(areAlertsEnabled=", ")", this.d);
    }
}
