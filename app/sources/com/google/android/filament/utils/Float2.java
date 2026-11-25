package com.google.android.filament.utils;

import defpackage.k530;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\tJ\u0011\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(H\u0086\u0002J\u0019\u0010&\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0086\u0002J\u0011\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020+H\u0086\u0002J\u0019\u0010&\u001a\u00020\u00002\u0006\u0010)\u001a\u00020+2\u0006\u0010*\u001a\u00020+H\u0086\u0002J\u0011\u0010,\u001a\u00020\u00032\u0006\u0010'\u001a\u00020+H\u0086\nJ\u0019\u0010-\u001a\u00020.2\u0006\u0010'\u001a\u00020+2\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\u0002J!\u0010-\u001a\u00020.2\u0006\u0010)\u001a\u00020+2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\u0002J\u0019\u0010-\u001a\u00020.2\u0006\u0010'\u001a\u00020(2\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\u0002J!\u0010-\u001a\u00020.2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\u0002J\t\u0010/\u001a\u00020\u0000H\u0086\u0002J\t\u00100\u001a\u00020\u0000H\u0086\u0002J\t\u00101\u001a\u00020\u0000H\u0086\u0002J\u0011\u00102\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\nJ\u0011\u00103\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\nJ\u0011\u00104\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\nJ\u0011\u00105\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\nJ\u001b\u00106\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u00107\u001a\u00020\u0003H\u0086\bJ\u001b\u00108\u001a\u0002092\u0006\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u00107\u001a\u00020\u0003H\u0086\bJ\u0011\u00102\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\nJ\u0011\u00103\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\nJ\u0011\u00104\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\nJ\u0011\u00105\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\nJ\u001b\u00106\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u00107\u001a\u00020\u0003H\u0086\bJ\u001b\u00108\u001a\u0002092\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u00107\u001a\u00020\u0003H\u0086\bJ \u0010:\u001a\u00020\u00002\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030<H\u0086\bø\u0001\u0000J\u0006\u0010=\u001a\u00020>J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u001d\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u00108\u001a\u0002092\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010C\u001a\u00020+HÖ\u0001J\t\u0010D\u001a\u00020EHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000b\"\u0004\b\u000e\u0010\bR&\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\bR&\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\bR&\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u000b\"\u0004\b\u0018\u0010\bR&\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\bR&\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\tR&\u0010 \u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010\tR&\u0010#\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010\u001e\"\u0004\b%\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006F"}, d2 = {"Lcom/google/android/filament/utils/Float2;", "", "x", "", "y", "<init>", "(FF)V", "v", "(F)V", "(Lcom/google/android/filament/utils/Float2;)V", "getX", "()F", "setX", "getY", "setY", "value", "r", "getR", "setR", "g", "getG", "setG", "s", "getS", "setS", "t", "getT", "setT", "xy", "getXy", "()Lcom/google/android/filament/utils/Float2;", "setXy", "rg", "getRg", "setRg", "st", "getSt", "setSt", "get", "index", "Lcom/google/android/filament/utils/VectorComponent;", "index1", "index2", "", "invoke", "set", "", "unaryMinus", "inc", "dec", "plus", "minus", "times", "div", "compareTo", "delta", "equals", "", "transform", "block", "Lkotlin/Function1;", "toFloatArray", "", "component1", "component2", "copy", "other", "hashCode", "toString", "", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Float2 {
    private float x;
    private float y;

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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ Float2(float f, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2);
    }

    public static /* synthetic */ Float2 compareTo$default(Float2 float2, Float2 float3, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        float3.getClass();
        float x = float2.getX();
        float x2 = float3.getX();
        float fCompare = Math.abs(x - x2) < f ? 0.0f : Float.compare(x, x2);
        float y = float2.getY();
        float y2 = float3.getY();
        return new Float2(fCompare, Math.abs(y - y2) >= f ? Float.compare(y, y2) : 0.0f);
    }

    public static /* synthetic */ Float2 copy$default(Float2 float2, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = float2.x;
        }
        if ((i & 2) != 0) {
            f2 = float2.y;
        }
        return float2.copy(f, f2);
    }

    public static /* synthetic */ boolean equals$default(Float2 float2, Float2 float3, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        float3.getClass();
        return Math.abs(float2.getX() - float3.getX()) < f && Math.abs(float2.getY() - float3.getY()) < f;
    }

    public final Float2 compareTo(Float2 v, float delta) {
        v.getClass();
        float x = getX();
        float x2 = v.getX();
        float fCompare = Math.abs(x - x2) < delta ? 0.0f : Float.compare(x, x2);
        float y = getY();
        float y2 = v.getY();
        return new Float2(fCompare, Math.abs(y - y2) >= delta ? Float.compare(y, y2) : 0.0f);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getY() {
        return this.y;
    }

    public final Float2 copy(float x, float y) {
        return new Float2(x, y);
    }

    public final Float2 dec() {
        float f = this.x;
        this.x = f - 1.0f;
        float f2 = this.y;
        this.y = (-1.0f) + f2;
        return new Float2(f, f2);
    }

    public final Float2 div(Float2 v) {
        v.getClass();
        return new Float2(getX() / v.getX(), getY() / v.getY());
    }

    public final boolean equals(Float2 v, float delta) {
        v.getClass();
        return Math.abs(getX() - v.getX()) < delta && Math.abs(getY() - v.getY()) < delta;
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
            default:
                k530.l("index must be X, Y, R, G, S or T");
                return 0.0f;
        }
    }

    public final float getG() {
        return getY();
    }

    public final float getR() {
        return getX();
    }

    public final Float2 getRg() {
        return new Float2(getX(), getY());
    }

    public final float getS() {
        return getX();
    }

    public final Float2 getSt() {
        return new Float2(getX(), getY());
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

    public final float getY() {
        return this.y;
    }

    public int hashCode() {
        return Float.hashCode(this.y) + (Float.hashCode(this.x) * 31);
    }

    public final Float2 inc() {
        float f = this.x;
        this.x = f + 1.0f;
        float f2 = this.y;
        this.y = 1.0f + f2;
        return new Float2(f, f2);
    }

    public final float invoke(int index) {
        return get(index - 1);
    }

    public final Float2 minus(Float2 v) {
        v.getClass();
        return new Float2(getX() - v.getX(), getY() - v.getY());
    }

    public final Float2 plus(Float2 v) {
        v.getClass();
        return new Float2(v.getX() + getX(), v.getY() + getY());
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
            default:
                k530.l("index must be X, Y, R, G, S or T");
                break;
        }
    }

    public final void setG(float f) {
        setY(f);
    }

    public final void setR(float f) {
        setX(f);
    }

    public final void setRg(Float2 float2) {
        float2.getClass();
        setX(float2.getX());
        setY(float2.getY());
    }

    public final void setS(float f) {
        setX(f);
    }

    public final void setSt(Float2 float2) {
        float2.getClass();
        setX(float2.getX());
        setY(float2.getY());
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

    public final void setY(float f) {
        this.y = f;
    }

    public final Float2 times(Float2 v) {
        v.getClass();
        return new Float2(v.getX() * getX(), v.getY() * getY());
    }

    public final float[] toFloatArray() {
        return new float[]{this.x, this.y};
    }

    public String toString() {
        return "Float2(x=" + this.x + ", y=" + this.y + ")";
    }

    public final Float2 transform(Function1<? super Float, Float> block) {
        block.getClass();
        setX(((Number) block.invoke(Float.valueOf(getX()))).floatValue());
        setY(((Number) block.invoke(Float.valueOf(getY()))).floatValue());
        return this;
    }

    public final Float2 unaryMinus() {
        return new Float2(-this.x, -this.y);
    }

    public Float2(float f, float f2) {
        this.x = f;
        this.y = f2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Float2() {
        float f = 0.0f;
        this(f, f, 3, null);
    }

    public Float2(float f) {
        this(f, f);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Float2(Float2 float2) {
        this(float2.x, float2.y);
        float2.getClass();
    }

    public final void set(int index1, int index2, float v) {
        set(index1, v);
        set(index2, v);
    }

    public final Float2 div(float v) {
        return new Float2(getX() / v, getY() / v);
    }

    public final Float2 minus(float v) {
        return new Float2(getX() - v, getY() - v);
    }

    public final Float2 plus(float v) {
        return new Float2(getX() + v, getY() + v);
    }

    public final Float2 times(float v) {
        return new Float2(getX() * v, getY() * v);
    }

    public final Float2 get(VectorComponent index1, VectorComponent index2) {
        index1.getClass();
        index2.getClass();
        return new Float2(get(index1), get(index2));
    }

    public final void set(int index, float v) {
        if (index == 0) {
            this.x = v;
        } else if (index == 1) {
            this.y = v;
        } else {
            k530.l("index must be in 0..1");
        }
    }

    public final float get(int index) {
        if (index == 0) {
            return this.x;
        }
        if (index == 1) {
            return this.y;
        }
        k530.l("index must be in 0..1");
        return 0.0f;
    }

    public final void set(VectorComponent index1, VectorComponent index2, float v) {
        index1.getClass();
        index2.getClass();
        set(index1, v);
        set(index2, v);
    }

    public final Float2 get(int index1, int index2) {
        return new Float2(get(index1), get(index2));
    }

    public final boolean equals(float v, float delta) {
        return Math.abs(getX() - v) < delta && Math.abs(getY() - v) < delta;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Float2)) {
            return false;
        }
        Float2 float2 = (Float2) other;
        return Float.compare(this.x, float2.x) == 0 && Float.compare(this.y, float2.y) == 0;
    }

    public static /* synthetic */ boolean equals$default(Float2 float2, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return Math.abs(float2.getX() - f) < f2 && Math.abs(float2.getY() - f) < f2;
    }

    public final Float2 compareTo(float v, float delta) {
        float x = getX();
        float fCompare = Math.abs(x - v) < delta ? 0.0f : Float.compare(x, v);
        float y = getY();
        return new Float2(fCompare, Math.abs(y - v) >= delta ? Float.compare(y, v) : 0.0f);
    }

    public static /* synthetic */ Float2 compareTo$default(Float2 float2, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        float x = float2.getX();
        float fCompare = Math.abs(x - f) < f2 ? 0.0f : Float.compare(x, f);
        float y = float2.getY();
        return new Float2(fCompare, Math.abs(y - f) >= f2 ? Float.compare(y, f) : 0.0f);
    }
}
