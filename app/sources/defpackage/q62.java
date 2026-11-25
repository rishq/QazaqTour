package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.media3.datasource.AssetDataSource$AssetDataSourceException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q62 extends y23 {
    public final AssetManager f;
    public Uri g;
    public InputStream h;
    public long i;
    public boolean j;

    public q62(Context context) {
        super(false);
        this.f = context.getAssets();
    }

    @Override // defpackage.d98
    public final void close() {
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
                    b();
                }
            } catch (IOException e) {
                throw new AssetDataSource$AssetDataSourceException(2000, e);
            }
        } catch (Throwable th) {
            this.h = null;
            if (this.j) {
                this.j = false;
                b();
            }
            throw th;
        }
    }

    @Override // defpackage.d98
    public final long e(j98 j98Var) throws AssetDataSource$AssetDataSourceException {
        try {
            Uri uri = j98Var.a;
            long j = j98Var.f;
            this.g = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            c();
            InputStream inputStreamOpen = this.f.open(path, 1);
            this.h = inputStreamOpen;
            if (inputStreamOpen.skip(j) < j) {
                throw new AssetDataSource$AssetDataSourceException(2008, null);
            }
            long j2 = j98Var.g;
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
            d(j98Var);
            return this.i;
        } catch (AssetDataSource$AssetDataSourceException e) {
            throw e;
        } catch (IOException e2) {
            throw new AssetDataSource$AssetDataSourceException(e2 instanceof FileNotFoundException ? 2005 : 2000, e2);
        }
    }

    @Override // defpackage.d98
    public final Uri getUri() {
        return this.g;
    }

    @Override // defpackage.s88
    public final int read(byte[] bArr, int i, int i2) throws AssetDataSource$AssetDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.i;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new AssetDataSource$AssetDataSourceException(2000, e);
                }
            }
            InputStream inputStream = this.h;
            String str = va20.a;
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 != -1) {
                long j2 = this.i;
                if (j2 != -1) {
                    this.i = j2 - ((long) i3);
                }
                a(i3);
                return i3;
            }
        }
        return -1;
    }
}
