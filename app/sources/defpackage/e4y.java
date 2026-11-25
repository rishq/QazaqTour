package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class e4y {
    public static final boolean a;
    public static final boolean b;
    public static final boolean c;

    static {
        Object fctVar;
        Object fctVar2;
        Object fctVar3;
        try {
            ect ectVar = gct.c;
            fctVar = System.getProperty("kotlin.reflect.jvm.useK1Implementation");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        String str = (String) fctVar;
        boolean z = false;
        a = str != null && Boolean.parseBoolean(str);
        try {
            fctVar2 = System.getProperty("kotlin.reflect.jvm.newFakeOverridesImplementation");
        } catch (Throwable th2) {
            ect ectVar3 = gct.c;
            fctVar2 = new fct(th2);
        }
        if (fctVar2 instanceof fct) {
            fctVar2 = null;
        }
        String str2 = (String) fctVar2;
        b = str2 != null && Boolean.parseBoolean(str2);
        try {
            fctVar3 = System.getProperty("kotlin.reflect.jvm.loadMetadataDirectly");
        } catch (Throwable th3) {
            ect ectVar4 = gct.c;
            fctVar3 = new fct(th3);
        }
        String str3 = (String) (fctVar3 instanceof fct ? null : fctVar3);
        if (str3 != null && Boolean.parseBoolean(str3)) {
            z = true;
        }
        c = z;
    }

    public static final boolean a() {
        return a;
    }
}
