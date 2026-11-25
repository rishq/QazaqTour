package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k82 implements gpk, g170 {
    public final MediaCodec a;
    public boolean b;
    public byte c = 0;
    public final MediaCodec.Callback d;
    public final Object e;
    public final Object f;

    public /* synthetic */ k82(MediaCodec mediaCodec, HandlerThread handlerThread, d170 d170Var, nmj nmjVar) {
        this.a = mediaCodec;
        this.d = new e170(handlerThread);
        this.e = d170Var;
        this.f = nmjVar;
    }

    public static String I(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    public static void K(k82 k82Var, MediaFormat mediaFormat, Surface surface, int i) {
        nmj nmjVar;
        e170 e170Var = (e170) k82Var.d;
        MediaCodec mediaCodec = k82Var.a;
        HandlerThread handlerThread = e170Var.b;
        i150.f(e170Var.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(e170Var, handler);
        e170Var.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, i);
        Trace.endSection();
        d170 d170Var = (d170) k82Var.e;
        HandlerThread handlerThread2 = d170Var.b;
        if (!d170Var.f) {
            handlerThread2.start();
            d170Var.c = new ox(d170Var, handlerThread2.getLooper(), (byte) 5);
            d170Var.f = true;
        }
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (vi50.a >= 35 && (nmjVar = (nmj) k82Var.f) != null) {
            nmjVar.e(mediaCodec);
        }
        k82Var.c = (byte) 1;
    }

    public static String L(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // defpackage.g170
    public int A(MediaCodec.BufferInfo bufferInfo) {
        ((d170) this.e).b();
        e170 e170Var = (e170) this.d;
        synchronized (e170Var.a) {
            try {
                IllegalStateException illegalStateException = e170Var.n;
                if (illegalStateException != null) {
                    e170Var.n = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = e170Var.j;
                if (codecException != null) {
                    e170Var.j = null;
                    throw codecException;
                }
                MediaCodec.CryptoException cryptoException = e170Var.k;
                if (cryptoException != null) {
                    e170Var.k = null;
                    throw cryptoException;
                }
                if (e170Var.l > 0 || e170Var.m) {
                    return -1;
                }
                sm4 sm4Var = e170Var.e;
                int i = sm4Var.c;
                int i2 = sm4Var.d;
                if (i == i2) {
                    return -1;
                }
                if (i == i2) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                int i3 = sm4Var.b[i];
                sm4Var.c = sm4Var.e & (i + 1);
                if (i3 >= 0) {
                    i150.c(e170Var.h);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) e170Var.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    e170Var.h = (MediaFormat) e170Var.g.remove();
                    i3 = -2;
                }
                return i3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.g170
    public void B(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // defpackage.gpk
    public ByteBuffer C(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // defpackage.g170
    public void D(Bundle bundle) {
        d170 d170Var = (d170) this.e;
        d170Var.b();
        ox oxVar = d170Var.c;
        int i = vi50.a;
        oxVar.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // defpackage.gpk
    public void E(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // defpackage.gpk
    public void F(vpk vpkVar, Handler handler) {
        this.a.setOnFrameRenderedListener(new i82(this, vpkVar, (byte) 0), handler);
    }

    @Override // defpackage.gpk
    public boolean G(yuf yufVar) {
        n82 n82Var = (n82) this.d;
        synchronized (n82Var.a) {
            n82Var.o = yufVar;
        }
        return true;
    }

    @Override // defpackage.gpk
    public void H(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public void J(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        nmj nmjVar;
        n82 n82Var = (n82) this.d;
        HandlerThread handlerThread = n82Var.b;
        ln1.F(n82Var.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(n82Var, handler);
        n82Var.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        ((jpk) this.e).start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (nmjVar = (nmj) this.f) != null) {
            nmjVar.a(mediaCodec);
        }
        this.c = (byte) 1;
    }

    @Override // defpackage.gpk
    public void a(int i, nz6 nz6Var, long j, int i2) {
        ((jpk) this.e).a(i, nz6Var, j, i2);
    }

    @Override // defpackage.g170
    public int b() {
        ((d170) this.e).b();
        e170 e170Var = (e170) this.d;
        synchronized (e170Var.a) {
            try {
                IllegalStateException illegalStateException = e170Var.n;
                if (illegalStateException != null) {
                    e170Var.n = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = e170Var.j;
                if (codecException != null) {
                    e170Var.j = null;
                    throw codecException;
                }
                MediaCodec.CryptoException cryptoException = e170Var.k;
                if (cryptoException != null) {
                    e170Var.k = null;
                    throw cryptoException;
                }
                int i = -1;
                if (e170Var.l > 0 || e170Var.m) {
                    return -1;
                }
                sm4 sm4Var = e170Var.d;
                int i2 = sm4Var.c;
                int i3 = sm4Var.d;
                if (!(i2 == i3)) {
                    if (i2 == i3) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    i = sm4Var.b[i2];
                    sm4Var.c = (i2 + 1) & sm4Var.e;
                }
                return i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.gpk
    public void c(int i, long j, int i2, int i3) {
        ((jpk) this.e).c(i, j, i2, i3);
    }

    @Override // defpackage.g170
    public boolean d(a960 a960Var) {
        synchronized (((e170) this.d).a) {
        }
        return true;
    }

    @Override // defpackage.g170
    public void e() {
        this.a.detachOutputSurface();
    }

    @Override // defpackage.gpk
    public void f(Bundle bundle) {
        ((jpk) this.e).f(bundle);
    }

    @Override // defpackage.gpk
    public void flush() {
        ((jpk) this.e).flush();
        this.a.flush();
        n82 n82Var = (n82) this.d;
        synchronized (n82Var.a) {
            n82Var.l++;
            Handler handler = n82Var.c;
            String str = va20.a;
            handler.post(new a7(n82Var, (byte) 8));
        }
        this.a.start();
    }

    @Override // defpackage.g170
    public ByteBuffer g(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // defpackage.gpk
    public MediaFormat h() {
        MediaFormat mediaFormat;
        n82 n82Var = (n82) this.d;
        synchronized (n82Var.a) {
            try {
                mediaFormat = n82Var.h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // defpackage.g170
    public MediaFormat i() {
        MediaFormat mediaFormat;
        e170 e170Var = (e170) this.d;
        synchronized (e170Var.a) {
            try {
                mediaFormat = e170Var.h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // defpackage.g170
    public void j() {
        ((d170) this.e).a();
        this.a.flush();
        e170 e170Var = (e170) this.d;
        synchronized (e170Var.a) {
            e170Var.l++;
            Handler handler = e170Var.c;
            int i = vi50.a;
            handler.post(new kd50((Object) e170Var, (byte) 29));
        }
        this.a.start();
    }

    @Override // defpackage.gpk
    public void k() {
        this.a.detachOutputSurface();
    }

    @Override // defpackage.g170
    public void l(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // defpackage.g170
    public void m(int i, nz6 nz6Var, long j) {
        int length;
        int length2;
        int length3;
        int length4;
        d170 d170Var = (d170) this.e;
        d170Var.b();
        c170 c170VarC = d170.c();
        c170VarC.a = i;
        c170VarC.b = 0;
        c170VarC.d = j;
        c170VarC.e = (byte) 0;
        MediaCodec.CryptoInfo cryptoInfo = c170VarC.c;
        cryptoInfo.numSubSamples = nz6Var.f;
        int[] iArr = nz6Var.d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < (length4 = iArr.length)) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, length4);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = nz6Var.e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < (length3 = iArr2.length)) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, length3);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = nz6Var.b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < (length2 = bArr.length)) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, length2);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = nz6Var.a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < (length = bArr2.length)) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = nz6Var.c;
        if (vi50.a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(nz6Var.g, nz6Var.h));
        }
        d170Var.c.obtainMessage(2, c170VarC).sendToTarget();
    }

    @Override // defpackage.gpk
    public void n(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // defpackage.g170
    public void o() {
        nmj nmjVar;
        nmj nmjVar2;
        nmj nmjVar3;
        try {
            try {
                if (this.c == 1) {
                    d170 d170Var = (d170) this.e;
                    if (d170Var.f) {
                        d170Var.a();
                        d170Var.b.quit();
                    }
                    d170Var.f = false;
                    e170 e170Var = (e170) this.d;
                    synchronized (e170Var.a) {
                        e170Var.m = true;
                        e170Var.b.quit();
                        e170Var.a();
                    }
                }
                this.c = (byte) 2;
                if (this.b) {
                    return;
                }
                int i = vi50.a;
                if (i >= 30 && i < 33) {
                    this.a.stop();
                }
                if (i >= 35 && (nmjVar3 = (nmj) this.f) != null) {
                    nmjVar3.g(this.a);
                }
                this.a.release();
                this.b = true;
            } catch (Throwable th) {
                if (!this.b) {
                    int i2 = vi50.a;
                    if (i2 >= 30 && i2 < 33) {
                        this.a.stop();
                    }
                    if (i2 >= 35 && (nmjVar = (nmj) this.f) != null) {
                        nmjVar.g(this.a);
                    }
                    this.a.release();
                    this.b = true;
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (vi50.a >= 35 && (nmjVar2 = (nmj) this.f) != null) {
                nmjVar2.g(this.a);
            }
            this.a.release();
            this.b = true;
            throw th2;
        }
    }

    @Override // defpackage.gpk
    public ByteBuffer p(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // defpackage.gpk
    public void q(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.g170
    public void r(int i, long j, int i2, int i3) {
        d170 d170Var = (d170) this.e;
        d170Var.b();
        c170 c170VarC = d170.c();
        c170VarC.a = i;
        c170VarC.b = i2;
        c170VarC.d = j;
        c170VarC.e = i3;
        ox oxVar = d170Var.c;
        int i4 = vi50.a;
        oxVar.obtainMessage(1, c170VarC).sendToTarget();
    }

    @Override // defpackage.gpk
    public void release() {
        nmj nmjVar;
        nmj nmjVar2;
        try {
            if (this.c == 1) {
                ((jpk) this.e).shutdown();
                n82 n82Var = (n82) this.d;
                synchronized (n82Var.a) {
                    n82Var.m = true;
                    n82Var.b.quit();
                    n82Var.a();
                }
            }
            this.c = (byte) 2;
            if (this.b) {
                return;
            }
            try {
                int i = Build.VERSION.SDK_INT;
                if (i >= 30 && i < 33) {
                    this.a.stop();
                }
            } finally {
                if (Build.VERSION.SDK_INT >= 35 && (nmjVar2 = (nmj) this.f) != null) {
                    nmjVar2.c(this.a);
                }
                this.a.release();
                this.b = true;
            }
        } catch (Throwable th) {
            if (!this.b) {
                try {
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 30 && i2 < 33) {
                        this.a.stop();
                    }
                } finally {
                    if (Build.VERSION.SDK_INT >= 35 && (nmjVar = (nmj) this.f) != null) {
                        nmjVar.c(this.a);
                    }
                    this.a.release();
                    this.b = true;
                }
            }
            throw th;
        }
    }

    @Override // defpackage.gpk
    public void s(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // defpackage.gpk
    public void t(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // defpackage.gpk
    public int u() {
        ((jpk) this.e).b();
        n82 n82Var = (n82) this.d;
        synchronized (n82Var.a) {
            try {
                n82Var.b();
                int i = -1;
                if (n82Var.l > 0 || n82Var.m) {
                    return -1;
                }
                sm4 sm4Var = n82Var.d;
                int i2 = sm4Var.c;
                int i3 = sm4Var.d;
                if (!(i2 == i3)) {
                    if (i2 == i3) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    i = sm4Var.b[i2];
                    sm4Var.c = (i2 + 1) & sm4Var.e;
                }
                return i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.gpk
    public int v(MediaCodec.BufferInfo bufferInfo) {
        ((jpk) this.e).b();
        n82 n82Var = (n82) this.d;
        synchronized (n82Var.a) {
            try {
                n82Var.b();
                if (n82Var.l > 0 || n82Var.m) {
                    return -1;
                }
                sm4 sm4Var = n82Var.e;
                int i = sm4Var.c;
                int i2 = sm4Var.d;
                if (i == i2) {
                    return -1;
                }
                if (i == i2) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                int i3 = sm4Var.b[i];
                sm4Var.c = sm4Var.e & (i + 1);
                if (i3 >= 0) {
                    n82Var.h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) n82Var.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    n82Var.h = (MediaFormat) n82Var.g.remove();
                }
                return i3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.g170
    public void w(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // defpackage.gpk
    public void x(dsy dsyVar) {
        n82 n82Var = (n82) this.d;
        synchronized (n82Var.a) {
            n82Var.b();
            ((jpk) this.e).b();
            dsyVar.run();
        }
    }

    @Override // defpackage.g170
    public ByteBuffer y(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // defpackage.g170
    public void z(int i) {
        this.a.setVideoScalingMode(i);
    }

    public k82(MediaCodec mediaCodec, HandlerThread handlerThread, jpk jpkVar, nmj nmjVar) {
        this.a = mediaCodec;
        this.d = new n82(handlerThread);
        this.e = jpkVar;
        this.f = nmjVar;
    }
}
