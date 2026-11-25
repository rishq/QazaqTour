package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xz60 {
    public static final qm60 a;
    public static final qm60 b;
    public static final qm60 c;
    public static final qm60 d;
    public static final qm60 e;

    static {
        rc2 rc2Var = new rc2(im60.a("com.google.android.gms.measurement"), "", "", true, true);
        a = rc2Var.s("measurement.sgtm.google_signal.enable", false);
        b = rc2Var.s("measurement.sgtm.preview_mode_enabled", true);
        c = rc2Var.s("measurement.sgtm.rollout_percentage_fix", false);
        d = rc2Var.s("measurement.sgtm.service", true);
        e = rc2Var.s("measurement.sgtm.upload_queue", false);
        rc2Var.q(0L, "measurement.id.sgtm");
    }
}
