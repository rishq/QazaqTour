package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zvh extends xn {
    public Continuation g;

    @Override // defpackage.u7h
    public final void Z() {
        p45.b0(this.g, this);
    }

    @Override // defpackage.fh4, defpackage.u7h, defpackage.yiv
    public final boolean close(Throwable th) {
        boolean zClose = super.close(th);
        start();
        return zClose;
    }

    @Override // defpackage.fh4, defpackage.yiv
    public final Object send(Object obj, Continuation continuation) {
        start();
        Object objSend = super.send(obj, continuation);
        return objSend == vo6.COROUTINE_SUSPENDED ? objSend : Unit.a;
    }

    @Override // defpackage.fh4, defpackage.yiv
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public final Object mo44trySendJP2dKIU(Object obj) {
        start();
        return super.mo44trySendJP2dKIU(obj);
    }
}
