package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class mtg {
    public static final mtg DOUBLE;
    public static final mtg LONG;
    public static final /* synthetic */ mtg[] b;

    static {
        mtg mtgVar = new mtg("LONG", 0);
        LONG = mtgVar;
        mtg mtgVar2 = new mtg("DOUBLE", 1);
        DOUBLE = mtgVar2;
        b = new mtg[]{mtgVar, mtgVar2};
    }

    public static mtg valueOf(String str) {
        return (mtg) Enum.valueOf(mtg.class, str);
    }

    public static mtg[] values() {
        return (mtg[]) b.clone();
    }
}
