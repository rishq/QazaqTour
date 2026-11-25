package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t0v {
    public static final t0v ERROR;
    public static final t0v INFO;
    public static final t0v WARNING;
    public static final /* synthetic */ t0v[] b;
    public static final /* synthetic */ yra c;

    static {
        t0v t0vVar = new t0v("INFO", 0);
        INFO = t0vVar;
        t0v t0vVar2 = new t0v("WARNING", 1);
        WARNING = t0vVar2;
        t0v t0vVar3 = new t0v("ERROR", 2);
        ERROR = t0vVar3;
        t0v[] t0vVarArr = {t0vVar, t0vVar2, t0vVar3};
        b = t0vVarArr;
        c = new yra(t0vVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static t0v valueOf(String str) {
        return (t0v) Enum.valueOf(t0v.class, str);
    }

    public static t0v[] values() {
        return (t0v[]) b.clone();
    }
}
