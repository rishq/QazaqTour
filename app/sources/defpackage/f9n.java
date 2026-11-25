package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class f9n {
    public static final int $stable = 8;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lf9n$a;", "Lf9n;", "Lf9n$f;", LinkHeader.Parameters.Title, "subtitle", "<init>", "(Lf9n$f;Lf9n$f;)V", "component1", "()Lf9n$f;", "component2", "copy", "(Lf9n$f;Lf9n$f;)Lf9n$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lf9n$f;", "getTitle", "getSubtitle", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a extends f9n {
        public static final int $stable = 0;

        @SerializedName("subtitle")
        private final f subtitle;

        @SerializedName(LinkHeader.Parameters.Title)
        private final f title;

        public a(f fVar, f fVar2) {
            super(null);
            this.title = fVar;
            this.subtitle = fVar2;
        }

        public static /* synthetic */ a copy$default(a aVar, f fVar, f fVar2, int i, Object obj) {
            if ((i & 1) != 0) {
                fVar = aVar.title;
            }
            if ((i & 2) != 0) {
                fVar2 = aVar.subtitle;
            }
            return aVar.copy(fVar, fVar2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final f getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final f getSubtitle() {
            return this.subtitle;
        }

        public final a copy(f title, f subtitle) {
            return new a(title, subtitle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.f(this.title, aVar.title) && Intrinsics.f(this.subtitle, aVar.subtitle);
        }

        public final f getSubtitle() {
            return this.subtitle;
        }

        public final f getTitle() {
            return this.title;
        }

        public int hashCode() {
            return ((this.title == null ? 0 : this.title.hashCode()) * 31) + (this.subtitle != null ? this.subtitle.hashCode() : 0);
        }

        public String toString() {
            return "Connect(title=" + this.title + ", subtitle=" + this.subtitle + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class b extends f9n {
        public static final int $stable = 0;
        public static final b INSTANCE = new b();

        private b() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B©\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0005¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0005¢\u0006\u0004\b\"\u0010!J\u0015\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u0005¢\u0006\u0004\b$\u0010!J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%¢\u0006\u0004\b'\u0010(J\u0012\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0018\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b,\u0010!J\u0012\u0010-\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b/\u0010.J\u0012\u00100\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b0\u0010.J\u0012\u00101\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b5\u00104J\u0012\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b6\u0010+J\u0018\u00107\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b7\u0010!J\u0012\u00108\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b8\u00109J\u0012\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b:\u0010+J\u0012\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b;\u0010+J\u0012\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b<\u0010+J\u0012\u0010=\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b=\u0010>JÐ\u0001\u0010?\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÆ\u0001¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\bA\u0010+J\u0010\u0010C\u001a\u00020BHÖ\u0001¢\u0006\u0004\bC\u0010DJ\u001a\u0010G\u001a\u00020\u000e2\b\u0010F\u001a\u0004\u0018\u00010EHÖ\u0003¢\u0006\u0004\bG\u0010HR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010I\u001a\u0004\bJ\u0010+R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010K\u001a\u0004\bL\u0010!R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010M\u001a\u0004\bN\u0010.R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010M\u001a\u0004\bO\u0010.R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010M\u001a\u0004\bP\u0010.R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010Q\u001a\u0004\bR\u00102R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010S\u001a\u0004\bT\u00104R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010S\u001a\u0004\bU\u00104R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010I\u001a\u0004\bV\u0010+R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00058\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0013\u0010K\u001a\u0004\bW\u0010!R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010X\u001a\u0004\bY\u00109R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010I\u001a\u0004\bZ\u0010+R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010I\u001a\u0004\b[\u0010+R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010I\u001a\u0004\b\\\u0010+R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010]\u001a\u0004\b)\u0010>¨\u0006^"}, d2 = {"Lf9n$c;", "Lf9n;", "Ltre;", "", "notificationId", "", "Lu7n;", "users", "Lf9n$f;", LinkHeader.Parameters.Title, "subtitle", "timestampMessage", "Ltan;", "sectionType", "", "read", "seen", "timestamp", "Lj9n;", "links", "Lf9n$e;", ContentType.Image.TYPE, "postId", "postAuthorUserId", "commentId", "Luz5;", "userConnection", "<init>", "(Ljava/lang/String;Ljava/util/List;Lf9n$f;Lf9n$f;Lf9n$f;Ltan;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Lf9n$e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Luz5;)V", "", "getThirdPartyUserId", "()Ljava/lang/Long;", "getThirdPartyUserIds", "()Ljava/util/List;", "getReactionUserIds", "Lwq10;", "getReactionUsers", "Lgct;", "Lmr10;", "getUserConnection-d1pmJ48", "()Ljava/lang/Object;", "getUserConnection", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lf9n$f;", "component4", "component5", "component6", "()Ltan;", "component7", "()Ljava/lang/Boolean;", "component8", "component9", "component10", "component11", "()Lf9n$e;", "component12", "component13", "component14", "component15", "()Luz5;", "copy", "(Ljava/lang/String;Ljava/util/List;Lf9n$f;Lf9n$f;Lf9n$f;Ltan;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Lf9n$e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Luz5;)Lf9n$c;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getNotificationId", "Ljava/util/List;", "getUsers", "Lf9n$f;", "getTitle", "getSubtitle", "getTimestampMessage", "Ltan;", "getSectionType", "Ljava/lang/Boolean;", "getRead", "getSeen", "getTimestamp", "getLinks", "Lf9n$e;", "getImage", "getPostId", "getPostAuthorUserId", "getCommentId", "Luz5;", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class c extends f9n implements tre {
        public static final int $stable = 8;

        @SerializedName("commentId")
        private final String commentId;

        @SerializedName(ContentType.Image.TYPE)
        private final e image;

        @SerializedName("links")
        private final List<j9n> links;

        @SerializedName("notificationId")
        private final String notificationId;

        @SerializedName("postAuthorUserId")
        private final String postAuthorUserId;

        @SerializedName("postId")
        private final String postId;

        @SerializedName("read")
        private final Boolean read;

        @SerializedName("section_type")
        private final tan sectionType;

        @SerializedName("seen")
        private final Boolean seen;

        @SerializedName("subtitle")
        private final f subtitle;

        @SerializedName("timestamp")
        private final String timestamp;

        @SerializedName("timestampMessage")
        private final f timestampMessage;

        @SerializedName(LinkHeader.Parameters.Title)
        private final f title;

        @SerializedName("userConnection")
        private final uz5 userConnection;

        @SerializedName("users")
        private final List<u7n> users;

        public c(String str, List<u7n> list, f fVar, f fVar2, f fVar3, tan tanVar, Boolean bool, Boolean bool2, String str2, List<j9n> list2, e eVar, String str3, String str4, String str5, uz5 uz5Var) {
            super(null);
            this.notificationId = str;
            this.users = list;
            this.title = fVar;
            this.subtitle = fVar2;
            this.timestampMessage = fVar3;
            this.sectionType = tanVar;
            this.read = bool;
            this.seen = bool2;
            this.timestamp = str2;
            this.links = list2;
            this.image = eVar;
            this.postId = str3;
            this.postAuthorUserId = str4;
            this.commentId = str5;
            this.userConnection = uz5Var;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNotificationId() {
            return this.notificationId;
        }

        public final List<j9n> component10() {
            return this.links;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final e getImage() {
            return this.image;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getPostId() {
            return this.postId;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getPostAuthorUserId() {
            return this.postAuthorUserId;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getCommentId() {
            return this.commentId;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final uz5 getUserConnection() {
            return this.userConnection;
        }

        public final List<u7n> component2() {
            return this.users;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final f getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final f getSubtitle() {
            return this.subtitle;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final f getTimestampMessage() {
            return this.timestampMessage;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final tan getSectionType() {
            return this.sectionType;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Boolean getRead() {
            return this.read;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Boolean getSeen() {
            return this.seen;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getTimestamp() {
            return this.timestamp;
        }

        public final c copy(String notificationId, List<u7n> users, f title, f subtitle, f timestampMessage, tan sectionType, Boolean read, Boolean seen, String timestamp, List<j9n> links, e image, String postId, String postAuthorUserId, String commentId, uz5 userConnection) {
            return new c(notificationId, users, title, subtitle, timestampMessage, sectionType, read, seen, timestamp, links, image, postId, postAuthorUserId, commentId, userConnection);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof c)) {
                return false;
            }
            c cVar = (c) other;
            return Intrinsics.f(this.notificationId, cVar.notificationId) && Intrinsics.f(this.users, cVar.users) && Intrinsics.f(this.title, cVar.title) && Intrinsics.f(this.subtitle, cVar.subtitle) && Intrinsics.f(this.timestampMessage, cVar.timestampMessage) && this.sectionType == cVar.sectionType && Intrinsics.f(this.read, cVar.read) && Intrinsics.f(this.seen, cVar.seen) && Intrinsics.f(this.timestamp, cVar.timestamp) && Intrinsics.f(this.links, cVar.links) && Intrinsics.f(this.image, cVar.image) && Intrinsics.f(this.postId, cVar.postId) && Intrinsics.f(this.postAuthorUserId, cVar.postAuthorUserId) && Intrinsics.f(this.commentId, cVar.commentId) && Intrinsics.f(this.userConnection, cVar.userConnection);
        }

        public final String getCommentId() {
            return this.commentId;
        }

        public final e getImage() {
            return this.image;
        }

        @Override // defpackage.tre
        public List<j9n> getLinks() {
            return this.links;
        }

        @Override // defpackage.tre
        /* JADX INFO: renamed from: getMarkAsReadLinkDomain-d1pmJ48, reason: not valid java name */
        public /* bridge */ Object mo409getMarkAsReadLinkDomaind1pmJ48() {
            return super.mo409getMarkAsReadLinkDomaind1pmJ48();
        }

        public final String getNotificationId() {
            return this.notificationId;
        }

        public final String getPostAuthorUserId() {
            return this.postAuthorUserId;
        }

        public final String getPostId() {
            return this.postId;
        }

        public final List<Long> getReactionUserIds() {
            List<u7n> list = this.users;
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Long id = ((u7n) it.next()).getId();
                if (id != null) {
                    arrayList.add(id);
                }
            }
            return arrayList;
        }

        public final List<wq10> getReactionUsers() {
            List<u7n> list = this.users;
            if (list == null) {
                return null;
            }
            List<u7n> list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                Object objM647toDomaind1pmJ48 = ((u7n) it.next()).m647toDomaind1pmJ48();
                hzg.W(objM647toDomaind1pmJ48);
                arrayList.add((wq10) objM647toDomaind1pmJ48);
            }
            return arrayList;
        }

        public final Boolean getRead() {
            return this.read;
        }

        public final tan getSectionType() {
            return this.sectionType;
        }

        public final Boolean getSeen() {
            return this.seen;
        }

        public final f getSubtitle() {
            return this.subtitle;
        }

        public final Long getThirdPartyUserId() {
            u7n u7nVar;
            List<u7n> list = this.users;
            if (list == null || (u7nVar = (u7n) CollectionsKt.U(list)) == null) {
                return null;
            }
            return u7nVar.getId();
        }

        public final List<Long> getThirdPartyUserIds() {
            List<u7n> list = this.users;
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Long id = ((u7n) it.next()).getId();
                if (id != null) {
                    arrayList.add(id);
                }
            }
            return arrayList;
        }

        public final String getTimestamp() {
            return this.timestamp;
        }

        public final f getTimestampMessage() {
            return this.timestampMessage;
        }

        public final f getTitle() {
            return this.title;
        }

        public final uz5 getUserConnection() {
            return this.userConnection;
        }

        /* JADX INFO: renamed from: getUserConnection-d1pmJ48, reason: not valid java name */
        public final Object m410getUserConnectiond1pmJ48() {
            List<u7n> list = this.users;
            u7n u7nVar = list != null ? (u7n) CollectionsKt.U(list) : null;
            uz5 uz5Var = this.userConnection;
            if (uz5Var != null) {
                return s06.toDomain(uz5Var, u7nVar);
            }
            k530.f("userConnection is a required field");
            return null;
        }

        public final List<u7n> getUsers() {
            return this.users;
        }

        @Override // defpackage.tre
        /* JADX INFO: renamed from: getViewConnectionsLinkDomain-d1pmJ48, reason: not valid java name */
        public /* bridge */ Object mo411getViewConnectionsLinkDomaind1pmJ48() {
            return super.mo411getViewConnectionsLinkDomaind1pmJ48();
        }

        @Override // defpackage.tre
        /* JADX INFO: renamed from: getViewPostLinkDomain-d1pmJ48, reason: not valid java name */
        public /* bridge */ Object mo412getViewPostLinkDomaind1pmJ48() {
            return super.mo412getViewPostLinkDomaind1pmJ48();
        }

        @Override // defpackage.tre
        /* JADX INFO: renamed from: getViewPostWithCommentsLinkDomain-d1pmJ48, reason: not valid java name */
        public /* bridge */ Object mo413getViewPostWithCommentsLinkDomaind1pmJ48() {
            return super.mo413getViewPostWithCommentsLinkDomaind1pmJ48();
        }

        @Override // defpackage.tre
        /* JADX INFO: renamed from: getViewPostWithCommentsLinkDomainV1-d1pmJ48, reason: not valid java name */
        public /* bridge */ Object mo414getViewPostWithCommentsLinkDomainV1d1pmJ48() {
            return super.mo414getViewPostWithCommentsLinkDomainV1d1pmJ48();
        }

        public int hashCode() {
            return ((((((((((((((((((((((((((((this.notificationId == null ? 0 : this.notificationId.hashCode()) * 31) + (this.users == null ? 0 : this.users.hashCode())) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.subtitle == null ? 0 : this.subtitle.hashCode())) * 31) + (this.timestampMessage == null ? 0 : this.timestampMessage.hashCode())) * 31) + (this.sectionType == null ? 0 : this.sectionType.hashCode())) * 31) + (this.read == null ? 0 : this.read.hashCode())) * 31) + (this.seen == null ? 0 : this.seen.hashCode())) * 31) + (this.timestamp == null ? 0 : this.timestamp.hashCode())) * 31) + (this.links == null ? 0 : this.links.hashCode())) * 31) + (this.image == null ? 0 : this.image.hashCode())) * 31) + (this.postId == null ? 0 : this.postId.hashCode())) * 31) + (this.postAuthorUserId == null ? 0 : this.postAuthorUserId.hashCode())) * 31) + (this.commentId == null ? 0 : this.commentId.hashCode())) * 31) + (this.userConnection != null ? this.userConnection.hashCode() : 0);
        }

        public String toString() {
            String str = this.notificationId;
            List<u7n> list = this.users;
            f fVar = this.title;
            f fVar2 = this.subtitle;
            f fVar3 = this.timestampMessage;
            tan tanVar = this.sectionType;
            Boolean bool = this.read;
            Boolean bool2 = this.seen;
            String str2 = this.timestamp;
            List<j9n> list2 = this.links;
            e eVar = this.image;
            String str3 = this.postId;
            String str4 = this.postAuthorUserId;
            String str5 = this.commentId;
            uz5 uz5Var = this.userConnection;
            StringBuilder sb = new StringBuilder("Group(notificationId=");
            sb.append(str);
            sb.append(", users=");
            sb.append(list);
            sb.append(", title=");
            sb.append(fVar);
            sb.append(", subtitle=");
            sb.append(fVar2);
            sb.append(", timestampMessage=");
            sb.append(fVar3);
            sb.append(", sectionType=");
            sb.append(tanVar);
            sb.append(", read=");
            coi.s(sb, bool, ", seen=", bool2, ", timestamp=");
            yjx.w(sb, str2, ", links=", list2, ", image=");
            sb.append(eVar);
            sb.append(", postId=");
            sb.append(str3);
            sb.append(", postAuthorUserId=");
            rr4.B(sb, str4, ", commentId=", str5, ", userConnection=");
            sb.append(uz5Var);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, d2 = {"Lf9n$d;", "Lf9n;", "", LinkHeader.Parameters.Title, "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lf9n$d;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class d extends f9n {
        public static final int $stable = 0;

        @SerializedName(LinkHeader.Parameters.Title)
        private final String title;

        public d(String str) {
            super(null);
            this.title = str;
        }

        public static /* synthetic */ d copy$default(d dVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dVar.title;
            }
            return dVar.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final d copy(String title) {
            return new d(title);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof d) && Intrinsics.f(this.title, ((d) other).title);
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            if (this.title == null) {
                return 0;
            }
            return this.title.hashCode();
        }

        public String toString() {
            return d6e.B("Header(title=", this.title, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Lf9n$e;", "", "", "entityType", "entityId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lf9n$e;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEntityType", "getEntityId", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class e {
        public static final int $stable = 0;

        @SerializedName("entityId")
        private final String entityId;

        @SerializedName("entityType")
        private final String entityType;

        public e(String str, String str2) {
            this.entityType = str;
            this.entityId = str2;
        }

        public static /* synthetic */ e copy$default(e eVar, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = eVar.entityType;
            }
            if ((i & 2) != 0) {
                str2 = eVar.entityId;
            }
            return eVar.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEntityType() {
            return this.entityType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEntityId() {
            return this.entityId;
        }

        public final e copy(String entityType, String entityId) {
            return new e(entityType, entityId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof e)) {
                return false;
            }
            e eVar = (e) other;
            return Intrinsics.f(this.entityType, eVar.entityType) && Intrinsics.f(this.entityId, eVar.entityId);
        }

        public final String getEntityId() {
            return this.entityId;
        }

        public final String getEntityType() {
            return this.entityType;
        }

        public int hashCode() {
            return ((this.entityType == null ? 0 : this.entityType.hashCode()) * 31) + (this.entityId != null ? this.entityId.hashCode() : 0);
        }

        public String toString() {
            return u.k("ImageContent(entityType=", this.entityType, ", entityId=", this.entityId, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Lf9n$f;", "", "", "rawContent", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lf9n$f;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRawContent", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class f {
        public static final int $stable = 0;

        @SerializedName("rawContent")
        private final String rawContent;

        public f(String str) {
            this.rawContent = str;
        }

        public static /* synthetic */ f copy$default(f fVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fVar.rawContent;
            }
            return fVar.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRawContent() {
            return this.rawContent;
        }

        public final f copy(String rawContent) {
            return new f(rawContent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof f) && Intrinsics.f(this.rawContent, ((f) other).rawContent);
        }

        public final String getRawContent() {
            return this.rawContent;
        }

        public int hashCode() {
            if (this.rawContent == null) {
                return 0;
            }
            return this.rawContent.hashCode();
        }

        public String toString() {
            return d6e.B("TextContent(rawContent=", this.rawContent, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class g extends f9n {
        public static final int $stable = 0;
        public static final g INSTANCE = new g();

        private g() {
            super(null);
        }
    }

    public /* synthetic */ f9n(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private f9n() {
    }
}
