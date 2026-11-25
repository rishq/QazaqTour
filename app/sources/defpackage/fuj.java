package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fuj {
    public static final euj Companion;
    public static final fuj NAVIGATOR_OVERFLOW;
    public static final fuj THREE_D_MAPS;
    public static final /* synthetic */ fuj[] b;
    public static final /* synthetic */ yra c;

    static {
        fuj fujVar = new fuj("THREE_D_MAPS", 0);
        THREE_D_MAPS = fujVar;
        fuj fujVar2 = new fuj("NAVIGATOR_OVERFLOW", 1);
        NAVIGATOR_OVERFLOW = fujVar2;
        fuj[] fujVarArr = {fujVar, fujVar2};
        b = fujVarArr;
        c = new yra(fujVarArr);
        Companion = new euj();
    }

    public static wra getEntries() {
        return c;
    }

    public static fuj valueOf(String str) {
        return (fuj) Enum.valueOf(fuj.class, str);
    }

    public static fuj[] values() {
        return (fuj[]) b.clone();
    }

    public final String toStringArg() {
        return name();
    }
}
