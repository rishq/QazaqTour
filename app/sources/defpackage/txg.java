package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class txg extends r9g {
    public final String b;
    public final String c;
    public final String d;

    public txg(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || txg.class != obj.getClass()) {
            return false;
        }
        txg txgVar = (txg) obj;
        return this.c.equals(txgVar.c) && this.b.equals(txgVar.b) && this.d.equals(txgVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(527, 31, this.b), 31, this.c);
    }

    @Override // defpackage.r9g
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
