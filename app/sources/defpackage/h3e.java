package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h3e {
    public static final h3e Exit;
    public static final h3e Flyover;
    public static final /* synthetic */ h3e[] b;
    public static final /* synthetic */ yra c;

    static {
        h3e h3eVar = new h3e("Flyover", 0);
        Flyover = h3eVar;
        h3e h3eVar2 = new h3e("Exit", 1);
        Exit = h3eVar2;
        h3e[] h3eVarArr = {h3eVar, h3eVar2};
        b = h3eVarArr;
        c = new yra(h3eVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static h3e valueOf(String str) {
        return (h3e) Enum.valueOf(h3e.class, str);
    }

    public static h3e[] values() {
        return (h3e[]) b.clone();
    }
}
