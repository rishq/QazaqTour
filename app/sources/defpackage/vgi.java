package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vgi {
    public static final tgi a;
    public static final ugi b;

    static {
        snr snrVar = snr.c;
        tgi tgiVar = null;
        try {
            tgiVar = (tgi) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = tgiVar;
        b = new ugi();
    }

    public static tgi a() {
        return a;
    }

    public static ugi b() {
        return b;
    }
}
