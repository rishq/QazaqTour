package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h8v implements j8v {
    public final np4 a;
    public final p3h b;

    public h8v(np4 np4Var, p3h p3hVar) {
        this.a = np4Var;
        this.b = p3hVar;
    }

    @Override // defpackage.j8v
    public final np4 a() {
        return this.a;
    }

    @Override // defpackage.n8v
    public final p3h b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h8v)) {
            return false;
        }
        h8v h8vVar = (h8v) obj;
        return this.a.equals(h8vVar.a) && Intrinsics.f(this.b, h8vVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        p3h p3hVar = this.b;
        return iHashCode + (p3hVar == null ? 0 : p3hVar.hashCode());
    }

    public final String toString() {
        return "Item(action=" + this.a + ", eventProperties=" + this.b + ")";
    }
}
