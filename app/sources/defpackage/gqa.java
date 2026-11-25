package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gqa {
    public static final gqa Ascent;
    public static final gqa Descent;
    public static final /* synthetic */ gqa[] b;
    public static final /* synthetic */ yra c;

    static {
        gqa gqaVar = new gqa("Ascent", 0);
        Ascent = gqaVar;
        gqa gqaVar2 = new gqa("Descent", 1);
        Descent = gqaVar2;
        gqa[] gqaVarArr = {gqaVar, gqaVar2};
        b = gqaVarArr;
        c = new yra(gqaVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gqa valueOf(String str) {
        return (gqa) Enum.valueOf(gqa.class, str);
    }

    public static gqa[] values() {
        return (gqa[]) b.clone();
    }
}
