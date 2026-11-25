package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g81 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g81(zy zyVar, Function0 function0, fwq fwqVar, gh5 gh5Var, int i) {
        super(2);
        this.h = (byte) 0;
        this.j = zyVar;
        this.k = function0;
        this.l = fwqVar;
        this.i = gh5Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object objJ0;
        y3e y3eVar;
        byte b = this.h;
        Object obj3 = this.i;
        Object obj4 = this.l;
        Object obj5 = this.k;
        Object obj6 = this.j;
        byte b2 = 0;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                o81.b((zy) obj6, (Function0) obj5, (fwq) obj4, (gh5) obj3, (rk5) obj, p45.i0(28033));
                return Unit.a;
            case 1:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Number) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    pp00 pp00Var = (pp00) obj6;
                    hz6 hz6Var = new hz6((u2d) obj5, b2);
                    o210 o210Var = szr.e;
                    boolean zI = pp00Var.i();
                    df1 df1Var = pp00Var.a;
                    pk5 pk5Var = qk5.a;
                    if (zI) {
                        wceVar.F0(1666827533);
                        wceVar.w(false);
                        objJ0 = df1Var.j0();
                    } else {
                        wceVar.F0(1666573488);
                        boolean zH = wceVar.h(pp00Var);
                        objJ0 = wceVar.o0();
                        if (zH || objJ0 == pk5Var) {
                            wpw wpwVarV = eo1.v();
                            Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
                            wpw wpwVarC = eo1.C(wpwVarV);
                            try {
                                Object objJ1 = df1Var.j0();
                                eo1.H(wpwVarV, wpwVarC, function1E);
                                wceVar.R0(objJ1);
                                objJ0 = objJ1;
                            } catch (Throwable th) {
                                eo1.H(wpwVarV, wpwVarC, function1E);
                                throw th;
                            }
                        }
                        wceVar.w(false);
                    }
                    wceVar.F0(1378811975);
                    float f = Intrinsics.f(objJ0, obj4) ? 1.0f : 0.0f;
                    wceVar.w(false);
                    Float fValueOf = Float.valueOf(f);
                    boolean zH2 = wceVar.h(pp00Var);
                    Object objO0 = wceVar.o0();
                    if (zH2 || objO0 == pk5Var) {
                        objO0 = pqw.b(new iz6(pp00Var, (byte) 0));
                        wceVar.R0(objO0);
                    }
                    Object value = ((w5x) objO0).getValue();
                    wceVar.F0(1378811975);
                    float f2 = Intrinsics.f(value, obj4) ? 1.0f : 0.0f;
                    wceVar.w(false);
                    Float fValueOf2 = Float.valueOf(f2);
                    boolean zH3 = wceVar.h(pp00Var);
                    Object objO1 = wceVar.o0();
                    if (zH3 || objO1 == pk5Var) {
                        objO1 = pqw.b(new iz6(pp00Var, (byte) 1));
                        wceVar.R0(objO1);
                    }
                    ip00 ip00VarR = hzg.r(pp00Var, fValueOf, fValueOf2, (u2d) hz6Var.invoke(((w5x) objO1).getValue(), wceVar, 0), o210Var, wceVar, 0);
                    boolean zH4 = wceVar.h(ip00VarR);
                    Object objO2 = wceVar.o0();
                    if (zH4 || objO2 == pk5Var) {
                        objO2 = new gp(ip00VarR, (byte) 16);
                        wceVar.R0(objO2);
                    }
                    o7l o7lVarZ = ln1.Z(l7l.b, (Function1) objO2);
                    gh5 gh5Var = (gh5) obj3;
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarZ);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    gh5Var.invoke(obj4, wceVar, 0);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var2 = (rk5) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.W()) {
                        wceVar2.w0();
                    } else {
                        qri.d((o5o) ((uhl) obj6).getValue(), (s5o) ((uhl) obj5).getValue(), rk5Var2, 72);
                        ((Function2) ((uhl) obj4).getValue()).invoke(rk5Var2, 0);
                        y3eVar = (y3e) ((uhl) obj3).getValue();
                        if (y3eVar != null) {
                            y3eVar.invoke(gik.a, rk5Var2, 6);
                        }
                    }
                } else {
                    qri.d((o5o) ((uhl) obj6).getValue(), (s5o) ((uhl) obj5).getValue(), rk5Var2, 72);
                    ((Function2) ((uhl) obj4).getValue()).invoke(rk5Var2, 0);
                    y3eVar = (y3e) ((uhl) obj3).getValue();
                    if (y3eVar != null) {
                        y3eVar.invoke(gik.a, rk5Var2, 6);
                    }
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g81(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        super(2);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.i = obj4;
    }
}
