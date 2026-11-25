package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tl implements y3e {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ tl(Function0 function0, boolean z) {
        this.c = function0;
        this.d = z;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        boolean z = this.d;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, l7l.b);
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
                    zfx.b.getClass();
                    sao.n(!z, this.c, y29.G, null, wceVar, 6, 8);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                wce wceVar2 = (wce) ((rk5) obj2);
                wceVar2.F0(-196777734);
                long j = ((boy) wceVar2.n(coy.a)).a;
                boolean zG = wceVar2.g(j);
                Function0 function0 = this.c;
                boolean zH = zG | wceVar2.h(function0) | wceVar2.i(z);
                Object objO0 = wceVar2.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new b91(j, function0, z);
                    wceVar2.R0(objO0);
                }
                o7l o7lVarY = yg8.y(o7lVar, (Function1) objO0);
                wceVar2.w(false);
                return o7lVarY;
        }
    }

    public /* synthetic */ tl(boolean z, Function0 function0) {
        this.d = z;
        this.c = function0;
    }
}
