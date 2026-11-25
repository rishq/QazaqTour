package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ScreenBox implements Serializable {
    private final ScreenCoordinate max;
    private final ScreenCoordinate min;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public ScreenBox(ScreenCoordinate screenCoordinate, ScreenCoordinate screenCoordinate2) {
        this.min = screenCoordinate;
        this.max = screenCoordinate2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ScreenBox.class != obj.getClass()) {
            return false;
        }
        ScreenBox screenBox = (ScreenBox) obj;
        return Objects.equals(this.min, screenBox.min) && Objects.equals(this.max, screenBox.max);
    }

    public ScreenCoordinate getMax() {
        return this.max;
    }

    public ScreenCoordinate getMin() {
        return this.min;
    }

    public int hashCode() {
        return Objects.hash(this.min, this.max);
    }

    public String toString() {
        return "[min: " + RecordUtils.fieldToString(this.min) + ", max: " + RecordUtils.fieldToString(this.max) + "]";
    }
}
