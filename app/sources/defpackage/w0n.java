package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w0n {
    public static final t0n a;
    public static final t0n b;

    static {
        t0n t0nVar = null;
        try {
            t0nVar = (t0n) Class.forName("androidx.health.platform.client.proto.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = t0nVar;
        b = new t0n();
    }
}
