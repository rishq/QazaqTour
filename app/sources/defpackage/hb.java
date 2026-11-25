package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hb implements jb {
    public final tfg a;
    public final tfg b;
    public final apy c;

    public hb(tfg tfgVar, tfg tfgVar2, apy apyVar) {
        this.a = tfgVar;
        this.b = tfgVar2;
        this.c = apyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hb)) {
            return false;
        }
        hb hbVar = (hb) obj;
        return this.a.equals(hbVar.a) && this.b.equals(hbVar.b) && this.c.equals(hbVar.c);
    }

    public final int hashCode() {
        return this.c.a.hashCode() + fbu.b(this.a.b.hashCode() * 31, 31, this.b.b);
    }

    public final String toString() {
        return "ProgressActivityList(activities=" + this.a + ", stats=" + this.b + ", header=" + this.c + ")";
    }
}
