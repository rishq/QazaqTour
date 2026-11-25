package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class roh extends lwx implements d4e {
    public /* synthetic */ uw1 h;
    public /* synthetic */ double i;
    public /* synthetic */ f27 j;
    public /* synthetic */ float k;
    public /* synthetic */ n3l l;
    public final /* synthetic */ ov9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public roh(ov9 ov9Var, Continuation continuation) {
        super(6, continuation);
        this.m = ov9Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Pair pair;
        String strP;
        int i;
        String strConcat;
        tfg tfgVar;
        vie vieVar;
        ns1 ns1Var;
        uw1 uw1Var = this.h;
        double d = this.i;
        f27 f27Var = this.j;
        float f = this.k;
        n3l n3lVar = this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        vie vieVar2 = f27Var.a;
        Pair pair2 = new Pair("Lat/Long:", u.k("(", pw5.i(vieVar2.b, 4), ", ", pw5.i(vieVar2.c, 4), ")"));
        vie vieVar3 = f27Var.a;
        n3l n3lVar2 = vieVar3.d;
        vie vieVar4 = vieVar3;
        Pair pair3 = new Pair("Elevation:", n3lVar2 != null ? pw5.i(n3lVar2.a, 1).concat(" meters") : "Unknown");
        if (uw1Var != null) {
            pair = pair3;
            strP = u.p(rr4.w("(", iym.T(new qt8(uw1Var.c)), ", ", iym.T(new qt8(uw1Var.b)), ", "), iym.T(new qt8(uw1Var.d)), ")");
        } else {
            pair = pair3;
            strP = "Unknown";
        }
        Pair pair4 = new Pair("Camera Orientation:", strP);
        String strT = iym.T(new qt8(d));
        String str = "Unknown";
        Pair pair5 = new Pair("Compass:", strT);
        n3l n3lVar3 = f27Var.b;
        if (n3lVar3 != null) {
            double d2 = n3lVar3.a;
            i = 1;
            strConcat = pw5.i(d2, 1).concat(" meters");
        } else {
            i = 1;
            strConcat = str;
        }
        Pair pair6 = new Pair("hAccuracy:", strConcat);
        n3l n3lVar4 = f27Var.c;
        Pair pair7 = new Pair("vAccuracy:", n3lVar4 != null ? pw5.i(n3lVar4.a, i).concat(" meters") : str);
        qt8 qt8Var = f27Var.d;
        tfg tfgVarH = isg.H(pair2, pair, pair4, pair5, pair6, pair7, new Pair("Bearing Accuracy:", qt8Var != null ? pw5.i(qt8Var.a, i).concat("˚") : "Unknown"), new Pair("Camera FPS:", rr4.h((int) f, " fps")));
        e6x e6xVar = (e6x) this.m.f;
        while (true) {
            Object value = e6xVar.getValue();
            os1 os1Var = (os1) value;
            if (os1Var instanceof ns1) {
                tfgVar = tfgVarH;
                ns1Var = ns1.a((ns1) os1Var, false, false, tfgVar, n3lVar != null ? new Double(n3lVar.a) : null, null, null, null, false, 499);
                vieVar = vieVar4;
            } else {
                tfgVar = tfgVarH;
                yr4[] yr4VarArr = new yr4[3];
                yr4VarArr[0] = xr4.a;
                yr4VarArr[i] = vr4.a;
                yr4VarArr[2] = wr4.a;
                vieVar = vieVar4;
                ns1Var = new ns1(false, false, tfgVar, n3lVar != null ? new Double(n3lVar.a) : null, null, vieVar, ls1.Search, isg.H(yr4VarArr), false);
            }
            if (e6xVar.k(value, ns1Var)) {
                return Unit.a;
            }
            tfgVarH = tfgVar;
            vieVar4 = vieVar;
        }
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        double d = ((qt8) obj2).a;
        float fFloatValue = ((Number) obj4).floatValue();
        roh rohVar = new roh(this.m, (Continuation) obj6);
        rohVar.h = (uw1) obj;
        rohVar.i = d;
        rohVar.j = (f27) obj3;
        rohVar.k = fFloatValue;
        rohVar.l = (n3l) obj5;
        return rohVar.invokeSuspend(Unit.a);
    }
}
