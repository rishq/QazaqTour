package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jeo extends p45 {
    public final zis i;

    public jeo(zis zisVar) {
        this.i = zisVar;
    }

    @Override // defpackage.p45
    public final zis J() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jeo) {
            return this.i.equals(((jeo) obj).i);
        }
        return false;
    }

    public final int hashCode() {
        return this.i.hashCode();
    }
}
