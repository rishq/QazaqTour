package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.infra.ui.exoplayer.FullScreenVideoActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a3e implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ FullScreenVideoActivity c;

    public /* synthetic */ a3e(FullScreenVideoActivity fullScreenVideoActivity, byte b) {
        this.b = b;
        this.c = fullScreenVideoActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = 1;
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = FullScreenVideoActivity.g;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1284916576, wceVar, new a3e(this.c, b)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = FullScreenVideoActivity.g;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    FullScreenVideoActivity fullScreenVideoActivity = this.c;
                    String stringExtra = fullScreenVideoActivity.getIntent().getStringExtra("FullScreenVideoActivity.VideoUriKey");
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    String str = stringExtra;
                    m4g m4gVar = fullScreenVideoActivity.f;
                    if (m4gVar == null) {
                        Intrinsics.l("httpDataSourceFactory");
                        throw null;
                    }
                    String stringExtra2 = fullScreenVideoActivity.getIntent().getStringExtra("FullScreenVideoActivity.MimeTypeKey");
                    boolean zJ = wceVar2.j(fullScreenVideoActivity);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == qk5.a) {
                        q2e q2eVar = new q2e(0, fullScreenVideoActivity, FullScreenVideoActivity.class, "finish", "finish()V", 0, (byte) 2);
                        wceVar2.R0(q2eVar);
                        objO0 = q2eVar;
                    }
                    nie.i(str, m4gVar, (Function0) ((dfh) objO0), null, stringExtra2, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }
}
