package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f6t {
    public static final f6t BOTTOM;
    public static final f6t TOP;
    public static final /* synthetic */ f6t[] b;
    public static final /* synthetic */ yra c;

    static {
        f6t f6tVar = new f6t("TOP", 0);
        TOP = f6tVar;
        f6t f6tVar2 = new f6t("BOTTOM", 1);
        BOTTOM = f6tVar2;
        f6t[] f6tVarArr = {f6tVar, f6tVar2};
        b = f6tVarArr;
        c = new yra(f6tVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static f6t valueOf(String str) {
        return (f6t) Enum.valueOf(f6t.class, str);
    }

    public static f6t[] values() {
        return (f6t[]) b.clone();
    }
}
