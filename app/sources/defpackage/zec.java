package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zec implements aa3, kjf {
    public final nnx b;
    public final uoy c;
    public final voy d;
    public final List e;
    public final gfc f;

    public zec(nnx nnxVar, uoy uoyVar, voy voyVar, List list, gfc gfcVar) {
        nnxVar.getClass();
        list.getClass();
        this.b = nnxVar;
        this.c = uoyVar;
        this.d = voyVar;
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
        if (!(obj instanceof zec)) {
            return false;
        }
        zec zecVar = (zec) obj;
        return Intrinsics.f(this.b, zecVar.b) && this.c.equals(zecVar.c) && this.d.equals(zecVar.d) && Intrinsics.f(this.e, zecVar.e) && this.f.equals(zecVar.f);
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
        return this.f.hashCode() + fbu.b((this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31, 31, this.e);
    }

    public final String toString() {
        return "ViewState(premiumTier=" + this.b + ", title=" + this.c + ", subtitle=" + this.d + ", featureSections=" + this.e + ", stickyFooter=" + this.f + ")";
    }
}
