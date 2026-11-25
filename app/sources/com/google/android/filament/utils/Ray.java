package com.google.android.filament.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/google/android/filament/utils/Ray;", "", "origin", "Lcom/google/android/filament/utils/Float3;", "direction", "<init>", "(Lcom/google/android/filament/utils/Float3;Lcom/google/android/filament/utils/Float3;)V", "getOrigin", "()Lcom/google/android/filament/utils/Float3;", "setOrigin", "(Lcom/google/android/filament/utils/Float3;)V", "getDirection", "setDirection", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Ray {
    private Float3 direction;
    private Float3 origin;

    public /* synthetic */ Ray(Float3 float3, Float3 float4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Float3(0.0f, 0.0f, 0.0f, 7, null) : float3, float4);
    }

    public static /* synthetic */ Ray copy$default(Ray ray, Float3 float3, Float3 float4, int i, Object obj) {
        if ((i & 1) != 0) {
            float3 = ray.origin;
        }
        if ((i & 2) != 0) {
            float4 = ray.direction;
        }
        return ray.copy(float3, float4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float3 getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float3 getDirection() {
        return this.direction;
    }

    public final Ray copy(Float3 origin, Float3 direction) {
        origin.getClass();
        direction.getClass();
        return new Ray(origin, direction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Ray)) {
            return false;
        }
        Ray ray = (Ray) other;
        return Intrinsics.f(this.origin, ray.origin) && Intrinsics.f(this.direction, ray.direction);
    }

    public final Float3 getDirection() {
        return this.direction;
    }

    public final Float3 getOrigin() {
        return this.origin;
    }

    public int hashCode() {
        return this.direction.hashCode() + (this.origin.hashCode() * 31);
    }

    public final void setDirection(Float3 float3) {
        float3.getClass();
        this.direction = float3;
    }

    public final void setOrigin(Float3 float3) {
        float3.getClass();
        this.origin = float3;
    }

    public String toString() {
        return "Ray(origin=" + this.origin + ", direction=" + this.direction + ")";
    }

    public Ray(Float3 float3, Float3 float4) {
        float3.getClass();
        float4.getClass();
        this.origin = float3;
        this.direction = float4;
    }
}
