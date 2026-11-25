package defpackage;

import kotlin.coroutines.Continuation;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f5g extends g5g {
    public final zv3 d;
    public final boolean e;

    public f5g(e7t e7tVar, OkHttpClient okHttpClient, tl6 tl6Var, zv3 zv3Var, boolean z) {
        super(e7tVar, okHttpClient, tl6Var);
        this.d = zv3Var;
        this.e = z;
    }

    @Override // defpackage.g5g
    public final Object a(s2o s2oVar, Object[] objArr) {
        wv3 wv3Var = (wv3) this.d.q(s2oVar);
        Continuation continuation = (Continuation) objArr[objArr.length - 1];
        try {
            try {
                if (!this.e) {
                    return yg8.j(wv3Var, continuation);
                }
                try {
                    wv3Var.getClass();
                    return yg8.l(wv3Var, continuation);
                } catch (LinkageError e) {
                    throw e;
                } catch (ThreadDeath e2) {
                    throw e2;
                }
            } catch (Throwable th) {
                return yg8.a0(th, continuation);
            }
        } catch (LinkageError | ThreadDeath | VirtualMachineError e3) {
            throw e3;
        }
    }
}
