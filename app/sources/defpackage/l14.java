package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l14 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ l14(Integer num, byte b) {
        this.b = b;
        this.c = num;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Integer num = this.c;
        byte b2 = 2;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar.w0();
                } else if (num == null) {
                    wceVar.F0(1930119534);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1930119535);
                    int iIntValue2 = num.intValue();
                    mx8 mx8Var = zfx.a;
                    long jD = iz8.d.d(wceVar);
                    owt owtVar = pwt.a;
                    l7l l7lVar = l7l.b;
                    o7l o7lVarI = hzg.i(yg8.n(l7lVar, jD, owtVar), owtVar);
                    zfx.b.getClass();
                    o7l o7lVarW = e78.w(ut3.H0(o7lVarI, y29.A, 0.0f, 2));
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarW);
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
                    vlf.u.t(dpy.f(String.valueOf(iIntValue2)), viy.Size100, fk3.a.a(l7lVar, jy9.g), false, null, null, null, b29.d, null, null, 3, 1, null, 0, wceVar, 48, 432, 26360);
                    wceVar.w(true);
                    wceVar.w(false);
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                kmu kmuVar = UserDetailsFragment.z;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(27878408, wceVar2, new l14(num, b2)), wceVar2, 3072, 6);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                kmu kmuVar2 = UserDetailsFragment.z;
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(1 & iIntValue4, (iIntValue4 & 3) != 2)) {
                    wceVar3.F0(1597005026);
                    e3o e3oVar = e3o.u;
                    bpy bpyVar = new bpy(num.intValue());
                    Object objO0 = wceVar3.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new ll10((byte) 28);
                        wceVar3.R0(objO0);
                    }
                    e3oVar.g(bpyVar, (Function0) objO0, null, null, null, null, null, null, null, null, null, false, wceVar3, 48, 0, 4076);
                    wceVar3.w(false);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }
}
