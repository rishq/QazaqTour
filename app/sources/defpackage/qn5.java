package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qn5 implements rn5 {
    public final apy a;
    public final apy b;
    public final x8g c;
    public final Integer d;
    public final pn5 e;
    public final cy20 f;

    public qn5(apy apyVar, apy apyVar2, x8g x8gVar, Integer num, pn5 pn5Var, cy20 cy20Var) {
        pn5Var.getClass();
        cy20Var.getClass();
        this.a = apyVar;
        this.b = apyVar2;
        this.c = x8gVar;
        this.d = num;
        this.e = pn5Var;
        this.f = cy20Var;
    }

    @Override // defpackage.rn5
    public final cpy a() {
        return this.b;
    }

    @Override // defpackage.rn5
    public final x8g b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qn5)) {
            return false;
        }
        qn5 qn5Var = (qn5) obj;
        return this.a.equals(qn5Var.a) && this.b.equals(qn5Var.b) && this.c.equals(qn5Var.c) && Intrinsics.f(this.d, qn5Var.d) && this.e == qn5Var.e && this.f == qn5Var.f;
    }

    @Override // defpackage.rn5
    public final cpy getText() {
        return this.a;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + cy3.b(this.a.a.hashCode() * 31, 31, this.b.a)) * 31;
        Integer num = this.d;
        return this.f.hashCode() + ((this.e.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "TerrainConditionCardItem(text=" + this.a + ", reason=" + this.b + ", iconSource=" + this.c + ", relatedReviewsCount=" + this.d + ", subtitleSource=" + this.e + ", iconKey=" + this.f + ")";
    }
}
