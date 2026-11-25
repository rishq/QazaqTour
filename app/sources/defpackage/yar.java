package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yar {
    public static final yar Bell;
    public static final yar Decreasing;
    public static final /* synthetic */ yar[] b;
    public static final /* synthetic */ yra c;

    static {
        yar yarVar = new yar("Bell", 0);
        Bell = yarVar;
        yar yarVar2 = new yar("Decreasing", 1);
        Decreasing = yarVar2;
        yar[] yarVarArr = {yarVar, yarVar2};
        b = yarVarArr;
        c = new yra(yarVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static yar valueOf(String str) {
        return (yar) Enum.valueOf(yar.class, str);
    }

    public static yar[] values() {
        return (yar[]) b.clone();
    }
}
