package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gv00 {
    public final int a;
    public final String b;
    public final String c;
    public final tfg d;

    public gv00(int i, String str, String str2, tfg tfgVar) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gv00)) {
            return false;
        }
        gv00 gv00Var = (gv00) obj;
        return this.a == gv00Var.a && this.b.equals(gv00Var.b) && this.c.equals(gv00Var.c) && this.d.equals(gv00Var.d);
    }

    public final int hashCode() {
        return this.d.b.hashCode() + fbu.a(fbu.a(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbM = yjx.m(this.a, "TripAssistantResultDayViewState(dayNumber=", ", title=", this.b, ", description=");
        sbM.append(this.c);
        sbM.append(", trails=");
        sbM.append(this.d);
        sbM.append(")");
        return sbM.toString();
    }
}
