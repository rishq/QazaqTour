package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cnj extends p2j {
    public final i1r c;
    public final float d;

    public cnj(i1r i1rVar, float f) {
        i1rVar.getClass();
        this.c = i1rVar;
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cnj)) {
            return false;
        }
        cnj cnjVar = (cnj) obj;
        return this.c == cnjVar.c && Float.compare(this.d, cnjVar.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return "Ready(premiumBadge=" + this.c + ", downloadProgress=" + this.d + ")";
    }
}
