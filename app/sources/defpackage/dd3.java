package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.view.Surface;
import com.alltrails.infra.ui.bitmap.video.BitmapVideoException;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class dd3 {
    public final File a;
    public final ld3 b;
    public final MediaCodec c;
    public final MediaMuxer d;
    public final MediaCodec.BufferInfo e;
    public final Surface f;
    public int g = -1;
    public final AtomicBoolean h = new AtomicBoolean(false);
    public final ArrayList i = new ArrayList();

    public dd3(File file, ld3 ld3Var) throws BitmapVideoException, IOException {
        this.a = file;
        this.b = ld3Var;
        String parent = file.getParent();
        File file2 = parent != null ? new File(parent) : null;
        if (file2 == null) {
            throw new BitmapVideoException("File directory path does not exist");
        }
        if (!file2.exists()) {
            if (!file2.mkdirs()) {
                throw new BitmapVideoException(rr4.i(file2, "Could not create directory "));
            }
            y.e("BitmapVideoEncoder", "Created directory " + file2);
        }
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", ld3Var.c, ld3Var.d);
        mediaFormatCreateVideoFormat.getClass();
        mediaFormatCreateVideoFormat.setInteger("bitrate", ld3Var.e);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
        mediaCodecCreateEncoderByType.getClass();
        this.c = mediaCodecCreateEncoderByType;
        mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        Surface surfaceCreateInputSurface = mediaCodecCreateEncoderByType.createInputSurface();
        surfaceCreateInputSurface.getClass();
        this.f = surfaceCreateInputSurface;
        mediaCodecCreateEncoderByType.start();
        y.e("BitmapVideoEncoder", "Creating file " + file);
        this.d = new MediaMuxer(file.getPath(), 0);
        this.e = new MediaCodec.BufferInfo();
    }

    public static void b(dd3 dd3Var, Bitmap bitmap) throws BitmapVideoException {
        MediaMuxer mediaMuxer = dd3Var.d;
        MediaCodec mediaCodec = dd3Var.c;
        MediaCodec.BufferInfo bufferInfo = dd3Var.e;
        int i = 0;
        while (!dd3Var.h.get()) {
            if (i == 3) {
                return;
            }
            Surface surface = dd3Var.f;
            ld3 ld3Var = dd3Var.b;
            int i2 = ld3Var.c;
            int i3 = ld3Var.d;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i2, i3, true);
            bitmapCreateScaledBitmap.getClass();
            Canvas canvasLockCanvas = surface.lockCanvas(null);
            canvasLockCanvas.getClass();
            canvasLockCanvas.drawBitmap(bitmapCreateScaledBitmap, 0.0f, 0.0f, (Paint) null);
            float width = i2 / bitmap.getWidth();
            float height = i3 / bitmap.getHeight();
            for (od3 od3Var : dd3Var.i) {
                Bitmap bitmap2 = od3Var.a;
                int i4 = i;
                int i5 = i3;
                Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (bitmap2.getWidth() * width), (int) (od3Var.a.getHeight() * height), true);
                bitmapCreateScaledBitmap2.getClass();
                md3 md3Var = od3Var.b;
                md3Var.getClass();
                float bias = md3Var.getBias() * (i2 - bitmapCreateScaledBitmap2.getWidth());
                nd3 nd3Var = od3Var.c;
                nd3Var.getClass();
                canvasLockCanvas.drawBitmap(bitmapCreateScaledBitmap2, bias, nd3Var.getBias() * (i5 - bitmapCreateScaledBitmap2.getHeight()), (Paint) null);
                i = i4;
                i3 = i5;
            }
            int i6 = i;
            surface.unlockCanvasAndPost(canvasLockCanvas);
            int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 10000L);
            if (iDequeueOutputBuffer == -2) {
                dd3Var.g = mediaMuxer.addTrack(mediaCodec.getOutputFormat());
                mediaMuxer.start();
            } else if (iDequeueOutputBuffer != -1) {
                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                if (outputBuffer == null) {
                    throw new BitmapVideoException(d6e.h(iDequeueOutputBuffer, "outputBuffer ", " was null"));
                }
                if ((bufferInfo.flags & 2) != 0) {
                    y.e("BitmapVideoEncoder", "ignoring BUFFER_FLAG_CODEC_CONFIG");
                    bufferInfo.size = 0;
                }
                if (bufferInfo.size != 0 && dd3Var.g != -1) {
                    outputBuffer.position(bufferInfo.offset);
                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    mediaMuxer.writeSampleData(dd3Var.g, outputBuffer, bufferInfo);
                }
                mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if ((bufferInfo.flags & 4) != 0) {
                    y.e("BitmapVideoEncoder", "BUFFER_FLAG_END_OF_STREAM received");
                    return;
                }
                return;
            }
            i = i6 + 1;
        }
        throw new BitmapVideoException("Encoder already disposed");
    }

    public final void a() {
        if (this.h.getAndSet(true)) {
            y.h("BitmapVideoEncoder", "Disposing already disposed encoder");
            return;
        }
        MediaCodec mediaCodec = this.c;
        mediaCodec.signalEndOfInputStream();
        mediaCodec.stop();
        mediaCodec.release();
        this.d.release();
        this.f.release();
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((od3) it.next()).a.recycle();
        }
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + (this.c.hashCode() * 31)) * 31)) * 31);
    }
}
