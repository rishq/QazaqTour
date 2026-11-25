package com.alltrails.alltrails.apiclient;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import defpackage.bb20;
import defpackage.cv9;
import defpackage.ed5;
import defpackage.hzg;
import defpackage.io6;
import defpackage.k530;
import defpackage.kbt;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.mil;
import defpackage.n1s;
import defpackage.n6t;
import defpackage.ofy;
import defpackage.pf8;
import defpackage.pxa;
import defpackage.ryx;
import defpackage.sjk;
import defpackage.syx;
import defpackage.to6;
import defpackage.uq50;
import defpackage.vo6;
import defpackage.vu9;
import defpackage.wu9;
import defpackage.xv3;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 82\u00020\u00012\u00020\u0002:\u00039:8B%\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u0012\u0004\b\u001d\u0010\u001eR\u001a\u0010\b\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u0012\u0004\b \u0010\u001eR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010/\u001a\u00020.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u00104\u001a\u0002038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/alltrails/alltrails/apiclient/NetworkUsageEventListener;", "Lpxa;", "", "Lofy;", "telemetry", "Lto6;", Action.SCOPE_ATTRIBUTE, "Lio6;", "dispatcher", "<init>", "(Lofy;Lto6;Lio6;)V", "Lxv3;", "call", "Ln6t;", "request", "", "requestHeadersEnd", "(Lxv3;Ln6t;)V", "", "byteCount", "requestBodyEnd", "(Lxv3;J)V", "Lkbt;", "response", "responseHeadersEnd", "(Lxv3;Lkbt;)V", "responseBodyEnd", "Lofy;", "Lto6;", "getScope$annotations", "()V", "Lio6;", "getDispatcher$annotations", "Lcom/alltrails/alltrails/apiclient/NetworkUsageEventListener$State;", "state", "Lcom/alltrails/alltrails/apiclient/NetworkUsageEventListener$State;", "Lcom/alltrails/alltrails/apiclient/HttpClientName;", "clientName", "Lcom/alltrails/alltrails/apiclient/HttpClientName;", "getClientName", "()Lcom/alltrails/alltrails/apiclient/HttpClientName;", "setClientName", "(Lcom/alltrails/alltrails/apiclient/HttpClientName;)V", "Lcom/alltrails/alltrails/apiclient/NetworkUsageEventListener$SyncState;", "syncState", "Lcom/alltrails/alltrails/apiclient/NetworkUsageEventListener$SyncState;", "Lryx;", "syncNetworkByteCounter", "Lryx;", "getSyncNetworkByteCounter", "()Lryx;", "Ljava/util/Timer;", RtspHeaders.Values.TIME, "Ljava/util/Timer;", "getTime", "()Ljava/util/Timer;", "Companion", "State", "SyncState", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NetworkUsageEventListener extends pxa {
    private static final int NumUrlsToReport = 5;
    private static final int PeriodInWholeMinutes = 5;
    private static final String Tag = "NetworkUsageEventListener";
    private HttpClientName clientName;
    private final io6 dispatcher;
    private final to6 scope;
    private final State state;
    private final ryx syncNetworkByteCounter;
    private final SyncState syncState;
    private final ofy telemetry;
    private final Timer time;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0006J\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\nJ\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\nJ\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\nJ\u0019\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u0015¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\"\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010&\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010'R\u0017\u0010*\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/alltrails/alltrails/apiclient/NetworkUsageEventListener$State;", "", "<init>", "()V", "", "getWindowRequestSizeAverage", "()D", "getWindowResponseSizeAverage", "", "getWindowRequestSizeTotal", "()J", "getWindowResponseSizeTotal", "getWindowNetworkSizeTotal", "getWindowNetworkSizeAverage", "", "getWindowRequestCount", "()Ljava/lang/String;", "getWindowResponseCount", "getSessionNetworkSizeTotal", "getSessionRequestSizeTotal", "getSessionResponseSizeTotal", "", "getTop5UrlsPerWindow", "()Ljava/util/Map;", "Lxv3;", "call", "byteCount", "", "appendSizeForRequest", "(Lxv3;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "appendSizeForResponse", "clear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "sizePerWindowRequest", "Ljava/util/Map;", "sizePerWindowResponse", "urlsPerWindow", "sizePerSessionRequest", "J", "sizePerSessionResponse", "Lmil;", "mutex", "Lmil;", "getMutex", "()Lmil;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class State {
        private long sizePerSessionRequest;
        private long sizePerSessionResponse;
        private Map<Long, Long> sizePerWindowRequest = new LinkedHashMap();
        private Map<Long, Long> sizePerWindowResponse = new LinkedHashMap();
        private Map<Long, String> urlsPerWindow = new LinkedHashMap();
        private final mil mutex = uq50.f();

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object appendSizeForRequest(xv3 xv3Var, long j, Continuation<? super Unit> continuation) {
            NetworkUsageEventListener$State$appendSizeForRequest$1 networkUsageEventListener$State$appendSizeForRequest$1;
            mil milVar;
            if (continuation instanceof NetworkUsageEventListener$State$appendSizeForRequest$1) {
                networkUsageEventListener$State$appendSizeForRequest$1 = (NetworkUsageEventListener$State$appendSizeForRequest$1) continuation;
                int i = networkUsageEventListener$State$appendSizeForRequest$1.label;
                if ((i & Level.ALL_INT) != 0) {
                    networkUsageEventListener$State$appendSizeForRequest$1.label = i - Level.ALL_INT;
                } else {
                    networkUsageEventListener$State$appendSizeForRequest$1 = new NetworkUsageEventListener$State$appendSizeForRequest$1(this, continuation);
                }
            } else {
                networkUsageEventListener$State$appendSizeForRequest$1 = new NetworkUsageEventListener$State$appendSizeForRequest$1(this, continuation);
            }
            Object obj = networkUsageEventListener$State$appendSizeForRequest$1.result;
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i2 = networkUsageEventListener$State$appendSizeForRequest$1.label;
            if (i2 == 0) {
                hzg.W(obj);
                milVar = this.mutex;
                networkUsageEventListener$State$appendSizeForRequest$1.L$0 = xv3Var;
                networkUsageEventListener$State$appendSizeForRequest$1.L$1 = milVar;
                networkUsageEventListener$State$appendSizeForRequest$1.J$0 = j;
                networkUsageEventListener$State$appendSizeForRequest$1.label = 1;
                if (milVar.a(networkUsageEventListener$State$appendSizeForRequest$1) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = networkUsageEventListener$State$appendSizeForRequest$1.J$0;
                mil milVar2 = (mil) networkUsageEventListener$State$appendSizeForRequest$1.L$1;
                xv3 xv3Var2 = (xv3) networkUsageEventListener$State$appendSizeForRequest$1.L$0;
                hzg.W(obj);
                milVar = milVar2;
                xv3Var = xv3Var2;
            }
            try {
                long jHashCode = xv3Var.hashCode();
                this.urlsPerWindow.put(new Long(jHashCode), ((n1s) xv3Var).c.a.i);
                Map<Long, Long> map = this.sizePerWindowRequest;
                Long l = new Long(jHashCode);
                Long l2 = this.sizePerWindowRequest.get(new Long(jHashCode));
                if (l2 != null) {
                    j += l2.longValue();
                }
                map.put(l, new Long(j));
                return Unit.a;
            } finally {
                milVar.c(null);
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object appendSizeForResponse(xv3 xv3Var, long j, Continuation<? super Unit> continuation) {
            NetworkUsageEventListener$State$appendSizeForResponse$1 networkUsageEventListener$State$appendSizeForResponse$1;
            mil milVar;
            if (continuation instanceof NetworkUsageEventListener$State$appendSizeForResponse$1) {
                networkUsageEventListener$State$appendSizeForResponse$1 = (NetworkUsageEventListener$State$appendSizeForResponse$1) continuation;
                int i = networkUsageEventListener$State$appendSizeForResponse$1.label;
                if ((i & Level.ALL_INT) != 0) {
                    networkUsageEventListener$State$appendSizeForResponse$1.label = i - Level.ALL_INT;
                } else {
                    networkUsageEventListener$State$appendSizeForResponse$1 = new NetworkUsageEventListener$State$appendSizeForResponse$1(this, continuation);
                }
            } else {
                networkUsageEventListener$State$appendSizeForResponse$1 = new NetworkUsageEventListener$State$appendSizeForResponse$1(this, continuation);
            }
            Object obj = networkUsageEventListener$State$appendSizeForResponse$1.result;
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i2 = networkUsageEventListener$State$appendSizeForResponse$1.label;
            if (i2 == 0) {
                hzg.W(obj);
                milVar = this.mutex;
                networkUsageEventListener$State$appendSizeForResponse$1.L$0 = xv3Var;
                networkUsageEventListener$State$appendSizeForResponse$1.L$1 = milVar;
                networkUsageEventListener$State$appendSizeForResponse$1.J$0 = j;
                networkUsageEventListener$State$appendSizeForResponse$1.label = 1;
                if (milVar.a(networkUsageEventListener$State$appendSizeForResponse$1) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = networkUsageEventListener$State$appendSizeForResponse$1.J$0;
                mil milVar2 = (mil) networkUsageEventListener$State$appendSizeForResponse$1.L$1;
                xv3 xv3Var2 = (xv3) networkUsageEventListener$State$appendSizeForResponse$1.L$0;
                hzg.W(obj);
                milVar = milVar2;
                xv3Var = xv3Var2;
            }
            try {
                long jHashCode = xv3Var.hashCode();
                Map<Long, Long> map = this.sizePerWindowResponse;
                Long l = new Long(jHashCode);
                Long l2 = this.sizePerWindowResponse.get(new Long(jHashCode));
                if (l2 != null) {
                    j += l2.longValue();
                }
                map.put(l, new Long(j));
                return Unit.a;
            } finally {
                milVar.c(null);
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object clear(Continuation<? super Unit> continuation) {
            NetworkUsageEventListener$State$clear$1 networkUsageEventListener$State$clear$1;
            mil milVar;
            if (continuation instanceof NetworkUsageEventListener$State$clear$1) {
                networkUsageEventListener$State$clear$1 = (NetworkUsageEventListener$State$clear$1) continuation;
                int i = networkUsageEventListener$State$clear$1.label;
                if ((i & Level.ALL_INT) != 0) {
                    networkUsageEventListener$State$clear$1.label = i - Level.ALL_INT;
                } else {
                    networkUsageEventListener$State$clear$1 = new NetworkUsageEventListener$State$clear$1(this, continuation);
                }
            } else {
                networkUsageEventListener$State$clear$1 = new NetworkUsageEventListener$State$clear$1(this, continuation);
            }
            Object obj = networkUsageEventListener$State$clear$1.result;
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i2 = networkUsageEventListener$State$clear$1.label;
            if (i2 == 0) {
                hzg.W(obj);
                mil milVar2 = this.mutex;
                networkUsageEventListener$State$clear$1.L$0 = milVar2;
                networkUsageEventListener$State$clear$1.label = 1;
                if (milVar2.a(networkUsageEventListener$State$clear$1) == vo6Var) {
                    return vo6Var;
                }
                milVar = milVar2;
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                milVar = (mil) networkUsageEventListener$State$clear$1.L$0;
                hzg.W(obj);
            }
            try {
                this.sizePerSessionRequest += getWindowRequestSizeTotal();
                this.sizePerSessionResponse += getWindowResponseSizeTotal();
                this.sizePerWindowRequest.clear();
                this.sizePerWindowResponse.clear();
                this.urlsPerWindow.clear();
                return Unit.a;
            } finally {
                milVar.c(null);
            }
        }

        public final mil getMutex() {
            return this.mutex;
        }

        public final long getSessionNetworkSizeTotal() {
            return this.sizePerSessionRequest + this.sizePerSessionResponse;
        }

        /* JADX INFO: renamed from: getSessionRequestSizeTotal, reason: from getter */
        public final long getSizePerSessionRequest() {
            return this.sizePerSessionRequest;
        }

        /* JADX INFO: renamed from: getSessionResponseSizeTotal, reason: from getter */
        public final long getSizePerSessionResponse() {
            return this.sizePerSessionResponse;
        }

        public final Map<String, Long> getTop5UrlsPerWindow() {
            Map<Long, String> map = this.urlsPerWindow;
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<Long, String> entry : map.entrySet()) {
                String value = entry.getValue();
                Long l = this.sizePerWindowRequest.get(entry.getKey());
                long jLongValue = 0;
                if (l != null) {
                    long jLongValue2 = l.longValue();
                    Long l2 = this.sizePerWindowResponse.get(entry.getKey());
                    jLongValue = (l2 != null ? l2.longValue() : 0L) + jLongValue2;
                }
                arrayList.add(new Pair(value, Long.valueOf(jLongValue)));
            }
            return sjk.l(CollectionsKt.F0(5, CollectionsKt.B0(arrayList, new Comparator() { // from class: com.alltrails.alltrails.apiclient.NetworkUsageEventListener$State$getTop5UrlsPerWindow$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ed5.b((Long) ((Pair) t2).c, (Long) ((Pair) t).c);
                }
            })));
        }

        public final double getWindowNetworkSizeAverage() {
            return (getWindowRequestSizeTotal() + getWindowResponseSizeTotal()) / ((((double) this.sizePerWindowRequest.size()) + ((double) this.sizePerWindowResponse.size())) / 2.0d);
        }

        public final long getWindowNetworkSizeTotal() {
            return CollectionsKt.E0(this.sizePerWindowResponse.values()) + CollectionsKt.E0(this.sizePerWindowRequest.values());
        }

        public final String getWindowRequestCount() {
            return String.valueOf(this.sizePerWindowRequest.size());
        }

        public final double getWindowRequestSizeAverage() {
            return CollectionsKt.M(this.sizePerWindowRequest.values());
        }

        public final long getWindowRequestSizeTotal() {
            return CollectionsKt.E0(this.sizePerWindowRequest.values());
        }

        public final String getWindowResponseCount() {
            return String.valueOf(this.sizePerWindowResponse.size());
        }

        public final double getWindowResponseSizeAverage() {
            return CollectionsKt.M(this.sizePerWindowResponse.values());
        }

        public final long getWindowResponseSizeTotal() {
            return CollectionsKt.E0(this.sizePerWindowResponse.values());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/alltrails/alltrails/apiclient/NetworkUsageEventListener$SyncState;", "Lryx;", "<init>", "()V", "", "reset", "", "getAndResetTotal", "()J", "Lxv3;", "call", "byteCount", "addSyncBytesIfTagged", "(Lxv3;J)V", "Ljava/util/concurrent/atomic/AtomicLong;", "syncBytesTransferred", "Ljava/util/concurrent/atomic/AtomicLong;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class SyncState implements ryx {
        private final AtomicLong syncBytesTransferred = new AtomicLong(0);

        public final void addSyncBytesIfTagged(xv3 call, long byteCount) {
            call.getClass();
            if (syx.class.cast(((n1s) call).c.e.get(syx.class)) != null) {
                this.syncBytesTransferred.addAndGet(byteCount);
            }
        }

        @Override // defpackage.ryx
        public long getAndResetTotal() {
            return this.syncBytesTransferred.getAndSet(0L);
        }

        @Override // defpackage.ryx
        public void reset() {
            this.syncBytesTransferred.set(0L);
        }
    }

    /* JADX INFO: renamed from: com.alltrails.alltrails.apiclient.NetworkUsageEventListener$requestBodyEnd$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 4, 0})
    @pf8(c = "com.alltrails.alltrails.apiclient.NetworkUsageEventListener$requestBodyEnd$1", f = "NetworkUsageEventListener.kt", l = {SyslogConstants.LOG_AUDIT}, m = "invokeSuspend", v = 2)
    public static final class AnonymousClass1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $byteCount;
        final /* synthetic */ xv3 $call;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(xv3 xv3Var, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$call = xv3Var;
            this.$byteCount = j;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NetworkUsageEventListener.this.new AnonymousClass1(this.$call, this.$byteCount, continuation);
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
                State state = NetworkUsageEventListener.this.state;
                xv3 xv3Var = this.$call;
                long j = this.$byteCount;
                this.label = 1;
                if (state.appendSizeForRequest(xv3Var, j, this) == vo6Var) {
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

    /* JADX INFO: renamed from: com.alltrails.alltrails.apiclient.NetworkUsageEventListener$requestHeadersEnd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 4, 0})
    @pf8(c = "com.alltrails.alltrails.apiclient.NetworkUsageEventListener$requestHeadersEnd$1", f = "NetworkUsageEventListener.kt", l = {98}, m = "invokeSuspend", v = 2)
    public static final class C01051 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ xv3 $call;
        final /* synthetic */ n6t $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01051(xv3 xv3Var, n6t n6tVar, Continuation<? super C01051> continuation) {
            super(2, continuation);
            this.$call = xv3Var;
            this.$request = n6tVar;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NetworkUsageEventListener.this.new C01051(this.$call, this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((C01051) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                State state = NetworkUsageEventListener.this.state;
                xv3 xv3Var = this.$call;
                long jD = this.$request.c.d();
                this.label = 1;
                if (state.appendSizeForRequest(xv3Var, jD, this) == vo6Var) {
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

    /* JADX INFO: renamed from: com.alltrails.alltrails.apiclient.NetworkUsageEventListener$responseBodyEnd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 4, 0})
    @pf8(c = "com.alltrails.alltrails.apiclient.NetworkUsageEventListener$responseBodyEnd$1", f = "NetworkUsageEventListener.kt", l = {115}, m = "invokeSuspend", v = 2)
    public static final class C01061 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $byteCount;
        final /* synthetic */ xv3 $call;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01061(xv3 xv3Var, long j, Continuation<? super C01061> continuation) {
            super(2, continuation);
            this.$call = xv3Var;
            this.$byteCount = j;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NetworkUsageEventListener.this.new C01061(this.$call, this.$byteCount, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((C01061) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                State state = NetworkUsageEventListener.this.state;
                xv3 xv3Var = this.$call;
                long j = this.$byteCount;
                this.label = 1;
                if (state.appendSizeForResponse(xv3Var, j, this) == vo6Var) {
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

    /* JADX INFO: renamed from: com.alltrails.alltrails.apiclient.NetworkUsageEventListener$responseHeadersEnd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 4, 0})
    @pf8(c = "com.alltrails.alltrails.apiclient.NetworkUsageEventListener$responseHeadersEnd$1", f = "NetworkUsageEventListener.kt", l = {109}, m = "invokeSuspend", v = 2)
    public static final class C01071 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ xv3 $call;
        final /* synthetic */ kbt $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01071(xv3 xv3Var, kbt kbtVar, Continuation<? super C01071> continuation) {
            super(2, continuation);
            this.$call = xv3Var;
            this.$response = kbtVar;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NetworkUsageEventListener.this.new C01071(this.$call, this.$response, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((C01071) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                State state = NetworkUsageEventListener.this.state;
                xv3 xv3Var = this.$call;
                long jD = this.$response.g.d();
                this.label = 1;
                if (state.appendSizeForResponse(xv3Var, jD, this) == vo6Var) {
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

    public NetworkUsageEventListener(ofy ofyVar, to6 to6Var, io6 io6Var) {
        ofyVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        this.telemetry = ofyVar;
        this.scope = to6Var;
        this.dispatcher = io6Var;
        this.state = new State();
        this.clientName = HttpClientName.Unknown;
        SyncState syncState = new SyncState();
        this.syncState = syncState;
        this.syncNetworkByteCounter = syncState;
        vu9 vu9Var = wu9.c;
        long jF = wu9.f(bb20.G0(5, cv9.MINUTES));
        Timer timer = new Timer(false);
        timer.schedule(new TimerTask() { // from class: com.alltrails.alltrails.apiclient.NetworkUsageEventListener$special$$inlined$timer$default$1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                ln1.f0(this.this$0.scope, this.this$0.dispatcher, null, new NetworkUsageEventListener$time$1$1(this.this$0, null), 2);
            }
        }, 50L, jF);
        this.time = timer;
    }

    public final HttpClientName getClientName() {
        return this.clientName;
    }

    public ryx getSyncNetworkByteCounter() {
        return this.syncNetworkByteCounter;
    }

    public final Timer getTime() {
        return this.time;
    }

    @Override // defpackage.pxa
    public void requestBodyEnd(xv3 call, long byteCount) {
        call.getClass();
        super.requestBodyEnd(call, byteCount);
        this.syncState.addSyncBytesIfTagged(call, byteCount);
        ln1.f0(this.scope, this.dispatcher, null, new AnonymousClass1(call, byteCount, null), 2);
    }

    @Override // defpackage.pxa
    public void requestHeadersEnd(xv3 call, n6t request) {
        call.getClass();
        request.getClass();
        super.requestHeadersEnd(call, request);
        ln1.f0(this.scope, this.dispatcher, null, new C01051(call, request, null), 2);
    }

    @Override // defpackage.pxa
    public void responseBodyEnd(xv3 call, long byteCount) {
        call.getClass();
        this.syncState.addSyncBytesIfTagged(call, byteCount);
        ln1.f0(this.scope, this.dispatcher, null, new C01061(call, byteCount, null), 2);
    }

    @Override // defpackage.pxa
    public void responseHeadersEnd(xv3 call, kbt response) {
        call.getClass();
        response.getClass();
        super.responseHeadersEnd(call, response);
        ln1.f0(this.scope, this.dispatcher, null, new C01071(call, response, null), 2);
    }

    public final void setClientName(HttpClientName httpClientName) {
        httpClientName.getClass();
        this.clientName = httpClientName;
    }

    private static /* synthetic */ void getDispatcher$annotations() {
    }

    private static /* synthetic */ void getScope$annotations() {
    }
}
