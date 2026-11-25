package defpackage;

import android.net.Uri;
import android.util.Base64;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z88 extends y23 {
    public j98 f;
    public byte[] g;
    public int h;
    public int i;

    @Override // defpackage.d98
    public final void close() {
        if (this.g != null) {
            this.g = null;
            b();
        }
        this.f = null;
    }

    @Override // defpackage.d98
    public final long e(j98 j98Var) throws ParserException, DataSourceException {
        byte[] bArrDecode;
        c();
        this.f = j98Var;
        Uri uri = j98Var.a;
        long j = j98Var.g;
        Uri uriNormalizeScheme = uri.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        ln1.u("Unsupported scheme: %s", scheme, "data".equals(scheme));
        String schemeSpecificPart = uriNormalizeScheme.getSchemeSpecificPart();
        String str = va20.a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            throw new ParserException(fbu.h(uriNormalizeScheme, "Unexpected URI format: "), null, true, 0);
        }
        String str2 = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                bArrDecode = Base64.decode(str2, 0);
                this.g = bArrDecode;
            } catch (IllegalArgumentException e) {
                throw new ParserException(rr4.l("Error while parsing Base64 encoded string: ", str2), e, true, 0);
            }
        } else {
            bArrDecode = URLDecoder.decode(str2, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
            this.g = bArrDecode;
        }
        long j2 = j98Var.f;
        if (j2 > bArrDecode.length) {
            this.g = null;
            throw new DataSourceException(2008);
        }
        int i = (int) j2;
        this.h = i;
        int length = bArrDecode.length - i;
        this.i = length;
        if (j != -1) {
            this.i = (int) Math.min(length, j);
        }
        d(j98Var);
        return j != -1 ? j : this.i;
    }

    @Override // defpackage.d98
    public final Uri getUri() {
        j98 j98Var = this.f;
        if (j98Var != null) {
            return j98Var.a;
        }
        return null;
    }

    @Override // defpackage.s88
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.i;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        byte[] bArr2 = this.g;
        String str = va20.a;
        System.arraycopy(bArr2, this.h, bArr, i, iMin);
        this.h += iMin;
        this.i -= iMin;
        a(iMin);
        return iMin;
    }
}
