package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k32 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ t60 c;

    public /* synthetic */ k32(t60 t60Var, byte b) {
        this.b = b;
        this.c = t60Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        t60 t60Var = this.c;
        switch (b) {
            case 0:
                return new v32(t60Var.f);
            case 1:
                return new r32(t60Var.f);
            case 2:
                return new u8p(t60Var.f);
            default:
                return new p8p(t60Var.f);
        }
    }
}
