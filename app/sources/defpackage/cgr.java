package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cgr implements egr {
    public static final cgr a = new cgr();

    @Override // defpackage.egr
    public final Integer a(lb10 lb10Var) {
        if (lb10Var instanceof xih) {
            return Integer.valueOf(R.string.distance_kilometers_label);
        }
        if (lb10Var instanceof n3l) {
            return Integer.valueOf(R.string.distance_meters_label);
        }
        if (lb10Var instanceof w3l) {
            return Integer.valueOf(R.string.distance_miles_label);
        }
        if (lb10Var instanceof lqc) {
            return Integer.valueOf(R.string.distance_feet_label);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof cgr);
    }

    public final int hashCode() {
        return -1355682907;
    }

    public final String toString() {
        return "LabelOnly";
    }
}
