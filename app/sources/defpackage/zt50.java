package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.google.android.gms.internal.ads.zzfi;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zt50 extends qu50 {
    public final AssetManager f;
    public Uri g;
    public InputStream h;
    public long i;
    public boolean j;

    public zt50(Context context) {
        super(false);
        this.f = context.getAssets();
    }

    @Override // defpackage.uy50
    public final Uri i() {
        return this.g;
    }

    @Override // defpackage.uy50
    public final void k() {
        this.g = null;
        try {
            try {
                InputStream inputStream = this.h;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.h = null;
                if (this.j) {
                    this.j = false;
                    a();
                }
            } catch (IOException e) {
                throw new zzfi(2000, e);
            }
        } catch (Throwable th) {
            this.h = null;
            if (this.j) {
                this.j = false;
                a();
            }
            throw th;
        }
    }

    @Override // defpackage.qt60
    public final int s(byte[] bArr, int i, int i2) throws zzfi {
        if (i2 == 0) {
            return 0;
        }
        long j = this.i;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new zzfi(2000, e);
                }
            }
            InputStream inputStream = this.h;
            int i3 = vi50.a;
            int i4 = inputStream.read(bArr, i, i2);
            if (i4 != -1) {
                long j2 = this.i;
                if (j2 != -1) {
                    this.i = j2 - ((long) i4);
                }
                y(i4);
                return i4;
            }
        }
        return -1;
    }

    @Override // defpackage.uy50
    public final long t(s160 s160Var) throws zzfi {
        try {
            Uri uri = s160Var.a;
            long j = s160Var.c;
            this.g = uri;
            String path = uri.getPath();
            if (path == null) {
                throw null;
            }
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            e(s160Var);
            InputStream inputStreamOpen = this.f.open(path, 1);
            this.h = inputStreamOpen;
            if (inputStreamOpen.skip(j) < j) {
                throw new zzfi(2008, null);
            }
            long j2 = s160Var.d;
            if (j2 != -1) {
                this.i = j2;
            } else {
                long jAvailable = this.h.available();
                this.i = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.i = -1L;
                }
            }
            this.j = true;
            f(s160Var);
            return this.i;
        } catch (zzfi e) {
            throw e;
        } catch (IOException e2) {
            throw new zzfi(true != (e2 instanceof FileNotFoundException) ? 2000 : 2005, e2);
        }
    }
}
