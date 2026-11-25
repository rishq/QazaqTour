package com.mapbox.maps.viewannotation;

import android.view.View;
import com.mapbox.geojson.Point;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.ViewAnnotationAnchorConfig;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J(\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0016¨\u0006\u0014"}, d2 = {"Lcom/mapbox/maps/viewannotation/OnViewAnnotationUpdatedListener;", "", "onViewAnnotationAnchorCoordinateUpdated", "", "view", "Landroid/view/View;", "anchorCoordinate", "Lcom/mapbox/geojson/Point;", "onViewAnnotationAnchorUpdated", LinkHeader.Parameters.Anchor, "Lcom/mapbox/maps/ViewAnnotationAnchorConfig;", "onViewAnnotationPositionUpdated", "leftTopCoordinate", "Lcom/mapbox/maps/ScreenCoordinate;", "width", "", "height", "onViewAnnotationVisibilityUpdated", "visible", "", "maps-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface OnViewAnnotationUpdatedListener {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void onViewAnnotationAnchorCoordinateUpdated(OnViewAnnotationUpdatedListener onViewAnnotationUpdatedListener, View view, Point point) {
            view.getClass();
            point.getClass();
        }

        public static void onViewAnnotationAnchorUpdated(OnViewAnnotationUpdatedListener onViewAnnotationUpdatedListener, View view, ViewAnnotationAnchorConfig viewAnnotationAnchorConfig) {
            view.getClass();
            viewAnnotationAnchorConfig.getClass();
        }

        public static void onViewAnnotationPositionUpdated(OnViewAnnotationUpdatedListener onViewAnnotationUpdatedListener, View view, ScreenCoordinate screenCoordinate, double d, double d2) {
            view.getClass();
            screenCoordinate.getClass();
        }

        public static void onViewAnnotationVisibilityUpdated(OnViewAnnotationUpdatedListener onViewAnnotationUpdatedListener, View view, boolean z) {
            view.getClass();
        }
    }

    void onViewAnnotationAnchorCoordinateUpdated(View view, Point anchorCoordinate);

    void onViewAnnotationAnchorUpdated(View view, ViewAnnotationAnchorConfig anchor);

    void onViewAnnotationPositionUpdated(View view, ScreenCoordinate leftTopCoordinate, double width, double height);

    void onViewAnnotationVisibilityUpdated(View view, boolean visible);
}
