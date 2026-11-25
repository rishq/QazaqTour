package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b33 extends c33 {
    /* JADX WARN: Illegal instructions before constructor call */
    public b33(String str, String str2) {
        char[] charArray = str2.toCharArray();
        super(new z23(str, charArray), (Character) '=');
        ln1.w(charArray.length == 64);
    }

    @Override // defpackage.c33
    public final void b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        ln1.D(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = i2 + 2;
            int i5 = ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2] & 255) << 16);
            i2 += 3;
            int i6 = i5 | (bArr[i4] & 255);
            z23 z23Var = this.a;
            char[] cArr = z23Var.b;
            char[] cArr2 = z23Var.b;
            sb.append(cArr[i6 >>> 18]);
            sb.append(cArr2[(i6 >>> 12) & 63]);
            sb.append(cArr2[(i6 >>> 6) & 63]);
            sb.append(cArr2[i6 & 63]);
        }
        if (i2 < i) {
            a(i2, i - i2, sb, bArr);
        }
    }
}
