package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v20 ewx[], still in use, count: 1, list:
  (r0v20 ewx[]) from 0x0122: CONSTRUCTOR (r0v20 ewx[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:291) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ewx {
    UserId("user_id"),
    IsSubscribedToEmails("subscribed"),
    IsPlus("pro"),
    UserType("user_type"),
    UsesMetricSystem("metric"),
    FirstName("first_name"),
    LastName("last_name"),
    UserSlug("slug"),
    ReviewCount("num_reviews"),
    PhotoCount("num_photos"),
    RecordingCount("num_recordings"),
    FollowingCount("num_following"),
    FollowersCount("num_followers"),
    ListCount("num_lists"),
    CompletedCount("num_completed"),
    MapsCount("num_maps"),
    FavoritesCount("num_favorites"),
    Language("qazaqtour_language"),
    CountryCode("qazaqtour_country_code"),
    SignupDate("signup_date");

    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(ewxVarArr);
    }

    public ewx(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static ewx valueOf(String str) {
        return (ewx) Enum.valueOf(ewx.class, str);
    }

    public static ewx[] values() {
        return (ewx[]) c.clone();
    }

    public final String getAttributeString() {
        return this.b;
    }
}
