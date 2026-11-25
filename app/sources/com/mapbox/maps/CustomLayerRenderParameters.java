package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import defpackage.fbu;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class CustomLayerRenderParameters implements Serializable {
    private final double bearing;
    private final DepthRange depthRange;
    private final ElevationData elevationData;
    private final double fieldOfView;
    private final double height;
    private final double latitude;
    private final double longitude;
    private final double pitch;
    private final CustomLayerMapProjection projection;
    private final List<Double> projectionMatrix;
    private final List<CanonicalTileID> renderToTilesIDs;
    private final double width;
    private final double zoom;

    private CustomLayerRenderParameters(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, List<Double> list, DepthRange depthRange, ElevationData elevationData, List<CanonicalTileID> list2, CustomLayerMapProjection customLayerMapProjection) {
        this.width = d;
        this.height = d2;
        this.latitude = d3;
        this.longitude = d4;
        this.zoom = d5;
        this.bearing = d6;
        this.pitch = d7;
        this.fieldOfView = d8;
        this.projectionMatrix = list;
        this.depthRange = depthRange;
        this.elevationData = elevationData;
        this.renderToTilesIDs = list2;
        this.projection = customLayerMapProjection;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CustomLayerRenderParameters.class != obj.getClass()) {
            return false;
        }
        CustomLayerRenderParameters customLayerRenderParameters = (CustomLayerRenderParameters) obj;
        return Double.compare(this.width, customLayerRenderParameters.width) == 0 && Double.compare(this.height, customLayerRenderParameters.height) == 0 && Double.compare(this.latitude, customLayerRenderParameters.latitude) == 0 && Double.compare(this.longitude, customLayerRenderParameters.longitude) == 0 && Double.compare(this.zoom, customLayerRenderParameters.zoom) == 0 && Double.compare(this.bearing, customLayerRenderParameters.bearing) == 0 && Double.compare(this.pitch, customLayerRenderParameters.pitch) == 0 && Double.compare(this.fieldOfView, customLayerRenderParameters.fieldOfView) == 0 && Objects.equals(this.projectionMatrix, customLayerRenderParameters.projectionMatrix) && Objects.equals(this.depthRange, customLayerRenderParameters.depthRange) && Objects.equals(this.elevationData, customLayerRenderParameters.elevationData) && Objects.equals(this.renderToTilesIDs, customLayerRenderParameters.renderToTilesIDs) && Objects.equals(this.projection, customLayerRenderParameters.projection);
    }

    public double getBearing() {
        return this.bearing;
    }

    public DepthRange getDepthRange() {
        return this.depthRange;
    }

    public ElevationData getElevationData() {
        return this.elevationData;
    }

    public double getFieldOfView() {
        return this.fieldOfView;
    }

    public double getHeight() {
        return this.height;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public double getPitch() {
        return this.pitch;
    }

    public CustomLayerMapProjection getProjection() {
        return this.projection;
    }

    public List<Double> getProjectionMatrix() {
        return this.projectionMatrix;
    }

    public List<CanonicalTileID> getRenderToTilesIDs() {
        return this.renderToTilesIDs;
    }

    public double getWidth() {
        return this.width;
    }

    public double getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.width), Double.valueOf(this.height), Double.valueOf(this.latitude), Double.valueOf(this.longitude), Double.valueOf(this.zoom), Double.valueOf(this.bearing), Double.valueOf(this.pitch), Double.valueOf(this.fieldOfView), this.projectionMatrix, this.depthRange, this.elevationData, this.renderToTilesIDs, this.projection);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[width: ");
        fbu.q(this.width, ", height: ", sb);
        fbu.q(this.height, ", latitude: ", sb);
        fbu.q(this.latitude, ", longitude: ", sb);
        fbu.q(this.longitude, ", zoom: ", sb);
        fbu.q(this.zoom, ", bearing: ", sb);
        fbu.q(this.bearing, ", pitch: ", sb);
        fbu.q(this.pitch, ", fieldOfView: ", sb);
        fbu.q(this.fieldOfView, ", projectionMatrix: ", sb);
        sb.append(RecordUtils.fieldToString(this.projectionMatrix));
        sb.append(", depthRange: ");
        sb.append(RecordUtils.fieldToString(this.depthRange));
        sb.append(", elevationData: ");
        sb.append(RecordUtils.fieldToString(this.elevationData));
        sb.append(", renderToTilesIDs: ");
        sb.append(RecordUtils.fieldToString(this.renderToTilesIDs));
        sb.append(", projection: ");
        sb.append(RecordUtils.fieldToString(this.projection));
        sb.append("]");
        return sb.toString();
    }

    @Deprecated
    public CustomLayerRenderParameters(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, List<Double> list, DepthRange depthRange, ElevationData elevationData, CustomLayerMapProjection customLayerMapProjection) {
        this.width = d;
        this.height = d2;
        this.latitude = d3;
        this.longitude = d4;
        this.zoom = d5;
        this.bearing = d6;
        this.pitch = d7;
        this.fieldOfView = d8;
        this.projectionMatrix = list;
        this.depthRange = depthRange;
        this.elevationData = elevationData;
        this.renderToTilesIDs = null;
        this.projection = customLayerMapProjection;
    }
}
