package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class sgh {
    public static final sgh INTERNAL;
    public static final sgh PRIVATE;
    public static final sgh PROTECTED;
    public static final sgh PUBLIC;
    public static final /* synthetic */ sgh[] b;
    public static final /* synthetic */ yra c;

    static {
        sgh sghVar = new sgh("PUBLIC", 0);
        PUBLIC = sghVar;
        sgh sghVar2 = new sgh("PROTECTED", 1);
        PROTECTED = sghVar2;
        sgh sghVar3 = new sgh("INTERNAL", 2);
        INTERNAL = sghVar3;
        sgh sghVar4 = new sgh("PRIVATE", 3);
        PRIVATE = sghVar4;
        sgh[] sghVarArr = {sghVar, sghVar2, sghVar3, sghVar4};
        b = sghVarArr;
        c = new yra(sghVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static sgh valueOf(String str) {
        return (sgh) Enum.valueOf(sgh.class, str);
    }

    public static sgh[] values() {
        return (sgh[]) b.clone();
    }
}
