package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.view.Surface;
import ch.qos.logback.core.net.SyslogConstants;
import io.github.crow_misia.libyuv.Yuv;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.text.StringsKt;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xn00 {
    public boolean F;
    public boolean G;
    public boolean H;
    public MediaCodec I;
    public MediaCodec J;
    public MediaCodec K;
    public MediaCodec L;
    public boolean M;
    public boolean N;
    public long P;
    public ch10 a;
    public final Context b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final byte g;
    public MediaMuxer i;
    public MediaFormat m;
    public MediaFormat n;
    public MediaFormat o;
    public MediaFormat p;
    public MediaFormat q;
    public bfn y;
    public final MediaExtractor h = new MediaExtractor();
    public int j = -10;
    public int k = -1;
    public int l = -1;
    public int r = -1;
    public int s = -1;
    public int t = -1;
    public int u = -1;
    public int v = -1;
    public int w = -1;
    public int x = -1;
    public final ArrayList z = new ArrayList();
    public int A = -1;
    public int B = -1;
    public int C = -1;
    public int D = -1;
    public int E = -1;
    public final JSONArray O = new JSONArray();
    public String Q = "";

    public xn00(ch10 ch10Var, Context context, String str) {
        this.a = ch10Var;
        this.b = context;
        this.c = str;
        pmk pmkVar = this.a.a.a;
        if (pmkVar == pmk.Preset3840x2160) {
            this.d = 20000000;
            this.g = (byte) 10;
            this.e = 4096;
            this.f = 4096;
            return;
        }
        this.d = 8000000;
        this.g = (byte) 5;
        this.e = pmkVar.getWidth();
        this.f = this.a.a.a.getHeight();
    }

    public static ArrayList c(String str, boolean z) {
        MediaCodecList mediaCodecList = new MediaCodecList(0);
        ArrayList arrayList = new ArrayList();
        s3 s3VarG0 = cn3.g0(mediaCodecList.getCodecInfos());
        while (s3VarG0.hasNext()) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) s3VarG0.next();
            us5 us5Var = vil.a;
            String name = mediaCodecInfo.getName();
            name.getClass();
            waj.p0(us5Var, "CodecInfo", name);
            String name2 = mediaCodecInfo.getName();
            name2.getClass();
            if (StringsKt.L(name2, str, false) && mediaCodecInfo.isEncoder()) {
                if (!z) {
                    arrayList.add(mediaCodecInfo);
                } else if (j61.e0(mediaCodecInfo)) {
                    arrayList.add(mediaCodecInfo);
                }
            }
        }
        return arrayList;
    }

    public final void a() {
        if (!this.G) {
            this.o = this.m;
            return;
        }
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", this.E, this.D);
        this.o = mediaFormatCreateAudioFormat;
        mediaFormatCreateAudioFormat.getClass();
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        MediaFormat mediaFormat = this.o;
        mediaFormat.getClass();
        mediaFormat.setInteger("profile", 2);
        MediaFormat mediaFormat2 = this.o;
        mediaFormat2.getClass();
        mediaFormat2.setInteger("bitrate", 96000);
        MediaFormat mediaFormat3 = this.o;
        mediaFormat3.getClass();
        mediaFormat3.setInteger("max-bitrate", 96000);
        MediaFormat mediaFormat4 = this.o;
        mediaFormat4.getClass();
        mediaFormat4.setInteger("aac-format-adif", 0);
        Iterator it = c("aac", false).iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) next;
            try {
                mediaCodecInfo.getCapabilitiesForType("audio/mp4a-latm");
                MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(mediaCodecInfo.getName());
                this.L = mediaCodecCreateByCodecName;
                mediaCodecCreateByCodecName.getClass();
                mediaCodecCreateByCodecName.configure(this.o, (Surface) null, (MediaCrypto) null, 1);
                MediaCodec mediaCodec = this.L;
                mediaCodec.getClass();
                mediaCodec.start();
                return;
            } catch (Exception unused) {
                us5 us5Var = vil.a;
                mediaCodecInfo.getName();
                us5Var.getClass();
            }
        }
    }

    public final void b() throws IOException {
        MediaFormat mediaFormat = this.n;
        mediaFormat.getClass();
        j61.X(mediaFormat, "frame-count");
        MediaFormat mediaFormat2 = this.n;
        mediaFormat2.getClass();
        String string = mediaFormat2.getString("mime");
        string.getClass();
        MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string);
        this.I = mediaCodecCreateDecoderByType;
        mediaCodecCreateDecoderByType.getClass();
        mediaCodecCreateDecoderByType.configure(this.n, (Surface) null, (MediaCrypto) null, 0);
        MediaCodec mediaCodec = this.I;
        mediaCodec.getClass();
        mediaCodec.start();
        if (this.G) {
            MediaFormat mediaFormat3 = this.m;
            mediaFormat3.getClass();
            String string2 = mediaFormat3.getString("mime");
            string2.getClass();
            MediaCodec mediaCodecCreateDecoderByType2 = MediaCodec.createDecoderByType(string2);
            this.J = mediaCodecCreateDecoderByType2;
            mediaCodecCreateDecoderByType2.getClass();
            mediaCodecCreateDecoderByType2.configure(this.m, (Surface) null, (MediaCrypto) null, 0);
            MediaCodec mediaCodec2 = this.J;
            mediaCodec2.getClass();
            mediaCodec2.start();
        }
    }

    public final void d() {
        MediaCodec mediaCodec;
        boolean z = this.G;
        MediaExtractor mediaExtractor = this.h;
        ArrayList arrayList = this.z;
        if (!z) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1024);
            byteBufferAllocate.getClass();
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            vn00 vn00Var = new vn00(-1, byteBufferAllocate, bufferInfo, 0, 0, null, SyslogConstants.LOG_CLOCK);
            int sampleData = mediaExtractor.readSampleData(byteBufferAllocate, 0);
            if (sampleData == -1) {
                this.F = true;
                vn00Var = null;
            } else {
                bufferInfo.size = sampleData;
                bufferInfo.presentationTimeUs = mediaExtractor.getSampleTime();
                mediaExtractor.advance();
            }
            if (this.l == -1) {
                vn00Var.getClass();
                arrayList.add(vn00Var);
                return;
            }
            Iterator it = arrayList.iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                e((vn00) next);
            }
            arrayList.clear();
            vn00Var.getClass();
            e(vn00Var);
            return;
        }
        if (!this.F) {
            MediaCodec mediaCodec2 = this.J;
            mediaCodec2.getClass();
            int iDequeueInputBuffer = mediaCodec2.dequeueInputBuffer(0L);
            if (iDequeueInputBuffer >= 0) {
                MediaCodec mediaCodec3 = this.J;
                mediaCodec3.getClass();
                ByteBuffer inputBuffer = mediaCodec3.getInputBuffer(iDequeueInputBuffer);
                inputBuffer.getClass();
                int sampleData2 = mediaExtractor.readSampleData(inputBuffer, 0);
                if (sampleData2 < 0) {
                    this.F = true;
                } else {
                    MediaCodec mediaCodec4 = this.J;
                    mediaCodec4.getClass();
                    mediaCodec4.queueInputBuffer(iDequeueInputBuffer, 0, sampleData2, mediaExtractor.getSampleTime(), 0);
                    mediaExtractor.advance();
                }
            }
        }
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        ArrayList arrayList2 = new ArrayList();
        MediaCodec mediaCodec5 = this.J;
        mediaCodec5.getClass();
        int iDequeueOutputBuffer = mediaCodec5.dequeueOutputBuffer(bufferInfo2, 0L);
        while (iDequeueOutputBuffer > 0) {
            MediaCodec mediaCodec6 = this.J;
            mediaCodec6.getClass();
            ByteBuffer outputBuffer = mediaCodec6.getOutputBuffer(iDequeueOutputBuffer);
            outputBuffer.getClass();
            MediaCodec mediaCodec7 = this.J;
            mediaCodec7.getClass();
            arrayList2.add(new vn00(iDequeueOutputBuffer, outputBuffer, bufferInfo2, 0, 0, mediaCodec7, 128));
            MediaCodec mediaCodec8 = this.J;
            mediaCodec8.getClass();
            iDequeueOutputBuffer = mediaCodec8.dequeueOutputBuffer(bufferInfo2, 0L);
        }
        if (iDequeueOutputBuffer == -2) {
            MediaCodec mediaCodec9 = this.J;
            mediaCodec9.getClass();
            mediaCodec9.getOutputFormat();
        }
        Iterator it2 = arrayList2.iterator();
        it2.getClass();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            next2.getClass();
            vn00 vn00Var2 = (vn00) next2;
            ByteBuffer byteBuffer = vn00Var2.b;
            byteBuffer.rewind();
            MediaCodec mediaCodec10 = this.L;
            mediaCodec10.getClass();
            int iDequeueInputBuffer2 = mediaCodec10.dequeueInputBuffer(0L);
            if (iDequeueInputBuffer2 >= 0) {
                MediaCodec mediaCodec11 = this.L;
                mediaCodec11.getClass();
                ByteBuffer inputBuffer2 = mediaCodec11.getInputBuffer(iDequeueInputBuffer2);
                inputBuffer2.getClass();
                inputBuffer2.rewind();
                inputBuffer2.put(byteBuffer);
                inputBuffer2.rewind();
                MediaCodec mediaCodec12 = this.L;
                mediaCodec12.getClass();
                mediaCodec12.queueInputBuffer(iDequeueInputBuffer2, 0, inputBuffer2.remaining(), vn00Var2.c.presentationTimeUs, 0);
            } else {
                vil.a.getClass();
            }
            if (vn00Var2.e && (mediaCodec = vn00Var2.d) != null) {
                mediaCodec.releaseOutputBuffer(vn00Var2.a, false);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (this.L != null) {
            MediaCodec.BufferInfo bufferInfo3 = new MediaCodec.BufferInfo();
            MediaCodec mediaCodec13 = this.L;
            mediaCodec13.getClass();
            MediaCodec.BufferInfo bufferInfo4 = bufferInfo3;
            int iDequeueOutputBuffer2 = mediaCodec13.dequeueOutputBuffer(bufferInfo3, 0L);
            while (iDequeueOutputBuffer2 >= 0) {
                MediaCodec mediaCodec14 = this.L;
                mediaCodec14.getClass();
                ByteBuffer outputBuffer2 = mediaCodec14.getOutputBuffer(iDequeueOutputBuffer2);
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bufferInfo4.size);
                outputBuffer2.getClass();
                outputBuffer2.get(byteBufferAllocate2.array(), 0, bufferInfo4.size);
                arrayList3.add(new vn00(iDequeueOutputBuffer2, byteBufferAllocate2, bufferInfo4, 0, 0, this.L, true, false));
                MediaCodec mediaCodec15 = this.L;
                mediaCodec15.getClass();
                mediaCodec15.releaseOutputBuffer(iDequeueOutputBuffer2, false);
                bufferInfo4 = new MediaCodec.BufferInfo();
                MediaCodec mediaCodec16 = this.L;
                mediaCodec16.getClass();
                iDequeueOutputBuffer2 = mediaCodec16.dequeueOutputBuffer(bufferInfo4, 0L);
            }
        }
        Iterator it3 = arrayList3.iterator();
        it3.getClass();
        while (it3.hasNext()) {
            Object next3 = it3.next();
            next3.getClass();
            vn00 vn00Var3 = (vn00) next3;
            if (this.l == -1) {
                arrayList.add(vn00Var3);
            } else {
                Iterator it4 = arrayList.iterator();
                it4.getClass();
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    next4.getClass();
                    e((vn00) next4);
                }
                arrayList.clear();
                e(vn00Var3);
            }
        }
    }

    public final void e(vn00 vn00Var) {
        this.P = vn00Var.c.presentationTimeUs * 1000;
        MediaMuxer mediaMuxer = this.i;
        mediaMuxer.getClass();
        mediaMuxer.writeSampleData(this.l, vn00Var.b, vn00Var.c);
    }

    public final void f() {
        MediaCodec mediaCodec;
        int i = 0;
        long j = 0;
        if (!this.F) {
            MediaCodec mediaCodec2 = this.I;
            mediaCodec2.getClass();
            int iDequeueInputBuffer = mediaCodec2.dequeueInputBuffer(0L);
            if (iDequeueInputBuffer >= 0) {
                MediaCodec mediaCodec3 = this.I;
                mediaCodec3.getClass();
                ByteBuffer inputBuffer = mediaCodec3.getInputBuffer(iDequeueInputBuffer);
                inputBuffer.getClass();
                MediaExtractor mediaExtractor = this.h;
                int sampleData = mediaExtractor.readSampleData(inputBuffer, 0);
                if (sampleData < 0) {
                    this.F = true;
                } else {
                    MediaCodec mediaCodec4 = this.I;
                    mediaCodec4.getClass();
                    mediaCodec4.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, mediaExtractor.getSampleTime(), 0);
                    mediaExtractor.advance();
                }
            }
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        ArrayList arrayList = new ArrayList();
        MediaCodec mediaCodec5 = this.I;
        mediaCodec5.getClass();
        int iDequeueOutputBuffer = mediaCodec5.dequeueOutputBuffer(bufferInfo, 0L);
        while (iDequeueOutputBuffer > 0) {
            MediaCodec mediaCodec6 = this.I;
            mediaCodec6.getClass();
            ByteBuffer outputBuffer = mediaCodec6.getOutputBuffer(iDequeueOutputBuffer);
            outputBuffer.getClass();
            int i2 = this.r;
            int i3 = this.s;
            MediaCodec mediaCodec7 = this.I;
            mediaCodec7.getClass();
            arrayList.add(new vn00(iDequeueOutputBuffer, outputBuffer, bufferInfo, i2, i3, mediaCodec7, 128));
            MediaCodec mediaCodec8 = this.I;
            mediaCodec8.getClass();
            iDequeueOutputBuffer = mediaCodec8.dequeueOutputBuffer(bufferInfo, 0L);
        }
        if (iDequeueOutputBuffer == -2) {
            MediaCodec mediaCodec9 = this.I;
            mediaCodec9.getClass();
            MediaFormat outputFormat = mediaCodec9.getOutputFormat();
            this.q = outputFormat;
            outputFormat.getClass();
            this.r = outputFormat.getInteger("width");
            MediaFormat mediaFormat = this.q;
            mediaFormat.getClass();
            this.s = mediaFormat.getInteger("height");
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", this.t, this.u);
            this.p = mediaFormatCreateVideoFormat;
            mediaFormatCreateVideoFormat.getClass();
            mediaFormatCreateVideoFormat.setInteger("color-format", 21);
            MediaFormat mediaFormat2 = this.p;
            mediaFormat2.getClass();
            MediaFormat mediaFormat3 = this.n;
            mediaFormat3.getClass();
            mediaFormat2.setInteger("rotation-degrees", mediaFormat3.getInteger("rotation-degrees"));
            MediaFormat mediaFormat4 = this.p;
            mediaFormat4.getClass();
            mediaFormat4.setInteger("frame-rate", this.v);
            MediaFormat mediaFormat5 = this.p;
            mediaFormat5.getClass();
            int i4 = this.u;
            mediaFormat5.setInteger("slice-height", (i4 / 2) + i4);
            MediaFormat mediaFormat6 = this.p;
            mediaFormat6.getClass();
            mediaFormat6.setInteger("stride", this.t);
            MediaFormat mediaFormat7 = this.p;
            mediaFormat7.getClass();
            mediaFormat7.setInteger("i-frame-interval", this.w);
            MediaFormat mediaFormat8 = this.p;
            mediaFormat8.getClass();
            mediaFormat8.setInteger("bitrate-mode", 1);
            MediaFormat mediaFormat9 = this.p;
            mediaFormat9.getClass();
            mediaFormat9.setInteger("bitrate", this.x);
            Iterator it = c("avc", true).iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) next;
                try {
                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType("video/avc");
                    s3 s3VarG0 = cn3.g0(capabilitiesForType.profileLevels);
                    while (s3VarG0.hasNext()) {
                        MediaCodecInfo.CodecProfileLevel codecProfileLevel = (MediaCodecInfo.CodecProfileLevel) s3VarG0.next();
                        if (codecProfileLevel.profile == 8) {
                            MediaFormat mediaFormat10 = this.p;
                            mediaFormat10.getClass();
                            mediaFormat10.setInteger("profile", codecProfileLevel.profile);
                            MediaFormat mediaFormat11 = this.p;
                            mediaFormat11.getClass();
                            mediaFormat11.setInteger("level", codecProfileLevel.level);
                            break;
                        }
                    }
                    MediaFormat mediaFormat12 = this.p;
                    mediaFormat12.getClass();
                    Object upper = capabilitiesForType.getEncoderCapabilities().getQualityRange().getUpper();
                    upper.getClass();
                    mediaFormat12.setInteger("quality", ((Number) upper).intValue());
                    this.K = MediaCodec.createByCodecName(mediaCodecInfo.getName());
                    if (capabilitiesForType.isFeatureSupported("FEATURE_B_FRAME")) {
                        MediaFormat mediaFormat13 = this.p;
                        mediaFormat13.getClass();
                        mediaFormat13.setInteger("max-bframes", 2);
                        MediaFormat mediaFormat14 = this.p;
                        mediaFormat14.getClass();
                        mediaFormat14.setInteger("output-reorder-depth", 2);
                    }
                    MediaCodec mediaCodec10 = this.K;
                    mediaCodec10.getClass();
                    mediaCodec10.configure(this.p, (Surface) null, (MediaCrypto) null, 1);
                    break;
                } catch (Exception unused) {
                    us5 us5Var = vil.a;
                    mediaCodecInfo.getName();
                    us5Var.getClass();
                }
            }
            MediaCodec mediaCodec11 = this.K;
            mediaCodec11.getClass();
            mediaCodec11.start();
        }
        Iterator it2 = arrayList.iterator();
        it2.getClass();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            next2.getClass();
            vn00 vn00Var = (vn00) next2;
            MediaCodec mediaCodec12 = this.K;
            mediaCodec12.getClass();
            int iDequeueInputBuffer2 = mediaCodec12.dequeueInputBuffer(j);
            if (iDequeueInputBuffer2 >= 0) {
                bfn bfnVar = vn00Var.f;
                bfnVar.getClass();
                bfn bfnVar2 = this.y;
                bfnVar2.getClass();
                e0d e0dVar = e0d.BILINEAR;
                e0dVar.getClass();
                Yuv yuv = Yuv.INSTANCE;
                xeq xeqVar = bfnVar.e;
                ByteBuffer byteBuffer = xeqVar.b;
                int i5 = xeqVar.a;
                int iL = wq60.L(bfnVar, i);
                xeq xeqVar2 = bfnVar.f;
                ByteBuffer byteBuffer2 = xeqVar2.b;
                int i6 = xeqVar2.a;
                int iL2 = wq60.L(bfnVar, 1);
                Rect rect = bfnVar.c;
                int iWidth = rect.width();
                int iHeight = rect.height();
                xeq xeqVar3 = bfnVar2.e;
                ByteBuffer byteBuffer3 = xeqVar3.b;
                int i7 = xeqVar3.a;
                int iL3 = wq60.L(bfnVar2, i);
                xeq xeqVar4 = bfnVar2.f;
                ByteBuffer byteBuffer4 = xeqVar4.b;
                int i8 = xeqVar4.a;
                int iL4 = wq60.L(bfnVar2, 1);
                Rect rect2 = bfnVar2.c;
                yuv.scaleNV12Scale(byteBuffer, i5, iL, byteBuffer2, i6, iL2, iWidth, iHeight, byteBuffer3, i7, iL3, byteBuffer4, i8, iL4, rect2.width(), rect2.height(), e0dVar.getMode());
                MediaCodec mediaCodec13 = this.K;
                mediaCodec13.getClass();
                ByteBuffer inputBuffer2 = mediaCodec13.getInputBuffer(iDequeueInputBuffer2);
                inputBuffer2.getClass();
                inputBuffer2.clear();
                bfn bfnVar3 = this.y;
                bfnVar3.getClass();
                int i9 = 0;
                for (xeq xeqVar5 : bfnVar3.b) {
                    Yuv.INSTANCE.memcopy(inputBuffer2, i9, xeqVar5.b, 0, Math.min(xeqVar5.c, inputBuffer2.capacity() - i9));
                    i9 += xeqVar5.c;
                }
                MediaCodec mediaCodec14 = this.K;
                mediaCodec14.getClass();
                mediaCodec14.queueInputBuffer(iDequeueInputBuffer2, 0, inputBuffer2.capacity(), vn00Var.c.presentationTimeUs, 0);
            }
            if (vn00Var.e && (mediaCodec = vn00Var.d) != null) {
                mediaCodec.releaseOutputBuffer(vn00Var.a, false);
            }
            it2 = it2;
            i = 0;
            j = 0;
        }
        ArrayList arrayList2 = new ArrayList();
        if (this.K != null) {
            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
            MediaCodec mediaCodec15 = this.K;
            mediaCodec15.getClass();
            MediaCodec.BufferInfo bufferInfo3 = bufferInfo2;
            int iDequeueOutputBuffer2 = mediaCodec15.dequeueOutputBuffer(bufferInfo2, 0L);
            while (iDequeueOutputBuffer2 >= 0) {
                if (!this.H) {
                    MediaMuxer mediaMuxer = this.i;
                    mediaMuxer.getClass();
                    MediaCodec mediaCodec16 = this.K;
                    mediaCodec16.getClass();
                    this.k = mediaMuxer.addTrack(mediaCodec16.getOutputFormat());
                    MediaMuxer mediaMuxer2 = this.i;
                    mediaMuxer2.getClass();
                    MediaFormat mediaFormat15 = this.n;
                    mediaFormat15.getClass();
                    mediaMuxer2.setOrientationHint(mediaFormat15.getInteger("rotation-degrees"));
                    if (this.G) {
                        MediaMuxer mediaMuxer3 = this.i;
                        mediaMuxer3.getClass();
                        MediaCodec mediaCodec17 = this.L;
                        mediaCodec17.getClass();
                        this.l = mediaMuxer3.addTrack(mediaCodec17.getOutputFormat());
                    } else if (this.m != null) {
                        MediaMuxer mediaMuxer4 = this.i;
                        mediaMuxer4.getClass();
                        MediaFormat mediaFormat16 = this.m;
                        mediaFormat16.getClass();
                        this.l = mediaMuxer4.addTrack(mediaFormat16);
                    }
                    MediaMuxer mediaMuxer5 = this.i;
                    mediaMuxer5.getClass();
                    mediaMuxer5.start();
                    this.H = true;
                }
                MediaCodec mediaCodec18 = this.K;
                mediaCodec18.getClass();
                ByteBuffer outputBuffer2 = mediaCodec18.getOutputBuffer(iDequeueOutputBuffer2);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bufferInfo3.size);
                outputBuffer2.getClass();
                outputBuffer2.get(byteBufferAllocate.array(), 0, bufferInfo3.size);
                arrayList2.add(new vn00(iDequeueOutputBuffer2, byteBufferAllocate, bufferInfo3, 0, 0, this.K, true, false));
                MediaCodec mediaCodec19 = this.K;
                mediaCodec19.getClass();
                mediaCodec19.releaseOutputBuffer(iDequeueOutputBuffer2, false);
                bufferInfo3 = new MediaCodec.BufferInfo();
                MediaCodec mediaCodec20 = this.K;
                mediaCodec20.getClass();
                iDequeueOutputBuffer2 = mediaCodec20.dequeueOutputBuffer(bufferInfo3, 0L);
            }
        }
        Iterator it3 = arrayList2.iterator();
        it3.getClass();
        while (it3.hasNext()) {
            Object next3 = it3.next();
            next3.getClass();
            vn00 vn00Var2 = (vn00) next3;
            ByteBuffer byteBuffer5 = vn00Var2.b;
            MediaCodec.BufferInfo bufferInfo4 = vn00Var2.c;
            byte b = (byte) (byteBuffer5.get(4) & 31);
            if (b != 5 && b != 7) {
                if (b == 8) {
                }
                this.P = bufferInfo4.presentationTimeUs * 1000;
                MediaMuxer mediaMuxer6 = this.i;
                mediaMuxer6.getClass();
                mediaMuxer6.writeSampleData(this.k, byteBuffer5, bufferInfo4);
            }
            us5 us5Var2 = vil.a;
            int i10 = bufferInfo4.size;
            us5Var2.getClass();
            this.P = bufferInfo4.presentationTimeUs * 1000;
            MediaMuxer mediaMuxer7 = this.i;
            mediaMuxer7.getClass();
            mediaMuxer7.writeSampleData(this.k, byteBuffer5, bufferInfo4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:120:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:125:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:155:0x0249 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0240 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0169  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:93:0x0226  */
    /* JADX WARN: Code duplicated, block: B:95:0x0229  */
    /* JADX WARN: Code duplicated, block: B:98:0x0238 A[Catch: all -> 0x0244, Exception -> 0x0247, TryCatch #4 {Exception -> 0x0247, blocks: (B:96:0x0234, B:98:0x0238, B:100:0x0240, B:105:0x0249, B:106:0x024d), top: B:136:0x0234, outer: #1 }] */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02d7, code lost:
    
        if (r8.i(r6, r8, r10, r12, r14, r15, r15, r5) == r6) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f5, code lost:
    
        if (r8.h(r6, r8, r10, r12, r12, r14, r15, r0, r5) == r6) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02f7, code lost:
    
        return r6;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x01ca, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.yk6 r24) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 767
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn00.g(yk6):java.lang.Object");
    }

    public final void h() {
        waj.p0(vil.a, "TranscoderContext", "releaseCodecs(): called");
        MediaCodec mediaCodec = this.I;
        if (mediaCodec != null) {
            j61.m0(mediaCodec);
        }
        MediaCodec mediaCodec2 = this.J;
        if (mediaCodec2 != null) {
            j61.m0(mediaCodec2);
        }
        MediaCodec mediaCodec3 = this.K;
        if (mediaCodec3 != null) {
            j61.m0(mediaCodec3);
        }
        MediaCodec mediaCodec4 = this.L;
        if (mediaCodec4 != null) {
            j61.m0(mediaCodec4);
        }
        try {
            this.h.release();
        } catch (Exception unused) {
            us5 us5Var = vil.a;
            vil.a.getClass();
        }
        MediaMuxer mediaMuxer = this.i;
        if (mediaMuxer != null) {
            try {
                mediaMuxer.stop();
                mediaMuxer.release();
            } catch (Exception unused2) {
                vil.a.getClass();
            }
        }
    }
}
