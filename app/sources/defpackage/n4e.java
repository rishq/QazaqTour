package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class n4e {
    public static final m4e Companion;
    public static final n4e Function;
    public static final n4e KFunction;
    public static final n4e KSuspendFunction;
    public static final n4e SuspendFunction;
    public static final n4e UNKNOWN;
    public static final /* synthetic */ n4e[] b;

    static {
        n4e n4eVar = new n4e("Function", 0);
        Function = n4eVar;
        n4e n4eVar2 = new n4e("SuspendFunction", 1);
        SuspendFunction = n4eVar2;
        n4e n4eVar3 = new n4e("KFunction", 2);
        KFunction = n4eVar3;
        n4e n4eVar4 = new n4e("KSuspendFunction", 3);
        KSuspendFunction = n4eVar4;
        n4e n4eVar5 = new n4e("UNKNOWN", 4);
        UNKNOWN = n4eVar5;
        b = new n4e[]{n4eVar, n4eVar2, n4eVar3, n4eVar4, n4eVar5};
        Companion = new m4e();
    }

    public static n4e valueOf(String str) {
        return (n4e) Enum.valueOf(n4e.class, str);
    }

    public static n4e[] values() {
        return (n4e[]) b.clone();
    }
}
