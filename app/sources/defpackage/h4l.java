package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h4l implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ e21 c;

    public /* synthetic */ h4l(e21 e21Var, byte b) {
        this.b = b;
        this.c = e21Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        j39 j39Var = (j39) obj;
        switch (this.b) {
            case 0:
                j39Var.getClass();
                return new mug(((long) ((int) this.c.h())) & 4294967295L);
            default:
                j39Var.getClass();
                float fE = this.c.e();
                if (Float.isNaN(fE)) {
                    fE = 0.0f;
                }
                return new mug(((long) gmk.b(fE)) & 4294967295L);
        }
    }
}
