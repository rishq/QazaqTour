package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.R;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ba10 extends kf8 {
    @Override // defpackage.kf8
    public final ycd c(wce wceVar, int i) {
        wceVar.F0(-1142114283);
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        aa10 aa10Var = aa10.a;
        w8g w8gVar = new w8g(R.drawable.ic_denali_coll_desert);
        boolean zJ = ((((i & 14) ^ 6) > 4 && wceVar.j(this)) || (i & 6) == 4) | wceVar.j(context);
        Object objO0 = wceVar.o0();
        if (zJ || objO0 == qk5.a) {
            objO0 = new zs4(HttpConstants.CR, context, this);
            wceVar.R0(objO0);
        }
        gv6 gv6Var = new gv6(isg.G(new n1z("Ui Sandbox", w8gVar, (Function0) objO0, aa10Var.c())), (byte) 2);
        wceVar.w(false);
        return gv6Var;
    }
}
