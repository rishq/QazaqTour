package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xw60 {
    public static final qm60 a;
    public static final qm60 b;

    static {
        rc2 rc2Var = new rc2(im60.a("com.google.android.gms.measurement"), "", "", true, true);
        a = rc2Var.s("measurement.set_default_event_parameters_propagate_clear.client.dev", false);
        b = rc2Var.s("measurement.set_default_event_parameters_propagate_clear.service", false);
        rc2Var.q(0L, "measurement.id.set_default_event_parameters_propagate_clear.experiment_id");
    }
}
