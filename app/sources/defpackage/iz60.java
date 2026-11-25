package defpackage;

import android.media.AudioTrack;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class iz60 {
    public final yz30 a;
    public byte b;
    public long c;
    public int d;
    public long e;
    public long f;

    public iz60(AudioTrack audioTrack) {
        this.a = new yz30(audioTrack);
        a(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        this.b = i;
        if (i == 0) {
            this.e = 0L;
            this.f = -1L;
            this.c = System.nanoTime() / 1000;
            this.d = 10000;
            return;
        }
        if (i == 1) {
            this.d = 10000;
        } else if (i == 2 || i == 3) {
            this.d = 10000000;
        } else {
            this.d = 500000;
        }
    }
}
