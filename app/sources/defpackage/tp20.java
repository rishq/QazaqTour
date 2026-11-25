package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class tp20 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qtg c;

    public /* synthetic */ tp20(qtg qtgVar, byte b) {
        this.b = b;
        this.c = qtgVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        qtg qtgVar = this.c;
        switch (b) {
            case 0:
                bp2 bp2Var = ((zs5) qtgVar.a).j;
                xp30 xp30Var = bp2Var.a;
                mys mysVar = bp2Var.b;
                Boolean boolB = xp30Var.B(mysVar != null ? mysVar.z : null);
                return Boolean.valueOf(boolB != null ? boolB.booleanValue() : false);
            case 1:
                r130 r130Var = new r130(qtgVar);
                vzd.e = r130Var;
                return r130Var;
            default:
                return Boolean.valueOf(((zs5) qtgVar.a).k.b.isWebViewBreadcrumbCaptureEnabled());
        }
    }
}
