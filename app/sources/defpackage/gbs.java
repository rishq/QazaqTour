package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gbs implements jbs {
    public final bpy a;

    public gbs(bpy bpyVar) {
        this.a = bpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gbs) && this.a.equals(((gbs) obj).a);
    }

    public final int hashCode() {
        return Integer.hashCode(this.a.a) + (gx8.y.hashCode() * 31);
    }

    public final String toString() {
        return "DenaliToast(iconSource=" + gx8.y + ", text=" + this.a + ")";
    }
}
