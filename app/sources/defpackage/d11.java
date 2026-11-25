package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d11 implements Function1 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ d11(float f, bls blsVar, z11 z11Var, bls blsVar2) {
        this.c = f;
        this.d = blsVar;
        this.f = z11Var;
        this.e = blsVar2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        float f = this.c;
        switch (b) {
            case 0:
                bls blsVar = (bls) obj4;
                z11 z11Var = (z11) obj2;
                bls blsVar2 = (bls) obj3;
                se1 se1Var = (se1) obj;
                nqw nqwVar = (nqw) se1Var.e;
                if ((((Number) nqwVar.getValue()).floatValue() >= f || blsVar.b <= f) && (((Number) nqwVar.getValue()).floatValue() <= f || blsVar.b >= f)) {
                    z11Var.a(((Number) nqwVar.getValue()).floatValue(), ((Number) se1Var.b()).floatValue());
                    blsVar2.b = ((Number) se1Var.b()).floatValue();
                    blsVar.b = ((Number) nqwVar.getValue()).floatValue();
                } else {
                    float fFloatValue = ((Number) nqwVar.getValue()).floatValue();
                    if (f == 0.0f) {
                        f = 0.0f;
                    } else if (f <= 0.0f ? fFloatValue >= f : fFloatValue <= f) {
                        f = fFloatValue;
                    }
                    z11Var.a(f, ((Number) se1Var.b()).floatValue());
                    blsVar2.b = Float.isNaN(((Number) se1Var.b()).floatValue()) ? 0.0f : ((Number) se1Var.b()).floatValue();
                    blsVar.b = f;
                    se1Var.a();
                }
                break;
            default:
                Function1 function1 = (Function1) obj4;
                fqw fqwVar = (fqw) obj2;
                float fFloatValue2 = ((Float) obj).floatValue();
                float fG = ((fqw) obj3).g() - f;
                if (fG < 0.0f) {
                    fG = 0.0f;
                }
                fqwVar.h(ixr.c(fqwVar.g() + fFloatValue2, 0.0f, fG));
                function1.invoke(Float.valueOf(fqwVar.g()));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ d11(float f, Function1 function1, fqw fqwVar, fqw fqwVar2) {
        this.c = f;
        this.d = function1;
        this.e = fqwVar;
        this.f = fqwVar2;
    }
}
