package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class lia {
    public static final kia Companion = new kia();
    public final Integer a;

    public /* synthetic */ lia(Integer num, int i) {
        if (1 == (i & 1)) {
            this.a = num;
        } else {
            waj.j0(i, 1, jia.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lia) && Intrinsics.f(this.a, ((lia) obj).a);
    }

    public final int hashCode() {
        Integer num = this.a;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        return "MetaApiModel(count=" + this.a + ")";
    }
}
