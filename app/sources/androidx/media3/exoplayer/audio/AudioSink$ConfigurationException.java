package androidx.media3.exoplayer.audio;

import androidx.media3.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioSink$ConfigurationException extends Exception {
    public final a b;

    public AudioSink$ConfigurationException(Exception exc, a aVar) {
        super(exc);
        this.b = aVar;
    }

    public AudioSink$ConfigurationException(String str, a aVar) {
        super(str);
        this.b = aVar;
    }
}
