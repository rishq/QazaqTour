package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.ui.guides.GuidesLandingPageActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class eef implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ GuidesLandingPageActivity c;

    public /* synthetic */ eef(GuidesLandingPageActivity guidesLandingPageActivity, byte b) {
        this.b = b;
        this.c = guidesLandingPageActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = 1;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                int i = GuidesLandingPageActivity.s;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1206413185, wceVar, new eef(this.c, b2)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                int i2 = GuidesLandingPageActivity.s;
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    GuidesLandingPageActivity guidesLandingPageActivity = this.c;
                    nff nffVar = (nff) guidesLandingPageActivity.r.getValue();
                    boolean zJ = wceVar2.j(guidesLandingPageActivity);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new q2e(0, guidesLandingPageActivity, GuidesLandingPageActivity.class, "finish", "finish()V", 0, (byte) 15);
                        wceVar2.R0(objO0);
                    }
                    ta20.l(nffVar, (Function0) ((dfh) objO0), wceVar2, 8);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
