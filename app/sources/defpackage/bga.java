package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\nJ*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\t¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lbga;", "", "", "mapId", "", "invitationLocalePrefix", "Llbt;", "Lbga$a;", "b", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "feature-tagalong-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface bga {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006¨\u0006\u000f"}, d2 = {"Lbga$a;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", RtspHeaders.Values.URL, "getMapSlug", "mapSlug", "c", "invitationToken", DateTokenConverter.CONVERTER_KEY, "getInvitationTokenParamKey", "invitationTokenParamKey", "feature-tagalong-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName(RtspHeaders.Values.URL)
        private final String url;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("map_slug")
        private final String mapSlug;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("invitation_token")
        private final String invitationToken;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("invitation_token_param_key")
        private final String invitationTokenParamKey;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getInvitationToken() {
            return this.invitationToken;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.url, aVar.url) && Intrinsics.f(this.mapSlug, aVar.mapSlug) && Intrinsics.f(this.invitationToken, aVar.invitationToken) && Intrinsics.f(this.invitationTokenParamKey, aVar.invitationTokenParamKey);
        }

        public final int hashCode() {
            return ((((((this.url == null ? 0 : this.url.hashCode()) * 31) + (this.mapSlug == null ? 0 : this.mapSlug.hashCode())) * 31) + (this.invitationToken == null ? 0 : this.invitationToken.hashCode())) * 31) + (this.invitationTokenParamKey != null ? this.invitationTokenParamKey.hashCode() : 0);
        }

        public final String toString() {
            String str = this.url;
            String str2 = this.mapSlug;
            return rr4.r(rr4.w("TagalongInvitationApiModel(url=", str, ", mapSlug=", str2, ", invitationToken="), this.invitationToken, ", invitationTokenParamKey=", this.invitationTokenParamKey, ")");
        }
    }

    @lro("maps/{mapId}/invitations")
    Object b(@pqp("mapId") long j, @itr("invitation_locale_prefix") String str, Continuation<? super lbt<a>> continuation);
}
