package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class as10 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ UserContentListActivity c;

    public /* synthetic */ as10(UserContentListActivity userContentListActivity, byte b) {
        this.b = b;
        this.c = userContentListActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = UserContentListActivity.Q;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    UserContentListActivity userContentListActivity = this.c;
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1470837757, wceVar, new row(userContentListActivity, hvo.u(userContentListActivity.K().s, wceVar, 0), hvo.u(userContentListActivity.K().C, wceVar, 0), hvo.u((g1s) userContentListActivity.K().i.l, wceVar, 0), hvo.u((g1s) userContentListActivity.K().j.e, wceVar, 0), hvo.u(userContentListActivity.K().B, wceVar, 0))), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                Uri uri = (Uri) obj;
                int i2 = UserContentListActivity.Q;
                uri.getClass();
                ((String) obj2).getClass();
                l3j.M(this.c, uri, 60);
                break;
        }
        return Unit.a;
    }
}
