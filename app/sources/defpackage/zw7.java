package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zw7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public tn00 i;
    public byte j;
    public /* synthetic */ Object k;
    public final /* synthetic */ bvt l;
    public final /* synthetic */ Function1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zw7(byte b, bvt bvtVar, Continuation continuation, Function1 function1) {
        super(2, continuation);
        this.h = b;
        this.l = bvtVar;
        this.m = function1;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                zw7 zw7Var = new zw7((byte) 0, this.l, continuation, this.m);
                zw7Var.k = obj;
                return zw7Var;
            default:
                zw7 zw7Var2 = new zw7((byte) 1, this.l, continuation, this.m);
                zw7Var2.k = obj;
                return zw7Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        un00 un00Var = (un00) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((zw7) create(un00Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009a A[PHI: r1 r13
  0x009a: PHI (r1v18 un00) = (r1v15 un00), (r1v22 un00) binds: [B:30:0x0097, B:14:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x009a: PHI (r13v35 java.lang.Object) = (r13v32 java.lang.Object), (r13v0 java.lang.Object) binds: [B:30:0x0097, B:14:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x0144 A[PHI: r1 r13
  0x0144: PHI (r1v7 un00) = (r1v4 un00), (r1v11 un00) binds: [B:67:0x0141, B:51:0x00dc] A[DONT_GENERATE, DONT_INLINE]
  0x0144: PHI (r13v14 java.lang.Object) = (r13v11 java.lang.Object), (r13v0 java.lang.Object) binds: [B:67:0x0141, B:51:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x0150  */
    /* JADX WARN: Code duplicated, block: B:75:0x015b  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        tn00 tn00Var;
        un00 un00Var;
        tn00 tn00Var2;
        un00 un00Var2;
        un00 un00Var3;
        Boolean boolC;
        Object obj2;
        tn00 tn00Var3;
        un00 un00Var4;
        tn00 tn00Var4;
        un00 un00Var5;
        un00 un00Var6;
        Boolean boolC2;
        Object obj3;
        byte b = this.h;
        bvt bvtVar = this.l;
        Function1 function1 = this.m;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                byte b2 = this.j;
                if (b2 == 0) {
                    hzg.W(obj);
                    un00 un00Var7 = (un00) this.k;
                    tn00Var = tn00.IMMEDIATE;
                    this.k = un00Var7;
                    this.i = tn00Var;
                    this.j = (byte) 1;
                    Boolean boolC3 = un00Var7.c(this);
                    if (boolC3 != vo6Var) {
                        un00Var = un00Var7;
                        obj = boolC3;
                    }
                    return vo6Var;
                }
                if (b2 == 1) {
                    tn00Var = this.i;
                    un00Var = (un00) this.k;
                    hzg.W(obj);
                } else {
                    if (b2 == 2) {
                        tn00Var = this.i;
                        un00Var3 = (un00) this.k;
                        hzg.W(obj);
                        tn00Var2 = tn00Var;
                        un00Var2 = un00Var3;
                        yw7 yw7Var = new yw7((byte) 0, null, function1);
                        this.k = un00Var2;
                        this.i = null;
                        this.j = (byte) 3;
                        obj = un00Var2.a(tn00Var2, yw7Var, this);
                        if (obj != vo6Var) {
                            this.k = obj;
                            this.j = (byte) 4;
                            boolC = un00Var2.c(this);
                            if (boolC != vo6Var) {
                                Object obj4 = obj;
                                obj = boolC;
                                obj2 = obj4;
                            }
                        }
                        return vo6Var;
                    }
                    if (b2 == 3) {
                        un00Var2 = (un00) this.k;
                        hzg.W(obj);
                        this.k = obj;
                        this.j = (byte) 4;
                        boolC = un00Var2.c(this);
                        if (boolC != vo6Var) {
                            Object obj5 = obj;
                            obj = boolC;
                            obj2 = obj5;
                        }
                        return vo6Var;
                    }
                    if (b2 != 4) {
                        if (b2 == 5) {
                            hzg.W(obj);
                            return obj;
                        }
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = this.k;
                    hzg.W(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    bvtVar.k().b();
                }
                return obj2;
                if (((Boolean) obj).booleanValue()) {
                    tn00Var2 = tn00Var;
                    un00Var2 = un00Var;
                    yw7 yw7Var2 = new yw7((byte) 0, null, function1);
                    this.k = un00Var2;
                    this.i = null;
                    this.j = (byte) 3;
                    obj = un00Var2.a(tn00Var2, yw7Var2, this);
                    if (obj != vo6Var) {
                        this.k = obj;
                        this.j = (byte) 4;
                        boolC = un00Var2.c(this);
                        if (boolC != vo6Var) {
                            Object obj6 = obj;
                            obj = boolC;
                            obj2 = obj6;
                            if (!((Boolean) obj).booleanValue()) {
                                bvtVar.k().b();
                            }
                            return obj2;
                        }
                    }
                } else {
                    xzg xzgVarK = bvtVar.k();
                    this.k = un00Var;
                    this.i = tn00Var;
                    this.j = (byte) 2;
                    if (xzgVarK.c(this) != vo6Var) {
                        un00Var3 = un00Var;
                        tn00Var2 = tn00Var;
                        un00Var2 = un00Var3;
                        yw7 yw7Var3 = new yw7((byte) 0, null, function1);
                        this.k = un00Var2;
                        this.i = null;
                        this.j = (byte) 3;
                        obj = un00Var2.a(tn00Var2, yw7Var3, this);
                        if (obj != vo6Var) {
                            this.k = obj;
                            this.j = (byte) 4;
                            boolC = un00Var2.c(this);
                            if (boolC != vo6Var) {
                                Object obj7 = obj;
                                obj = boolC;
                                obj2 = obj7;
                                if (!((Boolean) obj).booleanValue()) {
                                    bvtVar.k().b();
                                }
                                return obj2;
                            }
                        }
                    }
                }
                return vo6Var;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                byte b3 = this.j;
                if (b3 == 0) {
                    hzg.W(obj);
                    un00 un00Var8 = (un00) this.k;
                    tn00Var3 = tn00.IMMEDIATE;
                    this.k = un00Var8;
                    this.i = tn00Var3;
                    this.j = (byte) 1;
                    Boolean boolC4 = un00Var8.c(this);
                    if (boolC4 != vo6Var2) {
                        un00Var4 = un00Var8;
                        obj = boolC4;
                    }
                    return vo6Var2;
                }
                if (b3 == 1) {
                    tn00Var3 = this.i;
                    un00Var4 = (un00) this.k;
                    hzg.W(obj);
                } else {
                    if (b3 == 2) {
                        tn00Var3 = this.i;
                        un00Var6 = (un00) this.k;
                        hzg.W(obj);
                        tn00Var4 = tn00Var3;
                        un00Var5 = un00Var6;
                        yw7 yw7Var4 = new yw7((byte) 1, null, function1);
                        this.k = un00Var5;
                        this.i = null;
                        this.j = (byte) 3;
                        obj = un00Var5.a(tn00Var4, yw7Var4, this);
                        if (obj != vo6Var2) {
                            this.k = obj;
                            this.j = (byte) 4;
                            boolC2 = un00Var5.c(this);
                            if (boolC2 != vo6Var2) {
                                Object obj8 = obj;
                                obj = boolC2;
                                obj3 = obj8;
                            }
                        }
                        return vo6Var2;
                    }
                    if (b3 == 3) {
                        un00Var5 = (un00) this.k;
                        hzg.W(obj);
                        this.k = obj;
                        this.j = (byte) 4;
                        boolC2 = un00Var5.c(this);
                        if (boolC2 != vo6Var2) {
                            Object obj9 = obj;
                            obj = boolC2;
                            obj3 = obj9;
                        }
                        return vo6Var2;
                    }
                    if (b3 != 4) {
                        if (b3 == 5) {
                            hzg.W(obj);
                            return obj;
                        }
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj3 = this.k;
                    hzg.W(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    bvtVar.k().b();
                }
                return obj3;
                if (((Boolean) obj).booleanValue()) {
                    tn00Var4 = tn00Var3;
                    un00Var5 = un00Var4;
                    yw7 yw7Var5 = new yw7((byte) 1, null, function1);
                    this.k = un00Var5;
                    this.i = null;
                    this.j = (byte) 3;
                    obj = un00Var5.a(tn00Var4, yw7Var5, this);
                    if (obj != vo6Var2) {
                        this.k = obj;
                        this.j = (byte) 4;
                        boolC2 = un00Var5.c(this);
                        if (boolC2 != vo6Var2) {
                            Object obj10 = obj;
                            obj = boolC2;
                            obj3 = obj10;
                            if (!((Boolean) obj).booleanValue()) {
                                bvtVar.k().b();
                            }
                            return obj3;
                        }
                    }
                } else {
                    xzg xzgVarK2 = bvtVar.k();
                    this.k = un00Var4;
                    this.i = tn00Var3;
                    this.j = (byte) 2;
                    if (xzgVarK2.c(this) != vo6Var2) {
                        un00Var6 = un00Var4;
                        tn00Var4 = tn00Var3;
                        un00Var5 = un00Var6;
                        yw7 yw7Var6 = new yw7((byte) 1, null, function1);
                        this.k = un00Var5;
                        this.i = null;
                        this.j = (byte) 3;
                        obj = un00Var5.a(tn00Var4, yw7Var6, this);
                        if (obj != vo6Var2) {
                            this.k = obj;
                            this.j = (byte) 4;
                            boolC2 = un00Var5.c(this);
                            if (boolC2 != vo6Var2) {
                                Object obj11 = obj;
                                obj = boolC2;
                                obj3 = obj11;
                                if (!((Boolean) obj).booleanValue()) {
                                    bvtVar.k().b();
                                }
                                return obj3;
                            }
                        }
                    }
                }
                return vo6Var2;
        }
    }
}
