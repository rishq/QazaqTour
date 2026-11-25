package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vbl implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ sm3 c;

    public /* synthetic */ vbl(sm3 sm3Var, byte b) {
        this.b = b;
        this.c = sm3Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        sm3 sm3Var = this.c;
        switch (b) {
            case 0:
                return (xbl) sh4.b(sm3Var.n());
            default:
                return (hfz) sh4.b(sm3Var.n());
        }
    }
}
