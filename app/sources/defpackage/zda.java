package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.alltrails.model.rpc.response.UserCollectionResponse;
import io.ktor.http.auth.HttpAuthHeader;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J*\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\t\u0010\nJ4\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u000b\u001a\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u00022\b\b\u0001\u0010\r\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lzda;", "", "", "oauthToken", "oauthTokenSecret", "Llbt;", "Lcom/alltrails/model/rpc/response/UserCollectionResponse;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "code", "codeVerifier", "redirectUri", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "infra-network-service-garmin"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface zda {
    @mud
    @lro("garmin/auth")
    Object a(@dvc(HttpAuthHeader.Parameters.OAuthToken) String str, Continuation<? super lbt<UserCollectionResponse>> continuation);

    @mud
    @lro("garmin/auth")
    Object b(@dvc("code") String str, @dvc("code_verifier") String str2, @dvc("redirect_uri") String str3, Continuation<? super lbt<UserCollectionResponse>> continuation);

    @mud
    @lro("garmin/auth")
    Object d(@dvc(HttpAuthHeader.Parameters.OAuthToken) String str, @dvc(HttpAuthHeader.Parameters.OAuthTokenSecret) String str2, Continuation<? super lbt<UserCollectionResponse>> continuation);
}
