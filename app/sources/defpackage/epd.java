package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class epd {
    public final bpy a;
    public final boolean b;

    public epd(hpd hpdVar) {
        bpy bpyVar = new bpy(hpdVar.a());
        boolean zEquals = hpdVar.equals(fpd.a);
        this.a = bpyVar;
        this.b = zEquals;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof epd)) {
            return false;
        }
        epd epdVar = (epd) obj;
        return this.a.equals(epdVar.a) && this.b == epdVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "FollowSnackbar(message=" + this.a + ", isError=" + this.b + ")";
    }
}
