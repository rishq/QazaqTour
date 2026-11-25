package androidx.media3.exoplayer.audio;

import androidx.media3.common.a;
import defpackage.d6e;
import defpackage.h18;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioSink$InitializationException extends Exception {
    public final boolean b;

    /* JADX WARN: Illegal instructions before constructor call */
    public AudioSink$InitializationException(int i, int i2, int i3, int i4, a aVar, boolean z, AudioOutputProvider$InitializationException audioOutputProvider$InitializationException) {
        StringBuilder sbS = d6e.s(i, i2, "AudioTrack init failed 0 Config(", ", ", ", ");
        h18.o(i3, i4, ", ", ") ", sbS);
        sbS.append(aVar);
        sbS.append(z ? " (recoverable)" : "");
        super(sbS.toString(), audioOutputProvider$InitializationException);
        this.b = z;
    }
}
