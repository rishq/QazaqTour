package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tuw {
    public static final tuw CLIENT;
    public static final tuw CONSUMER;
    public static final tuw INTERNAL;
    public static final tuw PRODUCER;
    public static final tuw SERVER;
    public static final /* synthetic */ tuw[] b;

    static {
        tuw tuwVar = new tuw("INTERNAL", 0);
        INTERNAL = tuwVar;
        tuw tuwVar2 = new tuw("SERVER", 1);
        SERVER = tuwVar2;
        tuw tuwVar3 = new tuw("CLIENT", 2);
        CLIENT = tuwVar3;
        tuw tuwVar4 = new tuw("PRODUCER", 3);
        PRODUCER = tuwVar4;
        tuw tuwVar5 = new tuw("CONSUMER", 4);
        CONSUMER = tuwVar5;
        b = new tuw[]{tuwVar, tuwVar2, tuwVar3, tuwVar4, tuwVar5};
    }

    public static tuw valueOf(String str) {
        return (tuw) Enum.valueOf(tuw.class, str);
    }

    public static tuw[] values() {
        return (tuw[]) b.clone();
    }
}
