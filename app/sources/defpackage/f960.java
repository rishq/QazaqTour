package defpackage;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzgf;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f960 extends qu50 {
    public RandomAccessFile f;
    public Uri g;
    public long h;
    public boolean i;

    @Override // defpackage.uy50
    public final Uri i() {
        return this.g;
    }

    @Override // defpackage.uy50
    public final void k() {
        this.g = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f = null;
                if (this.i) {
                    this.i = false;
                    a();
                }
            } catch (IOException e) {
                throw new zzgf(2000, e);
            }
        } catch (Throwable th) {
            this.f = null;
            if (this.i) {
                this.i = false;
                a();
            }
            throw th;
        }
    }

    @Override // defpackage.qt60
    public final int s(byte[] bArr, int i, int i2) throws zzgf {
        if (i2 == 0) {
            return 0;
        }
        long j = this.h;
        if (j == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f;
            int i3 = vi50.a;
            int i4 = randomAccessFile.read(bArr, i, (int) Math.min(j, i2));
            if (i4 > 0) {
                this.h -= (long) i4;
                y(i4);
            }
            return i4;
        } catch (IOException e) {
            throw new zzgf(2000, e);
        }
    }

    @Override // defpackage.uy50
    public final long t(s160 s160Var) throws zzgf {
        Uri uri = s160Var.a;
        long j = s160Var.c;
        this.g = uri;
        e(s160Var);
        try {
            String path = uri.getPath();
            if (path == null) {
                throw null;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f = randomAccessFile;
            try {
                randomAccessFile.seek(j);
                long length = s160Var.d;
                if (length == -1) {
                    length = this.f.length() - j;
                }
                this.h = length;
                if (length < 0) {
                    throw new zzgf(null, null, 2008);
                }
                this.i = true;
                f(s160Var);
                return this.h;
            } catch (IOException e) {
                throw new zzgf(2000, e);
            }
        } catch (FileNotFoundException e2) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new zzgf(((e2.getCause() instanceof ErrnoException) && ((ErrnoException) e2.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005, e2);
            }
            String path2 = uri.getPath();
            String query = uri.getQuery();
            String fragment = uri.getFragment();
            StringBuilder sbW = rr4.w("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=", path2, ",query=", query, ",fragment=");
            sbW.append(fragment);
            throw new zzgf(sbW.toString(), e2, 1004);
        } catch (SecurityException e3) {
            throw new zzgf(2006, e3);
        } catch (RuntimeException e4) {
            throw new zzgf(2000, e4);
        }
    }
}
