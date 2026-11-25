package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pun {
    public static final pun ACTIVE;
    public static final pun PENDING;
    public static final /* synthetic */ pun[] b;
    public static final /* synthetic */ yra c;

    static {
        pun punVar = new pun("ACTIVE", 0);
        ACTIVE = punVar;
        pun punVar2 = new pun("PENDING", 1);
        PENDING = punVar2;
        pun[] punVarArr = {punVar, punVar2};
        b = punVarArr;
        c = new yra(punVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pun valueOf(String str) {
        return (pun) Enum.valueOf(pun.class, str);
    }

    public static pun[] values() {
        return (pun[]) b.clone();
    }
}
