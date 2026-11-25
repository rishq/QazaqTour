package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lox {
    public final Integer a;
    public final Integer b;

    public /* synthetic */ lox(Integer num, int i) {
        this((i & 1) != 0 ? Integer.valueOf(R.string.list_item_type_separator) : num, (Integer) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lox)) {
            return false;
        }
        lox loxVar = (lox) obj;
        return Intrinsics.f(this.a, loxVar.a) && Intrinsics.f(this.b, loxVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "SubtitleSeparator(stringResourceId=" + this.a + ", styleResourceId=" + this.b + ")";
    }

    public lox(Integer num, Integer num2) {
        this.a = num;
        this.b = num2;
    }
}
