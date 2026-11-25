package defpackage;

import android.net.Uri;
import com.google.android.gms.internal.ads.zzfs;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pv50 extends qu50 {
    public Uri f;
    public byte[] g;
    public int h;
    public int i;
    public boolean j;
    public final gfz k;

    public pv50(byte[] bArr) {
        gfz gfzVar = new gfz((Object) bArr, (byte) 26);
        super(false);
        this.k = gfzVar;
        i150.d(bArr.length > 0);
    }

    @Override // defpackage.uy50
    public final Uri i() {
        return this.f;
    }

    @Override // defpackage.uy50
    public final void k() {
        if (this.j) {
            this.j = false;
            a();
        }
        this.f = null;
        this.g = null;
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
        i150.c(bArr2);
        System.arraycopy(bArr2, this.h, bArr, i, iMin);
        this.h += iMin;
        this.i -= iMin;
        y(iMin);
        return iMin;
    }

    @Override // defpackage.uy50
    public final long t(s160 s160Var) throws zzfs {
        e(s160Var);
        Uri uri = s160Var.a;
        long j = s160Var.d;
        this.f = uri;
        byte[] bArr = (byte[]) this.k.c;
        this.g = bArr;
        long j2 = s160Var.c;
        int length = bArr.length;
        if (j2 > length) {
            throw new zzfs();
        }
        int i = (int) j2;
        this.h = i;
        int i2 = length - i;
        this.i = i2;
        if (j != -1) {
            this.i = (int) Math.min(i2, j);
        }
        this.j = true;
        f(s160Var);
        return j != -1 ? j : this.i;
    }
}
