package defpackage;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lw30 implements ict {
    public final t74 b;
    public final Status c;

    public lw30(Status status, yu30 yu30Var) {
        this.c = status;
        this.b = yu30Var;
    }

    @Override // defpackage.ict
    public final Status getStatus() {
        return this.c;
    }
}
