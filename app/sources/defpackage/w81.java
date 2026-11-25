package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w81 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ w81(i9f i9fVar, boolean z, long j, Function0 function0, Function1 function1, int i) {
        this.e = i9fVar;
        this.c = z;
        this.d = j;
        this.f = function0;
        this.g = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                zj20 zj20Var = (zj20) obj5;
                final o7l o7lVar = (o7l) obj4;
                final g2o g2oVar = (g2o) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    cor corVarA = lm5.t.a(zj20Var);
                    final long j = this.d;
                    final boolean z = this.c;
                    isg.b(corVarA, szr.K(1260045569, wceVar, new Function2() { // from class: y81
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj6, Object obj7) {
                            rk5 rk5Var2 = (rk5) obj6;
                            int iIntValue2 = ((Integer) obj7).intValue();
                            final byte b2 = 1;
                            final byte b3 = 0;
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                long j2 = j;
                                boolean z2 = z;
                                o7l o7lVar2 = o7lVar;
                                final g2o g2oVar2 = g2oVar;
                                pk5 pk5Var = qk5.a;
                                if (j2 != 9205357640488583168L) {
                                    wceVar2.F0(3458246);
                                    i42 i42Var = z2 ? zi3.b : zi3.a;
                                    o7l o7lVarM = phw.m(o7lVar2, ip9.b(j2), ip9.a(j2), 0.0f, 0.0f, 12);
                                    idu iduVarA = hdu.a(i42Var, jy9.l, wceVar2, 0);
                                    int iHashCode = Long.hashCode(wceVar2.T);
                                    q2q q2qVarP = wceVar2.p();
                                    o7l o7lVarF = e78.F(wceVar2, o7lVarM);
                                    jk5.j0.getClass();
                                    vuh vuhVar = ik5.b;
                                    wceVar2.J0();
                                    if (wceVar2.S) {
                                        wceVar2.o(vuhVar);
                                    } else {
                                        wceVar2.U0();
                                    }
                                    h7z.f(wceVar2, iduVarA, ik5.g);
                                    h7z.f(wceVar2, q2qVarP, ik5.f);
                                    h7z.f(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                                    h7z.e(wceVar2, ik5.k);
                                    h7z.f(wceVar2, o7lVarF, ik5.d);
                                    boolean zJ = wceVar2.j(g2oVar2);
                                    Object objO0 = wceVar2.o0();
                                    if (zJ || objO0 == pk5Var) {
                                        objO0 = new Function0() { // from class: z81
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                byte b4 = b3;
                                                g2o g2oVar3 = g2oVar2;
                                                switch (b4) {
                                                    case 0:
                                                        return Boolean.valueOf((9223372034707292159L & g2oVar3.a()) != 9205357640488583168L);
                                                    default:
                                                        return Boolean.valueOf((9223372034707292159L & g2oVar3.a()) != 9205357640488583168L);
                                                }
                                            }
                                        };
                                        wceVar2.R0(objO0);
                                    }
                                    coj.q(6, wceVar2, l7l.b, (Function0) objO0, z2);
                                    wceVar2.w(true);
                                    wceVar2.w(false);
                                } else {
                                    wceVar2.F0(4389176);
                                    boolean zJ2 = wceVar2.j(g2oVar2);
                                    Object objO1 = wceVar2.o0();
                                    if (zJ2 || objO1 == pk5Var) {
                                        objO1 = new Function0() { // from class: z81
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                byte b4 = b2;
                                                g2o g2oVar3 = g2oVar2;
                                                switch (b4) {
                                                    case 0:
                                                        return Boolean.valueOf((9223372034707292159L & g2oVar3.a()) != 9205357640488583168L);
                                                    default:
                                                        return Boolean.valueOf((9223372034707292159L & g2oVar3.a()) != 9205357640488583168L);
                                                }
                                            }
                                        };
                                        wceVar2.R0(objO1);
                                    }
                                    coj.q(0, wceVar2, o7lVar2, (Function0) objO1, z2);
                                    wceVar2.w(false);
                                }
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar, 56);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                z0v.o((i9f) obj5, this.c, this.d, (Function0) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ w81(zj20 zj20Var, long j, boolean z, o7l o7lVar, g2o g2oVar) {
        this.e = zj20Var;
        this.d = j;
        this.c = z;
        this.f = o7lVar;
        this.g = g2oVar;
    }
}
