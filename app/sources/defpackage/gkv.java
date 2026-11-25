package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gkv implements hkv {
    public static final gkv a = new gkv();
    public static final oa9 b = new oa9(2131231219, R.raw.sending_route);

    @Override // defpackage.kkv
    public final int a() {
        return R.string.send_to_garmin_success_title;
    }

    @Override // defpackage.kkv
    public final akv b() {
        return yjv.a;
    }

    @Override // defpackage.kkv
    public final int c() {
        return R.string.send_to_garmin_success_description;
    }

    @Override // defpackage.kkv
    public final qa9 d() {
        return b;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof gkv);
    }

    public final int hashCode() {
        return 525862773;
    }

    public final String toString() {
        return "Garmin";
    }
}
