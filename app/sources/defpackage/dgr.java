package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dgr implements egr {
    public static final dgr a = new dgr();

    @Override // defpackage.egr
    public final Integer a(lb10 lb10Var) {
        if (lb10Var instanceof xih) {
            return Integer.valueOf(R.string.distance_away_kilometers_label);
        }
        if (lb10Var instanceof n3l) {
            return Integer.valueOf(R.string.distance_away_meters_label);
        }
        if (lb10Var instanceof w3l) {
            return Integer.valueOf(R.string.distance_away_miles_label);
        }
        if (lb10Var instanceof lqc) {
            return Integer.valueOf(R.string.distance_away_feet_label);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof dgr);
    }

    public final int hashCode() {
        return -1284583523;
    }

    public final String toString() {
        return "UpcomingLabel";
    }
}
