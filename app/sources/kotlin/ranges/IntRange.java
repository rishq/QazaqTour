package kotlin.ranges;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import defpackage.pug;
import defpackage.qr4;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00052\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00030\u0004:\u0001\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/ranges/IntRange;", "Lkotlin/ranges/a;", "Lqr4;", "", "", "f", "pug", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class IntRange extends a implements qr4 {
    public static final pug f = new pug(null);
    public static final IntRange g = new IntRange(1, 0, 1);

    @Override // kotlin.ranges.a
    public final boolean equals(Object obj) {
        if (!(obj instanceof IntRange)) {
            return false;
        }
        if (isEmpty() && ((IntRange) obj).isEmpty()) {
            return true;
        }
        IntRange intRange = (IntRange) obj;
        return this.b == intRange.b && this.c == intRange.c;
    }

    @Override // defpackage.qr4
    public final Comparable f() {
        return Integer.valueOf(this.b);
    }

    @Override // kotlin.ranges.a
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.b * 31) + this.c;
    }

    @Override // kotlin.ranges.a, defpackage.qr4
    public final boolean isEmpty() {
        return this.b > this.c;
    }

    @Override // defpackage.qr4
    public final Comparable l() {
        return Integer.valueOf(this.c);
    }

    public final boolean n(int i) {
        return this.b <= i && i <= this.c;
    }

    @Override // kotlin.ranges.a
    public final String toString() {
        return this.b + CallerDataConverter.DEFAULT_RANGE_DELIMITER + this.c;
    }
}
