package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class x0n {
    public static final u0n a;
    public static final u0n b;

    static {
        u0n u0nVar = null;
        try {
            u0nVar = (u0n) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = u0nVar;
        b = new u0n();
    }
}
