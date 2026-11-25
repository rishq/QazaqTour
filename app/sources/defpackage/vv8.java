package defpackage;

import java.util.Iterator;
import kotlin.Pair;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vv8 implements Iterator, efh {
    public int b = -1;
    public int c;
    public int d;
    public IntRange e;
    public int f;
    public final /* synthetic */ wv8 g;

    public vv8(wv8 wv8Var) {
        this.g = wv8Var;
        int iD = ixr.d(0, 0, wv8Var.a.length());
        this.c = iD;
        this.d = iD;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    public final void a() {
        Pair pair;
        wv8 wv8Var = this.g;
        CharSequence charSequence = wv8Var.a;
        int i = this.d;
        if (i < 0) {
            this.b = 0;
            this.e = null;
            return;
        }
        int i2 = wv8Var.b;
        if (i2 > 0) {
            int i3 = this.f + 1;
            this.f = i3;
            if (i3 >= i2) {
                this.e = new IntRange(this.c, StringsKt.P(charSequence), 1);
                this.d = -1;
            } else if (i > charSequence.length() && (pair = (Pair) wv8Var.c.invoke(charSequence, Integer.valueOf(this.d))) != null) {
                int iIntValue = ((Number) pair.b).intValue();
                int iIntValue2 = ((Number) pair.c).intValue();
                this.e = ixr.l(this.c, iIntValue);
                int i4 = iIntValue + iIntValue2;
                this.c = i4;
                this.d = i4 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.e = new IntRange(this.c, StringsKt.P(charSequence), 1);
                this.d = -1;
            }
        } else if (i > charSequence.length()) {
            this.e = new IntRange(this.c, StringsKt.P(charSequence), 1);
            this.d = -1;
        } else {
            int iIntValue3 = ((Number) pair.b).intValue();
            int iIntValue4 = ((Number) pair.c).intValue();
            this.e = ixr.l(this.c, iIntValue3);
            int i5 = iIntValue3 + iIntValue4;
            this.c = i5;
            this.d = i5 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.b = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b == -1) {
            a();
        }
        return this.b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b == -1) {
            a();
        }
        if (this.b == 0) {
            ea20.f();
            return null;
        }
        IntRange intRange = this.e;
        intRange.getClass();
        this.e = null;
        this.b = -1;
        return intRange;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
