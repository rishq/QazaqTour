package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v28 eg0[], still in use, count: 1, list:
  (r0v28 eg0[]) from 0x01aa: CONSTRUCTOR (r0v28 eg0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:427) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class eg0 {
    Unknown("unknown"),
    AddPoiToRoute("add POI to route"),
    AddHandle("add handle"),
    AddOsmPoiToRoute("add osm poi to route"),
    CloseLoop("close loop"),
    DoubleBack("double back"),
    Dragged("dragged"),
    Draw("draw"),
    MakeShorter("make shorter"),
    ReduceElevationGain("reduce elevation gain"),
    RemovePoint("remove point"),
    ReverseDirection("reverse direction"),
    RevertUndo("revert undo"),
    SearchClicked("search clicked"),
    SearchEntered("search entered"),
    SegmentAdded("segment added"),
    SegmentLinked("segment linked"),
    SegmentUnlinked("segment unlinked"),
    SnapToPathsOff("snap to paths off"),
    SnapToPathsOn("snap to paths on"),
    SplitRouteEvenSplit("split route even split"),
    SplitRoutePrompted("split route prompted"),
    SplitRouteSuggested("split route suggested"),
    TakeTheScenicRoute("take the scenic route"),
    Tap("tap"),
    WaypointAdded("waypoint added"),
    WaypointClicked("waypoint clicked"),
    WaypointDeleted("waypoint deleted");

    public static final dg0 Companion = new dg0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new eg0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0});
    }

    public eg0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final eg0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (eg0 eg0Var : values()) {
                if (Intrinsics.f(eg0Var.getAnalyticsValue(), str)) {
                    if (eg0Var == null) {
                        return Unknown;
                    }
                    return eg0Var;
                }
            }
            eg0Var = null;
            if (eg0Var == null) {
                return Unknown;
            }
            return eg0Var;
        }
    }

    public static eg0 valueOf(String str) {
        return (eg0) Enum.valueOf(eg0.class, str);
    }

    public static eg0[] values() {
        return (eg0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
