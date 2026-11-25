package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ipw implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ bls d;
    public final /* synthetic */ xyu e;
    public final /* synthetic */ Function1 f;

    public /* synthetic */ ipw(float f, bls blsVar, xyu xyuVar, Function1 function1, byte b) {
        this.b = b;
        this.c = f;
        this.d = blsVar;
        this.e = xyuVar;
        this.f = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fA;
        byte b = this.b;
        Function1 function1 = this.f;
        xyu xyuVar = this.e;
        bls blsVar = this.d;
        float f = this.c;
        se1 se1Var = (se1) obj;
        switch (b) {
            case 0:
                float fAbs = Math.abs(((Number) ((nqw) se1Var.e).getValue()).floatValue());
                float fAbs2 = Math.abs(f);
                uhl uhlVar = se1Var.e;
                if (fAbs >= fAbs2) {
                    float fM = x2j.M(((Number) ((nqw) uhlVar).getValue()).floatValue(), f);
                    x2j.H(se1Var, xyuVar, function1, fM - blsVar.b);
                    se1Var.a();
                    blsVar.b = fM;
                } else {
                    nqw nqwVar = (nqw) uhlVar;
                    x2j.H(se1Var, xyuVar, function1, ((Number) nqwVar.getValue()).floatValue() - blsVar.b);
                    blsVar.b = ((Number) nqwVar.getValue()).floatValue();
                }
                break;
            default:
                float fM2 = x2j.M(((Number) ((nqw) se1Var.e).getValue()).floatValue(), f);
                float f2 = fM2 - blsVar.b;
                try {
                    fA = xyuVar.a(f2);
                } catch (CancellationException unused) {
                    se1Var.a();
                    fA = 0.0f;
                }
                function1.invoke(Float.valueOf(fA));
                if (Math.abs(f2 - fA) > 0.5f || fM2 != ((Number) ((nqw) se1Var.e).getValue()).floatValue()) {
                    se1Var.a();
                }
                blsVar.b += fA;
                break;
        }
        return Unit.a;
    }
}
