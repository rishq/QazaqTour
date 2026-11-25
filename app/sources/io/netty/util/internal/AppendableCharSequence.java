package io.netty.util.internal;

import ch.qos.logback.core.CoreConstants;
import defpackage.d6e;
import defpackage.ea20;
import defpackage.fbu;
import defpackage.k530;
import defpackage.rr4;
import defpackage.wg3;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class AppendableCharSequence implements CharSequence, Appendable {
    private char[] chars;
    private int pos;

    private AppendableCharSequence(char[] cArr) {
        this.chars = ObjectUtil.checkNonEmpty(cArr, "chars");
        this.pos = cArr.length;
    }

    private static char[] expand(char[] cArr, int i, int i2) {
        int length = cArr.length;
        do {
            length <<= 1;
            if (length < 0) {
                ea20.q();
                return null;
            }
        } while (i > length);
        char[] cArr2 = new char[length];
        System.arraycopy(cArr, 0, cArr2, 0, i2);
        return cArr2;
    }

    @Override // java.lang.Appendable
    public AppendableCharSequence append(CharSequence charSequence, int i, int i2) {
        if (charSequence.length() < i2) {
            StringBuilder sbO = fbu.o(i2, "expected: csq.length() >= (", "),but actual is (");
            sbO.append(charSequence.length());
            sbO.append(")");
            throw new IndexOutOfBoundsException(sbO.toString());
        }
        int i3 = i2 - i;
        char[] cArrExpand = this.chars;
        int length = cArrExpand.length;
        int i4 = this.pos;
        if (i3 > length - i4) {
            cArrExpand = expand(cArrExpand, i4 + i3, i4);
            this.chars = cArrExpand;
        }
        if (charSequence instanceof AppendableCharSequence) {
            System.arraycopy(((AppendableCharSequence) charSequence).chars, i, cArrExpand, this.pos, i3);
            this.pos += i3;
            return this;
        }
        while (i < i2) {
            char[] cArr = this.chars;
            int i5 = this.pos;
            this.pos = i5 + 1;
            cArr[i5] = charSequence.charAt(i);
            i++;
        }
        return this;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        if (i <= this.pos) {
            return this.chars[i];
        }
        throw new IndexOutOfBoundsException();
    }

    public char charAtUnsafe(int i) {
        return this.chars[i];
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.pos;
    }

    public void reset() {
        this.pos = 0;
    }

    public void setLength(int i) {
        if (i < 0 || i > this.pos) {
            k530.l(rr4.p(fbu.o(i, "length: ", " (length: >= 0, <= "), this.pos, CoreConstants.RIGHT_PARENTHESIS_CHAR));
        } else {
            this.pos = i;
        }
    }

    @Override // java.lang.CharSequence
    public AppendableCharSequence subSequence(int i, int i2) {
        char[] cArr = this.chars;
        return i == i2 ? new AppendableCharSequence(Math.min(16, cArr.length)) : new AppendableCharSequence(Arrays.copyOfRange(cArr, i, i2));
    }

    public String subStringUnsafe(int i, int i2) {
        return new String(this.chars, i, i2 - i);
    }

    public String substring(int i, int i2) {
        int i3 = i2 - i;
        int i4 = this.pos;
        if (i <= i4 && i3 <= i4) {
            return new String(this.chars, i, i3);
        }
        wg3.m(d6e.q(new StringBuilder("expected: start and length <= ("), ")", this.pos));
        return null;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return new String(this.chars, 0, this.pos);
    }

    public AppendableCharSequence(int i) {
        this.chars = new char[ObjectUtil.checkPositive(i, "length")];
    }

    @Override // java.lang.Appendable
    public AppendableCharSequence append(char c) {
        int i = this.pos;
        char[] cArr = this.chars;
        if (i == cArr.length) {
            char[] cArr2 = new char[cArr.length << 1];
            this.chars = cArr2;
            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
        }
        char[] cArr3 = this.chars;
        int i2 = this.pos;
        this.pos = i2 + 1;
        cArr3[i2] = c;
        return this;
    }

    @Override // java.lang.Appendable
    public AppendableCharSequence append(CharSequence charSequence) {
        return append(charSequence, 0, charSequence.length());
    }
}
