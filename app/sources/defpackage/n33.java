package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class n33 extends BasePendingResult implements o33 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n33(fi1 fi1Var, n1f n1fVar) {
        super(n1fVar);
        cn1.y(n1fVar, "GoogleApiClient must not be null");
        cn1.y(fi1Var, "Api must not be null");
    }

    public abstract void h(mh1 mh1Var);

    public final void i(Status status) {
        cn1.o("Failed result must not be success", !status.isSuccess());
        j(b(status));
    }
}
