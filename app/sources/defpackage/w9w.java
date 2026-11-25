package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w9w {
    public static final w9w GRANTED;
    public static final w9w NOT_YET_PROMPTED;
    public static final w9w PERMANENTLY_DENIED;
    public static final w9w SHOW_RATIONALE;
    public static final /* synthetic */ w9w[] b;
    public static final /* synthetic */ yra c;

    static {
        w9w w9wVar = new w9w("GRANTED", 0);
        GRANTED = w9wVar;
        w9w w9wVar2 = new w9w("NOT_YET_PROMPTED", 1);
        NOT_YET_PROMPTED = w9wVar2;
        w9w w9wVar3 = new w9w("SHOW_RATIONALE", 2);
        SHOW_RATIONALE = w9wVar3;
        w9w w9wVar4 = new w9w("PERMANENTLY_DENIED", 3);
        PERMANENTLY_DENIED = w9wVar4;
        w9w[] w9wVarArr = {w9wVar, w9wVar2, w9wVar3, w9wVar4};
        b = w9wVarArr;
        c = new yra(w9wVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static w9w valueOf(String str) {
        return (w9w) Enum.valueOf(w9w.class, str);
    }

    public static w9w[] values() {
        return (w9w[]) b.clone();
    }
}
