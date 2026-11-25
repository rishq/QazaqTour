package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pbj {
    public static final obj Companion;
    public static final pbj HIGH_ACCURACY_DEFERRED;
    public static final pbj HIGH_ACCURACY_REALTIME;
    public static final pbj LOW_ACCURACY;
    public static final pbj OFF;
    public static final /* synthetic */ pbj[] b;
    public static final /* synthetic */ yra c;

    static {
        pbj pbjVar = new pbj("OFF", 0);
        OFF = pbjVar;
        pbj pbjVar2 = new pbj("LOW_ACCURACY", 1);
        LOW_ACCURACY = pbjVar2;
        pbj pbjVar3 = new pbj("HIGH_ACCURACY_DEFERRED", 2);
        HIGH_ACCURACY_DEFERRED = pbjVar3;
        pbj pbjVar4 = new pbj("HIGH_ACCURACY_REALTIME", 3);
        HIGH_ACCURACY_REALTIME = pbjVar4;
        pbj[] pbjVarArr = {pbjVar, pbjVar2, pbjVar3, pbjVar4};
        b = pbjVarArr;
        c = new yra(pbjVarArr);
        Companion = new obj();
    }

    public static wra getEntries() {
        return c;
    }

    public static pbj valueOf(String str) {
        return (pbj) Enum.valueOf(pbj.class, str);
    }

    public static pbj[] values() {
        return (pbj[]) b.clone();
    }
}
