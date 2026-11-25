package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i8v implements j8v {
    public final np4 a;
    public final p3h b;
    public final paq c;

    public i8v(np4 np4Var, p3h p3hVar, paq paqVar) {
        this.a = np4Var;
        this.b = p3hVar;
        this.c = paqVar;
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
        if (!(obj instanceof i8v)) {
            return false;
        }
        i8v i8vVar = (i8v) obj;
        return this.a.equals(i8vVar.a) && Intrinsics.f(this.b, i8vVar.b) && this.c.equals(i8vVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        p3h p3hVar = this.b;
        return this.c.hashCode() + ((iHashCode + (p3hVar == null ? 0 : p3hVar.hashCode())) * 31);
    }

    public final String toString() {
        return "PhotoHighlight(action=" + this.a + ", eventProperties=" + this.b + ", photo=" + this.c + ")";
    }
}
