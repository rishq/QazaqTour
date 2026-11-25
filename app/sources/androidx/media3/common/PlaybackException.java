package androidx.media3.common;

import defpackage.cy3;
import defpackage.va20;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PlaybackException extends Exception {
    public final int b;
    public final long c;

    static {
        cy3.p(0, 1, 2, 3, 4);
        va20.L(5);
    }

    public PlaybackException(String str, Throwable th, int i, long j) {
        super(str, th);
        this.b = i;
        this.c = j;
    }
}
