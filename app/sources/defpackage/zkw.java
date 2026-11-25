package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.shared.offline.ui.smartdownloads.SmartDownloadActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zkw implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ SmartDownloadActivity c;

    public /* synthetic */ zkw(SmartDownloadActivity smartDownloadActivity, byte b) {
        this.b = b;
        this.c = smartDownloadActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        SmartDownloadActivity smartDownloadActivity = this.c;
        byte b2 = 1;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                int i = SmartDownloadActivity.e;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1805370245, wceVar, new zkw(smartDownloadActivity, b2)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                int i2 = SmartDownloadActivity.e;
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    tmw tmwVar = (tmw) smartDownloadActivity.d.getValue();
                    dmw dmwVar = fb20.q;
                    ciz cizVar = diz.a;
                    Object objO0 = wceVar2.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = new qhv((byte) 28);
                        wceVar2.R0(objO0);
                    }
                    Function1 function1 = (Function1) objO0;
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new kqv((byte) 24);
                        wceVar2.R0(objO1);
                    }
                    rzi.n(tmwVar, dmwVar, cizVar, true, function1, (Function0) objO1, null, wceVar2, 224264);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
