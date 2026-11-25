package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v26 sf0[], still in use, count: 1, list:
  (r0v26 sf0[]) from 0x0188: CONSTRUCTOR (r0v26 sf0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:393) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class sf0 {
    Unknown("unknown"),
    ConnectPage("connect page"),
    FeedPost("feed post"),
    FirstPartyProfileFollowers("first party profile followers"),
    FirstPartyProfileFollowing("first party profile following"),
    FollowRequestsConnectList("follow requests connect list"),
    FollowRequestsViewAll("follow requests view all"),
    ListCollaborators("list collaborators"),
    ManageBlockedMembers("manage blocked members"),
    MemberSearchDefaultResult("member search default result"),
    MemberSearchTextResult("member search text result"),
    NewFollowersConnectList("new followers connect list"),
    NewFollowersViewAll("new followers view all"),
    NotificationPage("notification page"),
    Reactions("reactions"),
    SuggestedMembersCarousel("suggested members carousel"),
    SuggestedMembersConnectList("suggested members connect list"),
    SuggestedMembersOverflow("suggested members overflow"),
    SyncedContactsConnectList("synced contacts connect list"),
    SyncedContactsViewAll("synced contacts view all"),
    ThirdPartyProfile("third party profile"),
    ThirdPartyProfileFollowers("third party profile followers"),
    ThirdPartyProfileFollowing("third party profile following"),
    ThirdPartyProfileMutuals("third party profile mutuals"),
    TrailDetailPhoto("trail detail photo"),
    TrailDetailReview("trail detail review");

    public static final rf0 Companion = new rf0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new sf0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0});
    }

    public sf0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final sf0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (sf0 sf0Var : values()) {
                if (Intrinsics.f(sf0Var.getAnalyticsValue(), str)) {
                    if (sf0Var == null) {
                        return Unknown;
                    }
                    return sf0Var;
                }
            }
            sf0Var = null;
            if (sf0Var == null) {
                return Unknown;
            }
            return sf0Var;
        }
    }

    public static sf0 valueOf(String str) {
        return (sf0) Enum.valueOf(sf0.class, str);
    }

    public static sf0[] values() {
        return (sf0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
