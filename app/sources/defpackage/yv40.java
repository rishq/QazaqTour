package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yv40 {
    public static final yv40 d = new yv40();
    public final Runnable a;
    public final Executor b;
    public yv40 c;

    public yv40() {
        this.a = null;
        this.b = null;
    }

    public yv40(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
