package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"La26;", "", "Companion", "z16", "Dismiss", "RequestFollow", "RequestFollowBack", "Block", "Unblock", "Unfollow", "Retract", "Accept", "Deny", "RemoveFollower", "QazaqTour.cmty:cmty-connections-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class a26 {

    @SerializedName("urn:qazaqtour:connect:accept-request")
    public static final a26 Accept;

    @SerializedName("urn:qazaqtour:connect:block")
    public static final a26 Block;
    public static final z16 Companion;

    @SerializedName("urn:qazaqtour:connect:deny-request")
    public static final a26 Deny;

    @SerializedName("urn:qazaqtour:connect:dismiss")
    public static final a26 Dismiss;

    @SerializedName("urn:qazaqtour:connect:remove-follower")
    public static final a26 RemoveFollower;

    @SerializedName("urn:qazaqtour:connect:request-follow")
    public static final a26 RequestFollow;

    @SerializedName("urn:qazaqtour:connect:request-follow-back")
    public static final a26 RequestFollowBack;

    @SerializedName("urn:qazaqtour:connect:retract-request")
    public static final a26 Retract;

    @SerializedName("urn:qazaqtour:connect:unblock")
    public static final a26 Unblock;

    @SerializedName("urn:qazaqtour:connect:unfollow")
    public static final a26 Unfollow;
    public static final /* synthetic */ a26[] b;
    public static final /* synthetic */ yra c;

    static {
        a26 a26Var = new a26("Dismiss", 0);
        Dismiss = a26Var;
        a26 a26Var2 = new a26("RequestFollow", 1);
        RequestFollow = a26Var2;
        a26 a26Var3 = new a26("RequestFollowBack", 2);
        RequestFollowBack = a26Var3;
        a26 a26Var4 = new a26("Block", 3);
        Block = a26Var4;
        a26 a26Var5 = new a26("Unblock", 4);
        Unblock = a26Var5;
        a26 a26Var6 = new a26("Unfollow", 5);
        Unfollow = a26Var6;
        a26 a26Var7 = new a26("Retract", 6);
        Retract = a26Var7;
        a26 a26Var8 = new a26("Accept", 7);
        Accept = a26Var8;
        a26 a26Var9 = new a26("Deny", 8);
        Deny = a26Var9;
        a26 a26Var10 = new a26("RemoveFollower", 9);
        RemoveFollower = a26Var10;
        a26[] a26VarArr = {a26Var, a26Var2, a26Var3, a26Var4, a26Var5, a26Var6, a26Var7, a26Var8, a26Var9, a26Var10};
        b = a26VarArr;
        c = new yra(a26VarArr);
        Companion = new z16();
    }

    public static wra getEntries() {
        return c;
    }

    public static a26 valueOf(String str) {
        return (a26) Enum.valueOf(a26.class, str);
    }

    public static a26[] values() {
        return (a26[]) b.clone();
    }
}
