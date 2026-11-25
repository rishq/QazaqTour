package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import ch.qos.logback.core.util.FileSize;
import io.ktor.http.ContentDisposition;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class km30 {
    public MediaCodec a;
    public MediaMuxer b;
    public long d;
    public Size f;
    public EGLDisplay g;
    public EGLContext h;
    public EGLSurface i;
    public Surface j;
    public final dl30 k;
    public final Runtime l;
    public int c = -1;
    public final MediaCodec.BufferInfo e = new MediaCodec.BufferInfo();

    public km30() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inMutable = false;
        this.k = new dl30();
        this.l = Runtime.getRuntime();
    }

    public final void a(String str, List list) throws IOException {
        String str2;
        String str3;
        int i;
        int i2;
        int i3;
        Size size;
        int i4;
        int i5;
        int i6;
        MediaCodec mediaCodec;
        String str4;
        String str5 = "Output: " + str + ", Images: " + list.size();
        dl30 dl30Var = this.k;
        dl30.f(dl30Var, "Initializing encoder", str5, 60);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        dl30.f(dl30Var, "Calculating video size", d6e.h(list.size(), "Processing ", " images"), 60);
        Iterator it = list.iterator();
        int iMax = 0;
        int iMax2 = 0;
        boolean z = false;
        while (true) {
            str2 = ", Height: ";
            if (!it.hasNext()) {
                break;
            }
            File file = (File) it.next();
            try {
                if (file.exists()) {
                    i5 = iMax;
                    i6 = iMax2;
                    mediaCodec = mediaCodecCreateEncoderByType;
                    str4 = ", size: ";
                    if (file.length() == 0) {
                        dl30.i(dl30Var, "Image file is empty", "Path: " + file.getPath(), null, null, 60);
                    } else {
                        BitmapFactory.decodeFile(file.getPath(), options);
                        dl30.f(dl30Var, "Image dimensions", "File: " + file.getName() + ", Width: " + options.outWidth + ", Height: " + options.outHeight, 60);
                        int i7 = options.outWidth;
                        if (i7 <= 0 || options.outHeight <= 0) {
                            dl30.i(dl30Var, "Invalid image dimensions", "File: " + file.getName() + ", Width: " + options.outWidth + ", Height: " + options.outHeight, null, null, 60);
                        } else {
                            iMax = Math.max(i5, i7);
                            try {
                                iMax2 = Math.max(i6, options.outHeight);
                                try {
                                    dl30.f(dl30Var, "Updated max dimensions", "MaxWidth: " + iMax + ", MaxHeight: " + iMax2, 60);
                                    mediaCodecCreateEncoderByType = mediaCodec;
                                    z = true;
                                } catch (Exception e) {
                                    e = e;
                                    i5 = iMax;
                                    i6 = iMax2;
                                    z = true;
                                    StringBuilder sbT = u.t(file.length(), "Failed to get dimensions for image: ", file.getPath(), str4);
                                    sbT.append(" bytes, error: ");
                                    sbT.append(e);
                                    dl30.i(dl30Var, "Failed to get dimensions for image", null, sbT.toString(), null, 58);
                                    iMax2 = i6;
                                    iMax = i5;
                                    mediaCodecCreateEncoderByType = mediaCodec;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                i5 = iMax;
                            }
                        }
                    }
                    iMax2 = i6;
                    iMax = i5;
                    mediaCodecCreateEncoderByType = mediaCodec;
                } else {
                    i6 = iMax2;
                    mediaCodec = mediaCodecCreateEncoderByType;
                    str4 = ", size: ";
                    i5 = iMax;
                    try {
                        dl30.i(dl30Var, "Image file does not exist", "Path: " + file.getPath(), null, null, 60);
                    } catch (Exception e3) {
                        e = e3;
                        StringBuilder sbT2 = u.t(file.length(), "Failed to get dimensions for image: ", file.getPath(), str4);
                        sbT2.append(" bytes, error: ");
                        sbT2.append(e);
                        dl30.i(dl30Var, "Failed to get dimensions for image", null, sbT2.toString(), null, 58);
                    }
                    iMax2 = i6;
                    iMax = i5;
                    mediaCodecCreateEncoderByType = mediaCodec;
                }
            } catch (Exception e4) {
                e = e4;
                i5 = iMax;
                i6 = iMax2;
                mediaCodec = mediaCodecCreateEncoderByType;
                str4 = ", size: ";
            }
        }
        int i8 = iMax;
        int i9 = iMax2;
        MediaCodec mediaCodec2 = mediaCodecCreateEncoderByType;
        if (z) {
            str3 = ", Height: ";
            String str6 = ", Limited: 4096";
            String str7 = "Original: ";
            if (i8 > 4096) {
                i = 4096;
                dl30.i(dl30Var, "Width exceeds limit", d6e.h(i8, str7, ", Limited: 4096"), null, null, 60);
                str7 = str7;
                i8 = 4096;
                str6 = ", Limited: 4096";
            } else {
                i = 4096;
            }
            if (i9 > i) {
                dl30.i(dl30Var, "Height exceeds limit", d6e.h(i9, str7, str6), null, null, 60);
                i2 = i;
            } else {
                i2 = i9;
            }
            i3 = 2;
            int i10 = (i8 / 2) * 2;
            int i11 = (i2 / 2) * 2;
            dl30.f(dl30Var, "Final video size", d6e.l("Width: ", i10, i11, str3), 60);
            size = new Size(i10, i11);
        } else {
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                File file2 = (File) it2.next();
                arrayList.add(file2.getName() + " (" + file2.length() + " bytes, exists: " + file2.exists() + ")");
                str2 = str2;
            }
            dl30.i(dl30Var, "Failed to calculate video size", null, "No valid images found in: " + arrayList, null, 58);
            str3 = str2;
            i3 = 2;
            size = null;
        }
        if (size == null) {
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                File file3 = (File) it3.next();
                arrayList2.add(file3.getName() + " (exists: " + file3.exists() + ", size: " + file3.length() + ")");
            }
            dl30.i(dl30Var, "No supported size found", null, "No supported size found for images: " + arrayList2, null, 58);
            return;
        }
        this.f = size;
        int width = size.getWidth();
        Size size2 = this.f;
        if (size2 == null) {
            Intrinsics.l(ContentDisposition.Parameters.Size);
            throw null;
        }
        dl30.f(dl30Var, "Video size determined", d6e.l("Width: ", width, size2.getHeight(), str3), 60);
        Size size3 = this.f;
        if (size3 == null) {
            Intrinsics.l(ContentDisposition.Parameters.Size);
            throw null;
        }
        if (size3.getWidth() != 0) {
            Size size4 = this.f;
            if (size4 == null) {
                Intrinsics.l(ContentDisposition.Parameters.Size);
                throw null;
            }
            if (size4.getHeight() != 0) {
                Size size5 = this.f;
                if (size5 == null) {
                    Intrinsics.l(ContentDisposition.Parameters.Size);
                    throw null;
                }
                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", size5.getWidth(), size5.getHeight());
                mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
                int height = size5.getHeight() * size5.getWidth();
                if (height > 2073600) {
                    i4 = 2000000;
                } else {
                    i4 = height > 921600 ? 1500000 : 1000000;
                }
                mediaFormatCreateVideoFormat.setInteger("bitrate", i4);
                mediaFormatCreateVideoFormat.setInteger("frame-rate", i3);
                mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 0);
                dl30.f(dl30Var, "Configuring encoder", "Format: " + mediaFormatCreateVideoFormat, 60);
                mediaCodec2.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                this.j = mediaCodec2.createInputSurface();
                EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
                this.g = eGLDisplayEglGetDisplay;
                if (Intrinsics.f(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
                    String eGLErrorString = GLUtils.getEGLErrorString(EGL14.eglGetError());
                    dl30.i(dl30Var, "Error getting EGL display", null, eGLErrorString, null, 58);
                    k530.m(rr4.l("Error getting EGL display: ", eGLErrorString));
                    return;
                }
                int[] iArr = new int[i3];
                if (!EGL14.eglInitialize(this.g, iArr, 0, iArr, 1)) {
                    dl30.i(dl30Var, "Error initializing EGL", null, GLUtils.getEGLErrorString(EGL14.eglGetError()), null, 58);
                    k530.m(rr4.l("Error initializing EGL: ", GLUtils.getEGLErrorString(EGL14.eglGetError())));
                    return;
                }
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                EGL14.eglChooseConfig(this.g, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0);
                int iEglGetError = EGL14.eglGetError();
                if (iEglGetError != 12288) {
                    dl30.i(dl30Var, "Failed to choose config while initializing EGL", null, GLUtils.getEGLErrorString(iEglGetError), null, 58);
                    k530.m(GLUtils.getEGLErrorString(iEglGetError));
                    return;
                }
                this.h = EGL14.eglCreateContext(this.g, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, i3, 12344}, 0);
                int iEglGetError2 = EGL14.eglGetError();
                if (iEglGetError2 != 12288) {
                    dl30.i(dl30Var, "Failed to create EGL context", null, GLUtils.getEGLErrorString(iEglGetError2), null, 58);
                    k530.m(GLUtils.getEGLErrorString(iEglGetError2));
                    return;
                }
                this.i = EGL14.eglCreateWindowSurface(this.g, eGLConfigArr[0], this.j, new int[]{12344}, 0);
                int iEglGetError3 = EGL14.eglGetError();
                if (iEglGetError3 != 12288) {
                    dl30.i(dl30Var, "Failed to create EGL surface", null, GLUtils.getEGLErrorString(iEglGetError3), null, 58);
                    k530.m(GLUtils.getEGLErrorString(iEglGetError3));
                    return;
                }
                EGLDisplay eGLDisplay = this.g;
                EGLSurface eGLSurface = this.i;
                if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.h)) {
                    dl30.i(dl30Var, "Failed to make EGL current", null, GLUtils.getEGLErrorString(EGL14.eglGetError()), null, 58);
                    k530.m(rr4.l("Failed to make EGL current: ", GLUtils.getEGLErrorString(EGL14.eglGetError())));
                    return;
                }
                mediaCodec2.start();
                Size size6 = this.f;
                if (size6 == null) {
                    Intrinsics.l(ContentDisposition.Parameters.Size);
                    throw null;
                }
                int width2 = size6.getWidth();
                Size size7 = this.f;
                if (size7 == null) {
                    Intrinsics.l(ContentDisposition.Parameters.Size);
                    throw null;
                }
                dl30.f(dl30Var, "Encoder started successfully", d6e.l("Size: ", width2, size7.getHeight(), "x"), 60);
                this.b = new MediaMuxer(str, 0);
                this.a = mediaCodec2;
                return;
            }
        }
        Size size8 = this.f;
        if (size8 == null) {
            Intrinsics.l(ContentDisposition.Parameters.Size);
            throw null;
        }
        int width3 = size8.getWidth();
        Size size9 = this.f;
        if (size9 != null) {
            dl30.i(dl30Var, "Failed to init encoder", null, d6e.l("Size is 0. Width: ", width3, size9.getHeight(), str3), null, 58);
        } else {
            Intrinsics.l(ContentDisposition.Parameters.Size);
            throw null;
        }
    }

    public final void b(List list) throws InterruptedException {
        ujw ujwVar = new ujw((byte) 3);
        List listB0 = CollectionsKt.B0(list, new yj30((byte) 5));
        int size = listB0.size();
        boolean z = false;
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = 1;
            if (i >= size) {
                c(true);
                return;
            }
            c(z);
            Runtime runtime = this.l;
            long jFreeMemory = runtime.totalMemory() - runtime.freeMemory();
            long jMaxMemory = runtime.maxMemory();
            int i4 = (int) ((100 * jFreeMemory) / jMaxMemory);
            dl30 dl30Var = this.k;
            if (i4 > 80) {
                dl30.i(dl30Var, "High memory usage detected", d6e.l("Memory usage: ", i4, i2, "% at image "), null, null, 60);
                System.gc();
                Thread.sleep(15L);
            }
            if (i2 % 10 == 0) {
                long j = (jFreeMemory / FileSize.KB_COEFFICIENT) / FileSize.KB_COEFFICIENT;
                long j2 = (jMaxMemory / FileSize.KB_COEFFICIENT) / FileSize.KB_COEFFICIENT;
                StringBuilder sbP = fbu.p(j, "Used: ", "MB, Max: ");
                sbP.append(j2);
                sbP.append("MB, Usage: ");
                sbP.append(i4);
                sbP.append("%");
                dl30.f(dl30Var, "Memory usage stats", sbP.toString(), 60);
            }
            File file = (File) listB0.get(i);
            i++;
            File file2 = (File) CollectionsKt.W(i, listB0);
            if (file2 == null) {
                file2 = file;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(file.getPath(), options);
            int i5 = options.outWidth;
            int i6 = options.outHeight;
            if (i5 > 4096 || i6 > 4096) {
                int iMin = Math.min(i5, 4096);
                int iMin2 = Math.min(i6, 4096);
                while (true) {
                    int i7 = i3 * 2;
                    if (i5 / i7 < iMin || i6 / i7 < iMin2) {
                        break;
                    } else {
                        i3 = i7;
                    }
                }
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = i3;
            options2.inPreferredConfig = Bitmap.Config.RGB_565;
            options2.inMutable = false;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
            if (bitmapDecodeFile == null) {
                dl30.i(dl30Var, "Failed to decode image", null, rr4.l("Failed to decode image: ", file.getPath()), null, 58);
                k530.m(rr4.l("Failed to decode image: ", file.getPath()));
                return;
            }
            int i8 = options.outWidth;
            int i9 = options.outHeight;
            int width = bitmapDecodeFile.getWidth();
            int height = bitmapDecodeFile.getHeight();
            int allocationByteCount = bitmapDecodeFile.getAllocationByteCount();
            List list2 = listB0;
            int i10 = size;
            StringBuilder sbS = d6e.s(i8, i9, "Original: ", "x", ", Loaded: ");
            h18.o(width, height, "x", ", Sample size: ", sbS);
            dl30.f(dl30Var, "Loaded bitmap", rr4.g(i3, allocationByteCount, ", Memory: ", " bytes", sbS), 60);
            try {
                Size size2 = this.f;
                if (size2 == null) {
                    Intrinsics.l(ContentDisposition.Parameters.Size);
                    throw null;
                }
                float[] fArr = new float[16];
                Matrix.setIdentityM(fArr, 0);
                Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
                ujwVar.d(size2, bitmapDecodeFile, fArr);
                EGLExt.eglPresentationTimeANDROID(this.g, this.i, this.d * 1000);
                long j3 = Long.parseLong(byc.j(file2)) - Long.parseLong(byc.j(file));
                long j4 = this.d;
                if (j3 == 0) {
                    this.d = j4 + 1000000;
                } else {
                    this.d = (j3 * 1000) + j4;
                }
                EGL14.eglSwapBuffers(this.g, this.i);
                i2++;
                if (!bitmapDecodeFile.isRecycled()) {
                    bitmapDecodeFile.recycle();
                }
                if (i2 % 5 == 0) {
                    System.gc();
                    Thread.sleep(10L);
                }
                z = false;
                listB0 = list2;
                size = i10;
            } catch (Throwable th) {
                if (!bitmapDecodeFile.isRecycled()) {
                    bitmapDecodeFile.recycle();
                }
                throw th;
            }
        }
    }

    public final void c(boolean z) {
        MediaMuxer mediaMuxer;
        MediaCodec mediaCodec = this.a;
        if (mediaCodec == null || (mediaMuxer = this.b) == null) {
            return;
        }
        if (z) {
            mediaCodec.signalEndOfInputStream();
        }
        while (true) {
            MediaCodec.BufferInfo bufferInfo = this.e;
            int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 10000L);
            if (iDequeueOutputBuffer >= 0) {
                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                if (outputBuffer == null) {
                    return;
                }
                bufferInfo.presentationTimeUs = this.d;
                mediaMuxer.writeSampleData(this.c, outputBuffer, bufferInfo);
                mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if ((bufferInfo.flags & 4) != 0) {
                    return;
                }
            } else if (iDequeueOutputBuffer == -1) {
                if (!z) {
                    return;
                }
            } else if (iDequeueOutputBuffer == -2) {
                MediaCodec mediaCodec2 = this.a;
                mediaCodec2.getClass();
                this.c = mediaMuxer.addTrack(mediaCodec2.getOutputFormat());
                mediaMuxer.start();
            }
        }
    }
}
