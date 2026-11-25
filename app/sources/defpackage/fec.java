package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fec implements aa3, kjf {
    public final nnx b;
    public final cpy c;
    public final cpy d;
    public final List e;
    public final gfc f;

    public fec(nnx nnxVar, cpy cpyVar, cpy cpyVar2, List list, gfc gfcVar) {
        nnxVar.getClass();
        list.getClass();
        this.b = nnxVar;
        this.c = cpyVar;
        this.d = cpyVar2;
        this.e = list;
        this.f = gfcVar;
    }

    @Override // defpackage.aa3
    public final cpy a() {
        return this.d;
    }

    @Override // defpackage.kjf
    public final gfc c() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fec)) {
            return false;
        }
        fec fecVar = (fec) obj;
        return Intrinsics.f(this.b, fecVar.b) && this.c.equals(fecVar.c) && this.d.equals(fecVar.d) && Intrinsics.f(this.e, fecVar.e) && this.f.equals(fecVar.f);
    }

    @Override // defpackage.aa3
    public final List g() {
        return this.e;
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
        return this.f.hashCode() + fbu.b(rr4.b(this.d, rr4.b(this.c, this.b.hashCode() * 31, 31), 31), 31, this.e);
    }

    public final String toString() {
        return "ViewState(premiumTier=" + this.b + ", title=" + this.c + ", subtitle=" + this.d + ", featureSections=" + this.e + ", stickyFooter=" + this.f + ")";
    }
}
