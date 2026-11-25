package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ckv implements kkv {
    public static final ckv a = new ckv();
    public static final pa9 b = new pa9(R.drawable.garmin_alltrails);
    public static final zjv c = new zjv(R.string.send_to_garmin_not_connected_button);

    @Override // defpackage.kkv
    public final int a() {
        return R.string.send_to_garmin_not_connected_title;
    }

    @Override // defpackage.kkv
    public final akv b() {
        return c;
    }

    @Override // defpackage.kkv
    public final int c() {
        return R.string.send_to_garmin_not_connected_description;
    }

    @Override // defpackage.kkv
    public final qa9 d() {
        return b;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ckv);
    }

    public final int hashCode() {
        return 11437739;
    }

    public final String toString() {
        return "Garmin";
    }
}
