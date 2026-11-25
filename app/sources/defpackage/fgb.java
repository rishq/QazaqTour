package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fgb implements hgb {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;

    public fgb(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = arrayList3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fgb)) {
            return false;
        }
        fgb fgbVar = (fgb) obj;
        return this.a.equals(fgbVar.a) && this.b.equals(fgbVar.b) && this.c.equals(fgbVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + jwo.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapMarkersUpdated(trailMarkers=");
        sb.append(this.a);
        sb.append(", parkMarkers=");
        sb.append(this.b);
        sb.append(", poiMarkers=");
        return jwo.k(")", sb, this.c);
    }
}
