package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class imj extends FutureTask {
    public jmj b;

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        try {
            if (isCancelled()) {
                return;
            }
            try {
                this.b.d((hmj) get());
            } catch (InterruptedException | ExecutionException e) {
                this.b.d(new hmj(e));
            }
        } finally {
            this.b = null;
        }
    }
}
