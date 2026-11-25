package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lw26;", "", "Companion", "v26", "BlockedBy", "Blocking", "ContactOf", "IsContactOf", "FollowRequested", "FollowRequestedBy", "Following", "SuggestedFollow", "FollowedBy", "Dismissed", "AllTrails.cmty:cmty-connections-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class w26 {

    @SerializedName("blocked-by")
    public static final w26 BlockedBy;

    @SerializedName("blocking")
    public static final w26 Blocking;
    public static final v26 Companion;

    @SerializedName("contact-of")
    public static final w26 ContactOf;

    @SerializedName("dismissed-suggested-follow")
    public static final w26 Dismissed;

    @SerializedName("follow-requested")
    public static final w26 FollowRequested;

    @SerializedName("follow-requested-by")
    public static final w26 FollowRequestedBy;

    @SerializedName("followed-by")
    public static final w26 FollowedBy;

    @SerializedName("following")
    public static final w26 Following;

    @SerializedName("is-contact-of")
    public static final w26 IsContactOf;

    @SerializedName("suggested-follow")
    public static final w26 SuggestedFollow;
    public static final /* synthetic */ w26[] b;
    public static final /* synthetic */ yra c;

    static {
        w26 w26Var = new w26("BlockedBy", 0);
        BlockedBy = w26Var;
        w26 w26Var2 = new w26("Blocking", 1);
        Blocking = w26Var2;
        w26 w26Var3 = new w26("ContactOf", 2);
        ContactOf = w26Var3;
        w26 w26Var4 = new w26("IsContactOf", 3);
        IsContactOf = w26Var4;
        w26 w26Var5 = new w26("FollowRequested", 4);
        FollowRequested = w26Var5;
        w26 w26Var6 = new w26("FollowRequestedBy", 5);
        FollowRequestedBy = w26Var6;
        w26 w26Var7 = new w26("Following", 6);
        Following = w26Var7;
        w26 w26Var8 = new w26("SuggestedFollow", 7);
        SuggestedFollow = w26Var8;
        w26 w26Var9 = new w26("FollowedBy", 8);
        FollowedBy = w26Var9;
        w26 w26Var10 = new w26("Dismissed", 9);
        Dismissed = w26Var10;
        w26[] w26VarArr = {w26Var, w26Var2, w26Var3, w26Var4, w26Var5, w26Var6, w26Var7, w26Var8, w26Var9, w26Var10};
        b = w26VarArr;
        c = new yra(w26VarArr);
        Companion = new v26();
    }

    public static wra getEntries() {
        return c;
    }

    public static w26 valueOf(String str) {
        return (w26) Enum.valueOf(w26.class, str);
    }

    public static w26[] values() {
        return (w26[]) b.clone();
    }
}
