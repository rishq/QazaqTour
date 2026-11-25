package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r3v implements y3v {
    public final String a;
    public final String b;
    public final String c;
    public final cpb d;

    public r3v(String str, String str2, String str3, cpb cpbVar) {
        d6e.y(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = cpbVar;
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
        if (!(obj instanceof r3v)) {
            return false;
        }
        r3v r3vVar = (r3v) obj;
        return Intrinsics.f(this.a, r3vVar.a) && Intrinsics.f(this.b, r3vVar.b) && Intrinsics.f(this.c, r3vVar.c) && this.d == r3vVar.d;
    }

    @Override // defpackage.y3v
    public final String getName() {
        return this.a;
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        cpb cpbVar = this.d;
        return iA + (cpbVar == null ? 0 : cpbVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Page(name=", this.a, ", highlightedName=", this.b, ", objectId=");
        sbW.append(this.c);
        sbW.append(", subType=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
