package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lgc {
    public static final lgc Local;
    public static final lgc Remote;
    public static final /* synthetic */ lgc[] b;
    public static final /* synthetic */ yra c;

    static {
        lgc lgcVar = new lgc("Local", 0);
        Local = lgcVar;
        lgc lgcVar2 = new lgc("Remote", 1);
        Remote = lgcVar2;
        lgc[] lgcVarArr = {lgcVar, lgcVar2};
        b = lgcVarArr;
        c = new yra(lgcVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static lgc valueOf(String str) {
        return (lgc) Enum.valueOf(lgc.class, str);
    }

    public static lgc[] values() {
        return (lgc[]) b.clone();
    }
}
