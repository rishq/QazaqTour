package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class maw implements fsp {
    public static final law Companion = new law();
    public static final maw c = new maw(null, 3);
    public static final maw d = new maw(0, 1);
    public static final maw e = new maw(1, 1);
    public static final maw f = new maw(null, 2);
    public final Integer a;
    public final Integer b;

    public maw(Integer num, int i) {
        Integer num2 = (i & 1) != 0 ? null : 1;
        num = (i & 2) != 0 ? null : num;
        this.a = num2;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof maw)) {
            return false;
        }
        maw mawVar = (maw) obj;
        return Intrinsics.f(this.a, mawVar.a) && Intrinsics.f(this.b, mawVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "SightsAndClimbsUpsellPayload(freeCount=" + this.a + ", overlayOption=" + this.b + ")";
    }

    public /* synthetic */ maw(int i, Integer num, Integer num2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
    }
}
