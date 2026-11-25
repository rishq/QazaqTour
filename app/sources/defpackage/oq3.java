package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oq3 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function2 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ oq3(uhl uhlVar, aso asoVar, Function2 function2, byte b) {
        this.b = b;
        this.d = uhlVar;
        this.e = asoVar;
        this.c = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = 0;
        Function2 function2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                uhl uhlVar = (uhl) obj4;
                aso asoVar = (aso) obj3;
                gh5 gh5Var = (gh5) function2;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    isg.b(ka6.a.a(Float.valueOf(vz4.d(((vz4) uhlVar.getValue()).a))), szr.K(-869936862, wceVar, new qq3(asoVar, gh5Var, b2)), wceVar, 56);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                cn3.f((o7l) obj4, (lly) obj3, (gh5) function2, (rk5) obj, p45.i0(385));
                break;
            case 2:
                ((Integer) obj2).getClass();
                a930.f((nml) obj4, (eju) obj3, (gh5) function2, (rk5) obj, p45.i0(385));
                break;
            default:
                uhl uhlVar2 = (uhl) obj4;
                final aso asoVar2 = (aso) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o7l o7lVarH = hzg.H(l7l.b, "border");
                    final long j = ((bhw) uhlVar2.getValue()).a;
                    int i = reo.a;
                    o7l o7lVarZ = yg8.z(o7lVarH, new Function1() { // from class: meo
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            float fIntBitsToFloat;
                            dvh dvhVar = (dvh) obj5;
                            long j2 = j;
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 >> 32));
                            if (fIntBitsToFloat2 > 0.0f) {
                                float fX0 = dvhVar.x0(4.0f);
                                m74 m74Var = dvhVar.b;
                                float fX1 = dvhVar.x0(asoVar2.b(dvhVar.getLayoutDirection())) - fX0;
                                float fIntBitsToFloat3 = (fX0 * 2.0f) + fIntBitsToFloat2 + fX1;
                                huh layoutDirection = dvhVar.getLayoutDirection();
                                int[] iArr = qeo.a;
                                if (iArr[layoutDirection.ordinal()] == 1) {
                                    fIntBitsToFloat = Float.intBitsToFloat((int) (m74Var.e() >> 32)) - fIntBitsToFloat3;
                                } else {
                                    fIntBitsToFloat = fX1 < 0.0f ? 0.0f : fX1;
                                }
                                float f = fIntBitsToFloat;
                                if (iArr[dvhVar.getLayoutDirection().ordinal()] == 1) {
                                    fIntBitsToFloat3 = Float.intBitsToFloat((int) (m74Var.e() >> 32)) - (fX1 >= 0.0f ? fX1 : 0.0f);
                                }
                                float f2 = fIntBitsToFloat3;
                                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L));
                                float f3 = (-fIntBitsToFloat4) / 2.0f;
                                float f4 = fIntBitsToFloat4 / 2.0f;
                                rt60 rt60Var = m74Var.c;
                                long jO = rt60Var.o();
                                rt60Var.k().q();
                                try {
                                    ((s0f) rt60Var.b).m(f, f3, f2, f4, 0);
                                    dvhVar.a();
                                } finally {
                                    u.D(rt60Var, jO);
                                }
                            } else {
                                dvhVar.a();
                            }
                            return Unit.a;
                        }
                    });
                    mok mokVarC = rj3.c(jy9.c, true);
                    int iQ0 = al6.q0(wceVar2);
                    q2q q2qVarP = wceVar2.P();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarZ);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.U()) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, mokVarC, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    wa1 wa1Var = ik5.j;
                    if (wceVar2.U() || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                        u.z(iQ0, wceVar2, iQ0, wa1Var);
                    }
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    if (function2 == null) {
                        wceVar2.F0(-1295979683);
                    } else {
                        wceVar2.F0(235288868);
                        function2.invoke(wceVar2, 0);
                    }
                    wceVar2.C();
                    wceVar2.z();
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ oq3(Object obj, Object obj2, gh5 gh5Var, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = gh5Var;
    }
}
