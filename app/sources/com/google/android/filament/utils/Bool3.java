package com.google.android.filament.utils;

import defpackage.jg3;
import defpackage.k530;
import defpackage.phd;
import defpackage.u;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u000bJ\u0011\u0010<\u001a\u00020\u00032\u0006\u0010=\u001a\u00020>H\u0086\u0002J\u0019\u0010<\u001a\u00020\t2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020>H\u0086\u0002J!\u0010<\u001a\u00020\u00002\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020>2\u0006\u0010A\u001a\u00020>H\u0086\u0002J\u0011\u0010<\u001a\u00020\u00032\u0006\u0010=\u001a\u00020BH\u0086\u0002J\u0019\u0010<\u001a\u00020\t2\u0006\u0010?\u001a\u00020B2\u0006\u0010@\u001a\u00020BH\u0086\u0002J!\u0010<\u001a\u00020\u00002\u0006\u0010?\u001a\u00020B2\u0006\u0010@\u001a\u00020B2\u0006\u0010A\u001a\u00020BH\u0086\u0002J\u0011\u0010C\u001a\u00020\u00032\u0006\u0010=\u001a\u00020BH\u0086\nJ\u0019\u0010D\u001a\u00020E2\u0006\u0010=\u001a\u00020B2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002J!\u0010D\u001a\u00020E2\u0006\u0010?\u001a\u00020B2\u0006\u0010@\u001a\u00020B2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002J)\u0010D\u001a\u00020E2\u0006\u0010?\u001a\u00020B2\u0006\u0010@\u001a\u00020B2\u0006\u0010A\u001a\u00020B2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002J\u0019\u0010D\u001a\u00020E2\u0006\u0010=\u001a\u00020>2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002J!\u0010D\u001a\u00020E2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020>2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002J)\u0010D\u001a\u00020E2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020>2\u0006\u0010A\u001a\u00020>2\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J'\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010J\u001a\u00020\u00032\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010L\u001a\u00020BHÖ\u0001J\t\u0010M\u001a\u00020NHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR&\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR&\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR&\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u000fR&\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010\u000fR&\u0010!\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010\u000fR&\u0010$\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010\u000fR&\u0010'\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R&\u0010,\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R&\u0010/\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b0\u0010)\"\u0004\b1\u0010+R&\u00102\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u0010\u000bR&\u00106\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00104\"\u0004\b8\u0010\u000bR&\u00109\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b:\u00104\"\u0004\b;\u0010\u000b¨\u0006O"}, d2 = {"Lcom/google/android/filament/utils/Bool3;", "", "x", "", "y", "z", "<init>", "(ZZZ)V", "v", "Lcom/google/android/filament/utils/Bool2;", "(Lcom/google/android/filament/utils/Bool2;Z)V", "(Lcom/google/android/filament/utils/Bool3;)V", "getX", "()Z", "setX", "(Z)V", "getY", "setY", "getZ", "setZ", "value", "r", "getR", "setR", "g", "getG", "setG", "b", "getB", "setB", "s", "getS", "setS", "t", "getT", "setT", "p", "getP", "setP", "xy", "getXy", "()Lcom/google/android/filament/utils/Bool2;", "setXy", "(Lcom/google/android/filament/utils/Bool2;)V", "rg", "getRg", "setRg", "st", "getSt", "setSt", "rgb", "getRgb", "()Lcom/google/android/filament/utils/Bool3;", "setRgb", "xyz", "getXyz", "setXyz", "stp", "getStp", "setStp", "get", "index", "Lcom/google/android/filament/utils/VectorComponent;", "index1", "index2", "index3", "", "invoke", "set", "", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Bool3 {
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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ Bool3(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
    }

    public static /* synthetic */ Bool3 copy$default(Bool3 bool3, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = bool3.x;
        }
        if ((i & 2) != 0) {
            z2 = bool3.y;
        }
        if ((i & 4) != 0) {
            z3 = bool3.z;
        }
        return bool3.copy(z, z2, z3);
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

    public final Bool3 copy(boolean x, boolean y, boolean z) {
        return new Bool3(x, y, z);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Bool3)) {
            return false;
        }
        Bool3 bool3 = (Bool3) other;
        return this.x == bool3.x && this.y == bool3.y && this.z == bool3.z;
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
            default:
                k530.l("index must be X, Y, Z, R, G, B, S, T or P");
                return false;
        }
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

    public final boolean getR() {
        return getX();
    }

    public final Bool2 getRg() {
        return new Bool2(getX(), getY());
    }

    public final Bool3 getRgb() {
        return new Bool3(getX(), getY(), getZ());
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

    public final boolean getT() {
        return getY();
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

    public final boolean getY() {
        return this.y;
    }

    public final boolean getZ() {
        return this.z;
    }

    public int hashCode() {
        return Boolean.hashCode(this.z) + jg3.b(Boolean.hashCode(this.x) * 31, 31, this.y);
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
            default:
                k530.l("index must be X, Y, Z, R, G, B, S, T or P");
                break;
        }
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

    public final void setT(boolean z) {
        setY(z);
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

    public final void setY(boolean z) {
        this.y = z;
    }

    public final void setZ(boolean z) {
        this.z = z;
    }

    public String toString() {
        boolean z = this.x;
        boolean z2 = this.y;
        return u.m(")", phd.e("Bool3(x=", z, ", y=", z2, ", z="), this.z);
    }

    public Bool3(boolean z, boolean z2, boolean z3) {
        this.x = z;
        this.y = z2;
        this.z = z3;
    }

    public Bool3() {
        this(false, false, false, 7, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Bool3(Bool2 bool2, boolean z) {
        this(bool2.getX(), bool2.getY(), z);
        bool2.getClass();
    }

    public /* synthetic */ Bool3(Bool2 bool2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool2, (i & 2) != 0 ? false : z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Bool3(Bool3 bool3) {
        this(bool3.x, bool3.y, bool3.z);
        bool3.getClass();
    }

    public final Bool2 get(VectorComponent index1, VectorComponent index2) {
        index1.getClass();
        index2.getClass();
        return new Bool2(get(index1), get(index2));
    }

    public final void set(int index1, int index2, boolean v) {
        set(index1, v);
        set(index2, v);
    }

    public final Bool3 get(VectorComponent index1, VectorComponent index2, VectorComponent index3) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        return new Bool3(get(index1), get(index2), get(index3));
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
        k530.l("index must be in 0..2");
        return false;
    }

    public final void set(int index1, int index2, int index3, boolean v) {
        set(index1, v);
        set(index2, v);
        set(index3, v);
    }

    public final void set(int index, boolean v) {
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

    public final Bool2 get(int index1, int index2) {
        return new Bool2(get(index1), get(index2));
    }

    public final Bool3 get(int index1, int index2, int index3) {
        return new Bool3(get(index1), get(index2), get(index3));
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
}
