package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nab implements rab {
    public final eab a;
    public final bab b;

    public nab(eab eabVar, bab babVar) {
        eabVar.getClass();
        this.a = eabVar;
        this.b = babVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nab)) {
            return false;
        }
        nab nabVar = (nab) obj;
        return this.a == nabVar.a && this.b == nabVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FilterChipTapped(searchOrigin=" + this.a + ", filterChip=" + this.b + ")";
    }
}
