package androidx.media3.common.audio;

import defpackage.ld2;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioProcessor$UnhandledAudioFormatException extends Exception {
    public AudioProcessor$UnhandledAudioFormatException(String str, ld2 ld2Var) {
        super(str + ServerSentEventKt.SPACE + ld2Var);
    }

    public AudioProcessor$UnhandledAudioFormatException(ld2 ld2Var) {
        this("Unhandled input format:", ld2Var);
    }
}
