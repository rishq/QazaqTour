package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lio {
    public final ArrayList a;
    public final i1r b;
    public final i1r c;

    public lio(ArrayList arrayList, i1r i1rVar, i1r i1rVar2) {
        this.a = arrayList;
        this.b = i1rVar;
        this.c = i1rVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lio)) {
            return false;
        }
        lio lioVar = (lio) obj;
        return this.a.equals(lioVar.a) && this.b == lioVar.b && this.c == lioVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        i1r i1rVar = this.b;
        int iHashCode2 = (iHashCode + (i1rVar == null ? 0 : i1rVar.hashCode())) * 31;
        i1r i1rVar2 = this.c;
        return iHashCode2 + (i1rVar2 != null ? i1rVar2.hashCode() : 0);
    }

    public final String toString() {
        return "OverlayMenuItems(overlayOptions=" + this.a + ", heatmapBadge=" + this.b + ", advancedConditionsBadge=" + this.c + ")";
    }
}
