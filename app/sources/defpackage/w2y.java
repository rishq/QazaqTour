package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w2y implements gpk, g170 {
    public final MediaCodec a;
    public final Object b;

    public /* synthetic */ w2y(MediaCodec mediaCodec, nmj nmjVar, boolean z) {
        this.a = mediaCodec;
        this.b = nmjVar;
        if (vi50.a < 35 || nmjVar == null) {
            return;
        }
        nmjVar.e(mediaCodec);
    }

    @Override // defpackage.g170
    public int A(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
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
        this.a.setParameters(bundle);
    }

    @Override // defpackage.gpk
    public void E(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // defpackage.gpk
    public void F(vpk vpkVar, Handler handler) {
        this.a.setOnFrameRenderedListener(new i82(this, vpkVar, (byte) 1), handler);
    }

    @Override // defpackage.gpk
    public void H(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // defpackage.gpk
    public void a(int i, nz6 nz6Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, nz6Var.i, j, i2);
    }

    @Override // defpackage.g170
    public int b() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // defpackage.gpk
    public void c(int i, long j, int i2, int i3) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // defpackage.g170
    public /* synthetic */ boolean d(a960 a960Var) {
        return false;
    }

    @Override // defpackage.g170
    public void e() {
        this.a.detachOutputSurface();
    }

    @Override // defpackage.gpk
    public void f(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // defpackage.gpk
    public void flush() {
        this.a.flush();
    }

    @Override // defpackage.g170
    public ByteBuffer g(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // defpackage.gpk
    public MediaFormat h() {
        return this.a.getOutputFormat();
    }

    @Override // defpackage.g170
    public MediaFormat i() {
        return this.a.getOutputFormat();
    }

    @Override // defpackage.g170
    public void j() {
        this.a.flush();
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
        this.a.queueSecureInputBuffer(i, 0, nz6Var.i, j, 0);
    }

    @Override // defpackage.gpk
    public void n(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // defpackage.g170
    public void o() {
        nmj nmjVar = (nmj) this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = vi50.a;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && nmjVar != null) {
            }
        } finally {
            if (vi50.a >= 35 && nmjVar != null) {
                nmjVar.g(mediaCodec);
            }
            mediaCodec.release();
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

    @Override // defpackage.g170
    public void r(int i, long j, int i2, int i3) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // defpackage.gpk
    public void release() {
        nmj nmjVar = (nmj) this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
        } finally {
            if (Build.VERSION.SDK_INT >= 35 && nmjVar != null) {
                nmjVar.c(mediaCodec);
            }
            mediaCodec.release();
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
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // defpackage.gpk
    public int v(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // defpackage.g170
    public void w(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // defpackage.g170
    public ByteBuffer y(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // defpackage.g170
    public void z(int i) {
        this.a.setVideoScalingMode(i);
    }

    public w2y(MediaCodec mediaCodec, nmj nmjVar) {
        this.a = mediaCodec;
        this.b = nmjVar;
        if (Build.VERSION.SDK_INT < 35 || nmjVar == null) {
            return;
        }
        nmjVar.a(mediaCodec);
    }
}
