package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ekh {
    public static final ekh CALLS;
    public static final ekh RETURNS_CONSTANT;
    public static final ekh RETURNS_NOT_NULL;
    public static final ekh RETURNS_RESULT_OF;
    public static final /* synthetic */ ekh[] b;

    static {
        ekh ekhVar = new ekh("RETURNS_CONSTANT", 0);
        RETURNS_CONSTANT = ekhVar;
        ekh ekhVar2 = new ekh("CALLS", 1);
        CALLS = ekhVar2;
        ekh ekhVar3 = new ekh("RETURNS_NOT_NULL", 2);
        RETURNS_NOT_NULL = ekhVar3;
        ekh ekhVar4 = new ekh("RETURNS_RESULT_OF", 3);
        RETURNS_RESULT_OF = ekhVar4;
        b = new ekh[]{ekhVar, ekhVar2, ekhVar3, ekhVar4};
    }

    public static ekh valueOf(String str) {
        return (ekh) Enum.valueOf(ekh.class, str);
    }

    public static ekh[] values() {
        return (ekh[]) b.clone();
    }
}
