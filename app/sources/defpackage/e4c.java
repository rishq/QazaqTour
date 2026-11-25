package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e4c {
    public static final e4c Error;
    public static final e4c Success;
    public static final /* synthetic */ e4c[] b;
    public static final /* synthetic */ yra c;

    static {
        e4c e4cVar = new e4c("Success", 0);
        Success = e4cVar;
        e4c e4cVar2 = new e4c("Error", 1);
        Error = e4cVar2;
        e4c[] e4cVarArr = {e4cVar, e4cVar2};
        b = e4cVarArr;
        c = new yra(e4cVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static e4c valueOf(String str) {
        return (e4c) Enum.valueOf(e4c.class, str);
    }

    public static e4c[] values() {
        return (e4c[]) b.clone();
    }
}
