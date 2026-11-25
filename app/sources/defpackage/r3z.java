package defpackage;

import com.qazaqtour.shared.tooltips.domain.Tooltip;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class r3z {
    public static final kv0 a(Tooltip tooltip) {
        tooltip.getClass();
        if (tooltip != null) {
            if (tooltip instanceof Tooltip.Explore.Fab) {
                return kv0.Fab;
            }
            if (tooltip instanceof Tooltip.Explore.TapPins) {
                return kv0.TrailPins;
            }
            if (tooltip instanceof Tooltip.ExploreList.MapCta) {
                return kv0.ExploreMapCta;
            }
            if (tooltip instanceof Tooltip.TrailDetail.Save) {
                return kv0.Save;
            }
            if (tooltip instanceof Tooltip.TrailDetail.MapCta) {
                return kv0.NavigatorMapCta;
            }
            if (tooltip instanceof Tooltip.ObservationsCamera) {
                return kv0.ObservationId;
            }
            if (tooltip instanceof Tooltip.TrailDetail.SendToGarmin) {
                return kv0.SendToGarmin;
            }
            if (tooltip instanceof Tooltip.TrailDetail.SendToCoros) {
                return kv0.SendToCoros;
            }
            if (tooltip instanceof Tooltip.RouteUpload) {
                return kv0.RouteUpload;
            }
            if (tooltip instanceof Tooltip.RecordingDetail.CropRecording) {
                return kv0.CropRecording;
            }
            if (tooltip instanceof Tooltip.Navigator.TakeMeThere) {
                return kv0.TakeMeThere;
            }
        }
        bge feature = tooltip.getFeature();
        if (Intrinsics.f(feature, ife.b)) {
            return kv0.ObservationId;
        }
        if (Intrinsics.f(feature, tee.b)) {
            return kv0.CustomRoutes;
        }
        if (Intrinsics.f(feature, mee.b)) {
            return kv0.TrailConditions;
        }
        return Intrinsics.f(feature, ree.b) ? kv0.Heatmaps : kv0.Unknown;
    }

    public static final mv0 b(Tooltip tooltip) {
        tooltip.getClass();
        if (tooltip != null) {
            if (tooltip instanceof Tooltip.Explore.Fab) {
                return mv0.FabButton;
            }
            if (tooltip instanceof Tooltip.Explore) {
                return mv0.ExploreMap;
            }
            if (tooltip instanceof Tooltip.ExploreList) {
                return mv0.ExploreList;
            }
            if (tooltip instanceof Tooltip.Navigator) {
                return mv0.NavigatorMap;
            }
            if (tooltip instanceof Tooltip.TrailDetail) {
                return mv0.TrailDetailsPage;
            }
            if (tooltip instanceof Tooltip.ObservationsCamera) {
                return mv0.ObservationIdCameraPage;
            }
            if (tooltip instanceof Tooltip.RouteUpload) {
                return mv0.CustomRoutesAndMapsList;
            }
            if (tooltip instanceof Tooltip.RecordingDetail) {
                return mv0.Unknown;
            }
        }
        return mv0.Unknown;
    }
}
