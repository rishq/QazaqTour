package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@v39
@lmv
public final class z39 {
    public static final x39 Companion = new x39();
    public static final xvh[] e = {null, myh.a(f2i.PUBLICATION, new b97(29)), null, null};
    public final String a;
    public final Map b;
    public final String c;
    public final String d;

    public /* synthetic */ z39(int i, String str, Map map, String str2, String str3) {
        if (14 != (i & 14)) {
            waj.j0(i, 14, w39.a.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        this.b = map;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z39)) {
            return false;
        }
        z39 z39Var = (z39) obj;
        return Intrinsics.f(this.a, z39Var.a) && Intrinsics.f(this.b, z39Var.b) && Intrinsics.f(this.c, z39Var.c) && Intrinsics.f(this.d, z39Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        return this.d.hashCode() + fbu.a(yjx.a((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeprecatedPromotion(campaignId=");
        sb.append(this.a);
        sb.append(", textExtras=");
        sb.append(this.b);
        sb.append(", cta=");
        return rr4.r(sb, this.c, ", skuKey=", this.d, ")");
    }
}
