package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.ui.passport.StampBookActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g0x implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ StampBookActivity c;

    public /* synthetic */ g0x(StampBookActivity stampBookActivity, byte b) {
        this.b = b;
        this.c = stampBookActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = 1;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                int i = StampBookActivity.s;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(750849377, wceVar, new g0x(this.c, b2)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                int i2 = StampBookActivity.s;
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    StampBookActivity stampBookActivity = this.c;
                    y0x y0xVar = (y0x) stampBookActivity.r.getValue();
                    boolean zJ = wceVar2.j(stampBookActivity);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new jxw(0, stampBookActivity, StampBookActivity.class, "finish", "finish()V", 0, (byte) 3);
                        wceVar2.R0(objO0);
                    }
                    chj.u(y0xVar, (Function0) ((dfh) objO0), wceVar2, 8);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
