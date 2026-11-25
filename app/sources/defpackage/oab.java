package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oab implements rab {
    public final eab a;
    public final bab b;

    public oab(eab eabVar, bab babVar) {
        eabVar.getClass();
        babVar.getClass();
        this.a = eabVar;
        this.b = babVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oab)) {
            return false;
        }
        oab oabVar = (oab) obj;
        return this.a == oabVar.a && this.b == oabVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FilterSheetViewed(searchOrigin=" + this.a + ", filterChip=" + this.b + ")";
    }
}
