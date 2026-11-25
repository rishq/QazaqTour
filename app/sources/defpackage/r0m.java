package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import java.text.DateFormat;
import java.util.Date;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r0m extends u0m {
    public final long d;
    public final List e;

    public r0m(long j) {
        super(tom.DeviceConnectionGarmin, R.drawable.ic_denali_watch, j > 0 ? R.string.sent_to_garmin_menu_cta : R.string.send_to_garmin_menu_cta);
        this.d = j;
        this.e = a.c(oy0.Garmin);
    }

    @Override // defpackage.g1m
    public final void a(uiy uiyVar, rk5 rk5Var, int i) {
        int i2;
        uiyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2113320471);
        if ((i & 6) == 0) {
            i2 = (wceVar.f(uiyVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(this) : wceVar.j(this) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            long j = this.d;
            if (j > 0) {
                wceVar.F0(-1995308441);
                String str = DateFormat.getDateInstance(3).format(new Date(j));
                str.getClass();
                zti.n(str, uiyVar, wceVar, (i2 << 3) & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            } else {
                wceVar.F0(-1995089333);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(this, uiyVar, i, (byte) 20);
        }
    }

    @Override // defpackage.u0m
    public final List b() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r0m) && this.d == ((r0m) obj).d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d);
    }

    public final String toString() {
        return d6e.j(this.d, "GarminConnected(lastSentTimestamp=", ")");
    }
}
