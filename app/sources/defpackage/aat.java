package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class aat implements bat {
    public final bho a;
    public final boolean b;
    public final i1r c;

    public aat(bho bhoVar, boolean z, i1r i1rVar) {
        this.a = bhoVar;
        this.b = z;
        this.c = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aat)) {
            return false;
        }
        aat aatVar = (aat) obj;
        return this.a.equals(aatVar.a) && this.b == aatVar.b && this.c == aatVar.c;
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.hashCode() * 31, 31, this.b);
        i1r i1rVar = this.c;
        return iB + (i1rVar == null ? 0 : i1rVar.hashCode());
    }

    public final String toString() {
        return "Overlay(definition=" + this.a + ", isProminent=" + this.b + ", premiumBadge=" + this.c + ")";
    }
}
