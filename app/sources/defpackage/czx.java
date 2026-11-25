package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class czx {
    public static final czx ABORTED;
    public static final czx FAILED;
    public static final czx IN_PROGRESS;
    public static final czx NOT_RUN;
    public static final czx PARTIAL_FAILURE;
    public static final czx RUNNING;
    public static final czx SUCCESS;
    public static final /* synthetic */ czx[] b;
    public static final /* synthetic */ yra c;

    static {
        czx czxVar = new czx("IN_PROGRESS", 0);
        IN_PROGRESS = czxVar;
        czx czxVar2 = new czx("NOT_RUN", 1);
        NOT_RUN = czxVar2;
        czx czxVar3 = new czx("RUNNING", 2);
        RUNNING = czxVar3;
        czx czxVar4 = new czx("SUCCESS", 3);
        SUCCESS = czxVar4;
        czx czxVar5 = new czx("PARTIAL_FAILURE", 4);
        PARTIAL_FAILURE = czxVar5;
        czx czxVar6 = new czx("FAILED", 5);
        FAILED = czxVar6;
        czx czxVar7 = new czx("ABORTED", 6);
        ABORTED = czxVar7;
        czx[] czxVarArr = {czxVar, czxVar2, czxVar3, czxVar4, czxVar5, czxVar6, czxVar7};
        b = czxVarArr;
        c = new yra(czxVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static czx valueOf(String str) {
        return (czx) Enum.valueOf(czx.class, str);
    }

    public static czx[] values() {
        return (czx[]) b.clone();
    }
}
