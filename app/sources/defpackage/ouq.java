package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ouq[], still in use, count: 1, list:
  (r0v1 ouq[]) from 0x0148: CONSTRUCTOR (r0v1 ouq[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:329) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ouq {
    ROUTE_LINE(R.color.color_map_route_outline, R.color.color_map_route, 8.0d, 4.0d, 1.0d, 1.0d),
    ROUTE_LINE_IN_NAVIGATOR(R.color.color_map_route_outline, R.color.color_map_route, 8.0d, 4.0d, 1.0d, 1.0d),
    RECORDED_ROUTE_LINE(R.color.color_map_activity_outline, R.color.color_map_activity, 8.0d, 4.0d, 1.0d, 1.0d),
    POI_FOCUS_STATE_ROUTE_LINE(R.color.color_map_poi_outline, R.color.color_map_poi, 8.0d, 4.0d, 1.0d, 1.0d),
    POI_FOCUS_STATE_ROUTE_LINE_SATELLITE(R.color.color_map_poi_outline, R.color.color_map_poi, 8.0d, 4.0d, 0.85d, 1.0d),
    CUSTOM_ROUTES_PREVIOUS_ROUTE_LINE(R.color.custom_routes_previous_polyline_outline, R.color.custom_routes_previous_polyline, 8.0d, 4.0d, 1.0d, 1.0d),
    LAST_SAVED_ROUTE_LINE(R.color.custom_routes_previous_polyline_outline, R.color.custom_routes_previous_polyline, 6.0d, 3.0d, 0.5d, 0.5d),
    CROP_RECORDING_ORIGINAL_ROUTE_LINE(R.color.crop_recording_polyline_removed_outline, R.color.crop_recording_polyline_removed, 8.0d, 4.0d, 1.0d, 1.0d),
    CROP_RECORDING_NEW_ROUTE_LINE(R.color.crop_recording_polyline_outline, R.color.crop_recording_polyline, 8.0d, 4.0d, 1.0d, 1.0d),
    ROUTE_LINE_CUSTOM_ROUTE_1(R.color.color_map_custom_route_1_outline, R.color.color_map_custom_route_1, 8.0d, 4.0d, 1.0d, 1.0d),
    ROUTE_LINE_CUSTOM_ROUTE_2(R.color.color_map_custom_route_2_outline, R.color.color_map_custom_route_2, 8.0d, 4.0d, 1.0d, 1.0d),
    ROUTE_LINE_CUSTOM_ROUTE_3(R.color.color_map_custom_route_3_outline, R.color.color_map_custom_route_3, 8.0d, 4.0d, 1.0d, 1.0d),
    ROUTE_LINE_CUSTOM_ROUTE_4(R.color.color_map_custom_route_4_outline, R.color.color_map_custom_route_4, 8.0d, 4.0d, 1.0d, 1.0d);

    public static final /* synthetic */ yra i;
    public final int b;
    public final int c;
    public final double d;
    public final double e;
    public final double f;
    public final double g;

    static {
        i = new yra(ouqVarArr);
    }

    public ouq(int i2, int i3, double d, double d2, double d3, double d4) {
        super(str, i);
        this.b = i2;
        this.c = i3;
        this.d = d;
        this.e = d2;
        this.f = d3;
        this.g = d4;
    }

    public static wra getEntries() {
        return i;
    }

    public static ouq valueOf(String str) {
        return (ouq) Enum.valueOf(ouq.class, str);
    }

    public static ouq[] values() {
        return (ouq[]) h.clone();
    }

    public int getBaseColor() {
        return this.b;
    }

    public double getBaseOpacity() {
        return this.f;
    }

    public double getBaseWidth() {
        return this.d;
    }

    public int getTopColor() {
        return this.c;
    }

    public double getTopOpacity() {
        return this.g;
    }

    public double getTopWidth() {
        return this.e;
    }
}
