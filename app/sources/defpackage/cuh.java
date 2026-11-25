package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v21 cuh[], still in use, count: 1, list:
  (r0v21 cuh[]) from 0x0133: CONSTRUCTOR (r0v21 cuh[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:308) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes.dex */
public final class cuh {
    WaypointsUnselected("waypoints.unselected"),
    WaypointsSelected("waypoints.selected"),
    PhotosUnselected("photos.unselected"),
    PhotosSelected("photos.selected"),
    PhotosTitle("photos.title"),
    Polyline("polyline"),
    PolylineVerified("polyline.verified"),
    Endpoints("endpoints"),
    DirectionMarkers("directionmarkers"),
    TrailMarkersUnselected("trailmarkers.unselected"),
    TrailMarkersSelected("trailmarkers.selected"),
    TrailMarkersCluster("trailmarkers.cluster"),
    TrailHeadUnselected("trailheads.unselected"),
    TrailHeadSelected("trailheads.selected"),
    TrailHeadCluster("trailheads.cluster"),
    NationalParkMarkerDefault("national_park_marker_default"),
    OtherParkMarkerDefault("other_park_marker_default"),
    NonInteractiveParkMarker("non_interactive_park_marker"),
    LocationHighlight("location"),
    IsochroneFill("isochrone_fill_legacy"),
    IsochroneLine("isocrhone_line_legacy");

    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(cuhVarArr);
    }

    public cuh(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static cuh valueOf(String str) {
        return (cuh) Enum.valueOf(cuh.class, str);
    }

    public static cuh[] values() {
        return (cuh[]) c.clone();
    }

    public final String getLayerSuffix() {
        return this.b;
    }
}
