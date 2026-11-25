package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xgp implements ehp {
    public final ArrayList a;
    public final String b;

    public xgp(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
        bhp bhpVar = bhp.Gallery;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xgp)) {
            return false;
        }
        xgp xgpVar = (xgp) obj;
        return this.a.equals(xgpVar.a) && this.b.equals(xgpVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Info(stats=" + this.a + ", description=" + ml6.S(this.b) + ")";
    }
}
