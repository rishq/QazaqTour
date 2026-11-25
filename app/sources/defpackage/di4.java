package defpackage;

import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class di4 implements CharSequence {
    public final char[] b;
    public int c;

    public di4(char[] cArr) {
        this.b = cArr;
        this.c = cArr.length;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.b[i];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.c;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return c.i(this.b, i, Math.min(i2, this.c));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        int i = this.c;
        return c.i(this.b, 0, Math.min(i, i));
    }
}
