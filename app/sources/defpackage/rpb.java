package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rpb {
    public static final rpb Failure;
    public static final rpb Unreachable;
    public static final /* synthetic */ rpb[] b;
    public static final /* synthetic */ yra c;

    static {
        rpb rpbVar = new rpb("Failure", 0);
        Failure = rpbVar;
        rpb rpbVar2 = new rpb("Unreachable", 1);
        Unreachable = rpbVar2;
        rpb[] rpbVarArr = {rpbVar, rpbVar2};
        b = rpbVarArr;
        c = new yra(rpbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rpb valueOf(String str) {
        return (rpb) Enum.valueOf(rpb.class, str);
    }

    public static rpb[] values() {
        return (rpb[]) b.clone();
    }
}
