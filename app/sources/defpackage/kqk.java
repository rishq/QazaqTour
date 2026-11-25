package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kqk implements oqk {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public kqk(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kqk)) {
            return false;
        }
        kqk kqkVar = (kqk) obj;
        return Intrinsics.f(this.a, kqkVar.a) && Intrinsics.f(this.b, kqkVar.b) && this.c.equals(kqkVar.c) && Intrinsics.f(this.d, kqkVar.d);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return rr4.r(rr4.w("Failed(uri=", this.a, ", clientUid=", this.b, ", error="), this.c, ", copiedTo=", this.d, ")");
    }
}
