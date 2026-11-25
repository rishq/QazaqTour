package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nz00 {
    public final int a;
    public final String b;
    public final String c;
    public final ArrayList d;

    public nz00(int i, String str, String str2, ArrayList arrayList) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nz00)) {
            return false;
        }
        nz00 nz00Var = (nz00) obj;
        return this.a == nz00Var.a && this.b.equals(nz00Var.b) && this.c.equals(nz00Var.c) && this.d.equals(nz00Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbM = yjx.m(this.a, "Day(dayNumber=", ", title=", this.b, ", description=");
        sbM.append(this.c);
        sbM.append(", trails=");
        sbM.append(this.d);
        sbM.append(")");
        return sbM.toString();
    }
}
