package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hr10 implements mr10 {
    public static final List e;
    public static final List f;
    public final gr10 b;
    public final String c;
    public final String d;

    static {
        gr10 gr10Var = gr10.RequestFollow;
        gr10 gr10Var2 = gr10.RequestFollowBack;
        gr10 gr10Var3 = gr10.Retract;
        gr10 gr10Var4 = gr10.Unfollow;
        e = iz4.j(gr10Var, gr10Var2, gr10Var3, gr10Var4, gr10.Unblock, gr10.Block);
        f = iz4.j(gr10Var3, gr10Var4);
    }

    public hr10(gr10 gr10Var, String str, String str2) {
        gr10Var.getClass();
        str2.getClass();
        this.b = gr10Var;
        this.c = str;
        this.d = str2;
    }

    public final String a() {
        return this.c;
    }

    public final gr10 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hr10)) {
            return false;
        }
        hr10 hr10Var = (hr10) obj;
        return this.b == hr10Var.b && this.c.equals(hr10Var.c) && Intrinsics.f(this.d, hr10Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        String strB = d6e.B("UrlSuffix(value=", this.c, ")");
        StringBuilder sb = new StringBuilder("Link(rel=");
        sb.append(this.b);
        sb.append(", href=");
        sb.append(strB);
        sb.append(", method=");
        return u.p(sb, this.d, ")");
    }
}
