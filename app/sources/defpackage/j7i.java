package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j7i {
    private static final /* synthetic */ wra $ENTRIES;
    private static final /* synthetic */ j7i[] $VALUES;
    public static final h7i Companion;
    public static final j7i ON_ANY;
    public static final j7i ON_CREATE;
    public static final j7i ON_DESTROY;
    public static final j7i ON_PAUSE;
    public static final j7i ON_RESUME;
    public static final j7i ON_START;
    public static final j7i ON_STOP;

    static {
        j7i j7iVar = new j7i("ON_CREATE", 0);
        ON_CREATE = j7iVar;
        j7i j7iVar2 = new j7i("ON_START", 1);
        ON_START = j7iVar2;
        j7i j7iVar3 = new j7i("ON_RESUME", 2);
        ON_RESUME = j7iVar3;
        j7i j7iVar4 = new j7i("ON_PAUSE", 3);
        ON_PAUSE = j7iVar4;
        j7i j7iVar5 = new j7i("ON_STOP", 4);
        ON_STOP = j7iVar5;
        j7i j7iVar6 = new j7i("ON_DESTROY", 5);
        ON_DESTROY = j7iVar6;
        j7i j7iVar7 = new j7i("ON_ANY", 6);
        ON_ANY = j7iVar7;
        j7i[] j7iVarArr = {j7iVar, j7iVar2, j7iVar3, j7iVar4, j7iVar5, j7iVar6, j7iVar7};
        $VALUES = j7iVarArr;
        $ENTRIES = new yra(j7iVarArr);
        Companion = new h7i();
    }

    public static final j7i downFrom(k7i k7iVar) {
        Companion.getClass();
        return h7i.a(k7iVar);
    }

    public static final j7i downTo(k7i k7iVar) {
        Companion.getClass();
        k7iVar.getClass();
        int i = g7i.a[k7iVar.ordinal()];
        if (i == 1) {
            return ON_STOP;
        }
        if (i == 2) {
            return ON_PAUSE;
        }
        if (i != 4) {
            return null;
        }
        return ON_DESTROY;
    }

    public static wra getEntries() {
        return $ENTRIES;
    }

    public static final j7i upFrom(k7i k7iVar) {
        Companion.getClass();
        return h7i.b(k7iVar);
    }

    public static final j7i upTo(k7i k7iVar) {
        Companion.getClass();
        return h7i.c(k7iVar);
    }

    public static j7i valueOf(String str) {
        return (j7i) Enum.valueOf(j7i.class, str);
    }

    public static j7i[] values() {
        return (j7i[]) $VALUES.clone();
    }

    public final k7i getTargetState() {
        switch (i7i.a[ordinal()]) {
            case 1:
            case 2:
                return k7i.CREATED;
            case 3:
            case 4:
                return k7i.STARTED;
            case 5:
                return k7i.RESUMED;
            case 6:
                return k7i.DESTROYED;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                k530.a();
                return null;
        }
    }
}
