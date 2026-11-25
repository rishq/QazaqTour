package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class he50 extends kb50 {
    public final lq60 b;

    public he50(lq60 lq60Var) {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
        this.b = lq60Var;
    }

    @Override // defpackage.w950
    public final void K1(long j, Bundle bundle, String str, String str2) {
        this.b.a(j, bundle, str, str2);
    }

    @Override // defpackage.w950
    public final int b() {
        return System.identityHashCode(this.b);
    }
}
