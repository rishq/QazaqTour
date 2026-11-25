package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class b1g {
    public static final b1g Android;
    public static final a1g Companion;
    public static final b1g Desktop;
    public static final /* synthetic */ b1g[] b;
    public static final /* synthetic */ yra c;

    static {
        b1g b1gVar = new b1g("Android", 0);
        Android = b1gVar;
        b1g b1gVar2 = new b1g("Desktop", 1);
        Desktop = b1gVar2;
        b1g[] b1gVarArr = {b1gVar, b1gVar2};
        b = b1gVarArr;
        c = new yra(b1gVarArr);
        Companion = new a1g();
    }

    public static wra getEntries() {
        return c;
    }

    public static b1g valueOf(String str) {
        return (b1g) Enum.valueOf(b1g.class, str);
    }

    public static b1g[] values() {
        return (b1g[]) b.clone();
    }
}
