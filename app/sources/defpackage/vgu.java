package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class vgu {
    public static final vgu DROP;
    public static final vgu RECORD_AND_SAMPLE;
    public static final vgu RECORD_ONLY;
    public static final /* synthetic */ vgu[] b;
    public static final /* synthetic */ yra c;

    static {
        vgu vguVar = new vgu("DROP", 0);
        DROP = vguVar;
        vgu vguVar2 = new vgu("RECORD_ONLY", 1);
        RECORD_ONLY = vguVar2;
        vgu vguVar3 = new vgu("RECORD_AND_SAMPLE", 2);
        RECORD_AND_SAMPLE = vguVar3;
        vgu[] vguVarArr = {vguVar, vguVar2, vguVar3};
        b = vguVarArr;
        c = new yra(vguVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static vgu valueOf(String str) {
        return (vgu) Enum.valueOf(vgu.class, str);
    }

    public static vgu[] values() {
        return (vgu[]) b.clone();
    }
}
