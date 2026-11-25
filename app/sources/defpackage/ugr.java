package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ugr implements Function1 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ugr(float f, pr4 pr4Var, int i) {
        this.d = f;
        this.e = pr4Var;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        float f = this.d;
        int i = this.c;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                pr4 pr4Var = (pr4) obj2;
                jiv.j((miv) obj, new cfr(((Number) ixr.h(Float.valueOf(f), pr4Var)).floatValue(), pr4Var, i));
                break;
            default:
                Function1 function1 = (Function1) obj2;
                guh guhVar = (guh) obj;
                guhVar.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (guhVar.C(0L) & 4294967295L));
                float fG = ((int) (guhVar.g() & 4294967295L)) + fIntBitsToFloat;
                zis zisVarK = szr.k(guhVar, true);
                function1.invoke(Boolean.valueOf(zisVarK.b <= fIntBitsToFloat && zisVarK.d >= fG && fG <= ((float) i) - f));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ugr(Function1 function1, int i, float f) {
        this.e = function1;
        this.c = i;
        this.d = f;
    }
}
