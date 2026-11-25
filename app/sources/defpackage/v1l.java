package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v1l {
    public static final v1l InApp;
    public static final v1l PushNotification;
    public static final /* synthetic */ v1l[] b;
    public static final /* synthetic */ yra c;

    static {
        v1l v1lVar = new v1l("InApp", 0);
        InApp = v1lVar;
        v1l v1lVar2 = new v1l("PushNotification", 1);
        PushNotification = v1lVar2;
        v1l[] v1lVarArr = {v1lVar, v1lVar2};
        b = v1lVarArr;
        c = new yra(v1lVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static v1l valueOf(String str) {
        return (v1l) Enum.valueOf(v1l.class, str);
    }

    public static v1l[] values() {
        return (v1l[]) b.clone();
    }
}
