package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mmi implements nmi {
    public final tfg a;
    public final vli b;
    public final boolean c;

    public mmi(tfg tfgVar, vli vliVar, boolean z) {
        this.a = tfgVar;
        this.b = vliVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mmi)) {
            return false;
        }
        mmi mmiVar = (mmi) obj;
        return this.a.equals(mmiVar.a) && this.b == mmiVar.b && this.c == mmiVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.b.hashCode() * 31;
        vli vliVar = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (vliVar == null ? 0 : vliVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ready(items=");
        sb.append(this.a);
        sb.append(", selectedSortOrder=");
        sb.append(this.b);
        sb.append(", isListsTabCtaVisible=");
        return u.m(")", sb, this.c);
    }
}
