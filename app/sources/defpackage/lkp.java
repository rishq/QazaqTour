package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lkp implements qkp {
    public final String a;
    public final tfg b;

    public lkp(tfg tfgVar, String str) {
        this.a = str;
        this.b = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lkp)) {
            return false;
        }
        lkp lkpVar = (lkp) obj;
        return this.a.equals(lkpVar.a) && this.b.equals(lkpVar.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RecommendedGuides(title=" + this.a + ", guides=" + this.b + ")";
    }
}
