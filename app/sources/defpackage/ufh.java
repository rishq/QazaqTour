package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ufh {
    public static final ufh CONTEXT;
    public static final ufh EXTENSION_RECEIVER;
    public static final ufh INSTANCE;
    public static final ufh VALUE;
    public static final /* synthetic */ ufh[] b;
    public static final /* synthetic */ yra c;

    static {
        ufh ufhVar = new ufh("INSTANCE", 0);
        INSTANCE = ufhVar;
        ufh ufhVar2 = new ufh("CONTEXT", 1);
        CONTEXT = ufhVar2;
        ufh ufhVar3 = new ufh("EXTENSION_RECEIVER", 2);
        EXTENSION_RECEIVER = ufhVar3;
        ufh ufhVar4 = new ufh("VALUE", 3);
        VALUE = ufhVar4;
        ufh[] ufhVarArr = {ufhVar, ufhVar2, ufhVar3, ufhVar4};
        b = ufhVarArr;
        c = new yra(ufhVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ufh valueOf(String str) {
        return (ufh) Enum.valueOf(ufh.class, str);
    }

    public static ufh[] values() {
        return (ufh[]) b.clone();
    }
}
