package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class smh {
    public static final smh BINARY;
    public static final smh RUNTIME;
    public static final smh SOURCE;
    public static final /* synthetic */ smh[] b;

    static {
        smh smhVar = new smh("RUNTIME", 0);
        RUNTIME = smhVar;
        smh smhVar2 = new smh("BINARY", 1);
        BINARY = smhVar2;
        smh smhVar3 = new smh("SOURCE", 2);
        SOURCE = smhVar3;
        b = new smh[]{smhVar, smhVar2, smhVar3};
    }

    public static smh valueOf(String str) {
        return (smh) Enum.valueOf(smh.class, str);
    }

    public static smh[] values() {
        return (smh[]) b.clone();
    }
}
