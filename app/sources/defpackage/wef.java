package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class wef implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wef(long j, ypr yprVar) {
        this.b = (byte) 2;
        this.c = j;
        this.d = yprVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b8  */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        Object obj4;
        switch (this.b) {
            case 0:
                e1i e1iVar = (e1i) this.d;
                long j = this.c;
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar.getClass();
                wce wceVar = (wce) ((rk5) obj2);
                wceVar.F0(613247694);
                w5x w5xVarB = ub1.b(e1iVar.c() ? 0.0f : 0.5f, uq50.o0(e1iVar.c() ? 350 : 500, 0, null, 6), "", wceVar, 3072, 20);
                boolean zH = wceVar.h(e1iVar) | wceVar.e(4.0f) | wceVar.h(w5xVarB) | wceVar.g(j);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    x32 x32Var = new x32((Object) e1iVar, j, (Object) w5xVarB, (byte) 9);
                    wceVar.R0(x32Var);
                    objO0 = x32Var;
                }
                o7l o7lVarZ = yg8.z(o7lVar, (Function1) objO0);
                wceVar.w(false);
                return o7lVarZ;
            case 1:
                e4p e4pVar = (e4p) this.d;
                long j2 = this.c;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(1 & iIntValue, (iIntValue & 17) != 16)) {
                    boolean zJ = wceVar2.j(e4pVar);
                    Object objO1 = wceVar2.o0();
                    if (zJ || objO1 == qk5.a) {
                        pgp pgpVar = new pgp(0, e4pVar, e4p.class, "onTripAssistantBannerClick", "onTripAssistantBannerClick()V", 0, (byte) 16);
                        wceVar2.R0(pgpVar);
                        objO1 = pgpVar;
                    }
                    o7l o7lVarN = yg8.n(l7l.b, j2, bb20.k);
                    zfx.b.getClass();
                    r9j.C(0, wceVar2, ut3.G0(o7lVarN, y29.G, y29.D), (Function0) ((dfh) objO1));
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                long j3 = this.c;
                ypr yprVar = (ypr) this.d;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).i(zBooleanValue) ? 4 : 2;
                }
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    l7l l7lVar = l7l.b;
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    mok mokVarC = rj3.c(jy9.g, false);
                    int iQ0 = al6.q0(wceVar3);
                    q2q q2qVarP = wceVar3.p();
                    o7l o7lVarF = e78.F(wceVar3, o7lVarD);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, mokVarC, ik5.g);
                    h7z.f(wceVar3, q2qVarP, ik5.f);
                    wa1 wa1Var = ik5.j;
                    if (wceVar3.S || !Intrinsics.f(wceVar3.o0(), Integer.valueOf(iQ0))) {
                        u.z(iQ0, wceVar3, iQ0, wa1Var);
                    }
                    h7z.f(wceVar3, o7lVarF, ik5.d);
                    float f = upr.b;
                    float f2 = upr.c;
                    float f3 = (f + f2) * 2.0f;
                    if (zBooleanValue) {
                        wceVar3.F0(-1916589279);
                        mgr.b(phw.n(l7lVar, f3), j3, f2, 0L, 0, wceVar3, 390, 24);
                        wceVar3.w(false);
                    } else {
                        wceVar3.F0(-1916362142);
                        upr.a(yprVar, j3, phw.n(l7lVar, f3), wceVar3, 384);
                        wceVar3.w(false);
                    }
                    wceVar3.w(true);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                qsv qsvVar = (qsv) this.d;
                long j4 = this.c;
                lbr lbrVar = (lbr) obj;
                long jLongValue = ((Long) obj2).longValue();
                xsv xsvVar = (xsv) obj3;
                lbrVar.getClass();
                xsvVar.getClass();
                Object obj5 = qsvVar.s;
                synchronized (obj5) {
                    try {
                        if (lbrVar == lbr.FOREGROUND) {
                            f620 f620VarE = qsvVar.e();
                            d620 d620Var = f620VarE instanceof d620 ? (d620) f620VarE : null;
                            if (d620Var == null || jLongValue - d620Var.g < j4) {
                                obj4 = obj5;
                            } else {
                                obj4 = obj5;
                                try {
                                    qsvVar.k(new d620(d620Var.a, d620Var.b, d620Var.c, d620Var.d, d620Var.e, d620Var.f, jLongValue, d620Var.h));
                                } catch (Throwable th) {
                                    th = th;
                                    throw th;
                                }
                            }
                        } else {
                            obj4 = obj5;
                        }
                        qsvVar.s();
                        isa isaVarK = qsvVar.b.K(lbrVar, xsvVar);
                        return isaVarK;
                    } catch (Throwable th2) {
                        th = th2;
                        obj4 = obj5;
                    }
                }
                break;
            default:
                eny enyVar = (eny) this.d;
                long j5 = this.c;
                ((Integer) obj3).getClass();
                ((o7l) obj).getClass();
                wce wceVar4 = (wce) ((rk5) obj2);
                wceVar4.F0(1912111477);
                float fX0 = ((j39) wceVar4.n(lm5.h)).x0(2.0f);
                l7l l7lVar2 = l7l.b;
                boolean zJ2 = wceVar4.j(enyVar) | wceVar4.g(j5) | wceVar4.e(fX0);
                Object objO2 = wceVar4.o0();
                if (zJ2 || objO2 == qk5.a) {
                    objO2 = new z7l(enyVar, j5, fX0);
                    wceVar4.R0(objO2);
                }
                o7l o7lVarX = yg8.x(l7lVar2, (Function1) objO2);
                wceVar4.w(false);
                return o7lVarX;
        }
    }

    public /* synthetic */ wef(Object obj, long j, byte b) {
        this.b = b;
        this.d = obj;
        this.c = j;
    }
}
