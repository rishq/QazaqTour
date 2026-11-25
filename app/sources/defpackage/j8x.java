package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j8x {
    public static final j8x Mid;
    public static final j8x Strong;
    public static final j8x Weak;
    public static final /* synthetic */ j8x[] b;
    public static final /* synthetic */ yra c;

    static {
        j8x j8xVar = new j8x("Strong", 0);
        Strong = j8xVar;
        j8x j8xVar2 = new j8x("Mid", 1);
        Mid = j8xVar2;
        j8x j8xVar3 = new j8x("Weak", 2);
        Weak = j8xVar3;
        j8x[] j8xVarArr = {j8xVar, j8xVar2, j8xVar3};
        b = j8xVarArr;
        c = new yra(j8xVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static j8x valueOf(String str) {
        return (j8x) Enum.valueOf(j8x.class, str);
    }

    public static j8x[] values() {
        return (j8x[]) b.clone();
    }
}
