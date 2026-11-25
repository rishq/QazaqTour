package defpackage;

import android.net.Uri;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.internal.zzbu;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jj40 extends x470 {
    public final /* synthetic */ Uri l;
    public final /* synthetic */ zzbu m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj40(zzbu zzbuVar, n1f n1fVar, Uri uri) {
        super(n1fVar);
        this.m = zzbuVar;
        this.l = uri;
    }

    @Override // defpackage.n33
    public final void h(mh1 mh1Var) {
        jj40 jj40Var;
        jq60 jq60Var = (jq60) mh1Var;
        String str = this.m.b;
        Uri uri = this.l;
        jq60Var.getClass();
        try {
            ExecutorService executorService = jq60Var.a;
            cn1.x(str);
            cn1.x(uri);
            jj40Var = this;
            try {
                executorService.execute(new hb4(jq60Var, uri, jj40Var, str, (byte) 11));
            } catch (RuntimeException e) {
                e = e;
                RuntimeException runtimeException = e;
                jj40Var.i(new Status(8, null, null, null));
                throw runtimeException;
            }
        } catch (RuntimeException e2) {
            e = e2;
            jj40Var = this;
        }
    }
}
