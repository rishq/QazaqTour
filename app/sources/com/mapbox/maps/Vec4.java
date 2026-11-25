package com.mapbox.maps;

import com.mapbox.bindgen.PartialEq;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import defpackage.fbu;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class Vec4 implements Serializable {
    private final double w;
    private final double x;
    private final double y;
    private final double z;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public Vec4(double d, double d2, double d3, double d4) {
        this.x = d;
        this.y = d2;
        this.z = d3;
        this.w = d4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Vec4.class != obj.getClass()) {
            return false;
        }
        Vec4 vec4 = (Vec4) obj;
        return PartialEq.compare(this.x, vec4.x) && PartialEq.compare(this.y, vec4.y) && PartialEq.compare(this.z, vec4.z) && PartialEq.compare(this.w, vec4.w);
    }

    public double getW() {
        return this.w;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public double getZ() {
        return this.z;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.x), Double.valueOf(this.y), Double.valueOf(this.z), Double.valueOf(this.w));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[x: ");
        fbu.q(this.x, ", y: ", sb);
        fbu.q(this.y, ", z: ", sb);
        fbu.q(this.z, ", w: ", sb);
        sb.append(RecordUtils.fieldToString(Double.valueOf(this.w)));
        sb.append("]");
        return sb.toString();
    }
}
