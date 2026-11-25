package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lznc;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "FeedItem", "FollowSuggestion", "FeedEmptyCTA", "RecommendedContent", "Unknown", "AllTrails.cmty:cmty-feed-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
public enum znc {
    FeedItem,
    FollowSuggestion,
    FeedEmptyCTA,
    RecommendedContent,
    Unknown;

    public static final String FEED_EMPTY_CTA = "feed-empty-cta";
    public static final String FEED_ITEM = "feed-item";
    public static final String FOLLOW_SUGGESTION = "follow-suggestion";
    public static final String RECOMMENDED_CONTENT = "recommended-content";
    public static final String UNKNOWN = "unknown";
    private static final /* synthetic */ wra $ENTRIES = ln1.O(values());

    public static wra getEntries() {
        return $ENTRIES;
    }
}
