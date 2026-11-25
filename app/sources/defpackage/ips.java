package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.alltrails.model.rpc.response.UserCollectionResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b`\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u000e\u001a\u00020\rH§@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0011\u001a\u00020\bH§@¢\u0006\u0004\b\u0012\u0010\fJ \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u0013\u0010\fJ \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u0014\u0010\f¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lips;", "", "Lxps;", "registerSubscriptionRequest", "Llbt;", "Lcom/alltrails/model/rpc/response/UserCollectionResponse;", "f", "(Lxps;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmjx;", "subscriptionChangeRequest", "Lnjx;", "b", "(Lmjx;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqnx;", "subscriptionUpgradeRequest", "e", "(Lqnx;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerDowngradeCancellationRequest", "c", DateTokenConverter.CONVERTER_KEY, "a", "infra-purchases-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface ips {
    @lro("retail/google/renewal_offer_claims")
    Object a(@sf3 mjx mjxVar, Continuation<? super lbt<njx>> continuation);

    @lro("retail/google/subscription_downgrades")
    Object b(@sf3 mjx mjxVar, Continuation<? super lbt<njx>> continuation);

    @lro("retail/google/subscription_downgrade_cancellations")
    Object c(@sf3 mjx mjxVar, Continuation<? super lbt<njx>> continuation);

    @lro("retail/google/subscription_reactivations")
    Object d(@sf3 mjx mjxVar, Continuation<? super lbt<njx>> continuation);

    @lro("retail/google/subscription_upgrades")
    Object e(@sf3 qnx qnxVar, Continuation<? super lbt<njx>> continuation);

    @lro("retail/google/subscriptions")
    Object f(@sf3 xps xpsVar, Continuation<? super lbt<UserCollectionResponse>> continuation);
}
