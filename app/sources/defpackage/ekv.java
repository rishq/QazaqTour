package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ekv implements kkv {
    public static final ekv a = new ekv();
    public static final pa9 b = new pa9(R.drawable.garmin_qazaqtour);
    public static final zjv c = new zjv(R.string.send_to_garmin_permissions_not_granted_button);

    @Override // defpackage.kkv
    public final int a() {
        return R.string.send_to_garmin_permissions_not_granted_title;
    }

    @Override // defpackage.kkv
    public final akv b() {
        return c;
    }

    @Override // defpackage.kkv
    public final int c() {
        return R.string.send_to_garmin_permissions_not_granted_description;
    }

    @Override // defpackage.kkv
    public final qa9 d() {
        return b;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ekv);
    }

    public final int hashCode() {
        return -2065059261;
    }

    public final String toString() {
        return "Garmin";
    }
}
