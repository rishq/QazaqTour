package defpackage;

import android.media.AudioTrack;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ae2 {
    public final zd2 a;
    public final int b;
    public final owm c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public ae2(AudioTrack audioTrack, owm owmVar) {
        this.a = new zd2(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = owmVar;
        a(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        this.d = i;
        if (i == 0) {
            this.g = 0L;
            this.h = -1L;
            this.i = -9223372036854775807L;
            this.e = System.nanoTime() / 1000;
            this.f = 10000;
            return;
        }
        if (i == 1) {
            this.f = 10000;
            return;
        }
        if (i == 2 || i == 3) {
            this.f = 10000000;
        } else if (i == 4) {
            this.f = 500000;
        } else {
            ea20.q();
        }
    }
}
