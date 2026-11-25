package com.alltrails.alltrails.apiclient;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.joran.action.Action;
import defpackage.al6;
import defpackage.c6x;
import defpackage.d03;
import defpackage.e6x;
import defpackage.ene;
import defpackage.gv6;
import defpackage.hz0;
import defpackage.hzg;
import defpackage.io0;
import defpackage.ixm;
import defpackage.k530;
import defpackage.ko0;
import defpackage.lwx;
import defpackage.lxm;
import defpackage.n1o;
import defpackage.nfd;
import defpackage.o1o;
import defpackage.oo3;
import defpackage.pf8;
import defpackage.qmj;
import defpackage.rmj;
import defpackage.t4x;
import defpackage.to6;
import defpackage.u1o;
import defpackage.ued;
import defpackage.vhl;
import defpackage.vo6;
import defpackage.y3e;
import defpackage.yk6;
import defpackage.zct;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0096B¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/alltrails/alltrails/apiclient/RetryBandwidthConnectionUseCaseImpl;", "Lzct;", "Lcom/alltrails/alltrails/apiclient/BandwidthRetryPing;", "bandwidthRetryPing", "Ld03;", "bandwidthMonitor", "Lrmj;", "lowBandwidthDetectionEnabled", "Lene;", "getCurrentNetworkConstraintTierUseCase", "Lhz0;", "analyticsLogger", "<init>", "(Lcom/alltrails/alltrails/apiclient/BandwidthRetryPing;Ld03;Lrmj;Lene;Lhz0;)V", "Lko0;", "screen", "", "invoke", "(Lko0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lto6;", Action.SCOPE_ATTRIBUTE, "Lc6x;", "Lu1o;", "offlineRetryStateFlow", "(Lto6;)Lc6x;", "Lcom/alltrails/alltrails/apiclient/BandwidthRetryPing;", "Ld03;", "Lrmj;", "Lene;", "Lhz0;", "Lvhl;", "", "_isRefreshing", "Lvhl;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RetryBandwidthConnectionUseCaseImpl implements zct {
    public static final int $stable = 8;
    private final vhl _isRefreshing;
    private final hz0 analyticsLogger;
    private final d03 bandwidthMonitor;
    private final BandwidthRetryPing bandwidthRetryPing;
    private final ene getCurrentNetworkConstraintTierUseCase;
    private final rmj lowBandwidthDetectionEnabled;

    /* JADX INFO: renamed from: com.alltrails.alltrails.apiclient.RetryBandwidthConnectionUseCaseImpl$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @pf8(c = "com.alltrails.alltrails.apiclient.RetryBandwidthConnectionUseCaseImpl", f = "RetryBandwidthConnectionUseCaseImpl.kt", l = {48}, m = "invoke", v = 2)
    public static final class AnonymousClass1 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return RetryBandwidthConnectionUseCaseImpl.this.invoke(null, this);
        }
    }

    /* JADX INFO: renamed from: com.alltrails.alltrails.apiclient.RetryBandwidthConnectionUseCaseImpl$offlineRetryStateFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Llxm;", "it", "", "<anonymous>", "(Llxm;)Z"}, k = 3, mv = {2, 4, 0})
    @pf8(c = "com.alltrails.alltrails.apiclient.RetryBandwidthConnectionUseCaseImpl$offlineRetryStateFlow$1", f = "RetryBandwidthConnectionUseCaseImpl.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class C01081 extends lwx implements Function2<lxm, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C01081(Continuation<? super C01081> continuation) {
            super(2, continuation);
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01081 c01081 = new C01081(continuation);
            c01081.L$0 = obj;
            return c01081;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(lxm lxmVar, Continuation<? super Boolean> continuation) {
            return ((C01081) create(lxmVar, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            lxm lxmVar = (lxm) this.L$0;
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label == 0) {
                hzg.W(obj);
                return Boolean.valueOf(Intrinsics.f(lxmVar, ixm.c));
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public RetryBandwidthConnectionUseCaseImpl(BandwidthRetryPing bandwidthRetryPing, d03 d03Var, rmj rmjVar, ene eneVar, hz0 hz0Var) {
        bandwidthRetryPing.getClass();
        d03Var.getClass();
        rmjVar.getClass();
        eneVar.getClass();
        hz0Var.getClass();
        this.bandwidthRetryPing = bandwidthRetryPing;
        this.bandwidthMonitor = d03Var;
        this.lowBandwidthDetectionEnabled = rmjVar;
        this.getCurrentNetworkConstraintTierUseCase = eneVar;
        this.analyticsLogger = hz0Var;
        this._isRefreshing = al6.O(Boolean.FALSE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.zct
    public Object invoke(ko0 ko0Var, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Level.ALL_INT) != 0) {
                anonymousClass1.label = i - Level.ALL_INT;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objPingOrNull = anonymousClass1.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            hzg.W(objPingOrNull);
            vhl vhlVar = this._isRefreshing;
            Boolean bool = Boolean.TRUE;
            e6x e6xVar = (e6x) vhlVar;
            e6xVar.getClass();
            e6xVar.m(null, bool);
            this.analyticsLogger.b(new n1o(ko0Var, io0.Unknown));
            BandwidthRetryPing bandwidthRetryPing = this.bandwidthRetryPing;
            anonymousClass1.L$0 = null;
            anonymousClass1.label = 1;
            objPingOrNull = bandwidthRetryPing.pingOrNull(anonymousClass1);
            if (objPingOrNull == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objPingOrNull);
        }
        boolean z = objPingOrNull != null;
        if (z) {
            this.bandwidthMonitor.c();
        }
        this.analyticsLogger.b(new o1o(Boolean.valueOf(z)));
        vhl vhlVar2 = this._isRefreshing;
        Boolean bool2 = Boolean.FALSE;
        e6x e6xVar2 = (e6x) vhlVar2;
        e6xVar2.getClass();
        e6xVar2.m(null, bool2);
        return Unit.a;
    }

    @Override // defpackage.zct
    public c6x offlineRetryStateFlow(to6 scope) {
        scope.getClass();
        rmj rmjVar = this.lowBandwidthDetectionEnabled;
        rmjVar.getClass();
        return oo3.U(rmjVar instanceof qmj ? new nfd(ued.a(oo3.s(this.getCurrentNetworkConstraintTierUseCase.c), new C01081(null)), this._isRefreshing, new AnonymousClass2(null)) : new gv6(new u1o(false, false), (byte) 2), scope, new t4x(5000L, Long.MAX_VALUE), new u1o(false, false));
    }

    /* JADX INFO: renamed from: com.alltrails.alltrails.apiclient.RetryBandwidthConnectionUseCaseImpl$offlineRetryStateFlow$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "isForced", "isRefreshing", "Lu1o;", "<anonymous>", "(ZZ)Lu1o;"}, k = 3, mv = {2, 4, 0})
    @pf8(c = "com.alltrails.alltrails.apiclient.RetryBandwidthConnectionUseCaseImpl$offlineRetryStateFlow$2", f = "RetryBandwidthConnectionUseCaseImpl.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class AnonymousClass2 extends lwx implements y3e {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.y3e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (Continuation<? super u1o>) obj3);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label == 0) {
                hzg.W(obj);
                return new u1o(!z2, z);
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }

        public final Object invoke(boolean z, boolean z2, Continuation<? super u1o> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.Z$0 = z;
            anonymousClass2.Z$1 = z2;
            return anonymousClass2.invokeSuspend(Unit.a);
        }
    }
}
