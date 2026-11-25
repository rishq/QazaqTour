package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wz60 {
    public static final qm60 a;
    public static final qm60 b;

    static {
        rc2 rc2Var = new rc2(im60.a("com.google.android.gms.measurement"), "", "", true, true);
        rc2Var.s("measurement.client.sessions.background_sessions_enabled", true);
        a = rc2Var.s("measurement.client.sessions.enable_fix_background_engagement", false);
        rc2Var.s("measurement.client.sessions.immediate_start_enabled_foreground", true);
        b = rc2Var.s("measurement.client.sessions.enable_pause_engagement_in_background", true);
        rc2Var.s("measurement.client.sessions.remove_expired_session_properties_enabled", true);
        rc2Var.s("measurement.client.sessions.session_id_enabled", true);
        rc2Var.q(0L, "measurement.id.client.sessions.enable_fix_background_engagement");
    }
}
