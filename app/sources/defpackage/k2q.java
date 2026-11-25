package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class k2q {
    public static final k2q ATTEMPT_MIGRATION;
    public static final k2q NOT_GENERATED;
    public static final k2q REGISTERED;
    public static final k2q REGISTER_ERROR;
    public static final k2q UNREGISTERED;
    public static final /* synthetic */ k2q[] b;

    static {
        k2q k2qVar = new k2q("ATTEMPT_MIGRATION", 0);
        ATTEMPT_MIGRATION = k2qVar;
        k2q k2qVar2 = new k2q("NOT_GENERATED", 1);
        NOT_GENERATED = k2qVar2;
        k2q k2qVar3 = new k2q("UNREGISTERED", 2);
        UNREGISTERED = k2qVar3;
        k2q k2qVar4 = new k2q("REGISTERED", 3);
        REGISTERED = k2qVar4;
        k2q k2qVar5 = new k2q("REGISTER_ERROR", 4);
        REGISTER_ERROR = k2qVar5;
        b = new k2q[]{k2qVar, k2qVar2, k2qVar3, k2qVar4, k2qVar5};
    }

    public static k2q valueOf(String str) {
        return (k2q) Enum.valueOf(k2q.class, str);
    }

    public static k2q[] values() {
        return (k2q[]) b.clone();
    }
}
