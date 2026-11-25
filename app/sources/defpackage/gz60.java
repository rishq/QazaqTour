package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gz60 {
    public static final qm60 a;

    static {
        rc2 rc2Var = new rc2(im60.a("com.google.android.gms.measurement"), "", "", true, true);
        rc2Var.s("measurement.sdk.collection.enable_extend_user_property_size", true);
        rc2Var.s("measurement.sdk.collection.last_deep_link_referrer2", true);
        a = rc2Var.s("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        rc2Var.q(0L, "measurement.id.sdk.collection.last_deep_link_referrer2");
    }
}
