package com.google.android.filament.utils;

import defpackage.coi;
import defpackage.hza;
import defpackage.k530;
import defpackage.ndx;
import defpackage.rr4;
import io.ktor.sse.ServerSentEventKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u0000 U2\u00020\u0001:\u0001UB/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB+\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u0007\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0010J\u0011\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u000202H\u0086\u0002J\u0019\u00100\u001a\u0002032\u0006\u00101\u001a\u0002022\u0006\u00104\u001a\u000202H\u0086\u0002J\u0011\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u000205H\u0086\u0002J\u0019\u00100\u001a\u0002032\u0006\u00101\u001a\u0002052\u0006\u00104\u001a\u000202H\u0086\u0002J\u0019\u00106\u001a\u0002032\u0006\u00104\u001a\u0002022\u0006\u00101\u001a\u000202H\u0086\u0002J!\u00106\u001a\u0002072\u0006\u00104\u001a\u0002022\u0006\u00101\u001a\u0002022\u0006\u00108\u001a\u000203H\u0086\u0002J\u0019\u00109\u001a\u0002072\u0006\u00101\u001a\u0002022\u0006\u00108\u001a\u00020\u0003H\u0086\u0002J!\u00109\u001a\u0002072\u0006\u00101\u001a\u0002022\u0006\u00104\u001a\u0002022\u0006\u00108\u001a\u000203H\u0086\u0002J\t\u0010:\u001a\u00020\u0000H\u0086\u0002J\t\u0010;\u001a\u00020\u0000H\u0086\u0002J\t\u0010<\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010=\u001a\u00020\u00002\u0006\u00108\u001a\u000203H\u0086\u0002J\u0011\u0010>\u001a\u00020\u00002\u0006\u00108\u001a\u000203H\u0086\u0002J\u0011\u0010?\u001a\u00020\u00002\u0006\u00108\u001a\u000203H\u0086\u0002J\u0011\u0010@\u001a\u00020\u00002\u0006\u00108\u001a\u000203H\u0086\u0002J\u001b\u0010A\u001a\u00020\u00002\u0006\u00108\u001a\u0002032\b\b\u0002\u0010B\u001a\u000203H\u0086\bJ\u001b\u0010C\u001a\u00020D2\u0006\u00108\u001a\u0002032\b\b\u0002\u0010B\u001a\u000203H\u0086\bJ\u0011\u0010?\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\u0002J\u001b\u0010A\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010B\u001a\u000203H\u0086\bJ\u001b\u0010C\u001a\u00020D2\u0006\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010B\u001a\u000203H\u0086\bJ\u0011\u0010?\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u0003H\u0086\u0002J\u0010\u0010E\u001a\u00020\n2\b\b\u0002\u0010F\u001a\u00020GJ\u0006\u0010H\u001a\u00020IJ\u0006\u0010J\u001a\u00020KJ\b\u0010L\u001a\u00020MH\u0016J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J1\u0010R\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010C\u001a\u00020D2\b\u0010S\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010T\u001a\u000202HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R&\u0010\t\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR&\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR&\u0010\f\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR&\u0010\r\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\u0012\u0010&\u001a\u00020\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b'\u0010\u001dR\u0012\u0010(\u001a\u00020\n8Æ\u0002¢\u0006\u0006\u001a\u0004\b)\u0010\u001dR\u0011\u0010*\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b+\u0010\u001dR\u0012\u0010,\u001a\u00020-8Æ\u0002¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u0006V"}, d2 = {"Lcom/google/android/filament/utils/Mat4;", "", "x", "Lcom/google/android/filament/utils/Float4;", "y", "z", "w", "<init>", "(Lcom/google/android/filament/utils/Float4;Lcom/google/android/filament/utils/Float4;Lcom/google/android/filament/utils/Float4;Lcom/google/android/filament/utils/Float4;)V", "right", "Lcom/google/android/filament/utils/Float3;", "up", "forward", "position", "(Lcom/google/android/filament/utils/Float3;Lcom/google/android/filament/utils/Float3;Lcom/google/android/filament/utils/Float3;Lcom/google/android/filament/utils/Float3;)V", "m", "(Lcom/google/android/filament/utils/Mat4;)V", "getX", "()Lcom/google/android/filament/utils/Float4;", "setX", "(Lcom/google/android/filament/utils/Float4;)V", "getY", "setY", "getZ", "setZ", "getW", "setW", "value", "getRight", "()Lcom/google/android/filament/utils/Float3;", "setRight", "(Lcom/google/android/filament/utils/Float3;)V", "getUp", "setUp", "getForward", "setForward", "getPosition", "setPosition", "scale", "getScale", "translation", "getTranslation", "rotation", "getRotation", "upperLeft", "Lcom/google/android/filament/utils/Mat3;", "getUpperLeft", "()Lcom/google/android/filament/utils/Mat3;", "get", "column", "", "", "row", "Lcom/google/android/filament/utils/MatrixColumn;", "invoke", "", "v", "set", "unaryMinus", "inc", "dec", "plus", "minus", "times", "div", "compareTo", "delta", "equals", "", "toEulerAngles", "order", "Lcom/google/android/filament/utils/RotationsOrder;", "toQuaternion", "Lcom/google/android/filament/utils/Quaternion;", "toFloatArray", "", "toString", "", "component1", "component2", "component3", "component4", "copy", "other", "hashCode", "Companion", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Mat4 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Float4 w;
    private Float4 x;
    private Float4 y;
    private Float4 z;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MatrixColumn.values().length];
            try {
                iArr[MatrixColumn.X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MatrixColumn.Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MatrixColumn.Z.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MatrixColumn.W.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ Mat4(Float4 float4, Float4 float5, Float4 float6, Float4 float7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Float4(1.0f, 0.0f, 0.0f, 0.0f, 14, null) : float4, (i & 2) != 0 ? new Float4(0.0f, 1.0f, 0.0f, 0.0f, 13, null) : float5, (i & 4) != 0 ? new Float4(0.0f, 0.0f, 1.0f, 0.0f, 11, null) : float6, (i & 8) != 0 ? new Float4(0.0f, 0.0f, 0.0f, 1.0f, 7, null) : float7);
    }

    public static /* synthetic */ Mat4 compareTo$default(Mat4 mat4, Mat4 mat5, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        mat5.getClass();
        Float4 x = mat4.getX();
        Float4 x2 = mat5.getX();
        float x3 = x.getX();
        float x4 = x2.getX();
        float fCompare = Math.abs(x3 - x4) < f ? 0.0f : Float.compare(x3, x4);
        float y = x.getY();
        float y2 = x2.getY();
        float fCompare2 = Math.abs(y - y2) < f ? 0.0f : Float.compare(y, y2);
        float z = x.getZ();
        float z2 = x2.getZ();
        float fCompare3 = Math.abs(z - z2) < f ? 0.0f : Float.compare(z, z2);
        float w = x.getW();
        float w2 = x2.getW();
        Float4 float4 = new Float4(fCompare, fCompare2, fCompare3, Math.abs(w - w2) < f ? 0.0f : Float.compare(w, w2));
        Float4 y3 = mat4.getY();
        Float4 y4 = mat5.getY();
        float x5 = y3.getX();
        float x6 = y4.getX();
        float fCompare4 = Math.abs(x5 - x6) < f ? 0.0f : Float.compare(x5, x6);
        float y5 = y3.getY();
        float y6 = y4.getY();
        float fCompare5 = Math.abs(y5 - y6) < f ? 0.0f : Float.compare(y5, y6);
        float z3 = y3.getZ();
        float z4 = y4.getZ();
        float fCompare6 = Math.abs(z3 - z4) < f ? 0.0f : Float.compare(z3, z4);
        float w3 = y3.getW();
        float w4 = y4.getW();
        Float4 float5 = new Float4(fCompare4, fCompare5, fCompare6, Math.abs(w3 - w4) < f ? 0.0f : Float.compare(w3, w4));
        Float4 z5 = mat4.getZ();
        Float4 z6 = mat5.getZ();
        float x7 = z5.getX();
        float x8 = z6.getX();
        float fCompare7 = Math.abs(x7 - x8) < f ? 0.0f : Float.compare(x7, x8);
        float y7 = z5.getY();
        float y8 = z6.getY();
        float fCompare8 = Math.abs(y7 - y8) < f ? 0.0f : Float.compare(y7, y8);
        float z7 = z5.getZ();
        float z8 = z6.getZ();
        float fCompare9 = Math.abs(z7 - z8) < f ? 0.0f : Float.compare(z7, z8);
        float w5 = z5.getW();
        float w6 = z6.getW();
        Float4 float6 = new Float4(fCompare7, fCompare8, fCompare9, Math.abs(w5 - w6) < f ? 0.0f : Float.compare(w5, w6));
        Float4 w7 = mat4.getW();
        Float4 w8 = mat5.getW();
        float x9 = w7.getX();
        float x10 = w8.getX();
        float fCompare10 = Math.abs(x9 - x10) < f ? 0.0f : Float.compare(x9, x10);
        float y9 = w7.getY();
        float y10 = w8.getY();
        float fCompare11 = Math.abs(y9 - y10) < f ? 0.0f : Float.compare(y9, y10);
        float z9 = w7.getZ();
        float z10 = w8.getZ();
        float fCompare12 = Math.abs(z9 - z10) < f ? 0.0f : Float.compare(z9, z10);
        float w9 = w7.getW();
        float w10 = w8.getW();
        return new Mat4(float4, float5, float6, new Float4(fCompare10, fCompare11, fCompare12, Math.abs(w9 - w10) >= f ? Float.compare(w9, w10) : 0.0f));
    }

    public static /* synthetic */ Mat4 copy$default(Mat4 mat4, Float4 float4, Float4 float5, Float4 float6, Float4 float7, int i, Object obj) {
        if ((i & 1) != 0) {
            float4 = mat4.x;
        }
        if ((i & 2) != 0) {
            float5 = mat4.y;
        }
        if ((i & 4) != 0) {
            float6 = mat4.z;
        }
        if ((i & 8) != 0) {
            float7 = mat4.w;
        }
        return mat4.copy(float4, float5, float6, float7);
    }

    public static /* synthetic */ boolean equals$default(Mat4 mat4, Mat4 mat5, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        mat5.getClass();
        Float4 x = mat4.getX();
        Float4 x2 = mat5.getX();
        if (hza.n(x2, x.getX()) >= f || hza.p(x2, x.getY()) >= f || hza.r(x2, x.getZ()) >= f || hza.b(x2, x.getW()) >= f) {
            return false;
        }
        Float4 y = mat4.getY();
        Float4 y2 = mat5.getY();
        if (hza.n(y2, y.getX()) >= f || hza.p(y2, y.getY()) >= f || hza.r(y2, y.getZ()) >= f || hza.b(y2, y.getW()) >= f) {
            return false;
        }
        Float4 z = mat4.getZ();
        Float4 z2 = mat5.getZ();
        if (hza.n(z2, z.getX()) >= f || hza.p(z2, z.getY()) >= f || hza.r(z2, z.getZ()) >= f || hza.b(z2, z.getW()) >= f) {
            return false;
        }
        Float4 w = mat4.getW();
        Float4 w2 = mat5.getW();
        return hza.n(w2, w.getX()) < f && hza.p(w2, w.getY()) < f && hza.r(w2, w.getZ()) < f && hza.b(w2, w.getW()) < f;
    }

    public static /* synthetic */ Float3 toEulerAngles$default(Mat4 mat4, RotationsOrder rotationsOrder, int i, Object obj) {
        if ((i & 1) != 0) {
            rotationsOrder = RotationsOrder.ZYX;
        }
        return mat4.toEulerAngles(rotationsOrder);
    }

    public final Mat4 compareTo(Mat4 m, float delta) {
        m.getClass();
        Float4 x = getX();
        Float4 x2 = m.getX();
        float x3 = x.getX();
        float x4 = x2.getX();
        float fCompare = Math.abs(x3 - x4) < delta ? 0.0f : Float.compare(x3, x4);
        float y = x.getY();
        float y2 = x2.getY();
        float fCompare2 = Math.abs(y - y2) < delta ? 0.0f : Float.compare(y, y2);
        float z = x.getZ();
        float z2 = x2.getZ();
        float fCompare3 = Math.abs(z - z2) < delta ? 0.0f : Float.compare(z, z2);
        float w = x.getW();
        float w2 = x2.getW();
        Float4 float4 = new Float4(fCompare, fCompare2, fCompare3, Math.abs(w - w2) < delta ? 0.0f : Float.compare(w, w2));
        Float4 y3 = getY();
        Float4 y4 = m.getY();
        float x5 = y3.getX();
        float x6 = y4.getX();
        float fCompare4 = Math.abs(x5 - x6) < delta ? 0.0f : Float.compare(x5, x6);
        float y5 = y3.getY();
        float y6 = y4.getY();
        float fCompare5 = Math.abs(y5 - y6) < delta ? 0.0f : Float.compare(y5, y6);
        float z3 = y3.getZ();
        float z4 = y4.getZ();
        float fCompare6 = Math.abs(z3 - z4) < delta ? 0.0f : Float.compare(z3, z4);
        float w3 = y3.getW();
        float w4 = y4.getW();
        Float4 float5 = new Float4(fCompare4, fCompare5, fCompare6, Math.abs(w3 - w4) < delta ? 0.0f : Float.compare(w3, w4));
        Float4 z5 = getZ();
        Float4 z6 = m.getZ();
        float x7 = z5.getX();
        float x8 = z6.getX();
        float fCompare7 = Math.abs(x7 - x8) < delta ? 0.0f : Float.compare(x7, x8);
        float y7 = z5.getY();
        float y8 = z6.getY();
        float fCompare8 = Math.abs(y7 - y8) < delta ? 0.0f : Float.compare(y7, y8);
        float z7 = z5.getZ();
        float z8 = z6.getZ();
        float fCompare9 = Math.abs(z7 - z8) < delta ? 0.0f : Float.compare(z7, z8);
        float w5 = z5.getW();
        float w6 = z6.getW();
        Float4 float6 = new Float4(fCompare7, fCompare8, fCompare9, Math.abs(w5 - w6) < delta ? 0.0f : Float.compare(w5, w6));
        Float4 w7 = getW();
        Float4 w8 = m.getW();
        float x9 = w7.getX();
        float x10 = w8.getX();
        float fCompare10 = Math.abs(x9 - x10) < delta ? 0.0f : Float.compare(x9, x10);
        float y9 = w7.getY();
        float y10 = w8.getY();
        float fCompare11 = Math.abs(y9 - y10) < delta ? 0.0f : Float.compare(y9, y10);
        float z9 = w7.getZ();
        float z10 = w8.getZ();
        float fCompare12 = Math.abs(z9 - z10) < delta ? 0.0f : Float.compare(z9, z10);
        float w9 = w7.getW();
        float w10 = w8.getW();
        return new Mat4(float4, float5, float6, new Float4(fCompare10, fCompare11, fCompare12, Math.abs(w9 - w10) >= delta ? Float.compare(w9, w10) : 0.0f));
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float4 getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float4 getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float4 getZ() {
        return this.z;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float4 getW() {
        return this.w;
    }

    public final Mat4 copy(Float4 x, Float4 y, Float4 z, Float4 w) {
        x.getClass();
        y.getClass();
        z.getClass();
        w.getClass();
        return new Mat4(x, y, z, w);
    }

    public final Mat4 dec() {
        Float4 float4 = this.x;
        this.x = float4.dec();
        Float4 float5 = this.y;
        this.y = float5.dec();
        Float4 float6 = this.z;
        this.z = float6.dec();
        Float4 float7 = this.w;
        this.w = float7.dec();
        return new Mat4(float4, float5, float6, float7);
    }

    public final Mat4 div(float v) {
        Float4 float4 = this.x;
        Float4 float5 = new Float4(float4.getX() / v, float4.getY() / v, float4.getZ() / v, float4.getW() / v);
        Float4 float6 = this.y;
        Float4 float7 = new Float4(float6.getX() / v, float6.getY() / v, float6.getZ() / v, float6.getW() / v);
        Float4 float8 = this.z;
        Float4 float9 = new Float4(float8.getX() / v, float8.getY() / v, float8.getZ() / v, float8.getW() / v);
        Float4 float10 = this.w;
        return new Mat4(float5, float7, float9, new Float4(float10.getX() / v, float10.getY() / v, float10.getZ() / v, float10.getW() / v));
    }

    public final boolean equals(Mat4 m, float delta) {
        m.getClass();
        Float4 x = getX();
        Float4 x2 = m.getX();
        if (hza.n(x2, x.getX()) >= delta || hza.p(x2, x.getY()) >= delta || hza.r(x2, x.getZ()) >= delta || hza.b(x2, x.getW()) >= delta) {
            return false;
        }
        Float4 y = getY();
        Float4 y2 = m.getY();
        if (hza.n(y2, y.getX()) >= delta || hza.p(y2, y.getY()) >= delta || hza.r(y2, y.getZ()) >= delta || hza.b(y2, y.getW()) >= delta) {
            return false;
        }
        Float4 z = getZ();
        Float4 z2 = m.getZ();
        if (hza.n(z2, z.getX()) >= delta || hza.p(z2, z.getY()) >= delta || hza.r(z2, z.getZ()) >= delta || hza.b(z2, z.getW()) >= delta) {
            return false;
        }
        Float4 w = getW();
        Float4 w2 = m.getW();
        return hza.n(w2, w.getX()) < delta && hza.p(w2, w.getY()) < delta && hza.r(w2, w.getZ()) < delta && hza.b(w2, w.getW()) < delta;
    }

    public final Float4 get(MatrixColumn column) {
        column.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[column.ordinal()];
        if (i == 1) {
            return this.x;
        }
        if (i == 2) {
            return this.y;
        }
        if (i == 3) {
            return this.z;
        }
        if (i == 4) {
            return this.w;
        }
        k530.a();
        return null;
    }

    public final Float3 getForward() {
        Float4 z = getZ();
        return new Float3(z.getX(), z.getY(), z.getZ());
    }

    public final Float3 getPosition() {
        Float4 w = getW();
        return new Float3(w.getX(), w.getY(), w.getZ());
    }

    public final Float3 getRight() {
        Float4 x = getX();
        return new Float3(x.getX(), x.getY(), x.getZ());
    }

    public final Float3 getRotation() {
        Float4 x = getX();
        Float3 float3Normalize = VectorKt.normalize(new Float3(x.getX(), x.getY(), x.getZ()));
        Float4 y = getY();
        Float3 float3Normalize2 = VectorKt.normalize(new Float3(y.getX(), y.getY(), y.getZ()));
        Float4 z = getZ();
        Float3 float3Normalize3 = VectorKt.normalize(new Float3(z.getX(), z.getY(), z.getZ()));
        if (float3Normalize3.getY() <= -1.0f) {
            return new Float3(-90.0f, 0.0f, ((float) Math.atan2(float3Normalize.getZ(), float3Normalize2.getZ())) * 57.295776f);
        }
        return float3Normalize3.getY() >= 1.0f ? new Float3(90.0f, 0.0f, ((float) Math.atan2(-float3Normalize.getZ(), -float3Normalize2.getZ())) * 57.295776f) : new Float3((-((float) Math.asin(float3Normalize3.getY()))) * 57.295776f, (-((float) Math.atan2(float3Normalize3.getX(), float3Normalize3.getZ()))) * 57.295776f, ((float) Math.atan2(float3Normalize.getY(), float3Normalize2.getY())) * 57.295776f);
    }

    public final Float3 getScale() {
        Float4 x = getX();
        Float3 float3 = new Float3(x.getX(), x.getY(), x.getZ());
        float fSqrt = (float) Math.sqrt(coi.x(float3, float3.getZ(), coi.a(float3, float3.getY(), float3.getX() * float3.getX())));
        Float4 y = getY();
        Float3 float4 = new Float3(y.getX(), y.getY(), y.getZ());
        float fSqrt2 = (float) Math.sqrt(coi.x(float4, float4.getZ(), coi.a(float4, float4.getY(), float4.getX() * float4.getX())));
        Float4 z = getZ();
        Float3 float5 = new Float3(z.getX(), z.getY(), z.getZ());
        return new Float3(fSqrt, fSqrt2, (float) Math.sqrt(coi.x(float5, float5.getZ(), coi.a(float5, float5.getY(), float5.getX() * float5.getX()))));
    }

    public final Float3 getTranslation() {
        Float4 w = getW();
        return new Float3(w.getX(), w.getY(), w.getZ());
    }

    public final Float3 getUp() {
        Float4 y = getY();
        return new Float3(y.getX(), y.getY(), y.getZ());
    }

    public final Mat3 getUpperLeft() {
        Float4 x = getX();
        Float3 float3 = new Float3(x.getX(), x.getY(), x.getZ());
        Float4 y = getY();
        Float3 float4 = new Float3(y.getX(), y.getY(), y.getZ());
        Float4 z = getZ();
        return new Mat3(float3, float4, new Float3(z.getX(), z.getY(), z.getZ()));
    }

    public final Float4 getW() {
        return this.w;
    }

    public final Float4 getX() {
        return this.x;
    }

    public final Float4 getY() {
        return this.y;
    }

    public final Float4 getZ() {
        return this.z;
    }

    public int hashCode() {
        return this.w.hashCode() + ((this.z.hashCode() + ((this.y.hashCode() + (this.x.hashCode() * 31)) * 31)) * 31);
    }

    public final Mat4 inc() {
        Float4 float4 = this.x;
        this.x = float4.inc();
        Float4 float5 = this.y;
        this.y = float5.inc();
        Float4 float6 = this.z;
        this.z = float6.inc();
        Float4 float7 = this.w;
        this.w = float7.inc();
        return new Mat4(float4, float5, float6, float7);
    }

    public final float invoke(int row, int column) {
        return get(column - 1).get(row - 1);
    }

    public final Mat4 minus(float v) {
        Float4 float4 = this.x;
        Float4 float5 = new Float4(float4.getX() - v, float4.getY() - v, float4.getZ() - v, float4.getW() - v);
        Float4 float6 = this.y;
        Float4 float7 = new Float4(float6.getX() - v, float6.getY() - v, float6.getZ() - v, float6.getW() - v);
        Float4 float8 = this.z;
        Float4 float9 = new Float4(float8.getX() - v, float8.getY() - v, float8.getZ() - v, float8.getW() - v);
        Float4 float10 = this.w;
        return new Mat4(float5, float7, float9, new Float4(float10.getX() - v, float10.getY() - v, float10.getZ() - v, float10.getW() - v));
    }

    public final Mat4 plus(float v) {
        Float4 float4 = this.x;
        Float4 float5 = new Float4(float4.getX() + v, float4.getY() + v, float4.getZ() + v, float4.getW() + v);
        Float4 float6 = this.y;
        Float4 float7 = new Float4(float6.getX() + v, float6.getY() + v, float6.getZ() + v, float6.getW() + v);
        Float4 float8 = this.z;
        Float4 float9 = new Float4(float8.getX() + v, float8.getY() + v, float8.getZ() + v, float8.getW() + v);
        Float4 float10 = this.w;
        return new Mat4(float5, float7, float9, new Float4(float10.getX() + v, float10.getY() + v, float10.getZ() + v, float10.getW() + v));
    }

    public final void set(int column, Float4 v) {
        v.getClass();
        Float4 float4 = get(column);
        float4.setX(v.getX());
        float4.setY(v.getY());
        float4.setZ(v.getZ());
        float4.setW(v.getW());
    }

    public final void setForward(Float3 float3) {
        float3.getClass();
        Float4 z = getZ();
        z.setX(float3.getX());
        z.setY(float3.getY());
        z.setZ(float3.getZ());
    }

    public final void setPosition(Float3 float3) {
        float3.getClass();
        Float4 w = getW();
        w.setX(float3.getX());
        w.setY(float3.getY());
        w.setZ(float3.getZ());
    }

    public final void setRight(Float3 float3) {
        float3.getClass();
        Float4 x = getX();
        x.setX(float3.getX());
        x.setY(float3.getY());
        x.setZ(float3.getZ());
    }

    public final void setUp(Float3 float3) {
        float3.getClass();
        Float4 y = getY();
        y.setX(float3.getX());
        y.setY(float3.getY());
        y.setZ(float3.getZ());
    }

    public final void setW(Float4 float4) {
        float4.getClass();
        this.w = float4;
    }

    public final void setX(Float4 float4) {
        float4.getClass();
        this.x = float4;
    }

    public final void setY(Float4 float4) {
        float4.getClass();
        this.y = float4;
    }

    public final void setZ(Float4 float4) {
        float4.getClass();
        this.z = float4;
    }

    public final Mat4 times(Mat4 m) {
        m.getClass();
        float x = m.x.getX() * this.x.getX();
        float fY = coi.y(m.x, this.y.getX(), x);
        float fA = coi.A(m.x, this.z.getX(), fY);
        float fB = coi.b(m.x, this.w.getX(), fA);
        float x2 = m.x.getX() * this.x.getY();
        float fY2 = coi.y(m.x, this.y.getY(), x2);
        float fA2 = coi.A(m.x, this.z.getY(), fY2);
        float fB2 = coi.b(m.x, this.w.getY(), fA2);
        float x3 = m.x.getX() * this.x.getZ();
        float fY3 = coi.y(m.x, this.y.getZ(), x3);
        float fA3 = coi.A(m.x, this.z.getZ(), fY3);
        float fB3 = coi.b(m.x, this.w.getZ(), fA3);
        float x4 = m.x.getX() * this.x.getW();
        float fY4 = coi.y(m.x, this.y.getW(), x4);
        float fA4 = coi.A(m.x, this.z.getW(), fY4);
        Float4 float4 = new Float4(fB, fB2, fB3, coi.b(m.x, this.w.getW(), fA4));
        float x5 = m.y.getX() * this.x.getX();
        float fY5 = coi.y(m.y, this.y.getX(), x5);
        float fA5 = coi.A(m.y, this.z.getX(), fY5);
        float fB4 = coi.b(m.y, this.w.getX(), fA5);
        float x6 = m.y.getX() * this.x.getY();
        float fY6 = coi.y(m.y, this.y.getY(), x6);
        float fA6 = coi.A(m.y, this.z.getY(), fY6);
        float fB5 = coi.b(m.y, this.w.getY(), fA6);
        float x7 = m.y.getX() * this.x.getZ();
        float fY7 = coi.y(m.y, this.y.getZ(), x7);
        float fA7 = coi.A(m.y, this.z.getZ(), fY7);
        float fB6 = coi.b(m.y, this.w.getZ(), fA7);
        float x8 = m.y.getX() * this.x.getW();
        float fY8 = coi.y(m.y, this.y.getW(), x8);
        float fA8 = coi.A(m.y, this.z.getW(), fY8);
        Float4 float5 = new Float4(fB4, fB5, fB6, coi.b(m.y, this.w.getW(), fA8));
        float x9 = m.z.getX() * this.x.getX();
        float fY9 = coi.y(m.z, this.y.getX(), x9);
        float fA9 = coi.A(m.z, this.z.getX(), fY9);
        float fB7 = coi.b(m.z, this.w.getX(), fA9);
        float x10 = m.z.getX() * this.x.getY();
        float fY10 = coi.y(m.z, this.y.getY(), x10);
        float fA10 = coi.A(m.z, this.z.getY(), fY10);
        float fB8 = coi.b(m.z, this.w.getY(), fA10);
        float x11 = m.z.getX() * this.x.getZ();
        float fY11 = coi.y(m.z, this.y.getZ(), x11);
        float fA11 = coi.A(m.z, this.z.getZ(), fY11);
        float fB9 = coi.b(m.z, this.w.getZ(), fA11);
        float x12 = m.z.getX() * this.x.getW();
        float fY12 = coi.y(m.z, this.y.getW(), x12);
        float fA12 = coi.A(m.z, this.z.getW(), fY12);
        Float4 float6 = new Float4(fB7, fB8, fB9, coi.b(m.z, this.w.getW(), fA12));
        float x13 = m.w.getX() * this.x.getX();
        float fY13 = coi.y(m.w, this.y.getX(), x13);
        float fA13 = coi.A(m.w, this.z.getX(), fY13);
        float fB10 = coi.b(m.w, this.w.getX(), fA13);
        float x14 = m.w.getX() * this.x.getY();
        float fY14 = coi.y(m.w, this.y.getY(), x14);
        float fA14 = coi.A(m.w, this.z.getY(), fY14);
        float fB11 = coi.b(m.w, this.w.getY(), fA14);
        float x15 = m.w.getX() * this.x.getZ();
        float fY15 = coi.y(m.w, this.y.getZ(), x15);
        float fA15 = coi.A(m.w, this.z.getZ(), fY15);
        float fB12 = coi.b(m.w, this.w.getZ(), fA15);
        float x16 = m.w.getX() * this.x.getW();
        float fY16 = coi.y(m.w, this.y.getW(), x16);
        float fA16 = coi.A(m.w, this.z.getW(), fY16);
        return new Mat4(float4, float5, float6, new Float4(fB10, fB11, fB12, coi.b(m.w, this.w.getW(), fA16)));
    }

    public final Float3 toEulerAngles(RotationsOrder order) {
        order.getClass();
        return MatrixKt.eulerAngles(this, order);
    }

    public final float[] toFloatArray() {
        return new float[]{this.x.getX(), this.y.getX(), this.z.getX(), this.w.getX(), this.x.getY(), this.y.getY(), this.z.getY(), this.w.getY(), this.x.getZ(), this.y.getZ(), this.z.getZ(), this.w.getZ(), this.x.getW(), this.y.getW(), this.z.getW(), this.w.getW()};
    }

    public final Quaternion toQuaternion() {
        return MatrixKt.quaternion(this);
    }

    public String toString() {
        float x = this.x.getX();
        float x2 = this.y.getX();
        float x3 = this.z.getX();
        float x4 = this.w.getX();
        float y = this.x.getY();
        float y2 = this.y.getY();
        float y3 = this.z.getY();
        float y4 = this.w.getY();
        float z = this.x.getZ();
        float z2 = this.y.getZ();
        float z3 = this.z.getZ();
        float z4 = this.w.getZ();
        float w = this.x.getW();
        float w2 = this.y.getW();
        float w3 = this.z.getW();
        float w4 = this.w.getW();
        StringBuilder sbU = rr4.u("\n            |", x, ServerSentEventKt.SPACE, x2, ServerSentEventKt.SPACE);
        sbU.append(x3);
        sbU.append(ServerSentEventKt.SPACE);
        sbU.append(x4);
        sbU.append("|\n            |");
        sbU.append(y);
        sbU.append(ServerSentEventKt.SPACE);
        sbU.append(y2);
        sbU.append(ServerSentEventKt.SPACE);
        sbU.append(y3);
        sbU.append(ServerSentEventKt.SPACE);
        sbU.append(y4);
        sbU.append("|\n            |");
        sbU.append(z);
        sbU.append(ServerSentEventKt.SPACE);
        sbU.append(z2);
        sbU.append(ServerSentEventKt.SPACE);
        sbU.append(z3);
        sbU.append(ServerSentEventKt.SPACE);
        sbU.append(z4);
        sbU.append("|\n            |");
        sbU.append(w);
        sbU.append(ServerSentEventKt.SPACE);
        sbU.append(w2);
        sbU.append(ServerSentEventKt.SPACE);
        sbU.append(w3);
        sbU.append(ServerSentEventKt.SPACE);
        sbU.append(w4);
        sbU.append("|\n            ");
        return ndx.c(sbU.toString());
    }

    public final Mat4 unaryMinus() {
        return new Mat4(this.x.unaryMinus(), this.y.unaryMinus(), this.z.unaryMinus(), this.w.unaryMinus());
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00020\u0007\"\u00020\bJ\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Lcom/google/android/filament/utils/Mat4$Companion;", "", "<init>", "()V", "of", "Lcom/google/android/filament/utils/Mat4;", "a", "", "", "identity", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Mat4 identity() {
            return new Mat4((Float4) null, (Float4) null, (Float4) null, (Float4) null, 15, (DefaultConstructorMarker) null);
        }

        public final Mat4 of(float... a) {
            a.getClass();
            if (a.length >= 16) {
                return new Mat4(new Float4(a[0], a[4], a[8], a[12]), new Float4(a[1], a[5], a[9], a[13]), new Float4(a[2], a[6], a[10], a[14]), new Float4(a[3], a[7], a[11], a[15]));
            }
            k530.l("Failed requirement.");
            return null;
        }

        private Companion() {
        }
    }

    public final void invoke(int row, int column, float v) {
        set(column - 1, row - 1, v);
    }

    public final void set(int column, int row, float v) {
        get(column).set(row, v);
    }

    public final float get(int column, int row) {
        return get(column).get(row);
    }

    public final Float4 get(int column) {
        if (column == 0) {
            return this.x;
        }
        if (column == 1) {
            return this.y;
        }
        if (column == 2) {
            return this.z;
        }
        if (column == 3) {
            return this.w;
        }
        k530.l("column must be in 0..3");
        return null;
    }

    public final float get(MatrixColumn column, int row) {
        column.getClass();
        return get(column).get(row);
    }

    public Mat4(Float4 float4, Float4 float5, Float4 float6, Float4 float7) {
        float4.getClass();
        float5.getClass();
        float6.getClass();
        float7.getClass();
        this.x = float4;
        this.y = float5;
        this.z = float6;
        this.w = float7;
    }

    public Mat4() {
        this((Float4) null, (Float4) null, (Float4) null, (Float4) null, 15, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ Mat4(Float3 float3, Float3 float4, Float3 float5, Float3 float6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(float3, float4, float5, (i & 8) != 0 ? new Float3(0.0f, 0.0f, 0.0f, 7, null) : float6);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Mat4(Float3 float3, Float3 float4, Float3 float5, Float3 float6) {
        this(new Float4(float3, 0.0f, 2, (DefaultConstructorMarker) null), new Float4(float4, 0.0f, 2, (DefaultConstructorMarker) null), new Float4(float5, 0.0f, 2, (DefaultConstructorMarker) null), new Float4(float6, 1.0f));
        float3.getClass();
        float4.getClass();
        float5.getClass();
        float6.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Mat4(Mat4 mat4) {
        this(Float4.copy$default(mat4.x, 0.0f, 0.0f, 0.0f, 0.0f, 15, null), Float4.copy$default(mat4.y, 0.0f, 0.0f, 0.0f, 0.0f, 15, null), Float4.copy$default(mat4.z, 0.0f, 0.0f, 0.0f, 0.0f, 15, null), Float4.copy$default(mat4.w, 0.0f, 0.0f, 0.0f, 0.0f, 15, null));
        mat4.getClass();
    }

    public final boolean equals(float v, float delta) {
        Float4 x = getX();
        if (hza.v(x, v) >= delta || hza.w(x, v) >= delta || hza.x(x, v) >= delta || hza.t(x, v) >= delta) {
            return false;
        }
        Float4 y = getY();
        if (hza.v(y, v) >= delta || hza.w(y, v) >= delta || hza.x(y, v) >= delta || hza.t(y, v) >= delta) {
            return false;
        }
        Float4 z = getZ();
        if (hza.v(z, v) >= delta || hza.w(z, v) >= delta || hza.x(z, v) >= delta || hza.t(z, v) >= delta) {
            return false;
        }
        Float4 w = getW();
        return hza.v(w, v) < delta && hza.w(w, v) < delta && hza.x(w, v) < delta && hza.t(w, v) < delta;
    }

    public static /* synthetic */ boolean equals$default(Mat4 mat4, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        Float4 x = mat4.getX();
        if (hza.v(x, f) >= f2 || hza.w(x, f) >= f2 || hza.x(x, f) >= f2 || hza.t(x, f) >= f2) {
            return false;
        }
        Float4 y = mat4.getY();
        if (hza.v(y, f) >= f2 || hza.w(y, f) >= f2 || hza.x(y, f) >= f2 || hza.t(y, f) >= f2) {
            return false;
        }
        Float4 z = mat4.getZ();
        if (hza.v(z, f) >= f2 || hza.w(z, f) >= f2 || hza.x(z, f) >= f2 || hza.t(z, f) >= f2) {
            return false;
        }
        Float4 w = mat4.getW();
        return hza.v(w, f) < f2 && hza.w(w, f) < f2 && hza.x(w, f) < f2 && hza.t(w, f) < f2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Mat4)) {
            return false;
        }
        Mat4 mat4 = (Mat4) other;
        return Intrinsics.f(this.x, mat4.x) && Intrinsics.f(this.y, mat4.y) && Intrinsics.f(this.z, mat4.z) && Intrinsics.f(this.w, mat4.w);
    }

    public final Mat4 compareTo(float v, float delta) {
        Float4 x = getX();
        float x2 = x.getX();
        float fCompare = Math.abs(x2 - v) < delta ? 0.0f : Float.compare(x2, v);
        float y = x.getY();
        float fCompare2 = Math.abs(y - v) < delta ? 0.0f : Float.compare(y, v);
        float z = x.getZ();
        float fCompare3 = Math.abs(z - v) < delta ? 0.0f : Float.compare(z, v);
        float w = x.getW();
        Float4 float4 = new Float4(fCompare, fCompare2, fCompare3, Math.abs(w - v) < delta ? 0.0f : Float.compare(w, v));
        Float4 y2 = getY();
        float x3 = y2.getX();
        float fCompare4 = Math.abs(x3 - v) < delta ? 0.0f : Float.compare(x3, v);
        float y3 = y2.getY();
        float fCompare5 = Math.abs(y3 - v) < delta ? 0.0f : Float.compare(y3, v);
        float z2 = y2.getZ();
        float fCompare6 = Math.abs(z2 - v) < delta ? 0.0f : Float.compare(z2, v);
        float w2 = y2.getW();
        Float4 float5 = new Float4(fCompare4, fCompare5, fCompare6, Math.abs(w2 - v) < delta ? 0.0f : Float.compare(w2, v));
        Float4 z3 = getZ();
        float x4 = z3.getX();
        float fCompare7 = Math.abs(x4 - v) < delta ? 0.0f : Float.compare(x4, v);
        float y4 = z3.getY();
        float fCompare8 = Math.abs(y4 - v) < delta ? 0.0f : Float.compare(y4, v);
        float z4 = z3.getZ();
        float fCompare9 = Math.abs(z4 - v) < delta ? 0.0f : Float.compare(z4, v);
        float w3 = z3.getW();
        Float4 float6 = new Float4(fCompare7, fCompare8, fCompare9, Math.abs(w3 - v) < delta ? 0.0f : Float.compare(w3, v));
        Float4 w4 = getW();
        float x5 = w4.getX();
        float fCompare10 = Math.abs(x5 - v) < delta ? 0.0f : Float.compare(x5, v);
        float y5 = w4.getY();
        float fCompare11 = Math.abs(y5 - v) < delta ? 0.0f : Float.compare(y5, v);
        float z5 = w4.getZ();
        float fCompare12 = Math.abs(z5 - v) < delta ? 0.0f : Float.compare(z5, v);
        float w5 = w4.getW();
        return new Mat4(float4, float5, float6, new Float4(fCompare10, fCompare11, fCompare12, Math.abs(w5 - v) >= delta ? Float.compare(w5, v) : 0.0f));
    }

    public static /* synthetic */ Mat4 compareTo$default(Mat4 mat4, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        Float4 x = mat4.getX();
        float x2 = x.getX();
        float fCompare = Math.abs(x2 - f) < f2 ? 0.0f : Float.compare(x2, f);
        float y = x.getY();
        float fCompare2 = Math.abs(y - f) < f2 ? 0.0f : Float.compare(y, f);
        float z = x.getZ();
        float fCompare3 = Math.abs(z - f) < f2 ? 0.0f : Float.compare(z, f);
        float w = x.getW();
        Float4 float4 = new Float4(fCompare, fCompare2, fCompare3, Math.abs(w - f) < f2 ? 0.0f : Float.compare(w, f));
        Float4 y2 = mat4.getY();
        float x3 = y2.getX();
        float fCompare4 = Math.abs(x3 - f) < f2 ? 0.0f : Float.compare(x3, f);
        float y3 = y2.getY();
        float fCompare5 = Math.abs(y3 - f) < f2 ? 0.0f : Float.compare(y3, f);
        float z2 = y2.getZ();
        float fCompare6 = Math.abs(z2 - f) < f2 ? 0.0f : Float.compare(z2, f);
        float w2 = y2.getW();
        Float4 float5 = new Float4(fCompare4, fCompare5, fCompare6, Math.abs(w2 - f) < f2 ? 0.0f : Float.compare(w2, f));
        Float4 z3 = mat4.getZ();
        float x4 = z3.getX();
        float fCompare7 = Math.abs(x4 - f) < f2 ? 0.0f : Float.compare(x4, f);
        float y4 = z3.getY();
        float fCompare8 = Math.abs(y4 - f) < f2 ? 0.0f : Float.compare(y4, f);
        float z4 = z3.getZ();
        float fCompare9 = Math.abs(z4 - f) < f2 ? 0.0f : Float.compare(z4, f);
        float w3 = z3.getW();
        Float4 float6 = new Float4(fCompare7, fCompare8, fCompare9, Math.abs(w3 - f) < f2 ? 0.0f : Float.compare(w3, f));
        Float4 w4 = mat4.getW();
        float x5 = w4.getX();
        float fCompare10 = Math.abs(x5 - f) < f2 ? 0.0f : Float.compare(x5, f);
        float y5 = w4.getY();
        float fCompare11 = Math.abs(y5 - f) < f2 ? 0.0f : Float.compare(y5, f);
        float z5 = w4.getZ();
        float fCompare12 = Math.abs(z5 - f) < f2 ? 0.0f : Float.compare(z5, f);
        float w5 = w4.getW();
        return new Mat4(float4, float5, float6, new Float4(fCompare10, fCompare11, fCompare12, Math.abs(w5 - f) >= f2 ? Float.compare(w5, f) : 0.0f));
    }

    public final Mat4 times(float v) {
        Float4 float4 = this.x;
        Float4 float5 = new Float4(float4.getX() * v, float4.getY() * v, float4.getZ() * v, float4.getW() * v);
        Float4 float6 = this.y;
        Float4 float7 = new Float4(float6.getX() * v, float6.getY() * v, float6.getZ() * v, float6.getW() * v);
        Float4 float8 = this.z;
        Float4 float9 = new Float4(float8.getX() * v, float8.getY() * v, float8.getZ() * v, float8.getW() * v);
        Float4 float10 = this.w;
        return new Mat4(float5, float7, float9, new Float4(float10.getX() * v, float10.getY() * v, float10.getZ() * v, float10.getW() * v));
    }

    public final Float4 times(Float4 v) {
        v.getClass();
        return new Float4(coi.b(v, this.w.getX(), coi.A(v, this.z.getX(), coi.y(v, this.y.getX(), v.getX() * this.x.getX()))), coi.b(v, this.w.getY(), coi.A(v, this.z.getY(), coi.y(v, this.y.getY(), v.getX() * this.x.getY()))), coi.b(v, this.w.getZ(), coi.A(v, this.z.getZ(), coi.y(v, this.y.getZ(), v.getX() * this.x.getZ()))), coi.b(v, this.w.getW(), coi.A(v, this.z.getW(), coi.y(v, this.y.getW(), v.getX() * this.x.getW()))));
    }
}
