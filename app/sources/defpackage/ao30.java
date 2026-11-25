package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ao30 extends BasePendingResult {
    public final Status l;

    public ao30(Status status) {
        super(null);
        this.l = status;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final ict b(Status status) {
        return this.l;
    }
}
