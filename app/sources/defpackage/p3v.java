package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p3v implements y3v {
    public final String a;
    public final String b;
    public final String c;
    public final yob.b d;
    public final List e;

    public p3v(String str, String str2, String str3, yob.b bVar, List list) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = bVar;
        this.e = list;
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
        if (!(obj instanceof p3v)) {
            return false;
        }
        p3v p3vVar = (p3v) obj;
        return Intrinsics.f(this.a, p3vVar.a) && Intrinsics.f(this.b, p3vVar.b) && Intrinsics.f(this.c, p3vVar.c) && Intrinsics.f(this.d, p3vVar.d) && Intrinsics.f(this.e, p3vVar.e);
    }

    @Override // defpackage.y3v
    public final String getName() {
        return this.a;
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        yob.b bVar = this.d;
        return this.e.hashCode() + ((iA + (bVar == null ? 0 : bVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Guide(name=", this.a, ", highlightedName=", this.b, ", objectId=");
        sbW.append(this.c);
        sbW.append(", guideInfo=");
        sbW.append(this.d);
        sbW.append(", relatedGuides=");
        return u.l(")", sbW, this.e);
    }
}
