package com.google.android.filament.utils;

import defpackage.k530;
import defpackage.yjx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\bJ\u0011\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(H\u0086\u0002J\u0019\u0010&\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0086\u0002J\u0011\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020+H\u0086\u0002J\u0019\u0010&\u001a\u00020\u00002\u0006\u0010)\u001a\u00020+2\u0006\u0010*\u001a\u00020+H\u0086\u0002J\u0011\u0010,\u001a\u00020\u00032\u0006\u0010'\u001a\u00020+H\u0086\nJ\u0019\u0010-\u001a\u00020.2\u0006\u0010'\u001a\u00020+2\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\u0002J!\u0010-\u001a\u00020.2\u0006\u0010)\u001a\u00020+2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\u0002J\u0019\u0010-\u001a\u00020.2\u0006\u0010'\u001a\u00020(2\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\u0002J!\u0010-\u001a\u00020.2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\u0002J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u001d\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u00102\u001a\u00020\u00032\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020+HÖ\u0001J\t\u00105\u001a\u000206HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR&\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR&\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR&\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\fR&\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\fR&\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\bR&\u0010 \u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010\bR&\u0010#\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010\u001e\"\u0004\b%\u0010\b¨\u00067"}, d2 = {"Lcom/google/android/filament/utils/Bool2;", "", "x", "", "y", "<init>", "(ZZ)V", "v", "(Lcom/google/android/filament/utils/Bool2;)V", "getX", "()Z", "setX", "(Z)V", "getY", "setY", "value", "r", "getR", "setR", "g", "getG", "setG", "s", "getS", "setS", "t", "getT", "setT", "xy", "getXy", "()Lcom/google/android/filament/utils/Bool2;", "setXy", "rg", "getRg", "setRg", "st", "getSt", "setSt", "get", "index", "Lcom/google/android/filament/utils/VectorComponent;", "index1", "index2", "", "invoke", "set", "", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Bool2 {
    private boolean x;
    private boolean y;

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

    public /* synthetic */ Bool2(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
    }

    public static /* synthetic */ Bool2 copy$default(Bool2 bool2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = bool2.x;
        }
        if ((i & 2) != 0) {
            z2 = bool2.y;
        }
        return bool2.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getY() {
        return this.y;
    }

    public final Bool2 copy(boolean x, boolean y) {
        return new Bool2(x, y);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Bool2)) {
            return false;
        }
        Bool2 bool2 = (Bool2) other;
        return this.x == bool2.x && this.y == bool2.y;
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
            default:
                k530.l("index must be X, Y, R, G, S or T");
                return false;
        }
    }

    public final boolean getG() {
        return getY();
    }

    public final boolean getR() {
        return getX();
    }

    public final Bool2 getRg() {
        return new Bool2(getX(), getY());
    }

    public final boolean getS() {
        return getX();
    }

    public final Bool2 getSt() {
        return new Bool2(getX(), getY());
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

    public final boolean getY() {
        return this.y;
    }

    public int hashCode() {
        return Boolean.hashCode(this.y) + (Boolean.hashCode(this.x) * 31);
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
            default:
                k530.l("index must be X, Y, R, G, S or T");
                break;
        }
    }

    public final void setG(boolean z) {
        setY(z);
    }

    public final void setR(boolean z) {
        setX(z);
    }

    public final void setRg(Bool2 bool2) {
        bool2.getClass();
        setX(bool2.getX());
        setY(bool2.getY());
    }

    public final void setS(boolean z) {
        setX(z);
    }

    public final void setSt(Bool2 bool2) {
        bool2.getClass();
        setX(bool2.getX());
        setY(bool2.getY());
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

    public final void setY(boolean z) {
        this.y = z;
    }

    public String toString() {
        return yjx.k("Bool2(x=", this.x, ", y=", this.y, ")");
    }

    public Bool2(boolean z, boolean z2) {
        this.x = z;
        this.y = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Bool2() {
        boolean z = false;
        this(z, z, 3, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Bool2(Bool2 bool2) {
        this(bool2.x, bool2.y);
        bool2.getClass();
    }

    public final void set(int index1, int index2, boolean v) {
        set(index1, v);
        set(index2, v);
    }

    public final Bool2 get(VectorComponent index1, VectorComponent index2) {
        index1.getClass();
        index2.getClass();
        return new Bool2(get(index1), get(index2));
    }

    public final void set(int index, boolean v) {
        if (index == 0) {
            this.x = v;
        } else if (index == 1) {
            this.y = v;
        } else {
            k530.l("index must be in 0..1");
        }
    }

    public final boolean get(int index) {
        if (index == 0) {
            return this.x;
        }
        if (index == 1) {
            return this.y;
        }
        k530.l("index must be in 0..1");
        return false;
    }

    public final void set(VectorComponent index1, VectorComponent index2, boolean v) {
        index1.getClass();
        index2.getClass();
        set(index1, v);
        set(index2, v);
    }

    public final Bool2 get(int index1, int index2) {
        return new Bool2(get(index1), get(index2));
    }
}
