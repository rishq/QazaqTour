package com.google.android.filament.utils;

import defpackage.k530;
import defpackage.rr4;
import defpackage.u;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\n\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\fJ\u0018\u0010>\u001a\u00020\u00032\u0006\u0010?\u001a\u00020@H\u0086\u0002¢\u0006\u0004\bA\u0010BJ\u0019\u0010>\u001a\u00020\n2\u0006\u0010C\u001a\u00020@2\u0006\u0010D\u001a\u00020@H\u0086\u0002J!\u0010>\u001a\u00020\u00002\u0006\u0010C\u001a\u00020@2\u0006\u0010D\u001a\u00020@2\u0006\u0010E\u001a\u00020@H\u0086\u0002J\u0018\u0010>\u001a\u00020\u00032\u0006\u0010?\u001a\u00020FH\u0086\u0002¢\u0006\u0004\bA\u0010GJ\u0019\u0010>\u001a\u00020\n2\u0006\u0010C\u001a\u00020F2\u0006\u0010D\u001a\u00020FH\u0086\u0002J!\u0010>\u001a\u00020\u00002\u0006\u0010C\u001a\u00020F2\u0006\u0010D\u001a\u00020F2\u0006\u0010E\u001a\u00020FH\u0086\u0002J\u0018\u0010H\u001a\u00020\u00032\u0006\u0010?\u001a\u00020FH\u0086\n¢\u0006\u0004\bI\u0010GJ \u0010J\u001a\u00020K2\u0006\u0010?\u001a\u00020F2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\bL\u0010MJ(\u0010J\u001a\u00020K2\u0006\u0010C\u001a\u00020F2\u0006\u0010D\u001a\u00020F2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\bN\u0010OJ0\u0010J\u001a\u00020K2\u0006\u0010C\u001a\u00020F2\u0006\u0010D\u001a\u00020F2\u0006\u0010E\u001a\u00020F2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\bP\u0010QJ \u0010J\u001a\u00020K2\u0006\u0010?\u001a\u00020@2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\bL\u0010RJ(\u0010J\u001a\u00020K2\u0006\u0010C\u001a\u00020@2\u0006\u0010D\u001a\u00020@2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\bN\u0010SJ0\u0010J\u001a\u00020K2\u0006\u0010C\u001a\u00020@2\u0006\u0010D\u001a\u00020@2\u0006\u0010E\u001a\u00020@2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\bP\u0010TJ\t\u0010U\u001a\u00020\u0000H\u0086\u0002J\t\u0010V\u001a\u00020\u0000H\u0086\u0002J\t\u0010W\u001a\u00020\u0000H\u0086\u0002J\u0018\u0010X\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\bY\u0010ZJ\u0018\u0010[\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\b\\\u0010ZJ\u0018\u0010]\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\b^\u0010ZJ\u0018\u0010_\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\b`\u0010ZJ\u0011\u0010X\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\nH\u0086\nJ\u0011\u0010[\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\nH\u0086\nJ\u0011\u0010]\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\nH\u0086\nJ\u0011\u0010_\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\nH\u0086\nJ\u0011\u0010X\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0086\nJ\u0011\u0010[\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0086\nJ\u0011\u0010]\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0086\nJ\u0011\u0010_\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0086\nJ \u0010a\u001a\u00020\u00002\u0012\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030cH\u0086\bø\u0001\u0000J\u0006\u0010d\u001a\u00020eJ\u0010\u0010f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bg\u0010\u000eJ\u0010\u0010h\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bi\u0010\u000eJ\u0010\u0010j\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bk\u0010\u000eJ.\u0010l\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\bm\u0010nJ\u0013\u0010o\u001a\u00020p2\b\u0010q\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010r\u001a\u00020FHÖ\u0001J\t\u0010s\u001a\u00020tHÖ\u0001R\u001c\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0010R&\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R&\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R&\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u0010R&\u0010 \u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010\u0010R&\u0010#\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010\u0010R&\u0010&\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010\u0010R&\u0010)\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R&\u0010.\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R&\u00101\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-R&\u00104\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b5\u00106\"\u0004\b7\u0010\fR&\u00108\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b9\u00106\"\u0004\b:\u0010\fR&\u0010;\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b<\u00106\"\u0004\b=\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006u"}, d2 = {"Lcom/google/android/filament/utils/Half3;", "", "x", "Lcom/google/android/filament/utils/Half;", "y", "z", "<init>", "(SSSLkotlin/jvm/internal/DefaultConstructorMarker;)V", "v", "(SLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lcom/google/android/filament/utils/Half2;", "(Lcom/google/android/filament/utils/Half2;SLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Lcom/google/android/filament/utils/Half3;)V", "getX-SjiOe_E", "()S", "setX-FqSqZzs", "(S)V", "S", "getY-SjiOe_E", "setY-FqSqZzs", "getZ-SjiOe_E", "setZ-FqSqZzs", "value", "r", "getR-SjiOe_E", "setR-FqSqZzs", "g", "getG-SjiOe_E", "setG-FqSqZzs", "b", "getB-SjiOe_E", "setB-FqSqZzs", "s", "getS-SjiOe_E", "setS-FqSqZzs", "t", "getT-SjiOe_E", "setT-FqSqZzs", "p", "getP-SjiOe_E", "setP-FqSqZzs", "xy", "getXy", "()Lcom/google/android/filament/utils/Half2;", "setXy", "(Lcom/google/android/filament/utils/Half2;)V", "rg", "getRg", "setRg", "st", "getSt", "setSt", "rgb", "getRgb", "()Lcom/google/android/filament/utils/Half3;", "setRgb", "xyz", "getXyz", "setXyz", "stp", "getStp", "setStp", "get", "index", "Lcom/google/android/filament/utils/VectorComponent;", "get-YoEgL-c", "(Lcom/google/android/filament/utils/VectorComponent;)S", "index1", "index2", "index3", "", "(I)S", "invoke", "invoke-YoEgL-c", "set", "", "set-2gewN4s", "(IS)V", "set-Zf4qYnQ", "(IIS)V", "set-lJVBvKs", "(IIIS)V", "(Lcom/google/android/filament/utils/VectorComponent;S)V", "(Lcom/google/android/filament/utils/VectorComponent;Lcom/google/android/filament/utils/VectorComponent;S)V", "(Lcom/google/android/filament/utils/VectorComponent;Lcom/google/android/filament/utils/VectorComponent;Lcom/google/android/filament/utils/VectorComponent;S)V", "unaryMinus", "inc", "dec", "plus", "plus-FqSqZzs", "(S)Lcom/google/android/filament/utils/Half3;", "minus", "minus-FqSqZzs", "times", "times-FqSqZzs", "div", "div-FqSqZzs", "transform", "block", "Lkotlin/Function1;", "toFloatArray", "", "component1", "component1-SjiOe_E", "component2", "component2-SjiOe_E", "component3", "component3-SjiOe_E", "copy", "copy-rDq7ZDw", "(SSS)Lcom/google/android/filament/utils/Half3;", "equals", "", "other", "hashCode", "toString", "", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Half3 {
    private short x;
    private short y;
    private short z;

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

    public /* synthetic */ Half3(short s, short s2, short s3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Half.INSTANCE.m140getPOSITIVE_ZEROSjiOe_E() : s, (i & 2) != 0 ? Half.INSTANCE.m140getPOSITIVE_ZEROSjiOe_E() : s2, (i & 4) != 0 ? Half.INSTANCE.m140getPOSITIVE_ZEROSjiOe_E() : s3, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: copy-rDq7ZDw$default, reason: not valid java name */
    public static /* synthetic */ Half3 m168copyrDq7ZDw$default(Half3 half3, short s, short s2, short s3, int i, Object obj) {
        if ((i & 1) != 0) {
            s = half3.x;
        }
        if ((i & 2) != 0) {
            s2 = half3.y;
        }
        if ((i & 4) != 0) {
            s3 = half3.z;
        }
        return half3.m172copyrDq7ZDw(s, s2, s3);
    }

    /* JADX INFO: renamed from: component1-SjiOe_E, reason: not valid java name and from getter */
    public final short getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2-SjiOe_E, reason: not valid java name and from getter */
    public final short getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component3-SjiOe_E, reason: not valid java name and from getter */
    public final short getZ() {
        return this.z;
    }

    /* JADX INFO: renamed from: copy-rDq7ZDw, reason: not valid java name */
    public final Half3 m172copyrDq7ZDw(short x, short y, short z) {
        return new Half3(x, y, z, (DefaultConstructorMarker) null);
    }

    public final Half3 dec() {
        short s = this.x;
        this.x = Half.m92decSjiOe_E(s);
        short s2 = this.y;
        this.y = Half.m92decSjiOe_E(s2);
        short s3 = this.z;
        this.z = Half.m92decSjiOe_E(s3);
        return new Half3(s, s2, s3, (DefaultConstructorMarker) null);
    }

    public final Half3 div(Half3 v) {
        v.getClass();
        return new Half3(Half.m93div5SPjhV8(m182getXSjiOe_E(), v.m182getXSjiOe_E()), Half.m93div5SPjhV8(m183getYSjiOe_E(), v.m183getYSjiOe_E()), Half.m93div5SPjhV8(m184getZSjiOe_E(), v.m184getZSjiOe_E()), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: div-FqSqZzs, reason: not valid java name */
    public final Half3 m173divFqSqZzs(short v) {
        return new Half3(Half.m93div5SPjhV8(m182getXSjiOe_E(), v), Half.m93div5SPjhV8(m183getYSjiOe_E(), v), Half.m93div5SPjhV8(m184getZSjiOe_E(), v), (DefaultConstructorMarker) null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Half3)) {
            return false;
        }
        Half3 half3 = (Half3) other;
        return Half.m95equalsimpl0(this.x, half3.x) && Half.m95equalsimpl0(this.y, half3.y) && Half.m95equalsimpl0(this.z, half3.z);
    }

    public final Half3 get(VectorComponent index1, VectorComponent index2, VectorComponent index3) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        return new Half3(m175getYoEgLc(index1), m175getYoEgLc(index2), m175getYoEgLc(index3), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: get-YoEgL-c, reason: not valid java name */
    public final short m175getYoEgLc(VectorComponent index) {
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
                return (short) 0;
        }
    }

    /* JADX INFO: renamed from: getB-SjiOe_E, reason: not valid java name */
    public final short m176getBSjiOe_E() {
        return m184getZSjiOe_E();
    }

    /* JADX INFO: renamed from: getG-SjiOe_E, reason: not valid java name */
    public final short m177getGSjiOe_E() {
        return m183getYSjiOe_E();
    }

    /* JADX INFO: renamed from: getP-SjiOe_E, reason: not valid java name */
    public final short m178getPSjiOe_E() {
        return m184getZSjiOe_E();
    }

    /* JADX INFO: renamed from: getR-SjiOe_E, reason: not valid java name */
    public final short m179getRSjiOe_E() {
        return m182getXSjiOe_E();
    }

    public final Half2 getRg() {
        return new Half2(m182getXSjiOe_E(), m183getYSjiOe_E(), null);
    }

    public final Half3 getRgb() {
        return new Half3(m182getXSjiOe_E(), m183getYSjiOe_E(), m184getZSjiOe_E(), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: getS-SjiOe_E, reason: not valid java name */
    public final short m180getSSjiOe_E() {
        return m182getXSjiOe_E();
    }

    public final Half2 getSt() {
        return new Half2(m182getXSjiOe_E(), m183getYSjiOe_E(), null);
    }

    public final Half3 getStp() {
        return new Half3(m182getXSjiOe_E(), m183getYSjiOe_E(), m184getZSjiOe_E(), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: getT-SjiOe_E, reason: not valid java name */
    public final short m181getTSjiOe_E() {
        return m183getYSjiOe_E();
    }

    /* JADX INFO: renamed from: getX-SjiOe_E, reason: not valid java name */
    public final short m182getXSjiOe_E() {
        return this.x;
    }

    public final Half2 getXy() {
        return new Half2(m182getXSjiOe_E(), m183getYSjiOe_E(), null);
    }

    public final Half3 getXyz() {
        return new Half3(m182getXSjiOe_E(), m183getYSjiOe_E(), m184getZSjiOe_E(), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: getY-SjiOe_E, reason: not valid java name */
    public final short m183getYSjiOe_E() {
        return this.y;
    }

    /* JADX INFO: renamed from: getZ-SjiOe_E, reason: not valid java name */
    public final short m184getZSjiOe_E() {
        return this.z;
    }

    public int hashCode() {
        return Half.m101hashCodeimpl(this.z) + ((Half.m101hashCodeimpl(this.y) + (Half.m101hashCodeimpl(this.x) * 31)) * 31);
    }

    public final Half3 inc() {
        short s = this.x;
        this.x = Half.m102incSjiOe_E(s);
        short s2 = this.y;
        this.y = Half.m102incSjiOe_E(s2);
        short s3 = this.z;
        this.z = Half.m102incSjiOe_E(s3);
        return new Half3(s, s2, s3, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: invoke-YoEgL-c, reason: not valid java name */
    public final short m185invokeYoEgLc(int index) {
        return m174getYoEgLc(index - 1);
    }

    public final Half3 minus(Half3 v) {
        v.getClass();
        return new Half3(Half.m108minus5SPjhV8(m182getXSjiOe_E(), v.m182getXSjiOe_E()), Half.m108minus5SPjhV8(m183getYSjiOe_E(), v.m183getYSjiOe_E()), Half.m108minus5SPjhV8(m184getZSjiOe_E(), v.m184getZSjiOe_E()), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: minus-FqSqZzs, reason: not valid java name */
    public final Half3 m186minusFqSqZzs(short v) {
        return new Half3(Half.m108minus5SPjhV8(m182getXSjiOe_E(), v), Half.m108minus5SPjhV8(m183getYSjiOe_E(), v), Half.m108minus5SPjhV8(m184getZSjiOe_E(), v), (DefaultConstructorMarker) null);
    }

    public final Half3 plus(Half3 v) {
        v.getClass();
        return new Half3(Half.m112plus5SPjhV8(m182getXSjiOe_E(), v.m182getXSjiOe_E()), Half.m112plus5SPjhV8(m183getYSjiOe_E(), v.m183getYSjiOe_E()), Half.m112plus5SPjhV8(m184getZSjiOe_E(), v.m184getZSjiOe_E()), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: plus-FqSqZzs, reason: not valid java name */
    public final Half3 m187plusFqSqZzs(short v) {
        return new Half3(Half.m112plus5SPjhV8(m182getXSjiOe_E(), v), Half.m112plus5SPjhV8(m183getYSjiOe_E(), v), Half.m112plus5SPjhV8(m184getZSjiOe_E(), v), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: set-2gewN4s, reason: not valid java name */
    public final void m189set2gewN4s(VectorComponent index, short v) {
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

    /* JADX INFO: renamed from: set-Zf4qYnQ, reason: not valid java name */
    public final void m191setZf4qYnQ(VectorComponent index1, VectorComponent index2, short v) {
        index1.getClass();
        index2.getClass();
        m189set2gewN4s(index1, v);
        m189set2gewN4s(index2, v);
    }

    /* JADX INFO: renamed from: set-lJVBvKs, reason: not valid java name */
    public final void m193setlJVBvKs(VectorComponent index1, VectorComponent index2, VectorComponent index3, short v) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        m189set2gewN4s(index1, v);
        m189set2gewN4s(index2, v);
        m189set2gewN4s(index3, v);
    }

    /* JADX INFO: renamed from: setB-FqSqZzs, reason: not valid java name */
    public final void m194setBFqSqZzs(short s) {
        m202setZFqSqZzs(s);
    }

    /* JADX INFO: renamed from: setG-FqSqZzs, reason: not valid java name */
    public final void m195setGFqSqZzs(short s) {
        m201setYFqSqZzs(s);
    }

    /* JADX INFO: renamed from: setP-FqSqZzs, reason: not valid java name */
    public final void m196setPFqSqZzs(short s) {
        m202setZFqSqZzs(s);
    }

    /* JADX INFO: renamed from: setR-FqSqZzs, reason: not valid java name */
    public final void m197setRFqSqZzs(short s) {
        m200setXFqSqZzs(s);
    }

    public final void setRg(Half2 half2) {
        half2.getClass();
        m200setXFqSqZzs(half2.m152getXSjiOe_E());
        m201setYFqSqZzs(half2.m153getYSjiOe_E());
    }

    public final void setRgb(Half3 half3) {
        half3.getClass();
        m200setXFqSqZzs(half3.m182getXSjiOe_E());
        m201setYFqSqZzs(half3.m183getYSjiOe_E());
        m202setZFqSqZzs(half3.m184getZSjiOe_E());
    }

    /* JADX INFO: renamed from: setS-FqSqZzs, reason: not valid java name */
    public final void m198setSFqSqZzs(short s) {
        m200setXFqSqZzs(s);
    }

    public final void setSt(Half2 half2) {
        half2.getClass();
        m200setXFqSqZzs(half2.m152getXSjiOe_E());
        m201setYFqSqZzs(half2.m153getYSjiOe_E());
    }

    public final void setStp(Half3 half3) {
        half3.getClass();
        m200setXFqSqZzs(half3.m182getXSjiOe_E());
        m201setYFqSqZzs(half3.m183getYSjiOe_E());
        m202setZFqSqZzs(half3.m184getZSjiOe_E());
    }

    /* JADX INFO: renamed from: setT-FqSqZzs, reason: not valid java name */
    public final void m199setTFqSqZzs(short s) {
        m201setYFqSqZzs(s);
    }

    /* JADX INFO: renamed from: setX-FqSqZzs, reason: not valid java name */
    public final void m200setXFqSqZzs(short s) {
        this.x = s;
    }

    public final void setXy(Half2 half2) {
        half2.getClass();
        m200setXFqSqZzs(half2.m152getXSjiOe_E());
        m201setYFqSqZzs(half2.m153getYSjiOe_E());
    }

    public final void setXyz(Half3 half3) {
        half3.getClass();
        m200setXFqSqZzs(half3.m182getXSjiOe_E());
        m201setYFqSqZzs(half3.m183getYSjiOe_E());
        m202setZFqSqZzs(half3.m184getZSjiOe_E());
    }

    /* JADX INFO: renamed from: setY-FqSqZzs, reason: not valid java name */
    public final void m201setYFqSqZzs(short s) {
        this.y = s;
    }

    /* JADX INFO: renamed from: setZ-FqSqZzs, reason: not valid java name */
    public final void m202setZFqSqZzs(short s) {
        this.z = s;
    }

    public final Half3 times(Half3 v) {
        v.getClass();
        return new Half3(Half.m115times5SPjhV8(m182getXSjiOe_E(), v.m182getXSjiOe_E()), Half.m115times5SPjhV8(m183getYSjiOe_E(), v.m183getYSjiOe_E()), Half.m115times5SPjhV8(m184getZSjiOe_E(), v.m184getZSjiOe_E()), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: times-FqSqZzs, reason: not valid java name */
    public final Half3 m203timesFqSqZzs(short v) {
        return new Half3(Half.m115times5SPjhV8(m182getXSjiOe_E(), v), Half.m115times5SPjhV8(m183getYSjiOe_E(), v), Half.m115times5SPjhV8(m184getZSjiOe_E(), v), (DefaultConstructorMarker) null);
    }

    public final float[] toFloatArray() {
        return new float[]{Half.m119toFloatimpl(this.x), Half.m119toFloatimpl(this.y), Half.m119toFloatimpl(this.z)};
    }

    public String toString() {
        String strM124toStringimpl = Half.m124toStringimpl(this.x);
        String strM124toStringimpl2 = Half.m124toStringimpl(this.y);
        return u.p(rr4.w("Half3(x=", strM124toStringimpl, ", y=", strM124toStringimpl2, ", z="), Half.m124toStringimpl(this.z), ")");
    }

    public final Half3 transform(Function1<? super Half, Half> block) {
        block.getClass();
        m200setXFqSqZzs(((Half) block.invoke(Half.m89boximpl(m182getXSjiOe_E()))).getV());
        m201setYFqSqZzs(((Half) block.invoke(Half.m89boximpl(m183getYSjiOe_E()))).getV());
        m202setZFqSqZzs(((Half) block.invoke(Half.m89boximpl(m184getZSjiOe_E()))).getV());
        return this;
    }

    public final Half3 unaryMinus() {
        return new Half3(Half.m125unaryMinusSjiOe_E(this.x), Half.m125unaryMinusSjiOe_E(this.y), Half.m125unaryMinusSjiOe_E(this.z), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: set-Zf4qYnQ, reason: not valid java name */
    public final void m190setZf4qYnQ(int index1, int index2, short v) {
        m188set2gewN4s(index1, v);
        m188set2gewN4s(index2, v);
    }

    /* JADX INFO: renamed from: set-lJVBvKs, reason: not valid java name */
    public final void m192setlJVBvKs(int index1, int index2, int index3, short v) {
        m188set2gewN4s(index1, v);
        m188set2gewN4s(index2, v);
        m188set2gewN4s(index3, v);
    }

    public final Half2 get(VectorComponent index1, VectorComponent index2) {
        index1.getClass();
        index2.getClass();
        return new Half2(m175getYoEgLc(index1), m175getYoEgLc(index2), null);
    }

    public final Half2 get(int index1, int index2) {
        return new Half2(m174getYoEgLc(index1), m174getYoEgLc(index2), null);
    }

    public final Half3 get(int index1, int index2, int index3) {
        return new Half3(m174getYoEgLc(index1), m174getYoEgLc(index2), m174getYoEgLc(index3), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: get-YoEgL-c, reason: not valid java name */
    public final short m174getYoEgLc(int index) {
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
        return (short) 0;
    }

    /* JADX INFO: renamed from: set-2gewN4s, reason: not valid java name */
    public final void m188set2gewN4s(int index, short v) {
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

    public /* synthetic */ Half3(short s, DefaultConstructorMarker defaultConstructorMarker) {
        this(s);
    }

    public /* synthetic */ Half3(short s, short s2, short s3, DefaultConstructorMarker defaultConstructorMarker) {
        this(s, s2, s3);
    }

    private Half3(short s, short s2, short s3) {
        this.x = s;
        this.y = s2;
        this.z = s3;
    }

    public /* synthetic */ Half3(Half2 half2, short s, DefaultConstructorMarker defaultConstructorMarker) {
        this(half2, s);
    }

    private Half3(short s) {
        this(s, s, s, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private Half3(Half2 half2, short s) {
        this(half2.m152getXSjiOe_E(), half2.m153getYSjiOe_E(), s, (DefaultConstructorMarker) null);
        half2.getClass();
    }

    public /* synthetic */ Half3(Half2 half2, short s, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(half2, (i & 2) != 0 ? Half.INSTANCE.m140getPOSITIVE_ZEROSjiOe_E() : s, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Half3(Half3 half3) {
        this(half3.x, half3.y, half3.z, (DefaultConstructorMarker) null);
        half3.getClass();
    }

    public final Half3 div(Half2 v) {
        v.getClass();
        return new Half3(Half.m93div5SPjhV8(m182getXSjiOe_E(), v.m152getXSjiOe_E()), Half.m93div5SPjhV8(m183getYSjiOe_E(), v.m153getYSjiOe_E()), m184getZSjiOe_E(), (DefaultConstructorMarker) null);
    }

    public final Half3 minus(Half2 v) {
        v.getClass();
        return new Half3(Half.m108minus5SPjhV8(m182getXSjiOe_E(), v.m152getXSjiOe_E()), Half.m108minus5SPjhV8(m183getYSjiOe_E(), v.m153getYSjiOe_E()), m184getZSjiOe_E(), (DefaultConstructorMarker) null);
    }

    public final Half3 plus(Half2 v) {
        v.getClass();
        return new Half3(Half.m112plus5SPjhV8(m182getXSjiOe_E(), v.m152getXSjiOe_E()), Half.m112plus5SPjhV8(m183getYSjiOe_E(), v.m153getYSjiOe_E()), m184getZSjiOe_E(), (DefaultConstructorMarker) null);
    }

    public final Half3 times(Half2 v) {
        v.getClass();
        return new Half3(Half.m115times5SPjhV8(m182getXSjiOe_E(), v.m152getXSjiOe_E()), Half.m115times5SPjhV8(m183getYSjiOe_E(), v.m153getYSjiOe_E()), m184getZSjiOe_E(), (DefaultConstructorMarker) null);
    }
}
