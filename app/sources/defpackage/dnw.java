package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dnw {
    public static final dnw AddFirstHandle;
    public static final dnw AddFromExistingHandle;
    public static final /* synthetic */ dnw[] b;
    public static final /* synthetic */ yra c;

    static {
        dnw dnwVar = new dnw("AddFirstHandle", 0);
        AddFirstHandle = dnwVar;
        dnw dnwVar2 = new dnw("AddFromExistingHandle", 1);
        AddFromExistingHandle = dnwVar2;
        dnw[] dnwVarArr = {dnwVar, dnwVar2};
        b = dnwVarArr;
        c = new yra(dnwVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static dnw valueOf(String str) {
        return (dnw) Enum.valueOf(dnw.class, str);
    }

    public static dnw[] values() {
        return (dnw[]) b.clone();
    }
}
