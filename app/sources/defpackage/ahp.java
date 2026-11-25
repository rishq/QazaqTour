package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ahp implements ehp {
    public final String a;
    public final ArrayList b;

    public ahp(String str, ArrayList arrayList) {
        this.a = str;
        this.b = arrayList;
        bhp bhpVar = bhp.Gallery;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ahp)) {
            return false;
        }
        ahp ahpVar = (ahp) obj;
        return this.a.equals(ahpVar.a) && this.b.equals(ahpVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PopularTrails(title=" + tsi.S(this.a) + ", trails=" + this.b + ")";
    }
}
