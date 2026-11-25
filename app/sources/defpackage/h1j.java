package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h1j {
    public static final h1j APPEND;
    public static final h1j PREPEND;
    public static final h1j REFRESH;
    public static final /* synthetic */ h1j[] b;
    public static final /* synthetic */ yra c;

    static {
        h1j h1jVar = new h1j("REFRESH", 0);
        REFRESH = h1jVar;
        h1j h1jVar2 = new h1j("PREPEND", 1);
        PREPEND = h1jVar2;
        h1j h1jVar3 = new h1j("APPEND", 2);
        APPEND = h1jVar3;
        h1j[] h1jVarArr = {h1jVar, h1jVar2, h1jVar3};
        b = h1jVarArr;
        c = new yra(h1jVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static h1j valueOf(String str) {
        return (h1j) Enum.valueOf(h1j.class, str);
    }

    public static h1j[] values() {
        return (h1j[]) b.clone();
    }
}
