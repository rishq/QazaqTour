package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j5e implements Callable, x3e {
    public final Object b;

    public j5e(Object obj) {
        this.b = obj;
    }

    @Override // defpackage.x3e
    public final Object apply(Object obj) {
        return this.b;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.b;
    }
}
