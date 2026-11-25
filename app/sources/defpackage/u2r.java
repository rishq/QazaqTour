package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class u2r implements y2r {
    public static final t2r Companion = new t2r();
    public final String a;
    public final String b;

    public /* synthetic */ u2r(int i, String str, String str2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, s2r.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.y2r
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u2r)) {
            return false;
        }
        u2r u2rVar = (u2r) obj;
        return Intrinsics.f(this.a, u2rVar.a) && Intrinsics.f(this.b, u2rVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("FreeTrial(productId=", q20.a(this.a), ", offerId=", h20.a(this.b), ")");
    }

    public u2r(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }
}
