package com.alltrails.alltrails.apiclient;

import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.tfj;
import defpackage.to6;
import defpackage.vo6;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 4, 0})
@pf8(c = "com.alltrails.alltrails.apiclient.NetworkUsageEventListener$time$1$1", f = "NetworkUsageEventListener.kt", l = {84}, m = "invokeSuspend", v = 2)
public final class NetworkUsageEventListener$time$1$1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ NetworkUsageEventListener this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkUsageEventListener$time$1$1(NetworkUsageEventListener networkUsageEventListener, Continuation<? super NetworkUsageEventListener$time$1$1> continuation) {
        super(2, continuation);
        this.this$0 = networkUsageEventListener;
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetworkUsageEventListener$time$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
        return ((NetworkUsageEventListener$time$1$1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            hzg.W(obj);
            NetworkUsageEventListener networkUsageEventListener = this.this$0;
            StringBuilder sb = new StringBuilder(networkUsageEventListener.getClientName() + " :: ");
            sb.append("bytes per request, last 5 mins: ");
            sb.append("(avg: " + networkUsageEventListener.state.getWindowRequestSizeAverage() + "), ");
            sb.append("(total: " + networkUsageEventListener.state.getWindowRequestSizeTotal() + ")");
            tfj.b(this.this$0.telemetry.a(), "NetworkUsageEventListener", sb.toString(), null, 12);
            NetworkUsageEventListener networkUsageEventListener2 = this.this$0;
            StringBuilder sb2 = new StringBuilder(networkUsageEventListener2.getClientName() + " :: ");
            sb2.append("bytes per response, last 5 mins: ");
            sb2.append("(avg: " + networkUsageEventListener2.state.getWindowResponseSizeAverage() + "), ");
            sb2.append("(total: " + networkUsageEventListener2.state.getWindowResponseSizeTotal() + ")");
            tfj.b(this.this$0.telemetry.a(), "NetworkUsageEventListener", sb2.toString(), null, 12);
            NetworkUsageEventListener networkUsageEventListener3 = this.this$0;
            StringBuilder sb3 = new StringBuilder(networkUsageEventListener3.getClientName() + " :: ");
            sb3.append("bytes per req/res, last 5 mins: ");
            sb3.append("(avg: " + networkUsageEventListener3.state.getWindowNetworkSizeAverage() + "), ");
            sb3.append("(total: " + networkUsageEventListener3.state.getWindowNetworkSizeTotal() + ")");
            tfj.b(this.this$0.telemetry.a(), "NetworkUsageEventListener", sb3.toString(), null, 12);
            NetworkUsageEventListener networkUsageEventListener4 = this.this$0;
            StringBuilder sb4 = new StringBuilder(networkUsageEventListener4.getClientName() + " :: ");
            sb4.append("Count of req/res, last 5 mins: ");
            sb4.append("(req: " + networkUsageEventListener4.state.getWindowRequestCount() + "), ");
            sb4.append("(res: " + networkUsageEventListener4.state.getWindowResponseCount() + ")");
            tfj.b(this.this$0.telemetry.a(), "NetworkUsageEventListener", sb4.toString(), null, 12);
            NetworkUsageEventListener networkUsageEventListener5 = this.this$0;
            StringBuilder sb5 = new StringBuilder(networkUsageEventListener5.getClientName() + " :: ");
            sb5.append("Largest 5 urls in window: ");
            sb5.append(CollectionsKt.b0(networkUsageEventListener5.state.getTop5UrlsPerWindow().entrySet(), ", ", null, null, new Function1<Map.Entry<? extends String, ? extends Long>, CharSequence>() { // from class: com.alltrails.alltrails.apiclient.NetworkUsageEventListener$time$1$1$9$1
                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(Map.Entry<String, Long> entry) {
                    entry.getClass();
                    String key = entry.getKey();
                    return "(url: " + ((Object) key) + ", size: " + entry.getValue() + ")";
                }
            }, 30));
            tfj.b(this.this$0.telemetry.a(), "NetworkUsageEventListener", sb5.toString(), null, 12);
            NetworkUsageEventListener.State state = this.this$0.state;
            this.label = 1;
            if (state.clear(this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        NetworkUsageEventListener networkUsageEventListener6 = this.this$0;
        StringBuilder sb6 = new StringBuilder(networkUsageEventListener6.getClientName() + " :: ");
        sb6.append("bytes in session: ");
        sb6.append("(req: " + networkUsageEventListener6.state.getSizePerSessionRequest() + "), ");
        sb6.append("(res: " + networkUsageEventListener6.state.getSizePerSessionResponse() + "), ");
        sb6.append("(total: " + networkUsageEventListener6.state.getSessionNetworkSizeTotal() + ")");
        tfj.b(this.this$0.telemetry.a(), "NetworkUsageEventListener", sb6.toString(), null, 12);
        return Unit.a;
    }
}
