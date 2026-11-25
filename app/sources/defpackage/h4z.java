package defpackage;

import com.alltrails.shared.tooltips.domain.Tooltip;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class h4z {
    public static bg8 a(Tooltip tooltip) {
        tooltip.getClass();
        if (tooltip instanceof Tooltip.Explore.Fab) {
            return k4z.d;
        }
        if (tooltip instanceof Tooltip.Explore.HeatMap) {
            return l4z.d;
        }
        if (tooltip instanceof Tooltip.Explore.NewMapLayers) {
            return n4z.d;
        }
        if (tooltip instanceof Tooltip.Explore.OutdoorLens) {
            return r4z.d;
        }
        if (tooltip instanceof Tooltip.TrailDetail.CustomRouteEditor) {
            return j4z.d;
        }
        if (tooltip instanceof Tooltip.TrailDetail.SendToGarmin) {
            return u4z.d;
        }
        if (tooltip instanceof Tooltip.TrailDetail.SendToCoros) {
            return t4z.d;
        }
        if (tooltip instanceof Tooltip.Navigator.TrailConditions) {
            return w4z.d;
        }
        if (tooltip instanceof Tooltip.Explore.TapPins) {
            return p4z.d;
        }
        if (tooltip instanceof Tooltip.ExploreList.MapCta) {
            return o4z.d;
        }
        if (tooltip instanceof Tooltip.TrailDetail.NewUserSequence) {
            return q4z.d;
        }
        if (tooltip instanceof Tooltip.RouteUpload) {
            return x4z.d;
        }
        if (tooltip instanceof Tooltip.RecordingDetail.CropRecording) {
            return i4z.d;
        }
        if (tooltip instanceof Tooltip.Navigator.KeepScreenOn) {
            return m4z.d;
        }
        if (tooltip instanceof Tooltip.Navigator.TakeMeThere) {
            return v4z.d;
        }
        if ((tooltip instanceof Tooltip.ForYou.ProfileMoved) || (tooltip instanceof Tooltip.Activity.ProfileMoved) || (tooltip instanceof Tooltip.Saved.ProfileMoved)) {
            return s4z.d;
        }
        return null;
    }
}
