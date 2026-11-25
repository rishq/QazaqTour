package com.qazaqtour.landmarklens.pngtoglb;

import defpackage.h18;
import defpackage.jg3;
import defpackage.rr4;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/qazaqtour/landmarklens/pngtoglb/DownSamplingConfig;", "", "originLat", "", "originLng", "near", "", "far", "<init>", "(DDFF)V", "getOriginLat", "()D", "getOriginLng", "getNear", "()F", "getFar", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "png_to_glb_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DownSamplingConfig {
    private final float far;
    private final float near;
    private final double originLat;
    private final double originLng;

    public DownSamplingConfig(double d, double d2, float f, float f2) {
        this.originLat = d;
        this.originLng = d2;
        this.near = f;
        this.far = f2;
    }

    public static /* synthetic */ DownSamplingConfig copy$default(DownSamplingConfig downSamplingConfig, double d, double d2, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = downSamplingConfig.originLat;
        }
        double d3 = d;
        if ((i & 2) != 0) {
            d2 = downSamplingConfig.originLng;
        }
        double d4 = d2;
        if ((i & 4) != 0) {
            f = downSamplingConfig.near;
        }
        float f3 = f;
        if ((i & 8) != 0) {
            f2 = downSamplingConfig.far;
        }
        return downSamplingConfig.copy(d3, d4, f3, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getOriginLat() {
        return this.originLat;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getOriginLng() {
        return this.originLng;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getNear() {
        return this.near;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getFar() {
        return this.far;
    }

    public final DownSamplingConfig copy(double originLat, double originLng, float near, float far) {
        return new DownSamplingConfig(originLat, originLng, near, far);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownSamplingConfig)) {
            return false;
        }
        DownSamplingConfig downSamplingConfig = (DownSamplingConfig) other;
        return Double.compare(this.originLat, downSamplingConfig.originLat) == 0 && Double.compare(this.originLng, downSamplingConfig.originLng) == 0 && Float.compare(this.near, downSamplingConfig.near) == 0 && Float.compare(this.far, downSamplingConfig.far) == 0;
    }

    public final float getFar() {
        return this.far;
    }

    public final float getNear() {
        return this.near;
    }

    public final double getOriginLat() {
        return this.originLat;
    }

    public final double getOriginLng() {
        return this.originLng;
    }

    public int hashCode() {
        return Float.hashCode(this.far) + h18.b(jg3.a(this.originLng, Double.hashCode(this.originLat) * 31, 31), this.near, 31);
    }

    public String toString() {
        double d = this.originLat;
        double d2 = this.originLng;
        float f = this.near;
        float f2 = this.far;
        StringBuilder sbT = rr4.t("DownSamplingConfig(originLat=", d, ", originLng=");
        sbT.append(d2);
        sbT.append(", near=");
        sbT.append(f);
        sbT.append(", far=");
        sbT.append(f2);
        sbT.append(")");
        return sbT.toString();
    }
}
