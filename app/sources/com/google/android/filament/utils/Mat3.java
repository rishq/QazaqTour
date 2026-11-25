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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u0000 12\u00020\u0001:\u00011B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\tJ\u0011\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0086\u0002J\u0019\u0010\u0012\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0086\u0002J\u0011\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0017H\u0086\u0002J\u0019\u0010\u0012\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0014H\u0086\u0002J\u0019\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014H\u0086\u0002J!\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0015H\u0086\u0002J\u0019\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0003H\u0086\u0002J!\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0015H\u0086\u0002J\t\u0010\u001c\u001a\u00020\u0000H\u0086\u0002J\t\u0010\u001d\u001a\u00020\u0000H\u0086\u0002J\t\u0010\u001e\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0015H\u0086\u0002J\u0011\u0010 \u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0015H\u0086\u0002J\u0011\u0010!\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0015H\u0086\u0002J\u0011\u0010\"\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0015H\u0086\u0002J\u001b\u0010#\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00152\b\b\u0002\u0010$\u001a\u00020\u0015H\u0086\bJ\u001b\u0010%\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020\u00152\b\b\u0002\u0010$\u001a\u00020\u0015H\u0086\bJ\u0011\u0010!\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0086\u0002J\u001b\u0010#\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010$\u001a\u00020\u0015H\u0086\bJ\u001b\u0010%\u001a\u00020&2\u0006\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010$\u001a\u00020\u0015H\u0086\bJ\u0011\u0010!\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003H\u0086\u0002J\u0006\u0010'\u001a\u00020(J\b\u0010)\u001a\u00020*H\u0016J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J'\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\r¨\u00062"}, d2 = {"Lcom/google/android/filament/utils/Mat3;", "", "x", "Lcom/google/android/filament/utils/Float3;", "y", "z", "<init>", "(Lcom/google/android/filament/utils/Float3;Lcom/google/android/filament/utils/Float3;Lcom/google/android/filament/utils/Float3;)V", "m", "(Lcom/google/android/filament/utils/Mat3;)V", "getX", "()Lcom/google/android/filament/utils/Float3;", "setX", "(Lcom/google/android/filament/utils/Float3;)V", "getY", "setY", "getZ", "setZ", "get", "column", "", "", "row", "Lcom/google/android/filament/utils/MatrixColumn;", "invoke", "", "v", "set", "unaryMinus", "inc", "dec", "plus", "minus", "times", "div", "compareTo", "delta", "equals", "", "toFloatArray", "", "toString", "", "component1", "component2", "component3", "copy", "other", "hashCode", "Companion", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Mat3 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Float3 x;
    private Float3 y;
    private Float3 z;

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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ Mat3(Float3 float3, Float3 float4, Float3 float5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Float3(1.0f, 0.0f, 0.0f, 6, null) : float3, (i & 2) != 0 ? new Float3(0.0f, 1.0f, 0.0f, 5, null) : float4, (i & 4) != 0 ? new Float3(0.0f, 0.0f, 1.0f, 3, null) : float5);
    }

    public static /* synthetic */ Mat3 compareTo$default(Mat3 mat3, Mat3 mat4, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        mat4.getClass();
        Float3 x = mat3.getX();
        Float3 x2 = mat4.getX();
        float x3 = x.getX();
        float x4 = x2.getX();
        float fCompare = Math.abs(x3 - x4) < f ? 0.0f : Float.compare(x3, x4);
        float y = x.getY();
        float y2 = x2.getY();
        float fCompare2 = Math.abs(y - y2) < f ? 0.0f : Float.compare(y, y2);
        float z = x.getZ();
        float z2 = x2.getZ();
        Float3 float3 = new Float3(fCompare, fCompare2, Math.abs(z - z2) < f ? 0.0f : Float.compare(z, z2));
        Float3 y3 = mat3.getY();
        Float3 y4 = mat4.getY();
        float x5 = y3.getX();
        float x6 = y4.getX();
        float fCompare3 = Math.abs(x5 - x6) < f ? 0.0f : Float.compare(x5, x6);
        float y5 = y3.getY();
        float y6 = y4.getY();
        float fCompare4 = Math.abs(y5 - y6) < f ? 0.0f : Float.compare(y5, y6);
        float z3 = y3.getZ();
        float z4 = y4.getZ();
        Float3 float4 = new Float3(fCompare3, fCompare4, Math.abs(z3 - z4) < f ? 0.0f : Float.compare(z3, z4));
        Float3 z5 = mat3.getZ();
        Float3 z6 = mat4.getZ();
        float x7 = z5.getX();
        float x8 = z6.getX();
        float fCompare5 = Math.abs(x7 - x8) < f ? 0.0f : Float.compare(x7, x8);
        float y7 = z5.getY();
        float y8 = z6.getY();
        float fCompare6 = Math.abs(y7 - y8) < f ? 0.0f : Float.compare(y7, y8);
        float z7 = z5.getZ();
        float z8 = z6.getZ();
        return new Mat3(float3, float4, new Float3(fCompare5, fCompare6, Math.abs(z7 - z8) >= f ? Float.compare(z7, z8) : 0.0f));
    }

    public static /* synthetic */ Mat3 copy$default(Mat3 mat3, Float3 float3, Float3 float4, Float3 float5, int i, Object obj) {
        if ((i & 1) != 0) {
            float3 = mat3.x;
        }
        if ((i & 2) != 0) {
            float4 = mat3.y;
        }
        if ((i & 4) != 0) {
            float5 = mat3.z;
        }
        return mat3.copy(float3, float4, float5);
    }

    public static /* synthetic */ boolean equals$default(Mat3 mat3, Mat3 mat4, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        mat4.getClass();
        Float3 x = mat3.getX();
        Float3 x2 = mat4.getX();
        if (hza.a(x2, x.getX()) >= f || hza.m(x2, x.getY()) >= f || hza.o(x2, x.getZ()) >= f) {
            return false;
        }
        Float3 y = mat3.getY();
        Float3 y2 = mat4.getY();
        if (hza.a(y2, y.getX()) >= f || hza.m(y2, y.getY()) >= f || hza.o(y2, y.getZ()) >= f) {
            return false;
        }
        Float3 z = mat3.getZ();
        Float3 z2 = mat4.getZ();
        return hza.a(z2, z.getX()) < f && hza.m(z2, z.getY()) < f && hza.o(z2, z.getZ()) < f;
    }

    public final Mat3 compareTo(Mat3 m, float delta) {
        m.getClass();
        Float3 x = getX();
        Float3 x2 = m.getX();
        float x3 = x.getX();
        float x4 = x2.getX();
        float fCompare = Math.abs(x3 - x4) < delta ? 0.0f : Float.compare(x3, x4);
        float y = x.getY();
        float y2 = x2.getY();
        float fCompare2 = Math.abs(y - y2) < delta ? 0.0f : Float.compare(y, y2);
        float z = x.getZ();
        float z2 = x2.getZ();
        Float3 float3 = new Float3(fCompare, fCompare2, Math.abs(z - z2) < delta ? 0.0f : Float.compare(z, z2));
        Float3 y3 = getY();
        Float3 y4 = m.getY();
        float x5 = y3.getX();
        float x6 = y4.getX();
        float fCompare3 = Math.abs(x5 - x6) < delta ? 0.0f : Float.compare(x5, x6);
        float y5 = y3.getY();
        float y6 = y4.getY();
        float fCompare4 = Math.abs(y5 - y6) < delta ? 0.0f : Float.compare(y5, y6);
        float z3 = y3.getZ();
        float z4 = y4.getZ();
        Float3 float4 = new Float3(fCompare3, fCompare4, Math.abs(z3 - z4) < delta ? 0.0f : Float.compare(z3, z4));
        Float3 z5 = getZ();
        Float3 z6 = m.getZ();
        float x7 = z5.getX();
        float x8 = z6.getX();
        float fCompare5 = Math.abs(x7 - x8) < delta ? 0.0f : Float.compare(x7, x8);
        float y7 = z5.getY();
        float y8 = z6.getY();
        float fCompare6 = Math.abs(y7 - y8) < delta ? 0.0f : Float.compare(y7, y8);
        float z7 = z5.getZ();
        float z8 = z6.getZ();
        return new Mat3(float3, float4, new Float3(fCompare5, fCompare6, Math.abs(z7 - z8) >= delta ? Float.compare(z7, z8) : 0.0f));
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float3 getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float3 getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float3 getZ() {
        return this.z;
    }

    public final Mat3 copy(Float3 x, Float3 y, Float3 z) {
        x.getClass();
        y.getClass();
        z.getClass();
        return new Mat3(x, y, z);
    }

    public final Mat3 dec() {
        Float3 float3 = this.x;
        this.x = float3.dec();
        Float3 float4 = this.y;
        this.y = float4.dec();
        Float3 float5 = this.z;
        this.z = float5.dec();
        return new Mat3(float3, float4, float5);
    }

    public final Mat3 div(float v) {
        Float3 float3 = this.x;
        Float3 float4 = new Float3(float3.getX() / v, float3.getY() / v, float3.getZ() / v);
        Float3 float5 = this.y;
        Float3 float6 = new Float3(float5.getX() / v, float5.getY() / v, float5.getZ() / v);
        Float3 float7 = this.z;
        return new Mat3(float4, float6, new Float3(float7.getX() / v, float7.getY() / v, float7.getZ() / v));
    }

    public final boolean equals(Mat3 m, float delta) {
        m.getClass();
        Float3 x = getX();
        Float3 x2 = m.getX();
        if (hza.a(x2, x.getX()) >= delta || hza.m(x2, x.getY()) >= delta || hza.o(x2, x.getZ()) >= delta) {
            return false;
        }
        Float3 y = getY();
        Float3 y2 = m.getY();
        if (hza.a(y2, y.getX()) >= delta || hza.m(y2, y.getY()) >= delta || hza.o(y2, y.getZ()) >= delta) {
            return false;
        }
        Float3 z = getZ();
        Float3 z2 = m.getZ();
        return hza.a(z2, z.getX()) < delta && hza.m(z2, z.getY()) < delta && hza.o(z2, z.getZ()) < delta;
    }

    public final Float3 get(MatrixColumn column) {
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
        k530.l("column must be X, Y or Z");
        return null;
    }

    public final Float3 getX() {
        return this.x;
    }

    public final Float3 getY() {
        return this.y;
    }

    public final Float3 getZ() {
        return this.z;
    }

    public int hashCode() {
        return this.z.hashCode() + ((this.y.hashCode() + (this.x.hashCode() * 31)) * 31);
    }

    public final Mat3 inc() {
        Float3 float3 = this.x;
        this.x = float3.inc();
        Float3 float4 = this.y;
        this.y = float4.inc();
        Float3 float5 = this.z;
        this.z = float5.inc();
        return new Mat3(float3, float4, float5);
    }

    public final float invoke(int row, int column) {
        return get(column - 1).get(row - 1);
    }

    public final Mat3 minus(float v) {
        Float3 float3 = this.x;
        Float3 float4 = new Float3(float3.getX() - v, float3.getY() - v, float3.getZ() - v);
        Float3 float5 = this.y;
        Float3 float6 = new Float3(float5.getX() - v, float5.getY() - v, float5.getZ() - v);
        Float3 float7 = this.z;
        return new Mat3(float4, float6, new Float3(float7.getX() - v, float7.getY() - v, float7.getZ() - v));
    }

    public final Mat3 plus(float v) {
        Float3 float3 = this.x;
        Float3 float4 = new Float3(float3.getX() + v, float3.getY() + v, float3.getZ() + v);
        Float3 float5 = this.y;
        Float3 float6 = new Float3(float5.getX() + v, float5.getY() + v, float5.getZ() + v);
        Float3 float7 = this.z;
        return new Mat3(float4, float6, new Float3(float7.getX() + v, float7.getY() + v, float7.getZ() + v));
    }

    public final void set(int column, Float3 v) {
        v.getClass();
        Float3 float3 = get(column);
        float3.setX(v.getX());
        float3.setY(v.getY());
        float3.setZ(v.getZ());
    }

    public final void setX(Float3 float3) {
        float3.getClass();
        this.x = float3;
    }

    public final void setY(Float3 float3) {
        float3.getClass();
        this.y = float3;
    }

    public final void setZ(Float3 float3) {
        float3.getClass();
        this.z = float3;
    }

    public final Mat3 times(Mat3 m) {
        m.getClass();
        float x = m.x.getX() * this.x.getX();
        float fA = coi.a(m.x, this.y.getX(), x);
        float fX = coi.x(m.x, this.z.getX(), fA);
        float x2 = m.x.getX() * this.x.getY();
        float fA2 = coi.a(m.x, this.y.getY(), x2);
        float fX2 = coi.x(m.x, this.z.getY(), fA2);
        float x3 = m.x.getX() * this.x.getZ();
        float fA3 = coi.a(m.x, this.y.getZ(), x3);
        Float3 float3 = new Float3(fX, fX2, coi.x(m.x, this.z.getZ(), fA3));
        float x4 = m.y.getX() * this.x.getX();
        float fA4 = coi.a(m.y, this.y.getX(), x4);
        float fX3 = coi.x(m.y, this.z.getX(), fA4);
        float x5 = m.y.getX() * this.x.getY();
        float fA5 = coi.a(m.y, this.y.getY(), x5);
        float fX4 = coi.x(m.y, this.z.getY(), fA5);
        float x6 = m.y.getX() * this.x.getZ();
        float fA6 = coi.a(m.y, this.y.getZ(), x6);
        Float3 float4 = new Float3(fX3, fX4, coi.x(m.y, this.z.getZ(), fA6));
        float x7 = m.z.getX() * this.x.getX();
        float fA7 = coi.a(m.z, this.y.getX(), x7);
        float fX5 = coi.x(m.z, this.z.getX(), fA7);
        float x8 = m.z.getX() * this.x.getY();
        float fA8 = coi.a(m.z, this.y.getY(), x8);
        float fX6 = coi.x(m.z, this.z.getY(), fA8);
        float x9 = m.z.getX() * this.x.getZ();
        float fA9 = coi.a(m.z, this.y.getZ(), x9);
        return new Mat3(float3, float4, new Float3(fX5, fX6, coi.x(m.z, this.z.getZ(), fA9)));
    }

    public final float[] toFloatArray() {
        return new float[]{this.x.getX(), this.y.getX(), this.z.getX(), this.x.getY(), this.y.getY(), this.z.getY(), this.x.getZ(), this.y.getZ(), this.z.getZ()};
    }

    public String toString() {
        float x = this.x.getX();
        float x2 = this.y.getX();
        float x3 = this.z.getX();
        float y = this.x.getY();
        float y2 = this.y.getY();
        float y3 = this.z.getY();
        float z = this.x.getZ();
        float z2 = this.y.getZ();
        float z3 = this.z.getZ();
        StringBuilder sbU = rr4.u("\n            |", x, ServerSentEventKt.SPACE, x2, ServerSentEventKt.SPACE);
        sbU.append(x3);
        sbU.append("|\n            |");
        sbU.append(y);
        sbU.append(ServerSentEventKt.SPACE);
        sbU.append(y2);
        sbU.append(ServerSentEventKt.SPACE);
        sbU.append(y3);
        sbU.append("|\n            |");
        sbU.append(z);
        sbU.append(ServerSentEventKt.SPACE);
        sbU.append(z2);
        sbU.append(ServerSentEventKt.SPACE);
        sbU.append(z3);
        sbU.append("|\n            ");
        return ndx.c(sbU.toString());
    }

    public final Mat3 unaryMinus() {
        return new Mat3(this.x.unaryMinus(), this.y.unaryMinus(), this.z.unaryMinus());
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00020\u0007\"\u00020\bJ\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Lcom/google/android/filament/utils/Mat3$Companion;", "", "<init>", "()V", "of", "Lcom/google/android/filament/utils/Mat3;", "a", "", "", "identity", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Mat3 identity() {
            return new Mat3(null, null, null, 7, null);
        }

        public final Mat3 of(float... a) {
            a.getClass();
            if (a.length >= 9) {
                return new Mat3(new Float3(a[0], a[3], a[6]), new Float3(a[1], a[4], a[7]), new Float3(a[2], a[5], a[8]));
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

    public final Float3 get(int column) {
        if (column == 0) {
            return this.x;
        }
        if (column == 1) {
            return this.y;
        }
        if (column == 2) {
            return this.z;
        }
        k530.l("column must be in 0..2");
        return null;
    }

    public final float get(MatrixColumn column, int row) {
        column.getClass();
        return get(column).get(row);
    }

    public Mat3(Float3 float3, Float3 float4, Float3 float5) {
        float3.getClass();
        float4.getClass();
        float5.getClass();
        this.x = float3;
        this.y = float4;
        this.z = float5;
    }

    public Mat3() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Mat3(Mat3 mat3) {
        this(Float3.copy$default(mat3.x, 0.0f, 0.0f, 0.0f, 7, null), Float3.copy$default(mat3.y, 0.0f, 0.0f, 0.0f, 7, null), Float3.copy$default(mat3.z, 0.0f, 0.0f, 0.0f, 7, null));
        mat3.getClass();
    }

    public final boolean equals(float v, float delta) {
        Float3 x = getX();
        if (hza.q(x, v) >= delta || hza.s(x, v) >= delta || hza.u(x, v) >= delta) {
            return false;
        }
        Float3 y = getY();
        if (hza.q(y, v) >= delta || hza.s(y, v) >= delta || hza.u(y, v) >= delta) {
            return false;
        }
        Float3 z = getZ();
        return hza.q(z, v) < delta && hza.s(z, v) < delta && hza.u(z, v) < delta;
    }

    public static /* synthetic */ boolean equals$default(Mat3 mat3, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        Float3 x = mat3.getX();
        if (hza.q(x, f) >= f2 || hza.s(x, f) >= f2 || hza.u(x, f) >= f2) {
            return false;
        }
        Float3 y = mat3.getY();
        if (hza.q(y, f) >= f2 || hza.s(y, f) >= f2 || hza.u(y, f) >= f2) {
            return false;
        }
        Float3 z = mat3.getZ();
        return hza.q(z, f) < f2 && hza.s(z, f) < f2 && hza.u(z, f) < f2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Mat3)) {
            return false;
        }
        Mat3 mat3 = (Mat3) other;
        return Intrinsics.f(this.x, mat3.x) && Intrinsics.f(this.y, mat3.y) && Intrinsics.f(this.z, mat3.z);
    }

    public final Mat3 compareTo(float v, float delta) {
        Float3 x = getX();
        float x2 = x.getX();
        float fCompare = Math.abs(x2 - v) < delta ? 0.0f : Float.compare(x2, v);
        float y = x.getY();
        float fCompare2 = Math.abs(y - v) < delta ? 0.0f : Float.compare(y, v);
        float z = x.getZ();
        Float3 float3 = new Float3(fCompare, fCompare2, Math.abs(z - v) < delta ? 0.0f : Float.compare(z, v));
        Float3 y2 = getY();
        float x3 = y2.getX();
        float fCompare3 = Math.abs(x3 - v) < delta ? 0.0f : Float.compare(x3, v);
        float y3 = y2.getY();
        float fCompare4 = Math.abs(y3 - v) < delta ? 0.0f : Float.compare(y3, v);
        float z2 = y2.getZ();
        Float3 float4 = new Float3(fCompare3, fCompare4, Math.abs(z2 - v) < delta ? 0.0f : Float.compare(z2, v));
        Float3 z3 = getZ();
        float x4 = z3.getX();
        float fCompare5 = Math.abs(x4 - v) < delta ? 0.0f : Float.compare(x4, v);
        float y4 = z3.getY();
        float fCompare6 = Math.abs(y4 - v) < delta ? 0.0f : Float.compare(y4, v);
        float z4 = z3.getZ();
        return new Mat3(float3, float4, new Float3(fCompare5, fCompare6, Math.abs(z4 - v) >= delta ? Float.compare(z4, v) : 0.0f));
    }

    public static /* synthetic */ Mat3 compareTo$default(Mat3 mat3, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        Float3 x = mat3.getX();
        float x2 = x.getX();
        float fCompare = Math.abs(x2 - f) < f2 ? 0.0f : Float.compare(x2, f);
        float y = x.getY();
        float fCompare2 = Math.abs(y - f) < f2 ? 0.0f : Float.compare(y, f);
        float z = x.getZ();
        Float3 float3 = new Float3(fCompare, fCompare2, Math.abs(z - f) < f2 ? 0.0f : Float.compare(z, f));
        Float3 y2 = mat3.getY();
        float x3 = y2.getX();
        float fCompare3 = Math.abs(x3 - f) < f2 ? 0.0f : Float.compare(x3, f);
        float y3 = y2.getY();
        float fCompare4 = Math.abs(y3 - f) < f2 ? 0.0f : Float.compare(y3, f);
        float z2 = y2.getZ();
        Float3 float4 = new Float3(fCompare3, fCompare4, Math.abs(z2 - f) < f2 ? 0.0f : Float.compare(z2, f));
        Float3 z3 = mat3.getZ();
        float x4 = z3.getX();
        float fCompare5 = Math.abs(x4 - f) < f2 ? 0.0f : Float.compare(x4, f);
        float y4 = z3.getY();
        float fCompare6 = Math.abs(y4 - f) < f2 ? 0.0f : Float.compare(y4, f);
        float z4 = z3.getZ();
        return new Mat3(float3, float4, new Float3(fCompare5, fCompare6, Math.abs(z4 - f) >= f2 ? Float.compare(z4, f) : 0.0f));
    }

    public final Mat3 times(float v) {
        Float3 float3 = this.x;
        Float3 float4 = new Float3(float3.getX() * v, float3.getY() * v, float3.getZ() * v);
        Float3 float5 = this.y;
        Float3 float6 = new Float3(float5.getX() * v, float5.getY() * v, float5.getZ() * v);
        Float3 float7 = this.z;
        return new Mat3(float4, float6, new Float3(float7.getX() * v, float7.getY() * v, float7.getZ() * v));
    }

    public final Float3 times(Float3 v) {
        v.getClass();
        return new Float3(coi.x(v, this.z.getX(), coi.a(v, this.y.getX(), v.getX() * this.x.getX())), coi.x(v, this.z.getY(), coi.a(v, this.y.getY(), v.getX() * this.x.getY())), coi.x(v, this.z.getZ(), coi.a(v, this.y.getZ(), v.getX() * this.x.getZ())));
    }
}
