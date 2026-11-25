package defpackage;

import com.qazaqtour.model.MapIdentifier;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uz2 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object[] k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uz2(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        add addVar = (add) obj;
        Object[] objArr = (Object[]) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.h) {
            case 0:
                uz2 uz2Var = new uz2(3, continuation, (byte) 0);
                uz2Var.j = addVar;
                uz2Var.k = objArr;
                return uz2Var.invokeSuspend(Unit.a);
            case 1:
                uz2 uz2Var2 = new uz2(3, continuation, (byte) 1);
                uz2Var2.j = addVar;
                uz2Var2.k = objArr;
                return uz2Var2.invokeSuspend(Unit.a);
            case 2:
                uz2 uz2Var3 = new uz2(3, continuation, (byte) 2);
                uz2Var3.j = addVar;
                uz2Var3.k = objArr;
                return uz2Var3.invokeSuspend(Unit.a);
            case 3:
                uz2 uz2Var4 = new uz2(3, continuation, (byte) 3);
                uz2Var4.j = addVar;
                uz2Var4.k = objArr;
                return uz2Var4.invokeSuspend(Unit.a);
            case 4:
                uz2 uz2Var5 = new uz2(3, continuation, (byte) 4);
                uz2Var5.j = addVar;
                uz2Var5.k = objArr;
                return uz2Var5.invokeSuspend(Unit.a);
            case 5:
                uz2 uz2Var6 = new uz2(3, continuation, (byte) 5);
                uz2Var6.j = addVar;
                uz2Var6.k = objArr;
                return uz2Var6.invokeSuspend(Unit.a);
            case 6:
                uz2 uz2Var7 = new uz2(3, continuation, (byte) 6);
                uz2Var7.j = addVar;
                uz2Var7.k = objArr;
                return uz2Var7.invokeSuspend(Unit.a);
            case 7:
                uz2 uz2Var8 = new uz2(3, continuation, (byte) 7);
                uz2Var8.j = addVar;
                uz2Var8.k = objArr;
                return uz2Var8.invokeSuspend(Unit.a);
            case 8:
                uz2 uz2Var9 = new uz2(3, continuation, (byte) 8);
                uz2Var9.j = addVar;
                uz2Var9.k = objArr;
                return uz2Var9.invokeSuspend(Unit.a);
            case 9:
                uz2 uz2Var10 = new uz2(3, continuation, (byte) 9);
                uz2Var10.j = addVar;
                uz2Var10.k = objArr;
                return uz2Var10.invokeSuspend(Unit.a);
            case 10:
                uz2 uz2Var11 = new uz2(3, continuation, (byte) 10);
                uz2Var11.j = addVar;
                uz2Var11.k = objArr;
                return uz2Var11.invokeSuspend(Unit.a);
            case 11:
                uz2 uz2Var12 = new uz2(3, continuation, (byte) 11);
                uz2Var12.j = addVar;
                uz2Var12.k = objArr;
                return uz2Var12.invokeSuspend(Unit.a);
            case 12:
                uz2 uz2Var13 = new uz2(3, continuation, (byte) 12);
                uz2Var13.j = addVar;
                uz2Var13.k = objArr;
                return uz2Var13.invokeSuspend(Unit.a);
            default:
                uz2 uz2Var14 = new uz2(3, continuation, HttpConstants.CR);
                uz2Var14.j = addVar;
                uz2Var14.k = objArr;
                return uz2Var14.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        lrx lrxVar;
        krx krxVar;
        irx irxVar;
        arx xqxVar;
        switch (this.h) {
            case 0:
                add addVar = this.j;
                Object[] objArr = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    Float[] fArr = (Float[]) objArr;
                    c0n c0nVar = new c0n((long) fArr[8].floatValue(), fArr[0].floatValue(), (int) fArr[1].floatValue(), (int) fArr[2].floatValue(), fArr[3].floatValue(), fArr[4].floatValue(), fArr[5].floatValue(), fArr[6].floatValue(), fArr[7].floatValue());
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar.emit(c0nVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                add addVar2 = this.j;
                Object[] objArr2 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    Object obj2 = objArr2[0];
                    obj2.getClass();
                    ksw kswVar = (ksw) obj2;
                    Object obj3 = objArr2[1];
                    obj3.getClass();
                    String str = (String) obj3;
                    Object obj4 = objArr2[2];
                    obj4.getClass();
                    boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                    Object obj5 = objArr2[3];
                    obj5.getClass();
                    d4y d4yVar = (d4y) obj5;
                    Object obj6 = objArr2[4];
                    obj6.getClass();
                    Object obj7 = objArr2[5];
                    obj7.getClass();
                    ld6 ld6Var = new ld6(kswVar, str, zBooleanValue, d4yVar, (dhb) obj6, ((Boolean) obj7).booleanValue());
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar2.emit(ld6Var, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                add addVar3 = this.j;
                Object[] objArr3 = this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    Object obj8 = objArr3[0];
                    obj8.getClass();
                    ksw kswVar2 = (ksw) obj8;
                    Object obj9 = objArr3[1];
                    obj9.getClass();
                    String str2 = (String) obj9;
                    Object obj10 = objArr3[2];
                    obj10.getClass();
                    boolean zBooleanValue2 = ((Boolean) obj10).booleanValue();
                    Object obj11 = objArr3[3];
                    obj11.getClass();
                    d4y d4yVar2 = (d4y) obj11;
                    Object obj12 = objArr3[4];
                    obj12.getClass();
                    Object obj13 = objArr3[5];
                    obj13.getClass();
                    ld6 ld6Var2 = new ld6(kswVar2, str2, zBooleanValue2, d4yVar2, (dhb) obj12, ((Boolean) obj13).booleanValue());
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar3.emit(ld6Var2, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                add addVar4 = this.j;
                Object[] objArr4 = this.k;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    Object obj14 = objArr4[0];
                    Object obj15 = objArr4[1];
                    Object obj16 = objArr4[2];
                    Object obj17 = objArr4[3];
                    Object obj18 = objArr4[4];
                    Object obj19 = objArr4[5];
                    boolean zBooleanValue3 = ((Boolean) objArr4[6]).booleanValue();
                    boolean zBooleanValue4 = ((Boolean) obj19).booleanValue();
                    qu7 qu7Var = (qu7) obj18;
                    our ourVar = (our) obj17;
                    boolean zBooleanValue5 = ((Boolean) obj16).booleanValue();
                    kl7 kl7Var = (kl7) obj14;
                    boolean zF = Intrinsics.f((qj7) obj15, ij7.a);
                    nk7 nk7Var = new nk7(kl7Var, zF, zF && zBooleanValue5, ourVar, qu7Var, zBooleanValue4, qu7Var.a == 1 && zBooleanValue4, zBooleanValue3);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar4.emit(nk7Var, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                add addVar5 = this.j;
                Object[] objArr5 = this.k;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    List listX = w52.X((t5b[]) objArr5);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar5.emit(listX, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                add addVar6 = this.j;
                Object[] objArr6 = this.k;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    Object obj20 = objArr6[0];
                    t60 t60Var = (t60) obj20;
                    mkf mkfVar = new mkf(t60Var, ((Boolean) objArr6[1]).booleanValue(), (Map) objArr6[2], ((Boolean) objArr6[3]).booleanValue(), (bb9) objArr6[4], ((Boolean) objArr6[5]).booleanValue());
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar6.emit(mkfVar, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                add addVar7 = this.j;
                Object[] objArr7 = this.k;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    Object obj21 = objArr7[0];
                    obj21.getClass();
                    nsy nsyVar = (nsy) obj21;
                    Object obj22 = objArr7[1];
                    obj22.getClass();
                    pm9 pm9Var = (pm9) obj22;
                    Object obj23 = objArr7[2];
                    obj23.getClass();
                    k9p k9pVar = (k9p) obj23;
                    Double d = (Double) objArr7[3];
                    Object obj24 = objArr7[4];
                    obj24.getClass();
                    boolean zBooleanValue6 = ((Boolean) obj24).booleanValue();
                    Object obj25 = objArr7[5];
                    obj25.getClass();
                    lbm lbmVar = new lbm(nsyVar, pm9Var, k9pVar, d, zBooleanValue6, ((Boolean) obj25).booleanValue());
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar7.emit(lbmVar, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    add addVar8 = this.j;
                    tfg tfgVarC0 = isg.c0(w52.v((svo[]) this.k));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar8.emit(tfgVarC0, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                add addVar9 = this.j;
                Object[] objArr8 = this.k;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    Object obj26 = objArr8[0];
                    obj26.getClass();
                    jhp jhpVar = (jhp) obj26;
                    Object obj27 = objArr8[1];
                    obj27.getClass();
                    qnf qnfVar = (qnf) obj27;
                    Object obj28 = objArr8[2];
                    obj28.getClass();
                    u6z u6zVar = (u6z) obj28;
                    Object obj29 = objArr8[3];
                    obj29.getClass();
                    Object obj30 = objArr8[4];
                    obj30.getClass();
                    boolean zC = ((lxm) obj30).c();
                    Object obj31 = objArr8[5];
                    obj31.getClass();
                    boolean zBooleanValue7 = ((Boolean) obj31).booleanValue();
                    Object obj32 = objArr8[6];
                    obj32.getClass();
                    ylp ylpVar = new ylp(jhpVar, qnfVar, u6zVar, (k9p) obj29, zC, zBooleanValue7, ((Boolean) obj32).booleanValue());
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar9.emit(ylpVar, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                add addVar10 = this.j;
                Object[] objArr9 = this.k;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    Object obj33 = objArr9[0];
                    Object obj34 = objArr9[1];
                    Object obj35 = objArr9[2];
                    Object obj36 = objArr9[3];
                    Object obj37 = objArr9[4];
                    yf4 yf4Var = (yf4) objArr9[5];
                    ral ralVar = (ral) obj37;
                    gqx gqxVar = (gqx) obj36;
                    oqx oqxVar = (oqx) obj35;
                    wqx wqxVar = (wqx) obj34;
                    lc30 lc30Var = (lc30) obj33;
                    if (lc30Var instanceof kc30) {
                        lrxVar = new lrx((kc30) lc30Var);
                    } else {
                        if (!Intrinsics.f(lc30Var, jc30.a)) {
                            k530.a();
                            return null;
                        }
                        lrxVar = null;
                    }
                    if (wqxVar instanceof vqx) {
                        vqx vqxVar = (vqx) wqxVar;
                        if (ralVar instanceof pal) {
                            int i = ((pal) ralVar).b;
                            xqxVar = i > 0 ? new xqx(i) : zqx.a;
                        } else {
                            xqxVar = yqx.a;
                        }
                        krxVar = new krx(vqxVar, xqxVar);
                    } else {
                        if (!Intrinsics.f(wqxVar, uqx.a)) {
                            k530.a();
                            return null;
                        }
                        krxVar = null;
                    }
                    if (yf4Var instanceof xf4) {
                        irxVar = new irx((xf4) yf4Var);
                    } else {
                        if (!Intrinsics.f(yf4Var, wf4.a)) {
                            k530.a();
                            return null;
                        }
                        irxVar = null;
                    }
                    fqx fqxVar = gqxVar instanceof fqx ? (fqx) gqxVar : null;
                    nqx nqxVar = oqxVar instanceof nqx ? (nqx) oqxVar : null;
                    lp20 lp20Var = nqxVar != null ? nqxVar.a : null;
                    frx frxVar = new frx(w52.v(new mrx[]{lrxVar, krxVar, irxVar, (fqxVar == null && lp20Var == null) ? null : new jrx(fqxVar, lp20Var)}));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar10.emit(frxVar, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 10:
                add addVar11 = this.j;
                Object[] objArr10 = this.k;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    Object obj38 = objArr10[0];
                    Object obj39 = objArr10[1];
                    Object obj40 = objArr10[2];
                    Object obj41 = objArr10[3];
                    Object obj42 = objArr10[4];
                    Object obj43 = objArr10[5];
                    Object obj44 = objArr10[6];
                    Object obj45 = objArr10[7];
                    boolean zBooleanValue8 = ((Boolean) objArr10[8]).booleanValue();
                    boolean zBooleanValue9 = ((Boolean) obj45).booleanValue();
                    ((Number) obj38).intValue();
                    enz enzVar = new enz((MapIdentifier) obj39, (pm9) obj40, (k9p) obj41, (List) obj42, (lxm) obj44, (w7s) obj43, zBooleanValue9, zBooleanValue8);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar11.emit(enzVar, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 11:
                add addVar12 = this.j;
                Object[] objArr11 = this.k;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    Float[] fArr2 = (Float[]) objArr11;
                    mf00 mf00Var = new mf00(isg.H(new Double(fArr2[0].floatValue()), new Double(fArr2[1].floatValue())), isg.H(new Double(fArr2[2].floatValue()), new Double(fArr2[3].floatValue())), isg.H(new Double(fArr2[4].floatValue()), new Double(fArr2[5].floatValue())), isg.H(new Double(fArr2[6].floatValue()), new Double(fArr2[7].floatValue())));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar12.emit(mf00Var, this) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                add addVar13 = this.j;
                Object[] objArr12 = this.k;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    List listX2 = w52.X((e3h[]) objArr12);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar13.emit(listX2, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                add addVar14 = this.j;
                Object[] objArr13 = this.k;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    pm9[] pm9VarArr = (pm9[]) objArr13;
                    ArrayList arrayList = new ArrayList(pm9VarArr.length);
                    for (pm9 pm9Var2 : pm9VarArr) {
                        arrayList.add(pm9Var2.b);
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar14.emit(arrayList, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
