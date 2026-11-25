package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class g2n {
    public static final f2n Companion = new f2n();
    public final String a;
    public final String b;

    public /* synthetic */ g2n(int i, String str, String str2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, e2n.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g2n)) {
            return false;
        }
        g2n g2nVar = (g2n) obj;
        return Intrinsics.f(this.a, g2nVar.a) && Intrinsics.f(this.b, g2nVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("NigelFailureApiModel(name=", this.a, ", message=", this.b, ")");
    }
}
