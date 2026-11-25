package defpackage;

import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l64 implements m64 {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ l64(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.m64
    public final void a(Throwable th) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            default:
                ((Function1) obj).invoke(th);
                break;
        }
    }

    public final String toString() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) obj) + ']';
            default:
                return "CancelHandler.UserSupplied[" + ((Function1) obj).getClass().getSimpleName() + '@' + yg8.E(this) + ']';
        }
    }
}
