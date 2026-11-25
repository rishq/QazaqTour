package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzfn;
import com.google.android.gms.internal.ads.zzfs;
import com.google.android.gms.internal.ads.zzgo;
import io.ktor.sse.ServerSentEventKt;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fx50 extends qu50 {
    public final /* synthetic */ byte f;
    public AssetFileDescriptor g;
    public FileInputStream h;
    public long i;
    public boolean j;
    public final Object k;
    public Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx50(Context context, byte b) {
        super(false);
        this.f = b;
        switch (b) {
            case 1:
                super(false);
                this.k = context.getApplicationContext();
                break;
            default:
                this.k = context.getContentResolver();
                break;
        }
    }

    @Override // defpackage.uy50
    public final Uri i() {
        switch (this.f) {
            case 0:
                return (Uri) this.l;
            default:
                s160 s160Var = (s160) this.l;
                if (s160Var != null) {
                    return s160Var.a;
                }
                return null;
        }
    }

    @Override // defpackage.uy50
    public final void k() {
        switch (this.f) {
            case 0:
                this.l = null;
                try {
                    try {
                        try {
                            FileInputStream fileInputStream = this.h;
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            this.h = null;
                            try {
                                AssetFileDescriptor assetFileDescriptor = this.g;
                                if (assetFileDescriptor != null) {
                                    assetFileDescriptor.close();
                                    break;
                                }
                                this.g = null;
                                if (this.j) {
                                    this.j = false;
                                    a();
                                    return;
                                }
                                return;
                            } catch (IOException e) {
                                throw new zzfn(2000, e);
                            }
                        } catch (Throwable th) {
                            this.h = null;
                            try {
                                AssetFileDescriptor assetFileDescriptor2 = this.g;
                                if (assetFileDescriptor2 != null) {
                                    assetFileDescriptor2.close();
                                    break;
                                }
                                this.g = null;
                                if (this.j) {
                                    this.j = false;
                                    a();
                                }
                                throw th;
                            } catch (IOException e2) {
                                throw new zzfn(2000, e2);
                            }
                        }
                    } catch (IOException e3) {
                        throw new zzfn(2000, e3);
                    }
                } catch (Throwable th2) {
                    this.g = null;
                    if (this.j) {
                        this.j = false;
                        a();
                    }
                    throw th2;
                }
            default:
                this.l = null;
                try {
                    try {
                        try {
                            FileInputStream fileInputStream2 = this.h;
                            if (fileInputStream2 != null) {
                                fileInputStream2.close();
                            }
                            this.h = null;
                            try {
                                AssetFileDescriptor assetFileDescriptor3 = this.g;
                                if (assetFileDescriptor3 != null) {
                                    assetFileDescriptor3.close();
                                    break;
                                }
                                this.g = null;
                                if (this.j) {
                                    this.j = false;
                                    a();
                                    return;
                                }
                                return;
                            } catch (IOException e4) {
                                throw new zzgo(null, e4, 2000);
                            }
                        } catch (IOException e5) {
                            throw new zzgo(null, e5, 2000);
                        }
                    } catch (Throwable th3) {
                        this.g = null;
                        if (this.j) {
                            this.j = false;
                            a();
                        }
                        throw th3;
                    }
                    break;
                } catch (Throwable th4) {
                    this.h = null;
                    try {
                        AssetFileDescriptor assetFileDescriptor4 = this.g;
                        if (assetFileDescriptor4 != null) {
                            assetFileDescriptor4.close();
                            break;
                        }
                        this.g = null;
                        if (this.j) {
                            this.j = false;
                            a();
                        }
                        throw th4;
                    } catch (IOException e6) {
                        throw new zzgo(null, e6, 2000);
                    }
                }
        }
    }

    @Override // defpackage.qt60
    public final int s(byte[] bArr, int i, int i2) throws zzgo, zzfn {
        switch (this.f) {
            case 0:
                if (i2 == 0) {
                    return 0;
                }
                long j = this.i;
                if (j != 0) {
                    if (j != -1) {
                        try {
                            i2 = (int) Math.min(j, i2);
                        } catch (IOException e) {
                            throw new zzfn(2000, e);
                        }
                    }
                    FileInputStream fileInputStream = this.h;
                    int i3 = vi50.a;
                    int i4 = fileInputStream.read(bArr, i, i2);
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
            default:
                if (i2 == 0) {
                    return 0;
                }
                long j3 = this.i;
                if (j3 != 0) {
                    if (j3 != -1) {
                        try {
                            i2 = (int) Math.min(j3, i2);
                        } catch (IOException e2) {
                            throw new zzgo(null, e2, 2000);
                        }
                    }
                    FileInputStream fileInputStream2 = this.h;
                    int i5 = vi50.a;
                    int i6 = fileInputStream2.read(bArr, i, i2);
                    long j4 = this.i;
                    if (i6 != -1) {
                        if (j4 != -1) {
                            this.i = j4 - ((long) i6);
                        }
                        y(i6);
                        return i6;
                    }
                    if (j4 != -1) {
                        throw new zzgo("End of stream reached having not read sufficient data.", new EOFException(), 2000);
                    }
                }
                return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0268  */
    /* JADX WARN: Code duplicated, block: B:132:0x026c  */
    /* JADX WARN: Code duplicated, block: B:133:0x026e  */
    /* JADX WARN: Code duplicated, block: B:138:0x027d  */
    /* JADX WARN: Code duplicated, block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x014d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0151  */
    /* JADX WARN: Code duplicated, block: B:69:0x0153  */
    /* JADX WARN: Code duplicated, block: B:74:0x0162  */
    @Override // defpackage.uy50
    public final long t(s160 s160Var) throws zzgo, zzfn {
        int i;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        long jPosition;
        long jMin;
        Resources resourcesForApplication;
        int identifier;
        Resources resources;
        long size;
        long jMin2;
        byte b = this.f;
        Object obj = this.k;
        switch (b) {
            case 0:
                ContentResolver contentResolver = (ContentResolver) obj;
                try {
                    try {
                        Uri uri = s160Var.a;
                        long j = s160Var.d;
                        long j2 = s160Var.c;
                        Uri uriNormalizeScheme = uri.normalizeScheme();
                        this.l = uriNormalizeScheme;
                        e(s160Var);
                        if ("content".equals(uriNormalizeScheme.getScheme())) {
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
                        } else {
                            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriNormalizeScheme, "r");
                        }
                        this.g = assetFileDescriptorOpenAssetFileDescriptor;
                        if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                            i = 2000;
                            try {
                                throw new zzfn(2000, new IOException("Could not open file descriptor for: ".concat(String.valueOf(uriNormalizeScheme))));
                            } catch (IOException e) {
                                e = e;
                                if (true == (e instanceof FileNotFoundException)) {
                                    i = 2005;
                                }
                                throw new zzfn(i, e);
                            }
                        }
                        long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                        FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                        this.h = fileInputStream;
                        if (length != -1 && j2 > length) {
                            throw new zzfn(2008, null);
                        }
                        long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
                        long jSkip = fileInputStream.skip(startOffset + j2) - startOffset;
                        if (jSkip != j2) {
                            throw new zzfn(2008, null);
                        }
                        if (length == -1) {
                            FileChannel channel = fileInputStream.getChannel();
                            long size2 = channel.size();
                            if (size2 == 0) {
                                this.i = -1L;
                                jPosition = -1;
                            } else {
                                jPosition = size2 - channel.position();
                                this.i = jPosition;
                                if (jPosition < 0) {
                                    throw new zzfn(2008, null);
                                }
                            }
                            if (j != -1) {
                                if (jPosition == -1) {
                                    jMin = j;
                                } else {
                                    jMin = Math.min(jPosition, j);
                                }
                                this.i = jMin;
                            }
                            this.j = true;
                            f(s160Var);
                            if (j != -1) {
                                return j;
                            }
                            return this.i;
                        }
                        jPosition = length - jSkip;
                        this.i = jPosition;
                        if (jPosition < 0) {
                            throw new zzfn(2008, null);
                        }
                        if (j != -1) {
                            if (jPosition == -1) {
                                jMin = j;
                            } else {
                                jMin = Math.min(jPosition, j);
                            }
                            this.i = jMin;
                        }
                        this.j = true;
                        f(s160Var);
                        if (j != -1) {
                            return j;
                        }
                        return this.i;
                    } catch (IOException e2) {
                        e = e2;
                        i = 2000;
                    }
                } catch (zzfn e3) {
                    throw e3;
                }
                break;
            default:
                this.l = s160Var;
                e(s160Var);
                Context context = (Context) obj;
                Uri uri2 = s160Var.a;
                long j3 = s160Var.d;
                long j4 = s160Var.c;
                Uri uriNormalizeScheme2 = uri2.normalizeScheme();
                if (!TextUtils.equals("rawresource", uriNormalizeScheme2.getScheme())) {
                    if (!TextUtils.equals("android.resource", uriNormalizeScheme2.getScheme())) {
                        throw new zzgo(d6e.B("Unsupported URI scheme (", uriNormalizeScheme2.getScheme(), "). Only android.resource is supported."), null, 1004);
                    }
                    String path = uriNormalizeScheme2.getPath();
                    path.getClass();
                    if (path.startsWith("/")) {
                        path = path.substring(1);
                    }
                    String packageName = TextUtils.isEmpty(uriNormalizeScheme2.getHost()) ? context.getPackageName() : uriNormalizeScheme2.getHost();
                    if (packageName.equals(context.getPackageName())) {
                        resourcesForApplication = context.getResources();
                    } else {
                        try {
                            resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                        } catch (PackageManager.NameNotFoundException e4) {
                            throw new zzgo("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e4, 2005);
                        }
                    }
                    if (path.matches("\\d+")) {
                        try {
                            identifier = Integer.parseInt(path);
                        } catch (NumberFormatException unused) {
                            throw new zzgo("Resource identifier must be an integer.", null, 1004);
                        }
                    } else {
                        identifier = resourcesForApplication.getIdentifier(d6e.B(packageName, ServerSentEventKt.COLON, path), "raw", null);
                        if (identifier == 0) {
                            throw new zzgo("Resource not found.", null, 2005);
                        }
                    }
                    resources = resourcesForApplication;
                    break;
                } else {
                    resources = context.getResources();
                    List<String> pathSegments = uriNormalizeScheme2.getPathSegments();
                    if (pathSegments.size() != 1) {
                        throw new zzgo(fbu.f(pathSegments.size(), "rawresource:// URI must have exactly one path element, found "), null, 2000);
                    }
                    try {
                        identifier = Integer.parseInt(pathSegments.get(0));
                    } catch (NumberFormatException unused2) {
                        throw new zzgo("Resource identifier must be an integer.", null, 1004);
                    }
                }
                try {
                    AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resources.openRawResourceFd(identifier);
                    if (assetFileDescriptorOpenRawResourceFd == null) {
                        throw new zzgo("Resource is compressed: ".concat(String.valueOf(uriNormalizeScheme2)), null, 2000);
                    }
                    this.g = assetFileDescriptorOpenRawResourceFd;
                    long length2 = assetFileDescriptorOpenRawResourceFd.getLength();
                    FileInputStream fileInputStream2 = new FileInputStream(this.g.getFileDescriptor());
                    this.h = fileInputStream2;
                    try {
                        if (length2 != -1 && j4 > length2) {
                            throw new zzgo(null, null, 2008);
                        }
                        long startOffset2 = this.g.getStartOffset();
                        long jSkip2 = fileInputStream2.skip(startOffset2 + j4) - startOffset2;
                        if (jSkip2 != j4) {
                            throw new zzgo(null, null, 2008);
                        }
                        if (length2 == -1) {
                            FileChannel channel2 = fileInputStream2.getChannel();
                            if (channel2.size() == 0) {
                                this.i = -1L;
                                size = -1;
                            } else {
                                size = channel2.size() - channel2.position();
                                this.i = size;
                                if (size < 0) {
                                    throw new zzgo(null, null, 2008);
                                }
                            }
                            if (j3 != -1) {
                                if (size == -1) {
                                    jMin2 = j3;
                                } else {
                                    jMin2 = Math.min(size, j3);
                                }
                                this.i = jMin2;
                            }
                            this.j = true;
                            f(s160Var);
                            if (j3 != -1) {
                                return j3;
                            }
                            return this.i;
                        }
                        size = length2 - jSkip2;
                        this.i = size;
                        if (size < 0) {
                            throw new zzfs();
                        }
                        if (j3 != -1) {
                            if (size == -1) {
                                jMin2 = j3;
                            } else {
                                jMin2 = Math.min(size, j3);
                            }
                            this.i = jMin2;
                        }
                        this.j = true;
                        f(s160Var);
                        if (j3 != -1) {
                            return j3;
                        }
                        return this.i;
                    } catch (zzgo e5) {
                        throw e5;
                    } catch (IOException e6) {
                        throw new zzgo(null, e6, 2000);
                    }
                } catch (Resources.NotFoundException e7) {
                    throw new zzgo(null, e7, 2005);
                }
                break;
        }
    }
}
