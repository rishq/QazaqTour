package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ksw {
    public static final ksw NAME;
    public static final ksw NONE;
    public static final ksw ORDER;
    public static final ksw RECENTLY_ADDED;
    public static final ksw RECENTLY_DOWNLOADED;
    public static final /* synthetic */ ksw[] b;
    public static final /* synthetic */ yra c;

    static {
        ksw kswVar = new ksw("NAME", 0);
        NAME = kswVar;
        ksw kswVar2 = new ksw("RECENTLY_ADDED", 1);
        RECENTLY_ADDED = kswVar2;
        ksw kswVar3 = new ksw("ORDER", 2);
        ORDER = kswVar3;
        ksw kswVar4 = new ksw("RECENTLY_DOWNLOADED", 3);
        RECENTLY_DOWNLOADED = kswVar4;
        ksw kswVar5 = new ksw("NONE", 4);
        NONE = kswVar5;
        ksw[] kswVarArr = {kswVar, kswVar2, kswVar3, kswVar4, kswVar5};
        b = kswVarArr;
        c = new yra(kswVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ksw valueOf(String str) {
        return (ksw) Enum.valueOf(ksw.class, str);
    }

    public static ksw[] values() {
        return (ksw[]) b.clone();
    }
}
