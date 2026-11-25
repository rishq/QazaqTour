package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zy0 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ w5x c;

    public /* synthetic */ zy0(uhl uhlVar, byte b) {
        this.b = b;
        this.c = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        w5x w5xVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    for (sy0 sy0Var : CollectionsKt.G0(50, (List) w5xVar.getValue())) {
                        x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode = Long.hashCode(wceVar.T);
                        q2q q2qVarP = wceVar.p();
                        l7l l7lVar = l7l.b;
                        o7l o7lVarF = e78.F(wceVar, l7lVar);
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
                        zfx.b.getClass();
                        wce wceVar2 = wceVar;
                        vlfVar.J(new apy(sy0Var.c()), ut3.F0(l7lVar, y29.E), null, m29.d, viy.Size50, 0, 0, null, null, null, wceVar2, 24576, 996);
                        wceVar = wceVar2;
                        jy9.t.D(null, gz8.d, 0.0f, wceVar, 0, 5);
                        wceVar.w(true);
                    }
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                cv5 cv5Var = RecordingDetailFragment.P;
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    String str = ((ecs) w5xVar.getValue()).D;
                    if (str == null) {
                        wceVar3.F0(1673180995);
                        wceVar3.w(false);
                    } else {
                        wceVar3.F0(1673180996);
                        vlf vlfVar2 = vlf.u;
                        uoy uoyVarE = dpy.e(R.string.map_attribution_preamble, new apy(str));
                        uiy uiyVar = uiy.Size100;
                        mx8 mx8Var = zfx.a;
                        vlfVar2.I(uoyVarE, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar3, 24576, 0, 998);
                        wceVar3.w(false);
                    }
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }
}
