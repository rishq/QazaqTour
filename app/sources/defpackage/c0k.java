package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class c0k {
    public static final zzj a;
    public static final zzj b;

    static {
        zzj zzjVar = null;
        try {
            zzjVar = (zzj) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = zzjVar;
        b = new zzj();
    }
}
