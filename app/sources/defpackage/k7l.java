package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k7l {
    public static final k7l FINISHED;
    public static final k7l PENDING;
    public static final k7l RUNNING;
    public static final /* synthetic */ k7l[] b;

    static {
        k7l k7lVar = new k7l("PENDING", 0);
        PENDING = k7lVar;
        k7l k7lVar2 = new k7l("RUNNING", 1);
        RUNNING = k7lVar2;
        k7l k7lVar3 = new k7l("FINISHED", 2);
        FINISHED = k7lVar3;
        b = new k7l[]{k7lVar, k7lVar2, k7lVar3};
    }

    public static k7l valueOf(String str) {
        return (k7l) Enum.valueOf(k7l.class, str);
    }

    public static k7l[] values() {
        return (k7l[]) b.clone();
    }
}
