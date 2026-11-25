package com.google.android.filament.utils;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.mapbox.common.location.UserDefinedProviderTypes;
import defpackage.h18;
import defpackage.hza;
import defpackage.k530;
import defpackage.rr4;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 P2\u00020\u0001:\u0001PB/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\f¢\u0006\u0004\b\u0007\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u000fJ\u0011\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020,H\u0086\u0002J!\u0010*\u001a\u00020\n2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020,H\u0086\u0002J)\u0010*\u001a\u00020\u00002\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020,2\u0006\u00100\u001a\u00020,H\u0086\u0002J\u0011\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u000201H\u0086\u0002J!\u0010*\u001a\u00020\n2\u0006\u0010-\u001a\u0002012\u0006\u0010.\u001a\u0002012\u0006\u0010/\u001a\u000201H\u0086\u0002J)\u0010*\u001a\u00020\u00002\u0006\u0010-\u001a\u0002012\u0006\u0010.\u001a\u0002012\u0006\u0010/\u001a\u0002012\u0006\u00100\u001a\u000201H\u0086\u0002J\u0011\u00102\u001a\u00020\u00032\u0006\u0010+\u001a\u000201H\u0086\nJ\u0019\u00103\u001a\u0002042\u0006\u0010+\u001a\u0002012\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J!\u00103\u001a\u0002042\u0006\u0010-\u001a\u0002012\u0006\u0010.\u001a\u0002012\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J)\u00103\u001a\u0002042\u0006\u0010-\u001a\u0002012\u0006\u0010.\u001a\u0002012\u0006\u0010/\u001a\u0002012\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J1\u00103\u001a\u0002042\u0006\u0010-\u001a\u0002012\u0006\u0010.\u001a\u0002012\u0006\u0010/\u001a\u0002012\u0006\u00100\u001a\u0002012\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J\u0019\u00103\u001a\u0002042\u0006\u0010+\u001a\u00020,2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J!\u00103\u001a\u0002042\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J)\u00103\u001a\u0002042\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020,2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J1\u00103\u001a\u0002042\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020,2\u0006\u00100\u001a\u00020,2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J\t\u00105\u001a\u00020\u0000H\u0086\u0002J\u0011\u00106\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0086\nJ\u0011\u00107\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0086\nJ\u0011\u00108\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0086\nJ\u0011\u00109\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0086\nJ\u001b\u0010:\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010;\u001a\u00020\u0003H\u0086\bJ\u001b\u0010<\u001a\u00020=2\u0006\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010;\u001a\u00020\u0003H\u0086\bJ\u0011\u00108\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0086\nJ\u0011\u00106\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0086\nJ\u0011\u00107\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0086\nJ\u0011\u00108\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0086\nJ\u001b\u0010:\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\f2\b\b\u0002\u0010;\u001a\u00020\u0003H\u0086\bJ\u001b\u0010<\u001a\u00020=2\u0006\u0010\t\u001a\u00020\f2\b\b\u0002\u0010;\u001a\u00020\u0003H\u0086\bJ \u0010>\u001a\u00020\u00002\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030@H\u0086\bø\u0001\u0000J\u0006\u0010A\u001a\u00020\nJ\u0006\u0010B\u001a\u00020CJ\u0006\u0010D\u001a\u00020EJ\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J1\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010<\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u000201HÖ\u0001J\t\u0010N\u001a\u00020OHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R&\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR&\u0010 \u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR&\u0010#\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R&\u0010&\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006Q"}, d2 = {"Lcom/google/android/filament/utils/Quaternion;", "", "x", "", "y", "z", "w", "<init>", "(FFFF)V", "v", "Lcom/google/android/filament/utils/Float3;", "(Lcom/google/android/filament/utils/Float3;F)V", "Lcom/google/android/filament/utils/Float4;", "(Lcom/google/android/filament/utils/Float4;)V", "q", "(Lcom/google/android/filament/utils/Quaternion;)V", "getX", "()F", "setX", "(F)V", "getY", "setY", "getZ", "setZ", "getW", "setW", "value", "xyz", "getXyz", "()Lcom/google/android/filament/utils/Float3;", "setXyz", "(Lcom/google/android/filament/utils/Float3;)V", "imaginary", "getImaginary", "setImaginary", UserDefinedProviderTypes.REAL, "getReal", "setReal", "xyzw", "getXyzw", "()Lcom/google/android/filament/utils/Float4;", "setXyzw", "get", "index", "Lcom/google/android/filament/utils/QuaternionComponent;", "index1", "index2", "index3", "index4", "", "invoke", "set", "", "unaryMinus", "plus", "minus", "times", "div", "compareTo", "delta", "equals", "Lcom/google/android/filament/utils/Bool4;", "transform", "block", "Lkotlin/Function1;", "toEulerAngles", "toMatrix", "Lcom/google/android/filament/utils/Mat4;", "toFloatArray", "", "component1", "component2", "component3", "component4", "copy", "", "other", "hashCode", "toString", "", "Companion", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Quaternion {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private float w;
    private float x;
    private float y;
    private float z;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuaternionComponent.values().length];
            try {
                iArr[QuaternionComponent.X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuaternionComponent.Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QuaternionComponent.Z.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QuaternionComponent.W.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ Quaternion(float f, float f2, float f3, float f4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 1.0f : f4);
    }

    public static /* synthetic */ Float4 compareTo$default(Quaternion quaternion, Float4 float4, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        float4.getClass();
        float x = quaternion.getX();
        float x2 = float4.getX();
        float fCompare = Math.abs(x - x2) < f ? 0.0f : Float.compare(x, x2);
        float y = quaternion.getY();
        float y2 = float4.getY();
        float fCompare2 = Math.abs(y - y2) < f ? 0.0f : Float.compare(y, y2);
        float z = quaternion.getZ();
        float z2 = float4.getZ();
        float fCompare3 = Math.abs(z - z2) < f ? 0.0f : Float.compare(z, z2);
        float w = quaternion.getW();
        float w2 = float4.getW();
        return new Float4(fCompare, fCompare2, fCompare3, Math.abs(w - w2) >= f ? Float.compare(w, w2) : 0.0f);
    }

    public static /* synthetic */ Quaternion copy$default(Quaternion quaternion, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = quaternion.x;
        }
        if ((i & 2) != 0) {
            f2 = quaternion.y;
        }
        if ((i & 4) != 0) {
            f3 = quaternion.z;
        }
        if ((i & 8) != 0) {
            f4 = quaternion.w;
        }
        return quaternion.copy(f, f2, f3, f4);
    }

    public static /* synthetic */ Bool4 equals$default(Quaternion quaternion, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return new Bool4(Math.abs(quaternion.getX() - f) < f2, Math.abs(quaternion.getY() - f) < f2, Math.abs(quaternion.getZ() - f) < f2, Math.abs(quaternion.getW() - f) < f2);
    }

    public final Float4 compareTo(Float4 v, float delta) {
        v.getClass();
        float x = getX();
        float x2 = v.getX();
        float fCompare = Math.abs(x - x2) < delta ? 0.0f : Float.compare(x, x2);
        float y = getY();
        float y2 = v.getY();
        float fCompare2 = Math.abs(y - y2) < delta ? 0.0f : Float.compare(y, y2);
        float z = getZ();
        float z2 = v.getZ();
        float fCompare3 = Math.abs(z - z2) < delta ? 0.0f : Float.compare(z, z2);
        float w = getW();
        float w2 = v.getW();
        return new Float4(fCompare, fCompare2, fCompare3, Math.abs(w - w2) >= delta ? Float.compare(w, w2) : 0.0f);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getZ() {
        return this.z;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getW() {
        return this.w;
    }

    public final Quaternion copy(float x, float y, float z, float w) {
        return new Quaternion(x, y, z, w);
    }

    public final Quaternion div(float v) {
        return new Quaternion(getX() / v, getY() / v, getZ() / v, getW() / v);
    }

    public final Bool4 equals(float v, float delta) {
        return new Bool4(Math.abs(getX() - v) < delta, Math.abs(getY() - v) < delta, Math.abs(getZ() - v) < delta, Math.abs(getW() - v) < delta);
    }

    public final float get(QuaternionComponent index) {
        index.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[index.ordinal()];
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
        return 0.0f;
    }

    public final Float3 getImaginary() {
        return new Float3(getX(), getY(), getZ());
    }

    public final float getReal() {
        return getW();
    }

    public final float getW() {
        return this.w;
    }

    public final float getX() {
        return this.x;
    }

    public final Float3 getXyz() {
        return new Float3(getX(), getY(), getZ());
    }

    public final Float4 getXyzw() {
        return new Float4(getX(), getY(), getZ(), getW());
    }

    public final float getY() {
        return this.y;
    }

    public final float getZ() {
        return this.z;
    }

    public int hashCode() {
        return Float.hashCode(this.w) + h18.b(h18.b(Float.hashCode(this.x) * 31, this.y, 31), this.z, 31);
    }

    public final float invoke(int index) {
        return get(index - 1);
    }

    public final Quaternion minus(Quaternion q) {
        q.getClass();
        return new Quaternion(getX() - q.getX(), getY() - q.getY(), getZ() - q.getZ(), getW() - q.getW());
    }

    public final Quaternion plus(Quaternion q) {
        q.getClass();
        return new Quaternion(q.getX() + getX(), q.getY() + getY(), q.getZ() + getZ(), q.getW() + getW());
    }

    public final void set(QuaternionComponent index, float v) {
        index.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[index.ordinal()];
        if (i == 1) {
            this.x = v;
            return;
        }
        if (i == 2) {
            this.y = v;
            return;
        }
        if (i == 3) {
            this.z = v;
        } else if (i == 4) {
            this.w = v;
        } else {
            k530.a();
        }
    }

    public final void setImaginary(Float3 float3) {
        float3.getClass();
        setX(float3.getX());
        setY(float3.getY());
        setZ(float3.getZ());
    }

    public final void setReal(float f) {
        setW(f);
    }

    public final void setW(float f) {
        this.w = f;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setXyz(Float3 float3) {
        float3.getClass();
        setX(float3.getX());
        setY(float3.getY());
        setZ(float3.getZ());
    }

    public final void setXyzw(Float4 float4) {
        float4.getClass();
        setX(float4.getX());
        setY(float4.getY());
        setZ(float4.getZ());
        setW(float4.getW());
    }

    public final void setY(float f) {
        this.y = f;
    }

    public final void setZ(float f) {
        this.z = f;
    }

    public final Float3 times(Float3 v) {
        v.getClass();
        Quaternion quaternion = new Quaternion(v, 0.0f);
        Quaternion quaternion2 = new Quaternion(((quaternion.getZ() * getY()) + ((quaternion.getW() * getX()) + (quaternion.getX() * getW()))) - (quaternion.getY() * getZ()), (quaternion.getX() * getZ()) + (quaternion.getW() * getY()) + ((quaternion.getY() * getW()) - (quaternion.getZ() * getX())), (quaternion.getW() * getZ()) + (((quaternion.getY() * getX()) + (quaternion.getZ() * getW())) - (quaternion.getX() * getY())), (((quaternion.getW() * getW()) - (quaternion.getX() * getX())) - (quaternion.getY() * getY())) - (quaternion.getZ() * getZ()));
        Quaternion quaternionInverse = QuaternionKt.inverse(this);
        Quaternion quaternion3 = new Quaternion(((quaternionInverse.getZ() * quaternion2.getY()) + ((quaternionInverse.getW() * quaternion2.getX()) + (quaternionInverse.getX() * quaternion2.getW()))) - (quaternionInverse.getY() * quaternion2.getZ()), (quaternionInverse.getX() * quaternion2.getZ()) + (quaternionInverse.getW() * quaternion2.getY()) + ((quaternionInverse.getY() * quaternion2.getW()) - (quaternionInverse.getZ() * quaternion2.getX())), (quaternionInverse.getW() * quaternion2.getZ()) + (((quaternionInverse.getY() * quaternion2.getX()) + (quaternionInverse.getZ() * quaternion2.getW())) - (quaternionInverse.getX() * quaternion2.getY())), (((quaternionInverse.getW() * quaternion2.getW()) - (quaternionInverse.getX() * quaternion2.getX())) - (quaternionInverse.getY() * quaternion2.getY())) - (quaternionInverse.getZ() * quaternion2.getZ()));
        return new Float3(quaternion3.getX(), quaternion3.getY(), quaternion3.getZ());
    }

    public final Float3 toEulerAngles() {
        return QuaternionKt.eulerAngles$default(this, null, 2, null);
    }

    public final float[] toFloatArray() {
        return new float[]{this.x, this.y, this.z, this.w};
    }

    public final Mat4 toMatrix() {
        return MatrixKt.rotation(this);
    }

    public String toString() {
        float f = this.x;
        float f2 = this.y;
        float f3 = this.z;
        float f4 = this.w;
        StringBuilder sbU = rr4.u("Quaternion(x=", f, ", y=", f2, ", z=");
        sbU.append(f3);
        sbU.append(", w=");
        sbU.append(f4);
        sbU.append(")");
        return sbU.toString();
    }

    public final Quaternion transform(Function1<? super Float, Float> block) {
        block.getClass();
        setX(((Number) block.invoke(Float.valueOf(getX()))).floatValue());
        setY(((Number) block.invoke(Float.valueOf(getY()))).floatValue());
        setZ(((Number) block.invoke(Float.valueOf(getZ()))).floatValue());
        setW(((Number) block.invoke(Float.valueOf(getW()))).floatValue());
        return this;
    }

    public final Quaternion unaryMinus() {
        return new Quaternion(-this.x, -this.y, -this.z, -this.w);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\rJ.\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r¨\u0006\u0011"}, d2 = {"Lcom/google/android/filament/utils/Quaternion$Companion;", "", "<init>", "()V", "fromAxisAngle", "Lcom/google/android/filament/utils/Quaternion;", "axis", "Lcom/google/android/filament/utils/Float3;", "angle", "", "fromEuler", DateTokenConverter.CONVERTER_KEY, "order", "Lcom/google/android/filament/utils/RotationsOrder;", "yaw", "pitch", "roll", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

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

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Quaternion fromEuler$default(Companion companion, float f, float f2, float f3, RotationsOrder rotationsOrder, int i, Object obj) {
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
            return companion.fromEuler(f, f2, f3, rotationsOrder);
        }

        public final Quaternion fromAxisAngle(Float3 axis, float angle) {
            axis.getClass();
            double d = angle * 0.017453292f * 0.5f;
            float fSin = (float) Math.sin(d);
            Float3 float3Normalize = VectorKt.normalize(axis);
            return new Quaternion(new Float3(float3Normalize.getX() * fSin, float3Normalize.getY() * fSin, float3Normalize.getZ() * fSin), (float) Math.cos(d));
        }

        public final Quaternion fromEuler(float yaw, float pitch, float roll, RotationsOrder order) {
            order.getClass();
            double d = yaw * 0.5f;
            float fCos = (float) Math.cos(d);
            float fSin = (float) Math.sin(d);
            double d2 = pitch * 0.5f;
            float fCos2 = (float) Math.cos(d2);
            float fSin2 = (float) Math.sin(d2);
            double d3 = roll * 0.5f;
            float fCos3 = (float) Math.cos(d3);
            float fSin3 = (float) Math.sin(d3);
            switch (WhenMappings.$EnumSwitchMapping$0[order.ordinal()]) {
                case 1:
                    float f = fSin * fCos2;
                    float f2 = fCos * fSin2;
                    float f3 = fCos * fCos2;
                    float f4 = fSin * fSin2;
                    return new Quaternion((f * fCos3) - (f2 * fSin3), (f3 * fSin3) - (f4 * fCos3), (f2 * fCos3) + (f * fSin3), (f3 * fCos3) + (f4 * fSin3));
                case 2:
                    float fA = h18.a(fSin2, fSin3, fCos, fSin * fCos2 * fCos3);
                    float f5 = ((fSin2 * fCos) * fCos3) - ((fSin * fSin3) * fCos2);
                    float f6 = fSin * fSin2;
                    return new Quaternion(fA, f5, h18.a(fSin3, fCos, fCos2, f6 * fCos3), ((fCos * fCos2) * fCos3) - (f6 * fSin3));
                case 3:
                    float f7 = fSin * fCos2;
                    float f8 = fCos * fSin2;
                    float f9 = fCos * fCos2;
                    float f10 = fSin * fSin2;
                    return new Quaternion((f8 * fCos3) + (f7 * fSin3), (f7 * fCos3) - (f8 * fSin3), (f9 * fSin3) - (f10 * fCos3), (f9 * fCos3) + (f10 * fSin3));
                case 4:
                    float f11 = fSin * fSin2;
                    float f12 = fCos * fCos2;
                    float f13 = fSin * fCos2;
                    float f14 = fCos * fSin2;
                    return new Quaternion((f12 * fSin3) + (f11 * fCos3), (f14 * fSin3) + (f13 * fCos3), (f14 * fCos3) - (f13 * fSin3), (f12 * fCos3) - (f11 * fSin3));
                case 5:
                    float f15 = fCos * fCos2;
                    float f16 = fSin * fSin2;
                    float f17 = fSin * fCos2;
                    float f18 = fCos * fSin2;
                    return new Quaternion((f15 * fSin3) - (f16 * fCos3), (f18 * fCos3) + (f17 * fSin3), (f17 * fCos3) - (f18 * fSin3), (f15 * fCos3) + (f16 * fSin3));
                case 6:
                    float f19 = fCos * fSin2;
                    float f20 = fSin * fCos2;
                    float f21 = fSin * fSin2;
                    float f22 = fCos * fCos2;
                    return new Quaternion((f19 * fCos3) - (f20 * fSin3), (f22 * fSin3) + (f21 * fCos3), (f19 * fSin3) + (f20 * fCos3), (f22 * fCos3) - (f21 * fSin3));
                default:
                    k530.a();
                    return null;
            }
        }

        private Companion() {
        }

        public static /* synthetic */ Quaternion fromEuler$default(Companion companion, Float3 float3, RotationsOrder rotationsOrder, int i, Object obj) {
            if ((i & 2) != 0) {
                rotationsOrder = RotationsOrder.ZYX;
            }
            return companion.fromEuler(float3, rotationsOrder);
        }

        public final Quaternion fromEuler(Float3 d, RotationsOrder order) {
            d.getClass();
            order.getClass();
            Float3 float3Copy$default = Float3.copy$default(d, 0.0f, 0.0f, 0.0f, 7, null);
            float3Copy$default.setX(float3Copy$default.getX() * 0.017453292f);
            float3Copy$default.setY(float3Copy$default.getY() * 0.017453292f);
            float3Copy$default.setZ(float3Copy$default.getZ() * 0.017453292f);
            return fromEuler(float3Copy$default.get(order.getYaw()), float3Copy$default.get(order.getPitch()), float3Copy$default.get(order.getRoll()), order);
        }
    }

    public Quaternion(float f, float f2, float f3, float f4) {
        this.x = f;
        this.y = f2;
        this.z = f3;
        this.w = f4;
    }

    public Quaternion() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Quaternion(Float3 float3, float f) {
        this(float3.getX(), float3.getY(), float3.getZ(), f);
        float3.getClass();
    }

    public /* synthetic */ Quaternion(Float3 float3, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(float3, (i & 2) != 0 ? 1.0f : f);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Quaternion(Float4 float4) {
        this(float4.getX(), float4.getY(), float4.getZ(), float4.getW());
        float4.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Quaternion(Quaternion quaternion) {
        this(quaternion.x, quaternion.y, quaternion.z, quaternion.w);
        quaternion.getClass();
    }

    public final void set(int index1, int index2, float v) {
        set(index1, v);
        set(index2, v);
    }

    public final Float3 get(QuaternionComponent index1, QuaternionComponent index2, QuaternionComponent index3) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        return new Float3(get(index1), get(index2), get(index3));
    }

    public final Quaternion get(QuaternionComponent index1, QuaternionComponent index2, QuaternionComponent index3, QuaternionComponent index4) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        index4.getClass();
        return new Quaternion(get(index1), get(index2), get(index3), get(index4));
    }

    public final void set(int index1, int index2, int index3, float v) {
        set(index1, v);
        set(index2, v);
        set(index3, v);
    }

    public final float get(int index) {
        if (index == 0) {
            return this.x;
        }
        if (index == 1) {
            return this.y;
        }
        if (index == 2) {
            return this.z;
        }
        if (index == 3) {
            return this.w;
        }
        k530.l("index must be in 0..3");
        return 0.0f;
    }

    public final void set(int index1, int index2, int index3, int index4, float v) {
        set(index1, v);
        set(index2, v);
        set(index3, v);
        set(index4, v);
    }

    public final Quaternion minus(float v) {
        return new Quaternion(getX() - v, getY() - v, getZ() - v, getW() - v);
    }

    public final Quaternion plus(float v) {
        return new Quaternion(getX() + v, getY() + v, getZ() + v, getW() + v);
    }

    public final Float3 get(int index1, int index2, int index3) {
        return new Float3(get(index1), get(index2), get(index3));
    }

    public final Quaternion get(int index1, int index2, int index3, int index4) {
        return new Quaternion(get(index1), get(index2), get(index3), get(index4));
    }

    public final void set(int index, float v) {
        if (index == 0) {
            this.x = v;
            return;
        }
        if (index == 1) {
            this.y = v;
            return;
        }
        if (index == 2) {
            this.z = v;
        } else if (index == 3) {
            this.w = v;
        } else {
            k530.l("index must be in 0..3");
        }
    }

    public final void set(QuaternionComponent index1, QuaternionComponent index2, float v) {
        index1.getClass();
        index2.getClass();
        set(index1, v);
        set(index2, v);
    }

    public final void set(QuaternionComponent index1, QuaternionComponent index2, QuaternionComponent index3, float v) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        set(index1, v);
        set(index2, v);
        set(index3, v);
    }

    public final void set(QuaternionComponent index1, QuaternionComponent index2, QuaternionComponent index3, QuaternionComponent index4, float v) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        index4.getClass();
        set(index1, v);
        set(index2, v);
        set(index3, v);
        set(index4, v);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Quaternion)) {
            return false;
        }
        Quaternion quaternion = (Quaternion) other;
        return Float.compare(this.x, quaternion.x) == 0 && Float.compare(this.y, quaternion.y) == 0 && Float.compare(this.z, quaternion.z) == 0 && Float.compare(this.w, quaternion.w) == 0;
    }

    public final Bool4 equals(Float4 v, float delta) {
        v.getClass();
        return new Bool4(hza.n(v, getX()) < delta, hza.p(v, getY()) < delta, hza.r(v, getZ()) < delta, hza.b(v, getW()) < delta);
    }

    public static /* synthetic */ Bool4 equals$default(Quaternion quaternion, Float4 float4, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        float4.getClass();
        return new Bool4(hza.n(float4, quaternion.getX()) < f, hza.p(float4, quaternion.getY()) < f, hza.r(float4, quaternion.getZ()) < f, hza.b(float4, quaternion.getW()) < f);
    }

    public final Float4 compareTo(float v, float delta) {
        float x = getX();
        float fCompare = Math.abs(x - v) < delta ? 0.0f : Float.compare(x, v);
        float y = getY();
        float fCompare2 = Math.abs(y - v) < delta ? 0.0f : Float.compare(y, v);
        float z = getZ();
        float fCompare3 = Math.abs(z - v) < delta ? 0.0f : Float.compare(z, v);
        float w = getW();
        return new Float4(fCompare, fCompare2, fCompare3, Math.abs(w - v) >= delta ? Float.compare(w, v) : 0.0f);
    }

    public static /* synthetic */ Float4 compareTo$default(Quaternion quaternion, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        float x = quaternion.getX();
        float fCompare = Math.abs(x - f) < f2 ? 0.0f : Float.compare(x, f);
        float y = quaternion.getY();
        float fCompare2 = Math.abs(y - f) < f2 ? 0.0f : Float.compare(y, f);
        float z = quaternion.getZ();
        float fCompare3 = Math.abs(z - f) < f2 ? 0.0f : Float.compare(z, f);
        float w = quaternion.getW();
        return new Float4(fCompare, fCompare2, fCompare3, Math.abs(w - f) >= f2 ? Float.compare(w, f) : 0.0f);
    }

    public final Quaternion times(float v) {
        return new Quaternion(getX() * v, getY() * v, getZ() * v, getW() * v);
    }

    public final Quaternion times(Quaternion q) {
        q.getClass();
        return new Quaternion(((q.getZ() * getY()) + ((q.getW() * getX()) + (q.getX() * getW()))) - (q.getY() * getZ()), (q.getX() * getZ()) + (q.getW() * getY()) + ((q.getY() * getW()) - (q.getZ() * getX())), (q.getW() * getZ()) + (((q.getY() * getX()) + (q.getZ() * getW())) - (q.getX() * getY())), (((q.getW() * getW()) - (q.getX() * getX())) - (q.getY() * getY())) - (q.getZ() * getZ()));
    }
}
