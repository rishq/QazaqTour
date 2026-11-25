package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nfr implements ofr {
    public final lfr a;

    public nfr(lfr lfrVar) {
        this.a = lfrVar;
        qfr qfrVar = qfr.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nfr) && this.a.equals(((nfr) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Scroll(content=" + this.a + ")";
    }
}
