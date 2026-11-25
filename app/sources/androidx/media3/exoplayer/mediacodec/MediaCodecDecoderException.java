package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import androidx.media3.decoder.DecoderException;
import defpackage.kpk;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class MediaCodecDecoderException extends DecoderException {
    public final int b;

    public MediaCodecDecoderException(IllegalStateException illegalStateException, kpk kpkVar) {
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        sb.append(kpkVar == null ? null : kpkVar.a);
        super(sb.toString(), illegalStateException);
        boolean z = illegalStateException instanceof MediaCodec.CodecException;
        if (z) {
            ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo();
        }
        this.b = z ? ((MediaCodec.CodecException) illegalStateException).getErrorCode() : 0;
    }
}
