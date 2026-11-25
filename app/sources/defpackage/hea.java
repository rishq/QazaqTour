package defpackage;

import com.qazaqtour.model.rpc.response.UserCollectionResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lhea;", "", "Llbt;", "Lcom/qazaqtour/model/rpc/response/UserCollectionResponse;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "infra-network-service-garmin"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface hea {
    @lro("garmin/auth/unlink")
    Object c(Continuation<? super lbt<UserCollectionResponse>> continuation);
}
