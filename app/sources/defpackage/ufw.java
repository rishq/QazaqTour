package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ufw extends CancellationException {
    public final j3h b;

    public ufw(j3h j3hVar) {
        super("Cancelled isolated runner");
        this.b = j3hVar;
    }
}
