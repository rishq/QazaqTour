package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class by60 {
    public static final qm60 a;
    public static final qm60 b;

    static {
        rc2 rc2Var = new rc2(im60.a("com.google.android.gms.measurement"), "", "", true, true);
        rc2Var.s("measurement.client.ad_id_consent_fix", true);
        rc2Var.s("measurement.service.consent.aiid_reset_fix", false);
        rc2Var.s("measurement.service.consent.aiid_reset_fix2", true);
        rc2Var.s("measurement.service.consent.app_start_fix", true);
        a = rc2Var.s("measurement.service.consent.params_on_fx", true);
        b = rc2Var.s("measurement.service.consent.pfo_on_fx", true);
    }
}
