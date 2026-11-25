package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hiz implements Function2 {
    public final /* synthetic */ byte b = 1;

    public /* synthetic */ hiz() {
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar.F0(-1971299329);
                    wceVar.C();
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-250497727, wceVar, new cxt((o7l) l7l.b, (byte) 9)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                dju djuVar = (dju) obj;
                fwv fwvVar = (fwv) obj2;
                return iz4.f(itu.a(new vz4(fwvVar.a), itu.r, djuVar), itu.a(new z1o(fwvVar.b), itu.z, djuVar), Float.valueOf(fwvVar.c));
        }
    }

    public /* synthetic */ hiz(iiz iizVar) {
    }
}
