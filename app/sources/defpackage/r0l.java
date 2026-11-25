package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class r0l {
    public static final r0l ADD;
    public static final r0l EXCLUDE_INTERSECTIONS;
    public static final r0l INTERSECT;
    public static final r0l MERGE;
    public static final r0l SUBTRACT;
    public static final /* synthetic */ r0l[] b;

    static {
        r0l r0lVar = new r0l("MERGE", 0);
        MERGE = r0lVar;
        r0l r0lVar2 = new r0l("ADD", 1);
        ADD = r0lVar2;
        r0l r0lVar3 = new r0l("SUBTRACT", 2);
        SUBTRACT = r0lVar3;
        r0l r0lVar4 = new r0l("INTERSECT", 3);
        INTERSECT = r0lVar4;
        r0l r0lVar5 = new r0l("EXCLUDE_INTERSECTIONS", 4);
        EXCLUDE_INTERSECTIONS = r0lVar5;
        b = new r0l[]{r0lVar, r0lVar2, r0lVar3, r0lVar4, r0lVar5};
    }

    public static r0l forId(int i) {
        if (i == 1) {
            return MERGE;
        }
        if (i == 2) {
            return ADD;
        }
        if (i == 3) {
            return SUBTRACT;
        }
        if (i != 4) {
            return i != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
        }
        return INTERSECT;
    }

    public static r0l valueOf(String str) {
        return (r0l) Enum.valueOf(r0l.class, str);
    }

    public static r0l[] values() {
        return (r0l[]) b.clone();
    }
}
