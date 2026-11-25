package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class we50 {
    public static final we50 a = new we50();

    public final ch50 a(Looper looper, Handler.Callback callback) {
        return new ch50(new Handler(looper, callback));
    }
}
