package defpackage;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tl4 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ OkHttpClient i;
    public final /* synthetic */ n6t j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tl4(OkHttpClient okHttpClient, n6t n6tVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = okHttpClient;
        this.j = n6tVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        n6t n6tVar = this.j;
        OkHttpClient okHttpClient = this.i;
        switch (b) {
            case 0:
                return new tl4(okHttpClient, n6tVar, continuation, (byte) 0);
            default:
                return new tl4(okHttpClient, n6tVar, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((tl4) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        n6t n6tVar = this.j;
        OkHttpClient okHttpClient = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                break;
        }
        return FirebasePerfOkHttpClient.execute(okHttpClient.newCall(n6tVar));
    }
}
