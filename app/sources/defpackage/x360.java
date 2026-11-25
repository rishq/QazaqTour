package defpackage;

import com.google.android.gms.internal.ads.zzfyg;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x360 extends z360 {
    public final char[] e;

    public x360(w360 w360Var) {
        super(w360Var, (Character) null);
        this.e = new char[512];
        char[] cArr = w360Var.b;
        oz50.i(cArr.length == 16);
        for (int i = 0; i < 256; i++) {
            char[] cArr2 = this.e;
            cArr2[i] = cArr[i >>> 4];
            cArr2[i | 256] = cArr[i & 15];
        }
    }

    @Override // defpackage.z360
    public final int a(byte[] bArr, CharSequence charSequence) throws zzfyg {
        if (charSequence.length() % 2 == 1) {
            throw new zzfyg(fbu.f(charSequence.length(), "Invalid input length "));
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            char cCharAt = charSequence.charAt(i);
            w360 w360Var = this.a;
            bArr[i2] = (byte) ((w360Var.a(cCharAt) << 4) | w360Var.a(charSequence.charAt(i + 1)));
            i += 2;
            i2++;
        }
        return i2;
    }

    @Override // defpackage.z360
    public final z360 b(w360 w360Var, Character ch2) {
        return new x360(w360Var);
    }

    @Override // defpackage.z360
    public final void c(StringBuilder sb, byte[] bArr, int i) {
        oz50.n(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.e;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | 256]);
        }
    }
}
