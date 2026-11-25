package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class yz50 implements Iterator {
    public String b;
    public final CharSequence d;
    public byte c = 2;
    public int e = 0;
    public int f = Integer.MAX_VALUE;

    public yz50(CharSequence charSequence) {
        this.d = charSequence;
    }

    public int b(int i) {
        int i2 = i + 4000;
        if (i2 < this.d.length()) {
            return i2;
        }
        return -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int iA;
        byte b = this.c;
        if (b == 4) {
            ea20.q();
            return false;
        }
        int i = b - 1;
        String string = null;
        if (b == 0) {
            throw null;
        }
        if (i == 0) {
            return true;
        }
        if (i != 2) {
            this.c = (byte) 4;
            int i2 = this.e;
            while (true) {
                int i3 = this.e;
                if (i3 == -1) {
                    this.c = (byte) 3;
                    break;
                }
                int iB = b(i3);
                CharSequence charSequence = this.d;
                if (iB == -1) {
                    iB = charSequence.length();
                    this.e = -1;
                    iA = -1;
                } else {
                    iA = a(iB);
                    this.e = iA;
                }
                if (iA != i2) {
                    if (i2 < iB) {
                        charSequence.charAt(i2);
                    }
                    if (i2 < iB) {
                        charSequence.charAt(iB - 1);
                    }
                    int i4 = this.f;
                    if (i4 == 1) {
                        iB = charSequence.length();
                        this.e = -1;
                        if (iB > i2) {
                            charSequence.charAt(iB - 1);
                        }
                    } else {
                        this.f = i4 - 1;
                    }
                    string = charSequence.subSequence(i2, iB).toString();
                    break;
                }
                int i5 = iA + 1;
                this.e = i5;
                if (i5 > charSequence.length()) {
                    this.e = -1;
                }
            }
            this.b = string;
            if (this.c != 3) {
                this.c = (byte) 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ea20.f();
            return null;
        }
        this.c = (byte) 2;
        String str = this.b;
        this.b = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public int a(int i) {
        return i;
    }
}
