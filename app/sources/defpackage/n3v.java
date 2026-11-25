package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n3v implements y3v {
    public final String a;
    public final String b;
    public final String c;
    public final yob.a d;

    public n3v(String str, String str2, String str3, yob.a aVar) {
        d6e.y(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = aVar;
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
        if (!(obj instanceof n3v)) {
            return false;
        }
        n3v n3vVar = (n3v) obj;
        return Intrinsics.f(this.a, n3vVar.a) && Intrinsics.f(this.b, n3vVar.b) && Intrinsics.f(this.c, n3vVar.c) && Intrinsics.f(this.d, n3vVar.d);
    }

    @Override // defpackage.y3v
    public final String getName() {
        return this.a;
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        yob.a aVar = this.d;
        return iA + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ExploreCollection(name=", this.a, ", highlightedName=", this.b, ", objectId=");
        sbW.append(this.c);
        sbW.append(", exploreCollectionInfo=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
