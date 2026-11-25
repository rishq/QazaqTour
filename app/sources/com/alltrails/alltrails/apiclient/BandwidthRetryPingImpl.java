package com.alltrails.alltrails.apiclient;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import defpackage.au1;
import defpackage.ect;
import defpackage.fct;
import defpackage.gct;
import defpackage.hzg;
import defpackage.io6;
import defpackage.k530;
import defpackage.kbt;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.m6t;
import defpackage.myh;
import defpackage.n6t;
import defpackage.ofy;
import defpackage.pf8;
import defpackage.t2o;
import defpackage.tfj;
import defpackage.to6;
import defpackage.vbh;
import defpackage.vo6;
import defpackage.xvh;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u0012\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/alltrails/alltrails/apiclient/BandwidthRetryPingImpl;", "Lcom/alltrails/alltrails/apiclient/BandwidthRetryPing;", "Lofy;", "telemetry", "Lio6;", "ioDispatcher", "<init>", "(Lofy;Lio6;)V", "Lcom/alltrails/alltrails/apiclient/BandwidthPingResult;", "pingOrNull", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lofy;", "Lio6;", "getIoDispatcher$annotations", "()V", "Lokhttp3/OkHttpClient;", "client$delegate", "Lxvh;", "getClient", "()Lokhttp3/OkHttpClient;", "client", "Companion", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BandwidthRetryPingImpl implements BandwidthRetryPing {
    private static final String PingUrl = "https://www.invalid.local/ping";
    private static final String TAG = "BandwidthRetryPing";
    private static final long TimeoutSeconds = 3;

    /* JADX INFO: renamed from: client$delegate, reason: from kotlin metadata */
    private final xvh client;
    private final io6 ioDispatcher;
    private final ofy telemetry;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.alltrails.alltrails.apiclient.BandwidthRetryPingImpl$pingOrNull$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "Lcom/alltrails/alltrails/apiclient/BandwidthPingResult;", "<anonymous>", "(Lto6;)Lcom/alltrails/alltrails/apiclient/BandwidthPingResult;"}, k = 3, mv = {2, 4, 0})
    @pf8(c = "com.alltrails.alltrails.apiclient.BandwidthRetryPingImpl$pingOrNull$2", f = "BandwidthRetryPing.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class AnonymousClass2 extends lwx implements Function2<to6, Continuation<? super BandwidthPingResult>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = BandwidthRetryPingImpl.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super BandwidthPingResult> continuation) {
            return ((AnonymousClass2) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            Object fctVar;
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            BandwidthRetryPingImpl bandwidthRetryPingImpl = BandwidthRetryPingImpl.this;
            try {
                ect ectVar = gct.c;
                m6t m6tVar = new m6t();
                m6tVar.h(BandwidthRetryPingImpl.PingUrl);
                m6tVar.d();
                n6t n6tVarB = m6tVar.b();
                long jNanoTime = System.nanoTime();
                kbt kbtVarExecute = FirebasePerfOkHttpClient.execute(bandwidthRetryPingImpl.getClient().newCall(n6tVarB));
                try {
                    if (kbtVarExecute.b()) {
                        long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000000;
                        tfj.b(bandwidthRetryPingImpl.telemetry.a(), BandwidthRetryPingImpl.TAG, "ping - durationMs=" + jNanoTime2, null, 12);
                        fctVar = new BandwidthPingResult(jNanoTime2);
                    } else {
                        fctVar = null;
                    }
                    kbtVarExecute.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(kbtVarExecute, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th3);
            }
            BandwidthRetryPingImpl bandwidthRetryPingImpl2 = BandwidthRetryPingImpl.this;
            Throwable thB = gct.b(fctVar);
            if (thB != null) {
                tfj.k(bandwidthRetryPingImpl2.telemetry.a(), BandwidthRetryPingImpl.TAG, "ping failed - still no connection", thB, null, null, 24);
            }
            if (fctVar instanceof fct) {
                return null;
            }
            return fctVar;
        }
    }

    public BandwidthRetryPingImpl(ofy ofyVar, io6 io6Var) {
        ofyVar.getClass();
        io6Var.getClass();
        this.telemetry = ofyVar;
        this.ioDispatcher = io6Var;
        this.client = myh.b(new au1((byte) 15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient client_delegate$lambda$0() {
        t2o t2oVar = new t2o();
        t2oVar.c(TimeoutSeconds, TimeUnit.SECONDS);
        return t2oVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OkHttpClient getClient() {
        return (OkHttpClient) this.client.getValue();
    }

    @Override // com.alltrails.alltrails.apiclient.BandwidthRetryPing
    public Object pingOrNull(Continuation<? super BandwidthPingResult> continuation) {
        return ln1.K0(this.ioDispatcher, new AnonymousClass2(null), continuation);
    }

    private static /* synthetic */ void getIoDispatcher$annotations() {
    }
}
