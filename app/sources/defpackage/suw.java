package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class suw {
    public static final suw CLIENT;
    public static final suw CONSUMER;
    public static final suw INTERNAL;
    public static final suw PRODUCER;
    public static final suw SERVER;
    public static final /* synthetic */ suw[] b;
    public static final /* synthetic */ yra c;

    static {
        suw suwVar = new suw("SERVER", 0);
        SERVER = suwVar;
        suw suwVar2 = new suw("CLIENT", 1);
        CLIENT = suwVar2;
        suw suwVar3 = new suw("PRODUCER", 2);
        PRODUCER = suwVar3;
        suw suwVar4 = new suw("CONSUMER", 3);
        CONSUMER = suwVar4;
        suw suwVar5 = new suw("INTERNAL", 4);
        INTERNAL = suwVar5;
        suw[] suwVarArr = {suwVar, suwVar2, suwVar3, suwVar4, suwVar5};
        b = suwVarArr;
        c = new yra(suwVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static suw valueOf(String str) {
        return (suw) Enum.valueOf(suw.class, str);
    }

    public static suw[] values() {
        return (suw[]) b.clone();
    }
}
