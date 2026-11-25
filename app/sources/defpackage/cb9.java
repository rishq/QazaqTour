package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cb9 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb9(boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 4;
        this.i = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                cb9 cb9Var = new cb9(2, continuation, (byte) 0);
                cb9Var.j = obj;
                return cb9Var;
            case 1:
                cb9 cb9Var2 = new cb9(2, continuation, (byte) 1);
                cb9Var2.j = obj;
                return cb9Var2;
            case 2:
                cb9 cb9Var3 = new cb9(2, continuation, (byte) 2);
                cb9Var3.j = obj;
                return cb9Var3;
            case 3:
                cb9 cb9Var4 = new cb9(2, continuation, (byte) 3);
                cb9Var4.j = obj;
                return cb9Var4;
            case 4:
                cb9 cb9Var5 = new cb9(this.i, continuation);
                cb9Var5.j = obj;
                return cb9Var5;
            case 5:
                cb9 cb9Var6 = new cb9(2, continuation, (byte) 5);
                cb9Var6.j = obj;
                return cb9Var6;
            case 6:
                cb9 cb9Var7 = new cb9(2, continuation, (byte) 6);
                cb9Var7.j = obj;
                return cb9Var7;
            case 7:
                cb9 cb9Var8 = new cb9(2, continuation, (byte) 7);
                cb9Var8.j = obj;
                return cb9Var8;
            case 8:
                cb9 cb9Var9 = new cb9(2, continuation, (byte) 8);
                cb9Var9.j = obj;
                return cb9Var9;
            case 9:
                cb9 cb9Var10 = new cb9(2, continuation, (byte) 9);
                cb9Var10.j = obj;
                return cb9Var10;
            case 10:
                cb9 cb9Var11 = new cb9(2, continuation, (byte) 10);
                cb9Var11.j = obj;
                return cb9Var11;
            case 11:
                cb9 cb9Var12 = new cb9(2, continuation, (byte) 11);
                cb9Var12.j = obj;
                return cb9Var12;
            case 12:
                cb9 cb9Var13 = new cb9(2, continuation, (byte) 12);
                cb9Var13.j = obj;
                return cb9Var13;
            case 13:
                cb9 cb9Var14 = new cb9(2, continuation, HttpConstants.CR);
                cb9Var14.j = obj;
                return cb9Var14;
            case 14:
                cb9 cb9Var15 = new cb9(2, continuation, (byte) 14);
                cb9Var15.j = obj;
                return cb9Var15;
            case 15:
                cb9 cb9Var16 = new cb9(2, continuation, (byte) 15);
                cb9Var16.j = obj;
                return cb9Var16;
            case 16:
                cb9 cb9Var17 = new cb9(2, continuation, (byte) 16);
                cb9Var17.j = obj;
                return cb9Var17;
            case 17:
                cb9 cb9Var18 = new cb9(2, continuation, (byte) 17);
                cb9Var18.j = obj;
                return cb9Var18;
            case 18:
                cb9 cb9Var19 = new cb9(2, continuation, (byte) 18);
                cb9Var19.j = obj;
                return cb9Var19;
            case 19:
                cb9 cb9Var20 = new cb9(2, continuation, (byte) 19);
                cb9Var20.j = obj;
                return cb9Var20;
            case 20:
                cb9 cb9Var21 = new cb9(2, continuation, (byte) 20);
                cb9Var21.j = obj;
                return cb9Var21;
            case 21:
                cb9 cb9Var22 = new cb9(2, continuation, (byte) 21);
                cb9Var22.j = obj;
                return cb9Var22;
            case 22:
                cb9 cb9Var23 = new cb9(2, continuation, (byte) 22);
                cb9Var23.j = obj;
                return cb9Var23;
            case 23:
                cb9 cb9Var24 = new cb9(2, continuation, (byte) 23);
                cb9Var24.j = obj;
                return cb9Var24;
            case 24:
                cb9 cb9Var25 = new cb9(2, continuation, (byte) 24);
                cb9Var25.j = obj;
                return cb9Var25;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                cb9 cb9Var26 = new cb9(2, continuation, (byte) 25);
                cb9Var26.j = obj;
                return cb9Var26;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                cb9 cb9Var27 = new cb9(2, continuation, (byte) 26);
                cb9Var27.j = obj;
                return cb9Var27;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                cb9 cb9Var28 = new cb9(2, continuation, (byte) 27);
                cb9Var28.j = obj;
                return cb9Var28;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                cb9 cb9Var29 = new cb9(2, continuation, (byte) 28);
                cb9Var29.j = obj;
                return cb9Var29;
            default:
                cb9 cb9Var30 = new cb9(2, continuation, (byte) 29);
                cb9Var30.j = obj;
                return cb9Var30;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((cb9) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((cb9) create((k98) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((cb9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((cb9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        to6 to6Var;
        byte b = this.h;
        fzp fzpVar = fzp.a;
        Continuation continuation = null;
        switch (b) {
            case 0:
                add addVar = (add) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    Unit unit = Unit.a;
                    this.j = null;
                    this.i = true;
                    if (addVar.emit(unit, this) == vo6Var) {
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
                add addVar2 = (add) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (addVar2.emit(null, this) == vo6Var2) {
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
                add addVar3 = (add) this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (addVar3.emit(null, this) == vo6Var3) {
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
                add addVar4 = (add) this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    Pair pair = new Pair(null, mx10.Forward);
                    this.j = null;
                    this.i = true;
                    if (addVar4.emit(pair, this) == vo6Var4) {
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
                ghl ghlVar = (ghl) this.j;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ghlVar.e(s5a.c, Boolean.valueOf(this.i));
                return Unit.a;
            case 5:
                add addVar5 = (add) this.j;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (addVar5.emit(ukb.a, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                k98 k98Var = (k98) this.j;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (z6) {
                    if (z6) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                nm9 nm9Var = new nm9(2, continuation, (byte) 9);
                this.j = null;
                this.i = true;
                Object objX = jq6.x(k98Var, nm9Var, this);
                return objX == vo6Var7 ? vo6Var7 : objX;
            case 7:
                add addVar6 = (add) this.j;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    aaa aaaVar = aaa.b;
                    aaaVar.getClass();
                    this.j = null;
                    this.i = true;
                    if (addVar6.emit(aaaVar, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                add addVar7 = (add) this.j;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    Boolean bool = Boolean.FALSE;
                    this.j = null;
                    this.i = true;
                    if (addVar7.emit(bool, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                add addVar8 = (add) this.j;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (addVar8.emit(s5s.a, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 10:
                add addVar9 = (add) this.j;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (addVar9.emit("", this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 11:
                add addVar10 = (add) this.j;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    aaa aaaVar2 = aaa.b;
                    aaaVar2.getClass();
                    this.j = null;
                    this.i = true;
                    if (addVar10.emit(aaaVar2, this) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                add addVar11 = (add) this.j;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    Unit unit2 = Unit.a;
                    this.j = null;
                    this.i = true;
                    if (addVar11.emit(unit2, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                add addVar12 = (add) this.j;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    Boolean bool2 = Boolean.FALSE;
                    this.j = null;
                    this.i = true;
                    if (addVar12.emit(bool2, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 14:
                add addVar13 = (add) this.j;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    jaa jaaVar = jaa.b;
                    this.j = null;
                    this.i = true;
                    if (addVar13.emit(jaaVar, this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 15:
                add addVar14 = (add) this.j;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    Pair pair2 = new Pair(null, null);
                    this.j = null;
                    this.i = true;
                    if (addVar14.emit(pair2, this) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                add addVar15 = (add) this.j;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (addVar15.emit(null, this) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 17:
                add addVar16 = (add) this.j;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    eez eezVar = eez.OFF;
                    this.j = null;
                    this.i = true;
                    if (addVar16.emit(eezVar, this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 18:
                add addVar17 = (add) this.j;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    mx10 mx10Var = mx10.Forward;
                    this.j = null;
                    this.i = true;
                    if (addVar17.emit(mx10Var, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 19:
                add addVar18 = (add) this.j;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    Boolean bool3 = Boolean.FALSE;
                    this.j = null;
                    this.i = true;
                    if (addVar18.emit(bool3, this) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 20:
                add addVar19 = (add) this.j;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (addVar19.emit(null, this) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    to6Var = (to6) this.j;
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    to6Var = (to6) this.j;
                    hzg.W(obj);
                }
                while (cn3.c0(to6Var.getCoroutineContext())) {
                    s2n s2nVar = new s2n((byte) 1);
                    this.j = to6Var;
                    this.i = true;
                    if (isg.F(getContext()).j(s2nVar, this) == vo6Var22) {
                        return vo6Var22;
                    }
                }
                return Unit.a;
            case 22:
                add addVar20 = (add) this.j;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    Pair pair3 = yyn.a;
                    this.j = null;
                    this.i = true;
                    if (addVar20.emit(pair3, this) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 23:
                add addVar21 = (add) this.j;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    jaa jaaVar2 = jaa.b;
                    this.j = null;
                    this.i = true;
                    if (addVar21.emit(jaaVar2, this) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 24:
                add addVar22 = (add) this.j;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (addVar22.emit(hhp.a, this) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                add addVar23 = (add) this.j;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (addVar23.emit(fzpVar, this) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                add addVar24 = (add) this.j;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (addVar24.emit(fzpVar, this) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                add addVar25 = (add) this.j;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    Unit unit3 = Unit.a;
                    this.j = null;
                    this.i = true;
                    if (addVar25.emit(unit3, this) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                add addVar26 = (add) this.j;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    Unit unit4 = Unit.a;
                    this.j = null;
                    this.i = true;
                    if (addVar26.emit(unit4, this) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                add addVar27 = (add) this.j;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (addVar27.emit(hxk.a, this) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (!z29) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cb9(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cb9(byte b) {
        super(2, null);
        this.h = b;
    }
}
