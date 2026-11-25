package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jec implements aa3, kjf, w54 {
    public final nnx b;
    public final cpy c;
    public final cpy d;
    public final cpy e;
    public final List f;
    public final gfc g;

    public jec(nnx nnxVar, cpy cpyVar, cpy cpyVar2, cpy cpyVar3, List list, gfc gfcVar) {
        cpyVar.getClass();
        cpyVar2.getClass();
        list.getClass();
        this.b = nnxVar;
        this.c = cpyVar;
        this.d = cpyVar2;
        this.e = cpyVar3;
        this.f = list;
        this.g = gfcVar;
    }

    @Override // defpackage.aa3
    public final cpy a() {
        return this.d;
    }

    @Override // defpackage.kjf
    public final gfc c() {
        return this.g;
    }

    @Override // defpackage.w54
    public final cpy d() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jec)) {
            return false;
        }
        jec jecVar = (jec) obj;
        return this.b.equals(jecVar.b) && Intrinsics.f(this.c, jecVar.c) && Intrinsics.f(this.d, jecVar.d) && Intrinsics.f(this.e, jecVar.e) && Intrinsics.f(this.f, jecVar.f) && this.g.equals(jecVar.g);
    }

    @Override // defpackage.aa3
    public final List g() {
        return this.f;
    }

    @Override // defpackage.aa3
    public final cpy getTitle() {
        return this.c;
    }

    @Override // defpackage.aa3
    public final nnx h() {
        return this.b;
    }

    public final int hashCode() {
        int iB = rr4.b(this.d, rr4.b(this.c, this.b.hashCode() * 31, 31), 31);
        cpy cpyVar = this.e;
        return this.g.hashCode() + fbu.b((iB + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewState(premiumTier=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", subtitle=");
        sh5.w(sb, this.d, ", optionalToutText=", this.e, ", featureSections=");
        sb.append(this.f);
        sb.append(", stickyFooter=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
