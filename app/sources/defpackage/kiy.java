package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kiy {
    public static final kiy Primary;
    public static final kiy Secondary;
    public static final /* synthetic */ kiy[] b;
    public static final /* synthetic */ yra c;

    static {
        kiy kiyVar = new kiy("Primary", 0);
        Primary = kiyVar;
        kiy kiyVar2 = new kiy("Secondary", 1);
        Secondary = kiyVar2;
        kiy[] kiyVarArr = {kiyVar, kiyVar2};
        b = kiyVarArr;
        c = new yra(kiyVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static kiy valueOf(String str) {
        return (kiy) Enum.valueOf(kiy.class, str);
    }

    public static kiy[] values() {
        return (kiy[]) b.clone();
    }
}
