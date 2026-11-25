package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class fxu extends j2 implements wo6 {
    public final Continuation f;

    public fxu(Continuation continuation, CoroutineContext coroutineContext) {
        super(coroutineContext, true, true);
        this.f = continuation;
    }

    @Override // defpackage.u7h
    public final boolean R() {
        return true;
    }

    @Override // defpackage.wo6
    public final wo6 getCallerFrame() {
        Continuation continuation = this.f;
        if (continuation instanceof wo6) {
            return (wo6) continuation;
        }
        return null;
    }

    @Override // defpackage.u7h
    public void o(Object obj) throws DispatchException {
        al6.O0(ut3.L0(obj), ozg.b(this.f));
    }

    @Override // defpackage.u7h
    public void p(Object obj) {
        this.f.resumeWith(ut3.L0(obj));
    }

    public void h0() {
    }
}
