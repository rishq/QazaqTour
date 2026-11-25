package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h5x implements l5x {
    public final wu9 a;

    public h5x(wu9 wu9Var) {
        this.a = wu9Var;
    }

    @Override // defpackage.l5x
    public final String a(rk5 rk5Var) {
        String strC0;
        wce wceVar = (wce) rk5Var;
        wceVar.F0(-1485493243);
        wu9 wu9Var = this.a;
        if (wu9Var == null) {
            wceVar.F0(1013844602);
            wceVar.w(false);
            strC0 = null;
        } else {
            wceVar.F0(1013844603);
            long j = wu9Var.b;
            long jQ = wu9.q(j, cv9.HOURS);
            int iG = wu9.g(j);
            wu9.i(j);
            strC0 = uq50.c0(R.string.est_time_hours_minutes_label, new Object[]{Long.valueOf(jQ), Integer.valueOf(iG)}, wceVar);
            wceVar.w(false);
        }
        if (strC0 == null) {
            strC0 = hza.d(wceVar, -1629860123, R.string.label_nodata_single, wceVar, false);
        } else {
            wceVar.F0(-1629863595);
            wceVar.w(false);
        }
        wceVar.w(false);
        return strC0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h5x) && Intrinsics.f(this.a, ((h5x) obj).a);
    }

    public final int hashCode() {
        wu9 wu9Var = this.a;
        return Integer.hashCode(R.string.label_nodata_single) + d6e.a(R.string.est_time_hours_minutes_label, (wu9Var == null ? 0 : Long.hashCode(wu9Var.b)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Time(duration=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(R.string.est_time_hours_minutes_label);
        sb.append(", fallbackResource=");
        return d6e.q(sb, ")", R.string.label_nodata_single);
    }
}
