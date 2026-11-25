package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h1m {
    public static final h1m Finish;
    public static final h1m Pause;
    public static final h1m Report;
    public static final h1m Resume;
    public static final h1m Start;
    public static final /* synthetic */ h1m[] b;
    public static final /* synthetic */ yra c;

    static {
        h1m h1mVar = new h1m("Start", 0);
        Start = h1mVar;
        h1m h1mVar2 = new h1m("Pause", 1);
        Pause = h1mVar2;
        h1m h1mVar3 = new h1m("Resume", 2);
        Resume = h1mVar3;
        h1m h1mVar4 = new h1m("Finish", 3);
        Finish = h1mVar4;
        h1m h1mVar5 = new h1m("Report", 4);
        Report = h1mVar5;
        h1m[] h1mVarArr = {h1mVar, h1mVar2, h1mVar3, h1mVar4, h1mVar5};
        b = h1mVarArr;
        c = new yra(h1mVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static h1m valueOf(String str) {
        return (h1m) Enum.valueOf(h1m.class, str);
    }

    public static h1m[] values() {
        return (h1m[]) b.clone();
    }
}
