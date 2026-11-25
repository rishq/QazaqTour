package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v21 yv0[], still in use, count: 1, list:
  (r0v21 yv0[]) from 0x0133: CONSTRUCTOR (r0v21 yv0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:308) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class yv0 {
    Unknown("unknown"),
    BottomFloatingBarDark("bottom floating bar dark"),
    BottomFloatingBarLight("bottom floating bar light"),
    ChatGptCard("chat gpt card"),
    Conditions("conditions"),
    DownloadOverflowMenuButtonClicked("download overflow menu button clicked"),
    GettingThere("getting there"),
    GlobalNavProfileDropdown("global nav profile dropdown"),
    HeaderBar("header bar"),
    HeroImageExpandButton("hero image expand button"),
    HeroImageInset("hero image inset"),
    Highlights("highlights"),
    HitTheTrailHeaderOverflowLinks("hit the trail header overflow links"),
    MapCard("map card"),
    MidPageHitTheTrailModule("mid-page hit the trail module"),
    MobileCtaBar("mobile cta bar"),
    MobileView("mobile view"),
    MobileWebDownloadOverflowLinks("mobile web download overflow links"),
    Reviews("reviews"),
    SurfaceType("surface type"),
    TrailDetailsExploreMap("trail details explore map");

    public static final xv0 Companion = new xv0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new yv0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1});
    }

    public yv0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final yv0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (yv0 yv0Var : values()) {
                if (Intrinsics.f(yv0Var.getAnalyticsValue(), str)) {
                    if (yv0Var == null) {
                        return Unknown;
                    }
                    return yv0Var;
                }
            }
            yv0Var = null;
            if (yv0Var == null) {
                return Unknown;
            }
            return yv0Var;
        }
    }

    public static yv0 valueOf(String str) {
        return (yv0) Enum.valueOf(yv0.class, str);
    }

    public static yv0[] values() {
        return (yv0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
