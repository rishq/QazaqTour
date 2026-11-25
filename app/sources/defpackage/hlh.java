package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hlh implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ wv3 c;

    public /* synthetic */ hlh(wv3 wv3Var, byte b) {
        this.b = b;
        this.c = wv3Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        wv3 wv3Var = this.c;
        switch (b) {
            case 0:
                wv3Var.cancel();
                break;
            case 1:
                wv3Var.cancel();
                break;
            default:
                wv3Var.cancel();
                break;
        }
        return Unit.a;
    }
}
