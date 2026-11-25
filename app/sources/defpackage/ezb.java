package defpackage;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ezb extends bl20 {
    public static final SimpleDateFormat d = new SimpleDateFormat("HH:mm:ss", Locale.US);
    public final g1s c;

    public ezb(k3s k3sVar) {
        k3sVar.getClass();
        this.c = oo3.U(new ucb(k3sVar.b(), this, (byte) 2), a930.G(this), new t4x(5000L, Long.MAX_VALUE), null);
    }
}
