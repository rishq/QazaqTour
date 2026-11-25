package defpackage;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m82 implements jpk {
    public static final ArrayDeque h = new ArrayDeque();
    public static final Object i = new Object();
    public final MediaCodec b;
    public final HandlerThread c;
    public ox d;
    public final AtomicReference e;
    public final wo5 f;
    public boolean g;

    public m82(MediaCodec mediaCodec, HandlerThread handlerThread) {
        wo5 wo5Var = new wo5(0);
        this.b = mediaCodec;
        this.c = handlerThread;
        this.f = wo5Var;
        this.e = new AtomicReference();
    }

    public static l82 d() {
        ArrayDeque arrayDeque = h;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new l82();
                }
                return (l82) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jpk
    public final void a(int i2, nz6 nz6Var, long j, int i3) {
        b();
        l82 l82VarD = d();
        l82VarD.a = i2;
        l82VarD.b = 0;
        l82VarD.d = j;
        l82VarD.e = i3;
        MediaCodec.CryptoInfo cryptoInfo = l82VarD.c;
        cryptoInfo.numSubSamples = nz6Var.f;
        int[] iArr = nz6Var.d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = nz6Var.e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = nz6Var.b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = nz6Var.a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = nz6Var.c;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(nz6Var.g, nz6Var.h));
        ox oxVar = this.d;
        String str = va20.a;
        oxVar.obtainMessage(2, l82VarD).sendToTarget();
    }

    @Override // defpackage.jpk
    public final void b() {
        RuntimeException runtimeException = (RuntimeException) this.e.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // defpackage.jpk
    public final void c(int i2, long j, int i3, int i4) {
        b();
        l82 l82VarD = d();
        l82VarD.a = i2;
        l82VarD.b = i3;
        l82VarD.d = j;
        l82VarD.e = i4;
        ox oxVar = this.d;
        String str = va20.a;
        oxVar.obtainMessage(1, l82VarD).sendToTarget();
    }

    @Override // defpackage.jpk
    public final void f(Bundle bundle) {
        b();
        ox oxVar = this.d;
        String str = va20.a;
        oxVar.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // defpackage.jpk
    public final void flush() {
        if (this.g) {
            try {
                ox oxVar = this.d;
                oxVar.getClass();
                oxVar.removeCallbacksAndMessages(null);
                wo5 wo5Var = this.f;
                synchronized (wo5Var) {
                    wo5Var.b = false;
                }
                ox oxVar2 = this.d;
                oxVar2.getClass();
                oxVar2.obtainMessage(3).sendToTarget();
                synchronized (wo5Var) {
                    while (!wo5Var.b) {
                        wo5Var.a.getClass();
                        wo5Var.wait();
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                bwm.r(e);
            }
        }
    }

    @Override // defpackage.jpk
    public final void shutdown() {
        if (this.g) {
            flush();
            this.c.quit();
        }
        this.g = false;
    }

    @Override // defpackage.jpk
    public final void start() {
        if (this.g) {
            return;
        }
        HandlerThread handlerThread = this.c;
        handlerThread.start();
        this.d = new ox(this, handlerThread.getLooper(), (byte) 1);
        this.g = true;
    }
}
