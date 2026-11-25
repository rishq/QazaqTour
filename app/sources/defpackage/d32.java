package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d32 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ mk1 c;

    public /* synthetic */ d32(mk1 mk1Var, byte b) {
        this.b = b;
        this.c = mk1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        mk1 mk1Var = this.c;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (b) {
            case 0:
                if (zBooleanValue) {
                    gn.g(mk1Var, null, null, null, 124);
                }
                break;
            default:
                if (zBooleanValue) {
                    gn.g(mk1Var, null, null, null, 124);
                }
                break;
        }
        return Unit.a;
    }
}
