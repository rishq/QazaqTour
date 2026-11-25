package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class r2r implements y2r {
    public static final q2r Companion = new q2r();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ r2r(String str, int i, String str2, String str3) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, p2r.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str3;
        }
    }

    @Override // defpackage.y2r
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r2r)) {
            return false;
        }
        r2r r2rVar = (r2r) obj;
        return Intrinsics.f(this.a, r2rVar.a) && Intrinsics.f(this.b, r2rVar.b) && Intrinsics.f(this.c, r2rVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.p(rr4.w("Discount(productId=", q20.a(this.a), ", offerId=", h20.a(this.b), ", campaignId="), this.c, ")");
    }

    public r2r(String str, String str2, String str3) {
        d6e.y(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
