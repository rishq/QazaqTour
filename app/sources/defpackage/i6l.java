package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class i6l {
    public static final i6l ABSTRACT;
    public static final g6l Companion;
    public static final i6l FINAL;
    public static final i6l OPEN;
    public static final i6l SEALED;
    public static final /* synthetic */ i6l[] b;

    static {
        i6l i6lVar = new i6l("FINAL", 0);
        FINAL = i6lVar;
        i6l i6lVar2 = new i6l("SEALED", 1);
        SEALED = i6lVar2;
        i6l i6lVar3 = new i6l("OPEN", 2);
        OPEN = i6lVar3;
        i6l i6lVar4 = new i6l("ABSTRACT", 3);
        ABSTRACT = i6lVar4;
        b = new i6l[]{i6lVar, i6lVar2, i6lVar3, i6lVar4};
        Companion = new g6l();
    }

    public static i6l valueOf(String str) {
        return (i6l) Enum.valueOf(i6l.class, str);
    }

    public static i6l[] values() {
        return (i6l[]) b.clone();
    }
}
