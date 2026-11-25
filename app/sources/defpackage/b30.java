package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b30 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hvp c;

    public /* synthetic */ b30(hvp hvpVar, byte b) {
        this.b = b;
        this.c = hvpVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        hvp hvpVar = this.c;
        switch (b) {
            case 0:
                hvpVar.e("Completed deleting cache directories");
                break;
            default:
                hvpVar.b("");
                break;
        }
        return Unit.a;
    }
}
