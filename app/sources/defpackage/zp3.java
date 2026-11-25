package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zp3 {
    public final ufx a;
    public final ufx b;

    public zp3(ufx ufxVar, ufx ufxVar2) {
        this.a = ufxVar;
        this.b = ufxVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zp3)) {
            return false;
        }
        zp3 zp3Var = (zp3) obj;
        return this.a.equals(zp3Var.a) && this.b.equals(zp3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TextColors(enabledColor=" + this.a + ", disabledColor=" + this.b + ")";
    }
}
