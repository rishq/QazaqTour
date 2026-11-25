package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class i8q {
    public static final h8q Companion = new h8q();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final l8q e;
    public final k9h f;
    public final q3h g;

    public /* synthetic */ i8q(int i, String str, String str2, String str3, String str4, l8q l8qVar, k9h k9hVar, q3h q3hVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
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
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = l8qVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = k9hVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = q3hVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i8q)) {
            return false;
        }
        i8q i8qVar = (i8q) obj;
        return Intrinsics.f(this.a, i8qVar.a) && Intrinsics.f(this.b, i8qVar.b) && Intrinsics.f(this.c, i8qVar.c) && Intrinsics.f(this.d, i8qVar.d) && Intrinsics.f(this.e, i8qVar.e) && Intrinsics.f(this.f, i8qVar.f) && Intrinsics.f(this.g, i8qVar.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        l8q l8qVar = this.e;
        int iHashCode5 = (iHashCode4 + (l8qVar == null ? 0 : l8qVar.hashCode())) * 31;
        k9h k9hVar = this.f;
        int iHashCode6 = (iHashCode5 + (k9hVar == null ? 0 : k9hVar.hashCode())) * 31;
        q3h q3hVar = this.g;
        return iHashCode6 + (q3hVar != null ? q3hVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PhotoHighlightItemDto(slug=", this.a, ", title=", this.b, ", subtitle=");
        rr4.B(sbW, this.c, ", icon=", this.d, ", photo=");
        sbW.append(this.e);
        sbW.append(", clickAction=");
        sbW.append(this.f);
        sbW.append(", eventProperties=");
        sbW.append(this.g);
        sbW.append(")");
        return sbW.toString();
    }
}
