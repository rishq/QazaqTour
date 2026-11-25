package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0k {
    public static final a0k a;
    public static final a0k b;

    static {
        snr snrVar = snr.c;
        a0k a0kVar = null;
        try {
            a0kVar = (a0k) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = a0kVar;
        b = new a0k();
    }
}
