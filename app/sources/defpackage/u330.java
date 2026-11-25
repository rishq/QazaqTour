package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u330 {
    public final boolean a;
    public final String b;
    public final String c;

    public u330(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u330)) {
            return false;
        }
        u330 u330Var = (u330) obj;
        return this.a == u330Var.a && Intrinsics.f(this.b, u330Var.b) && this.c.equals(u330Var.c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WildfireDetail(isActive=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", alertId=");
        return u.p(sb, this.c, ")");
    }
}
