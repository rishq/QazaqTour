package defpackage;

import androidx.compose.runtime.b;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ozh implements w5x {
    public final byte b;
    public final short c;
    public final uhl d;
    public int e;

    /* JADX WARN: Multi-variable type inference failed */
    public ozh(int i, int i2, int i3) {
        this.b = i2;
        this.c = i3;
        int i4 = (i / i2) * i2;
        this.d = b.d(ixr.l(Math.max(i4 - i3, 0), i4 + i2 + i3), vlf.t);
        this.e = i;
    }

    public final void c(int i) {
        if (i != this.e) {
            this.e = i;
            byte b = this.b;
            int i2 = (i / b) * b;
            short s = this.c;
            ((nqw) this.d).setValue(ixr.l(Math.max(i2 - s, 0), i2 + b + s));
        }
    }

    @Override // defpackage.w5x
    public final Object getValue() {
        return (IntRange) ((nqw) this.d).getValue();
    }
}
