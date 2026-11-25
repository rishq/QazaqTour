package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eob {
    public final n3l a;
    public final n3l b;

    public eob(n3l n3lVar, n3l n3lVar2) {
        this.a = n3lVar;
        this.b = n3lVar2;
    }

    public final n3l a() {
        return this.b;
    }

    public final n3l b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eob)) {
            return false;
        }
        eob eobVar = (eob) obj;
        return Intrinsics.f(this.a, eobVar.a) && Intrinsics.f(this.b, eobVar.b);
    }

    public final int hashCode() {
        n3l n3lVar = this.a;
        int iHashCode = (n3lVar == null ? 0 : Double.hashCode(n3lVar.a)) * 31;
        n3l n3lVar2 = this.b;
        return iHashCode + (n3lVar2 != null ? Double.hashCode(n3lVar2.a) : 0);
    }

    public final String toString() {
        return "MinOrMax(min=" + this.a + ", max=" + this.b + ")";
    }
}
