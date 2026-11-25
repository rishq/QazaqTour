package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ckc {
    public static final ckc e = new ckc("", "", "", "");
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public ckc(String str, String str2, String str3, String str4) {
        d6e.z(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ckc)) {
            return false;
        }
        ckc ckcVar = (ckc) obj;
        return Intrinsics.f(this.a, ckcVar.a) && Intrinsics.f(this.b, ckcVar.b) && Intrinsics.f(this.c, ckcVar.c) && Intrinsics.f(this.d, ckcVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return rr4.r(rr4.w("FeedHeaderAnalyticsContext(promptMessage=", this.a, ", feedSearchLocation=", this.b, ", feedSearchLocationId="), this.c, ", feedSearchLocationType=", this.d, ")");
    }
}
