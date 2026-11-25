package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kbl {
    public static final kbl FINISHED;
    public static final kbl MOVING;
    public static final kbl SETUP;
    public static final kbl UNDEFINED;
    public static final /* synthetic */ kbl[] b;

    static {
        kbl kblVar = new kbl("UNDEFINED", 0);
        UNDEFINED = kblVar;
        kbl kblVar2 = new kbl("SETUP", 1);
        SETUP = kblVar2;
        kbl kblVar3 = new kbl("MOVING", 2);
        MOVING = kblVar3;
        kbl kblVar4 = new kbl("FINISHED", 3);
        FINISHED = kblVar4;
        b = new kbl[]{kblVar, kblVar2, kblVar3, kblVar4};
    }

    public static kbl valueOf(String str) {
        return (kbl) Enum.valueOf(kbl.class, str);
    }

    public static kbl[] values() {
        return (kbl[]) b.clone();
    }
}
