package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.android.gms.wearable.PutDataRequest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g650 extends k1f {
    public final ypu b;

    public g650(Context context, j1f j1fVar) {
        super(context, null, j740.m, tx20.b, j1fVar);
        this.b = new ypu((byte) 21);
    }

    public final w470 c(Uri uri) {
        n1f n1fVarAsGoogleApiClient = asGoogleApiClient();
        this.b.getClass();
        if (uri != null) {
            return jq6.r0(((jn30) n1fVarAsGoogleApiClient).b.doRead(new qz40(n1fVarAsGoogleApiClient, uri, 0)), gsv.w);
        }
        k530.l("uri must not be null");
        return null;
    }

    public final void d(PutDataRequest putDataRequest) {
        n1f n1fVarAsGoogleApiClient = asGoogleApiClient();
        jq6.r0(((jn30) n1fVarAsGoogleApiClient).b.doRead(new vg40(n1fVarAsGoogleApiClient, putDataRequest)), elv.w);
    }
}
