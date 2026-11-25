package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.appsflyer.AdRevenueScheme;
import com.google.gson.annotations.SerializedName;
import com.mapbox.common.HttpHeaders;
import com.mapbox.common.MapboxServices;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lkfa;", "", "Llbt;", "Lkfa$a;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface kfa {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0003\bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR$\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0003\u0010\u0011¨\u0006\u0013"}, d2 = {"Lkfa$a;", "", "Lkfa$a$a;", "a", "Lkfa$a$a;", "getMeta", "()Lkfa$a$a;", "meta", "b", "Ljava/lang/Object;", "getPageInfo", "()Ljava/lang/Object;", "pageInfo", "", "Lkfa$a$b;", "c", "Ljava/util/List;", "()Ljava/util/List;", "users", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("meta")
        private final C0058a meta;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("pageInfo")
        private final Object pageInfo;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("users")
        private final List<b> users;

        /* JADX INFO: renamed from: kfa$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0011"}, d2 = {"Lkfa$a$a;", "", "", "a", "Ljava/lang/Integer;", "getItems", "()Ljava/lang/Integer;", "items", "", "b", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "status", "c", "getTimestamp", "timestamp", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0058a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("items")
            private final Integer items;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("status")
            private final String status;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("timestamp")
            private final String timestamp;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0058a)) {
                    return false;
                }
                C0058a c0058a = (C0058a) obj;
                return Intrinsics.f(this.items, c0058a.items) && Intrinsics.f(this.status, c0058a.status) && Intrinsics.f(this.timestamp, c0058a.timestamp);
            }

            public final int hashCode() {
                return ((((this.items == null ? 0 : this.items.hashCode()) * 31) + (this.status == null ? 0 : this.status.hashCode())) * 31) + (this.timestamp != null ? this.timestamp.hashCode() : 0);
            }

            public final String toString() {
                Integer num = this.items;
                String str = this.status;
                String str2 = this.timestamp;
                StringBuilder sb = new StringBuilder("Meta(items=");
                sb.append(num);
                sb.append(", status=");
                sb.append(str);
                sb.append(", timestamp=");
                return u.p(sb, str2, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u0003\t\u0014\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R$\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0003\u0010\fR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010#\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0014\u0010\"R\u001c\u0010&\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u0004\u001a\u0004\b%\u0010\u0006R\u001c\u0010(\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R\u001c\u0010*\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006R\u001c\u0010-\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u0010\u001a\u0004\b,\u0010\u0012R\u001c\u00100\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010\u0004\u001a\u0004\b/\u0010\u0006R\u001c\u00103\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010\u0010\u001a\u0004\b2\u0010\u0012R\u001c\u00106\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010!\u001a\u0004\b5\u0010\"R\u001c\u00108\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u001c\u0010:\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010!\u001a\u0004\b'\u0010\"R\u001c\u0010<\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010!\u001a\u0004\b)\u0010\"R\u001c\u0010?\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010\u0004\u001a\u0004\b>\u0010\u0006R\u001c\u0010B\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b@\u0010\u0010\u001a\u0004\bA\u0010\u0012R\u001c\u0010E\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bC\u0010\u0010\u001a\u0004\bD\u0010\u0012R\u001c\u0010G\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bF\u0010!\u001a\u0004\b+\u0010\"R\u001c\u0010J\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bH\u0010\u0010\u001a\u0004\bI\u0010\u0012R\u001c\u0010L\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bK\u0010\u0004\u001a\u0004\b.\u0010\u0006R\u001c\u0010N\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bM\u0010!\u001a\u0004\b1\u0010\"R\u001c\u0010Q\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bO\u0010\u0004\u001a\u0004\bP\u0010\u0006R\u001c\u0010V\u001a\u0004\u0018\u00010R8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\b4\u0010UR\u001c\u0010X\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bW\u0010!\u001a\u0004\b7\u0010\"R\u001c\u0010Z\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bY\u0010\u0004\u001a\u0004\b9\u0010\u0006R\u001c\u0010\\\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b[\u0010\u0010\u001a\u0004\b;\u0010\u0012R\u001c\u0010^\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b]\u0010\u0004\u001a\u0004\b=\u0010\u0006R\u001c\u0010`\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b_\u0010!\u001a\u0004\b@\u0010\"R\u001c\u0010f\u001a\u0004\u0018\u00010a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001c\u0010h\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\bI\u0010g\u001a\u0004\bh\u0010iR\u001c\u0010k\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bj\u0010\u0010\u001a\u0004\bb\u0010\u0012R\u001c\u0010n\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\bl\u0010g\u001a\u0004\bm\u0010iR\u001c\u0010p\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bo\u0010\u0004\u001a\u0004\bC\u0010\u0006R\u001c\u0010r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bq\u0010\u0004\u001a\u0004\bF\u0010\u0006R\u001c\u0010t\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bs\u0010!\u001a\u0004\bK\u0010\"R\u001c\u0010v\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bu\u0010!\u001a\u0004\bM\u0010\"R\u001c\u0010x\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bw\u0010\u0004\u001a\u0004\bS\u0010\u0006R\u001c\u0010}\u001a\u0004\u0018\u00010y8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\bW\u0010|R\u001c\u0010\u007f\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b~\u0010!\u001a\u0004\b[\u0010\"R\u001f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010!\u001a\u0005\b\u0081\u0001\u0010\"R\u001e\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u0083\u0001\u0010\u0004\u001a\u0004\b]\u0010\u0006R\u001c\u0010\u0086\u0001\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u0085\u0001\u0010\u0004\u001a\u0004\bY\u0010\u0006R!\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0006X\u0087\u0004¢\u0006\u000f\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0005\bH\u0010\u008a\u0001R\u001e\u0010\u008f\u0001\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u000f\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0005\b_\u0010\u008e\u0001R\u001e\u0010\u0091\u0001\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u000f\n\u0006\b\u0090\u0001\u0010\u008d\u0001\u001a\u0005\b\t\u0010\u008e\u0001R\u001e\u0010\u0093\u0001\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u000f\n\u0006\b\u0092\u0001\u0010\u008d\u0001\u001a\u0005\b\u000f\u0010\u008e\u0001R\"\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u0094\u0001\u0010\n\u001a\u0004\b \u0010\fR\"\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u0096\u0001\u0010\n\u001a\u0004\bO\u0010\fR%\u0010\u0099\u0001\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010\n\u001a\u0005\b\u0098\u0001\u0010\f¨\u0006\u009a\u0001"}, d2 = {"Lkfa$a$b;", "", "", "a", "Ljava/lang/String;", "getAboutMe", "()Ljava/lang/String;", "aboutMe", "", "b", "Ljava/util/List;", "getActivities", "()Ljava/util/List;", "activities", "", "c", "Ljava/lang/Boolean;", "getAdmin", "()Ljava/lang/Boolean;", "admin", DateTokenConverter.CONVERTER_KEY, "getAppleConnected", "appleConnected", "e", "audiences", "Lkfa$a$b$a;", "f", "Lkfa$a$b$a;", "getCalorieInfo", "()Lkfa$a$b$a;", "calorieInfo", "", "g", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "completed", "h", "getCreated", "created", IntegerTokenConverter.CONVERTER_KEY, "displaySpeed", "j", "email", "k", "getEmailNone", "emailNone", "l", "getExpirationDate", "expirationDate", "m", "getFacebookConnected", "facebookConnected", "n", "getFavorites", "favorites", "o", "firstName", "p", "followers", "q", "following", "r", "getFormattedLocation", "formattedLocation", "s", "getGarminConnected", "garminConnected", "t", "getGoogleConnected", "googleConnected", "u", "id", "v", "G", "isTrialEligible", "w", "lastName", "x", "lists", "y", "getLocale", "locale", "Lkfa$a$b$b;", "z", "Lkfa$a$b$b;", "()Lkfa$a$b$b;", "location", "A", MapboxServices.MAPS, "B", "marketingLangPreference", "C", "metric", "D", "phone", "E", "photos", "Lkfa$a$b$c;", "F", "Lkfa$a$b$c;", "getPrivacyPolicy", "()Lkfa$a$b$c;", "privacyPolicy", "Ljava/lang/Object;", "isPrivate", "()Ljava/lang/Object;", "H", "isPremium", "I", "getProfilePhoto", "profilePhoto", "J", "referralCode", "K", "referralLink", "L", "reputation", "M", "reviews", "N", "slug", "Lkfa$a$b$d;", "O", "Lkfa$a$b$d;", "()Lkfa$a$b$d;", "subscription", "P", "tracks", "Q", "getTreesPlanted", "treesPlanted", "R", "username", "S", "subscriptionTier", "", "T", "Ljava/lang/Long;", "()Ljava/lang/Long;", "reiMemberId", "U", "Z", "()Z", "isPlusToPeakDiscountEligible", "V", "canPurchaseNewSubscription", "W", "canUpgradeExistingSubscription", "X", "featureEntitlements", "Y", "serverPreviewableFeatures", "getDevices", "devices", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class b {

            /* JADX INFO: renamed from: A, reason: from kotlin metadata */
            @SerializedName(MapboxServices.MAPS)
            private final Integer maps;

            /* JADX INFO: renamed from: B, reason: from kotlin metadata */
            @SerializedName("marketingLangPreference")
            private final String marketingLangPreference;

            /* JADX INFO: renamed from: C, reason: from kotlin metadata */
            @SerializedName("metric")
            private final Boolean metric;

            /* JADX INFO: renamed from: D, reason: from kotlin metadata */
            @SerializedName("phone")
            private final String phone;

            /* JADX INFO: renamed from: E, reason: from kotlin metadata */
            @SerializedName("photos")
            private final Integer photos;

            /* JADX INFO: renamed from: F, reason: from kotlin metadata */
            @SerializedName("privacyPolicy")
            private final c privacyPolicy;

            /* JADX INFO: renamed from: G, reason: from kotlin metadata */
            @SerializedName("private")
            private final Object isPrivate;

            /* JADX INFO: renamed from: H, reason: from kotlin metadata */
            @SerializedName("pro")
            private final Boolean isPremium;

            /* JADX INFO: renamed from: I, reason: from kotlin metadata */
            @SerializedName("profilePhoto")
            private final Object profilePhoto;

            /* JADX INFO: renamed from: J, reason: from kotlin metadata */
            @SerializedName("referralCode")
            private final String referralCode;

            /* JADX INFO: renamed from: K, reason: from kotlin metadata */
            @SerializedName("referral_link")
            private final String referralLink;

            /* JADX INFO: renamed from: L, reason: from kotlin metadata */
            @SerializedName("reputation")
            private final Integer reputation;

            /* JADX INFO: renamed from: M, reason: from kotlin metadata */
            @SerializedName("reviews")
            private final Integer reviews;

            /* JADX INFO: renamed from: N, reason: from kotlin metadata */
            @SerializedName("slug")
            private final String slug;

            /* JADX INFO: renamed from: O, reason: from kotlin metadata */
            @SerializedName("subscription")
            private final d subscription;

            /* JADX INFO: renamed from: P, reason: from kotlin metadata */
            @SerializedName("tracks")
            private final Integer tracks;

            /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
            @SerializedName("trees_planted")
            private final Integer treesPlanted;

            /* JADX INFO: renamed from: R, reason: from kotlin metadata */
            @SerializedName("username")
            private final String username;

            /* JADX INFO: renamed from: S, reason: from kotlin metadata */
            @SerializedName("subscriptionTier")
            private final String subscriptionTier;

            /* JADX INFO: renamed from: T, reason: from kotlin metadata */
            @SerializedName("reiMemberId")
            private final Long reiMemberId;

            /* JADX INFO: renamed from: U, reason: from kotlin metadata */
            @SerializedName("isSpecialPeakPromoEligible")
            private final boolean isPlusToPeakDiscountEligible;

            /* JADX INFO: renamed from: V, reason: from kotlin metadata */
            @SerializedName("canPurchaseNewSubscription")
            private final boolean canPurchaseNewSubscription;

            /* JADX INFO: renamed from: W, reason: from kotlin metadata */
            @SerializedName("canUpgradeExistingSubscription")
            private final boolean canUpgradeExistingSubscription;

            /* JADX INFO: renamed from: X, reason: from kotlin metadata */
            @SerializedName("featureEntitlements")
            private final List<String> featureEntitlements;

            /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
            @SerializedName("previewFeatureEntitlements")
            private final List<String> serverPreviewableFeatures;

            /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
            @SerializedName("devices")
            private final List<Object> devices;

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("aboutMe")
            private final String aboutMe;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("activities")
            private final List<Object> activities;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("admin")
            private final Boolean admin;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("appleConnected")
            private final Boolean appleConnected;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @SerializedName("audiences")
            private final List<String> audiences;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @SerializedName("calorieInfo")
            private final C0059a calorieInfo;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @SerializedName("completed")
            private final Integer completed;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @SerializedName("created")
            private final String created;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            @SerializedName("displaySpeed")
            private final Boolean displaySpeed;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            @SerializedName("email")
            private final String email;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata */
            @SerializedName("email_none")
            private final Boolean emailNone;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata */
            @SerializedName("expirationDate")
            private final String expirationDate;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata */
            @SerializedName("facebookConnected")
            private final Boolean facebookConnected;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata */
            @SerializedName("favorites")
            private final Integer favorites;

            /* JADX INFO: renamed from: o, reason: from kotlin metadata */
            @SerializedName("firstName")
            private final String firstName;

            /* JADX INFO: renamed from: p, reason: from kotlin metadata */
            @SerializedName("followers")
            private final Integer followers;

            /* JADX INFO: renamed from: q, reason: from kotlin metadata */
            @SerializedName("following")
            private final Integer following;

            /* JADX INFO: renamed from: r, reason: from kotlin metadata */
            @SerializedName("formattedLocation")
            private final String formattedLocation;

            /* JADX INFO: renamed from: s, reason: from kotlin metadata */
            @SerializedName("garminConnected")
            private final Boolean garminConnected;

            /* JADX INFO: renamed from: t, reason: from kotlin metadata */
            @SerializedName("googleConnected")
            private final Boolean googleConnected;

            /* JADX INFO: renamed from: u, reason: from kotlin metadata */
            @SerializedName("id")
            private final Integer id;

            /* JADX INFO: renamed from: v, reason: from kotlin metadata */
            @SerializedName("isPromoEligible")
            private final Boolean isTrialEligible;

            /* JADX INFO: renamed from: w, reason: from kotlin metadata */
            @SerializedName("lastName")
            private final String lastName;

            /* JADX INFO: renamed from: x, reason: from kotlin metadata */
            @SerializedName("lists")
            private final Integer lists;

            /* JADX INFO: renamed from: y, reason: from kotlin metadata */
            @SerializedName("locale")
            private final String locale;

            /* JADX INFO: renamed from: z, reason: from kotlin metadata */
            @SerializedName("location")
            private final C0060b location;

            /* JADX INFO: renamed from: kfa$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\f¨\u0006\u0017"}, d2 = {"Lkfa$a$b$a;", "", "", "a", "Ljava/lang/Double;", "getAge", "()Ljava/lang/Double;", HttpHeaders.AGE, "", "b", "Ljava/lang/String;", "getBirthday", "()Ljava/lang/String;", "birthday", "c", "getHeight", "height", DateTokenConverter.CONVERTER_KEY, "getSex", "sex", "e", "getWeight", "weight", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class C0059a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName(HttpHeaders.AGE)
                private final Double age;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("birthday")
                private final String birthday;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("height")
                private final String height;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                @SerializedName("sex")
                private final String sex;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                @SerializedName("weight")
                private final String weight;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0059a)) {
                        return false;
                    }
                    C0059a c0059a = (C0059a) obj;
                    return Intrinsics.f(this.age, c0059a.age) && Intrinsics.f(this.birthday, c0059a.birthday) && Intrinsics.f(this.height, c0059a.height) && Intrinsics.f(this.sex, c0059a.sex) && Intrinsics.f(this.weight, c0059a.weight);
                }

                public final int hashCode() {
                    return ((((((((this.age == null ? 0 : this.age.hashCode()) * 31) + (this.birthday == null ? 0 : this.birthday.hashCode())) * 31) + (this.height == null ? 0 : this.height.hashCode())) * 31) + (this.sex == null ? 0 : this.sex.hashCode())) * 31) + (this.weight != null ? this.weight.hashCode() : 0);
                }

                public final String toString() {
                    Double d = this.age;
                    String str = this.birthday;
                    String str2 = this.height;
                    String str3 = this.sex;
                    String str4 = this.weight;
                    StringBuilder sb = new StringBuilder("CalorieInfo(age=");
                    sb.append(d);
                    sb.append(", birthday=");
                    sb.append(str);
                    sb.append(", height=");
                    rr4.B(sb, str2, ", sex=", str3, ", weight=");
                    return u.p(sb, str4, ")");
                }
            }

            /* JADX INFO: renamed from: kfa$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\f\u0010\u0005R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u000f\u0010\u0005R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u0014\u0010\u0005R\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b\u0016\u0010\u0005R\u001c\u0010$\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u0010\u001a\u0004\b#\u0010\u0012R\u001c\u0010&\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u0004\u001a\u0004\b\u001b\u0010\u0005¨\u0006'"}, d2 = {"Lkfa$a$b$b;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "city", "", "b", "Ljava/lang/Long;", "()Ljava/lang/Long;", "cityId", "c", AdRevenueScheme.COUNTRY, "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Integer;", "getCountryId", "()Ljava/lang/Integer;", "countryId", "e", "countryName", "f", "Ljava/lang/Object;", "getLatitude", "()Ljava/lang/Object;", "latitude", "g", "getLongitude", "longitude", "h", "postalCode", IntegerTokenConverter.CONVERTER_KEY, "region", "j", "getRegionId", "regionId", "k", "regionName", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class C0060b {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("city")
                private final String city;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("cityId")
                private final Long cityId;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName(AdRevenueScheme.COUNTRY)
                private final String country;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                @SerializedName("countryId")
                private final Integer countryId;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                @SerializedName("countryName")
                private final String countryName;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                @SerializedName("latitude")
                private final Object latitude;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                @SerializedName("longitude")
                private final Object longitude;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata */
                @SerializedName("postalCode")
                private final String postalCode;

                /* JADX INFO: renamed from: i, reason: from kotlin metadata */
                @SerializedName("region")
                private final String region;

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                @SerializedName("regionId")
                private final Integer regionId;

                /* JADX INFO: renamed from: k, reason: from kotlin metadata */
                @SerializedName("regionName")
                private final String regionName;

                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getCity() {
                    return this.city;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final Long getCityId() {
                    return this.cityId;
                }

                /* JADX INFO: renamed from: c, reason: from getter */
                public final String getCountry() {
                    return this.country;
                }

                /* JADX INFO: renamed from: d, reason: from getter */
                public final String getCountryName() {
                    return this.countryName;
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final String getPostalCode() {
                    return this.postalCode;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0060b)) {
                        return false;
                    }
                    C0060b c0060b = (C0060b) obj;
                    return Intrinsics.f(this.city, c0060b.city) && Intrinsics.f(this.cityId, c0060b.cityId) && Intrinsics.f(this.country, c0060b.country) && Intrinsics.f(this.countryId, c0060b.countryId) && Intrinsics.f(this.countryName, c0060b.countryName) && Intrinsics.f(this.latitude, c0060b.latitude) && Intrinsics.f(this.longitude, c0060b.longitude) && Intrinsics.f(this.postalCode, c0060b.postalCode) && Intrinsics.f(this.region, c0060b.region) && Intrinsics.f(this.regionId, c0060b.regionId) && Intrinsics.f(this.regionName, c0060b.regionName);
                }

                /* JADX INFO: renamed from: f, reason: from getter */
                public final String getRegion() {
                    return this.region;
                }

                /* JADX INFO: renamed from: g, reason: from getter */
                public final String getRegionName() {
                    return this.regionName;
                }

                public final int hashCode() {
                    return ((((((((((((((((((((this.city == null ? 0 : this.city.hashCode()) * 31) + (this.cityId == null ? 0 : this.cityId.hashCode())) * 31) + (this.country == null ? 0 : this.country.hashCode())) * 31) + (this.countryId == null ? 0 : this.countryId.hashCode())) * 31) + (this.countryName == null ? 0 : this.countryName.hashCode())) * 31) + (this.latitude == null ? 0 : this.latitude.hashCode())) * 31) + (this.longitude == null ? 0 : this.longitude.hashCode())) * 31) + (this.postalCode == null ? 0 : this.postalCode.hashCode())) * 31) + (this.region == null ? 0 : this.region.hashCode())) * 31) + (this.regionId == null ? 0 : this.regionId.hashCode())) * 31) + (this.regionName != null ? this.regionName.hashCode() : 0);
                }

                public final String toString() {
                    String str = this.city;
                    Long l = this.cityId;
                    String str2 = this.country;
                    Integer num = this.countryId;
                    String str3 = this.countryName;
                    Object obj = this.latitude;
                    Object obj2 = this.longitude;
                    String str4 = this.postalCode;
                    String str5 = this.region;
                    Integer num2 = this.regionId;
                    String str6 = this.regionName;
                    StringBuilder sbH = hza.h("Location(city=", str, ", cityId=", l, ", country=");
                    h18.u(sbH, str2, ", countryId=", num, ", countryName=");
                    sbH.append(str3);
                    sbH.append(", latitude=");
                    sbH.append(obj);
                    sbH.append(", longitude=");
                    sbH.append(obj2);
                    sbH.append(", postalCode=");
                    sbH.append(str4);
                    sbH.append(", region=");
                    h18.u(sbH, str5, ", regionId=", num2, ", regionName=");
                    return u.p(sbH, str6, ")");
                }
            }

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0003\t\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012¨\u0006\u001d"}, d2 = {"Lkfa$a$b$c;", "", "Lkfa$a$b$c$a;", "a", "Lkfa$a$b$c$a;", "getContent", "()Lkfa$a$b$c$a;", "content", "Lkfa$a$b$c$b;", "b", "Lkfa$a$b$c$b;", "getProfile", "()Lkfa$a$b$c$b;", "profile", "", "c", "Ljava/lang/String;", "getSchemaVersion", "()Ljava/lang/String;", "schemaVersion", "Lkfa$a$b$c$c;", DateTokenConverter.CONVERTER_KEY, "Lkfa$a$b$c$c;", "getSocialNetwork", "()Lkfa$a$b$c$c;", "socialNetwork", "e", "getVersion", "version", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class c {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("content")
                private final C0061a content;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("profile")
                private final C0065b profile;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("schemaVersion")
                private final String schemaVersion;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                @SerializedName("socialNetwork")
                private final C0067c socialNetwork;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                @SerializedName("version")
                private final String version;

                /* JADX INFO: renamed from: kfa$a$b$c$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u0003\t\u000f\u0015\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lkfa$a$b$c$a;", "", "Lkfa$a$b$c$a$a;", "a", "Lkfa$a$b$c$a$a;", "getActivities", "()Lkfa$a$b$c$a$a;", "activities", "Lkfa$a$b$c$a$b;", "b", "Lkfa$a$b$c$a$b;", "getCompletedTrails", "()Lkfa$a$b$c$a$b;", "completedTrails", "Lkfa$a$b$c$a$c;", "c", "Lkfa$a$b$c$a$c;", "getCustomMaps", "()Lkfa$a$b$c$a$c;", "customMaps", "Lkfa$a$b$c$a$d;", DateTokenConverter.CONVERTER_KEY, "Lkfa$a$b$c$a$d;", "getFavoriteTrails", "()Lkfa$a$b$c$a$d;", "favoriteTrails", "Lkfa$a$b$c$a$e;", "e", "Lkfa$a$b$c$a$e;", "getLists", "()Lkfa$a$b$c$a$e;", "lists", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                public static final /* data */ class C0061a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @SerializedName("activities")
                    private final C0062a activities;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @SerializedName("completedTrails")
                    private final C0063b completedTrails;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    @SerializedName("customMaps")
                    private final C0064c customMaps;

                    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                    @SerializedName("favoriteTrails")
                    private final d favoriteTrails;

                    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                    @SerializedName("lists")
                    private final e lists;

                    /* JADX INFO: renamed from: kfa$a$b$c$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lkfa$a$b$c$a$a;", "", "", "a", "Ljava/lang/String;", "getVisibility", "()Ljava/lang/String;", "visibility", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                    public static final /* data */ class C0062a {

                        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                        @SerializedName("visibility")
                        private final String visibility;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof C0062a) && Intrinsics.f(this.visibility, ((C0062a) obj).visibility);
                        }

                        public final int hashCode() {
                            if (this.visibility == null) {
                                return 0;
                            }
                            return this.visibility.hashCode();
                        }

                        public final String toString() {
                            return d6e.B("Activities(visibility=", this.visibility, ")");
                        }
                    }

                    /* JADX INFO: renamed from: kfa$a$b$c$a$b, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lkfa$a$b$c$a$b;", "", "", "a", "Ljava/lang/String;", "getVisibility", "()Ljava/lang/String;", "visibility", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                    public static final /* data */ class C0063b {

                        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                        @SerializedName("visibility")
                        private final String visibility;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof C0063b) && Intrinsics.f(this.visibility, ((C0063b) obj).visibility);
                        }

                        public final int hashCode() {
                            if (this.visibility == null) {
                                return 0;
                            }
                            return this.visibility.hashCode();
                        }

                        public final String toString() {
                            return d6e.B("CompletedTrails(visibility=", this.visibility, ")");
                        }
                    }

                    /* JADX INFO: renamed from: kfa$a$b$c$a$c, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lkfa$a$b$c$a$c;", "", "", "a", "Ljava/lang/String;", "getVisibility", "()Ljava/lang/String;", "visibility", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                    public static final /* data */ class C0064c {

                        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                        @SerializedName("visibility")
                        private final String visibility;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof C0064c) && Intrinsics.f(this.visibility, ((C0064c) obj).visibility);
                        }

                        public final int hashCode() {
                            if (this.visibility == null) {
                                return 0;
                            }
                            return this.visibility.hashCode();
                        }

                        public final String toString() {
                            return d6e.B("CustomMaps(visibility=", this.visibility, ")");
                        }
                    }

                    /* JADX INFO: renamed from: kfa$a$b$c$a$d */
                    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lkfa$a$b$c$a$d;", "", "", "a", "Ljava/lang/String;", "getVisibility", "()Ljava/lang/String;", "visibility", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                    public static final /* data */ class d {

                        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                        @SerializedName("visibility")
                        private final String visibility;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof d) && Intrinsics.f(this.visibility, ((d) obj).visibility);
                        }

                        public final int hashCode() {
                            if (this.visibility == null) {
                                return 0;
                            }
                            return this.visibility.hashCode();
                        }

                        public final String toString() {
                            return d6e.B("FavoriteTrails(visibility=", this.visibility, ")");
                        }
                    }

                    /* JADX INFO: renamed from: kfa$a$b$c$a$e */
                    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lkfa$a$b$c$a$e;", "", "", "a", "Ljava/lang/String;", "getVisibility", "()Ljava/lang/String;", "visibility", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                    public static final /* data */ class e {

                        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                        @SerializedName("visibility")
                        private final String visibility;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof e) && Intrinsics.f(this.visibility, ((e) obj).visibility);
                        }

                        public final int hashCode() {
                            if (this.visibility == null) {
                                return 0;
                            }
                            return this.visibility.hashCode();
                        }

                        public final String toString() {
                            return d6e.B("Lists(visibility=", this.visibility, ")");
                        }
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C0061a)) {
                            return false;
                        }
                        C0061a c0061a = (C0061a) obj;
                        return Intrinsics.f(this.activities, c0061a.activities) && Intrinsics.f(this.completedTrails, c0061a.completedTrails) && Intrinsics.f(this.customMaps, c0061a.customMaps) && Intrinsics.f(this.favoriteTrails, c0061a.favoriteTrails) && Intrinsics.f(this.lists, c0061a.lists);
                    }

                    public final int hashCode() {
                        return ((((((((this.activities == null ? 0 : this.activities.hashCode()) * 31) + (this.completedTrails == null ? 0 : this.completedTrails.hashCode())) * 31) + (this.customMaps == null ? 0 : this.customMaps.hashCode())) * 31) + (this.favoriteTrails == null ? 0 : this.favoriteTrails.hashCode())) * 31) + (this.lists != null ? this.lists.hashCode() : 0);
                    }

                    public final String toString() {
                        return "Content(activities=" + this.activities + ", completedTrails=" + this.completedTrails + ", customMaps=" + this.customMaps + ", favoriteTrails=" + this.favoriteTrails + ", lists=" + this.lists + ")";
                    }
                }

                /* JADX INFO: renamed from: kfa$a$b$c$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lkfa$a$b$c$b;", "", "Lkfa$a$b$c$b$a;", "a", "Lkfa$a$b$c$b$a;", "getSocialNetwork", "()Lkfa$a$b$c$b$a;", "socialNetwork", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                public static final /* data */ class C0065b {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @SerializedName("socialNetwork")
                    private final C0066a socialNetwork;

                    /* JADX INFO: renamed from: kfa$a$b$c$b$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lkfa$a$b$c$b$a;", "", "", "a", "Ljava/lang/String;", "getVisibility", "()Ljava/lang/String;", "visibility", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                    public static final /* data */ class C0066a {

                        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                        @SerializedName("visibility")
                        private final String visibility;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof C0066a) && Intrinsics.f(this.visibility, ((C0066a) obj).visibility);
                        }

                        public final int hashCode() {
                            if (this.visibility == null) {
                                return 0;
                            }
                            return this.visibility.hashCode();
                        }

                        public final String toString() {
                            return d6e.B("SocialNetwork(visibility=", this.visibility, ")");
                        }
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C0065b) && Intrinsics.f(this.socialNetwork, ((C0065b) obj).socialNetwork);
                    }

                    public final int hashCode() {
                        if (this.socialNetwork == null) {
                            return 0;
                        }
                        return this.socialNetwork.hashCode();
                    }

                    public final String toString() {
                        return "Profile(socialNetwork=" + this.socialNetwork + ")";
                    }
                }

                /* JADX INFO: renamed from: kfa$a$b$c$c, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lkfa$a$b$c$c;", "", "", "a", "Ljava/lang/Boolean;", "getFollowRequestsRequired", "()Ljava/lang/Boolean;", "followRequestsRequired", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                public static final /* data */ class C0067c {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @SerializedName("followRequestsRequired")
                    private final Boolean followRequestsRequired;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C0067c) && Intrinsics.f(this.followRequestsRequired, ((C0067c) obj).followRequestsRequired);
                    }

                    public final int hashCode() {
                        if (this.followRequestsRequired == null) {
                            return 0;
                        }
                        return this.followRequestsRequired.hashCode();
                    }

                    public final String toString() {
                        return "SocialNetwork(followRequestsRequired=" + this.followRequestsRequired + ")";
                    }
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof c)) {
                        return false;
                    }
                    c cVar = (c) obj;
                    return Intrinsics.f(this.content, cVar.content) && Intrinsics.f(this.profile, cVar.profile) && Intrinsics.f(this.schemaVersion, cVar.schemaVersion) && Intrinsics.f(this.socialNetwork, cVar.socialNetwork) && Intrinsics.f(this.version, cVar.version);
                }

                public final int hashCode() {
                    return ((((((((this.content == null ? 0 : this.content.hashCode()) * 31) + (this.profile == null ? 0 : this.profile.hashCode())) * 31) + (this.schemaVersion == null ? 0 : this.schemaVersion.hashCode())) * 31) + (this.socialNetwork == null ? 0 : this.socialNetwork.hashCode())) * 31) + (this.version != null ? this.version.hashCode() : 0);
                }

                public final String toString() {
                    C0061a c0061a = this.content;
                    C0065b c0065b = this.profile;
                    String str = this.schemaVersion;
                    C0067c c0067c = this.socialNetwork;
                    String str2 = this.version;
                    StringBuilder sb = new StringBuilder("PrivacyPolicy(content=");
                    sb.append(c0061a);
                    sb.append(", profile=");
                    sb.append(c0065b);
                    sb.append(", schemaVersion=");
                    sb.append(str);
                    sb.append(", socialNetwork=");
                    sb.append(c0067c);
                    sb.append(", version=");
                    return u.p(sb, str2, ")");
                }
            }

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0005R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0005¨\u0006\u0010"}, d2 = {"Lkfa$a$b$d;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "provider", "b", "getStartDate", "startDate", "c", "getExpirationDate", "expirationDate", DateTokenConverter.CONVERTER_KEY, "getProStatus", "proStatus", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class d {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("provider")
                private final String provider;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("startDate")
                private final String startDate;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("expirationDate")
                private final String expirationDate;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                @SerializedName("proStatus")
                private final String proStatus;

                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getProvider() {
                    return this.provider;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof d)) {
                        return false;
                    }
                    d dVar = (d) obj;
                    return Intrinsics.f(this.provider, dVar.provider) && Intrinsics.f(this.startDate, dVar.startDate) && Intrinsics.f(this.expirationDate, dVar.expirationDate) && Intrinsics.f(this.proStatus, dVar.proStatus);
                }

                public final int hashCode() {
                    return ((((((this.provider == null ? 0 : this.provider.hashCode()) * 31) + (this.startDate == null ? 0 : this.startDate.hashCode())) * 31) + (this.expirationDate == null ? 0 : this.expirationDate.hashCode())) * 31) + (this.proStatus != null ? this.proStatus.hashCode() : 0);
                }

                public final String toString() {
                    String str = this.provider;
                    String str2 = this.startDate;
                    return rr4.r(rr4.w("Subscription(provider=", str, ", startDate=", str2, ", expirationDate="), this.expirationDate, ", proStatus=", this.proStatus, ")");
                }
            }

            /* JADX INFO: renamed from: A, reason: from getter */
            public final d getSubscription() {
                return this.subscription;
            }

            /* JADX INFO: renamed from: B, reason: from getter */
            public final String getSubscriptionTier() {
                return this.subscriptionTier;
            }

            /* JADX INFO: renamed from: C, reason: from getter */
            public final Integer getTracks() {
                return this.tracks;
            }

            /* JADX INFO: renamed from: D, reason: from getter */
            public final String getUsername() {
                return this.username;
            }

            /* JADX INFO: renamed from: E, reason: from getter */
            public final boolean getIsPlusToPeakDiscountEligible() {
                return this.isPlusToPeakDiscountEligible;
            }

            /* JADX INFO: renamed from: F, reason: from getter */
            public final Boolean getIsPremium() {
                return this.isPremium;
            }

            /* JADX INFO: renamed from: G, reason: from getter */
            public final Boolean getIsTrialEligible() {
                return this.isTrialEligible;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final List getAudiences() {
                return this.audiences;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getCanPurchaseNewSubscription() {
                return this.canPurchaseNewSubscription;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final boolean getCanUpgradeExistingSubscription() {
                return this.canUpgradeExistingSubscription;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final Integer getCompleted() {
                return this.completed;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final Boolean getDisplaySpeed() {
                return this.displaySpeed;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.f(this.aboutMe, bVar.aboutMe) && Intrinsics.f(this.activities, bVar.activities) && Intrinsics.f(this.admin, bVar.admin) && Intrinsics.f(this.appleConnected, bVar.appleConnected) && Intrinsics.f(this.audiences, bVar.audiences) && Intrinsics.f(this.calorieInfo, bVar.calorieInfo) && Intrinsics.f(this.completed, bVar.completed) && Intrinsics.f(this.created, bVar.created) && Intrinsics.f(this.displaySpeed, bVar.displaySpeed) && Intrinsics.f(this.email, bVar.email) && Intrinsics.f(this.emailNone, bVar.emailNone) && Intrinsics.f(this.expirationDate, bVar.expirationDate) && Intrinsics.f(this.facebookConnected, bVar.facebookConnected) && Intrinsics.f(this.favorites, bVar.favorites) && Intrinsics.f(this.firstName, bVar.firstName) && Intrinsics.f(this.followers, bVar.followers) && Intrinsics.f(this.following, bVar.following) && Intrinsics.f(this.formattedLocation, bVar.formattedLocation) && Intrinsics.f(this.garminConnected, bVar.garminConnected) && Intrinsics.f(this.googleConnected, bVar.googleConnected) && Intrinsics.f(this.id, bVar.id) && Intrinsics.f(this.isTrialEligible, bVar.isTrialEligible) && Intrinsics.f(this.lastName, bVar.lastName) && Intrinsics.f(this.lists, bVar.lists) && Intrinsics.f(this.locale, bVar.locale) && Intrinsics.f(this.location, bVar.location) && Intrinsics.f(this.maps, bVar.maps) && Intrinsics.f(this.marketingLangPreference, bVar.marketingLangPreference) && Intrinsics.f(this.metric, bVar.metric) && Intrinsics.f(this.phone, bVar.phone) && Intrinsics.f(this.photos, bVar.photos) && Intrinsics.f(this.privacyPolicy, bVar.privacyPolicy) && Intrinsics.f(this.isPrivate, bVar.isPrivate) && Intrinsics.f(this.isPremium, bVar.isPremium) && Intrinsics.f(this.profilePhoto, bVar.profilePhoto) && Intrinsics.f(this.referralCode, bVar.referralCode) && Intrinsics.f(this.referralLink, bVar.referralLink) && Intrinsics.f(this.reputation, bVar.reputation) && Intrinsics.f(this.reviews, bVar.reviews) && Intrinsics.f(this.slug, bVar.slug) && Intrinsics.f(this.subscription, bVar.subscription) && Intrinsics.f(this.tracks, bVar.tracks) && Intrinsics.f(this.treesPlanted, bVar.treesPlanted) && Intrinsics.f(this.username, bVar.username) && Intrinsics.f(this.subscriptionTier, bVar.subscriptionTier) && Intrinsics.f(this.reiMemberId, bVar.reiMemberId) && this.isPlusToPeakDiscountEligible == bVar.isPlusToPeakDiscountEligible && this.canPurchaseNewSubscription == bVar.canPurchaseNewSubscription && this.canUpgradeExistingSubscription == bVar.canUpgradeExistingSubscription && Intrinsics.f(this.featureEntitlements, bVar.featureEntitlements) && Intrinsics.f(this.serverPreviewableFeatures, bVar.serverPreviewableFeatures) && Intrinsics.f(this.devices, bVar.devices);
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final String getEmail() {
                return this.email;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final List getFeatureEntitlements() {
                return this.featureEntitlements;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final String getFirstName() {
                return this.firstName;
            }

            public final int hashCode() {
                return fbu.b(fbu.b(jg3.b(jg3.b(jg3.b((fbu.a((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.aboutMe == null ? 0 : this.aboutMe.hashCode()) * 31) + (this.activities == null ? 0 : this.activities.hashCode())) * 31) + (this.admin == null ? 0 : this.admin.hashCode())) * 31) + (this.appleConnected == null ? 0 : this.appleConnected.hashCode())) * 31) + (this.audiences == null ? 0 : this.audiences.hashCode())) * 31) + (this.calorieInfo == null ? 0 : this.calorieInfo.hashCode())) * 31) + (this.completed == null ? 0 : this.completed.hashCode())) * 31) + (this.created == null ? 0 : this.created.hashCode())) * 31) + (this.displaySpeed == null ? 0 : this.displaySpeed.hashCode())) * 31) + (this.email == null ? 0 : this.email.hashCode())) * 31) + (this.emailNone == null ? 0 : this.emailNone.hashCode())) * 31) + (this.expirationDate == null ? 0 : this.expirationDate.hashCode())) * 31) + (this.facebookConnected == null ? 0 : this.facebookConnected.hashCode())) * 31) + (this.favorites == null ? 0 : this.favorites.hashCode())) * 31) + (this.firstName == null ? 0 : this.firstName.hashCode())) * 31) + (this.followers == null ? 0 : this.followers.hashCode())) * 31) + (this.following == null ? 0 : this.following.hashCode())) * 31) + (this.formattedLocation == null ? 0 : this.formattedLocation.hashCode())) * 31) + (this.garminConnected == null ? 0 : this.garminConnected.hashCode())) * 31) + (this.googleConnected == null ? 0 : this.googleConnected.hashCode())) * 31) + (this.id == null ? 0 : this.id.hashCode())) * 31) + (this.isTrialEligible == null ? 0 : this.isTrialEligible.hashCode())) * 31) + (this.lastName == null ? 0 : this.lastName.hashCode())) * 31) + (this.lists == null ? 0 : this.lists.hashCode())) * 31) + (this.locale == null ? 0 : this.locale.hashCode())) * 31) + (this.location == null ? 0 : this.location.hashCode())) * 31) + (this.maps == null ? 0 : this.maps.hashCode())) * 31) + (this.marketingLangPreference == null ? 0 : this.marketingLangPreference.hashCode())) * 31) + (this.metric == null ? 0 : this.metric.hashCode())) * 31) + (this.phone == null ? 0 : this.phone.hashCode())) * 31) + (this.photos == null ? 0 : this.photos.hashCode())) * 31) + (this.privacyPolicy == null ? 0 : this.privacyPolicy.hashCode())) * 31) + (this.isPrivate == null ? 0 : this.isPrivate.hashCode())) * 31) + (this.isPremium == null ? 0 : this.isPremium.hashCode())) * 31) + (this.profilePhoto == null ? 0 : this.profilePhoto.hashCode())) * 31) + (this.referralCode == null ? 0 : this.referralCode.hashCode())) * 31) + (this.referralLink == null ? 0 : this.referralLink.hashCode())) * 31) + (this.reputation == null ? 0 : this.reputation.hashCode())) * 31) + (this.reviews == null ? 0 : this.reviews.hashCode())) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.subscription == null ? 0 : this.subscription.hashCode())) * 31) + (this.tracks == null ? 0 : this.tracks.hashCode())) * 31) + (this.treesPlanted == null ? 0 : this.treesPlanted.hashCode())) * 31) + (this.username == null ? 0 : this.username.hashCode())) * 31, 31, this.subscriptionTier) + (this.reiMemberId == null ? 0 : this.reiMemberId.hashCode())) * 31, 31, this.isPlusToPeakDiscountEligible), 31, this.canPurchaseNewSubscription), 31, this.canUpgradeExistingSubscription), 31, this.featureEntitlements), 31, this.serverPreviewableFeatures) + (this.devices != null ? this.devices.hashCode() : 0);
            }

            /* JADX INFO: renamed from: i, reason: from getter */
            public final Integer getFollowers() {
                return this.followers;
            }

            /* JADX INFO: renamed from: j, reason: from getter */
            public final Integer getFollowing() {
                return this.following;
            }

            /* JADX INFO: renamed from: k, reason: from getter */
            public final Integer getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: l, reason: from getter */
            public final String getLastName() {
                return this.lastName;
            }

            /* JADX INFO: renamed from: m, reason: from getter */
            public final Integer getLists() {
                return this.lists;
            }

            /* JADX INFO: renamed from: n, reason: from getter */
            public final C0060b getLocation() {
                return this.location;
            }

            /* JADX INFO: renamed from: o, reason: from getter */
            public final Integer getMaps() {
                return this.maps;
            }

            /* JADX INFO: renamed from: p, reason: from getter */
            public final String getMarketingLangPreference() {
                return this.marketingLangPreference;
            }

            /* JADX INFO: renamed from: q, reason: from getter */
            public final Boolean getMetric() {
                return this.metric;
            }

            /* JADX INFO: renamed from: r, reason: from getter */
            public final String getPhone() {
                return this.phone;
            }

            /* JADX INFO: renamed from: s, reason: from getter */
            public final Integer getPhotos() {
                return this.photos;
            }

            /* JADX INFO: renamed from: t, reason: from getter */
            public final String getReferralCode() {
                return this.referralCode;
            }

            public final String toString() {
                String str = this.aboutMe;
                List<Object> list = this.activities;
                Boolean bool = this.admin;
                Boolean bool2 = this.appleConnected;
                List<String> list2 = this.audiences;
                C0059a c0059a = this.calorieInfo;
                Integer num = this.completed;
                String str2 = this.created;
                Boolean bool3 = this.displaySpeed;
                String str3 = this.email;
                Boolean bool4 = this.emailNone;
                String str4 = this.expirationDate;
                Boolean bool5 = this.facebookConnected;
                Integer num2 = this.favorites;
                String str5 = this.firstName;
                Integer num3 = this.followers;
                Integer num4 = this.following;
                String str6 = this.formattedLocation;
                Boolean bool6 = this.garminConnected;
                Boolean bool7 = this.googleConnected;
                Integer num5 = this.id;
                Boolean bool8 = this.isTrialEligible;
                String str7 = this.lastName;
                Integer num6 = this.lists;
                String str8 = this.locale;
                C0060b c0060b = this.location;
                Integer num7 = this.maps;
                String str9 = this.marketingLangPreference;
                Boolean bool9 = this.metric;
                String str10 = this.phone;
                Integer num8 = this.photos;
                c cVar = this.privacyPolicy;
                Object obj = this.isPrivate;
                Boolean bool10 = this.isPremium;
                Object obj2 = this.profilePhoto;
                String str11 = this.referralCode;
                String str12 = this.referralLink;
                Integer num9 = this.reputation;
                Integer num10 = this.reviews;
                String str13 = this.slug;
                d dVar = this.subscription;
                Integer num11 = this.tracks;
                Integer num12 = this.treesPlanted;
                String str14 = this.username;
                String str15 = this.subscriptionTier;
                Long l = this.reiMemberId;
                boolean z = this.isPlusToPeakDiscountEligible;
                boolean z2 = this.canPurchaseNewSubscription;
                boolean z3 = this.canUpgradeExistingSubscription;
                List<String> list3 = this.featureEntitlements;
                List<String> list4 = this.serverPreviewableFeatures;
                List<Object> list5 = this.devices;
                StringBuilder sb = new StringBuilder("User(aboutMe=");
                sb.append(str);
                sb.append(", activities=");
                sb.append(list);
                sb.append(", admin=");
                coi.s(sb, bool, ", appleConnected=", bool2, ", audiences=");
                sb.append(list2);
                sb.append(", calorieInfo=");
                sb.append(c0059a);
                sb.append(", completed=");
                h18.r(sb, num, ", created=", str2, ", displaySpeed=");
                phd.m(sb, bool3, ", email=", str3, ", emailNone=");
                phd.m(sb, bool4, ", expirationDate=", str4, ", facebookConnected=");
                sb.append(bool5);
                sb.append(", favorites=");
                sb.append(num2);
                sb.append(", firstName=");
                h18.u(sb, str5, ", followers=", num3, ", following=");
                h18.r(sb, num4, ", formattedLocation=", str6, ", garminConnected=");
                coi.s(sb, bool6, ", googleConnected=", bool7, ", id=");
                sb.append(num5);
                sb.append(", isTrialEligible=");
                sb.append(bool8);
                sb.append(", lastName=");
                h18.u(sb, str7, ", lists=", num6, ", locale=");
                sb.append(str8);
                sb.append(", location=");
                sb.append(c0060b);
                sb.append(", maps=");
                h18.r(sb, num7, ", marketingLangPreference=", str9, ", metric=");
                phd.m(sb, bool9, ", phone=", str10, ", photos=");
                sb.append(num8);
                sb.append(", privacyPolicy=");
                sb.append(cVar);
                sb.append(", isPrivate=");
                sb.append(obj);
                sb.append(", isPremium=");
                sb.append(bool10);
                sb.append(", profilePhoto=");
                sb.append(obj2);
                sb.append(", referralCode=");
                sb.append(str11);
                sb.append(", referralLink=");
                h18.u(sb, str12, ", reputation=", num9, ", reviews=");
                h18.r(sb, num10, ", slug=", str13, ", subscription=");
                sb.append(dVar);
                sb.append(", tracks=");
                sb.append(num11);
                sb.append(", treesPlanted=");
                h18.r(sb, num12, ", username=", str14, ", subscriptionTier=");
                sb.append(str15);
                sb.append(", reiMemberId=");
                sb.append(l);
                sb.append(", isPlusToPeakDiscountEligible=");
                cy3.r(", canPurchaseNewSubscription=", ", canUpgradeExistingSubscription=", sb, z, z2);
                sb.append(z3);
                sb.append(", featureEntitlements=");
                sb.append(list3);
                sb.append(", serverPreviewableFeatures=");
                sb.append(list4);
                sb.append(", devices=");
                sb.append(list5);
                sb.append(")");
                return sb.toString();
            }

            /* JADX INFO: renamed from: u, reason: from getter */
            public final String getReferralLink() {
                return this.referralLink;
            }

            /* JADX INFO: renamed from: v, reason: from getter */
            public final Long getReiMemberId() {
                return this.reiMemberId;
            }

            /* JADX INFO: renamed from: w, reason: from getter */
            public final Integer getReputation() {
                return this.reputation;
            }

            /* JADX INFO: renamed from: x, reason: from getter */
            public final Integer getReviews() {
                return this.reviews;
            }

            /* JADX INFO: renamed from: y, reason: from getter */
            public final List getServerPreviewableFeatures() {
                return this.serverPreviewableFeatures;
            }

            /* JADX INFO: renamed from: z, reason: from getter */
            public final String getSlug() {
                return this.slug;
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getUsers() {
            return this.users;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.meta, aVar.meta) && Intrinsics.f(this.pageInfo, aVar.pageInfo) && Intrinsics.f(this.users, aVar.users);
        }

        public final int hashCode() {
            return ((((this.meta == null ? 0 : this.meta.hashCode()) * 31) + (this.pageInfo == null ? 0 : this.pageInfo.hashCode())) * 31) + (this.users != null ? this.users.hashCode() : 0);
        }

        public final String toString() {
            C0058a c0058a = this.meta;
            Object obj = this.pageInfo;
            List<b> list = this.users;
            StringBuilder sb = new StringBuilder("Response(meta=");
            sb.append(c0058a);
            sb.append(", pageInfo=");
            sb.append(obj);
            sb.append(", users=");
            return u.l(")", sb, list);
        }
    }

    @c6e("me")
    Object g(Continuation<? super lbt<a>> continuation);
}
