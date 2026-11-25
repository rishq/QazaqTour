package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class uyc implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ jdq d;

    public /* synthetic */ uyc(float f, jdq jdqVar, byte b) {
        this.b = b;
        this.c = f;
        this.d = jdqVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007e  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fFloatValue;
        byte b = this.b;
        jdq jdqVar = this.d;
        float f = this.c;
        switch (b) {
            case 0:
                idq idqVar = (idq) obj;
                idqVar.getClass();
                idqVar.h(jdqVar, 0, gmk.b((1.0f - f) * jdqVar.c), 0.0f);
                break;
            case 1:
                idq idqVar2 = (idq) obj;
                idqVar2.getClass();
                guh guhVarC = idqVar2.c();
                Float fValueOf = guhVarC != null ? Float.valueOf(Float.intBitsToFloat((int) (guhVarC.V(0L) >> 32))) : null;
                if (fValueOf == null) {
                    fFloatValue = 0.0f;
                } else if (fValueOf.floatValue() < 0.0f) {
                    fFloatValue = -fValueOf.floatValue();
                } else if (fValueOf.floatValue() > f - jdqVar.b) {
                    fFloatValue = (f - fValueOf.floatValue()) - jdqVar.b;
                } else {
                    fFloatValue = 0.0f;
                }
                idqVar2.r(jdqVar, (int) fFloatValue, 0, 0.0f);
                break;
            case 2:
                idq idqVar3 = (idq) obj;
                idqVar3.getClass();
                idq.y(idqVar3, this.d, 0, 0, new x48(f, (byte) 8), 4);
                break;
            case 3:
                idq idqVar4 = (idq) obj;
                idqVar4.getClass();
                idqVar4.h(jdqVar, 0, gmk.b(f), 0.0f);
                break;
            case 4:
                idq idqVar5 = (idq) obj;
                idqVar5.getClass();
                idq.y(idqVar5, this.d, 0, 0, new x48(f, (byte) 12), 4);
                break;
            default:
                idq idqVar6 = (idq) obj;
                idqVar6.getClass();
                idqVar6.r(jdqVar, 0, gmk.b(f), 0.0f);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ uyc(jdq jdqVar, float f, byte b) {
        this.b = b;
        this.d = jdqVar;
        this.c = f;
    }
}
