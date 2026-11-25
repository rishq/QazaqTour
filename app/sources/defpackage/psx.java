package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class psx {
    public static final psx BEGIN_DEFERRED;
    public static final psx BEGIN_EXCLUSIVE;
    public static final psx BEGIN_IMMEDIATE;
    public static final psx END;
    public static final psx ROLLBACK;
    public static final /* synthetic */ psx[] b;
    public static final /* synthetic */ yra c;

    static {
        psx psxVar = new psx("END", 0);
        END = psxVar;
        psx psxVar2 = new psx("ROLLBACK", 1);
        ROLLBACK = psxVar2;
        psx psxVar3 = new psx("BEGIN_EXCLUSIVE", 2);
        BEGIN_EXCLUSIVE = psxVar3;
        psx psxVar4 = new psx("BEGIN_IMMEDIATE", 3);
        BEGIN_IMMEDIATE = psxVar4;
        psx psxVar5 = new psx("BEGIN_DEFERRED", 4);
        BEGIN_DEFERRED = psxVar5;
        psx[] psxVarArr = {psxVar, psxVar2, psxVar3, psxVar4, psxVar5};
        b = psxVarArr;
        c = new yra(psxVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static psx valueOf(String str) {
        return (psx) Enum.valueOf(psx.class, str);
    }

    public static psx[] values() {
        return (psx[]) b.clone();
    }
}
