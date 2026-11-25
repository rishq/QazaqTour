package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rpw extends unh implements Function1 {
    public final /* synthetic */ bls h;
    public final /* synthetic */ xyu i;
    public final /* synthetic */ bls j;
    public final /* synthetic */ upw k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rpw(bls blsVar, xyu xyuVar, bls blsVar2, upw upwVar, boolean z, int i) {
        super(1);
        this.h = blsVar;
        this.i = xyuVar;
        this.j = blsVar2;
        this.k = upwVar;
        this.l = z;
        this.m = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        se1 se1Var = (se1) obj;
        se1Var.getClass();
        uhl uhlVar = se1Var.i;
        nqw nqwVar = (nqw) se1Var.e;
        float fFloatValue = ((Number) nqwVar.getValue()).floatValue();
        bls blsVar = this.h;
        float f = fFloatValue - blsVar.b;
        float fA = this.i.a(f);
        blsVar.b = ((Number) nqwVar.getValue()).floatValue();
        this.j.b = ((Number) se1Var.b()).floatValue();
        if (Math.abs(f - fA) > 0.5f) {
            se1Var.a();
        }
        upw upwVar = this.k;
        y0i y0iVarE = upwVar.b.e();
        if (y0iVarE == null) {
            se1Var.a();
        } else {
            int i = y0iVarE.a.a;
            boolean zBooleanValue = ((Boolean) ((nqw) uhlVar).getValue()).booleanValue();
            int i2 = this.m;
            if (zBooleanValue && this.l) {
                if (((Number) se1Var.b()).floatValue() > 0.0f && i == i2 - 1) {
                    se1Var.a();
                } else if (((Number) se1Var.b()).floatValue() < 0.0f && i == i2) {
                    se1Var.a();
                }
            }
            if (((Boolean) ((nqw) uhlVar).getValue()).booleanValue()) {
                if (upwVar.e(se1Var, y0iVarE, i2, new esu(1, this.i, xyu.class, "scrollBy", "scrollBy(F)F", 0, (byte) 23))) {
                    se1Var.a();
                }
            }
        }
        return Unit.a;
    }
}
