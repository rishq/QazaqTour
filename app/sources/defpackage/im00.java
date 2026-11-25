package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class im00 implements jm00 {
    public final i1r b;

    public im00(i1r i1rVar) {
        i1rVar.getClass();
        this.b = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof im00) && this.b == ((im00) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Upsell(premiumBadge=" + this.b + ")";
    }
}
