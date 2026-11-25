package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t5f implements v5f {
    public final ArrayList a;
    public final boolean b;

    public t5f(ArrayList arrayList, boolean z) {
        this.a = arrayList;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t5f)) {
            return false;
        }
        t5f t5fVar = (t5f) obj;
        return this.a.equals(t5fVar.a) && this.b == t5fVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + jwo.c(this.a, Integer.hashCode(3) * 31, 31);
    }

    public final String toString() {
        return "OverlayTiles(columns=3, overlayTypes=" + this.a + ", showsHeatmapInfo=" + this.b + ")";
    }
}
