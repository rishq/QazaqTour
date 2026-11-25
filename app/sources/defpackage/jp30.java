package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jp30 implements mup {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ ym30 b;

    public jp30(ym30 ym30Var, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        this.b = ym30Var;
    }

    @Override // defpackage.mup
    public final void a(Status status) {
        this.b.a.remove(this.a);
    }
}
