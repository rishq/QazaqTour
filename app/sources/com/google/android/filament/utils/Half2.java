package com.google.android.filament.utils;

import defpackage.k530;
import defpackage.u;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\tJ\u0018\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020*H\u0086\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010(\u001a\u00020\u00002\u0006\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020*H\u0086\u0002J\u0018\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020/H\u0086\u0002¢\u0006\u0004\b+\u00100J\u0019\u0010(\u001a\u00020\u00002\u0006\u0010-\u001a\u00020/2\u0006\u0010.\u001a\u00020/H\u0086\u0002J\u0018\u00101\u001a\u00020\u00032\u0006\u0010)\u001a\u00020/H\u0086\n¢\u0006\u0004\b2\u00100J \u00103\u001a\u0002042\u0006\u0010)\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b5\u00106J(\u00103\u001a\u0002042\u0006\u0010-\u001a\u00020/2\u0006\u0010.\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b7\u00108J \u00103\u001a\u0002042\u0006\u0010)\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b5\u00109J(\u00103\u001a\u0002042\u0006\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b7\u0010:J\t\u0010;\u001a\u00020\u0000H\u0086\u0002J\t\u0010<\u001a\u00020\u0000H\u0086\u0002J\t\u0010=\u001a\u00020\u0000H\u0086\u0002J\u0018\u0010>\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\b?\u0010@J\u0018\u0010A\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\bB\u0010@J\u0018\u0010C\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\bD\u0010@J\u0018\u0010E\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\bF\u0010@J\u0011\u0010>\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\nJ\u0011\u0010A\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\nJ\u0011\u0010C\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\nJ\u0011\u0010E\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\nJ \u0010G\u001a\u00020\u00002\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030IH\u0086\bø\u0001\u0000J\u0006\u0010J\u001a\u00020KJ\u0010\u0010L\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bM\u0010\u000bJ\u0010\u0010N\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bO\u0010\u000bJ$\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\bQ\u0010RJ\u0013\u0010S\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010V\u001a\u00020/HÖ\u0001J\t\u0010W\u001a\u00020XHÖ\u0001R\u001c\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR&\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\rR&\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\rR&\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\rR&\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\rR&\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\tR&\u0010\"\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\tR&\u0010%\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010 \"\u0004\b'\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006Y"}, d2 = {"Lcom/google/android/filament/utils/Half2;", "", "x", "Lcom/google/android/filament/utils/Half;", "y", "<init>", "(SSLkotlin/jvm/internal/DefaultConstructorMarker;)V", "v", "(SLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Lcom/google/android/filament/utils/Half2;)V", "getX-SjiOe_E", "()S", "setX-FqSqZzs", "(S)V", "S", "getY-SjiOe_E", "setY-FqSqZzs", "value", "r", "getR-SjiOe_E", "setR-FqSqZzs", "g", "getG-SjiOe_E", "setG-FqSqZzs", "s", "getS-SjiOe_E", "setS-FqSqZzs", "t", "getT-SjiOe_E", "setT-FqSqZzs", "xy", "getXy", "()Lcom/google/android/filament/utils/Half2;", "setXy", "rg", "getRg", "setRg", "st", "getSt", "setSt", "get", "index", "Lcom/google/android/filament/utils/VectorComponent;", "get-YoEgL-c", "(Lcom/google/android/filament/utils/VectorComponent;)S", "index1", "index2", "", "(I)S", "invoke", "invoke-YoEgL-c", "set", "", "set-2gewN4s", "(IS)V", "set-Zf4qYnQ", "(IIS)V", "(Lcom/google/android/filament/utils/VectorComponent;S)V", "(Lcom/google/android/filament/utils/VectorComponent;Lcom/google/android/filament/utils/VectorComponent;S)V", "unaryMinus", "inc", "dec", "plus", "plus-FqSqZzs", "(S)Lcom/google/android/filament/utils/Half2;", "minus", "minus-FqSqZzs", "times", "times-FqSqZzs", "div", "div-FqSqZzs", "transform", "block", "Lkotlin/Function1;", "toFloatArray", "", "component1", "component1-SjiOe_E", "component2", "component2-SjiOe_E", "copy", "copy-IX2I5L0", "(SS)Lcom/google/android/filament/utils/Half2;", "equals", "", "other", "hashCode", "toString", "", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Half2 {
    private short x;
    private short y;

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

    public /* synthetic */ Half2(short s, short s2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Half.INSTANCE.m140getPOSITIVE_ZEROSjiOe_E() : s, (i & 2) != 0 ? Half.INSTANCE.m140getPOSITIVE_ZEROSjiOe_E() : s2, null);
    }

    /* JADX INFO: renamed from: copy-IX2I5L0$default, reason: not valid java name */
    public static /* synthetic */ Half2 m141copyIX2I5L0$default(Half2 half2, short s, short s2, int i, Object obj) {
        if ((i & 1) != 0) {
            s = half2.x;
        }
        if ((i & 2) != 0) {
            s2 = half2.y;
        }
        return half2.m144copyIX2I5L0(s, s2);
    }

    /* JADX INFO: renamed from: component1-SjiOe_E, reason: not valid java name and from getter */
    public final short getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2-SjiOe_E, reason: not valid java name and from getter */
    public final short getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: copy-IX2I5L0, reason: not valid java name */
    public final Half2 m144copyIX2I5L0(short x, short y) {
        return new Half2(x, y, null);
    }

    public final Half2 dec() {
        short s = this.x;
        this.x = Half.m92decSjiOe_E(s);
        short s2 = this.y;
        this.y = Half.m92decSjiOe_E(s2);
        return new Half2(s, s2, null);
    }

    public final Half2 div(Half2 v) {
        v.getClass();
        return new Half2(Half.m93div5SPjhV8(m152getXSjiOe_E(), v.m152getXSjiOe_E()), Half.m93div5SPjhV8(m153getYSjiOe_E(), v.m153getYSjiOe_E()), null);
    }

    /* JADX INFO: renamed from: div-FqSqZzs, reason: not valid java name */
    public final Half2 m145divFqSqZzs(short v) {
        return new Half2(Half.m93div5SPjhV8(m152getXSjiOe_E(), v), Half.m93div5SPjhV8(m153getYSjiOe_E(), v), null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Half2)) {
            return false;
        }
        Half2 half2 = (Half2) other;
        return Half.m95equalsimpl0(this.x, half2.x) && Half.m95equalsimpl0(this.y, half2.y);
    }

    public final Half2 get(VectorComponent index1, VectorComponent index2) {
        index1.getClass();
        index2.getClass();
        return new Half2(m147getYoEgLc(index1), m147getYoEgLc(index2), null);
    }

    /* JADX INFO: renamed from: get-YoEgL-c, reason: not valid java name */
    public final short m147getYoEgLc(VectorComponent index) {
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
                return (short) 0;
        }
    }

    /* JADX INFO: renamed from: getG-SjiOe_E, reason: not valid java name */
    public final short m148getGSjiOe_E() {
        return m153getYSjiOe_E();
    }

    /* JADX INFO: renamed from: getR-SjiOe_E, reason: not valid java name */
    public final short m149getRSjiOe_E() {
        return m152getXSjiOe_E();
    }

    public final Half2 getRg() {
        return new Half2(m152getXSjiOe_E(), m153getYSjiOe_E(), null);
    }

    /* JADX INFO: renamed from: getS-SjiOe_E, reason: not valid java name */
    public final short m150getSSjiOe_E() {
        return m152getXSjiOe_E();
    }

    public final Half2 getSt() {
        return new Half2(m152getXSjiOe_E(), m153getYSjiOe_E(), null);
    }

    /* JADX INFO: renamed from: getT-SjiOe_E, reason: not valid java name */
    public final short m151getTSjiOe_E() {
        return m153getYSjiOe_E();
    }

    /* JADX INFO: renamed from: getX-SjiOe_E, reason: not valid java name */
    public final short m152getXSjiOe_E() {
        return this.x;
    }

    public final Half2 getXy() {
        return new Half2(m152getXSjiOe_E(), m153getYSjiOe_E(), null);
    }

    /* JADX INFO: renamed from: getY-SjiOe_E, reason: not valid java name */
    public final short m153getYSjiOe_E() {
        return this.y;
    }

    public int hashCode() {
        return Half.m101hashCodeimpl(this.y) + (Half.m101hashCodeimpl(this.x) * 31);
    }

    public final Half2 inc() {
        short s = this.x;
        this.x = Half.m102incSjiOe_E(s);
        short s2 = this.y;
        this.y = Half.m102incSjiOe_E(s2);
        return new Half2(s, s2, null);
    }

    /* JADX INFO: renamed from: invoke-YoEgL-c, reason: not valid java name */
    public final short m154invokeYoEgLc(int index) {
        return m146getYoEgLc(index - 1);
    }

    public final Half2 minus(Half2 v) {
        v.getClass();
        return new Half2(Half.m108minus5SPjhV8(m152getXSjiOe_E(), v.m152getXSjiOe_E()), Half.m108minus5SPjhV8(m153getYSjiOe_E(), v.m153getYSjiOe_E()), null);
    }

    /* JADX INFO: renamed from: minus-FqSqZzs, reason: not valid java name */
    public final Half2 m155minusFqSqZzs(short v) {
        return new Half2(Half.m108minus5SPjhV8(m152getXSjiOe_E(), v), Half.m108minus5SPjhV8(m153getYSjiOe_E(), v), null);
    }

    public final Half2 plus(Half2 v) {
        v.getClass();
        return new Half2(Half.m112plus5SPjhV8(m152getXSjiOe_E(), v.m152getXSjiOe_E()), Half.m112plus5SPjhV8(m153getYSjiOe_E(), v.m153getYSjiOe_E()), null);
    }

    /* JADX INFO: renamed from: plus-FqSqZzs, reason: not valid java name */
    public final Half2 m156plusFqSqZzs(short v) {
        return new Half2(Half.m112plus5SPjhV8(m152getXSjiOe_E(), v), Half.m112plus5SPjhV8(m153getYSjiOe_E(), v), null);
    }

    /* JADX INFO: renamed from: set-2gewN4s, reason: not valid java name */
    public final void m158set2gewN4s(VectorComponent index, short v) {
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

    /* JADX INFO: renamed from: set-Zf4qYnQ, reason: not valid java name */
    public final void m160setZf4qYnQ(VectorComponent index1, VectorComponent index2, short v) {
        index1.getClass();
        index2.getClass();
        m158set2gewN4s(index1, v);
        m158set2gewN4s(index2, v);
    }

    /* JADX INFO: renamed from: setG-FqSqZzs, reason: not valid java name */
    public final void m161setGFqSqZzs(short s) {
        m166setYFqSqZzs(s);
    }

    /* JADX INFO: renamed from: setR-FqSqZzs, reason: not valid java name */
    public final void m162setRFqSqZzs(short s) {
        m165setXFqSqZzs(s);
    }

    public final void setRg(Half2 half2) {
        half2.getClass();
        m165setXFqSqZzs(half2.m152getXSjiOe_E());
        m166setYFqSqZzs(half2.m153getYSjiOe_E());
    }

    /* JADX INFO: renamed from: setS-FqSqZzs, reason: not valid java name */
    public final void m163setSFqSqZzs(short s) {
        m165setXFqSqZzs(s);
    }

    public final void setSt(Half2 half2) {
        half2.getClass();
        m165setXFqSqZzs(half2.m152getXSjiOe_E());
        m166setYFqSqZzs(half2.m153getYSjiOe_E());
    }

    /* JADX INFO: renamed from: setT-FqSqZzs, reason: not valid java name */
    public final void m164setTFqSqZzs(short s) {
        m166setYFqSqZzs(s);
    }

    /* JADX INFO: renamed from: setX-FqSqZzs, reason: not valid java name */
    public final void m165setXFqSqZzs(short s) {
        this.x = s;
    }

    public final void setXy(Half2 half2) {
        half2.getClass();
        m165setXFqSqZzs(half2.m152getXSjiOe_E());
        m166setYFqSqZzs(half2.m153getYSjiOe_E());
    }

    /* JADX INFO: renamed from: setY-FqSqZzs, reason: not valid java name */
    public final void m166setYFqSqZzs(short s) {
        this.y = s;
    }

    public final Half2 times(Half2 v) {
        v.getClass();
        return new Half2(Half.m115times5SPjhV8(m152getXSjiOe_E(), v.m152getXSjiOe_E()), Half.m115times5SPjhV8(m153getYSjiOe_E(), v.m153getYSjiOe_E()), null);
    }

    /* JADX INFO: renamed from: times-FqSqZzs, reason: not valid java name */
    public final Half2 m167timesFqSqZzs(short v) {
        return new Half2(Half.m115times5SPjhV8(m152getXSjiOe_E(), v), Half.m115times5SPjhV8(m153getYSjiOe_E(), v), null);
    }

    public final float[] toFloatArray() {
        return new float[]{Half.m119toFloatimpl(this.x), Half.m119toFloatimpl(this.y)};
    }

    public String toString() {
        return u.k("Half2(x=", Half.m124toStringimpl(this.x), ", y=", Half.m124toStringimpl(this.y), ")");
    }

    public final Half2 transform(Function1<? super Half, Half> block) {
        block.getClass();
        m165setXFqSqZzs(((Half) block.invoke(Half.m89boximpl(m152getXSjiOe_E()))).getV());
        m166setYFqSqZzs(((Half) block.invoke(Half.m89boximpl(m153getYSjiOe_E()))).getV());
        return this;
    }

    public final Half2 unaryMinus() {
        return new Half2(Half.m125unaryMinusSjiOe_E(this.x), Half.m125unaryMinusSjiOe_E(this.y), null);
    }

    /* JADX INFO: renamed from: set-Zf4qYnQ, reason: not valid java name */
    public final void m159setZf4qYnQ(int index1, int index2, short v) {
        m157set2gewN4s(index1, v);
        m157set2gewN4s(index2, v);
    }

    public final Half2 get(int index1, int index2) {
        return new Half2(m146getYoEgLc(index1), m146getYoEgLc(index2), null);
    }

    public /* synthetic */ Half2(short s, short s2, DefaultConstructorMarker defaultConstructorMarker) {
        this(s, s2);
    }

    private Half2(short s, short s2) {
        this.x = s;
        this.y = s2;
    }

    /* JADX INFO: renamed from: set-2gewN4s, reason: not valid java name */
    public final void m157set2gewN4s(int index, short v) {
        if (index == 0) {
            this.x = v;
        } else if (index == 1) {
            this.y = v;
        } else {
            k530.l("index must be in 0..1");
        }
    }

    public /* synthetic */ Half2(short s, DefaultConstructorMarker defaultConstructorMarker) {
        this(s);
    }

    private Half2(short s) {
        this(s, s, null);
    }

    /* JADX INFO: renamed from: get-YoEgL-c, reason: not valid java name */
    public final short m146getYoEgLc(int index) {
        if (index == 0) {
            return this.x;
        }
        if (index == 1) {
            return this.y;
        }
        k530.l("index must be in 0..1");
        return (short) 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Half2(Half2 half2) {
        this(half2.x, half2.y, null);
        half2.getClass();
    }
}
