package defpackage;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gko implements l7d, kad {
    public final Set a;
    public final Set b;
    public final Integer c;
    public final cmf d;

    public gko(Set set, Set set2, Integer num, cmf cmfVar) {
        set.getClass();
        set2.getClass();
        cmfVar.getClass();
        this.a = set;
        this.b = set2;
        this.c = num;
        this.d = cmfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gko)) {
            return false;
        }
        gko gkoVar = (gko) obj;
        return Intrinsics.f(this.a, gkoVar.a) && Intrinsics.f(this.b, gkoVar.b) && Intrinsics.f(this.c, gkoVar.c) && Intrinsics.f(this.d, gkoVar.d);
    }

    public final int hashCode() {
        int iC = fbu.c(this.b, this.a.hashCode() * 31, 31);
        Integer num = this.c;
        return this.d.hashCode() + ((iC + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        return "OverlaySelectionChanged(overlays=" + this.a + ", publicLandsAgencyCodes=" + this.b + ", fallFoliageWeek=" + this.c + ", heatmapFilter=" + this.d + ")";
    }
}
