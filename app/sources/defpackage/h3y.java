package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h3y {
    public static final h3y a = new h3y();

    public final n3y a(Looper looper, Handler.Callback callback) {
        return new n3y(new Handler(looper, callback));
    }
}
