package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ukn {
    public static final tkn Companion = new tkn();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ ukn(String str, int i, String str2, String str3) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, skn.a.getDescriptor());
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ukn)) {
            return false;
        }
        ukn uknVar = (ukn) obj;
        return Intrinsics.f(this.a, uknVar.a) && Intrinsics.f(this.b, uknVar.b) && Intrinsics.f(this.c, uknVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return u.p(rr4.w("Image(url=", this.a, ", citation=", this.b, ", citationSource="), this.c, ")");
    }
}
