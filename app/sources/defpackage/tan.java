package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Ltan;", "", "<init>", "(Ljava/lang/String;I)V", "Lef0;", "toAnalyticsValue", "()Lef0;", "FollowRequests", "PinnedFollowRequests", "NewFollower", "ConnectEmptyState", "Likes", "Comment", "Title", "Divider", "AcceptedFollowRequest", "AllTrails.cmty:cmty-notifications-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public enum tan {
    FollowRequests,
    PinnedFollowRequests,
    NewFollower,
    ConnectEmptyState,
    Likes,
    Comment,
    Title,
    Divider,
    AcceptedFollowRequest;

    private static final /* synthetic */ wra $ENTRIES = ln1.O(values());

    public static wra getEntries() {
        return $ENTRIES;
    }

    public final ef0 toAnalyticsValue() {
        switch (san.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return ef0.NewFollowRequest;
            case 2:
                return ef0.NewFollowRequests;
            case 3:
                return ef0.AcceptedFollowRequest;
            case 4:
                return ef0.NewFollower;
            case 5:
                return ef0.Likes;
            case 6:
                return ef0.Comments;
            case 7:
            case 8:
            case 9:
                return ef0.Unknown;
            default:
                k530.a();
                return null;
        }
    }
}
