package com.google.android.filament.utils;

import defpackage.k530;
import defpackage.ndx;
import defpackage.rr4;
import io.ktor.sse.ServerSentEventKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001-B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\bJ\u0011\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u0086\u0002J\u0019\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0086\u0002J\u0011\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0014H\u0086\u0002J\u0019\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0011H\u0086\u0002J\u0019\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011H\u0086\u0002J!\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0012H\u0086\u0002J\u0019\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0003H\u0086\u0002J!\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0012H\u0086\u0002J\t\u0010\u0019\u001a\u00020\u0000H\u0086\u0002J\t\u0010\u001a\u001a\u00020\u0000H\u0086\u0002J\t\u0010\u001b\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0012H\u0086\u0002J\u0011\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0012H\u0086\u0002J\u0011\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0012H\u0086\u0002J\u0011\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0012H\u0086\u0002J\u001b\u0010 \u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020\u0012H\u0086\bJ\u001b\u0010\"\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020\u0012H\u0086\bJ\u0011\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\u0002J\u001b\u0010 \u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u0012H\u0086\bJ\u001b\u0010\"\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u0012H\u0086\bJ\u0011\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0086\u0002J\u0006\u0010$\u001a\u00020%J\b\u0010&\u001a\u00020'H\u0016J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u001d\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0011HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\f¨\u0006."}, d2 = {"Lcom/google/android/filament/utils/Mat2;", "", "x", "Lcom/google/android/filament/utils/Float2;", "y", "<init>", "(Lcom/google/android/filament/utils/Float2;Lcom/google/android/filament/utils/Float2;)V", "m", "(Lcom/google/android/filament/utils/Mat2;)V", "getX", "()Lcom/google/android/filament/utils/Float2;", "setX", "(Lcom/google/android/filament/utils/Float2;)V", "getY", "setY", "get", "column", "", "", "row", "Lcom/google/android/filament/utils/MatrixColumn;", "invoke", "", "v", "set", "unaryMinus", "inc", "dec", "plus", "minus", "times", "div", "compareTo", "delta", "equals", "", "toFloatArray", "", "toString", "", "component1", "component2", "copy", "other", "hashCode", "Companion", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Mat2 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Float2 x;
    private Float2 y;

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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ Mat2(Float2 float2, Float2 float3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Float2(1.0f, 0.0f, 2, null) : float2, (i & 2) != 0 ? new Float2(0.0f, 1.0f, 1, null) : float3);
    }

    public static /* synthetic */ Mat2 compareTo$default(Mat2 mat2, Mat2 mat3, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        mat3.getClass();
        Float2 x = mat2.getX();
        Float2 x2 = mat3.getX();
        float x3 = x.getX();
        float x4 = x2.getX();
        float fCompare = Math.abs(x3 - x4) < f ? 0.0f : Float.compare(x3, x4);
        float y = x.getY();
        float y2 = x2.getY();
        Float2 float2 = new Float2(fCompare, Math.abs(y - y2) < f ? 0.0f : Float.compare(y, y2));
        Float2 y3 = mat2.getY();
        Float2 y4 = mat3.getY();
        float x5 = y3.getX();
        float x6 = y4.getX();
        float fCompare2 = Math.abs(x5 - x6) < f ? 0.0f : Float.compare(x5, x6);
        float y5 = y3.getY();
        float y6 = y4.getY();
        return new Mat2(float2, new Float2(fCompare2, Math.abs(y5 - y6) >= f ? Float.compare(y5, y6) : 0.0f));
    }

    public static /* synthetic */ Mat2 copy$default(Mat2 mat2, Float2 float2, Float2 float3, int i, Object obj) {
        if ((i & 1) != 0) {
            float2 = mat2.x;
        }
        if ((i & 2) != 0) {
            float3 = mat2.y;
        }
        return mat2.copy(float2, float3);
    }

    public static /* synthetic */ boolean equals$default(Mat2 mat2, Mat2 mat3, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        mat3.getClass();
        Float2 x = mat2.getX();
        Float2 x2 = mat3.getX();
        if (Math.abs(x.getX() - x2.getX()) >= f || Math.abs(x.getY() - x2.getY()) >= f) {
            return false;
        }
        Float2 y = mat2.getY();
        Float2 y2 = mat3.getY();
        return Math.abs(y.getX() - y2.getX()) < f && Math.abs(y.getY() - y2.getY()) < f;
    }

    public final Mat2 compareTo(Mat2 m, float delta) {
        m.getClass();
        Float2 x = getX();
        Float2 x2 = m.getX();
        float x3 = x.getX();
        float x4 = x2.getX();
        float fCompare = Math.abs(x3 - x4) < delta ? 0.0f : Float.compare(x3, x4);
        float y = x.getY();
        float y2 = x2.getY();
        Float2 float2 = new Float2(fCompare, Math.abs(y - y2) < delta ? 0.0f : Float.compare(y, y2));
        Float2 y3 = getY();
        Float2 y4 = m.getY();
        float x5 = y3.getX();
        float x6 = y4.getX();
        float fCompare2 = Math.abs(x5 - x6) < delta ? 0.0f : Float.compare(x5, x6);
        float y5 = y3.getY();
        float y6 = y4.getY();
        return new Mat2(float2, new Float2(fCompare2, Math.abs(y5 - y6) >= delta ? Float.compare(y5, y6) : 0.0f));
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float2 getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float2 getY() {
        return this.y;
    }

    public final Mat2 copy(Float2 x, Float2 y) {
        x.getClass();
        y.getClass();
        return new Mat2(x, y);
    }

    public final Mat2 dec() {
        Float2 float2 = this.x;
        this.x = float2.dec();
        Float2 float3 = this.y;
        this.y = float3.dec();
        return new Mat2(float2, float3);
    }

    public final Mat2 div(float v) {
        Float2 float2 = this.x;
        Float2 float3 = new Float2(float2.getX() / v, float2.getY() / v);
        Float2 float4 = this.y;
        return new Mat2(float3, new Float2(float4.getX() / v, float4.getY() / v));
    }

    public final boolean equals(Mat2 m, float delta) {
        m.getClass();
        Float2 x = getX();
        Float2 x2 = m.getX();
        if (Math.abs(x.getX() - x2.getX()) >= delta || Math.abs(x.getY() - x2.getY()) >= delta) {
            return false;
        }
        Float2 y = getY();
        Float2 y2 = m.getY();
        return Math.abs(y.getX() - y2.getX()) < delta && Math.abs(y.getY() - y2.getY()) < delta;
    }

    public final Float2 get(MatrixColumn column) {
        column.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[column.ordinal()];
        if (i == 1) {
            return this.x;
        }
        if (i == 2) {
            return this.y;
        }
        k530.l("column must be X or Y");
        return null;
    }

    public final Float2 getX() {
        return this.x;
    }

    public final Float2 getY() {
        return this.y;
    }

    public int hashCode() {
        return this.y.hashCode() + (this.x.hashCode() * 31);
    }

    public final Mat2 inc() {
        Float2 float2 = this.x;
        this.x = float2.inc();
        Float2 float3 = this.y;
        this.y = float3.inc();
        return new Mat2(float2, float3);
    }

    public final float invoke(int row, int column) {
        return get(column - 1).get(row - 1);
    }

    public final Mat2 minus(float v) {
        Float2 float2 = this.x;
        Float2 float3 = new Float2(float2.getX() - v, float2.getY() - v);
        Float2 float4 = this.y;
        return new Mat2(float3, new Float2(float4.getX() - v, float4.getY() - v));
    }

    public final Mat2 plus(float v) {
        Float2 float2 = this.x;
        Float2 float3 = new Float2(float2.getX() + v, float2.getY() + v);
        Float2 float4 = this.y;
        return new Mat2(float3, new Float2(float4.getX() + v, float4.getY() + v));
    }

    public final void set(int column, Float2 v) {
        v.getClass();
        Float2 float2 = get(column);
        float2.setX(v.getX());
        float2.setY(v.getY());
    }

    public final void setX(Float2 float2) {
        float2.getClass();
        this.x = float2;
    }

    public final void setY(Float2 float2) {
        float2.getClass();
        this.y = float2;
    }

    public final Mat2 times(Mat2 m) {
        m.getClass();
        return new Mat2(new Float2((m.x.getY() * this.y.getX()) + (m.x.getX() * this.x.getX()), (m.x.getY() * this.y.getY()) + (m.x.getX() * this.x.getY())), new Float2((m.y.getY() * this.y.getX()) + (m.y.getX() * this.x.getX()), (m.y.getY() * this.y.getY()) + (m.y.getX() * this.x.getY())));
    }

    public final float[] toFloatArray() {
        return new float[]{this.x.getX(), this.y.getX(), this.x.getY(), this.y.getY()};
    }

    public String toString() {
        float x = this.x.getX();
        float x2 = this.y.getX();
        float y = this.x.getY();
        float y2 = this.y.getY();
        StringBuilder sbU = rr4.u("\n            |", x, ServerSentEventKt.SPACE, x2, "|\n            |");
        sbU.append(y);
        sbU.append(ServerSentEventKt.SPACE);
        sbU.append(y2);
        sbU.append("|\n            ");
        return ndx.c(sbU.toString());
    }

    public final Mat2 unaryMinus() {
        return new Mat2(this.x.unaryMinus(), this.y.unaryMinus());
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00020\u0007\"\u00020\bJ\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Lcom/google/android/filament/utils/Mat2$Companion;", "", "<init>", "()V", "of", "Lcom/google/android/filament/utils/Mat2;", "a", "", "", "identity", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Mat2 identity() {
            return new Mat2(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public final Mat2 of(float... a) {
            a.getClass();
            if (a.length >= 4) {
                return new Mat2(new Float2(a[0], a[2]), new Float2(a[1], a[3]));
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

    public Mat2(Float2 float2, Float2 float3) {
        float2.getClass();
        float3.getClass();
        this.x = float2;
        this.y = float3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Mat2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final float get(int column, int row) {
        return get(column).get(row);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Mat2(Mat2 mat2) {
        this(Float2.copy$default(mat2.x, 0.0f, 0.0f, 3, null), Float2.copy$default(mat2.y, 0.0f, 0.0f, 3, null));
        mat2.getClass();
    }

    public final Float2 get(int column) {
        if (column == 0) {
            return this.x;
        }
        if (column == 1) {
            return this.y;
        }
        k530.l("column must be in 0..1");
        return null;
    }

    public final float get(MatrixColumn column, int row) {
        column.getClass();
        return get(column).get(row);
    }

    public final boolean equals(float v, float delta) {
        Float2 x = getX();
        if (Math.abs(x.getX() - v) >= delta || Math.abs(x.getY() - v) >= delta) {
            return false;
        }
        Float2 y = getY();
        return Math.abs(y.getX() - v) < delta && Math.abs(y.getY() - v) < delta;
    }

    public static /* synthetic */ boolean equals$default(Mat2 mat2, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        Float2 x = mat2.getX();
        if (Math.abs(x.getX() - f) >= f2 || Math.abs(x.getY() - f) >= f2) {
            return false;
        }
        Float2 y = mat2.getY();
        return Math.abs(y.getX() - f) < f2 && Math.abs(y.getY() - f) < f2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Mat2)) {
            return false;
        }
        Mat2 mat2 = (Mat2) other;
        return Intrinsics.f(this.x, mat2.x) && Intrinsics.f(this.y, mat2.y);
    }

    public final Mat2 times(float v) {
        Float2 float2 = this.x;
        Float2 float3 = new Float2(float2.getX() * v, float2.getY() * v);
        Float2 float4 = this.y;
        return new Mat2(float3, new Float2(float4.getX() * v, float4.getY() * v));
    }

    public final Float2 times(Float2 v) {
        v.getClass();
        return new Float2((v.getY() * this.y.getX()) + (v.getX() * this.x.getX()), (v.getY() * this.y.getY()) + (v.getX() * this.x.getY()));
    }

    public final Mat2 compareTo(float v, float delta) {
        Float2 x = getX();
        float x2 = x.getX();
        float fCompare = Math.abs(x2 - v) < delta ? 0.0f : Float.compare(x2, v);
        float y = x.getY();
        Float2 float2 = new Float2(fCompare, Math.abs(y - v) < delta ? 0.0f : Float.compare(y, v));
        Float2 y2 = getY();
        float x3 = y2.getX();
        float fCompare2 = Math.abs(x3 - v) < delta ? 0.0f : Float.compare(x3, v);
        float y3 = y2.getY();
        return new Mat2(float2, new Float2(fCompare2, Math.abs(y3 - v) >= delta ? Float.compare(y3, v) : 0.0f));
    }

    public static /* synthetic */ Mat2 compareTo$default(Mat2 mat2, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        Float2 x = mat2.getX();
        float x2 = x.getX();
        float fCompare = Math.abs(x2 - f) < f2 ? 0.0f : Float.compare(x2, f);
        float y = x.getY();
        Float2 float2 = new Float2(fCompare, Math.abs(y - f) < f2 ? 0.0f : Float.compare(y, f));
        Float2 y2 = mat2.getY();
        float x3 = y2.getX();
        float fCompare2 = Math.abs(x3 - f) < f2 ? 0.0f : Float.compare(x3, f);
        float y3 = y2.getY();
        return new Mat2(float2, new Float2(fCompare2, Math.abs(y3 - f) >= f2 ? Float.compare(y3, f) : 0.0f));
    }
}
