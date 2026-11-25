package defpackage;

import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e5e implements Callable {
    public final /* synthetic */ byte b;

    public /* synthetic */ e5e(byte b) {
        this.b = b;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.b) {
            case 0:
                return new ArrayList(16);
            case 1:
                return wvu.a;
            case 2:
                return xvu.a;
            case 3:
                return yvu.a;
            default:
                return zvu.a;
        }
    }
}
