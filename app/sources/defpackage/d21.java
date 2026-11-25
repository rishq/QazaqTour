package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d21 {
    public final Function1 a;
    public final Function0 b;
    public final te1 c;
    public final Function1 d;
    public final byg e = new byg();
    public final c21 f = new c21(this);
    public final uhl g;
    public final k49 h;
    public final fqw i;
    public final fqw j;
    public final uhl k;
    public final uhl l;
    public final y11 m;

    public d21(Object obj, Function1 function1, Function0 function0, te1 te1Var, Function1 function2) {
        this.a = function1;
        this.b = function0;
        this.c = te1Var;
        this.d = function2;
        vlf vlfVar = vlf.t;
        this.g = b.d(obj, vlfVar);
        final byte b = 0;
        this.h = pqw.b(new Function0(this) { // from class: r11
            public final /* synthetic */ d21 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                d21 d21Var = this.c;
                switch (b2) {
                    case 0:
                        Object value = ((nqw) d21Var.k).getValue();
                        if (value != null) {
                            return value;
                        }
                        float fE = d21Var.e();
                        boolean zIsNaN = Float.isNaN(fE);
                        uhl uhlVar = d21Var.g;
                        return !zIsNaN ? d21Var.c(fE, 0.0f, ((nqw) uhlVar).getValue()) : ((nqw) uhlVar).getValue();
                    default:
                        Object value2 = ((nqw) d21Var.k).getValue();
                        if (value2 != null) {
                            return value2;
                        }
                        float fE2 = d21Var.e();
                        boolean zIsNaN2 = Float.isNaN(fE2);
                        uhl uhlVar2 = d21Var.g;
                        if (zIsNaN2) {
                            return ((nqw) uhlVar2).getValue();
                        }
                        Object value3 = ((nqw) uhlVar2).getValue();
                        dzj dzjVarD = d21Var.d();
                        float fC = dzjVarD.c(value3);
                        if (fC != fE2 && !Float.isNaN(fC)) {
                            if (fC < fE2) {
                                Object objB = dzjVarD.b(fE2, true);
                                if (objB != null) {
                                    return objB;
                                }
                            } else {
                                Object objB2 = dzjVarD.b(fE2, false);
                                if (objB2 != null) {
                                    return objB2;
                                }
                            }
                        }
                        return value3;
                }
            }
        });
        final byte b2 = 1;
        pqw.b(new Function0(this) { // from class: r11
            public final /* synthetic */ d21 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                d21 d21Var = this.c;
                switch (b3) {
                    case 0:
                        Object value = ((nqw) d21Var.k).getValue();
                        if (value != null) {
                            return value;
                        }
                        float fE = d21Var.e();
                        boolean zIsNaN = Float.isNaN(fE);
                        uhl uhlVar = d21Var.g;
                        return !zIsNaN ? d21Var.c(fE, 0.0f, ((nqw) uhlVar).getValue()) : ((nqw) uhlVar).getValue();
                    default:
                        Object value2 = ((nqw) d21Var.k).getValue();
                        if (value2 != null) {
                            return value2;
                        }
                        float fE2 = d21Var.e();
                        boolean zIsNaN2 = Float.isNaN(fE2);
                        uhl uhlVar2 = d21Var.g;
                        if (zIsNaN2) {
                            return ((nqw) uhlVar2).getValue();
                        }
                        Object value3 = ((nqw) uhlVar2).getValue();
                        dzj dzjVarD = d21Var.d();
                        float fC = dzjVarD.c(value3);
                        if (fC != fE2 && !Float.isNaN(fC)) {
                            if (fC < fE2) {
                                Object objB = dzjVarD.b(fE2, true);
                                if (objB != null) {
                                    return objB;
                                }
                            } else {
                                Object objB2 = dzjVarD.b(fE2, false);
                                if (objB2 != null) {
                                    return objB2;
                                }
                            }
                        }
                        return value3;
                }
            }
        });
        this.i = b.a(Float.NaN);
        new a92();
        cqw.h().g();
        ign.a.getClass();
        this.j = b.a(0.0f);
        this.k = b.d(null, vlfVar);
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.l = b.d(new dzj(aaaVar), vlfVar);
        this.m = new y11(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(fil filVar, a21 a21Var, Continuation continuation) {
        t11 t11Var;
        if (continuation instanceof t11) {
            t11Var = (t11) continuation;
            int i = t11Var.j;
            if ((i & Level.ALL_INT) != 0) {
                t11Var.j = i - Level.ALL_INT;
            } else {
                t11Var = new t11(this, continuation);
            }
        } else {
            t11Var = new t11(this, continuation);
        }
        Object obj = t11Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = t11Var.j;
        Function1 function1 = this.d;
        byte b = 1;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                byg bygVar = this.e;
                Continuation continuation2 = null;
                g60 g60Var = new g60(this, a21Var, continuation2, b);
                t11Var.j = 1;
                bygVar.getClass();
                if (al6.a0(new ov4((Object) filVar, (Object) bygVar, (Object) g60Var, continuation2, (byte) 2), t11Var) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            Object objA = d().a(e());
            if (objA != null && Math.abs(e() - d().c(objA)) <= 0.5f && ((Boolean) function1.invoke(objA)).booleanValue()) {
                h(objA);
            }
            return Unit.a;
        } catch (Throwable th) {
            Object objA2 = d().a(e());
            if (objA2 == null || Math.abs(e() - d().c(objA2)) > 0.5f || !((Boolean) function1.invoke(objA2)).booleanValue()) {
                throw th;
            }
            h(objA2);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object b(Object obj, fil filVar, a11 a11Var, yk6 yk6Var) {
        v11 v11Var;
        Continuation continuation;
        if (yk6Var instanceof v11) {
            v11Var = (v11) yk6Var;
            int i = v11Var.j;
            if ((i & Level.ALL_INT) != 0) {
                v11Var.j = i - Level.ALL_INT;
            } else {
                v11Var = new v11(this, yk6Var);
            }
        } else {
            v11Var = new v11(this, yk6Var);
        }
        v11 v11Var2 = v11Var;
        Object obj2 = v11Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = v11Var2.j;
        uhl uhlVar = this.k;
        Function1 function1 = this.d;
        Continuation continuation2 = null;
        try {
            if (i2 == 0) {
                hzg.W(obj2);
                if (d().a.containsKey(obj)) {
                    byg bygVar = this.e;
                    continuation = null;
                    try {
                        x11 x11Var = new x11(this, obj, a11Var, continuation, (byte) 0);
                        v11Var2.j = 1;
                        bygVar.getClass();
                        continuation = null;
                        if (al6.a0(new ov4((Object) filVar, (Object) bygVar, (Object) x11Var, continuation2, (byte) 2), v11Var2) == vo6Var) {
                            return vo6Var;
                        }
                    } catch (Throwable th) {
                        th = th;
                        ((nqw) uhlVar).setValue(continuation);
                        Object objA = d().a(e());
                        if (objA != null && Math.abs(e() - d().c(objA)) <= 0.5f && ((Boolean) function1.invoke(objA)).booleanValue()) {
                            h(objA);
                        }
                        throw th;
                    }
                } else {
                    h(obj);
                }
                return Unit.a;
            }
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
            continuation = null;
            uhlVar = (nqw) uhlVar;
            uhlVar.setValue(continuation);
            Object objA2 = d().a(e());
            if (objA2 != null && Math.abs(e() - d().c(objA2)) <= 0.5f && ((Boolean) function1.invoke(objA2)).booleanValue()) {
                h(objA2);
            }
            return Unit.a;
        } catch (Throwable th2) {
            th = th2;
            continuation = null;
        }
    }

    public final Object c(float f, float f2, Object obj) {
        dzj dzjVarD = d();
        float fC = dzjVarD.c(obj);
        float fFloatValue = ((Number) this.b.invoke()).floatValue();
        if (fC != f && !Float.isNaN(fC)) {
            Function1 function1 = this.a;
            if (fC < f) {
                if (f2 >= fFloatValue) {
                    Object objB = dzjVarD.b(f, true);
                    objB.getClass();
                    return objB;
                }
                Object objB2 = dzjVarD.b(f, true);
                objB2.getClass();
                if (f >= Math.abs(Math.abs(((Number) function1.invoke(Float.valueOf(Math.abs(dzjVarD.c(objB2) - fC)))).floatValue()) + fC)) {
                    return objB2;
                }
            } else {
                if (f2 <= (-fFloatValue)) {
                    Object objB3 = dzjVarD.b(f, false);
                    objB3.getClass();
                    return objB3;
                }
                Object objB4 = dzjVarD.b(f, false);
                objB4.getClass();
                float fAbs = Math.abs(fC - Math.abs(((Number) function1.invoke(Float.valueOf(Math.abs(fC - dzjVarD.c(objB4))))).floatValue()));
                if (f >= 0.0f ? f <= fAbs : Math.abs(f) >= fAbs) {
                    return objB4;
                }
            }
        }
        return obj;
    }

    public final dzj d() {
        return (dzj) ((nqw) this.l).getValue();
    }

    public final float e() {
        return this.i.g();
    }

    public final float f(float f) {
        float fE = (Float.isNaN(e()) ? 0.0f : e()) + f;
        Float fL0 = CollectionsKt.l0(d().a.values());
        float fFloatValue = fL0 != null ? fL0.floatValue() : Float.NaN;
        Float fH0 = CollectionsKt.h0(d().a.values());
        return ixr.c(fE, fFloatValue, fH0 != null ? fH0.floatValue() : Float.NaN);
    }

    public final float g() {
        if (!Float.isNaN(e())) {
            return e();
        }
        k530.f("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        return 0.0f;
    }

    public final void h(Object obj) {
        ((nqw) this.g).setValue(obj);
    }

    public final Object i(float f, yk6 yk6Var) {
        Object value = ((nqw) this.g).getValue();
        Object objC = c(g(), f, value);
        if (((Boolean) this.d.invoke(objC)).booleanValue()) {
            Object objK = p45.k(this, objC, f, yk6Var);
            return objK == vo6.COROUTINE_SUSPENDED ? objK : Unit.a;
        }
        Object objK2 = p45.k(this, value, f, yk6Var);
        return objK2 == vo6.COROUTINE_SUSPENDED ? objK2 : Unit.a;
    }

    public final boolean j(Object obj) {
        pb pbVar = new pb(this, obj, (byte) 8);
        oil oilVar = this.e.b;
        boolean zTryLock = oilVar.tryLock();
        if (!zTryLock) {
            return zTryLock;
        }
        try {
            pbVar.invoke();
            return zTryLock;
        } finally {
            oilVar.c(null);
        }
    }
}
