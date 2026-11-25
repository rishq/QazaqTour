package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jkp implements qkp {
    public final String a;
    public final tfg b;
    public final ueq c;
    public final boolean d;

    public jkp(String str, tfg tfgVar, ueq ueqVar) {
        this.a = str;
        this.b = tfgVar;
        this.c = ueqVar;
        this.d = !tfgVar.b.isEmpty() || (ueqVar instanceof teq);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jkp)) {
            return false;
        }
        jkp jkpVar = (jkp) obj;
        return this.a.equals(jkpVar.a) && this.b.equals(jkpVar.b) && this.c.equals(jkpVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b.b);
    }

    public final String toString() {
        return "PlanYourVisit(title=" + this.a + ", links=" + this.b + ", photo=" + this.c + ")";
    }
}
