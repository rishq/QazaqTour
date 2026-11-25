package kotlin.ranges;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import defpackage.efh;
import defpackage.k530;
import defpackage.nug;
import defpackage.oug;
import defpackage.vbh;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class a implements Iterable, efh {
    public static final nug e = new nug(null);
    public final int b;
    public final int c;
    public final int d;

    public a(int i, int i2, int i3) {
        if (i3 == 0) {
            k530.l("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            k530.l("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.b = i;
        this.c = vbh.M(i, i2, i3);
        this.d = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (isEmpty() && ((a) obj).isEmpty()) {
            return true;
        }
        a aVar = (a) obj;
        return this.b == aVar.b && this.c == aVar.c && this.d == aVar.d;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.b * 31) + this.c) * 31) + this.d;
    }

    public boolean isEmpty() {
        int i = this.c;
        int i2 = this.d;
        int i3 = this.b;
        if (i2 > 0) {
            return i3 > i;
        }
        return i3 < i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new oug(this.b, this.c, this.d);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.c;
        int i2 = this.d;
        int i3 = this.b;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(CallerDataConverter.DEFAULT_RANGE_DELIMITER);
            sb.append(i);
            sb.append(" step ");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i2);
        }
        return sb.toString();
    }
}
