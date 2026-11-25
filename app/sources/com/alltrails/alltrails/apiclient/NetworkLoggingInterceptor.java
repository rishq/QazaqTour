package com.alltrails.alltrails.apiclient;

import ch.qos.logback.classic.Level;
import defpackage.al6;
import defpackage.cej;
import defpackage.ct10;
import defpackage.e6x;
import defpackage.hzg;
import defpackage.io6;
import defpackage.k530;
import defpackage.kbt;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.mvg;
import defpackage.nvg;
import defpackage.pf8;
import defpackage.r4g;
import defpackage.t4g;
import defpackage.to6;
import defpackage.vhl;
import defpackage.vo6;
import defpackage.y;
import defpackage.yk6;
import defpackage.zdj;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u0012\u0004\b\u001b\u0010\u001cR\u001a\u0010\t\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\t\u0010\u001d\u0012\u0004\b\u001e\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/alltrails/alltrails/apiclient/NetworkLoggingInterceptor;", "Lnvg;", "Lzdj;", "logLevelWorker", "Lt4g;", "httpLogger", "Lto6;", "appCoroutineScope", "Lio6;", "ioDispatcher", "<init>", "(Lzdj;Lt4g;Lto6;Lio6;)V", "Lr4g;", "", "isDetailedLoggingEnabled", "(Lr4g;)Z", "Lmvg;", "chain", "Lkbt;", "intercept", "(Lmvg;)Lkbt;", "", "refreshNetworkLoggingLevel", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzdj;", "Lt4g;", "Lto6;", "getAppCoroutineScope$annotations", "()V", "Lio6;", "getIoDispatcher$annotations", "Lvhl;", "networkLogLevel", "Lvhl;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NetworkLoggingInterceptor implements nvg {
    public static final int $stable = 8;
    private final to6 appCoroutineScope;
    private final t4g httpLogger;
    private final io6 ioDispatcher;
    private final zdj logLevelWorker;
    private final vhl networkLogLevel;

    /* JADX INFO: renamed from: com.alltrails.alltrails.apiclient.NetworkLoggingInterceptor$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 4, 0})
    @pf8(c = "com.alltrails.alltrails.apiclient.NetworkLoggingInterceptor$1", f = "NetworkLoggingInterceptor.kt", l = {ct10.DISPLAYSPEED_FIELD_NUMBER}, m = "invokeSuspend", v = 2)
    public static final class AnonymousClass1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NetworkLoggingInterceptor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                NetworkLoggingInterceptor networkLoggingInterceptor = NetworkLoggingInterceptor.this;
                this.label = 1;
                if (networkLoggingInterceptor.refreshNetworkLoggingLevel(this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.alltrails.alltrails.apiclient.NetworkLoggingInterceptor$refreshNetworkLoggingLevel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @pf8(c = "com.alltrails.alltrails.apiclient.NetworkLoggingInterceptor", f = "NetworkLoggingInterceptor.kt", l = {41}, m = "refreshNetworkLoggingLevel", v = 2)
    public static final class C01041 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01041(Continuation<? super C01041> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return NetworkLoggingInterceptor.this.refreshNetworkLoggingLevel(this);
        }
    }

    public NetworkLoggingInterceptor(zdj zdjVar, t4g t4gVar, to6 to6Var, io6 io6Var) {
        zdjVar.getClass();
        t4gVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        this.logLevelWorker = zdjVar;
        this.httpLogger = t4gVar;
        this.appCoroutineScope = to6Var;
        this.ioDispatcher = io6Var;
        this.networkLogLevel = al6.O(r4g.BODY);
        ln1.f0(to6Var, io6Var, null, new AnonymousClass1(null), 2);
    }

    private final boolean isDetailedLoggingEnabled(r4g r4gVar) {
        return r4gVar == r4g.BODY;
    }

    @Override // defpackage.nvg
    public kbt intercept(mvg chain) {
        chain.getClass();
        boolean zIsDetailedLoggingEnabled = isDetailedLoggingEnabled((r4g) ((e6x) this.networkLogLevel).getValue());
        t4g t4gVar = this.httpLogger;
        if (zIsDetailedLoggingEnabled) {
            r4g r4gVar = r4g.BODY;
            t4gVar.getClass();
            r4gVar.getClass();
            t4gVar.c = r4gVar;
        } else {
            r4g r4gVar2 = r4g.BASIC;
            t4gVar.getClass();
            r4gVar2.getClass();
            t4gVar.c = r4gVar2;
        }
        return this.httpLogger.intercept(chain);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object refreshNetworkLoggingLevel(Continuation<? super Unit> continuation) {
        C01041 c01041;
        vhl vhlVar;
        if (continuation instanceof C01041) {
            c01041 = (C01041) continuation;
            int i = c01041.label;
            if ((i & Level.ALL_INT) != 0) {
                c01041.label = i - Level.ALL_INT;
            } else {
                c01041 = new C01041(continuation);
            }
        } else {
            c01041 = new C01041(continuation);
        }
        Object obj = c01041.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c01041.label;
        if (i2 == 0) {
            hzg.W(obj);
            vhl vhlVar2 = this.networkLogLevel;
            zdj zdjVar = this.logLevelWorker;
            c01041.L$0 = vhlVar2;
            c01041.label = 1;
            Enum enumA = ((cej) zdjVar).a(c01041);
            if (enumA == vo6Var) {
                return vo6Var;
            }
            vhlVar = vhlVar2;
            obj = enumA;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vhlVar = (vhl) c01041.L$0;
            hzg.W(obj);
        }
        ((e6x) vhlVar).l(obj);
        y.a("NetworkLoggingInterceptor", "Setting network log level to: " + ((e6x) this.networkLogLevel).getValue());
        return Unit.a;
    }

    private static /* synthetic */ void getAppCoroutineScope$annotations() {
    }

    private static /* synthetic */ void getIoDispatcher$annotations() {
    }
}
