package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.shared.tooltips.domain.Tooltip;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class t3z {
    public static final xvq a(Tooltip tooltip) {
        tooltip.getClass();
        if (tooltip instanceof Tooltip.Navigator.TrailConditions) {
            return new xvq(Integer.valueOf(R.string.peak_navigator_trail_conditions_tooltip), null, null, null, 495);
        }
        if (tooltip instanceof Tooltip.Navigator.KeepScreenOn) {
            return new xvq(Integer.valueOf(R.string.navigator_keep_screen_on_tooltip_title), Integer.valueOf(R.string.navigator_keep_screen_on_tooltip_body), null, null, 463);
        }
        if (tooltip instanceof Tooltip.Navigator.TakeMeThere) {
            return new xvq(Integer.valueOf(R.string.navigator_take_me_there_tooltip_title), Integer.valueOf(R.string.navigator_take_me_there_tooltip_body), null, null, 463);
        }
        if (tooltip instanceof Tooltip.Explore.Fab) {
            return new xvq(Integer.valueOf(R.string.peak_explore_fab_tooltip), null, null, null, 495);
        }
        if (tooltip instanceof Tooltip.Explore.OutdoorLens) {
            return new xvq(Integer.valueOf(R.string.observation_tooltip), null, null, null, 495);
        }
        if (tooltip instanceof Tooltip.Explore.LiveShare) {
            return new xvq(Integer.valueOf(R.string.explore_live_share_tooltip_header), Integer.valueOf(R.string.explore_live_share_tooltip_body), null, null, 463);
        }
        if (tooltip instanceof Tooltip.Explore.HeatMap) {
            return new xvq(Integer.valueOf(R.string.peak_explore_heatmap_tooltip), null, null, null, 495);
        }
        if (tooltip instanceof Tooltip.Explore.NewMapLayers) {
            return new xvq(Integer.valueOf(R.string.explore_new_map_layers_tooltip_title), Integer.valueOf(R.string.explore_new_map_layers_tooltip_body), null, null, 463);
        }
        if (tooltip instanceof Tooltip.TrailDetail.CustomRouteEditor) {
            return new xvq(Integer.valueOf(R.string.peak_trail_detail_byot_tooltip), null, Integer.valueOf(R.string.peak_trail_detail_byot_tooltip_button), null, 431);
        }
        if (tooltip instanceof Tooltip.TrailDetail.SendToGarmin) {
            return new xvq(Integer.valueOf(R.string.garmin_tooltip), null, null, null, 495);
        }
        if (tooltip instanceof Tooltip.TrailDetail.SendToCoros) {
            return new xvq(Integer.valueOf(R.string.coros_tooltip), null, null, null, 495);
        }
        if (tooltip instanceof Tooltip.TrailDetail.HikeTogetherGtm) {
            return new xvq(Integer.valueOf(R.string.hike_together_gtm_tooltip_title), Integer.valueOf(R.string.hike_together_gtm_tooltip_body), null, null, 463);
        }
        if (tooltip instanceof Tooltip.TrailDetail.MapCta) {
            return new xvq(Integer.valueOf(R.string.new_user_tooltips_trail_details_map_cta), null, null, null, 495);
        }
        if (tooltip instanceof Tooltip.TrailDetail.Save) {
            return new xvq(Integer.valueOf(R.string.new_user_tooltips_trail_details_save_cta), null, null, null, 495);
        }
        if (tooltip instanceof Tooltip.Explore.TapPins) {
            return new xvq(Integer.valueOf(R.string.new_user_tooltips_explore_map_tap_pins), null, null, null, 495);
        }
        if (tooltip instanceof Tooltip.ExploreList.MapCta) {
            return new xvq(Integer.valueOf(R.string.new_user_tooltips_explore_list_map_cta), null, null, null, 495);
        }
        if (tooltip instanceof Tooltip.RecordingDetail.CropRecording) {
            return new xvq(Integer.valueOf(R.string.tooltip_crop_recording_message), null, null, null, 495);
        }
        return ((tooltip instanceof Tooltip.Saved.ProfileMoved) || (tooltip instanceof Tooltip.ForYou.ProfileMoved) || (tooltip instanceof Tooltip.Activity.ProfileMoved)) ? new xvq(Integer.valueOf(R.string.profile_moved_tooltip_title), Integer.valueOf(R.string.profile_moved_tooltip_body), null, null, 463) : new xvq(null, null, null, null, 511);
    }
}
