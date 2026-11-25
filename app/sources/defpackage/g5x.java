package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g5x implements k5x {
    public final String a;
    public final String b;

    public g5x(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.k5x
    public final String a(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(-779097792);
        String strC0 = uq50.c0(R.string.time_hours_minutes_label, new Object[]{this.a, this.b}, wceVar);
        wceVar.w(false);
        return strC0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g5x)) {
            return false;
        }
        g5x g5xVar = (g5x) obj;
        return Intrinsics.f(this.a, g5xVar.a) && Intrinsics.f(this.b, g5xVar.b);
    }

    @Override // defpackage.k5x
    public final Integer getLabel() {
        return Integer.valueOf(R.string.time_hours_minutes_label);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("Time(hours=", this.a, ", minutes=", this.b, ")");
    }
}
