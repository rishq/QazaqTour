package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jyw implements Iterator {
    public String c;
    public final CharSequence d;
    public final hi4 e;
    public final /* synthetic */ byte h;
    public final /* synthetic */ kyw i;
    public k3 b = k3.NOT_READY;
    public int f = 0;
    public int g = Integer.MAX_VALUE;

    public jyw(kyw kywVar, zxm zxmVar, CharSequence charSequence, byte b) {
        this.h = b;
        this.i = kywVar;
        this.e = (hi4) zxmVar.c;
        this.d = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        int length;
        hi4 hi4Var;
        k3 k3Var = this.b;
        k3 k3Var2 = k3.FAILED;
        ln1.F(k3Var != k3Var2);
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            this.b = k3Var2;
            int i = this.f;
            while (true) {
                int length2 = this.f;
                if (length2 != -1) {
                    byte b = this.h;
                    kyw kywVar = this.i;
                    CharSequence charSequence = this.d;
                    switch (b) {
                        case 0:
                            ii4 ii4Var = (ii4) ((ykg) kywVar).c;
                            int length3 = charSequence.length();
                            ln1.C(length2, length3);
                            while (true) {
                                if (length2 >= length3) {
                                    length2 = -1;
                                } else if (!ii4Var.a(charSequence.charAt(length2))) {
                                    length2++;
                                }
                                break;
                            }
                            break;
                        default:
                            String str = ((d860) kywVar).c;
                            int length4 = str.length();
                            int length5 = charSequence.length() - length4;
                            while (true) {
                                if (length2 > length5) {
                                    length2 = -1;
                                    break;
                                } else {
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= length4) {
                                            break;
                                        } else if (charSequence.charAt(i2 + length2) != str.charAt(i2)) {
                                            length2++;
                                        } else {
                                            i2++;
                                        }
                                    }
                                }
                            }
                            break;
                    }
                    if (length2 == -1) {
                        length2 = charSequence.length();
                        this.f = -1;
                        length = -1;
                    } else {
                        switch (b) {
                            case 0:
                                length = length2 + 1;
                                break;
                            default:
                                length = ((d860) kywVar).c.length() + length2;
                                break;
                        }
                        this.f = length;
                    }
                    if (length == i) {
                        int i3 = length + 1;
                        this.f = i3;
                        if (i3 > charSequence.length()) {
                            this.f = -1;
                        }
                    } else {
                        while (true) {
                            hi4Var = this.e;
                            if (i < length2 && hi4Var.a(charSequence.charAt(i))) {
                                i++;
                            }
                        }
                        while (length2 > i && hi4Var.a(charSequence.charAt(length2 - 1))) {
                            length2--;
                        }
                        int i4 = this.g;
                        if (i4 == 1) {
                            length2 = charSequence.length();
                            this.f = -1;
                            while (length2 > i && hi4Var.a(charSequence.charAt(length2 - 1))) {
                                length2--;
                            }
                        } else {
                            this.g = i4 - 1;
                        }
                        string = charSequence.subSequence(i, length2).toString();
                    }
                } else {
                    this.b = k3.DONE;
                    string = null;
                }
            }
            this.c = string;
            if (this.b != k3.DONE) {
                this.b = k3.READY;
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
        this.b = k3.NOT_READY;
        String str = this.c;
        this.c = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
