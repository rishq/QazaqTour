package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ulb implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ygz c;

    public /* synthetic */ ulb(ygz ygzVar, byte b) {
        this.b = b;
        this.c = ygzVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ygz ygzVar = this.c;
        switch (b) {
            case 0:
                y60 y60Var = (y60) obj;
                y60Var.getClass();
                ygzVar.z(y60Var, null, true);
                break;
            default:
                y60 y60Var2 = (y60) obj;
                y60Var2.getClass();
                ygzVar.f(y60Var2, null, true);
                break;
        }
        return Unit.a;
    }
}
