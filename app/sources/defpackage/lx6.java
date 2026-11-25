package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.crop.recording.ui.CropRecordingActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lx6 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CropRecordingActivity c;

    public /* synthetic */ lx6(CropRecordingActivity cropRecordingActivity, byte b) {
        this.b = b;
        this.c = cropRecordingActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        CropRecordingActivity cropRecordingActivity = this.c;
        byte b2 = 1;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                int i = CropRecordingActivity.i;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1979951940, wceVar, new lx6(cropRecordingActivity, b2)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                int i2 = CropRecordingActivity.i;
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uy6 uy6Var = (uy6) cropRecordingActivity.f.getValue();
                    uad uadVarS = cropRecordingActivity.s();
                    int i3 = uad.t;
                    v5g.l(uy6Var, uadVarS, wceVar2, 72);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
