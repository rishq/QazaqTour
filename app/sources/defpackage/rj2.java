package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rj2 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dol c;

    public /* synthetic */ rj2(dol dolVar, byte b) {
        this.b = b;
        this.c = dolVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        dol dolVar = this.c;
        switch (b) {
            case 0:
                eg2 eg2Var = (eg2) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                eg2Var.getClass();
                String str = eg2Var.a;
                vj2 vj2Var = new vj2(zBooleanValue, (byte) 0);
                dolVar.getClass();
                dolVar.b.A(str, vj2Var);
                break;
            default:
                uwn uwnVar = new uwn(((mon) obj).a, ((Long) obj2).longValue());
                mxn mxnVar = mxn.g;
                dolVar.getClass();
                dolVar.b.y(uwnVar, mxnVar);
                break;
        }
        return Unit.a;
    }
}
