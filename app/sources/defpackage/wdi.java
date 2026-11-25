package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lwdi;", "", "", "apiValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getApiValue", "()Ljava/lang/String;", "Dismiss", "RequestFollow", "RequestFollowBack", "Block", "Unblock", "Unfollow", "Retract", "Accept", "Deny", "RemoveFollower", "AllTrails.cmty:cmty-connections-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
@v39
public enum wdi {
    Dismiss("dismiss"),
    RequestFollow("request-follow"),
    RequestFollowBack("request-follow-back"),
    Block("block"),
    Unblock("unblock"),
    Unfollow("unfollow"),
    Retract("retract-request"),
    Accept("accept-request"),
    Deny("deny-request"),
    RemoveFollower("remove-follower");

    private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
    private final String apiValue;

    wdi(String str) {
        this.apiValue = str;
    }

    public static wra getEntries() {
        return $ENTRIES;
    }

    public final String getApiValue() {
        return this.apiValue;
    }
}
