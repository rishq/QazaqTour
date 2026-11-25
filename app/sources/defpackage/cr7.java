package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cr7 {
    public final tfg a;
    public final tfg b;
    public final String c;
    public final String d;

    public cr7(tfg tfgVar, tfg tfgVar2, String str, String str2) {
        this.a = tfgVar;
        this.b = tfgVar2;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cr7)) {
            return false;
        }
        cr7 cr7Var = (cr7) obj;
        return this.a.equals(cr7Var.a) && this.b.equals(cr7Var.b) && this.c.equals(cr7Var.c) && this.d.equals(cr7Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.b(this.a.b.hashCode() * 31, 31, this.b.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomRouteElevationGraphData(elevationPoints=");
        sb.append(this.a);
        sb.append(", elevationGraphMarkers=");
        sb.append(this.b);
        sb.append(", locationPolyline=");
        return rr4.r(sb, this.c, ", elevationPolyline=", this.d, ")");
    }
}
