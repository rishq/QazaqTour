package defpackage;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yxw {
    private final qb10[] imperial;
    private final mb10 imperial_units;
    private final qb10[] metric;
    private final mb10 metric_units;

    public yxw(qb10[] qb10VarArr, mb10 mb10Var, qb10[] qb10VarArr2, mb10 mb10Var2) {
        this.metric = qb10VarArr;
        this.metric_units = mb10Var;
        this.imperial = qb10VarArr2;
        this.imperial_units = mb10Var2;
    }

    public static /* synthetic */ yxw copy$default(yxw yxwVar, qb10[] qb10VarArr, mb10 mb10Var, qb10[] qb10VarArr2, mb10 mb10Var2, int i, Object obj) {
        if ((i & 1) != 0) {
            qb10VarArr = yxwVar.metric;
        }
        if ((i & 2) != 0) {
            mb10Var = yxwVar.metric_units;
        }
        if ((i & 4) != 0) {
            qb10VarArr2 = yxwVar.imperial;
        }
        if ((i & 8) != 0) {
            mb10Var2 = yxwVar.imperial_units;
        }
        return yxwVar.copy(qb10VarArr, mb10Var, qb10VarArr2, mb10Var2);
    }

    public final qb10[] component1() {
        return this.metric;
    }

    public final mb10 component2() {
        return this.metric_units;
    }

    public final qb10[] component3() {
        return this.imperial;
    }

    public final mb10 component4() {
        return this.imperial_units;
    }

    public final yxw copy(qb10[] qb10VarArr, mb10 mb10Var, qb10[] qb10VarArr2, mb10 mb10Var2) {
        return new yxw(qb10VarArr, mb10Var, qb10VarArr2, mb10Var2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yxw)) {
            return false;
        }
        yxw yxwVar = (yxw) obj;
        return Intrinsics.f(this.metric, yxwVar.metric) && Intrinsics.f(this.metric_units, yxwVar.metric_units) && Intrinsics.f(this.imperial, yxwVar.imperial) && Intrinsics.f(this.imperial_units, yxwVar.imperial_units);
    }

    public final qb10[] getImperial() {
        return this.imperial;
    }

    public final mb10 getImperial_units() {
        return this.imperial_units;
    }

    public final qb10[] getMetric() {
        return this.metric;
    }

    public final mb10 getMetric_units() {
        return this.metric_units;
    }

    public int hashCode() {
        qb10[] qb10VarArr = this.metric;
        int iHashCode = (qb10VarArr == null ? 0 : Arrays.hashCode(qb10VarArr)) * 31;
        mb10 mb10Var = this.metric_units;
        int iHashCode2 = (iHashCode + (mb10Var == null ? 0 : mb10Var.hashCode())) * 31;
        qb10[] qb10VarArr2 = this.imperial;
        int iHashCode3 = (iHashCode2 + (qb10VarArr2 == null ? 0 : Arrays.hashCode(qb10VarArr2))) * 31;
        mb10 mb10Var2 = this.imperial_units;
        return iHashCode3 + (mb10Var2 != null ? mb10Var2.hashCode() : 0);
    }

    public String toString() {
        return "Splits(metric=" + Arrays.toString(this.metric) + ", metric_units=" + this.metric_units + ", imperial=" + Arrays.toString(this.imperial) + ", imperial_units=" + this.imperial_units + ")";
    }
}
