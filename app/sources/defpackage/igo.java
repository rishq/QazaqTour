package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class igo {
    public static final ego Companion = new ego();
    public final String a;
    public final String b;
    public final String c;
    public final hgo d;

    public /* synthetic */ igo(int i, String str, String str2, String str3, hgo hgoVar) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, dgo.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = hgoVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof igo)) {
            return false;
        }
        igo igoVar = (igo) obj;
        return Intrinsics.f(this.a, igoVar.a) && Intrinsics.f(this.b, igoVar.b) && Intrinsics.f(this.c, igoVar.c) && Intrinsics.f(this.d, igoVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        hgo hgoVar = this.d;
        return iHashCode3 + (hgoVar != null ? hgoVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("User(id=", this.a, ", firstName=", this.b, ", lastName=");
        sbW.append(this.c);
        sbW.append(", profilePhotoHash=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
