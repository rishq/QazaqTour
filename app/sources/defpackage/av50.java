package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class av50 {
    public static byte a = 2;

    public static void a(Object obj, String str) {
        if (obj != null) {
            return;
        }
        k530.j(str);
    }

    public static void b(Object obj) {
        if (obj != null) {
            return;
        }
        k530.j("Cannot return null from a non-@Nullable @Provides method");
    }

    public static void c(Class cls, Object obj) {
        if (obj != null) {
            return;
        }
        k530.f(String.valueOf(cls.getCanonicalName()).concat(" must be set"));
    }
}
