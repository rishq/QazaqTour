package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wmg {
    public final umg a;

    public wmg(umg umgVar) {
        this.a = umgVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wmg)) {
            return false;
        }
        return this.a.equals(((wmg) obj).a);
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.a.toString();
    }
}
