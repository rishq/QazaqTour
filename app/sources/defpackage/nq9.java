package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nq9 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bls c;

    public /* synthetic */ nq9(bls blsVar, byte b) {
        this.b = b;
        this.c = blsVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        bls blsVar = this.c;
        ssq ssqVar = (ssq) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        switch (b) {
            case 0:
                ssqVar.a();
                blsVar.b = fFloatValue;
                break;
            case 1:
                ssqVar.a();
                blsVar.b = fFloatValue;
                break;
            default:
                ssqVar.getClass();
                ssqVar.a();
                blsVar.b = fFloatValue;
                break;
        }
        return Unit.a;
    }
}
