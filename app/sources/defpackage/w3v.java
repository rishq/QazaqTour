package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w3v implements y3v {
    public final String a;
    public final String b;
    public final String c;
    public final yob.c d;

    public w3v(String str, String str2, String str3, yob.c cVar) {
        d6e.y(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = cVar;
    }

    @Override // defpackage.y3v
    public final String a() {
        return this.c;
    }

    @Override // defpackage.y3v
    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3v)) {
            return false;
        }
        w3v w3vVar = (w3v) obj;
        return Intrinsics.f(this.a, w3vVar.a) && Intrinsics.f(this.b, w3vVar.b) && Intrinsics.f(this.c, w3vVar.c) && Intrinsics.f(this.d, w3vVar.d);
    }

    @Override // defpackage.y3v
    public final String getName() {
        return this.a;
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        yob.c cVar = this.d;
        return iA + (cVar == null ? 0 : cVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("SponsoredList(name=", this.a, ", highlightedName=", this.b, ", objectId=");
        sbW.append(this.c);
        sbW.append(", sponsoredListInfo=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
