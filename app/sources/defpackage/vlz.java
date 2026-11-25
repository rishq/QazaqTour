package defpackage;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vlz {
    public final long a;
    public final String b;
    public final plz c;
    public final boolean d;
    public final Uri e;
    public final String f;

    public vlz(long j, String str, plz plzVar, boolean z, Uri uri, String str2) {
        this.a = j;
        this.b = str;
        this.c = plzVar;
        this.d = z;
        this.e = uri;
        this.f = str2;
    }

    public final plz a() {
        return this.c;
    }

    public final boolean b() {
        return this.d;
    }

    public final String c() {
        return this.f;
    }

    public final long d() {
        return this.a;
    }

    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vlz)) {
            return false;
        }
        vlz vlzVar = (vlz) obj;
        return this.a == vlzVar.a && Intrinsics.f(this.b, vlzVar.b) && Intrinsics.f(this.c, vlzVar.c) && this.d == vlzVar.d && Intrinsics.f(this.e, vlzVar.e) && Intrinsics.f(this.f, vlzVar.f);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        plz plzVar = this.c;
        int iB = jg3.b((iHashCode2 + (plzVar == null ? 0 : plzVar.hashCode())) * 31, 31, this.d);
        Uri uri = this.e;
        int iHashCode3 = (iB + (uri == null ? 0 : uri.hashCode())) * 31;
        String str2 = this.f;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "Params(trailRemoteId=", ", trailSlug=", this.b);
        sbS.append(", action=");
        sbS.append(this.c);
        sbS.append(", showCloseNavIcon=");
        sbS.append(this.d);
        sbS.append(", originalUri=");
        sbS.append(this.e);
        sbS.append(", tooltipId=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }
}
