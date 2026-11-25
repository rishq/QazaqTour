package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ukg implements wkg {
    public final String a;
    public final String b;
    public final String c;
    public final ArrayList d;

    public ukg(String str, String str2, String str3, ArrayList arrayList) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ukg)) {
            return false;
        }
        ukg ukgVar = (ukg) obj;
        return this.a.equals(ukgVar.a) && this.b.equals(ukgVar.b) && this.c.equals(ukgVar.c) && this.d.equals(ukgVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PassFee(title=", this.a, ", description=", this.b, ", cost=");
        sbW.append(this.c);
        sbW.append(", links=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
