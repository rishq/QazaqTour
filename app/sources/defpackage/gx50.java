package defpackage;

import android.net.Uri;
import android.util.Base64;
import com.google.android.gms.internal.ads.zzaz;
import com.google.android.gms.internal.ads.zzfs;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gx50 extends qu50 {
    public s160 f;
    public byte[] g;
    public int h;
    public int i;

    @Override // defpackage.uy50
    public final Uri i() {
        s160 s160Var = this.f;
        if (s160Var != null) {
            return s160Var.a;
        }
        return null;
    }

    @Override // defpackage.uy50
    public final void k() {
        if (this.g != null) {
            this.g = null;
            a();
        }
        this.f = null;
    }

    @Override // defpackage.qt60
    public final int s(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.i;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        byte[] bArr2 = this.g;
        int i4 = vi50.a;
        System.arraycopy(bArr2, this.h, bArr, i, iMin);
        this.h += iMin;
        this.i -= iMin;
        y(iMin);
        return iMin;
    }

    @Override // defpackage.uy50
    public final long t(s160 s160Var) throws zzfs, zzaz {
        byte[] bArrDecode;
        e(s160Var);
        this.f = s160Var;
        Uri uri = s160Var.a;
        long j = s160Var.d;
        Uri uriNormalizeScheme = uri.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        i150.e("Unsupported scheme: ".concat(String.valueOf(scheme)), "data".equals(scheme));
        String schemeSpecificPart = uriNormalizeScheme.getSchemeSpecificPart();
        int i = vi50.a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            throw new zzaz("Unexpected URI format: ".concat(String.valueOf(uriNormalizeScheme)), null, true, 0);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                bArrDecode = Base64.decode(str, 0);
                this.g = bArrDecode;
            } catch (IllegalArgumentException e) {
                throw new zzaz("Error while parsing Base64 encoded string: ".concat(String.valueOf(str)), e, true, 0);
            }
        } else {
            bArrDecode = URLDecoder.decode(str, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
            this.g = bArrDecode;
        }
        long j2 = s160Var.c;
        int length = bArrDecode.length;
        if (j2 > length) {
            this.g = null;
            throw new zzfs();
        }
        int i2 = (int) j2;
        this.h = i2;
        int i3 = length - i2;
        this.i = i3;
        if (j != -1) {
            this.i = (int) Math.min(i3, j);
        }
        f(s160Var);
        return j != -1 ? j : this.i;
    }
}
