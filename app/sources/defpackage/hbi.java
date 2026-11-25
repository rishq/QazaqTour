package defpackage;

import android.graphics.PointF;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hbi implements ibi {
    public final int a;
    public final int b;

    public hbi(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.ibi
    public final mb30 a(List list, x71 x71Var) {
        PointF pointF;
        PointF pointF2 = (PointF) CollectionsKt.W(this.a, list);
        if (pointF2 == null || (pointF = (PointF) CollectionsKt.W(this.b, list)) == null) {
            return null;
        }
        return new mb30(pointF2.x, pointF.x);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hbi)) {
            return false;
        }
        hbi hbiVar = (hbi) obj;
        return this.a == hbiVar.a && this.b == hbiVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return fbu.e(this.a, this.b, "PointRange(fromPointIndex=", ", toPointIndex=", ")");
    }
}
