package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v29 oe0[], still in use, count: 1, list:
  (r0v29 oe0[]) from 0x01bb: CONSTRUCTOR (r0v29 oe0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:444) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oe0 {
    Unknown("unknown"),
    ConnectPage("connect page"),
    FirstPartyProfileFollowers("first party profile followers"),
    FirstPartyProfileFollowing("first party profile following"),
    FollowRequestsConnectList("follow requests connect list"),
    FollowRequestsViewAll("follow requests view all"),
    FollowingFeed("following feed"),
    IndividualFeedPost("individual feed post"),
    ListCollaborators("list collaborators"),
    LocationFeed("location feed"),
    ManageBlockedMembers("manage blocked members"),
    NewFollowersConnectList("new followers connect list"),
    NewFollowersViewAll("new followers view all"),
    NotificationPage("notification page"),
    PhotoView("photo view"),
    Reactions("reactions"),
    SuggestedMembersConnectList("suggested members connect list"),
    SuggestedMembersFeedCarousel("suggested members feed carousel"),
    SuggestedMembersViewAll("suggested members view all"),
    SyncedContactsConnectList("synced contacts connect list"),
    SyncedContactsViewAll("synced contacts view all"),
    ThirdPartyProfile("third party profile"),
    ThirdPartyProfileFollowers("third party profile followers"),
    ThirdPartyProfileFollowing("third party profile following"),
    ThirdPartyProfileMutuals("third party profile mutuals"),
    TrailPageActivity("trail page activity"),
    TrailPagePhoto("trail page photo"),
    TrailPageReview("trail page review"),
    TrailSharePrompt("trail share prompt");

    public static final ne0 Companion = new ne0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new oe0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1});
    }

    public oe0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final oe0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (oe0 oe0Var : values()) {
                if (Intrinsics.f(oe0Var.getAnalyticsValue(), str)) {
                    if (oe0Var == null) {
                        return Unknown;
                    }
                    return oe0Var;
                }
            }
            oe0Var = null;
            if (oe0Var == null) {
                return Unknown;
            }
            return oe0Var;
        }
    }

    public static oe0 valueOf(String str) {
        return (oe0) Enum.valueOf(oe0.class, str);
    }

    public static oe0[] values() {
        return (oe0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
