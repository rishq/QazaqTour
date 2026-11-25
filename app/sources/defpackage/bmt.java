package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.common.HttpHeaders;
import io.ktor.http.LinkHeader;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b)\b\u0086\b\u0018\u00002\u00020\u0001:\u0005stuvwB\u0093\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0010\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0013\u0012\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0013\u0012\u0010\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0013\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0015\u0012\u0010\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0013\u0012\u0006\u0010!\u001a\u00020\u000b\u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b0\u0010/J\u0012\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b3\u00102J\u0012\u00104\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b4\u00102J\u0012\u00105\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b5\u00102J\u0012\u00106\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b6\u00102J\u0012\u00107\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b7\u00102J\u0012\u00108\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b8\u00102J\u0018\u00109\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b;\u0010<J\u001a\u0010=\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b=\u0010:J\u001a\u0010>\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b>\u0010:J\u001a\u0010?\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b?\u0010:J\u0012\u0010@\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0012\u0010B\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\bB\u0010<J\u001a\u0010C\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\bC\u0010:J\u0010\u0010D\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\bD\u00102J\u0012\u0010E\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0004\bE\u0010FJ\u0012\u0010G\u001a\u0004\u0018\u00010$HÆ\u0003¢\u0006\u0004\bG\u0010HJÈ\u0002\u0010I\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0012\b\u0002\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u00132\u0012\b\u0002\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00132\u0012\b\u0002\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u00132\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00152\u0012\b\u0002\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u00132\b\b\u0002\u0010!\u001a\u00020\u000b2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$HÆ\u0001¢\u0006\u0004\bI\u0010JJ\u0010\u0010K\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\bK\u00102J\u0010\u0010L\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\bL\u0010MJ\u001a\u0010P\u001a\u00020O2\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bP\u0010QR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010R\u001a\u0004\bS\u0010)R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010T\u001a\u0004\bU\u0010+R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010V\u001a\u0004\bW\u0010-R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010X\u001a\u0004\bY\u0010/R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010X\u001a\u0004\bZ\u0010/R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010[\u001a\u0004\b\\\u00102R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010[\u001a\u0004\b]\u00102R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010[\u001a\u0004\b^\u00102R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010[\u001a\u0004\b_\u00102R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010[\u001a\u0004\b`\u00102R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010[\u001a\u0004\ba\u00102R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010[\u001a\u0004\bb\u00102R\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010c\u001a\u0004\bd\u0010:R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010e\u001a\u0004\bf\u0010<R$\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010c\u001a\u0004\bg\u0010:R$\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010c\u001a\u0004\bh\u0010:R$\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010c\u001a\u0004\bi\u0010:R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010j\u001a\u0004\bk\u0010AR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010e\u001a\u0004\bl\u0010<R$\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010c\u001a\u0004\bm\u0010:R\u001a\u0010!\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010[\u001a\u0004\bn\u00102R\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010o\u001a\u0004\bp\u0010FR\u001c\u0010%\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010q\u001a\u0004\br\u0010H¨\u0006x"}, d2 = {"Lbmt;", "", "Lh30;", ggz.ACTIVITY, "Lbmt$a;", "associatedRecording", "Lbmt$b;", "badges", "", "canonicalId", "canonicalTrailId", "", "comment", "commentHtml", "commentOriginalHtml", "commentLang", "commentOriginal", "commentSource", "createdTimestamp", "", "difficultyReasons", "", "difficulty", "Ll30;", "infoAttributes", "Lk30;", "obstacles", "Lbmt$d;", "replies", "Lbmt$c;", "metadata", "rating", "ratingAttributes", "trailName", "Lt620;", "user", "Lbmt$e;", "votes", "<init>", "(Lh30;Lbmt$a;Lbmt$b;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lbmt$c;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Lt620;Lbmt$e;)V", "component1", "()Lh30;", "component2", "()Lbmt$a;", "component3", "()Lbmt$b;", "component4", "()Ljava/lang/Long;", "component5", "component6", "()Ljava/lang/String;", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "()Ljava/util/List;", "component14", "()Ljava/lang/Integer;", "component15", "component16", "component17", "component18", "()Lbmt$c;", "component19", "component20", "component21", "component22", "()Lt620;", "component23", "()Lbmt$e;", "copy", "(Lh30;Lbmt$a;Lbmt$b;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lbmt$c;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Lt620;Lbmt$e;)Lbmt;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lh30;", "getActivity", "Lbmt$a;", "getAssociatedRecording", "Lbmt$b;", "getBadges", "Ljava/lang/Long;", "getCanonicalId", "getCanonicalTrailId", "Ljava/lang/String;", "getComment", "getCommentHtml", "getCommentOriginalHtml", "getCommentLang", "getCommentOriginal", "getCommentSource", "getCreatedTimestamp", "Ljava/util/List;", "getDifficultyReasons", "Ljava/lang/Integer;", "getDifficulty", "getInfoAttributes", "getObstacles", "getReplies", "Lbmt$c;", "getMetadata", "getRating", "getRatingAttributes", "getTrailName", "Lt620;", "getUser", "Lbmt$e;", "getVotes", "a", "b", "e", "c", DateTokenConverter.CONVERTER_KEY, "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class bmt {

    @SerializedName(ggz.ACTIVITY)
    private final h30 activity;

    @SerializedName("associatedRecording")
    private final a associatedRecording;

    @SerializedName("badges")
    private final b badges;

    @SerializedName("id")
    private final Long canonicalId;

    @SerializedName("trailId")
    private final Long canonicalTrailId;

    @SerializedName("comment")
    private final String comment;

    @SerializedName("comment_html")
    private final String commentHtml;

    @SerializedName("comment_lang")
    private final String commentLang;

    @SerializedName("comment_original")
    private final String commentOriginal;

    @SerializedName("comment_original_html")
    private final String commentOriginalHtml;

    @SerializedName("comment_source")
    private final String commentSource;

    @SerializedName(HttpHeaders.DATE)
    private final String createdTimestamp;

    @SerializedName("difficulty")
    private final Integer difficulty;

    @SerializedName("difficultyChipUids")
    private final List<String> difficultyReasons;

    @SerializedName("infoAttributes")
    private final List<l30> infoAttributes;

    @SerializedName("metadata")
    private final c metadata;

    @SerializedName("obstacles")
    private final List<k30> obstacles;

    @SerializedName("rating")
    private final Integer rating;

    @SerializedName("ratingAttributes")
    private final List<l30> ratingAttributes;

    @SerializedName("replies")
    private final List<d> replies;

    @SerializedName("trailName")
    private final String trailName;

    @SerializedName("user")
    private final t620 user;

    @SerializedName("votes")
    private final e votes;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ@\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\r¨\u0006 "}, d2 = {"Lbmt$a;", "", "", "mapId", "", "slug", "name", "contentPrivacy", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbmt$a;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Long;", "getMapId", "Ljava/lang/String;", "getSlug", "getName", "getContentPrivacy", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        @SerializedName("contentPrivacy")
        private final String contentPrivacy;

        @SerializedName("id")
        private final Long mapId;

        @SerializedName("name")
        private final String name;

        @SerializedName("slug")
        private final String slug;

        public a(Long l, String str, String str2, String str3) {
            this.mapId = l;
            this.slug = str;
            this.name = str2;
            this.contentPrivacy = str3;
        }

        public static /* synthetic */ a copy$default(a aVar, Long l, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                l = aVar.mapId;
            }
            if ((i & 2) != 0) {
                str = aVar.slug;
            }
            if ((i & 4) != 0) {
                str2 = aVar.name;
            }
            if ((i & 8) != 0) {
                str3 = aVar.contentPrivacy;
            }
            return aVar.copy(l, str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Long getMapId() {
            return this.mapId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSlug() {
            return this.slug;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getContentPrivacy() {
            return this.contentPrivacy;
        }

        public final a copy(Long mapId, String slug, String name, String contentPrivacy) {
            return new a(mapId, slug, name, contentPrivacy);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.f(this.mapId, aVar.mapId) && Intrinsics.f(this.slug, aVar.slug) && Intrinsics.f(this.name, aVar.name) && Intrinsics.f(this.contentPrivacy, aVar.contentPrivacy);
        }

        public final String getContentPrivacy() {
            return this.contentPrivacy;
        }

        public final Long getMapId() {
            return this.mapId;
        }

        public final String getName() {
            return this.name;
        }

        public final String getSlug() {
            return this.slug;
        }

        public int hashCode() {
            return ((((((this.mapId == null ? 0 : this.mapId.hashCode()) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.contentPrivacy != null ? this.contentPrivacy.hashCode() : 0);
        }

        public String toString() {
            Long l = this.mapId;
            String str = this.slug;
            return rr4.r(hza.g("AssociatedRecording(mapId=", l, ", slug=", str, ", name="), this.name, ", contentPrivacy=", this.contentPrivacy, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, d2 = {"Lbmt$b;", "", "", "first", "<init>", "(Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/Boolean;)Lbmt$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getFirst", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

        @SerializedName("first")
        private final Boolean first;

        public b(Boolean bool) {
            this.first = bool;
        }

        public static /* synthetic */ b copy$default(b bVar, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = bVar.first;
            }
            return bVar.copy(bool);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getFirst() {
            return this.first;
        }

        public final b copy(Boolean first) {
            return new b(first);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof b) && Intrinsics.f(this.first, ((b) other).first);
        }

        public final Boolean getFirst() {
            return this.first;
        }

        public int hashCode() {
            if (this.first == null) {
                return 0;
            }
            return this.first.hashCode();
        }

        public String toString() {
            return "Badges(first=" + this.first + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t¨\u0006\u001a"}, d2 = {"Lbmt$c;", "", "", "created", "status", "updated", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbmt$c;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCreated", "getStatus", "getUpdated", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class c {

        @SerializedName("created")
        private final String created;

        @SerializedName("status")
        private final String status;

        @SerializedName("updated")
        private final String updated;

        public c(String str, String str2, String str3) {
            this.created = str;
            this.status = str2;
            this.updated = str3;
        }

        public static /* synthetic */ c copy$default(c cVar, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cVar.created;
            }
            if ((i & 2) != 0) {
                str2 = cVar.status;
            }
            if ((i & 4) != 0) {
                str3 = cVar.updated;
            }
            return cVar.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCreated() {
            return this.created;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getUpdated() {
            return this.updated;
        }

        public final c copy(String created, String status, String updated) {
            return new c(created, status, updated);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof c)) {
                return false;
            }
            c cVar = (c) other;
            return Intrinsics.f(this.created, cVar.created) && Intrinsics.f(this.status, cVar.status) && Intrinsics.f(this.updated, cVar.updated);
        }

        public final String getCreated() {
            return this.created;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getUpdated() {
            return this.updated;
        }

        public int hashCode() {
            return ((((this.created == null ? 0 : this.created.hashCode()) * 31) + (this.status == null ? 0 : this.status.hashCode())) * 31) + (this.updated != null ? this.updated.hashCode() : 0);
        }

        public String toString() {
            String str = this.created;
            String str2 = this.status;
            return u.p(rr4.w("Metadata(created=", str, ", status=", str2, ", updated="), this.updated, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0001,BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017Jd\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0017¨\u0006-"}, d2 = {"Lbmt$d;", "", "", "canonicalReplyId", "canonicalReviewId", "comment", "commentLang", "commentOriginal", "Lbmt$d$a;", "metadata", "Lt620;", "user", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbmt$d$a;Lt620;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Lbmt$d$a;", "component7", "()Lt620;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbmt$d$a;Lt620;)Lbmt$d;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCanonicalReplyId", "getCanonicalReviewId", "getComment", "getCommentLang", "getCommentOriginal", "Lbmt$d$a;", "getMetadata", "Lt620;", "getUser", "a", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class d {

        @SerializedName("id")
        private final String canonicalReplyId;

        @SerializedName("reviewId")
        private final String canonicalReviewId;

        @SerializedName("comment")
        private final String comment;

        @SerializedName("comment_lang")
        private final String commentLang;

        @SerializedName("comment_original")
        private final String commentOriginal;

        @SerializedName("metadata")
        private final a metadata;

        @SerializedName("user")
        private final t620 user;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t¨\u0006\u001a"}, d2 = {"Lbmt$d$a;", "", "", "created", "status", "updated", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbmt$d$a;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCreated", "getStatus", "getUpdated", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class a {

            @SerializedName("created")
            private final String created;

            @SerializedName("status")
            private final String status;

            @SerializedName("updated")
            private final String updated;

            public a(String str, String str2, String str3) {
                this.created = str;
                this.status = str2;
                this.updated = str3;
            }

            public static /* synthetic */ a copy$default(a aVar, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = aVar.created;
                }
                if ((i & 2) != 0) {
                    str2 = aVar.status;
                }
                if ((i & 4) != 0) {
                    str3 = aVar.updated;
                }
                return aVar.copy(str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCreated() {
                return this.created;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getStatus() {
                return this.status;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getUpdated() {
                return this.updated;
            }

            public final a copy(String created, String status, String updated) {
                return new a(created, status, updated);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof a)) {
                    return false;
                }
                a aVar = (a) other;
                return Intrinsics.f(this.created, aVar.created) && Intrinsics.f(this.status, aVar.status) && Intrinsics.f(this.updated, aVar.updated);
            }

            public final String getCreated() {
                return this.created;
            }

            public final String getStatus() {
                return this.status;
            }

            public final String getUpdated() {
                return this.updated;
            }

            public int hashCode() {
                return ((((this.created == null ? 0 : this.created.hashCode()) * 31) + (this.status == null ? 0 : this.status.hashCode())) * 31) + (this.updated != null ? this.updated.hashCode() : 0);
            }

            public String toString() {
                String str = this.created;
                String str2 = this.status;
                return u.p(rr4.w("Metadata(created=", str, ", status=", str2, ", updated="), this.updated, ")");
            }
        }

        public d(String str, String str2, String str3, String str4, String str5, a aVar, t620 t620Var) {
            this.canonicalReplyId = str;
            this.canonicalReviewId = str2;
            this.comment = str3;
            this.commentLang = str4;
            this.commentOriginal = str5;
            this.metadata = aVar;
            this.user = t620Var;
        }

        public static /* synthetic */ d copy$default(d dVar, String str, String str2, String str3, String str4, String str5, a aVar, t620 t620Var, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dVar.canonicalReplyId;
            }
            if ((i & 2) != 0) {
                str2 = dVar.canonicalReviewId;
            }
            if ((i & 4) != 0) {
                str3 = dVar.comment;
            }
            if ((i & 8) != 0) {
                str4 = dVar.commentLang;
            }
            if ((i & 16) != 0) {
                str5 = dVar.commentOriginal;
            }
            if ((i & 32) != 0) {
                aVar = dVar.metadata;
            }
            if ((i & 64) != 0) {
                t620Var = dVar.user;
            }
            a aVar2 = aVar;
            t620 t620Var2 = t620Var;
            String str6 = str5;
            String str7 = str3;
            return dVar.copy(str, str2, str7, str4, str6, aVar2, t620Var2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCanonicalReplyId() {
            return this.canonicalReplyId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCanonicalReviewId() {
            return this.canonicalReviewId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getComment() {
            return this.comment;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCommentLang() {
            return this.commentLang;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCommentOriginal() {
            return this.commentOriginal;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final a getMetadata() {
            return this.metadata;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final t620 getUser() {
            return this.user;
        }

        public final d copy(String canonicalReplyId, String canonicalReviewId, String comment, String commentLang, String commentOriginal, a metadata, t620 user) {
            return new d(canonicalReplyId, canonicalReviewId, comment, commentLang, commentOriginal, metadata, user);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof d)) {
                return false;
            }
            d dVar = (d) other;
            return Intrinsics.f(this.canonicalReplyId, dVar.canonicalReplyId) && Intrinsics.f(this.canonicalReviewId, dVar.canonicalReviewId) && Intrinsics.f(this.comment, dVar.comment) && Intrinsics.f(this.commentLang, dVar.commentLang) && Intrinsics.f(this.commentOriginal, dVar.commentOriginal) && Intrinsics.f(this.metadata, dVar.metadata) && Intrinsics.f(this.user, dVar.user);
        }

        public final String getCanonicalReplyId() {
            return this.canonicalReplyId;
        }

        public final String getCanonicalReviewId() {
            return this.canonicalReviewId;
        }

        public final String getComment() {
            return this.comment;
        }

        public final String getCommentLang() {
            return this.commentLang;
        }

        public final String getCommentOriginal() {
            return this.commentOriginal;
        }

        public final a getMetadata() {
            return this.metadata;
        }

        public final t620 getUser() {
            return this.user;
        }

        public int hashCode() {
            return ((((((((((((this.canonicalReplyId == null ? 0 : this.canonicalReplyId.hashCode()) * 31) + (this.canonicalReviewId == null ? 0 : this.canonicalReviewId.hashCode())) * 31) + (this.comment == null ? 0 : this.comment.hashCode())) * 31) + (this.commentLang == null ? 0 : this.commentLang.hashCode())) * 31) + (this.commentOriginal == null ? 0 : this.commentOriginal.hashCode())) * 31) + (this.metadata == null ? 0 : this.metadata.hashCode())) * 31) + (this.user != null ? this.user.hashCode() : 0);
        }

        public String toString() {
            String str = this.canonicalReplyId;
            String str2 = this.canonicalReviewId;
            String str3 = this.comment;
            String str4 = this.commentLang;
            String str5 = this.commentOriginal;
            a aVar = this.metadata;
            t620 t620Var = this.user;
            StringBuilder sbW = rr4.w("Reply(canonicalReplyId=", str, ", canonicalReviewId=", str2, ", comment=");
            rr4.B(sbW, str3, ", commentLang=", str4, ", commentOriginal=");
            sbW.append(str5);
            sbW.append(", metadata=");
            sbW.append(aVar);
            sbW.append(", user=");
            sbW.append(t620Var);
            sbW.append(")");
            return sbW.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001d"}, d2 = {"Lbmt$e;", "", "", "upvoteCount", "Lbmt$e$a;", "myVote", "<init>", "(Ljava/lang/Integer;Lbmt$e$a;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Lbmt$e$a;", "copy", "(Ljava/lang/Integer;Lbmt$e$a;)Lbmt$e;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getUpvoteCount", "Lbmt$e$a;", "getMyVote", "a", "b", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class e {

        @SerializedName("myVote")
        private final a myVote;

        @SerializedName("upvoteCount")
        private final Integer upvoteCount;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lbmt$e$a;", "", "Lbmt$e$b;", LinkHeader.Parameters.Type, "<init>", "(Lbmt$e$b;)V", "component1", "()Lbmt$e$b;", "copy", "(Lbmt$e$b;)Lbmt$e$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lbmt$e$b;", "getType", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class a {

            @SerializedName(LinkHeader.Parameters.Type)
            private final b type;

            public a(b bVar) {
                this.type = bVar;
            }

            public static /* synthetic */ a copy$default(a aVar, b bVar, int i, Object obj) {
                if ((i & 1) != 0) {
                    bVar = aVar.type;
                }
                return aVar.copy(bVar);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final b getType() {
                return this.type;
            }

            public final a copy(b type) {
                return new a(type);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof a) && this.type == ((a) other).type;
            }

            public final b getType() {
                return this.type;
            }

            public int hashCode() {
                if (this.type == null) {
                    return 0;
                }
                return this.type.hashCode();
            }

            public String toString() {
                return "Vote(type=" + this.type + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lbmt$e$b;", "", "", "apiValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getApiValue", "()Ljava/lang/String;", "Upvote", "Downvote", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public enum b {
            Upvote("upvote"),
            Downvote("downvote");

            private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
            private final String apiValue;

            b(String str) {
                this.apiValue = str;
            }

            public static wra getEntries() {
                return $ENTRIES;
            }

            public final String getApiValue() {
                return this.apiValue;
            }
        }

        public e(Integer num, a aVar) {
            this.upvoteCount = num;
            this.myVote = aVar;
        }

        public static /* synthetic */ e copy$default(e eVar, Integer num, a aVar, int i, Object obj) {
            if ((i & 1) != 0) {
                num = eVar.upvoteCount;
            }
            if ((i & 2) != 0) {
                aVar = eVar.myVote;
            }
            return eVar.copy(num, aVar);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getUpvoteCount() {
            return this.upvoteCount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final a getMyVote() {
            return this.myVote;
        }

        public final e copy(Integer upvoteCount, a myVote) {
            return new e(upvoteCount, myVote);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof e)) {
                return false;
            }
            e eVar = (e) other;
            return Intrinsics.f(this.upvoteCount, eVar.upvoteCount) && Intrinsics.f(this.myVote, eVar.myVote);
        }

        public final a getMyVote() {
            return this.myVote;
        }

        public final Integer getUpvoteCount() {
            return this.upvoteCount;
        }

        public int hashCode() {
            return ((this.upvoteCount == null ? 0 : this.upvoteCount.hashCode()) * 31) + (this.myVote != null ? this.myVote.hashCode() : 0);
        }

        public String toString() {
            return "Votes(upvoteCount=" + this.upvoteCount + ", myVote=" + this.myVote + ")";
        }
    }

    public bmt(h30 h30Var, a aVar, b bVar, Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6, String str7, List<String> list, Integer num, List<l30> list2, List<k30> list3, List<d> list4, c cVar, Integer num2, List<l30> list5, String str8, t620 t620Var, e eVar) {
        str8.getClass();
        this.activity = h30Var;
        this.associatedRecording = aVar;
        this.badges = bVar;
        this.canonicalId = l;
        this.canonicalTrailId = l2;
        this.comment = str;
        this.commentHtml = str2;
        this.commentOriginalHtml = str3;
        this.commentLang = str4;
        this.commentOriginal = str5;
        this.commentSource = str6;
        this.createdTimestamp = str7;
        this.difficultyReasons = list;
        this.difficulty = num;
        this.infoAttributes = list2;
        this.obstacles = list3;
        this.replies = list4;
        this.metadata = cVar;
        this.rating = num2;
        this.ratingAttributes = list5;
        this.trailName = str8;
        this.user = t620Var;
        this.votes = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ bmt copy$default(bmt bmtVar, h30 h30Var, a aVar, b bVar, Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, Integer num, List list2, List list3, List list4, c cVar, Integer num2, List list5, String str8, t620 t620Var, e eVar, int i, Object obj) {
        e eVar2;
        t620 t620Var2;
        h30 h30Var2 = (i & 1) != 0 ? bmtVar.activity : h30Var;
        a aVar2 = (i & 2) != 0 ? bmtVar.associatedRecording : aVar;
        b bVar2 = (i & 4) != 0 ? bmtVar.badges : bVar;
        Long l3 = (i & 8) != 0 ? bmtVar.canonicalId : l;
        Long l4 = (i & 16) != 0 ? bmtVar.canonicalTrailId : l2;
        String str9 = (i & 32) != 0 ? bmtVar.comment : str;
        String str10 = (i & 64) != 0 ? bmtVar.commentHtml : str2;
        String str11 = (i & 128) != 0 ? bmtVar.commentOriginalHtml : str3;
        String str12 = (i & 256) != 0 ? bmtVar.commentLang : str4;
        String str13 = (i & 512) != 0 ? bmtVar.commentOriginal : str5;
        String str14 = (i & 1024) != 0 ? bmtVar.commentSource : str6;
        String str15 = (i & 2048) != 0 ? bmtVar.createdTimestamp : str7;
        List list6 = (i & 4096) != 0 ? bmtVar.difficultyReasons : list;
        Integer num3 = (i & 8192) != 0 ? bmtVar.difficulty : num;
        h30 h30Var3 = h30Var2;
        List list7 = (i & 16384) != 0 ? bmtVar.infoAttributes : list2;
        List list8 = (i & 32768) != 0 ? bmtVar.obstacles : list3;
        List list9 = (i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? bmtVar.replies : list4;
        c cVar2 = (i & 131072) != 0 ? bmtVar.metadata : cVar;
        Integer num4 = (i & 262144) != 0 ? bmtVar.rating : num2;
        List list10 = (i & 524288) != 0 ? bmtVar.ratingAttributes : list5;
        String str16 = (i & ByteChannelKt.CHANNEL_MAX_SIZE) != 0 ? bmtVar.trailName : str8;
        t620 t620Var3 = (i & 2097152) != 0 ? bmtVar.user : t620Var;
        if ((i & 4194304) != 0) {
            t620Var2 = t620Var3;
            eVar2 = bmtVar.votes;
        } else {
            eVar2 = eVar;
            t620Var2 = t620Var3;
        }
        return bmtVar.copy(h30Var3, aVar2, bVar2, l3, l4, str9, str10, str11, str12, str13, str14, str15, list6, num3, list7, list8, list9, cVar2, num4, list10, str16, t620Var2, eVar2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final h30 getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCommentOriginal() {
        return this.commentOriginal;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCommentSource() {
        return this.commentSource;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    public final List<String> component13() {
        return this.difficultyReasons;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getDifficulty() {
        return this.difficulty;
    }

    public final List<l30> component15() {
        return this.infoAttributes;
    }

    public final List<k30> component16() {
        return this.obstacles;
    }

    public final List<d> component17() {
        return this.replies;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final c getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getRating() {
        return this.rating;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final a getAssociatedRecording() {
        return this.associatedRecording;
    }

    public final List<l30> component20() {
        return this.ratingAttributes;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getTrailName() {
        return this.trailName;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final t620 getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final e getVotes() {
        return this.votes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final b getBadges() {
        return this.badges;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getCanonicalId() {
        return this.canonicalId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getCanonicalTrailId() {
        return this.canonicalTrailId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCommentHtml() {
        return this.commentHtml;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCommentOriginalHtml() {
        return this.commentOriginalHtml;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCommentLang() {
        return this.commentLang;
    }

    public final bmt copy(h30 activity, a associatedRecording, b badges, Long canonicalId, Long canonicalTrailId, String comment, String commentHtml, String commentOriginalHtml, String commentLang, String commentOriginal, String commentSource, String createdTimestamp, List<String> difficultyReasons, Integer difficulty, List<l30> infoAttributes, List<k30> obstacles, List<d> replies, c metadata, Integer rating, List<l30> ratingAttributes, String trailName, t620 user, e votes) {
        trailName.getClass();
        return new bmt(activity, associatedRecording, badges, canonicalId, canonicalTrailId, comment, commentHtml, commentOriginalHtml, commentLang, commentOriginal, commentSource, createdTimestamp, difficultyReasons, difficulty, infoAttributes, obstacles, replies, metadata, rating, ratingAttributes, trailName, user, votes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof bmt)) {
            return false;
        }
        bmt bmtVar = (bmt) other;
        return Intrinsics.f(this.activity, bmtVar.activity) && Intrinsics.f(this.associatedRecording, bmtVar.associatedRecording) && Intrinsics.f(this.badges, bmtVar.badges) && Intrinsics.f(this.canonicalId, bmtVar.canonicalId) && Intrinsics.f(this.canonicalTrailId, bmtVar.canonicalTrailId) && Intrinsics.f(this.comment, bmtVar.comment) && Intrinsics.f(this.commentHtml, bmtVar.commentHtml) && Intrinsics.f(this.commentOriginalHtml, bmtVar.commentOriginalHtml) && Intrinsics.f(this.commentLang, bmtVar.commentLang) && Intrinsics.f(this.commentOriginal, bmtVar.commentOriginal) && Intrinsics.f(this.commentSource, bmtVar.commentSource) && Intrinsics.f(this.createdTimestamp, bmtVar.createdTimestamp) && Intrinsics.f(this.difficultyReasons, bmtVar.difficultyReasons) && Intrinsics.f(this.difficulty, bmtVar.difficulty) && Intrinsics.f(this.infoAttributes, bmtVar.infoAttributes) && Intrinsics.f(this.obstacles, bmtVar.obstacles) && Intrinsics.f(this.replies, bmtVar.replies) && Intrinsics.f(this.metadata, bmtVar.metadata) && Intrinsics.f(this.rating, bmtVar.rating) && Intrinsics.f(this.ratingAttributes, bmtVar.ratingAttributes) && Intrinsics.f(this.trailName, bmtVar.trailName) && Intrinsics.f(this.user, bmtVar.user) && Intrinsics.f(this.votes, bmtVar.votes);
    }

    public final h30 getActivity() {
        return this.activity;
    }

    public final a getAssociatedRecording() {
        return this.associatedRecording;
    }

    public final b getBadges() {
        return this.badges;
    }

    public final Long getCanonicalId() {
        return this.canonicalId;
    }

    public final Long getCanonicalTrailId() {
        return this.canonicalTrailId;
    }

    public final String getComment() {
        return this.comment;
    }

    public final String getCommentHtml() {
        return this.commentHtml;
    }

    public final String getCommentLang() {
        return this.commentLang;
    }

    public final String getCommentOriginal() {
        return this.commentOriginal;
    }

    public final String getCommentOriginalHtml() {
        return this.commentOriginalHtml;
    }

    public final String getCommentSource() {
        return this.commentSource;
    }

    public final String getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    public final Integer getDifficulty() {
        return this.difficulty;
    }

    public final List<String> getDifficultyReasons() {
        return this.difficultyReasons;
    }

    public final List<l30> getInfoAttributes() {
        return this.infoAttributes;
    }

    public final c getMetadata() {
        return this.metadata;
    }

    public final List<k30> getObstacles() {
        return this.obstacles;
    }

    public final Integer getRating() {
        return this.rating;
    }

    public final List<l30> getRatingAttributes() {
        return this.ratingAttributes;
    }

    public final List<d> getReplies() {
        return this.replies;
    }

    public final String getTrailName() {
        return this.trailName;
    }

    public final t620 getUser() {
        return this.user;
    }

    public final e getVotes() {
        return this.votes;
    }

    public int hashCode() {
        return ((fbu.a((((((((((((((((((((((((((((((((((((((((this.activity == null ? 0 : this.activity.hashCode()) * 31) + (this.associatedRecording == null ? 0 : this.associatedRecording.hashCode())) * 31) + (this.badges == null ? 0 : this.badges.hashCode())) * 31) + (this.canonicalId == null ? 0 : this.canonicalId.hashCode())) * 31) + (this.canonicalTrailId == null ? 0 : this.canonicalTrailId.hashCode())) * 31) + (this.comment == null ? 0 : this.comment.hashCode())) * 31) + (this.commentHtml == null ? 0 : this.commentHtml.hashCode())) * 31) + (this.commentOriginalHtml == null ? 0 : this.commentOriginalHtml.hashCode())) * 31) + (this.commentLang == null ? 0 : this.commentLang.hashCode())) * 31) + (this.commentOriginal == null ? 0 : this.commentOriginal.hashCode())) * 31) + (this.commentSource == null ? 0 : this.commentSource.hashCode())) * 31) + (this.createdTimestamp == null ? 0 : this.createdTimestamp.hashCode())) * 31) + (this.difficultyReasons == null ? 0 : this.difficultyReasons.hashCode())) * 31) + (this.difficulty == null ? 0 : this.difficulty.hashCode())) * 31) + (this.infoAttributes == null ? 0 : this.infoAttributes.hashCode())) * 31) + (this.obstacles == null ? 0 : this.obstacles.hashCode())) * 31) + (this.replies == null ? 0 : this.replies.hashCode())) * 31) + (this.metadata == null ? 0 : this.metadata.hashCode())) * 31) + (this.rating == null ? 0 : this.rating.hashCode())) * 31) + (this.ratingAttributes == null ? 0 : this.ratingAttributes.hashCode())) * 31, 31, this.trailName) + (this.user == null ? 0 : this.user.hashCode())) * 31) + (this.votes != null ? this.votes.hashCode() : 0);
    }

    public String toString() {
        h30 h30Var = this.activity;
        a aVar = this.associatedRecording;
        b bVar = this.badges;
        Long l = this.canonicalId;
        Long l2 = this.canonicalTrailId;
        String str = this.comment;
        String str2 = this.commentHtml;
        String str3 = this.commentOriginalHtml;
        String str4 = this.commentLang;
        String str5 = this.commentOriginal;
        String str6 = this.commentSource;
        String str7 = this.createdTimestamp;
        List<String> list = this.difficultyReasons;
        Integer num = this.difficulty;
        List<l30> list2 = this.infoAttributes;
        List<k30> list3 = this.obstacles;
        List<d> list4 = this.replies;
        c cVar = this.metadata;
        Integer num2 = this.rating;
        List<l30> list5 = this.ratingAttributes;
        String str8 = this.trailName;
        t620 t620Var = this.user;
        e eVar = this.votes;
        StringBuilder sb = new StringBuilder("ReviewItemResponse(activity=");
        sb.append(h30Var);
        sb.append(", associatedRecording=");
        sb.append(aVar);
        sb.append(", badges=");
        sb.append(bVar);
        sb.append(", canonicalId=");
        sb.append(l);
        sb.append(", canonicalTrailId=");
        h18.s(sb, l2, ", comment=", str, ", commentHtml=");
        rr4.B(sb, str2, ", commentOriginalHtml=", str3, ", commentLang=");
        rr4.B(sb, str4, ", commentOriginal=", str5, ", commentSource=");
        rr4.B(sb, str6, ", createdTimestamp=", str7, ", difficultyReasons=");
        sb.append(list);
        sb.append(", difficulty=");
        sb.append(num);
        sb.append(", infoAttributes=");
        rr4.C(sb, list2, ", obstacles=", list3, ", replies=");
        sb.append(list4);
        sb.append(", metadata=");
        sb.append(cVar);
        sb.append(", rating=");
        sb.append(num2);
        sb.append(", ratingAttributes=");
        sb.append(list5);
        sb.append(", trailName=");
        sb.append(str8);
        sb.append(", user=");
        sb.append(t620Var);
        sb.append(", votes=");
        sb.append(eVar);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ bmt(h30 h30Var, a aVar, b bVar, Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, Integer num, List list2, List list3, List list4, c cVar, Integer num2, List list5, String str8, t620 t620Var, e eVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(h30Var, aVar, bVar, l, l2, str, str2, str3, str4, str5, str6, str7, list, num, list2, list3, list4, cVar, num2, list5, str8, t620Var, (i & 4194304) != 0 ? null : eVar);
    }
}
