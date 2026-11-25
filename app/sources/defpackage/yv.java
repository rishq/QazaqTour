package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.ui.settings.advanced.AdvancedSettingsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yv implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ AdvancedSettingsFragment c;

    public /* synthetic */ yv(AdvancedSettingsFragment advancedSettingsFragment, byte b) {
        this.b = b;
        this.c = advancedSettingsFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object[] objArr = 0;
        AdvancedSettingsFragment advancedSettingsFragment = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uhl uhlVarC0 = ut3.c0(advancedSettingsFragment.t, cw.NONE, null, wceVar, 48, 2);
                    y.a("AdvancedSettingsFragment", "Delete Dialog State: " + ((cw) uhlVarC0.getValue()));
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-977482098, wceVar, new vc(advancedSettingsFragment, uhlVarC0, (byte) 5)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                advancedSettingsFragment.W((rk5) obj, p45.i0(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                advancedSettingsFragment.e0((rk5) obj, p45.i0(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                advancedSettingsFragment.d0((rk5) obj, p45.i0(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                advancedSettingsFragment.b0((rk5) obj, p45.i0(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                advancedSettingsFragment.X((rk5) obj, p45.i0(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                advancedSettingsFragment.Y((rk5) obj, p45.i0(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                advancedSettingsFragment.c0((rk5) obj, p45.i0(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                advancedSettingsFragment.a0((rk5) obj, p45.i0(1));
                break;
            case 9:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    y.a("AdvancedSettingsFragment", "lastEvent: " + ut3.c0(advancedSettingsFragment.f0().d, jw.None, null, wceVar2, 48, 2));
                    ia3 ia3Var = jy9.p;
                    j42 j42Var = new j42(12.0f, true, new b31((byte) 25));
                    o7l o7lVarC = phw.c(phw.e(ut3.F0(l7l.b, 24.0f), 1.0f), 1.0f);
                    boolean zJ = wceVar2.j(advancedSettingsFragment);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new aw(advancedSettingsFragment, objArr == true ? 1 : 0);
                        wceVar2.R0(objO0);
                    }
                    p45.d(o7lVarC, null, null, j42Var, ia3Var, null, false, null, (Function1) objO0, wceVar2, 221190, 462);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                advancedSettingsFragment.Z((rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ yv(AdvancedSettingsFragment advancedSettingsFragment, int i, byte b) {
        this.b = b;
        this.c = advancedSettingsFragment;
    }
}
