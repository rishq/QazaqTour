package defpackage;

import androidx.compose.foundation.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ryc {
    public static final owt a = pwt.b(16.0f);

    public static final void a(final int i, final Function0 function0, final long j, final o7l o7lVar, rk5 rk5Var, final int i2) {
        int i3;
        Function0 function1;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1660773246);
        byte b = 4;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.f(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function1 = function0;
            i3 |= wceVar.j(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.g(j) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            mx8 mx8Var = zfx.a;
            cz8 cz8Var = cz8.d;
            long jD = cz8Var.d(wceVar);
            boolean z = (i3 & 14) == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = pqw.b(new Function0() { // from class: oyc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float f;
                        int i4 = i;
                        if (i4 >= 12) {
                            f = 54.0f;
                        } else if (i4 >= 8) {
                            f = 48.0f;
                        } else {
                            f = i4 >= 1 ? 46.0f : 32.0f;
                        }
                        return new fp9(f);
                    }
                });
                wceVar.R0(objO0);
            }
            o7l o7lVarG = phw.g(phw.r(o7lVar, ((fp9) ((w5x) objO0).getValue()).b), 32.0f);
            owt owtVar = a;
            o7l o7lVarI = hzg.i(yg8.n(o7lVarG, j, owtVar), owtVar);
            if (i > 0) {
                o7lVarI = uq50.m(o7lVarI, 1.5f, jD, owtVar);
            }
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new j0b(b);
                wceVar.R0(objO1);
            }
            o7l o7lVarC = u2j.C(b.c(yhv.c(o7lVarI, false, (Function1) objO1), false, "Filter", new put(0), function1, 9), "FilterButton", wceVar);
            idu iduVarA = hdu.a(new j42(4.0f, true, new e42(jy9.p, b2)), jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.N());
            q2q q2qVarP = wceVar.P();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (i > 0) {
                wceVar.F0(-1445194940);
                vlf.u.J(dpy.f(String.valueOf(i)), ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, 1.5f, 7), null, cz8Var, viy.Size100, 0, 0, null, null, null, wceVar, 24624, 996);
                wceVar = wceVar;
                wceVar.C();
            } else {
                wceVar.F0(-1444915940);
                wceVar.C();
            }
            ofj ofjVar = ofj.p;
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(ex8.f, null, null, m8g.ExtraSmall, null, wceVar, 3120, 20);
            wceVar.z();
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: pyc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ryc.a(i, function0, j, o7lVar, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }
}
