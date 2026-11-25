package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.a;
import kotlin.coroutines.g;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yp1 extends a implements ko6 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp1(u1s u1sVar) {
        super(jo6.b);
        this.b = (byte) 2;
    }

    @Override // defpackage.ko6
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        switch (this.b) {
            case 0:
                y.b("ApplicationScope", "Caught unhandled exception at application CoroutineScope", th);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yp1(g gVar, byte b) {
        super(gVar);
        this.b = b;
    }

    private final void B(CoroutineContext coroutineContext, Throwable th) {
    }

    private final void r(CoroutineContext coroutineContext, Throwable th) {
    }
}
