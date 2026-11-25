package com.google.android.filament.utils;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import defpackage.coi;
import defpackage.h18;
import defpackage.hza;
import defpackage.k530;
import defpackage.rr4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0086\b\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0086\b\u001a#\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0086\b\u001a#\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0086\b\u001a#\u0010\u0000\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0086\b\u001a#\u0010\u0000\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0086\b\u001a#\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0086\b\u001a#\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0086\b\u001a#\u0010\u0000\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0086\b\u001a#\u0010\u0000\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000b2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0086\b\u001a#\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0086\b\u001a#\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000b2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0086\b\u001a\u000e\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003\u001a\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t\u001a\u000e\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t\u001a\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b\u001a\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b\u001a\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b\u001a\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0011\u001a\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b\u001a\u000e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b\u001a\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u001a.\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u001a\u0016\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0005\u001a\u000e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001e\u001a\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u001a\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u000b\u001a\u000e\u0010 \u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b\u001a \u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00112\b\b\u0002\u0010$\u001a\u00020\u0011\u001a \u0010%\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00112\b\b\u0002\u0010$\u001a\u00020\u0011\u001a&\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0005\u001a6\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0005¨\u00061"}, d2 = {"equal", "Lcom/google/android/filament/utils/Bool2;", "a", "Lcom/google/android/filament/utils/Mat2;", "b", "", "delta", "notEqual", "Lcom/google/android/filament/utils/Bool3;", "Lcom/google/android/filament/utils/Mat3;", "Lcom/google/android/filament/utils/Bool4;", "Lcom/google/android/filament/utils/Mat4;", "transpose", "m", "inverse", "scale", "s", "Lcom/google/android/filament/utils/Float3;", "translation", "t", "rotation", DateTokenConverter.CONVERTER_KEY, "order", "Lcom/google/android/filament/utils/RotationsOrder;", "yaw", "pitch", "roll", "axis", "angle", "quaternion", "Lcom/google/android/filament/utils/Quaternion;", "eulerAngles", "normal", "lookAt", "eye", "target", "up", "lookTowards", "forward", "perspective", "fov", "ratio", "near", "far", "ortho", "l", "r", "n", "f", "filament-utils-android_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MatrixKt {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RotationsOrder.values().length];
            try {
                iArr[RotationsOrder.XZY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RotationsOrder.XYZ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RotationsOrder.YXZ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RotationsOrder.YZX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RotationsOrder.ZYX.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RotationsOrder.ZXY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final Bool4 equal(Mat4 mat4, Mat4 mat5, float f) {
        mat4.getClass();
        mat5.getClass();
        Float4 x = mat4.getX();
        Float4 x2 = mat5.getX();
        boolean z = false;
        boolean z2 = hza.n(x2, x.getX()) < f && hza.p(x2, x.getY()) < f && hza.r(x2, x.getZ()) < f && hza.b(x2, x.getW()) < f;
        Float4 y = mat4.getY();
        Float4 y2 = mat5.getY();
        boolean z3 = hza.n(y2, y.getX()) < f && hza.p(y2, y.getY()) < f && hza.r(y2, y.getZ()) < f && hza.b(y2, y.getW()) < f;
        Float4 z4 = mat4.getZ();
        Float4 z5 = mat5.getZ();
        boolean z6 = hza.n(z5, z4.getX()) < f && hza.p(z5, z4.getY()) < f && hza.r(z5, z4.getZ()) < f && hza.b(z5, z4.getW()) < f;
        Float4 w = mat4.getW();
        Float4 w2 = mat5.getW();
        if (hza.n(w2, w.getX()) < f && hza.p(w2, w.getY()) < f && hza.r(w2, w.getZ()) < f && hza.b(w2, w.getW()) < f) {
            z = true;
        }
        return new Bool4(z2, z3, z6, z);
    }

    public static /* synthetic */ Bool4 equal$default(Mat4 mat4, Mat4 mat5, float f, int i, Object obj) {
        if ((i & 4) != 0) {
            f = 0.0f;
        }
        mat4.getClass();
        mat5.getClass();
        Float4 x = mat4.getX();
        Float4 x2 = mat5.getX();
        boolean z = false;
        boolean z2 = hza.n(x2, x.getX()) < f && hza.p(x2, x.getY()) < f && hza.r(x2, x.getZ()) < f && hza.b(x2, x.getW()) < f;
        Float4 y = mat4.getY();
        Float4 y2 = mat5.getY();
        boolean z3 = hza.n(y2, y.getX()) < f && hza.p(y2, y.getY()) < f && hza.r(y2, y.getZ()) < f && hza.b(y2, y.getW()) < f;
        Float4 z4 = mat4.getZ();
        Float4 z5 = mat5.getZ();
        boolean z6 = hza.n(z5, z4.getX()) < f && hza.p(z5, z4.getY()) < f && hza.r(z5, z4.getZ()) < f && hza.b(z5, z4.getW()) < f;
        Float4 w = mat4.getW();
        Float4 w2 = mat5.getW();
        if (hza.n(w2, w.getX()) < f && hza.p(w2, w.getY()) < f && hza.r(w2, w.getZ()) < f && hza.b(w2, w.getW()) < f) {
            z = true;
        }
        return new Bool4(z2, z3, z6, z);
    }

    public static final Float3 eulerAngles(Mat4 mat4, RotationsOrder rotationsOrder) {
        mat4.getClass();
        rotationsOrder.getClass();
        Float3 float3 = new Float3(0.0f, 0.0f, 0.0f, 7, null);
        float f = 1.0f;
        switch (WhenMappings.$EnumSwitchMapping$0[rotationsOrder.ordinal()]) {
            case 1:
                VectorComponent pitch = rotationsOrder.getPitch();
                float x = mat4.getY().getX();
                if (x < -1.0f) {
                    f = -1.0f;
                } else if (x <= 1.0f) {
                    f = x;
                }
                float3.set(pitch, (float) Math.asin(-f));
                if (Math.abs(mat4.getY().getX()) >= 0.9999999f) {
                    float3.set(rotationsOrder.getYaw(), (float) Math.atan2(-mat4.getZ().getY(), mat4.getZ().getZ()));
                    float3.set(rotationsOrder.getRoll(), 0.0f);
                } else {
                    float3.set(rotationsOrder.getYaw(), (float) Math.atan2(mat4.getY().getZ(), mat4.getY().getY()));
                    float3.set(rotationsOrder.getRoll(), (float) Math.atan2(mat4.getZ().getX(), mat4.getX().getX()));
                }
                break;
            case 2:
                VectorComponent pitch2 = rotationsOrder.getPitch();
                float x2 = mat4.getZ().getX();
                if (x2 < -1.0f) {
                    f = -1.0f;
                } else if (x2 <= 1.0f) {
                    f = x2;
                }
                float3.set(pitch2, (float) Math.asin(f));
                if (Math.abs(mat4.getZ().getX()) >= 0.9999999f) {
                    float3.set(rotationsOrder.getYaw(), (float) Math.atan2(mat4.getY().getZ(), mat4.getY().getY()));
                    float3.set(rotationsOrder.getRoll(), 0.0f);
                } else {
                    float3.set(rotationsOrder.getYaw(), (float) Math.atan2(-mat4.getZ().getY(), mat4.getZ().getZ()));
                    float3.set(rotationsOrder.getRoll(), (float) Math.atan2(-mat4.getY().getX(), mat4.getX().getX()));
                }
                break;
            case 3:
                VectorComponent pitch3 = rotationsOrder.getPitch();
                float y = mat4.getZ().getY();
                if (y < -1.0f) {
                    f = -1.0f;
                } else if (y <= 1.0f) {
                    f = y;
                }
                float3.set(pitch3, (float) Math.asin(-f));
                if (Math.abs(mat4.getZ().getY()) >= 0.9999999f) {
                    float3.set(rotationsOrder.getYaw(), (float) Math.atan2(-mat4.getX().getZ(), mat4.getX().getX()));
                    float3.set(rotationsOrder.getRoll(), 0.0f);
                } else {
                    float3.set(rotationsOrder.getYaw(), (float) Math.atan2(mat4.getZ().getX(), mat4.getZ().getZ()));
                    float3.set(rotationsOrder.getRoll(), (float) Math.atan2(mat4.getX().getY(), mat4.getY().getY()));
                }
                break;
            case 4:
                VectorComponent pitch4 = rotationsOrder.getPitch();
                float y2 = mat4.getX().getY();
                if (y2 < -1.0f) {
                    f = -1.0f;
                } else if (y2 <= 1.0f) {
                    f = y2;
                }
                float3.set(pitch4, (float) Math.asin(f));
                if (Math.abs(mat4.getX().getY()) >= 0.9999999f) {
                    float3.set(rotationsOrder.getRoll(), 0.0f);
                    float3.set(rotationsOrder.getYaw(), (float) Math.atan2(mat4.getZ().getX(), mat4.getZ().getZ()));
                } else {
                    float3.set(rotationsOrder.getRoll(), (float) Math.atan2(-mat4.getZ().getY(), mat4.getY().getY()));
                    float3.set(rotationsOrder.getYaw(), (float) Math.atan2(-mat4.getX().getZ(), mat4.getX().getX()));
                }
                break;
            case 5:
                VectorComponent pitch5 = rotationsOrder.getPitch();
                float z = mat4.getX().getZ();
                if (z < -1.0f) {
                    f = -1.0f;
                } else if (z <= 1.0f) {
                    f = z;
                }
                float3.set(pitch5, (float) Math.asin(-f));
                if (Math.abs(mat4.getX().getZ()) >= 0.9999999f) {
                    float3.set(rotationsOrder.getRoll(), 0.0f);
                    float3.set(rotationsOrder.getYaw(), (float) Math.atan2(-mat4.getY().getX(), mat4.getY().getY()));
                } else {
                    float3.set(rotationsOrder.getRoll(), (float) Math.atan2(mat4.getY().getZ(), mat4.getZ().getZ()));
                    float3.set(rotationsOrder.getYaw(), (float) Math.atan2(mat4.getX().getY(), mat4.getX().getX()));
                }
                break;
            case 6:
                VectorComponent pitch6 = rotationsOrder.getPitch();
                float z2 = mat4.getY().getZ();
                if (z2 < -1.0f) {
                    f = -1.0f;
                } else if (z2 <= 1.0f) {
                    f = z2;
                }
                float3.set(pitch6, (float) Math.asin(f));
                if (Math.abs(mat4.getY().getZ()) >= 0.9999999f) {
                    float3.set(rotationsOrder.getRoll(), 0.0f);
                    float3.set(rotationsOrder.getYaw(), (float) Math.atan2(mat4.getX().getY(), mat4.getX().getX()));
                } else {
                    float3.set(rotationsOrder.getRoll(), (float) Math.atan2(-mat4.getX().getZ(), mat4.getZ().getZ()));
                    float3.set(rotationsOrder.getYaw(), (float) Math.atan2(-mat4.getY().getX(), mat4.getY().getY()));
                }
                break;
            default:
                k530.a();
                return null;
        }
        Float3 float3Copy$default = Float3.copy$default(float3, 0.0f, 0.0f, 0.0f, 7, null);
        float3Copy$default.setX(float3Copy$default.getX() * 57.295776f);
        float3Copy$default.setY(float3Copy$default.getY() * 57.295776f);
        float3Copy$default.setZ(float3Copy$default.getZ() * 57.295776f);
        return float3Copy$default;
    }

    public static /* synthetic */ Float3 eulerAngles$default(Mat4 mat4, RotationsOrder rotationsOrder, int i, Object obj) {
        if ((i & 2) != 0) {
            rotationsOrder = RotationsOrder.ZYX;
        }
        return eulerAngles(mat4, rotationsOrder);
    }

    public static final Mat4 inverse(Mat4 mat4) {
        mat4.getClass();
        Mat4 mat5 = new Mat4((Float4) null, (Float4) null, (Float4) null, (Float4) null, 15, (DefaultConstructorMarker) null);
        float w = mat4.getW().getW() * mat4.getZ().getZ();
        float w2 = mat4.getZ().getW() * mat4.getW().getZ();
        float w3 = mat4.getW().getW() * mat4.getY().getZ();
        float w4 = mat4.getY().getW() * mat4.getW().getZ();
        float w5 = mat4.getZ().getW() * mat4.getY().getZ();
        float w6 = mat4.getY().getW() * mat4.getZ().getZ();
        float w7 = mat4.getW().getW() * mat4.getX().getZ();
        float w8 = mat4.getX().getW() * mat4.getW().getZ();
        float w9 = mat4.getZ().getW() * mat4.getX().getZ();
        float w10 = mat4.getX().getW() * mat4.getZ().getZ();
        float w11 = mat4.getY().getW() * mat4.getX().getZ();
        float w12 = mat4.getX().getW() * mat4.getY().getZ();
        mat5.getX().setX((mat4.getW().getY() * w5) + (mat4.getZ().getY() * w4) + (mat4.getY().getY() * w));
        Float4 x = mat5.getX();
        x.setX(x.getX() - ((mat4.getW().getY() * w6) + ((mat4.getZ().getY() * w3) + (mat4.getY().getY() * w2))));
        mat5.getX().setY((mat4.getW().getY() * w10) + (mat4.getZ().getY() * w7) + (mat4.getX().getY() * w2));
        Float4 x2 = mat5.getX();
        x2.setY(x2.getY() - ((mat4.getW().getY() * w9) + ((mat4.getZ().getY() * w8) + (mat4.getX().getY() * w))));
        mat5.getX().setZ((mat4.getW().getY() * w11) + (mat4.getY().getY() * w8) + (mat4.getX().getY() * w3));
        Float4 x3 = mat5.getX();
        x3.setZ(x3.getZ() - ((mat4.getW().getY() * w12) + ((mat4.getY().getY() * w7) + (mat4.getX().getY() * w4))));
        mat5.getX().setW((mat4.getZ().getY() * w12) + (mat4.getY().getY() * w9) + (mat4.getX().getY() * w6));
        Float4 x4 = mat5.getX();
        x4.setW(x4.getW() - ((mat4.getZ().getY() * w11) + ((mat4.getY().getY() * w10) + (mat4.getX().getY() * w5))));
        mat5.getY().setX((mat4.getW().getX() * w6) + (mat4.getZ().getX() * w3) + (mat4.getY().getX() * w2));
        Float4 y = mat5.getY();
        y.setX(y.getX() - ((mat4.getW().getX() * w5) + ((mat4.getZ().getX() * w4) + (mat4.getY().getX() * w))));
        mat5.getY().setY((mat4.getW().getX() * w9) + (mat4.getZ().getX() * w8) + (mat4.getX().getX() * w));
        Float4 y2 = mat5.getY();
        y2.setY(y2.getY() - ((mat4.getW().getX() * w10) + ((mat4.getZ().getX() * w7) + (mat4.getX().getX() * w2))));
        mat5.getY().setZ((mat4.getW().getX() * w12) + (mat4.getY().getX() * w7) + (mat4.getX().getX() * w4));
        Float4 y3 = mat5.getY();
        y3.setZ(y3.getZ() - ((mat4.getW().getX() * w11) + ((mat4.getY().getX() * w8) + (mat4.getX().getX() * w3))));
        mat5.getY().setW((mat4.getZ().getX() * w11) + (mat4.getY().getX() * w10) + (mat4.getX().getX() * w5));
        Float4 y4 = mat5.getY();
        y4.setW(y4.getW() - ((mat4.getZ().getX() * w12) + ((mat4.getY().getX() * w9) + (mat4.getX().getX() * w6))));
        float y5 = mat4.getW().getY() * mat4.getZ().getX();
        float y6 = mat4.getZ().getY() * mat4.getW().getX();
        float y7 = mat4.getW().getY() * mat4.getY().getX();
        float y8 = mat4.getY().getY() * mat4.getW().getX();
        float y9 = mat4.getZ().getY() * mat4.getY().getX();
        float y10 = mat4.getY().getY() * mat4.getZ().getX();
        float y11 = mat4.getW().getY() * mat4.getX().getX();
        float y12 = mat4.getX().getY() * mat4.getW().getX();
        float y13 = mat4.getZ().getY() * mat4.getX().getX();
        float y14 = mat4.getX().getY() * mat4.getZ().getX();
        float y15 = mat4.getY().getY() * mat4.getX().getX();
        float y16 = mat4.getX().getY() * mat4.getY().getX();
        mat5.getZ().setX((mat4.getW().getW() * y9) + (mat4.getZ().getW() * y8) + (mat4.getY().getW() * y5));
        Float4 z = mat5.getZ();
        z.setX(z.getX() - ((mat4.getW().getW() * y10) + ((mat4.getZ().getW() * y7) + (mat4.getY().getW() * y6))));
        mat5.getZ().setY((mat4.getW().getW() * y14) + (mat4.getZ().getW() * y11) + (mat4.getX().getW() * y6));
        Float4 z2 = mat5.getZ();
        z2.setY(z2.getY() - ((mat4.getW().getW() * y13) + ((mat4.getZ().getW() * y12) + (mat4.getX().getW() * y5))));
        mat5.getZ().setZ((mat4.getW().getW() * y15) + (mat4.getY().getW() * y12) + (mat4.getX().getW() * y7));
        Float4 z3 = mat5.getZ();
        z3.setZ(z3.getZ() - ((mat4.getW().getW() * y16) + ((mat4.getY().getW() * y11) + (mat4.getX().getW() * y8))));
        mat5.getZ().setW((mat4.getZ().getW() * y16) + (mat4.getY().getW() * y13) + (mat4.getX().getW() * y10));
        Float4 z4 = mat5.getZ();
        z4.setW(z4.getW() - ((mat4.getZ().getW() * y15) + ((mat4.getY().getW() * y14) + (mat4.getX().getW() * y9))));
        mat5.getW().setX((mat4.getY().getZ() * y6) + (mat4.getW().getZ() * y10) + (mat4.getZ().getZ() * y7));
        Float4 w13 = mat5.getW();
        w13.setX(w13.getX() - ((mat4.getZ().getZ() * y8) + ((mat4.getY().getZ() * y5) + (mat4.getW().getZ() * y9))));
        mat5.getW().setY((mat4.getZ().getZ() * y12) + (mat4.getX().getZ() * y5) + (mat4.getW().getZ() * y13));
        Float4 w14 = mat5.getW();
        w14.setY(w14.getY() - ((mat4.getX().getZ() * y6) + ((mat4.getW().getZ() * y14) + (mat4.getZ().getZ() * y11))));
        mat5.getW().setZ((mat4.getX().getZ() * y8) + (mat4.getW().getZ() * y16) + (mat4.getY().getZ() * y11));
        Float4 w15 = mat5.getW();
        w15.setZ(w15.getZ() - ((mat4.getY().getZ() * y12) + ((mat4.getX().getZ() * y7) + (mat4.getW().getZ() * y15))));
        mat5.getW().setW((mat4.getY().getZ() * y14) + (mat4.getX().getZ() * y9) + (mat4.getZ().getZ() * y15));
        Float4 w16 = mat5.getW();
        w16.setW(w16.getW() - ((mat4.getX().getZ() * y10) + ((mat4.getZ().getZ() * y16) + (mat4.getY().getZ() * y13))));
        return mat5.div((mat5.getX().getW() * mat4.getW().getX()) + (mat5.getX().getZ() * mat4.getZ().getX()) + (mat5.getX().getY() * mat4.getY().getX()) + (mat5.getX().getX() * mat4.getX().getX()));
    }

    public static final Mat4 lookAt(Float3 float3, Float3 float4, Float3 float5) {
        float3.getClass();
        float4.getClass();
        float5.getClass();
        return lookTowards(float3, new Float3(float4.getX() - float3.getX(), float4.getY() - float3.getY(), float4.getZ() - float3.getZ()), float5);
    }

    public static /* synthetic */ Mat4 lookAt$default(Float3 float3, Float3 float4, Float3 float5, int i, Object obj) {
        if ((i & 4) != 0) {
            float5 = new Float3(0.0f, 0.0f, 1.0f, 3, null);
        }
        return lookAt(float3, float4, float5);
    }

    public static final Mat4 lookTowards(Float3 float3, Float3 float4, Float3 float5) {
        float3.getClass();
        float4.getClass();
        float5.getClass();
        Float3 float3Normalize = VectorKt.normalize(float4);
        Float3 float3Normalize2 = VectorKt.normalize(new Float3((float5.getZ() * float3Normalize.getY()) - (float5.getY() * float3Normalize.getZ()), (float5.getX() * float3Normalize.getZ()) - (float5.getZ() * float3Normalize.getX()), (float5.getY() * float3Normalize.getX()) - (float5.getX() * float3Normalize.getY())));
        return new Mat4(new Float4(float3Normalize2, 0.0f, 2, (DefaultConstructorMarker) null), new Float4(VectorKt.normalize(new Float3((float3Normalize.getZ() * float3Normalize2.getY()) - (float3Normalize.getY() * float3Normalize2.getZ()), (float3Normalize.getX() * float3Normalize2.getZ()) - (float3Normalize.getZ() * float3Normalize2.getX()), (float3Normalize.getY() * float3Normalize2.getX()) - (float3Normalize.getX() * float3Normalize2.getY()))), 0.0f, 2, (DefaultConstructorMarker) null), new Float4(float3Normalize.unaryMinus(), 0.0f, 2, (DefaultConstructorMarker) null), new Float4(float3, 1.0f));
    }

    public static /* synthetic */ Mat4 lookTowards$default(Float3 float3, Float3 float4, Float3 float5, int i, Object obj) {
        if ((i & 4) != 0) {
            float5 = new Float3(0.0f, 0.0f, 1.0f, 3, null);
        }
        return lookTowards(float3, float4, float5);
    }

    public static final Mat4 normal(Mat4 mat4) {
        mat4.getClass();
        Float4 x = mat4.getX();
        Float3 float3 = new Float3(x.getX(), x.getY(), x.getZ());
        float fX = coi.x(float3, float3.getZ(), coi.a(float3, float3.getY(), float3.getX() * float3.getX()));
        Float4 y = mat4.getY();
        Float3 float4 = new Float3(y.getX(), y.getY(), y.getZ());
        float fX2 = coi.x(float4, float4.getZ(), coi.a(float4, float4.getY(), float4.getX() * float4.getX()));
        Float4 z = mat4.getZ();
        Float3 float5 = new Float3(z.getX(), z.getY(), z.getZ());
        Float3 float6 = new Float3(fX, fX2, coi.x(float5, float5.getZ(), coi.a(float5, float5.getY(), float5.getX() * float5.getX())));
        return scale(new Float3(1.0f / float6.getX(), 1.0f / float6.getY(), 1.0f / float6.getZ())).times(mat4);
    }

    public static final Bool4 notEqual(Mat4 mat4, Mat4 mat5, float f) {
        mat4.getClass();
        mat5.getClass();
        Float4 x = mat4.getX();
        Float4 x2 = mat5.getX();
        boolean z = false;
        boolean z2 = !(hza.n(x2, x.getX()) < f && hza.p(x2, x.getY()) < f && hza.r(x2, x.getZ()) < f && hza.b(x2, x.getW()) < f);
        Float4 y = mat4.getY();
        Float4 y2 = mat5.getY();
        boolean z3 = !(hza.n(y2, y.getX()) < f && hza.p(y2, y.getY()) < f && hza.r(y2, y.getZ()) < f && hza.b(y2, y.getW()) < f);
        Float4 z4 = mat4.getZ();
        Float4 z5 = mat5.getZ();
        boolean z6 = !(hza.n(z5, z4.getX()) < f && hza.p(z5, z4.getY()) < f && hza.r(z5, z4.getZ()) < f && hza.b(z5, z4.getW()) < f);
        Float4 w = mat4.getW();
        Float4 w2 = mat5.getW();
        if (hza.n(w2, w.getX()) < f && hza.p(w2, w.getY()) < f && hza.r(w2, w.getZ()) < f && hza.b(w2, w.getW()) < f) {
            z = true;
        }
        return new Bool4(z2, z3, z6, !z);
    }

    public static /* synthetic */ Bool4 notEqual$default(Mat4 mat4, Mat4 mat5, float f, int i, Object obj) {
        if ((i & 4) != 0) {
            f = 0.0f;
        }
        mat4.getClass();
        mat5.getClass();
        Float4 x = mat4.getX();
        Float4 x2 = mat5.getX();
        boolean z = false;
        boolean z2 = !(hza.n(x2, x.getX()) < f && hza.p(x2, x.getY()) < f && hza.r(x2, x.getZ()) < f && hza.b(x2, x.getW()) < f);
        Float4 y = mat4.getY();
        Float4 y2 = mat5.getY();
        boolean z3 = !(hza.n(y2, y.getX()) < f && hza.p(y2, y.getY()) < f && hza.r(y2, y.getZ()) < f && hza.b(y2, y.getW()) < f);
        Float4 z4 = mat4.getZ();
        Float4 z5 = mat5.getZ();
        boolean z6 = !(hza.n(z5, z4.getX()) < f && hza.p(z5, z4.getY()) < f && hza.r(z5, z4.getZ()) < f && hza.b(z5, z4.getW()) < f);
        Float4 w = mat4.getW();
        Float4 w2 = mat5.getW();
        if (hza.n(w2, w.getX()) < f && hza.p(w2, w.getY()) < f && hza.r(w2, w.getZ()) < f && hza.b(w2, w.getW()) < f) {
            z = true;
        }
        return new Bool4(z2, z3, z6, !z);
    }

    public static final Mat4 ortho(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = f2 - f;
        float f8 = f4 - f3;
        float f9 = f6 - f5;
        return new Mat4(new Float4(2.0f / f7, 0.0f, 0.0f, 0.0f, 14, null), new Float4(0.0f, 2.0f / f8, 0.0f, 0.0f, 13, null), new Float4(0.0f, 0.0f, (-2.0f) / f9, 0.0f, 11, null), new Float4((-(f2 + f)) / f7, (-(f4 + f3)) / f8, (-(f6 + f5)) / f9, 1.0f));
    }

    public static final Mat4 perspective(float f, float f2, float f3, float f4) {
        float fTan = 1.0f / ((float) Math.tan((f * 0.017453292f) * 0.5f));
        float f5 = f4 - f3;
        return new Mat4(new Float4(fTan / f2, 0.0f, 0.0f, 0.0f, 14, null), new Float4(0.0f, fTan, 0.0f, 0.0f, 13, null), new Float4(0.0f, 0.0f, (f4 + f3) / f5, 1.0f, 3, null), new Float4(0.0f, 0.0f, -(((f4 * 2.0f) * f3) / f5), 0.0f, 11, null));
    }

    public static final Quaternion quaternion(Mat4 mat4) {
        Quaternion quaternion;
        mat4.getClass();
        float z = mat4.getZ().getZ() + mat4.getY().getY() + mat4.getX().getX();
        if (z > 0.0f) {
            float fSqrt = ((float) Math.sqrt(z + 1.0f)) * 2.0f;
            quaternion = new Quaternion((mat4.getY().getZ() - mat4.getZ().getY()) / fSqrt, (mat4.getZ().getX() - mat4.getX().getZ()) / fSqrt, (mat4.getX().getY() - mat4.getY().getX()) / fSqrt, fSqrt * 0.25f);
        } else if (mat4.getX().getX() > mat4.getY().getY() && mat4.getX().getX() > mat4.getZ().getZ()) {
            float fSqrt2 = ((float) Math.sqrt(((mat4.getX().getX() + 1.0f) - mat4.getY().getY()) - mat4.getZ().getZ())) * 2.0f;
            quaternion = new Quaternion(0.25f * fSqrt2, (mat4.getX().getY() + mat4.getY().getX()) / fSqrt2, (mat4.getX().getZ() + mat4.getZ().getX()) / fSqrt2, (mat4.getY().getZ() - mat4.getZ().getY()) / fSqrt2);
        } else if (mat4.getY().getY() > mat4.getZ().getZ()) {
            float fSqrt3 = ((float) Math.sqrt(((mat4.getY().getY() + 1.0f) - mat4.getX().getX()) - mat4.getZ().getZ())) * 2.0f;
            quaternion = new Quaternion((mat4.getX().getY() + mat4.getY().getX()) / fSqrt3, 0.25f * fSqrt3, (mat4.getY().getZ() + mat4.getZ().getY()) / fSqrt3, (mat4.getZ().getX() - mat4.getX().getZ()) / fSqrt3);
        } else {
            float fSqrt4 = ((float) Math.sqrt(((mat4.getZ().getZ() + 1.0f) - mat4.getX().getX()) - mat4.getY().getY())) * 2.0f;
            quaternion = new Quaternion((mat4.getX().getZ() + mat4.getZ().getX()) / fSqrt4, (mat4.getY().getZ() + mat4.getZ().getY()) / fSqrt4, 0.25f * fSqrt4, (mat4.getX().getY() - mat4.getY().getX()) / fSqrt4);
        }
        return QuaternionKt.normalize(quaternion);
    }

    public static final Mat4 rotation(float f, float f2, float f3, RotationsOrder rotationsOrder) {
        rotationsOrder.getClass();
        double d = f;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        double d2 = f2;
        float fCos2 = (float) Math.cos(d2);
        float fSin2 = (float) Math.sin(d2);
        double d3 = f3;
        float fCos3 = (float) Math.cos(d3);
        float fSin3 = (float) Math.sin(d3);
        switch (WhenMappings.$EnumSwitchMapping$0[rotationsOrder.ordinal()]) {
            case 1:
                float f4 = fCos * fCos3;
                float f5 = fCos3 * fSin;
                return Mat4.INSTANCE.of(fCos2 * fCos3, -fSin2, fCos2 * fSin3, 0.0f, (f4 * fSin2) + (fSin * fSin3), fCos * fCos2, ((fCos * fSin2) * fSin3) - f5, 0.0f, (f5 * fSin2) - (fCos * fSin3), fCos2 * fSin, h18.a(fSin, fSin2, fSin3, f4), 0.0f, 0.0f, 0.0f, 0.0f, 1.0f);
            case 2:
                float f6 = -fCos2;
                float f7 = fCos3 * fSin;
                float f8 = fCos3 * fCos;
                return Mat4.INSTANCE.of(fCos2 * fCos3, f6 * fSin3, fSin2, 0.0f, (f7 * fSin2) + (fCos * fSin3), f8 - ((fSin * fSin2) * fSin3), f6 * fSin, 0.0f, (fSin * fSin3) - (f8 * fSin2), h18.a(fCos, fSin2, fSin3, f7), fCos * fCos2, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f);
            case 3:
                float f9 = fCos * fCos3;
                float f10 = fCos3 * fSin;
                return Mat4.INSTANCE.of(h18.a(fSin, fSin2, fSin3, f9), (f10 * fSin2) - (fCos * fSin3), fCos2 * fSin, 0.0f, fCos2 * fSin3, fCos3 * fCos2, -fSin2, 0.0f, ((fCos * fSin2) * fSin3) - f10, (fSin * fSin3) + (f9 * fSin2), fCos * fCos2, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f);
            case 4:
                float f11 = fCos * fCos3;
                float f12 = fCos3 * fSin;
                float f13 = fCos3 * fCos2;
                float f14 = -fCos2;
                return Mat4.INSTANCE.of(fCos * fCos2, (fSin * fSin3) - (f11 * fSin2), h18.a(fCos, fSin2, fSin3, f12), 0.0f, fSin2, f13, f14 * fSin3, 0.0f, f14 * fSin, (f12 * fSin2) + (fCos * fSin3), f11 - ((fSin * fSin2) * fSin3), 0.0f, 0.0f, 0.0f, 0.0f, 1.0f);
            case 5:
                float f15 = fCos3 * fSin;
                float f16 = fCos * fCos3;
                return Mat4.INSTANCE.of(fCos * fCos2, ((fCos * fSin2) * fSin3) - f15, (f16 * fSin2) + (fSin * fSin3), 0.0f, fCos2 * fSin, h18.a(fSin, fSin2, fSin3, f16), (f15 * fSin2) - (fCos * fSin3), 0.0f, -fSin2, fSin3 * fCos2, fCos2 * fCos3, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f);
            case 6:
                float f17 = fCos * fCos3;
                float f18 = -fCos2;
                float f19 = fCos3 * fSin;
                return Mat4.INSTANCE.of(f17 - ((fSin * fSin2) * fSin3), f18 * fSin, (f19 * fSin2) + (fCos * fSin3), 0.0f, h18.a(fCos, fSin2, fSin3, f19), fCos * fCos2, (fSin * fSin3) - (f17 * fSin2), 0.0f, f18 * fSin3, fSin2, fCos2 * fCos3, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f);
            default:
                k530.a();
                return null;
        }
    }

    public static /* synthetic */ Mat4 rotation$default(float f, float f2, float f3, RotationsOrder rotationsOrder, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            rotationsOrder = RotationsOrder.ZYX;
        }
        return rotation(f, f2, f3, rotationsOrder);
    }

    public static final Mat4 scale(Mat4 mat4) {
        mat4.getClass();
        Float4 x = mat4.getX();
        Float3 float3 = new Float3(x.getX(), x.getY(), x.getZ());
        float fSqrt = (float) Math.sqrt(coi.x(float3, float3.getZ(), coi.a(float3, float3.getY(), float3.getX() * float3.getX())));
        Float4 y = mat4.getY();
        Float3 float4 = new Float3(y.getX(), y.getY(), y.getZ());
        float fSqrt2 = (float) Math.sqrt(coi.x(float4, float4.getZ(), coi.a(float4, float4.getY(), float4.getX() * float4.getX())));
        Float4 z = mat4.getZ();
        Float3 float5 = new Float3(z.getX(), z.getY(), z.getZ());
        return scale(new Float3(fSqrt, fSqrt2, (float) Math.sqrt(coi.x(float5, float5.getZ(), coi.a(float5, float5.getY(), float5.getX() * float5.getX())))));
    }

    public static final Mat4 translation(Mat4 mat4) {
        mat4.getClass();
        Float4 w = mat4.getW();
        return translation(new Float3(w.getX(), w.getY(), w.getZ()));
    }

    public static final Mat4 transpose(Mat4 mat4) {
        mat4.getClass();
        return new Mat4(new Float4(mat4.getX().getX(), mat4.getY().getX(), mat4.getZ().getX(), mat4.getW().getX()), new Float4(mat4.getX().getY(), mat4.getY().getY(), mat4.getZ().getY(), mat4.getW().getY()), new Float4(mat4.getX().getZ(), mat4.getY().getZ(), mat4.getZ().getZ(), mat4.getW().getZ()), new Float4(mat4.getX().getW(), mat4.getY().getW(), mat4.getZ().getW(), mat4.getW().getW()));
    }

    public static /* synthetic */ Mat4 rotation$default(Float3 float3, RotationsOrder rotationsOrder, int i, Object obj) {
        if ((i & 2) != 0) {
            rotationsOrder = RotationsOrder.ZYX;
        }
        return rotation(float3, rotationsOrder);
    }

    public static final Mat4 translation(Float3 float3) {
        float3.getClass();
        return new Mat4((Float4) null, (Float4) null, (Float4) null, new Float4(float3, 1.0f), 7, (DefaultConstructorMarker) null);
    }

    public static final Mat3 transpose(Mat3 mat3) {
        mat3.getClass();
        return new Mat3(new Float3(mat3.getX().getX(), mat3.getY().getX(), mat3.getZ().getX()), new Float3(mat3.getX().getY(), mat3.getY().getY(), mat3.getZ().getY()), new Float3(mat3.getX().getZ(), mat3.getY().getZ(), mat3.getZ().getZ()));
    }

    public static final Mat2 transpose(Mat2 mat2) {
        mat2.getClass();
        return new Mat2(new Float2(mat2.getX().getX(), mat2.getY().getX()), new Float2(mat2.getX().getY(), mat2.getY().getY()));
    }

    public static final Mat4 scale(Float3 float3) {
        float3.getClass();
        return new Mat4(new Float4(float3.getX(), 0.0f, 0.0f, 0.0f, 14, null), new Float4(0.0f, float3.getY(), 0.0f, 0.0f, 13, null), new Float4(0.0f, 0.0f, float3.getZ(), 0.0f, 11, null), (Float4) null, 8, (DefaultConstructorMarker) null);
    }

    public static final Bool2 equal(Mat2 mat2, Mat2 mat3, float f) {
        mat2.getClass();
        mat3.getClass();
        Float2 x = mat2.getX();
        Float2 x2 = mat3.getX();
        boolean z = false;
        boolean z2 = Math.abs(x.getX() - x2.getX()) < f && Math.abs(x.getY() - x2.getY()) < f;
        Float2 y = mat2.getY();
        Float2 y2 = mat3.getY();
        if (Math.abs(y.getX() - y2.getX()) < f && Math.abs(y.getY() - y2.getY()) < f) {
            z = true;
        }
        return new Bool2(z2, z);
    }

    public static /* synthetic */ Bool2 equal$default(Mat2 mat2, Mat2 mat3, float f, int i, Object obj) {
        if ((i & 4) != 0) {
            f = 0.0f;
        }
        mat2.getClass();
        mat3.getClass();
        Float2 x = mat2.getX();
        Float2 x2 = mat3.getX();
        boolean z = false;
        boolean z2 = Math.abs(x.getX() - x2.getX()) < f && Math.abs(x.getY() - x2.getY()) < f;
        Float2 y = mat2.getY();
        Float2 y2 = mat3.getY();
        if (Math.abs(y.getX() - y2.getX()) < f && Math.abs(y.getY() - y2.getY()) < f) {
            z = true;
        }
        return new Bool2(z2, z);
    }

    public static final Bool2 notEqual(Mat2 mat2, Mat2 mat3, float f) {
        mat2.getClass();
        mat3.getClass();
        Float2 x = mat2.getX();
        Float2 x2 = mat3.getX();
        boolean z = false;
        boolean z2 = !(Math.abs(x.getX() - x2.getX()) < f && Math.abs(x.getY() - x2.getY()) < f);
        Float2 y = mat2.getY();
        Float2 y2 = mat3.getY();
        if (Math.abs(y.getX() - y2.getX()) < f && Math.abs(y.getY() - y2.getY()) < f) {
            z = true;
        }
        return new Bool2(z2, !z);
    }

    public static /* synthetic */ Bool2 notEqual$default(Mat2 mat2, Mat2 mat3, float f, int i, Object obj) {
        if ((i & 4) != 0) {
            f = 0.0f;
        }
        mat2.getClass();
        mat3.getClass();
        Float2 x = mat2.getX();
        Float2 x2 = mat3.getX();
        boolean z = false;
        boolean z2 = !(Math.abs(x.getX() - x2.getX()) < f && Math.abs(x.getY() - x2.getY()) < f);
        Float2 y = mat2.getY();
        Float2 y2 = mat3.getY();
        if (Math.abs(y.getX() - y2.getX()) < f && Math.abs(y.getY() - y2.getY()) < f) {
            z = true;
        }
        return new Bool2(z2, !z);
    }

    public static final Bool3 equal(Mat3 mat3, float f, float f2) {
        mat3.getClass();
        Float3 x = mat3.getX();
        boolean z = false;
        boolean z2 = hza.q(x, f) < f2 && hza.s(x, f) < f2 && hza.u(x, f) < f2;
        Float3 y = mat3.getY();
        boolean z3 = hza.q(y, f) < f2 && hza.s(y, f) < f2 && hza.u(y, f) < f2;
        Float3 z4 = mat3.getZ();
        if (hza.q(z4, f) < f2 && hza.s(z4, f) < f2 && hza.u(z4, f) < f2) {
            z = true;
        }
        return new Bool3(z2, z3, z);
    }

    public static /* synthetic */ Bool3 equal$default(Mat3 mat3, float f, float f2, int i, Object obj) {
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        mat3.getClass();
        Float3 x = mat3.getX();
        boolean z = false;
        boolean z2 = hza.q(x, f) < f2 && hza.s(x, f) < f2 && hza.u(x, f) < f2;
        Float3 y = mat3.getY();
        boolean z3 = hza.q(y, f) < f2 && hza.s(y, f) < f2 && hza.u(y, f) < f2;
        Float3 z4 = mat3.getZ();
        if (hza.q(z4, f) < f2 && hza.s(z4, f) < f2 && hza.u(z4, f) < f2) {
            z = true;
        }
        return new Bool3(z2, z3, z);
    }

    public static final Bool3 notEqual(Mat3 mat3, float f, float f2) {
        mat3.getClass();
        Float3 x = mat3.getX();
        boolean z = false;
        boolean z2 = !(hza.q(x, f) < f2 && hza.s(x, f) < f2 && hza.u(x, f) < f2);
        Float3 y = mat3.getY();
        boolean z3 = !(hza.q(y, f) < f2 && hza.s(y, f) < f2 && hza.u(y, f) < f2);
        Float3 z4 = mat3.getZ();
        if (hza.q(z4, f) < f2 && hza.s(z4, f) < f2 && hza.u(z4, f) < f2) {
            z = true;
        }
        return new Bool3(z2, z3, !z);
    }

    public static /* synthetic */ Bool3 notEqual$default(Mat3 mat3, float f, float f2, int i, Object obj) {
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        mat3.getClass();
        Float3 x = mat3.getX();
        boolean z = false;
        boolean z2 = !(hza.q(x, f) < f2 && hza.s(x, f) < f2 && hza.u(x, f) < f2);
        Float3 y = mat3.getY();
        boolean z3 = !(hza.q(y, f) < f2 && hza.s(y, f) < f2 && hza.u(y, f) < f2);
        Float3 z4 = mat3.getZ();
        if (hza.q(z4, f) < f2 && hza.s(z4, f) < f2 && hza.u(z4, f) < f2) {
            z = true;
        }
        return new Bool3(z2, z3, !z);
    }

    public static final Bool3 equal(Mat3 mat3, Mat3 mat4, float f) {
        mat3.getClass();
        mat4.getClass();
        Float3 x = mat3.getX();
        Float3 x2 = mat4.getX();
        boolean z = false;
        boolean z2 = hza.a(x2, x.getX()) < f && hza.m(x2, x.getY()) < f && hza.o(x2, x.getZ()) < f;
        Float3 y = mat3.getY();
        Float3 y2 = mat4.getY();
        boolean z3 = hza.a(y2, y.getX()) < f && hza.m(y2, y.getY()) < f && hza.o(y2, y.getZ()) < f;
        Float3 z4 = mat3.getZ();
        Float3 z5 = mat4.getZ();
        if (hza.a(z5, z4.getX()) < f && hza.m(z5, z4.getY()) < f && hza.o(z5, z4.getZ()) < f) {
            z = true;
        }
        return new Bool3(z2, z3, z);
    }

    public static /* synthetic */ Bool3 equal$default(Mat3 mat3, Mat3 mat4, float f, int i, Object obj) {
        if ((i & 4) != 0) {
            f = 0.0f;
        }
        mat3.getClass();
        mat4.getClass();
        Float3 x = mat3.getX();
        Float3 x2 = mat4.getX();
        boolean z = false;
        boolean z2 = hza.a(x2, x.getX()) < f && hza.m(x2, x.getY()) < f && hza.o(x2, x.getZ()) < f;
        Float3 y = mat3.getY();
        Float3 y2 = mat4.getY();
        boolean z3 = hza.a(y2, y.getX()) < f && hza.m(y2, y.getY()) < f && hza.o(y2, y.getZ()) < f;
        Float3 z4 = mat3.getZ();
        Float3 z5 = mat4.getZ();
        if (hza.a(z5, z4.getX()) < f && hza.m(z5, z4.getY()) < f && hza.o(z5, z4.getZ()) < f) {
            z = true;
        }
        return new Bool3(z2, z3, z);
    }

    public static final Bool3 notEqual(Mat3 mat3, Mat3 mat4, float f) {
        mat3.getClass();
        mat4.getClass();
        Float3 x = mat3.getX();
        Float3 x2 = mat4.getX();
        boolean z = false;
        boolean z2 = !(hza.a(x2, x.getX()) < f && hza.m(x2, x.getY()) < f && hza.o(x2, x.getZ()) < f);
        Float3 y = mat3.getY();
        Float3 y2 = mat4.getY();
        boolean z3 = !(hza.a(y2, y.getX()) < f && hza.m(y2, y.getY()) < f && hza.o(y2, y.getZ()) < f);
        Float3 z4 = mat3.getZ();
        Float3 z5 = mat4.getZ();
        if (hza.a(z5, z4.getX()) < f && hza.m(z5, z4.getY()) < f && hza.o(z5, z4.getZ()) < f) {
            z = true;
        }
        return new Bool3(z2, z3, !z);
    }

    public static /* synthetic */ Bool3 notEqual$default(Mat3 mat3, Mat3 mat4, float f, int i, Object obj) {
        if ((i & 4) != 0) {
            f = 0.0f;
        }
        mat3.getClass();
        mat4.getClass();
        Float3 x = mat3.getX();
        Float3 x2 = mat4.getX();
        boolean z = false;
        boolean z2 = !(hza.a(x2, x.getX()) < f && hza.m(x2, x.getY()) < f && hza.o(x2, x.getZ()) < f);
        Float3 y = mat3.getY();
        Float3 y2 = mat4.getY();
        boolean z3 = !(hza.a(y2, y.getX()) < f && hza.m(y2, y.getY()) < f && hza.o(y2, y.getZ()) < f);
        Float3 z4 = mat3.getZ();
        Float3 z5 = mat4.getZ();
        if (hza.a(z5, z4.getX()) < f && hza.m(z5, z4.getY()) < f && hza.o(z5, z4.getZ()) < f) {
            z = true;
        }
        return new Bool3(z2, z3, !z);
    }

    public static final Bool4 equal(Mat4 mat4, float f, float f2) {
        mat4.getClass();
        Float4 x = mat4.getX();
        boolean z = false;
        boolean z2 = hza.v(x, f) < f2 && hza.w(x, f) < f2 && hza.x(x, f) < f2 && hza.t(x, f) < f2;
        Float4 y = mat4.getY();
        boolean z3 = hza.v(y, f) < f2 && hza.w(y, f) < f2 && hza.x(y, f) < f2 && hza.t(y, f) < f2;
        Float4 z4 = mat4.getZ();
        boolean z5 = hza.v(z4, f) < f2 && hza.w(z4, f) < f2 && hza.x(z4, f) < f2 && hza.t(z4, f) < f2;
        Float4 w = mat4.getW();
        if (hza.v(w, f) < f2 && hza.w(w, f) < f2 && hza.x(w, f) < f2 && hza.t(w, f) < f2) {
            z = true;
        }
        return new Bool4(z2, z3, z5, z);
    }

    public static /* synthetic */ Bool4 equal$default(Mat4 mat4, float f, float f2, int i, Object obj) {
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        mat4.getClass();
        Float4 x = mat4.getX();
        boolean z = false;
        boolean z2 = hza.v(x, f) < f2 && hza.w(x, f) < f2 && hza.x(x, f) < f2 && hza.t(x, f) < f2;
        Float4 y = mat4.getY();
        boolean z3 = hza.v(y, f) < f2 && hza.w(y, f) < f2 && hza.x(y, f) < f2 && hza.t(y, f) < f2;
        Float4 z4 = mat4.getZ();
        boolean z5 = hza.v(z4, f) < f2 && hza.w(z4, f) < f2 && hza.x(z4, f) < f2 && hza.t(z4, f) < f2;
        Float4 w = mat4.getW();
        if (hza.v(w, f) < f2 && hza.w(w, f) < f2 && hza.x(w, f) < f2 && hza.t(w, f) < f2) {
            z = true;
        }
        return new Bool4(z2, z3, z5, z);
    }

    public static final Bool4 notEqual(Mat4 mat4, float f, float f2) {
        mat4.getClass();
        Float4 x = mat4.getX();
        boolean z = false;
        boolean z2 = !(hza.v(x, f) < f2 && hza.w(x, f) < f2 && hza.x(x, f) < f2 && hza.t(x, f) < f2);
        Float4 y = mat4.getY();
        boolean z3 = !(hza.v(y, f) < f2 && hza.w(y, f) < f2 && hza.x(y, f) < f2 && hza.t(y, f) < f2);
        Float4 z4 = mat4.getZ();
        boolean z5 = !(hza.v(z4, f) < f2 && hza.w(z4, f) < f2 && hza.x(z4, f) < f2 && hza.t(z4, f) < f2);
        Float4 w = mat4.getW();
        if (hza.v(w, f) < f2 && hza.w(w, f) < f2 && hza.x(w, f) < f2 && hza.t(w, f) < f2) {
            z = true;
        }
        return new Bool4(z2, z3, z5, !z);
    }

    public static /* synthetic */ Bool4 notEqual$default(Mat4 mat4, float f, float f2, int i, Object obj) {
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        mat4.getClass();
        Float4 x = mat4.getX();
        boolean z = false;
        boolean z2 = !(hza.v(x, f) < f2 && hza.w(x, f) < f2 && hza.x(x, f) < f2 && hza.t(x, f) < f2);
        Float4 y = mat4.getY();
        boolean z3 = !(hza.v(y, f) < f2 && hza.w(y, f) < f2 && hza.x(y, f) < f2 && hza.t(y, f) < f2);
        Float4 z4 = mat4.getZ();
        boolean z5 = !(hza.v(z4, f) < f2 && hza.w(z4, f) < f2 && hza.x(z4, f) < f2 && hza.t(z4, f) < f2);
        Float4 w = mat4.getW();
        if (hza.v(w, f) < f2 && hza.w(w, f) < f2 && hza.x(w, f) < f2 && hza.t(w, f) < f2) {
            z = true;
        }
        return new Bool4(z2, z3, z5, !z);
    }

    public static final Bool2 equal(Mat2 mat2, float f, float f2) {
        mat2.getClass();
        Float2 x = mat2.getX();
        boolean z = false;
        boolean z2 = Math.abs(x.getX() - f) < f2 && Math.abs(x.getY() - f) < f2;
        Float2 y = mat2.getY();
        if (Math.abs(y.getX() - f) < f2 && Math.abs(y.getY() - f) < f2) {
            z = true;
        }
        return new Bool2(z2, z);
    }

    public static /* synthetic */ Bool2 equal$default(Mat2 mat2, float f, float f2, int i, Object obj) {
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        mat2.getClass();
        Float2 x = mat2.getX();
        boolean z = false;
        boolean z2 = Math.abs(x.getX() - f) < f2 && Math.abs(x.getY() - f) < f2;
        Float2 y = mat2.getY();
        if (Math.abs(y.getX() - f) < f2 && Math.abs(y.getY() - f) < f2) {
            z = true;
        }
        return new Bool2(z2, z);
    }

    public static final Bool2 notEqual(Mat2 mat2, float f, float f2) {
        mat2.getClass();
        Float2 x = mat2.getX();
        boolean z = false;
        boolean z2 = !(Math.abs(x.getX() - f) < f2 && Math.abs(x.getY() - f) < f2);
        Float2 y = mat2.getY();
        if (Math.abs(y.getX() - f) < f2 && Math.abs(y.getY() - f) < f2) {
            z = true;
        }
        return new Bool2(z2, !z);
    }

    public static /* synthetic */ Bool2 notEqual$default(Mat2 mat2, float f, float f2, int i, Object obj) {
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        mat2.getClass();
        Float2 x = mat2.getX();
        boolean z = false;
        boolean z2 = !(Math.abs(x.getX() - f) < f2 && Math.abs(x.getY() - f) < f2);
        Float2 y = mat2.getY();
        if (Math.abs(y.getX() - f) < f2 && Math.abs(y.getY() - f) < f2) {
            z = true;
        }
        return new Bool2(z2, !z);
    }

    public static final Mat4 rotation(Mat4 mat4) {
        mat4.getClass();
        Float4 x = mat4.getX();
        Float3 float3Normalize = VectorKt.normalize(new Float3(x.getX(), x.getY(), x.getZ()));
        Float4 y = mat4.getY();
        Float3 float3Normalize2 = VectorKt.normalize(new Float3(y.getX(), y.getY(), y.getZ()));
        Float4 z = mat4.getZ();
        return new Mat4(float3Normalize, float3Normalize2, VectorKt.normalize(new Float3(z.getX(), z.getY(), z.getZ())), (Float3) null, 8, (DefaultConstructorMarker) null);
    }

    public static final Mat4 rotation(Float3 float3, float f) {
        float3.getClass();
        float x = float3.getX();
        float y = float3.getY();
        float z = float3.getZ();
        double d = f * 0.017453292f;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        float f2 = 1.0f - fCos;
        Mat4.Companion companion = Mat4.INSTANCE;
        float f3 = x * y * f2;
        float f4 = z * fSin;
        float f5 = x * z * f2;
        float f6 = y * fSin;
        float f7 = f3 + f4;
        float fA = h18.a(y, y, f2, fCos);
        float f8 = y * z * f2;
        float f9 = x * fSin;
        return companion.of(h18.a(x, x, f2, fCos), f3 - f4, f5 + f6, 0.0f, f7, fA, f8 - f9, 0.0f, f5 - f6, f8 + f9, h18.a(z, z, f2, fCos), 0.0f, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    public static final Mat4 rotation(Quaternion quaternion) {
        quaternion.getClass();
        Quaternion quaternionNormalize = QuaternionKt.normalize(quaternion);
        return new Mat4(new Float4(1.0f - (((quaternionNormalize.getZ() * quaternionNormalize.getZ()) + (quaternionNormalize.getY() * quaternionNormalize.getY())) * 2.0f), ((quaternionNormalize.getW() * quaternionNormalize.getZ()) + (quaternionNormalize.getY() * quaternionNormalize.getX())) * 2.0f, ((quaternionNormalize.getZ() * quaternionNormalize.getX()) - (quaternionNormalize.getW() * quaternionNormalize.getY())) * 2.0f, 0.0f, 8, null), new Float4(((quaternionNormalize.getY() * quaternionNormalize.getX()) - (quaternionNormalize.getW() * quaternionNormalize.getZ())) * 2.0f, 1.0f - (((quaternionNormalize.getZ() * quaternionNormalize.getZ()) + (quaternionNormalize.getX() * quaternionNormalize.getX())) * 2.0f), ((quaternionNormalize.getW() * quaternionNormalize.getX()) + (quaternionNormalize.getZ() * quaternionNormalize.getY())) * 2.0f, 0.0f, 8, null), new Float4(((quaternionNormalize.getW() * quaternionNormalize.getY()) + (quaternionNormalize.getZ() * quaternionNormalize.getX())) * 2.0f, ((quaternionNormalize.getZ() * quaternionNormalize.getY()) - (quaternionNormalize.getW() * quaternionNormalize.getX())) * 2.0f, 1.0f - (((quaternionNormalize.getY() * quaternionNormalize.getY()) + (quaternionNormalize.getX() * quaternionNormalize.getX())) * 2.0f), 0.0f, 8, null), (Float4) null, 8, (DefaultConstructorMarker) null);
    }

    public static final Mat4 rotation(Float3 float3, RotationsOrder rotationsOrder) {
        float3.getClass();
        rotationsOrder.getClass();
        Float3 float3Copy$default = Float3.copy$default(float3, 0.0f, 0.0f, 0.0f, 7, null);
        float3Copy$default.setX(float3Copy$default.getX() * 0.017453292f);
        float3Copy$default.setY(float3Copy$default.getY() * 0.017453292f);
        float3Copy$default.setZ(float3Copy$default.getZ() * 0.017453292f);
        return rotation(float3Copy$default.get(rotationsOrder.getYaw()), float3Copy$default.get(rotationsOrder.getPitch()), float3Copy$default.get(rotationsOrder.getRoll()), rotationsOrder);
    }

    public static final Mat3 inverse(Mat3 mat3) {
        mat3.getClass();
        float x = mat3.getX().getX();
        float y = mat3.getX().getY();
        float z = mat3.getX().getZ();
        float x2 = mat3.getY().getX();
        float y2 = mat3.getY().getY();
        float z2 = mat3.getY().getZ();
        float x3 = mat3.getZ().getX();
        float y3 = mat3.getZ().getY();
        float z3 = mat3.getZ().getZ();
        float f = (y2 * z3) - (z2 * y3);
        float f2 = (z2 * x3) - (x2 * z3);
        float f3 = (x2 * y3) - (y2 * x3);
        float f4 = (z * f3) + (y * f2) + (x * f);
        return Mat3.INSTANCE.of(f / f4, f2 / f4, f3 / f4, rr4.a(y, z3, z * y3, f4), rr4.a(z, x3, z3 * x, f4), rr4.a(x, y3, x3 * y, f4), rr4.a(z, y2, y * z2, f4), rr4.a(x, z2, z * x2, f4), rr4.a(y, x2, x * y2, f4));
    }
}
