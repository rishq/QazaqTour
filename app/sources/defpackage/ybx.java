package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ybx {
    public static final ybx Future;
    public static final ybx Past;
    public static final ybx Present;
    public static final /* synthetic */ ybx[] b;
    public static final /* synthetic */ yra c;

    static {
        ybx ybxVar = new ybx("Past", 0);
        Past = ybxVar;
        ybx ybxVar2 = new ybx("Present", 1);
        Present = ybxVar2;
        ybx ybxVar3 = new ybx("Future", 2);
        Future = ybxVar3;
        ybx[] ybxVarArr = {ybxVar, ybxVar2, ybxVar3};
        b = ybxVarArr;
        c = new yra(ybxVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ybx valueOf(String str) {
        return (ybx) Enum.valueOf(ybx.class, str);
    }

    public static ybx[] values() {
        return (ybx[]) b.clone();
    }
}
