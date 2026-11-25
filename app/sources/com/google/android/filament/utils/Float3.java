package com.google.android.filament.utils;

import defpackage.cy3;
import defpackage.h18;
import defpackage.hza;
import defpackage.k530;
import defpackage.rr4;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\n\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\fJ\u0011\u0010<\u001a\u00020\u00032\u0006\u0010=\u001a\u00020>H\u0086\u0002J\u0019\u0010<\u001a\u00020\n2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020>H\u0086\u0002J!\u0010<\u001a\u00020\u00002\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020>2\u0006\u0010A\u001a\u00020>H\u0086\u0002J\u0011\u0010<\u001a\u00020\u00032\u0006\u0010=\u001a\u00020BH\u0086\u0002J\u0019\u0010<\u001a\u00020\n2\u0006\u0010?\u001a\u00020B2\u0006\u0010@\u001a\u00020BH\u0086\u0002J!\u0010<\u001a\u00020\u00002\u0006\u0010?\u001a\u00020B2\u0006\u0010@\u001a\u00020B2\u0006\u0010A\u001a\u00020BH\u0086\u0002J\u0011\u0010C\u001a\u00020\u00032\u0006\u0010=\u001a\u00020BH\u0086\nJ\u0019\u0010D\u001a\u00020E2\u0006\u0010=\u001a\u00020B2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002J!\u0010D\u001a\u00020E2\u0006\u0010?\u001a\u00020B2\u0006\u0010@\u001a\u00020B2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002J)\u0010D\u001a\u00020E2\u0006\u0010?\u001a\u00020B2\u0006\u0010@\u001a\u00020B2\u0006\u0010A\u001a\u00020B2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002J\u0019\u0010D\u001a\u00020E2\u0006\u0010=\u001a\u00020>2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002J!\u0010D\u001a\u00020E2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020>2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002J)\u0010D\u001a\u00020E2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020>2\u0006\u0010A\u001a\u00020>2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002J\t\u0010F\u001a\u00020\u0000H\u0086\u0002J\t\u0010G\u001a\u00020\u0000H\u0086\u0002J\t\u0010H\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010I\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0086\nJ\u0011\u0010J\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0086\nJ\u0011\u0010K\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0086\nJ\u0011\u0010L\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0086\nJ\u001b\u0010M\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010N\u001a\u00020\u0003H\u0086\bJ\u001b\u0010O\u001a\u00020P2\u0006\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010N\u001a\u00020\u0003H\u0086\bJ\u0011\u0010I\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\nH\u0086\nJ\u0011\u0010J\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\nH\u0086\nJ\u0011\u0010K\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\nH\u0086\nJ\u0011\u0010L\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\nH\u0086\nJ\u0011\u0010I\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0086\nJ\u0011\u0010J\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0086\nJ\u0011\u0010K\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0086\nJ\u0011\u0010L\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0086\nJ\u001b\u0010M\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010N\u001a\u00020\u0003H\u0086\bJ\u001b\u0010O\u001a\u00020P2\u0006\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010N\u001a\u00020\u0003H\u0086\bJ \u0010Q\u001a\u00020\u00002\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030SH\u0086\bø\u0001\u0000J\u0006\u0010T\u001a\u00020UJ\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J'\u0010Y\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010O\u001a\u00020P2\b\u0010Z\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010[\u001a\u00020BHÖ\u0001J\t\u0010\\\u001a\u00020]HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000e\"\u0004\b\u0011\u0010\tR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\tR&\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\tR&\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\tR&\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u000e\"\u0004\b\u001d\u0010\tR&\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010\tR&\u0010!\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010\tR&\u0010$\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010\u000e\"\u0004\b&\u0010\tR&\u0010'\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R&\u0010,\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R&\u0010/\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b0\u0010)\"\u0004\b1\u0010+R&\u00102\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u0010\fR&\u00106\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00104\"\u0004\b8\u0010\fR&\u00109\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b:\u00104\"\u0004\b;\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006^"}, d2 = {"Lcom/google/android/filament/utils/Float3;", "", "x", "", "y", "z", "<init>", "(FFF)V", "v", "(F)V", "Lcom/google/android/filament/utils/Float2;", "(Lcom/google/android/filament/utils/Float2;F)V", "(Lcom/google/android/filament/utils/Float3;)V", "getX", "()F", "setX", "getY", "setY", "getZ", "setZ", "value", "r", "getR", "setR", "g", "getG", "setG", "b", "getB", "setB", "s", "getS", "setS", "t", "getT", "setT", "p", "getP", "setP", "xy", "getXy", "()Lcom/google/android/filament/utils/Float2;", "setXy", "(Lcom/google/android/filament/utils/Float2;)V", "rg", "getRg", "setRg", "st", "getSt", "setSt", "rgb", "getRgb", "()Lcom/google/android/filament/utils/Float3;", "setRgb", "xyz", "getXyz", "setXyz", "stp", "getStp", "setStp", "get", "index", "Lcom/google/android/filament/utils/VectorComponent;", "index1", "index2", "index3", "", "invoke", "set", "", "unaryMinus", "inc", "dec", "plus", "minus", "times", "div", "compareTo", "delta", "equals", "", "transform", "block", "Lkotlin/Function1;", "toFloatArray", "", "component1", "component2", "component3", "copy", "other", "hashCode", "toString", "", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Float3 {
    private float x;
    private float y;
    private float z;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VectorComponent.values().length];
            try {
                iArr[VectorComponent.X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VectorComponent.R.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VectorComponent.S.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VectorComponent.Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VectorComponent.G.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VectorComponent.T.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VectorComponent.Z.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[VectorComponent.B.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[VectorComponent.P.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ Float3(float f, float f2, float f3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3);
    }

    public static /* synthetic */ Float3 compareTo$default(Float3 float3, Float3 float4, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        float4.getClass();
        float x = float3.getX();
        float x2 = float4.getX();
        float fCompare = Math.abs(x - x2) < f ? 0.0f : Float.compare(x, x2);
        float y = float3.getY();
        float y2 = float4.getY();
        float fCompare2 = Math.abs(y - y2) < f ? 0.0f : Float.compare(y, y2);
        float z = float3.getZ();
        float z2 = float4.getZ();
        return new Float3(fCompare, fCompare2, Math.abs(z - z2) >= f ? Float.compare(z, z2) : 0.0f);
    }

    public static /* synthetic */ Float3 copy$default(Float3 float3, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            f = float3.x;
        }
        if ((i & 2) != 0) {
            f2 = float3.y;
        }
        if ((i & 4) != 0) {
            f3 = float3.z;
        }
        return float3.copy(f, f2, f3);
    }

    public static /* synthetic */ boolean equals$default(Float3 float3, Float3 float4, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        float4.getClass();
        return hza.a(float4, float3.getX()) < f && hza.m(float4, float3.getY()) < f && hza.o(float4, float3.getZ()) < f;
    }

    public final Float3 compareTo(Float3 v, float delta) {
        v.getClass();
        float x = getX();
        float x2 = v.getX();
        float fCompare = Math.abs(x - x2) < delta ? 0.0f : Float.compare(x, x2);
        float y = getY();
        float y2 = v.getY();
        float fCompare2 = Math.abs(y - y2) < delta ? 0.0f : Float.compare(y, y2);
        float z = getZ();
        float z2 = v.getZ();
        return new Float3(fCompare, fCompare2, Math.abs(z - z2) >= delta ? Float.compare(z, z2) : 0.0f);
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

    public final Float3 copy(float x, float y, float z) {
        return new Float3(x, y, z);
    }

    public final Float3 dec() {
        float f = this.x;
        this.x = f - 1.0f;
        float f2 = this.y;
        this.y = f2 - 1.0f;
        float f3 = this.z;
        this.z = (-1.0f) + f3;
        return new Float3(f, f2, f3);
    }

    public final Float3 div(Float3 v) {
        v.getClass();
        return new Float3(getX() / v.getX(), getY() / v.getY(), getZ() / v.getZ());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Float3)) {
            return false;
        }
        Float3 float3 = (Float3) other;
        return Float.compare(this.x, float3.x) == 0 && Float.compare(this.y, float3.y) == 0 && Float.compare(this.z, float3.z) == 0;
    }

    public final float get(VectorComponent index) {
        index.getClass();
        switch (WhenMappings.$EnumSwitchMapping$0[index.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return this.x;
            case 4:
            case 5:
            case 6:
                return this.y;
            case 7:
            case 8:
            case 9:
                return this.z;
            default:
                k530.l("index must be X, Y, Z, R, G, B, S, T or P");
                return 0.0f;
        }
    }

    public final float getB() {
        return getZ();
    }

    public final float getG() {
        return getY();
    }

    public final float getP() {
        return getZ();
    }

    public final float getR() {
        return getX();
    }

    public final Float2 getRg() {
        return new Float2(getX(), getY());
    }

    public final Float3 getRgb() {
        return new Float3(getX(), getY(), getZ());
    }

    public final float getS() {
        return getX();
    }

    public final Float2 getSt() {
        return new Float2(getX(), getY());
    }

    public final Float3 getStp() {
        return new Float3(getX(), getY(), getZ());
    }

    public final float getT() {
        return getY();
    }

    public final float getX() {
        return this.x;
    }

    public final Float2 getXy() {
        return new Float2(getX(), getY());
    }

    public final Float3 getXyz() {
        return new Float3(getX(), getY(), getZ());
    }

    public final float getY() {
        return this.y;
    }

    public final float getZ() {
        return this.z;
    }

    public int hashCode() {
        return Float.hashCode(this.z) + h18.b(Float.hashCode(this.x) * 31, this.y, 31);
    }

    public final Float3 inc() {
        float f = this.x;
        this.x = f + 1.0f;
        float f2 = this.y;
        this.y = f2 + 1.0f;
        float f3 = this.z;
        this.z = 1.0f + f3;
        return new Float3(f, f2, f3);
    }

    public final float invoke(int index) {
        return get(index - 1);
    }

    public final Float3 minus(Float3 v) {
        v.getClass();
        return new Float3(getX() - v.getX(), getY() - v.getY(), getZ() - v.getZ());
    }

    public final Float3 plus(Float3 v) {
        v.getClass();
        return new Float3(v.getX() + getX(), v.getY() + getY(), v.getZ() + getZ());
    }

    public final void set(VectorComponent index, float v) {
        index.getClass();
        switch (WhenMappings.$EnumSwitchMapping$0[index.ordinal()]) {
            case 1:
            case 2:
            case 3:
                this.x = v;
                break;
            case 4:
            case 5:
            case 6:
                this.y = v;
                break;
            case 7:
            case 8:
            case 9:
                this.z = v;
                break;
            default:
                k530.l("index must be X, Y, Z, R, G, B, S, T or P");
                break;
        }
    }

    public final void setB(float f) {
        setZ(f);
    }

    public final void setG(float f) {
        setY(f);
    }

    public final void setP(float f) {
        setZ(f);
    }

    public final void setR(float f) {
        setX(f);
    }

    public final void setRg(Float2 float2) {
        float2.getClass();
        setX(float2.getX());
        setY(float2.getY());
    }

    public final void setRgb(Float3 float3) {
        float3.getClass();
        setX(float3.getX());
        setY(float3.getY());
        setZ(float3.getZ());
    }

    public final void setS(float f) {
        setX(f);
    }

    public final void setSt(Float2 float2) {
        float2.getClass();
        setX(float2.getX());
        setY(float2.getY());
    }

    public final void setStp(Float3 float3) {
        float3.getClass();
        setX(float3.getX());
        setY(float3.getY());
        setZ(float3.getZ());
    }

    public final void setT(float f) {
        setY(f);
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setXy(Float2 float2) {
        float2.getClass();
        setX(float2.getX());
        setY(float2.getY());
    }

    public final void setXyz(Float3 float3) {
        float3.getClass();
        setX(float3.getX());
        setY(float3.getY());
        setZ(float3.getZ());
    }

    public final void setY(float f) {
        this.y = f;
    }

    public final void setZ(float f) {
        this.z = f;
    }

    public final Float3 times(Float3 v) {
        v.getClass();
        return new Float3(v.getX() * getX(), v.getY() * getY(), v.getZ() * getZ());
    }

    public final float[] toFloatArray() {
        return new float[]{this.x, this.y, this.z};
    }

    public String toString() {
        return cy3.g(this.z, ")", rr4.u("Float3(x=", this.x, ", y=", this.y, ", z="));
    }

    public final Float3 transform(Function1<? super Float, Float> block) {
        block.getClass();
        setX(((Number) block.invoke(Float.valueOf(getX()))).floatValue());
        setY(((Number) block.invoke(Float.valueOf(getY()))).floatValue());
        setZ(((Number) block.invoke(Float.valueOf(getZ()))).floatValue());
        return this;
    }

    public final Float3 unaryMinus() {
        return new Float3(-this.x, -this.y, -this.z);
    }

    public Float3(float f, float f2, float f3) {
        this.x = f;
        this.y = f2;
        this.z = f3;
    }

    public Float3() {
        this(0.0f, 0.0f, 0.0f, 7, null);
    }

    public Float3(float f) {
        this(f, f, f);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Float3(Float2 float2, float f) {
        this(float2.getX(), float2.getY(), f);
        float2.getClass();
    }

    public /* synthetic */ Float3(Float2 float2, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(float2, (i & 2) != 0 ? 0.0f : f);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Float3(Float3 float3) {
        this(float3.x, float3.y, float3.z);
        float3.getClass();
    }

    public final Float2 get(VectorComponent index1, VectorComponent index2) {
        index1.getClass();
        index2.getClass();
        return new Float2(get(index1), get(index2));
    }

    public final void set(int index1, int index2, float v) {
        set(index1, v);
        set(index2, v);
    }

    public final Float3 get(VectorComponent index1, VectorComponent index2, VectorComponent index3) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        return new Float3(get(index1), get(index2), get(index3));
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
        k530.l("index must be in 0..2");
        return 0.0f;
    }

    public final void set(int index1, int index2, int index3, float v) {
        set(index1, v);
        set(index2, v);
        set(index3, v);
    }

    public final void set(int index, float v) {
        if (index == 0) {
            this.x = v;
            return;
        }
        if (index == 1) {
            this.y = v;
        } else if (index == 2) {
            this.z = v;
        } else {
            k530.l("index must be in 0..2");
        }
    }

    public final Float3 div(Float2 v) {
        v.getClass();
        return new Float3(getX() / v.getX(), getY() / v.getY(), getZ());
    }

    public final Float2 get(int index1, int index2) {
        return new Float2(get(index1), get(index2));
    }

    public final Float3 minus(Float2 v) {
        v.getClass();
        return new Float3(getX() - v.getX(), getY() - v.getY(), getZ());
    }

    public final Float3 plus(Float2 v) {
        v.getClass();
        return new Float3(v.getX() + getX(), v.getY() + getY(), getZ());
    }

    public final Float3 times(Float2 v) {
        v.getClass();
        return new Float3(v.getX() * getX(), v.getY() * getY(), getZ());
    }

    public final Float3 div(float v) {
        return new Float3(getX() / v, getY() / v, getZ() / v);
    }

    public final Float3 get(int index1, int index2, int index3) {
        return new Float3(get(index1), get(index2), get(index3));
    }

    public final Float3 minus(float v) {
        return new Float3(getX() - v, getY() - v, getZ() - v);
    }

    public final Float3 plus(float v) {
        return new Float3(getX() + v, getY() + v, getZ() + v);
    }

    public final Float3 times(float v) {
        return new Float3(getX() * v, getY() * v, getZ() * v);
    }

    public final void set(VectorComponent index1, VectorComponent index2, float v) {
        index1.getClass();
        index2.getClass();
        set(index1, v);
        set(index2, v);
    }

    public final void set(VectorComponent index1, VectorComponent index2, VectorComponent index3, float v) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        set(index1, v);
        set(index2, v);
        set(index3, v);
    }

    public final boolean equals(float v, float delta) {
        return hza.q(this, v) < delta && hza.s(this, v) < delta && hza.u(this, v) < delta;
    }

    public static /* synthetic */ boolean equals$default(Float3 float3, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return hza.q(float3, f) < f2 && hza.s(float3, f) < f2 && hza.u(float3, f) < f2;
    }

    public final boolean equals(Float3 v, float delta) {
        v.getClass();
        return hza.a(v, getX()) < delta && hza.m(v, getY()) < delta && hza.o(v, getZ()) < delta;
    }

    public final Float3 compareTo(float v, float delta) {
        float x = getX();
        float fCompare = Math.abs(x - v) < delta ? 0.0f : Float.compare(x, v);
        float y = getY();
        float fCompare2 = Math.abs(y - v) < delta ? 0.0f : Float.compare(y, v);
        float z = getZ();
        return new Float3(fCompare, fCompare2, Math.abs(z - v) >= delta ? Float.compare(z, v) : 0.0f);
    }

    public static /* synthetic */ Float3 compareTo$default(Float3 float3, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        float x = float3.getX();
        float fCompare = Math.abs(x - f) < f2 ? 0.0f : Float.compare(x, f);
        float y = float3.getY();
        float fCompare2 = Math.abs(y - f) < f2 ? 0.0f : Float.compare(y, f);
        float z = float3.getZ();
        return new Float3(fCompare, fCompare2, Math.abs(z - f) >= f2 ? Float.compare(z, f) : 0.0f);
    }
}
