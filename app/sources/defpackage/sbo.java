package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sbo {
    public static final sbo ENV_VARIABLE;
    public static final sbo FILE;
    public static final sbo GENERIC;
    public static final sbo RESOURCE;
    public static final sbo URL;
    public static final /* synthetic */ sbo[] b;

    static {
        sbo sboVar = new sbo("GENERIC", 0);
        GENERIC = sboVar;
        sbo sboVar2 = new sbo("FILE", 1);
        FILE = sboVar2;
        sbo sboVar3 = new sbo("URL", 2);
        URL = sboVar3;
        sbo sboVar4 = new sbo("RESOURCE", 3);
        RESOURCE = sboVar4;
        sbo sboVar5 = new sbo("ENV_VARIABLE", 4);
        ENV_VARIABLE = sboVar5;
        b = new sbo[]{sboVar, sboVar2, sboVar3, sboVar4, sboVar5};
    }

    public static sbo valueOf(String str) {
        return (sbo) Enum.valueOf(sbo.class, str);
    }

    public static sbo[] values() {
        return (sbo[]) b.clone();
    }
}
