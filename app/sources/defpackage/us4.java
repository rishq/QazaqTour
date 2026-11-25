package defpackage;

import android.hardware.SensorManager;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class us4 {
    public static SensorManager c;
    public static pk20 d;
    public static String e;
    public static volatile boolean h;
    public static final us4 a = new us4();
    public static final qk20 b = new qk20();
    public static final AtomicBoolean f = new AtomicBoolean(true);
    public static final AtomicBoolean g = new AtomicBoolean(false);

    public static final String a() {
        if (qp6.a.contains(us4.class)) {
            return null;
        }
        try {
            String string = e;
            if (string == null) {
                string = UUID.randomUUID().toString();
                e = string;
            }
            if (string != null) {
                return string;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        } catch (Throwable th) {
            qp6.a(us4.class, th);
            return null;
        }
    }
}
