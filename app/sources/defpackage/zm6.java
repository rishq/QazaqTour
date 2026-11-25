package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class zm6 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ n640 c;
    public final /* synthetic */ zkg d;

    public /* synthetic */ zm6(n640 n640Var, zkg zkgVar, byte b) {
        this.b = b;
        this.c = n640Var;
        this.d = zkgVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        zkg zkgVar = this.d;
        n640 n640Var = this.c;
        switch (b) {
            case 0:
                kbo kboVar = (kbo) ((v2y) n640Var.e).getValue();
                ibo iboVar = ibo.APP_VERSION_STARTUP;
                String versionName = ((blg) zkgVar).h.getProject().getVersionName();
                if (versionName == null) {
                    versionName = "UNKNOWN";
                }
                return Integer.valueOf(d3j.O(kboVar, iboVar, versionName, null, 4));
            default:
                return rua.b(n640Var, zkgVar);
        }
    }
}
