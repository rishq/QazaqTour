package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pgy implements qgy {
    public final apy a;
    public final apy b;
    public final cpy c;
    public final rvp d;

    public pgy(apy apyVar, apy apyVar2, apy apyVar3, rvp rvpVar) {
        rvpVar.getClass();
        this.a = apyVar;
        this.b = apyVar2;
        this.c = apyVar3;
        this.d = rvpVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pgy)) {
            return false;
        }
        pgy pgyVar = (pgy) obj;
        return this.a.equals(pgyVar.a) && this.b.equals(pgyVar.b) && Intrinsics.f(this.c, pgyVar.c) && Intrinsics.f(this.d, pgyVar.d);
    }

    public final int hashCode() {
        int iB = cy3.b(this.a.a.hashCode() * 31, 31, this.b.a);
        cpy cpyVar = this.c;
        return this.d.hashCode() + ((iB + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31);
    }

    public final String toString() {
        return "Ready(title=" + this.a + ", precipitation=" + this.b + ", reviews=" + this.c + ", periodMenuViewState=" + this.d + ")";
    }
}
