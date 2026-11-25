package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rj30 {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    public static void a(String str) {
        if (a.get()) {
            Log.d("DataDome", str);
        }
    }
}
