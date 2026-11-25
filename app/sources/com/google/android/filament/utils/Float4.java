package com.google.android.filament.utils;

import defpackage.h18;
import defpackage.hza;
import defpackage.k530;
import defpackage.rr4;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bF\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\nB%\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\fB\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\r\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u000fJ\u0011\u0010R\u001a\u00020\u00032\u0006\u0010S\u001a\u00020TH\u0086\u0002J\u0019\u0010R\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020TH\u0086\u0002J!\u0010R\u001a\u00020\r2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020T2\u0006\u0010W\u001a\u00020TH\u0086\u0002J)\u0010R\u001a\u00020\u00002\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020T2\u0006\u0010W\u001a\u00020T2\u0006\u0010X\u001a\u00020TH\u0086\u0002J\u0011\u0010R\u001a\u00020\u00032\u0006\u0010S\u001a\u00020YH\u0086\u0002J\u0019\u0010R\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020Y2\u0006\u0010V\u001a\u00020YH\u0086\u0002J!\u0010R\u001a\u00020\r2\u0006\u0010U\u001a\u00020Y2\u0006\u0010V\u001a\u00020Y2\u0006\u0010W\u001a\u00020YH\u0086\u0002J)\u0010R\u001a\u00020\u00002\u0006\u0010U\u001a\u00020Y2\u0006\u0010V\u001a\u00020Y2\u0006\u0010W\u001a\u00020Y2\u0006\u0010X\u001a\u00020YH\u0086\u0002J\u0011\u0010Z\u001a\u00020\u00032\u0006\u0010S\u001a\u00020YH\u0086\nJ\u0019\u0010[\u001a\u00020\\2\u0006\u0010S\u001a\u00020Y2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J!\u0010[\u001a\u00020\\2\u0006\u0010U\u001a\u00020Y2\u0006\u0010V\u001a\u00020Y2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J)\u0010[\u001a\u00020\\2\u0006\u0010U\u001a\u00020Y2\u0006\u0010V\u001a\u00020Y2\u0006\u0010W\u001a\u00020Y2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J1\u0010[\u001a\u00020\\2\u0006\u0010U\u001a\u00020Y2\u0006\u0010V\u001a\u00020Y2\u0006\u0010W\u001a\u00020Y2\u0006\u0010X\u001a\u00020Y2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J\u0019\u0010[\u001a\u00020\\2\u0006\u0010S\u001a\u00020T2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J!\u0010[\u001a\u00020\\2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020T2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J)\u0010[\u001a\u00020\\2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020T2\u0006\u0010W\u001a\u00020T2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J1\u0010[\u001a\u00020\\2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020T2\u0006\u0010W\u001a\u00020T2\u0006\u0010X\u001a\u00020T2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J\t\u0010]\u001a\u00020\u0000H\u0086\u0002J\t\u0010^\u001a\u00020\u0000H\u0086\u0002J\t\u0010_\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010`\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0086\nJ\u0011\u0010a\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0086\nJ\u0011\u0010b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0086\nJ\u0011\u0010c\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0086\nJ\u001b\u0010d\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010e\u001a\u00020\u0003H\u0086\bJ\u001b\u0010f\u001a\u00020g2\u0006\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010e\u001a\u00020\u0003H\u0086\bJ\u0011\u0010`\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u000bH\u0086\nJ\u0011\u0010a\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u000bH\u0086\nJ\u0011\u0010b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u000bH\u0086\nJ\u0011\u0010c\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u000bH\u0086\nJ\u0011\u0010`\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\rH\u0086\nJ\u0011\u0010a\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\rH\u0086\nJ\u0011\u0010b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\rH\u0086\nJ\u0011\u0010c\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\rH\u0086\nJ\u0011\u0010`\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0086\nJ\u0011\u0010a\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0086\nJ\u0011\u0010b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0086\nJ\u0011\u0010c\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0086\nJ\u001b\u0010d\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010e\u001a\u00020\u0003H\u0086\bJ\u001b\u0010f\u001a\u00020g2\u0006\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010e\u001a\u00020\u0003H\u0086\bJ \u0010h\u001a\u00020\u00002\u0012\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030jH\u0086\bø\u0001\u0000J\u0006\u0010k\u001a\u00020lJ\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\u0003HÆ\u0003J1\u0010q\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010f\u001a\u00020g2\b\u0010r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010s\u001a\u00020YHÖ\u0001J\t\u0010t\u001a\u00020uHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0011\"\u0004\b\u0014\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\nR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\nR&\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\nR&\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\nR&\u0010 \u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010\nR&\u0010#\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\nR&\u0010&\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010\nR&\u0010)\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010\u0011\"\u0004\b+\u0010\nR&\u0010,\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010\u0011\"\u0004\b.\u0010\nR&\u0010/\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b0\u0010\u0011\"\u0004\b1\u0010\nR&\u00102\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106R&\u00107\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b8\u00104\"\u0004\b9\u00106R&\u0010:\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b;\u00104\"\u0004\b<\u00106R&\u0010=\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR&\u0010B\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\bC\u0010?\"\u0004\bD\u0010AR&\u0010E\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\bF\u0010?\"\u0004\bG\u0010AR&\u0010H\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\bI\u0010J\"\u0004\bK\u0010\u000fR&\u0010L\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010J\"\u0004\bN\u0010\u000fR&\u0010O\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\bP\u0010J\"\u0004\bQ\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006v"}, d2 = {"Lcom/google/android/filament/utils/Float4;", "", "x", "", "y", "z", "w", "<init>", "(FFFF)V", "v", "(F)V", "Lcom/google/android/filament/utils/Float2;", "(Lcom/google/android/filament/utils/Float2;FF)V", "Lcom/google/android/filament/utils/Float3;", "(Lcom/google/android/filament/utils/Float3;F)V", "(Lcom/google/android/filament/utils/Float4;)V", "getX", "()F", "setX", "getY", "setY", "getZ", "setZ", "getW", "setW", "value", "r", "getR", "setR", "g", "getG", "setG", "b", "getB", "setB", "a", "getA", "setA", "s", "getS", "setS", "t", "getT", "setT", "p", "getP", "setP", "q", "getQ", "setQ", "xy", "getXy", "()Lcom/google/android/filament/utils/Float2;", "setXy", "(Lcom/google/android/filament/utils/Float2;)V", "rg", "getRg", "setRg", "st", "getSt", "setSt", "rgb", "getRgb", "()Lcom/google/android/filament/utils/Float3;", "setRgb", "(Lcom/google/android/filament/utils/Float3;)V", "xyz", "getXyz", "setXyz", "stp", "getStp", "setStp", "rgba", "getRgba", "()Lcom/google/android/filament/utils/Float4;", "setRgba", "xyzw", "getXyzw", "setXyzw", "stpq", "getStpq", "setStpq", "get", "index", "Lcom/google/android/filament/utils/VectorComponent;", "index1", "index2", "index3", "index4", "", "invoke", "set", "", "unaryMinus", "inc", "dec", "plus", "minus", "times", "div", "compareTo", "delta", "equals", "", "transform", "block", "Lkotlin/Function1;", "toFloatArray", "", "component1", "component2", "component3", "component4", "copy", "other", "hashCode", "toString", "", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Float4 {
    private float w;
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
            try {
                iArr[VectorComponent.W.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[VectorComponent.A.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[VectorComponent.Q.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ Float4(float f, float f2, float f3, float f4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4);
    }

    public static /* synthetic */ Float4 compareTo$default(Float4 float4, Float4 float5, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        float5.getClass();
        float x = float4.getX();
        float x2 = float5.getX();
        float fCompare = Math.abs(x - x2) < f ? 0.0f : Float.compare(x, x2);
        float y = float4.getY();
        float y2 = float5.getY();
        float fCompare2 = Math.abs(y - y2) < f ? 0.0f : Float.compare(y, y2);
        float z = float4.getZ();
        float z2 = float5.getZ();
        float fCompare3 = Math.abs(z - z2) < f ? 0.0f : Float.compare(z, z2);
        float w = float4.getW();
        float w2 = float5.getW();
        return new Float4(fCompare, fCompare2, fCompare3, Math.abs(w - w2) >= f ? Float.compare(w, w2) : 0.0f);
    }

    public static /* synthetic */ Float4 copy$default(Float4 float4, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = float4.x;
        }
        if ((i & 2) != 0) {
            f2 = float4.y;
        }
        if ((i & 4) != 0) {
            f3 = float4.z;
        }
        if ((i & 8) != 0) {
            f4 = float4.w;
        }
        return float4.copy(f, f2, f3, f4);
    }

    public static /* synthetic */ boolean equals$default(Float4 float4, Float4 float5, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        float5.getClass();
        return hza.n(float5, float4.getX()) < f && hza.p(float5, float4.getY()) < f && hza.r(float5, float4.getZ()) < f && hza.b(float5, float4.getW()) < f;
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

    public final Float4 copy(float x, float y, float z, float w) {
        return new Float4(x, y, z, w);
    }

    public final Float4 dec() {
        float f = this.x;
        this.x = f - 1.0f;
        float f2 = this.y;
        this.y = f2 - 1.0f;
        float f3 = this.z;
        this.z = f3 - 1.0f;
        float f4 = this.w;
        this.w = (-1.0f) + f4;
        return new Float4(f, f2, f3, f4);
    }

    public final Float4 div(Float4 v) {
        v.getClass();
        return new Float4(getX() / v.getX(), getY() / v.getY(), getZ() / v.getZ(), getW() / v.getW());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Float4)) {
            return false;
        }
        Float4 float4 = (Float4) other;
        return Float.compare(this.x, float4.x) == 0 && Float.compare(this.y, float4.y) == 0 && Float.compare(this.z, float4.z) == 0 && Float.compare(this.w, float4.w) == 0;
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
            case 10:
            case 11:
            case 12:
                return this.w;
            default:
                k530.a();
                return 0.0f;
        }
    }

    public final float getA() {
        return getW();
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

    public final float getQ() {
        return getW();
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

    public final Float4 getRgba() {
        return new Float4(getX(), getY(), getZ(), getW());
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

    public final Float4 getStpq() {
        return new Float4(getX(), getY(), getZ(), getW());
    }

    public final float getT() {
        return getY();
    }

    public final float getW() {
        return this.w;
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

    public final Float4 inc() {
        float f = this.x;
        this.x = f + 1.0f;
        float f2 = this.y;
        this.y = f2 + 1.0f;
        float f3 = this.z;
        this.z = f3 + 1.0f;
        float f4 = this.w;
        this.w = 1.0f + f4;
        return new Float4(f, f2, f3, f4);
    }

    public final float invoke(int index) {
        return get(index - 1);
    }

    public final Float4 minus(Float4 v) {
        v.getClass();
        return new Float4(getX() - v.getX(), getY() - v.getY(), getZ() - v.getZ(), getW() - v.getW());
    }

    public final Float4 plus(Float4 v) {
        v.getClass();
        return new Float4(v.getX() + getX(), v.getY() + getY(), v.getZ() + getZ(), v.getW() + getW());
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
            case 10:
            case 11:
            case 12:
                this.w = v;
                break;
            default:
                k530.a();
                break;
        }
    }

    public final void setA(float f) {
        setW(f);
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

    public final void setQ(float f) {
        setW(f);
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

    public final void setRgba(Float4 float4) {
        float4.getClass();
        setX(float4.getX());
        setY(float4.getY());
        setZ(float4.getZ());
        setW(float4.getW());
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

    public final void setStpq(Float4 float4) {
        float4.getClass();
        setX(float4.getX());
        setY(float4.getY());
        setZ(float4.getZ());
        setW(float4.getW());
    }

    public final void setT(float f) {
        setY(f);
    }

    public final void setW(float f) {
        this.w = f;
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

    public final Float4 times(Float4 v) {
        v.getClass();
        return new Float4(v.getX() * getX(), v.getY() * getY(), v.getZ() * getZ(), v.getW() * getW());
    }

    public final float[] toFloatArray() {
        return new float[]{this.x, this.y, this.z, this.w};
    }

    public String toString() {
        float f = this.x;
        float f2 = this.y;
        float f3 = this.z;
        float f4 = this.w;
        StringBuilder sbU = rr4.u("Float4(x=", f, ", y=", f2, ", z=");
        sbU.append(f3);
        sbU.append(", w=");
        sbU.append(f4);
        sbU.append(")");
        return sbU.toString();
    }

    public final Float4 transform(Function1<? super Float, Float> block) {
        block.getClass();
        setX(((Number) block.invoke(Float.valueOf(getX()))).floatValue());
        setY(((Number) block.invoke(Float.valueOf(getY()))).floatValue());
        setZ(((Number) block.invoke(Float.valueOf(getZ()))).floatValue());
        setW(((Number) block.invoke(Float.valueOf(getW()))).floatValue());
        return this;
    }

    public final Float4 unaryMinus() {
        return new Float4(-this.x, -this.y, -this.z, -this.w);
    }

    public Float4(float f, float f2, float f3, float f4) {
        this.x = f;
        this.y = f2;
        this.z = f3;
        this.w = f4;
    }

    public Float4() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    public final void set(int index1, int index2, float v) {
        set(index1, v);
        set(index2, v);
    }

    public Float4(float f) {
        this(f, f, f, f);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Float4(Float2 float2, float f, float f2) {
        this(float2.getX(), float2.getY(), f, f2);
        float2.getClass();
    }

    public final Float2 get(VectorComponent index1, VectorComponent index2) {
        index1.getClass();
        index2.getClass();
        return new Float2(get(index1), get(index2));
    }

    public final void set(int index1, int index2, int index3, float v) {
        set(index1, v);
        set(index2, v);
        set(index3, v);
    }

    public /* synthetic */ Float4(Float2 float2, float f, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(float2, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? 0.0f : f2);
    }

    public final Float3 get(VectorComponent index1, VectorComponent index2, VectorComponent index3) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        return new Float3(get(index1), get(index2), get(index3));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Float4(Float3 float3, float f) {
        this(float3.getX(), float3.getY(), float3.getZ(), f);
        float3.getClass();
    }

    public final Float4 get(VectorComponent index1, VectorComponent index2, VectorComponent index3, VectorComponent index4) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        index4.getClass();
        return new Float4(get(index1), get(index2), get(index3), get(index4));
    }

    public /* synthetic */ Float4(Float3 float3, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(float3, (i & 2) != 0 ? 0.0f : f);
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Float4(Float4 float4) {
        this(float4.x, float4.y, float4.z, float4.w);
        float4.getClass();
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

    public final Float2 get(int index1, int index2) {
        return new Float2(get(index1), get(index2));
    }

    public final Float3 get(int index1, int index2, int index3) {
        return new Float3(get(index1), get(index2), get(index3));
    }

    public final Float4 get(int index1, int index2, int index3, int index4) {
        return new Float4(get(index1), get(index2), get(index3), get(index4));
    }

    public final void set(VectorComponent index1, VectorComponent index2, float v) {
        index1.getClass();
        index2.getClass();
        set(index1, v);
        set(index2, v);
    }

    public final Float4 div(Float2 v) {
        v.getClass();
        return new Float4(getX() / v.getX(), getY() / v.getY(), getZ(), getW());
    }

    public final Float4 minus(Float2 v) {
        v.getClass();
        return new Float4(getX() - v.getX(), getY() - v.getY(), getZ(), getW());
    }

    public final Float4 plus(Float2 v) {
        v.getClass();
        return new Float4(v.getX() + getX(), v.getY() + getY(), getZ(), getW());
    }

    public final Float4 times(Float2 v) {
        v.getClass();
        return new Float4(v.getX() * getX(), v.getY() * getY(), getZ(), getW());
    }

    public final Float4 div(Float3 v) {
        v.getClass();
        return new Float4(getX() / v.getX(), getY() / v.getY(), getZ() / v.getZ(), getW());
    }

    public final Float4 minus(Float3 v) {
        v.getClass();
        return new Float4(getX() - v.getX(), getY() - v.getY(), getZ() - v.getZ(), getW());
    }

    public final Float4 plus(Float3 v) {
        v.getClass();
        return new Float4(v.getX() + getX(), v.getY() + getY(), v.getZ() + getZ(), getW());
    }

    public final void set(VectorComponent index1, VectorComponent index2, VectorComponent index3, float v) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        set(index1, v);
        set(index2, v);
        set(index3, v);
    }

    public final Float4 times(Float3 v) {
        v.getClass();
        return new Float4(v.getX() * getX(), v.getY() * getY(), v.getZ() * getZ(), getW());
    }

    public final Float4 div(float v) {
        return new Float4(getX() / v, getY() / v, getZ() / v, getW() / v);
    }

    public final Float4 minus(float v) {
        return new Float4(getX() - v, getY() - v, getZ() - v, getW() - v);
    }

    public final Float4 plus(float v) {
        return new Float4(getX() + v, getY() + v, getZ() + v, getW() + v);
    }

    public final Float4 times(float v) {
        return new Float4(getX() * v, getY() * v, getZ() * v, getW() * v);
    }

    public final void set(VectorComponent index1, VectorComponent index2, VectorComponent index3, VectorComponent index4, float v) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        index4.getClass();
        set(index1, v);
        set(index2, v);
        set(index3, v);
        set(index4, v);
    }

    public final boolean equals(float v, float delta) {
        return hza.v(this, v) < delta && hza.w(this, v) < delta && hza.x(this, v) < delta && hza.t(this, v) < delta;
    }

    public static /* synthetic */ boolean equals$default(Float4 float4, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return hza.v(float4, f) < f2 && hza.w(float4, f) < f2 && hza.x(float4, f) < f2 && hza.t(float4, f) < f2;
    }

    public final boolean equals(Float4 v, float delta) {
        v.getClass();
        return hza.n(v, getX()) < delta && hza.p(v, getY()) < delta && hza.r(v, getZ()) < delta && hza.b(v, getW()) < delta;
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

    public static /* synthetic */ Float4 compareTo$default(Float4 float4, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        float x = float4.getX();
        float fCompare = Math.abs(x - f) < f2 ? 0.0f : Float.compare(x, f);
        float y = float4.getY();
        float fCompare2 = Math.abs(y - f) < f2 ? 0.0f : Float.compare(y, f);
        float z = float4.getZ();
        float fCompare3 = Math.abs(z - f) < f2 ? 0.0f : Float.compare(z, f);
        float w = float4.getW();
        return new Float4(fCompare, fCompare2, fCompare3, Math.abs(w - f) >= f2 ? Float.compare(w, f) : 0.0f);
    }
}
