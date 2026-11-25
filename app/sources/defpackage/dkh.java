package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dkh {
    public static final dkh AT_LEAST_ONCE;
    public static final dkh AT_MOST_ONCE;
    public static final dkh EXACTLY_ONCE;
    public static final /* synthetic */ dkh[] b;

    static {
        dkh dkhVar = new dkh("AT_MOST_ONCE", 0);
        AT_MOST_ONCE = dkhVar;
        dkh dkhVar2 = new dkh("EXACTLY_ONCE", 1);
        EXACTLY_ONCE = dkhVar2;
        dkh dkhVar3 = new dkh("AT_LEAST_ONCE", 2);
        AT_LEAST_ONCE = dkhVar3;
        b = new dkh[]{dkhVar, dkhVar2, dkhVar3};
    }

    public static dkh valueOf(String str) {
        return (dkh) Enum.valueOf(dkh.class, str);
    }

    public static dkh[] values() {
        return (dkh[]) b.clone();
    }
}
