package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p2v {
    public final cpy a;
    public final String b;
    public final cpy c;
    public final cpy d;
    public final o7l e;
    public final x8g f;
    public final cpy g;

    public /* synthetic */ p2v(cpy cpyVar, String str, cpy cpyVar2, cpy cpyVar3, o7l o7lVar, int i) {
        this(cpyVar, str, cpyVar2, cpyVar3, (i & 16) != 0 ? l7l.b : o7lVar, (i & 32) != 0 ? null : ex8.f, null);
    }

    public static p2v a(p2v p2vVar, String str) {
        cpy cpyVar = p2vVar.a;
        cpy cpyVar2 = p2vVar.c;
        cpy cpyVar3 = p2vVar.d;
        o7l o7lVar = p2vVar.e;
        x8g x8gVar = p2vVar.f;
        cpy cpyVar4 = p2vVar.g;
        p2vVar.getClass();
        cpyVar.getClass();
        cpyVar2.getClass();
        cpyVar3.getClass();
        o7lVar.getClass();
        return new p2v(cpyVar, str, cpyVar2, cpyVar3, o7lVar, x8gVar, cpyVar4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p2v)) {
            return false;
        }
        p2v p2vVar = (p2v) obj;
        return Intrinsics.f(this.a, p2vVar.a) && Intrinsics.f(this.b, p2vVar.b) && Intrinsics.f(this.c, p2vVar.c) && Intrinsics.f(this.d, p2vVar.d) && Intrinsics.f(this.e, p2vVar.e) && Intrinsics.f(this.f, p2vVar.f) && Intrinsics.f(this.g, p2vVar.g);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + rr4.b(this.d, rr4.b(this.c, fbu.a(this.a.hashCode() * 31, 31, this.b), 31), 31)) * 31;
        x8g x8gVar = this.f;
        int iHashCode2 = (iHashCode + (x8gVar == null ? 0 : x8gVar.hashCode())) * 31;
        cpy cpyVar = this.g;
        return iHashCode2 + (cpyVar != null ? cpyVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchBoxParams(searchHint=");
        sb.append(this.a);
        sb.append(", searchText=");
        sb.append(this.b);
        sb.append(", contentDescription=");
        sh5.w(sb, this.c, ", onClickLabel=", this.d, ", modifier=");
        sb.append(this.e);
        sb.append(", actionIconSource=");
        sb.append(this.f);
        sb.append(", actionIconCountLabel=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }

    public p2v(cpy cpyVar, String str, cpy cpyVar2, cpy cpyVar3, o7l o7lVar, x8g x8gVar, cpy cpyVar4) {
        str.getClass();
        o7lVar.getClass();
        this.a = cpyVar;
        this.b = str;
        this.c = cpyVar2;
        this.d = cpyVar3;
        this.e = o7lVar;
        this.f = x8gVar;
        this.g = cpyVar4;
    }
}
