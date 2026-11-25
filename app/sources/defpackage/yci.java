package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yci implements Iterator, efh {
    public final CharSequence b;
    public byte c;
    public int d;
    public int e;
    public int f;

    public yci(CharSequence charSequence) {
        charSequence.getClass();
        this.b = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2;
        byte b = this.c;
        if (b != 0) {
            return b == 1;
        }
        if (this.f < 0) {
            this.c = (byte) 2;
            return false;
        }
        CharSequence charSequence = this.b;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i3 = this.d; i3 < length2; i3++) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i = (cCharAt == '\r' && (i2 = i3 + 1) < charSequence.length() && charSequence.charAt(i2) == '\n') ? 2 : 1;
                length = i3;
                this.c = (byte) 1;
                this.f = i;
                this.e = length;
                return true;
            }
        }
        i = -1;
        this.c = (byte) 1;
        this.f = i;
        this.e = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ea20.f();
            return null;
        }
        this.c = (byte) 0;
        int i = this.e;
        int i2 = this.d;
        this.d = this.f + i;
        return this.b.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
