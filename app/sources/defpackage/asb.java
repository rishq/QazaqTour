package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 asb[], still in use, count: 1, list:
  (r0v3 asb[]) from 0x00ba: CONSTRUCTOR (r0v3 asb[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:187) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class asb {
    Wildflowers("wildflowers"),
    FallColors("fall-colors"),
    Waterfalls("waterfalls"),
    HotSprings("hot-springs"),
    Beaches("beaches"),
    Caves("caves"),
    Historic("historic"),
    DogFriendly("dog-friendly"),
    KidFriendly("kid-friendly"),
    Wildlife("wildlife"),
    GreatViews("great-views"),
    Forests("forests"),
    LakeViews("lake-views"),
    RiverViews("river-views");

    public static final zrb Companion = new zrb();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new asb[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13});
    }

    public asb(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static asb valueOf(String str) {
        return (asb) Enum.valueOf(asb.class, str);
    }

    public static asb[] values() {
        return (asb[]) c.clone();
    }

    public final String getValue() {
        return this.b;
    }
}
