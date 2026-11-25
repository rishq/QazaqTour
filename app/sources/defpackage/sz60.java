package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sz60 {
    public static final qm60 a;

    static {
        rc2 rc2Var = new rc2(im60.a("com.google.android.gms.measurement"), "", "", true, true);
        rc2Var.s("measurement.collection.enable_session_stitching_token.client.dev", true);
        rc2Var.s("measurement.collection.enable_session_stitching_token.first_open_fix", true);
        a = rc2Var.s("measurement.session_stitching_token_enabled", false);
        rc2Var.s("measurement.link_sst_to_sid", true);
    }
}
