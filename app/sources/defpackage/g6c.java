package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class g6c {
    public static final d6c a = new d6c();
    public static final d6c b;

    static {
        snr snrVar = snr.c;
        d6c d6cVar = null;
        try {
            d6cVar = (d6c) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = d6cVar;
    }
}
