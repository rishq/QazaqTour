package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p00 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ QazaqTourSettingsFragment c;
    public final /* synthetic */ j00 d;

    public /* synthetic */ p00(QazaqTourSettingsFragment qazaqtourSettingsFragment, j00 j00Var, byte b) {
        this.b = b;
        this.c = qazaqtourSettingsFragment;
        this.d = j00Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        j00 j00Var = this.d;
        byte b2 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ss4 ss4Var = QazaqTourSettingsFragment.J1;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1795721117, wceVar, new p00(this.c, j00Var, b2)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ss4 ss4Var2 = QazaqTourSettingsFragment.J1;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    e3o e3oVar = e3o.u;
                    bpy bpyVar = new bpy(R.string.chatbot_data_load_failure);
                    QazaqTourSettingsFragment qazaqtourSettingsFragment = this.c;
                    boolean zJ = wceVar2.j(qazaqtourSettingsFragment);
                    Object objO0 = wceVar2.o0();
                    pk5 pk5Var = qk5.a;
                    if (zJ || objO0 == pk5Var) {
                        ha haVar = new ha(0, qazaqtourSettingsFragment, QazaqTourSettingsFragment.class, "dismissToast", "dismissToast()V", 0, (byte) 8);
                        wceVar2.R0(haVar);
                        objO0 = haVar;
                    }
                    bpy bpyVar2 = new bpy(R.string.retry);
                    c39 c39Var = c39.SHORT;
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    bx8 bx8Var = bx8.I;
                    Function0 function0 = (Function0) ((dfh) objO0);
                    boolean zH = wceVar2.h(j00Var);
                    Object objO1 = wceVar2.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new u8(j00Var, (byte) 10);
                        wceVar2.R0(objO1);
                    }
                    e3oVar.f(bpyVar, function0, null, c39Var, bx8Var, null, bpyVar2, null, null, (Function0) objO1, null, false, wceVar2, 3072, 0, 3492);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
