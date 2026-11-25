package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sfw {
    public static final sfw CLEARED;
    public static final sfw COMPLETE;
    public static final sfw FAILED;
    public static final sfw PENDING;
    public static final sfw RUNNING;
    public static final sfw WAITING_FOR_SIZE;
    public static final /* synthetic */ sfw[] b;

    static {
        sfw sfwVar = new sfw("PENDING", 0);
        PENDING = sfwVar;
        sfw sfwVar2 = new sfw("RUNNING", 1);
        RUNNING = sfwVar2;
        sfw sfwVar3 = new sfw("WAITING_FOR_SIZE", 2);
        WAITING_FOR_SIZE = sfwVar3;
        sfw sfwVar4 = new sfw("COMPLETE", 3);
        COMPLETE = sfwVar4;
        sfw sfwVar5 = new sfw("FAILED", 4);
        FAILED = sfwVar5;
        sfw sfwVar6 = new sfw("CLEARED", 5);
        CLEARED = sfwVar6;
        b = new sfw[]{sfwVar, sfwVar2, sfwVar3, sfwVar4, sfwVar5, sfwVar6};
    }

    public static sfw valueOf(String str) {
        return (sfw) Enum.valueOf(sfw.class, str);
    }

    public static sfw[] values() {
        return (sfw[]) b.clone();
    }
}
