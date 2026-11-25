package androidx.media3.exoplayer.audio;

import androidx.media3.common.a;
import defpackage.fbu;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioSink$WriteException extends Exception {
    public final int b;
    public final boolean c;
    public final a d;

    public AudioSink$WriteException(int i, a aVar, boolean z) {
        super(fbu.f(i, "AudioTrack write failed: "));
        this.c = z;
        this.b = i;
        this.d = aVar;
    }
}
