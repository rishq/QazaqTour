package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nwp implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ swp c;
    public final /* synthetic */ zwp d;

    public /* synthetic */ nwp(swp swpVar, zwp zwpVar, byte b) {
        this.b = b;
        this.c = swpVar;
        this.d = zwpVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        zwp zwpVar = this.d;
        swp swpVar = this.c;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (b) {
            case 0:
                swpVar.g(zBooleanValue, zwpVar);
                break;
            case 1:
                swpVar.g(zBooleanValue, zwpVar);
                break;
            case 2:
                swpVar.i(zBooleanValue, zwpVar);
                break;
            default:
                swpVar.i(zBooleanValue, zwpVar);
                break;
        }
        return Unit.a;
    }
}
