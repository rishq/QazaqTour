package com.google.android.filament.utils;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"pointAt", "Lcom/google/android/filament/utils/Float3;", "r", "Lcom/google/android/filament/utils/Ray;", "t", "", "filament-utils-android_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RayKt {
    public static final Float3 pointAt(Ray ray, float f) {
        ray.getClass();
        Float3 origin = ray.getOrigin();
        Float3 direction = ray.getDirection();
        Float3 float3 = new Float3(direction.getX() * f, direction.getY() * f, direction.getZ() * f);
        return new Float3(float3.getX() + origin.getX(), float3.getY() + origin.getY(), float3.getZ() + origin.getZ());
    }
}
