package defpackage;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class s74 extends k1f {
    public abstract Task c(r74 r74Var, String str);

    public w470 d() {
        n1f n1fVarAsGoogleApiClient = asGoogleApiClient();
        return jq6.r0(((jn30) n1fVarAsGoogleApiClient).b.doRead(new sq30(n1fVarAsGoogleApiClient, (byte) 0)), ofj.B);
    }
}
