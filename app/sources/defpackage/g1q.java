package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g1q implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ k1q c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ Function0 h;
    public final /* synthetic */ Function1 i;

    public /* synthetic */ g1q(k1q k1qVar, Function0 function0, Function1 function1, Function0 function2, Function0 function3, Function0 function4, Function1 function5, int i) {
        this.c = k1qVar;
        this.d = function0;
        this.e = function1;
        this.f = function2;
        this.g = function3;
        this.h = function4;
        this.i = function5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    zfx.b.getClass();
                    o7l o7lVarF0 = ut3.F0(l7l.b, y29.G);
                    x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarF0);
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
                    h1q.h(0, wceVar, null, this.d);
                    k1q k1qVar = this.c;
                    if (k1qVar == null) {
                        wceVar.F0(490804004);
                        h1q.k(null, wceVar, 0);
                        wceVar.w(false);
                    } else if (k1qVar.a.b.isEmpty()) {
                        wceVar.F0(490807160);
                        vlf.u.C(new bpy(R.string.permit_trip_date_unavailable), tiy.Size200, null, null, null, o29.d, 0, 0, null, wceVar, 48, 0, 988);
                        wceVar = wceVar;
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1964578700);
                        h1q.b(k1qVar, this.e, this.f, this.g, null, wceVar, 0);
                        wceVar = wceVar;
                        h1q.f(k1qVar.c, this.h, this.i, null, wceVar, 0);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                h1q.e(this.c, this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ g1q(Function0 function0, k1q k1qVar, Function1 function1, Function0 function2, Function0 function3, Function0 function4, Function1 function5) {
        this.d = function0;
        this.c = k1qVar;
        this.e = function1;
        this.f = function2;
        this.g = function3;
        this.h = function4;
        this.i = function5;
    }
}
