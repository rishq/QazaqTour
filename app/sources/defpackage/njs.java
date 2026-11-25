package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class njs {
    public static final njs ALLOW;
    public static final njs PREVENT;
    public static final njs PREVENT_WHEN_EMPTY;
    public static final /* synthetic */ njs[] b;

    static {
        njs njsVar = new njs("ALLOW", 0);
        ALLOW = njsVar;
        njs njsVar2 = new njs("PREVENT_WHEN_EMPTY", 1);
        PREVENT_WHEN_EMPTY = njsVar2;
        njs njsVar3 = new njs("PREVENT", 2);
        PREVENT = njsVar3;
        b = new njs[]{njsVar, njsVar2, njsVar3};
    }

    public static njs valueOf(String str) {
        return (njs) Enum.valueOf(njs.class, str);
    }

    public static njs[] values() {
        return (njs[]) b.clone();
    }
}
