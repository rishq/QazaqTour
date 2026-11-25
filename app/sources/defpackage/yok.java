package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yok {
    public static final yok Max;
    public static final yok Min;
    public static final /* synthetic */ yok[] b;
    public static final /* synthetic */ yra c;

    static {
        yok yokVar = new yok("Min", 0);
        Min = yokVar;
        yok yokVar2 = new yok("Max", 1);
        Max = yokVar2;
        yok[] yokVarArr = {yokVar, yokVar2};
        b = yokVarArr;
        c = new yra(yokVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static yok valueOf(String str) {
        return (yok) Enum.valueOf(yok.class, str);
    }

    public static yok[] values() {
        return (yok[]) b.clone();
    }
}
