package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b0k {
    public static final yzj a;
    public static final yzj b;

    static {
        yzj yzjVar = null;
        try {
            yzjVar = (yzj) Class.forName("androidx.health.platform.client.proto.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = yzjVar;
        b = new yzj();
    }
}
