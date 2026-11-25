package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h6c {
    public static final h6c CheckIn;
    public static final h6c EndTimeReminder;
    public static final /* synthetic */ h6c[] b;
    public static final /* synthetic */ yra c;

    static {
        h6c h6cVar = new h6c("CheckIn", 0);
        CheckIn = h6cVar;
        h6c h6cVar2 = new h6c("EndTimeReminder", 1);
        EndTimeReminder = h6cVar2;
        h6c[] h6cVarArr = {h6cVar, h6cVar2};
        b = h6cVarArr;
        c = new yra(h6cVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static h6c valueOf(String str) {
        return (h6c) Enum.valueOf(h6c.class, str);
    }

    public static h6c[] values() {
        return (h6c[]) b.clone();
    }
}
