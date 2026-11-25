package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wx20 {
    public final vx20 a;
    public final jy20 b;
    public final String c;

    public wx20(vx20 vx20Var, jy20 jy20Var, String str) {
        str.getClass();
        this.a = vx20Var;
        this.b = jy20Var;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wx20)) {
            return false;
        }
        wx20 wx20Var = (wx20) obj;
        return this.a == wx20Var.a && Intrinsics.f(this.b, wx20Var.b) && Intrinsics.f(this.c, wx20Var.c);
    }

    public final int hashCode() {
        vx20 vx20Var = this.a;
        int iHashCode = (vx20Var == null ? 0 : vx20Var.hashCode()) * 31;
        jy20 jy20Var = this.b;
        return this.c.hashCode() + ((iHashCode + (jy20Var != null ? Integer.hashCode(jy20Var.a) : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WeatherAlert(alertType=");
        sb.append(this.a);
        sb.append(", iconCode=");
        sb.append(this.b);
        sb.append(", text=");
        return u.p(sb, this.c, ")");
    }
}
