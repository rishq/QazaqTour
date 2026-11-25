package defpackage;

import java.util.Iterator;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ugx implements Sequence, du9 {
    public final Sequence a;
    public final int b;
    public final int c;

    public ugx(Sequence sequence, int i, int i2) {
        sequence.getClass();
        this.a = sequence;
        this.b = i;
        this.c = i2;
        if (i < 0) {
            wg3.l(fbu.f(i, "startIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 < 0) {
            wg3.l(fbu.f(i2, "endIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 >= i) {
            return;
        }
        wg3.l(d6e.l("endIndex should be not less than startIndex, but was ", i2, i, " < "));
        throw null;
    }

    @Override // defpackage.du9
    public final Sequence a(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return i >= i2 - i3 ? iaa.a : new ugx(this.a, i3 + i, i2);
    }

    @Override // defpackage.du9
    public final Sequence b(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return i >= i2 - i3 ? this : new ugx(this.a, i3, i + i3);
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new chl(this);
    }
}
