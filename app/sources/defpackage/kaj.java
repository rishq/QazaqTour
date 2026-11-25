package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kaj extends a implements ko6 {
    public final /* synthetic */ qaj b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kaj(qaj qajVar) {
        super(jo6.b);
        this.b = qajVar;
    }

    @Override // defpackage.ko6
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        tfj.k(this.b.i.a(), "LocationProviderScope", "Caught unhandled exception at location provider scope", th, null, null, 24);
    }
}
