package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class en20 {
    public static final en20 Clickable;
    public static final /* synthetic */ en20[] b;
    public static final /* synthetic */ yra c;

    static {
        en20 en20Var = new en20("Clickable", 0);
        Clickable = en20Var;
        en20[] en20VarArr = {en20Var};
        b = en20VarArr;
        c = new yra(en20VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static en20 valueOf(String str) {
        return (en20) Enum.valueOf(en20.class, str);
    }

    public static en20[] values() {
        return (en20[]) b.clone();
    }
}
