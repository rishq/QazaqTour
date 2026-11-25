package defpackage;

import androidx.compose.runtime.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qky implements d4e {
    public final /* synthetic */ Function2 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ mr8 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Function2 g;
    public final /* synthetic */ rwv h;
    public final /* synthetic */ uly i;
    public final /* synthetic */ Function2 j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ aso l;
    public final /* synthetic */ Function2 m;

    public qky(Function2 function2, String str, mr8 mr8Var, boolean z, boolean z2, lgl lglVar, Function2 function3, rwv rwvVar, uly ulyVar, Function2 function4, boolean z3, aso asoVar, boolean z4, Function2 function5) {
        this.b = function2;
        this.c = str;
        this.d = mr8Var;
        this.e = z;
        this.f = z2;
        this.g = function3;
        this.h = rwvVar;
        this.i = ulyVar;
        this.j = function4;
        this.k = z3;
        this.l = asoVar;
        this.m = function5;
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        int i;
        gh5 gh5Var;
        long j;
        long j2;
        gh5 gh5VarK;
        float fFloatValue = ((Number) obj).floatValue();
        long j3 = ((vz4) obj2).a;
        long j4 = ((vz4) obj3).a;
        final float fFloatValue2 = ((Number) obj4).floatValue();
        rk5 rk5Var = (rk5) obj5;
        int iIntValue = ((Number) obj6).intValue();
        if ((iIntValue & 6) == 0) {
            i = (((wce) rk5Var).e(fFloatValue) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= ((wce) rk5Var).g(j3) ? 32 : 16;
        }
        if ((iIntValue & 384) == 0) {
            i |= ((wce) rk5Var).g(j4) ? 256 : 128;
        }
        if ((iIntValue & 3072) == 0) {
            i |= ((wce) rk5Var).e(fFloatValue2) ? 2048 : 1024;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(i & 1, (i & 9363) != 9362)) {
            wceVar.F0(986681709);
            wceVar.C();
            final Function2 function2 = this.b;
            final boolean z = this.e;
            final mr8 mr8Var = this.d;
            if (function2 == null || this.c.length() != 0 || fFloatValue2 <= 0.0f) {
                wceVar.F0(988093542);
                wceVar.C();
                gh5Var = null;
            } else {
                wceVar.F0(987666549);
                gh5 gh5VarK2 = szr.K(-426706263, wceVar, new y3e() { // from class: mky
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj7, Object obj8, Object obj9) {
                        o7l o7lVar = (o7l) obj7;
                        rk5 rk5Var2 = (rk5) obj8;
                        int iIntValue2 = ((Integer) obj9).intValue();
                        if ((iIntValue2 & 6) == 0) {
                            iIntValue2 |= ((wce) rk5Var2).h(o7lVar) ? 4 : 2;
                        }
                        wce wceVar2 = (wce) rk5Var2;
                        if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                            o7l o7lVarK = a930.k(o7lVar, fFloatValue2);
                            mok mokVarC = rj3.c(jy9.c, false);
                            int iQ0 = al6.q0(wceVar2);
                            q2q q2qVarP = wceVar2.P();
                            o7l o7lVarF = e78.F(wceVar2, o7lVarK);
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
                            wceVar2.F0(264799724);
                            mr8 mr8Var2 = mr8Var;
                            uhl uhlVarN0 = al6.N0(new vz4(z ? mr8Var2.t : mr8Var2.u), wceVar2);
                            wceVar2.C();
                            a930.d(((vz4) uhlVarN0.getValue()).a, ((q510) wceVar2.n(r510.b)).g, function2, wceVar2, 0, 4);
                            wceVar2.z();
                        } else {
                            wceVar2.w0();
                        }
                        return Unit.a;
                    }
                });
                wceVar.C();
                gh5Var = gh5VarK2;
            }
            wceVar.F0(-1519634405);
            boolean z2 = this.f;
            if (z) {
                j = z2 ? mr8Var.k : mr8Var.i;
            } else {
                j = mr8Var.j;
            }
            uhl uhlVarN0 = al6.N0(new vz4(j), wceVar);
            wceVar.C();
            long j5 = ((vz4) uhlVarN0.getValue()).a;
            wceVar.F0(988282301);
            wceVar.C();
            wceVar.F0(1383318157);
            if (z) {
                j2 = z2 ? mr8Var.n : mr8Var.l;
            } else {
                j2 = mr8Var.m;
            }
            uhl uhlVarN1 = al6.N0(new vz4(j2), wceVar);
            wceVar.C();
            final long j6 = ((vz4) uhlVarN1.getValue()).a;
            final Function2 function3 = this.g;
            if (function3 == null) {
                wceVar.F0(988575964);
                wceVar.C();
                gh5VarK = null;
            } else {
                wceVar.F0(988575965);
                gh5VarK = szr.K(262889693, wceVar, new Function2() { // from class: nky
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj7, Object obj8) {
                        rk5 rk5Var2 = (rk5) obj7;
                        int iIntValue2 = ((Integer) obj8).intValue();
                        wce wceVar2 = (wce) rk5Var2;
                        if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                            a930.d(j6, null, function3, wceVar2, 0, 6);
                        } else {
                            wceVar2.w0();
                        }
                        return Unit.a;
                    }
                });
                wceVar.C();
            }
            wceVar.F0(-1423938813);
            uhl uhlVarN2 = al6.N0(new vz4(mr8Var.o), wceVar);
            wceVar.C();
            o7l o7lVarN = yg8.n(l7l.b, ((vz4) uhlVarN2.getValue()).a, this.h);
            int i2 = pky.a[this.i.ordinal()];
            if (i2 == 1) {
                wceVar.F0(988856360);
                j740.m(o7lVarN, this.j, null, gh5Var, null, gh5VarK, this.k, fFloatValue, this.l, wceVar, 29360128 & (i << 21));
                wceVar.C();
            } else {
                if (i2 != 2) {
                    wceVar.F0(1971561250);
                    wceVar.C();
                    k530.a();
                    return null;
                }
                wceVar.F0(989436742);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = b.d(new bhw(0L), vlf.t);
                    wceVar.R0(objO0);
                }
                uhl uhlVar = (uhl) objO0;
                gh5 gh5VarK3 = szr.K(-1107746014, wceVar, new oq3(uhlVar, this.l, this.m, (byte) 3));
                boolean z3 = (i & 14) == 4;
                Object objO1 = wceVar.o0();
                if (z3 || objO1 == pk5Var) {
                    objO1 = new oky(fFloatValue, uhlVar, (byte) 0);
                    wceVar.R0(objO1);
                }
                gh5 gh5Var2 = gh5VarK;
                gh5 gh5Var3 = gh5Var;
                reo.b(o7lVarN, this.j, gh5Var3, null, null, gh5Var2, this.k, fFloatValue, (Function1) objO1, gh5VarK3, this.l, wceVar, ((i << 21) & 29360128) | 805306368);
                wceVar.C();
            }
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }
}
