package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v13 ioq[], still in use, count: 1, list:
  (r0v13 ioq[]) from 0x010c: CONSTRUCTOR (r0v13 ioq[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:269) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes4.dex */
public final class ioq {
    BAY(R.drawable.pill_icon_bay_beach),
    BEACH(R.drawable.pill_icon_bay_beach),
    BIRD(R.drawable.pill_icon_bird),
    CAMPSITE(R.drawable.pill_icon_campsite),
    CAVE(R.drawable.pill_icon_cave),
    FORT(R.drawable.pill_icon_fort_monument_ruins),
    GARDEN(R.drawable.pill_icon_garden),
    HOT_SPRINGS(R.drawable.pill_icon_hot_springs),
    LAKE(R.drawable.pill_icon_lake),
    MONUMENT(R.drawable.pill_icon_fort_monument_ruins),
    OTHER(R.drawable.pill_icon_other),
    PEAK(R.drawable.pill_icon_peak),
    PHOTO_SPOT(R.drawable.pill_icon_photo_spot),
    RIVER(R.drawable.pill_icon_river),
    RUINS(R.drawable.pill_icon_fort_monument_ruins),
    VIEW(R.drawable.pill_icon_view),
    WATERFALL(R.drawable.pill_icon_waterfall),
    WILDLIFE(R.drawable.pill_icon_wildlife);

    public static final hoq Companion = new hoq();
    public static final /* synthetic */ yra d;
    public final int b;

    static {
        d = new yra(new ioq[]{r1, r2, r3, r4, r5, r6, r7, r0, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0});
    }

    public ioq(int i) {
        super(str, i);
        this.b = i;
    }

    public static wra getEntries() {
        return d;
    }

    public static ioq valueOf(String str) {
        return (ioq) Enum.valueOf(ioq.class, str);
    }

    public static ioq[] values() {
        return (ioq[]) c.clone();
    }

    public final int getIconResId() {
        return this.b;
    }
}
