package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qhp implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ fdi e;

    public /* synthetic */ qhp(String str, Function1 function1, fdi fdiVar) {
        this.c = str;
        this.d = function1;
        this.e = fdiVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        fdi fdiVar = this.e;
        Function1 function1 = this.d;
        String str = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    x05 x05VarA = v05.a(new j42(yg8.w(wceVar, R.dimen.space_300), true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
                    h7z.f(wceVar, x05VarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    vlf vlfVar = vlf.u;
                    woy woyVar = new woy(str);
                    uiy uiyVar = uiy.Size100;
                    mx8 mx8Var = zfx.a;
                    l29 l29Var = l29.d;
                    boolean zH = wceVar.h(function1);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (zH || objO0 == pk5Var) {
                        objO0 = new s5p(function1, (byte) 4);
                        wceVar.R0(objO0);
                    }
                    vlfVar.z(woyVar, uiyVar, null, l29Var, null, 0, 0, (Function2) objO0, null, null, wceVar, 48, 1908);
                    if (fdiVar == null) {
                        wceVar.F0(-933612194);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-933612193);
                        jy9 jy9Var = jy9.r;
                        apy apyVar = new apy(fdiVar.a);
                        xp3 xp3Var = xp3.SMALL;
                        boolean zH2 = wceVar.h(function1) | wceVar.j(fdiVar);
                        Object objO1 = wceVar.o0();
                        if (zH2 || objO1 == pk5Var) {
                            objO1 = new eep(function1, fdiVar, (byte) 1);
                            wceVar.R0(objO1);
                        }
                        jy9Var.y(apyVar, null, (Function0) objO1, null, xp3Var, false, false, null, null, 0, 0, wceVar, 24624, 4072);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                shj.o(str, function1, fdiVar, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ qhp(String str, Function1 function1, fdi fdiVar, int i) {
        this.c = str;
        this.d = function1;
        this.e = fdiVar;
    }
}
