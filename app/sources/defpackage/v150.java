package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.internal.zzdo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v150 implements ict {
    public final Status b;
    public final zzdo c;

    public v150(Status status, zzdo zzdoVar) {
        this.b = status;
        this.c = zzdoVar;
    }

    @Override // defpackage.ict
    public final Status getStatus() {
        return this.b;
    }
}
