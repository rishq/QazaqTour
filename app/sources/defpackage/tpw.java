package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tpw extends unh implements Function1 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tpw(bls blsVar, xyu xyuVar, bls blsVar2, upw upwVar, int i) {
        super(1);
        this.j = blsVar;
        this.l = xyuVar;
        this.k = blsVar2;
        this.m = upwVar;
        this.i = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        Object obj2 = this.m;
        int i = this.i;
        Object obj3 = this.k;
        Object obj4 = this.j;
        Object obj5 = this.l;
        switch (b) {
            case 0:
                se1 se1Var = (se1) obj;
                se1Var.getClass();
                nqw nqwVar = (nqw) se1Var.e;
                bls blsVar = (bls) obj4;
                float fFloatValue = ((Number) nqwVar.getValue()).floatValue() - blsVar.b;
                float fA = ((xyu) obj5).a(fFloatValue);
                blsVar.b = ((Number) nqwVar.getValue()).floatValue();
                ((bls) obj3).b = ((Number) se1Var.b()).floatValue();
                upw upwVar = (upw) obj2;
                y0i y0iVarE = upwVar.b.e();
                if (y0iVarE == null) {
                    se1Var.a();
                } else {
                    if (upwVar.e(se1Var, y0iVarE, i, new esu(1, (xyu) obj5, xyu.class, "scrollBy", "scrollBy(F)F", 0, (byte) 24)) || Math.abs(fFloatValue - fA) > 0.5f) {
                        se1Var.a();
                    }
                }
                return Unit.a;
            default:
                da3 da3Var = (da3) obj;
                gnd gndVar = (gnd) obj3;
                if (((gnd) obj4) != ((omd) ((a41) ln1.z0(gndVar)).getFocusOwner()).g()) {
                    return Boolean.TRUE;
                }
                boolean zY = szi.Y(i, (cc1) obj2, gndVar, (zis) obj5);
                Boolean boolValueOf = Boolean.valueOf(zY);
                if (zY || !da3Var.a()) {
                    return boolValueOf;
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tpw(gnd gndVar, gnd gndVar2, zis zisVar, int i, cc1 cc1Var) {
        super(1);
        this.j = gndVar;
        this.k = gndVar2;
        this.l = zisVar;
        this.i = i;
        this.m = cc1Var;
    }
}
