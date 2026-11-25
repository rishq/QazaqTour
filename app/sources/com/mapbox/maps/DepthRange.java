package com.mapbox.maps;

import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class DepthRange implements Serializable {
    private final float max;
    private final float min;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public DepthRange(float f, float f2) {
        this.min = f;
        this.max = f2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DepthRange.class != obj.getClass()) {
            return false;
        }
        DepthRange depthRange = (DepthRange) obj;
        return PartialEq.compare(this.min, depthRange.min) && PartialEq.compare(this.max, depthRange.max);
    }

    public float getMax() {
        return this.max;
    }

    public float getMin() {
        return this.min;
    }

    public int hashCode() {
        return Objects.hash(Float.valueOf(this.min), Float.valueOf(this.max));
    }

    public String toString() {
        return "[min: " + RecordUtils.fieldToString(Float.valueOf(this.min)) + ", max: " + RecordUtils.fieldToString(Float.valueOf(this.max)) + "]";
    }
}
