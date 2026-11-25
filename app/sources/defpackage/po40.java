package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class po40 {
    public static final ao40 a = new ao40();
    public static final ao40 b;

    static {
        ao40 ao40Var = null;
        try {
            ao40Var = (ao40) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = ao40Var;
    }
}
