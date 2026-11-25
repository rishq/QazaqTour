package defpackage;

import kotlin.coroutines.Continuation;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e5g extends g5g {
    public final /* synthetic */ byte d;
    public final zv3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e5g(e7t e7tVar, OkHttpClient okHttpClient, tl6 tl6Var, zv3 zv3Var, byte b) {
        super(e7tVar, okHttpClient, tl6Var);
        this.d = b;
        this.e = zv3Var;
    }

    @Override // defpackage.g5g
    public final Object a(s2o s2oVar, Object[] objArr) {
        byte b = this.d;
        zv3 zv3Var = this.e;
        switch (b) {
            case 0:
                return zv3Var.q(s2oVar);
            default:
                wv3 wv3Var = (wv3) zv3Var.q(s2oVar);
                byte b2 = 1;
                Continuation continuation = (Continuation) objArr[objArr.length - 1];
                try {
                    d74 d74Var = new d74(1, ozg.b(continuation));
                    d74Var.q();
                    d74Var.i(new hlh(wv3Var, (byte) 2));
                    wv3Var.n0(new ilh(d74Var, b2));
                    Object objO = d74Var.o();
                    vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                    return objO;
                } catch (Exception e) {
                    return yg8.a0(e, continuation);
                }
        }
    }
}
