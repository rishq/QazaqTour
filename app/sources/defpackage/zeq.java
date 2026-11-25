package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zeq {
    public static final c71 a;
    public static final vs5 b;
    public static final evg c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            a = null;
            b = new vs5();
            c = new evg();
        } else if (property.equals("Dalvik")) {
            a = new c71((byte) 0);
            b = new sos((byte) 0);
            c = new qo3();
        } else {
            a = null;
            b = new sos((byte) 1);
            c = new qo3();
        }
    }
}
