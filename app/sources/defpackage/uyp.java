package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uyp implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dzp c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ uyp(dzp dzpVar, uhl uhlVar, byte b) {
        this.b = b;
        this.c = dzpVar;
        this.d = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        uhl uhlVar = this.d;
        dzp dzpVar = this.c;
        switch (b) {
            case 0:
                dzpVar.H6(tyz.MoreInfoSheet);
                uhlVar.setValue(Boolean.TRUE);
                break;
            case 1:
                uhlVar.setValue(Boolean.FALSE);
                dzpVar.C6();
                break;
            default:
                uhlVar.setValue(Boolean.FALSE);
                dzpVar.E6();
                break;
        }
        return Unit.a;
    }
}
