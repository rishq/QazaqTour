package androidx.media3.exoplayer.mediacodec;

import androidx.media3.common.a;
import defpackage.d6e;
import defpackage.kpk;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class MediaCodecRenderer$DecoderInitializationException extends Exception {
    public final String b;
    public final boolean c;
    public final kpk d;
    public final String e;

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaCodecRenderer$DecoderInitializationException(a aVar, MediaCodecUtil$DecoderQueryException mediaCodecUtil$DecoderQueryException, boolean z, int i) {
        String str = "Decoder init failed: [" + i + "], " + aVar;
        String str2 = aVar.p;
        StringBuilder sbV = d6e.v("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        sbV.append(Math.abs(i));
        this(str, mediaCodecUtil$DecoderQueryException, str2, z, null, sbV.toString());
    }

    public MediaCodecRenderer$DecoderInitializationException(String str, Throwable th, String str2, boolean z, kpk kpkVar, String str3) {
        super(str, th);
        this.b = str2;
        this.c = z;
        this.d = kpkVar;
        this.e = str3;
    }
}
