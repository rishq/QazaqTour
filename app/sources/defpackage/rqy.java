package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rqy {
    public static final rqy BLOCKED;
    public static final rqy BLOCKED_INTERVAL;
    public static final rqy UNBLOCKED;
    public static final /* synthetic */ rqy[] b;
    public static final /* synthetic */ yra c;

    static {
        rqy rqyVar = new rqy("BLOCKED", 0);
        BLOCKED = rqyVar;
        rqy rqyVar2 = new rqy("BLOCKED_INTERVAL", 1);
        BLOCKED_INTERVAL = rqyVar2;
        rqy rqyVar3 = new rqy("UNBLOCKED", 2);
        UNBLOCKED = rqyVar3;
        rqy[] rqyVarArr = {rqyVar, rqyVar2, rqyVar3};
        b = rqyVarArr;
        c = new yra(rqyVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rqy valueOf(String str) {
        return (rqy) Enum.valueOf(rqy.class, str);
    }

    public static rqy[] values() {
        return (rqy[]) b.clone();
    }
}
