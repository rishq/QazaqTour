package com.google.android.filament.utils;

import defpackage.jg3;
import defpackage.k530;
import defpackage.phd;
import defpackage.rr4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bG\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB%\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\u000bB\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\f\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u000eJ\u0011\u0010R\u001a\u00020\u00032\u0006\u0010S\u001a\u00020TH\u0086\u0002J\u0019\u0010R\u001a\u00020\n2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020TH\u0086\u0002J!\u0010R\u001a\u00020\f2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020T2\u0006\u0010W\u001a\u00020TH\u0086\u0002J)\u0010R\u001a\u00020\u00002\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020T2\u0006\u0010W\u001a\u00020T2\u0006\u0010X\u001a\u00020TH\u0086\u0002J\u0011\u0010R\u001a\u00020\u00032\u0006\u0010S\u001a\u00020YH\u0086\u0002J\u0019\u0010R\u001a\u00020\n2\u0006\u0010U\u001a\u00020Y2\u0006\u0010V\u001a\u00020YH\u0086\u0002J!\u0010R\u001a\u00020\f2\u0006\u0010U\u001a\u00020Y2\u0006\u0010V\u001a\u00020Y2\u0006\u0010W\u001a\u00020YH\u0086\u0002J)\u0010R\u001a\u00020\u00002\u0006\u0010U\u001a\u00020Y2\u0006\u0010V\u001a\u00020Y2\u0006\u0010W\u001a\u00020Y2\u0006\u0010X\u001a\u00020YH\u0086\u0002J\u0011\u0010Z\u001a\u00020\u00032\u0006\u0010S\u001a\u00020YH\u0086\nJ\u0019\u0010[\u001a\u00020\\2\u0006\u0010S\u001a\u00020Y2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J!\u0010[\u001a\u00020\\2\u0006\u0010U\u001a\u00020Y2\u0006\u0010V\u001a\u00020Y2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J)\u0010[\u001a\u00020\\2\u0006\u0010U\u001a\u00020Y2\u0006\u0010V\u001a\u00020Y2\u0006\u0010W\u001a\u00020Y2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J1\u0010[\u001a\u00020\\2\u0006\u0010U\u001a\u00020Y2\u0006\u0010V\u001a\u00020Y2\u0006\u0010W\u001a\u00020Y2\u0006\u0010X\u001a\u00020Y2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J\u0019\u0010[\u001a\u00020\\2\u0006\u0010S\u001a\u00020T2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J!\u0010[\u001a\u00020\\2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020T2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J)\u0010[\u001a\u00020\\2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020T2\u0006\u0010W\u001a\u00020T2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J1\u0010[\u001a\u00020\\2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020T2\u0006\u0010W\u001a\u00020T2\u0006\u0010X\u001a\u00020T2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J1\u0010a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010b\u001a\u00020\u00032\b\u0010c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010d\u001a\u00020YHÖ\u0001J\t\u0010e\u001a\u00020fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R&\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R&\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0012R&\u0010 \u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R&\u0010#\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\u0012R&\u0010&\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010\u0010\"\u0004\b(\u0010\u0012R&\u0010)\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010\u0010\"\u0004\b+\u0010\u0012R&\u0010,\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010\u0010\"\u0004\b.\u0010\u0012R&\u0010/\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b0\u0010\u0010\"\u0004\b1\u0010\u0012R&\u00102\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106R&\u00107\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b8\u00104\"\u0004\b9\u00106R&\u0010:\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b;\u00104\"\u0004\b<\u00106R&\u0010=\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR&\u0010B\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\bC\u0010?\"\u0004\bD\u0010AR&\u0010E\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\bF\u0010?\"\u0004\bG\u0010AR&\u0010H\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\bI\u0010J\"\u0004\bK\u0010\u000eR&\u0010L\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010J\"\u0004\bN\u0010\u000eR&\u0010O\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\bP\u0010J\"\u0004\bQ\u0010\u000e¨\u0006g"}, d2 = {"Lcom/google/android/filament/utils/Bool4;", "", "x", "", "y", "z", "w", "<init>", "(ZZZZ)V", "v", "Lcom/google/android/filament/utils/Bool2;", "(Lcom/google/android/filament/utils/Bool2;ZZ)V", "Lcom/google/android/filament/utils/Bool3;", "(Lcom/google/android/filament/utils/Bool3;Z)V", "(Lcom/google/android/filament/utils/Bool4;)V", "getX", "()Z", "setX", "(Z)V", "getY", "setY", "getZ", "setZ", "getW", "setW", "value", "r", "getR", "setR", "g", "getG", "setG", "b", "getB", "setB", "a", "getA", "setA", "s", "getS", "setS", "t", "getT", "setT", "p", "getP", "setP", "q", "getQ", "setQ", "xy", "getXy", "()Lcom/google/android/filament/utils/Bool2;", "setXy", "(Lcom/google/android/filament/utils/Bool2;)V", "rg", "getRg", "setRg", "st", "getSt", "setSt", "rgb", "getRgb", "()Lcom/google/android/filament/utils/Bool3;", "setRgb", "(Lcom/google/android/filament/utils/Bool3;)V", "xyz", "getXyz", "setXyz", "stp", "getStp", "setStp", "rgba", "getRgba", "()Lcom/google/android/filament/utils/Bool4;", "setRgba", "xyzw", "getXyzw", "setXyzw", "stpq", "getStpq", "setStpq", "get", "index", "Lcom/google/android/filament/utils/VectorComponent;", "index1", "index2", "index3", "index4", "", "invoke", "set", "", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Bool4 {
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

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

    public /* synthetic */ Bool4(boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4);
    }

    public static /* synthetic */ Bool4 copy$default(Bool4 bool4, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = bool4.x;
        }
        if ((i & 2) != 0) {
            z2 = bool4.y;
        }
        if ((i & 4) != 0) {
            z3 = bool4.z;
        }
        if ((i & 8) != 0) {
            z4 = bool4.w;
        }
        return bool4.copy(z, z2, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getZ() {
        return this.z;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getW() {
        return this.w;
    }

    public final Bool4 copy(boolean x, boolean y, boolean z, boolean w) {
        return new Bool4(x, y, z, w);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Bool4)) {
            return false;
        }
        Bool4 bool4 = (Bool4) other;
        return this.x == bool4.x && this.y == bool4.y && this.z == bool4.z && this.w == bool4.w;
    }

    public final boolean get(VectorComponent index) {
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
                return false;
        }
    }

    public final boolean getA() {
        return getW();
    }

    public final boolean getB() {
        return getZ();
    }

    public final boolean getG() {
        return getY();
    }

    public final boolean getP() {
        return getZ();
    }

    public final boolean getQ() {
        return getW();
    }

    public final boolean getR() {
        return getX();
    }

    public final Bool2 getRg() {
        return new Bool2(getX(), getY());
    }

    public final Bool3 getRgb() {
        return new Bool3(getX(), getY(), getZ());
    }

    public final Bool4 getRgba() {
        return new Bool4(getX(), getY(), getZ(), getW());
    }

    public final boolean getS() {
        return getX();
    }

    public final Bool2 getSt() {
        return new Bool2(getX(), getY());
    }

    public final Bool3 getStp() {
        return new Bool3(getX(), getY(), getZ());
    }

    public final Bool4 getStpq() {
        return new Bool4(getX(), getY(), getZ(), getW());
    }

    public final boolean getT() {
        return getY();
    }

    public final boolean getW() {
        return this.w;
    }

    public final boolean getX() {
        return this.x;
    }

    public final Bool2 getXy() {
        return new Bool2(getX(), getY());
    }

    public final Bool3 getXyz() {
        return new Bool3(getX(), getY(), getZ());
    }

    public final Bool4 getXyzw() {
        return new Bool4(getX(), getY(), getZ(), getW());
    }

    public final boolean getY() {
        return this.y;
    }

    public final boolean getZ() {
        return this.z;
    }

    public int hashCode() {
        return Boolean.hashCode(this.w) + jg3.b(jg3.b(Boolean.hashCode(this.x) * 31, 31, this.y), 31, this.z);
    }

    public final boolean invoke(int index) {
        return get(index - 1);
    }

    public final void set(VectorComponent index, boolean v) {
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

    public final void setA(boolean z) {
        setW(z);
    }

    public final void setB(boolean z) {
        setZ(z);
    }

    public final void setG(boolean z) {
        setY(z);
    }

    public final void setP(boolean z) {
        setZ(z);
    }

    public final void setQ(boolean z) {
        setW(z);
    }

    public final void setR(boolean z) {
        setX(z);
    }

    public final void setRg(Bool2 bool2) {
        bool2.getClass();
        setX(bool2.getX());
        setY(bool2.getY());
    }

    public final void setRgb(Bool3 bool3) {
        bool3.getClass();
        setX(bool3.getX());
        setY(bool3.getY());
        setZ(bool3.getZ());
    }

    public final void setRgba(Bool4 bool4) {
        bool4.getClass();
        setX(bool4.getX());
        setY(bool4.getY());
        setZ(bool4.getZ());
        setW(bool4.getW());
    }

    public final void setS(boolean z) {
        setX(z);
    }

    public final void setSt(Bool2 bool2) {
        bool2.getClass();
        setX(bool2.getX());
        setY(bool2.getY());
    }

    public final void setStp(Bool3 bool3) {
        bool3.getClass();
        setX(bool3.getX());
        setY(bool3.getY());
        setZ(bool3.getZ());
    }

    public final void setStpq(Bool4 bool4) {
        bool4.getClass();
        setX(bool4.getX());
        setY(bool4.getY());
        setZ(bool4.getZ());
        setW(bool4.getW());
    }

    public final void setT(boolean z) {
        setY(z);
    }

    public final void setW(boolean z) {
        this.w = z;
    }

    public final void setX(boolean z) {
        this.x = z;
    }

    public final void setXy(Bool2 bool2) {
        bool2.getClass();
        setX(bool2.getX());
        setY(bool2.getY());
    }

    public final void setXyz(Bool3 bool3) {
        bool3.getClass();
        setX(bool3.getX());
        setY(bool3.getY());
        setZ(bool3.getZ());
    }

    public final void setXyzw(Bool4 bool4) {
        bool4.getClass();
        setX(bool4.getX());
        setY(bool4.getY());
        setZ(bool4.getZ());
        setW(bool4.getW());
    }

    public final void setY(boolean z) {
        this.y = z;
    }

    public final void setZ(boolean z) {
        this.z = z;
    }

    public String toString() {
        boolean z = this.x;
        boolean z2 = this.y;
        return rr4.m(", w=", ")", phd.e("Bool4(x=", z, ", y=", z2, ", z="), this.z, this.w);
    }

    public Bool4(boolean z, boolean z2, boolean z3, boolean z4) {
        this.x = z;
        this.y = z2;
        this.z = z3;
        this.w = z4;
    }

    public Bool4() {
        this(false, false, false, false, 15, null);
    }

    public final void set(int index1, int index2, boolean v) {
        set(index1, v);
        set(index2, v);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Bool4(Bool2 bool2, boolean z, boolean z2) {
        this(bool2.getX(), bool2.getY(), z, z2);
        bool2.getClass();
    }

    public /* synthetic */ Bool4(Bool2 bool2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool2, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
    }

    public final Bool2 get(VectorComponent index1, VectorComponent index2) {
        index1.getClass();
        index2.getClass();
        return new Bool2(get(index1), get(index2));
    }

    public final void set(int index1, int index2, int index3, boolean v) {
        set(index1, v);
        set(index2, v);
        set(index3, v);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Bool4(Bool3 bool3, boolean z) {
        this(bool3.getX(), bool3.getY(), bool3.getZ(), z);
        bool3.getClass();
    }

    public final Bool3 get(VectorComponent index1, VectorComponent index2, VectorComponent index3) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        return new Bool3(get(index1), get(index2), get(index3));
    }

    public /* synthetic */ Bool4(Bool3 bool3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool3, (i & 2) != 0 ? false : z);
    }

    public final Bool4 get(VectorComponent index1, VectorComponent index2, VectorComponent index3, VectorComponent index4) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        index4.getClass();
        return new Bool4(get(index1), get(index2), get(index3), get(index4));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Bool4(Bool4 bool4) {
        this(bool4.x, bool4.y, bool4.z, bool4.w);
        bool4.getClass();
    }

    public final boolean get(int index) {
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
        return false;
    }

    public final void set(int index1, int index2, int index3, int index4, boolean v) {
        set(index1, v);
        set(index2, v);
        set(index3, v);
        set(index4, v);
    }

    public final void set(int index, boolean v) {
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

    public final Bool2 get(int index1, int index2) {
        return new Bool2(get(index1), get(index2));
    }

    public final Bool3 get(int index1, int index2, int index3) {
        return new Bool3(get(index1), get(index2), get(index3));
    }

    public final Bool4 get(int index1, int index2, int index3, int index4) {
        return new Bool4(get(index1), get(index2), get(index3), get(index4));
    }

    public final void set(VectorComponent index1, VectorComponent index2, boolean v) {
        index1.getClass();
        index2.getClass();
        set(index1, v);
        set(index2, v);
    }

    public final void set(VectorComponent index1, VectorComponent index2, VectorComponent index3, boolean v) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        set(index1, v);
        set(index2, v);
        set(index3, v);
    }

    public final void set(VectorComponent index1, VectorComponent index2, VectorComponent index3, VectorComponent index4, boolean v) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        index4.getClass();
        set(index1, v);
        set(index2, v);
        set(index3, v);
        set(index4, v);
    }
}
