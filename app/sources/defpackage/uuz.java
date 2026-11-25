package defpackage;

import androidx.compose.foundation.b;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class uuz {
    static {
        mx8 mx8Var = zfx.a;
        mx8 mx8Var2 = zfx.a;
        mx8Var2.getClass();
        mx8 mx8Var3 = mx8.a;
        mx8Var2.getClass();
        mx8Var2.getClass();
    }

    public static final void a(final da00 da00Var, final boz bozVar, final o7l o7lVar, rk5 rk5Var, final int i) {
        f6s f6sVarE;
        Function2 function2;
        x5y x5yVar;
        jy9 jy9Var = jy9.t;
        da00Var.getClass();
        List list = da00Var.b;
        bozVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(170844836);
        int i2 = 2;
        float f = 24.0f;
        int i3 = i | (wceVar.h(da00Var) ? 4 : 2) | (wceVar.e(24.0f) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        boolean z = false;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            if (list.isEmpty()) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b = 0;
                function2 = new Function2(da00Var, bozVar, o7lVar, i, b) { // from class: tuz
                    public final /* synthetic */ byte b;
                    public final /* synthetic */ da00 c;
                    public final /* synthetic */ boz d;
                    public final /* synthetic */ o7l e;

                    {
                        this.b = b;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b2 = this.b;
                        rk5 rk5Var2 = (rk5) obj;
                        ((Integer) obj2).getClass();
                        switch (b2) {
                            case 0:
                                uuz.a(this.c, this.d, this.e, rk5Var2, p45.i0(49));
                                break;
                            default:
                                uuz.a(this.c, this.d, this.e, rk5Var2, p45.i0(49));
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                bx8 bx8Var = bx8.z;
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    jxw jxwVar = new jxw(0, bozVar, boz.class, "onViewed", "onViewed()V", 0, (byte) 25);
                    wceVar.R0(jxwVar);
                    objO0 = jxwVar;
                }
                Throwable th = null;
                o7l o7lVarC = oy2.C(o7lVar, null, (Function0) ((dfh) objO0));
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarC);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                l7l l7lVar = l7l.b;
                boolean z2 = false;
                pk5 pk5Var2 = pk5Var;
                jy9Var.C(ut3.H0(l7lVar, 24.0f, 0.0f, 2), null, 0.0f, wceVar, 0, 6);
                wceVar.F0(-1250414348);
                int i4 = 0;
                for (Object obj : list) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        Throwable th2 = th;
                        iz4.p();
                        throw th2;
                    }
                    p900 p900Var = (p900) obj;
                    e0t e0tVar = e0t.u;
                    boolean zF = wceVar.f(i4) | wceVar.h(p900Var);
                    Object objO1 = wceVar.o0();
                    if (zF || objO1 == pk5Var2) {
                        objO1 = new ura(bozVar, i4, p900Var, (byte) 7);
                        wceVar.R0(objO1);
                    }
                    Function0 function0 = (Function0) objO1;
                    pk5 pk5Var3 = pk5Var2;
                    o7l o7lVarC2 = b.c(l7lVar, false, null, null, function0, 15);
                    cpy cpyVar = p900Var.c;
                    cpy cpyVar2 = p900Var.d;
                    if (p900Var.f) {
                        wceVar.F0(-2092259727);
                        x8g x8gVar = p900Var.a;
                        e9g e9gVar = p900Var.b;
                        m8g m8gVar = m8g.Small;
                        mx8 mx8Var2 = zfx.a;
                        o7l o7lVarN = yg8.n(l7lVar, vy8.d.d(wceVar), pwt.a);
                        zfx.b.getClass();
                        x5yVar = new x5y(x8gVar, e9gVar, ut3.F0(phw.n(o7lVarN, y29.H), y29.C), m8gVar, null, 48);
                        wceVar.w(z);
                    } else {
                        wceVar.F0(-2091924989);
                        wceVar.w(z);
                        x5yVar = new x5y(p900Var.a, p900Var.b, null, null, null, 60);
                    }
                    wce wceVar2 = wceVar;
                    e0tVar.e(cpyVar, x5yVar, o7lVarC2, 0, cpyVar2, bx8Var, null, null, wceVar2, 0, 424);
                    th = null;
                    z = z;
                    i2 = 2;
                    l7lVar = l7lVar;
                    pk5Var2 = pk5Var3;
                    f = 24.0f;
                    wceVar = wceVar2;
                    i4 = i5;
                    z2 = false;
                }
                int i6 = i2;
                wce wceVar3 = wceVar;
                wceVar3.w(z);
                wceVar = wceVar3;
                jy9Var.C(ut3.H0(l7lVar, f, 0.0f, i6), null, 0.0f, wceVar, 0, 6);
                wceVar.w(true);
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b2 = 1;
            function2 = new Function2(da00Var, bozVar, o7lVar, i, b2) { // from class: tuz
                public final /* synthetic */ byte b;
                public final /* synthetic */ da00 c;
                public final /* synthetic */ boz d;
                public final /* synthetic */ o7l e;

                {
                    this.b = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    byte b3 = this.b;
                    rk5 rk5Var2 = (rk5) obj2;
                    ((Integer) obj3).getClass();
                    switch (b3) {
                        case 0:
                            uuz.a(this.c, this.d, this.e, rk5Var2, p45.i0(49));
                            break;
                        default:
                            uuz.a(this.c, this.d, this.e, rk5Var2, p45.i0(49));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }
}
