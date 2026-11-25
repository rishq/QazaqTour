package defpackage;

import android.graphics.PathMeasure;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gbi implements ibi {
    @Override // defpackage.ibi
    public final mb30 a(List list, x71 x71Var) {
        PathMeasure pathMeasure = x71Var.a;
        long jB = x71Var.b(pathMeasure.getLength() * 0.0f);
        z1o z1oVar = new z1o(jB);
        if (!iyi.y(jB)) {
            z1oVar = null;
        }
        if (z1oVar != null) {
            long j = z1oVar.a;
            long jB2 = x71Var.b(pathMeasure.getLength() * 1.0f);
            z1o z1oVar2 = new z1o(jB2);
            if (!iyi.y(jB2)) {
                z1oVar2 = null;
            }
            if (z1oVar2 != null) {
                return new mb30(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (z1oVar2.a >> 32)));
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gbi) && Float.compare(0.0f, 0.0f) == 0 && Float.compare(1.0f, 1.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + (Float.hashCode(0.0f) * 31);
    }

    public final String toString() {
        return "PercentRange(fromPercent=0.0, toPercent=1.0)";
    }
}
