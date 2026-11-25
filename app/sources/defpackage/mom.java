package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mom implements y5a {
    public final i1r a;
    public final cpy b;

    public mom(i1r i1rVar, cpy cpyVar) {
        i1rVar.getClass();
        cpyVar.getClass();
        this.a = i1rVar;
        this.b = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mom)) {
            return false;
        }
        mom momVar = (mom) obj;
        return this.a == momVar.a && Intrinsics.f(this.b, momVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ViewState(premiumBadge=" + this.a + ", message=" + this.b + ")";
    }
}
