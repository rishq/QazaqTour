package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class k1v {
    public static final k1v ENDED;
    public static final k1v ENDING;
    public static final k1v NOT_ENDED;
    public static final /* synthetic */ k1v[] b;

    static {
        k1v k1vVar = new k1v("NOT_ENDED", 0);
        NOT_ENDED = k1vVar;
        k1v k1vVar2 = new k1v("ENDING", 1);
        ENDING = k1vVar2;
        k1v k1vVar3 = new k1v("ENDED", 2);
        ENDED = k1vVar3;
        b = new k1v[]{k1vVar, k1vVar2, k1vVar3};
    }

    public static k1v valueOf(String str) {
        return (k1v) Enum.valueOf(k1v.class, str);
    }

    public static k1v[] values() {
        return (k1v[]) b.clone();
    }
}
