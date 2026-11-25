package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class y0n {
    public static final v0n a;
    public static final v0n b;

    static {
        snr snrVar = snr.c;
        v0n v0nVar = null;
        try {
            v0nVar = (v0n) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = v0nVar;
        b = new v0n();
    }
}
