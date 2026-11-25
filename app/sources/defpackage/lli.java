package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lli implements qli {
    public final apy a;
    public final apy b;
    public final apy c;
    public final String d;
    public final yku e;
    public final h5s f;

    public lli(apy apyVar, apy apyVar2, apy apyVar3, String str, yku ykuVar, h5s h5sVar) {
        this.a = apyVar;
        this.b = apyVar2;
        this.c = apyVar3;
        this.d = str;
        this.e = ykuVar;
        this.f = h5sVar;
    }

    @Override // defpackage.qli
    public final cpy a() {
        return this.b;
    }

    @Override // defpackage.sli
    public final String b() {
        return rr4.l("editorial-", this.e.b);
    }

    @Override // defpackage.qli
    public final cpy c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lli)) {
            return false;
        }
        lli lliVar = (lli) obj;
        return this.a.equals(lliVar.a) && this.b.equals(lliVar.b) && this.c.equals(lliVar.c) && Intrinsics.f(this.d, lliVar.d) && this.e.equals(lliVar.e) && Intrinsics.f(this.f, lliVar.f);
    }

    @Override // defpackage.qli
    public final cpy getTitle() {
        return this.a;
    }

    public final int hashCode() {
        int iB = cy3.b(cy3.b(this.a.a.hashCode() * 31, 31, this.b.a), 31, this.c.a);
        String str = this.d;
        int iHashCode = (this.e.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        h5s h5sVar = this.f;
        return iHashCode + (h5sVar != null ? h5sVar.hashCode() : 0);
    }

    public final String toString() {
        return "EditorialListTile(title=" + this.a + ", subtitle=" + this.b + ", imageContentDescription=" + this.c + ", imageUrl=" + this.d + ", clickAction=" + this.e + ", eventProperties=" + this.f + ")";
    }
}
