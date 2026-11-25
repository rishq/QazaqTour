package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class pca {
    public static final oca Companion = new oca();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ pca(String str, int i, String str2, String str3) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, nca.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pca)) {
            return false;
        }
        pca pcaVar = (pca) obj;
        return Intrinsics.f(this.a, pcaVar.a) && Intrinsics.f(this.b, pcaVar.b) && Intrinsics.f(this.c, pcaVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.p(rr4.w("Request(firstName=", this.a, ", lastName=", this.b, ", memberId="), this.c, ")");
    }

    public pca(String str, String str2, String str3) {
        d6e.y(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
