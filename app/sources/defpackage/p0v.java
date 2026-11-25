package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p0v {
    public static final p0v Programmatic;
    public static final p0v Touch;
    public static final /* synthetic */ p0v[] b;
    public static final /* synthetic */ yra c;

    static {
        p0v p0vVar = new p0v("Touch", 0);
        Touch = p0vVar;
        p0v p0vVar2 = new p0v("Programmatic", 1);
        Programmatic = p0vVar2;
        p0v[] p0vVarArr = {p0vVar, p0vVar2};
        b = p0vVarArr;
        c = new yra(p0vVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static p0v valueOf(String str) {
        return (p0v) Enum.valueOf(p0v.class, str);
    }

    public static p0v[] values() {
        return (p0v[]) b.clone();
    }
}
