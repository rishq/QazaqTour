package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class x4n {
    public static final x4n CONTINUE;
    public static final x4n REMOVE;
    public static final x4n SKIP_CHILDREN;
    public static final x4n SKIP_ENTIRELY;
    public static final x4n STOP;
    public static final /* synthetic */ x4n[] b;

    static {
        x4n x4nVar = new x4n("CONTINUE", 0);
        CONTINUE = x4nVar;
        x4n x4nVar2 = new x4n("SKIP_CHILDREN", 1);
        SKIP_CHILDREN = x4nVar2;
        x4n x4nVar3 = new x4n("SKIP_ENTIRELY", 2);
        SKIP_ENTIRELY = x4nVar3;
        x4n x4nVar4 = new x4n("REMOVE", 3);
        REMOVE = x4nVar4;
        x4n x4nVar5 = new x4n("STOP", 4);
        STOP = x4nVar5;
        b = new x4n[]{x4nVar, x4nVar2, x4nVar3, x4nVar4, x4nVar5};
    }

    public static x4n valueOf(String str) {
        return (x4n) Enum.valueOf(x4n.class, str);
    }

    public static x4n[] values() {
        return (x4n[]) b.clone();
    }
}
