package defpackage;

import java.util.HashSet;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d1 implements Function2 {
    public static final d1 c = new d1(0);
    public static final d1 d = new d1(1);
    public static final d1 e = new d1(2);
    public static final d1 f = new d1(3);
    public static final d1 g = new d1(4);
    public static final d1 h = new d1(5);
    public static final d1 i = new d1(6);
    public final /* synthetic */ byte b;

    public /* synthetic */ d1(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ah1 ah1Var = (ah1) obj;
                dvk dvkVar = (dvk) obj2;
                ah1Var.getClass();
                dvkVar.getClass();
                return ah1Var.c.get(dvkVar);
            case 1:
                ah1 ah1Var2 = (ah1) obj;
                dvk dvkVar2 = (dvk) obj2;
                ah1Var2.getClass();
                dvkVar2.getClass();
                return ah1Var2.b.get(dvkVar2);
            case 2:
                return Boolean.FALSE;
            case 3:
                cuk cukVar = (cuk) obj;
                emr emrVar = (emr) obj2;
                HashSet hashSet = ieh.e;
                cukVar.getClass();
                emrVar.getClass();
                return cukVar.g(emrVar, true);
            case 4:
                cuk cukVar2 = (cuk) obj;
                emr emrVar2 = (emr) obj2;
                int i2 = tfh.e;
                cukVar2.getClass();
                emrVar2.getClass();
                return cukVar2.g(emrVar2, true);
            case 5:
                o7l o7lVar = (o7l) obj;
                long j = ((vz4) obj2).a;
                o7lVar.getClass();
                return yg8.n(o7lVar, j, bb20.k);
            case 6:
                o7l o7lVar2 = (o7l) obj;
                long j2 = ((vz4) obj2).a;
                o7lVar2.getClass();
                return yg8.n(o7lVar2, j2, bb20.k);
            case 7:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Number) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar.F0(690531395);
                    wceVar.w(false);
                    ci5.a.invoke(wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 8:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o7l o7lVarG0 = ut3.G0(phw.e(l7l.b, 1.0f), 8.0f, 2.0f);
                    gh5 gh5Var = ci5.a;
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iQ0 = al6.q0(wceVar2);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarG0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, mokVarC, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    wa1 wa1Var = ik5.j;
                    if (wceVar2.S || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                        u.z(iQ0, wceVar2, iQ0, wa1Var);
                    }
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    zx.c(szr.K(-1975681962, wceVar2, new d1((byte) 7)), wceVar2, 438);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            default:
                return new Pair((cw3) obj, (cw3) obj2);
        }
    }
}
