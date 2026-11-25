package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wrp {
    public final ConcurrentHashMap a;

    public wrp(byte b) {
        switch (b) {
            case 1:
                this.a = new ConcurrentHashMap();
                new AtomicInteger(0);
                break;
            default:
                this.a = new ConcurrentHashMap();
                break;
        }
    }
}
