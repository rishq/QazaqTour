package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import io.ktor.http.ContentType;
import io.netty.channel.SelectStrategy;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i51 implements a350 {
    public final Context b;

    public i51(Context context, byte b) {
        context.getClass();
        switch (b) {
            case 2:
                this.b = context;
                break;
            default:
                this.b = context;
                break;
        }
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        ((l150) obj).t(this.b);
    }

    public String b(long j) {
        ri1.a.getClass();
        return new oeg(ri1.a(this.b), d6e.j(j, "areas/", "/profile_photo"), zdg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x011a  */
    /* JADX WARN: Code duplicated, block: B:79:? A[SYNTHETIC] */
    public g170 c(f2w f2wVar) throws Exception {
        String str;
        MediaCodec mediaCodecCreateByCodecName;
        Context context;
        Throwable e;
        int i = vi50.a;
        int i2 = 8;
        k82 k82Var = null;
        MediaCodec mediaCodec = null;
        k82Var = null;
        boolean z = false;
        if (i < 31 && ((context = this.b) == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            try {
                String str2 = ((h170) f2wVar.c).a;
                Trace.beginSection("createCodec:".concat(str2));
                MediaCodec mediaCodecCreateByCodecName2 = MediaCodec.createByCodecName(str2);
                Trace.endSection();
                try {
                    Trace.beginSection("configureCodec");
                    Surface surface = (Surface) f2wVar.f;
                    if (surface != null || !((h170) f2wVar.c).h || i < 35) {
                        i2 = 0;
                    }
                    mediaCodecCreateByCodecName2.configure((MediaFormat) f2wVar.d, surface, (MediaCrypto) null, i2);
                    Trace.endSection();
                    Trace.beginSection("startCodec");
                    mediaCodecCreateByCodecName2.start();
                    Trace.endSection();
                    return new w2y(mediaCodecCreateByCodecName2, (nmj) f2wVar.g, z);
                } catch (IOException e2) {
                    e = e2;
                    mediaCodec = mediaCodecCreateByCodecName2;
                    if (mediaCodec != null) {
                        throw e;
                    }
                    mediaCodec.release();
                    throw e;
                } catch (RuntimeException e3) {
                    e = e3;
                    mediaCodec = mediaCodecCreateByCodecName2;
                    if (mediaCodec != null) {
                        throw e;
                    }
                    mediaCodec.release();
                    throw e;
                }
            } catch (IOException | RuntimeException e4) {
                e = e4;
            }
        } else {
            r670 r670Var = (r670) f2wVar.e;
            h170 h170Var = (h170) f2wVar.c;
            int iB = x540.b(r670Var.m);
            switch (iB) {
                case SelectStrategy.CONTINUE /* -2 */:
                    str = "none";
                    break;
                case -1:
                    str = "unknown";
                    break;
                case 0:
                    str = "default";
                    break;
                case 1:
                    str = ContentType.Audio.TYPE;
                    break;
                case 2:
                    str = ContentType.Video.TYPE;
                    break;
                case 3:
                    str = ContentType.Text.TYPE;
                    break;
                case 4:
                    str = ContentType.Image.TYPE;
                    break;
                case 5:
                    str = "metadata";
                    break;
                default:
                    str = "camera motion";
                    break;
            }
            uwm.S("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(str));
            String str3 = h170Var.a;
            try {
                Trace.beginSection("createCodec:" + str3);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str3);
                try {
                    k82 k82Var2 = new k82(mediaCodecCreateByCodecName, new HandlerThread(k82.L(iB, "ExoPlayer:MediaCodecAsyncAdapter:")), new d170(mediaCodecCreateByCodecName, new HandlerThread(k82.L(iB, "ExoPlayer:MediaCodecQueueingThread:"))), (nmj) f2wVar.g);
                    try {
                        Trace.endSection();
                        Surface surface2 = (Surface) f2wVar.f;
                        if (surface2 != null || !h170Var.h || i < 35) {
                            i2 = 0;
                        }
                        k82.K(k82Var2, (MediaFormat) f2wVar.d, surface2, i2);
                        return k82Var2;
                    } catch (Exception e5) {
                        e = e5;
                        k82Var = k82Var2;
                        if (k82Var != null) {
                            k82Var.o();
                        } else if (mediaCodecCreateByCodecName != null) {
                            mediaCodecCreateByCodecName.release();
                        }
                        throw e;
                    }
                } catch (Exception e6) {
                    e = e6;
                }
            } catch (Exception e7) {
                e = e7;
                mediaCodecCreateByCodecName = null;
            }
        }
    }

    public /* synthetic */ i51(Context context, char c) {
        this.b = context;
    }
}
