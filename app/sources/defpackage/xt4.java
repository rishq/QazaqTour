package defpackage;

import com.alltrails.alltrails.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xt4 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ b4e f;

    public /* synthetic */ xt4(o7l o7lVar, float f, boolean z, Function0 function0) {
        this.e = o7lVar;
        this.d = f;
        this.c = z;
        this.f = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        b4e b4eVar = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                List list = (List) obj3;
                oy5 oy5Var = (oy5) b4eVar;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    wceVar.F0(-1785297307);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        p9q.b((ex4) it.next(), this.d, oy5Var, wceVar, 0);
                    }
                    wceVar.w(false);
                    if (this.c) {
                        wceVar.F0(490632714);
                        qw2 qw2Var = qw2.Small;
                        qw2Var.getClass();
                        o7l o7lVarI = hzg.i(phw.n(l7l.b, qw2Var.m634getImageSizeD9Ej5fM()), pwt.a);
                        mx8 mx8Var = zfx.a;
                        kf60.a(0, wceVar, yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), oy5Var);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(490799277);
                        wceVar.w(false);
                    }
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                cd2.f(this.c, (ufx) obj3, this.d, (gh5) b4eVar, (rk5) obj, p45.i0(3079));
                break;
            case 2:
                o7l o7lVar = (o7l) obj3;
                Function0 function0 = (Function0) b4eVar;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o7l o7lVarJ0 = ut3.J0(fk3.a.a(o7lVar, jy9.j), 12.0f, 0.0f, 12.0f, this.d, 2);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarJ0);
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
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    fb20 fb20Var = fb20.d;
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    fb20Var.v(ex8.l, uq50.d0(wceVar2, R.string.map), this.c, null, function0, null, null, a9g.b, zy4.SMALL, false, 0.0f, yx8.d, wceVar2, 113246208, 3688);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                gfj.q(this.c, (gm10) obj3, (Function0) b4eVar, this.d, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ xt4(List list, boolean z, oy5 oy5Var, float f) {
        this.e = list;
        this.c = z;
        this.f = oy5Var;
        this.d = f;
    }

    public /* synthetic */ xt4(boolean z, ufx ufxVar, float f, gh5 gh5Var, int i) {
        this.c = z;
        this.e = ufxVar;
        this.d = f;
        this.f = gh5Var;
    }

    public /* synthetic */ xt4(boolean z, gm10 gm10Var, Function0 function0, float f, int i) {
        this.c = z;
        this.e = gm10Var;
        this.f = function0;
        this.d = f;
    }
}
