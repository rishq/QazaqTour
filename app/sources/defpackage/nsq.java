package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nsq {
    public static final nsq Final;
    public static final nsq Initial;
    public static final nsq Main;
    public static final /* synthetic */ nsq[] b;
    public static final /* synthetic */ yra c;

    static {
        nsq nsqVar = new nsq("Initial", 0);
        Initial = nsqVar;
        nsq nsqVar2 = new nsq("Main", 1);
        Main = nsqVar2;
        nsq nsqVar3 = new nsq("Final", 2);
        Final = nsqVar3;
        nsq[] nsqVarArr = {nsqVar, nsqVar2, nsqVar3};
        b = nsqVarArr;
        c = new yra(nsqVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static nsq valueOf(String str) {
        return (nsq) Enum.valueOf(nsq.class, str);
    }

    public static nsq[] values() {
        return (nsq[]) b.clone();
    }
}
