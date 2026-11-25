package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class zin extends AtomicInteger implements cj9 {
    public final cjn b;
    public final mzn c;
    public Serializable d;
    public volatile boolean e;

    public zin(cjn cjnVar, mzn mznVar) {
        this.b = cjnVar;
        this.c = mznVar;
    }

    @Override // defpackage.cj9
    public final void dispose() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.b.b(this);
        this.d = null;
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.e;
    }
}
