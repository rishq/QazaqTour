package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gx60 {
    public static final qm60 a;
    public static final qm60 b;
    public static final qm60 c;

    static {
        rc2 rc2Var = new rc2(im60.a("com.google.android.gms.measurement"), "", "", true, true);
        rc2Var.s("measurement.dma_consent.client", true);
        rc2Var.s("measurement.dma_consent.client_bow_check2", true);
        rc2Var.s("measurement.dma_consent.separate_service_calls_fix", true);
        rc2Var.s("measurement.dma_consent.service", true);
        a = rc2Var.s("measurement.dma_consent.service_database_update_fix", true);
        rc2Var.s("measurement.dma_consent.service_dcu_event", true);
        b = rc2Var.s("measurement.dma_consent.service_dcu_event2", true);
        rc2Var.s("measurement.dma_consent.service_npa_remote_default", true);
        rc2Var.s("measurement.dma_consent.service_split_batch_on_consent", true);
        rc2Var.s("measurement.dma_consent.set_consent_inline_on_worker", true);
        c = rc2Var.s("measurement.dma_consent.setting_npa_inline_fix", true);
    }
}
