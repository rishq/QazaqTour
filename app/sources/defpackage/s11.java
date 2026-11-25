package defpackage;

import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s11 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ e21 c;

    public /* synthetic */ s11(e21 e21Var, byte b) {
        this.b = b;
        this.c = e21Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fAbs;
        byte b = this.b;
        e21 e21Var = this.c;
        switch (b) {
            case 0:
                Object value = ((nqw) e21Var.l).getValue();
                if (value != null) {
                    return value;
                }
                float fE = e21Var.e();
                uhl uhlVar = e21Var.g;
                if (Float.isNaN(fE)) {
                    return ((nqw) uhlVar).getValue();
                }
                nqw nqwVar = (nqw) uhlVar;
                float fE2 = e21Var.d().e(nqwVar.getValue());
                if (Float.isNaN(fE2) || fE == fE2) {
                    return nqwVar.getValue();
                }
                Object objA = e21Var.d().a(fE);
                return objA == null ? nqwVar.getValue() : objA;
            case 1:
                return e21Var.d();
            case 2:
                return new Pair(e21Var.d(), e21Var.i.getValue());
            case 3:
                mp9 mp9Var = mp9.Expanded;
                mp9 mp9Var2 = mp9.Collapsed;
                float fE3 = e21Var.d().e(mp9Var);
                float fE4 = e21Var.d().e(mp9Var2);
                float fC = (ixr.c(e21Var.e(), Math.min(fE3, fE4), Math.max(fE3, fE4)) - fE3) / (fE4 - fE3);
                if (Float.isNaN(fC)) {
                    fAbs = 1.0f;
                } else if (fC < 1.0E-6f) {
                    fAbs = 0.0f;
                } else if (fC > 0.999999f) {
                    fAbs = 1.0f;
                } else {
                    fAbs = Math.abs(fC);
                }
                return Float.valueOf(fAbs);
            default:
                return Float.valueOf(e21Var.e());
        }
    }
}
