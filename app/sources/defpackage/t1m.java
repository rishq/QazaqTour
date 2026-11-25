package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t1m {
    public static final t1m InProgress;
    public static final t1m Paused;
    public static final t1m PreStart;
    public static final /* synthetic */ t1m[] b;
    public static final /* synthetic */ yra c;

    static {
        t1m t1mVar = new t1m("PreStart", 0);
        PreStart = t1mVar;
        t1m t1mVar2 = new t1m("InProgress", 1);
        InProgress = t1mVar2;
        t1m t1mVar3 = new t1m("Paused", 2);
        Paused = t1mVar3;
        t1m[] t1mVarArr = {t1mVar, t1mVar2, t1mVar3};
        b = t1mVarArr;
        c = new yra(t1mVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static t1m valueOf(String str) {
        return (t1m) Enum.valueOf(t1m.class, str);
    }

    public static t1m[] values() {
        return (t1m[]) b.clone();
    }
}
