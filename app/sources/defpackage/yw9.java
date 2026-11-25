package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yw9 {
    public final Integer a;
    public final Integer b;

    public /* synthetic */ yw9(Integer num) {
        this(num, Integer.valueOf(R.dimen.space_24));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yw9)) {
            return false;
        }
        yw9 yw9Var = (yw9) obj;
        return Intrinsics.f(this.a, yw9Var.a) && Intrinsics.f(this.b, yw9Var.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 961;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "Margins(topResId=" + this.a + ", bottomResId=null, horizontalResId=" + this.b + ")";
    }

    public yw9(Integer num, Integer num2) {
        this.a = num;
        this.b = num2;
    }
}
