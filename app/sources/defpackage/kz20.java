package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kz20 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kz20(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                t2j.C((x8g) obj4, (apy) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                x2j.C((d030) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                Function0 function0 = (Function0) obj4;
                w5x w5xVar = (w5x) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    t330 t330Var = (t330) w5xVar.getValue();
                    if (Intrinsics.f(t330Var, r330.a)) {
                        wceVar.F0(-1286784252);
                        f6j.w(0, wceVar, null, function0);
                        wceVar.w(false);
                    } else {
                        if (!(t330Var instanceof s330)) {
                            throw yjx.p(wceVar, -1286786661, false);
                        }
                        wceVar.F0(-1286781591);
                        f6j.x((s330) t330Var, function0, null, wceVar, 0);
                        wceVar.w(false);
                    }
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                Function0 function1 = (Function0) obj4;
                gh5 gh5Var = (gh5) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    l7l l7lVar = l7l.b;
                    o7l o7lVarZ = o41.Z(phw.d(l7lVar, 1.0f));
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarZ);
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
                    vlf vlfVar = vlf.j;
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    bx8 bx8Var = bx8.D;
                    String strD0 = uq50.d0(wceVar2, R.string.close_button_content_description);
                    String strD1 = uq50.d0(wceVar2, R.string.button_back_on_click_label);
                    a8g a8gVar = a8g.SMALL;
                    y7g y7gVar = y7g.b;
                    zfx.b.getClass();
                    vlfVar.x(bx8Var, strD0, strD1, ut3.F0(l7lVar, y29.E), false, a8gVar, null, y7gVar, function1, wceVar2, 12779520, 80);
                    gh5Var.invoke(fk3.a, wceVar2, 6);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ kz20(Function0 function0, Object obj, byte b) {
        this.b = b;
        this.c = function0;
        this.d = obj;
    }
}
