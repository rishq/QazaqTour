package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eqf extends gqf {
    public final cpy a;
    public final cpy b;
    public final String c;
    public final String d;
    public final String e;
    public final dqf f;

    public eqf(cpy cpyVar, cpy cpyVar2, String str, String str2, String str3, dqf dqfVar) {
        str.getClass();
        str2.getClass();
        this.a = cpyVar;
        this.b = cpyVar2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = dqfVar;
    }

    @Override // defpackage.gqf
    public final cpy a() {
        return this.a;
    }

    @Override // defpackage.gqf
    public final cpy b() {
        return this.b;
    }

    @Override // defpackage.gqf
    public final String c() {
        return this.e;
    }

    @Override // defpackage.gqf
    public final String d() {
        return this.c;
    }

    @Override // defpackage.gqf
    public final String e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eqf)) {
            return false;
        }
        eqf eqfVar = (eqf) obj;
        return this.a.equals(eqfVar.a) && this.b.equals(eqfVar.b) && Intrinsics.f(this.c, eqfVar.c) && Intrinsics.f(this.d, eqfVar.d) && this.e.equals(eqfVar.e) && this.f.equals(eqfVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + fbu.a(fbu.a(fbu.a(rr4.b(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d), 961, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Park(name=");
        sb.append(this.a);
        sb.append(", nameShortened=");
        sb.append(this.b);
        sb.append(", photoUrl=");
        rr4.B(sb, this.c, ", photoUrlThumbnail=", this.d, ", photoCursor=");
        sb.append(this.e);
        sb.append(", sectionAnalytics=null, trailInfo=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
