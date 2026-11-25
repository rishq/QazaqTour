package defpackage;

import com.google.android.gms.internal.ads.zzfyg;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class y360 extends z360 {
    public y360(String str, String str2) {
        this(new w360(str, str2.toCharArray()), (Character) '=');
    }

    @Override // defpackage.z360
    public final int a(byte[] bArr, CharSequence charSequence) throws zzfyg {
        CharSequence charSequenceE = e(charSequence);
        int length = charSequenceE.length();
        w360 w360Var = this.a;
        if (!w360Var.h[length % w360Var.e]) {
            throw new zzfyg(fbu.f(charSequenceE.length(), "Invalid input length "));
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequenceE.length()) {
            int i3 = i2 + 1;
            int iA = (w360Var.a(charSequenceE.charAt(i + 1)) << 12) | (w360Var.a(charSequenceE.charAt(i)) << 18);
            bArr[i2] = (byte) (iA >>> 16);
            int i4 = i + 2;
            if (i4 < charSequenceE.length()) {
                int i5 = i + 3;
                int iA2 = iA | (w360Var.a(charSequenceE.charAt(i4)) << 6);
                int i6 = i2 + 2;
                bArr[i3] = (byte) ((iA2 >>> 8) & 255);
                if (i5 < charSequenceE.length()) {
                    i += 4;
                    i2 += 3;
                    bArr[i6] = (byte) ((iA2 | w360Var.a(charSequenceE.charAt(i5))) & 255);
                } else {
                    i2 = i6;
                    i = i5;
                }
            } else {
                i = i4;
                i2 = i3;
            }
        }
        return i2;
    }

    @Override // defpackage.z360
    public final z360 b(w360 w360Var, Character ch2) {
        return new y360(w360Var, ch2);
    }

    @Override // defpackage.z360
    public final void c(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        oz50.n(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2] & 255) << 16) | (bArr[i2 + 2] & 255);
            w360 w360Var = this.a;
            char[] cArr = w360Var.b;
            char[] cArr2 = w360Var.b;
            sb.append(cArr[i4 >>> 18]);
            sb.append(cArr2[(i4 >>> 12) & 63]);
            sb.append(cArr2[(i4 >>> 6) & 63]);
            sb.append(cArr2[i4 & 63]);
            i2 += 3;
        }
        if (i2 < i) {
            f(i2, i - i2, sb, bArr);
        }
    }

    public y360(w360 w360Var, Character ch2) {
        super(w360Var, ch2);
        oz50.i(w360Var.b.length == 64);
    }
}
