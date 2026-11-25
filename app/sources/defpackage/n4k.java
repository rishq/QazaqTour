package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n4k {
    public static final n4k INTEGRATED;
    public static final n4k NOT_STARTED;
    public static final n4k STARTED;
    public static final /* synthetic */ n4k[] b;
    public static final /* synthetic */ yra c;

    static {
        n4k n4kVar = new n4k("NOT_STARTED", 0);
        NOT_STARTED = n4kVar;
        n4k n4kVar2 = new n4k("STARTED", 1);
        STARTED = n4kVar2;
        n4k n4kVar3 = new n4k("INTEGRATED", 2);
        INTEGRATED = n4kVar3;
        n4k[] n4kVarArr = {n4kVar, n4kVar2, n4kVar3};
        b = n4kVarArr;
        c = new yra(n4kVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static n4k valueOf(String str) {
        return (n4k) Enum.valueOf(n4k.class, str);
    }

    public static n4k[] values() {
        return (n4k[]) b.clone();
    }
}
