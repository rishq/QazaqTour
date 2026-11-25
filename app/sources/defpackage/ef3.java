package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ef3 extends CountDownLatch implements r96, wb {
    public Throwable b;

    public ef3() {
        super(1);
    }

    @Override // defpackage.r96
    public final void accept(Object obj) {
        this.b = (Throwable) obj;
        countDown();
    }

    @Override // defpackage.wb
    public final void run() {
        countDown();
    }
}
