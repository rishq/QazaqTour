package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class k7i {
    public static final k7i CREATED;
    public static final k7i DESTROYED;
    public static final k7i INITIALIZED;
    public static final k7i RESUMED;
    public static final k7i STARTED;
    public static final /* synthetic */ k7i[] b;
    public static final /* synthetic */ yra c;

    static {
        k7i k7iVar = new k7i("DESTROYED", 0);
        DESTROYED = k7iVar;
        k7i k7iVar2 = new k7i("INITIALIZED", 1);
        INITIALIZED = k7iVar2;
        k7i k7iVar3 = new k7i("CREATED", 2);
        CREATED = k7iVar3;
        k7i k7iVar4 = new k7i("STARTED", 3);
        STARTED = k7iVar4;
        k7i k7iVar5 = new k7i("RESUMED", 4);
        RESUMED = k7iVar5;
        k7i[] k7iVarArr = {k7iVar, k7iVar2, k7iVar3, k7iVar4, k7iVar5};
        b = k7iVarArr;
        c = new yra(k7iVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static k7i valueOf(String str) {
        return (k7i) Enum.valueOf(k7i.class, str);
    }

    public static k7i[] values() {
        return (k7i[]) b.clone();
    }

    public final boolean isAtLeast(k7i k7iVar) {
        k7iVar.getClass();
        return compareTo(k7iVar) >= 0;
    }
}
