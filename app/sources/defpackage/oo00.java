package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oo00 {
    public final int[] a;
    public final List b;
    public final int c;
    public final List d;

    public oo00(int[] iArr, List list, int i, List list2) {
        iArr.getClass();
        list.getClass();
        this.a = iArr;
        this.b = list;
        this.c = i;
        this.d = list2;
        if (iArr.length == 0) {
            k530.l("originalPageOffsets cannot be empty when constructing TransformablePage");
            throw null;
        }
        if (list2 == null || list2.size() == list.size()) {
            return;
        }
        list2.getClass();
        vaz.i(list2.size(), list.size(), ") is provided, it must be same length as data (size = ", "If originalIndices (size = ");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || oo00.class != obj.getClass()) {
            return false;
        }
        oo00 oo00Var = (oo00) obj;
        return Arrays.equals(this.a, oo00Var.a) && Intrinsics.f(this.b, oo00Var.b) && this.c == oo00Var.c && Intrinsics.f(this.d, oo00Var.d);
    }

    public final int hashCode() {
        int iB = (fbu.b(Arrays.hashCode(this.a) * 31, 31, this.b) + this.c) * 31;
        List list = this.d;
        return iB + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransformablePage(originalPageOffsets=");
        sb.append(Arrays.toString(this.a));
        sb.append(", data=");
        sb.append(this.b);
        sb.append(", hintOriginalPageOffset=");
        sb.append(this.c);
        sb.append(", hintOriginalIndices=");
        return phd.c(CoreConstants.RIGHT_PARENTHESIS_CHAR, this.d, sb);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public oo00(int i, List list) {
        this(new int[]{i}, list, i, null);
        list.getClass();
    }
}
