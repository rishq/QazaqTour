package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a1l {
    public static final a1l Route;
    public static final a1l Track;
    public static final /* synthetic */ a1l[] b;
    public static final /* synthetic */ yra c;

    static {
        a1l a1lVar = new a1l("Route", 0);
        Route = a1lVar;
        a1l a1lVar2 = new a1l("Track", 1);
        Track = a1lVar2;
        a1l[] a1lVarArr = {a1lVar, a1lVar2};
        b = a1lVarArr;
        c = new yra(a1lVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static a1l valueOf(String str) {
        return (a1l) Enum.valueOf(a1l.class, str);
    }

    public static a1l[] values() {
        return (a1l[]) b.clone();
    }
}
