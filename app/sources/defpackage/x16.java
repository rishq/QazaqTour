package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x16 {
    public static final x16 ConnectionRequestContactList;
    public static final x16 ConnectionRequestPage;
    public static final x16 FirstPartyFollowers;
    public static final x16 FirstPartyFollowing;
    public static final x16 ManageMembers;
    public static final x16 NewFollowersContactList;
    public static final x16 NewFollowersPage;
    public static final x16 Reactions;
    public static final x16 SuggestionContactList;
    public static final x16 SuggestionsPage;
    public static final x16 SyncedFriendsContactList;
    public static final x16 SyncedFriendsPage;
    public static final x16 ThirdPartyFollowers;
    public static final x16 ThirdPartyFollowing;
    public static final x16 ThirdPartyMutualConnections;
    public static final x16 Unknown;
    public static final /* synthetic */ x16[] b;
    public static final /* synthetic */ yra c;

    static {
        x16 x16Var = new x16("SuggestionContactList", 0);
        SuggestionContactList = x16Var;
        x16 x16Var2 = new x16("SuggestionsPage", 1);
        SuggestionsPage = x16Var2;
        x16 x16Var3 = new x16("SyncedFriendsContactList", 2);
        SyncedFriendsContactList = x16Var3;
        x16 x16Var4 = new x16("SyncedFriendsPage", 3);
        SyncedFriendsPage = x16Var4;
        x16 x16Var5 = new x16("NewFollowersContactList", 4);
        NewFollowersContactList = x16Var5;
        x16 x16Var6 = new x16("NewFollowersPage", 5);
        NewFollowersPage = x16Var6;
        x16 x16Var7 = new x16("ConnectionRequestContactList", 6);
        ConnectionRequestContactList = x16Var7;
        x16 x16Var8 = new x16("ConnectionRequestPage", 7);
        ConnectionRequestPage = x16Var8;
        x16 x16Var9 = new x16("FirstPartyFollowers", 8);
        FirstPartyFollowers = x16Var9;
        x16 x16Var10 = new x16("ThirdPartyFollowers", 9);
        ThirdPartyFollowers = x16Var10;
        x16 x16Var11 = new x16("FirstPartyFollowing", 10);
        FirstPartyFollowing = x16Var11;
        x16 x16Var12 = new x16("ThirdPartyFollowing", 11);
        ThirdPartyFollowing = x16Var12;
        x16 x16Var13 = new x16("ThirdPartyMutualConnections", 12);
        ThirdPartyMutualConnections = x16Var13;
        x16 x16Var14 = new x16("Reactions", 13);
        Reactions = x16Var14;
        x16 x16Var15 = new x16("ManageMembers", 14);
        ManageMembers = x16Var15;
        x16 x16Var16 = new x16("Unknown", 15);
        Unknown = x16Var16;
        x16[] x16VarArr = {x16Var, x16Var2, x16Var3, x16Var4, x16Var5, x16Var6, x16Var7, x16Var8, x16Var9, x16Var10, x16Var11, x16Var12, x16Var13, x16Var14, x16Var15, x16Var16};
        b = x16VarArr;
        c = new yra(x16VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static x16 valueOf(String str) {
        return (x16) Enum.valueOf(x16.class, str);
    }

    public static x16[] values() {
        return (x16[]) b.clone();
    }

    public final oe0 toAnalyticsLocation() {
        switch (w16.a[ordinal()]) {
            case 1:
                return oe0.SuggestedMembersConnectList;
            case 2:
                return oe0.SuggestedMembersViewAll;
            case 3:
                return oe0.SyncedContactsConnectList;
            case 4:
                return oe0.SyncedContactsViewAll;
            case 5:
                return oe0.NewFollowersConnectList;
            case 6:
                return oe0.NewFollowersViewAll;
            case 7:
                return oe0.FollowRequestsConnectList;
            case 8:
                return oe0.FollowRequestsViewAll;
            case 9:
                return oe0.FirstPartyProfileFollowers;
            case 10:
                return oe0.FirstPartyProfileFollowing;
            case 11:
                return oe0.ThirdPartyProfileFollowers;
            case 12:
                return oe0.ThirdPartyProfileFollowing;
            case 13:
                return oe0.ThirdPartyProfileFollowing;
            case 14:
                return oe0.Reactions;
            case 15:
                return oe0.ManageBlockedMembers;
            case 16:
                return oe0.Unknown;
            default:
                k530.a();
                return null;
        }
    }
}
