package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class csp {
    public static final csp Applied;
    public static final csp ApplyPending;
    public static final csp Cancelled;
    public static final csp InitialPending;
    public static final csp Invalid;
    public static final csp RecomposePending;
    public static final csp Recomposing;
    public static final /* synthetic */ csp[] b;
    public static final /* synthetic */ yra c;

    static {
        csp cspVar = new csp("Invalid", 0);
        Invalid = cspVar;
        csp cspVar2 = new csp("Cancelled", 1);
        Cancelled = cspVar2;
        csp cspVar3 = new csp("InitialPending", 2);
        InitialPending = cspVar3;
        csp cspVar4 = new csp("RecomposePending", 3);
        RecomposePending = cspVar4;
        csp cspVar5 = new csp("Recomposing", 4);
        Recomposing = cspVar5;
        csp cspVar6 = new csp("ApplyPending", 5);
        ApplyPending = cspVar6;
        csp cspVar7 = new csp("Applied", 6);
        Applied = cspVar7;
        csp[] cspVarArr = {cspVar, cspVar2, cspVar3, cspVar4, cspVar5, cspVar6, cspVar7};
        b = cspVarArr;
        c = new yra(cspVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static csp valueOf(String str) {
        return (csp) Enum.valueOf(csp.class, str);
    }

    public static csp[] values() {
        return (csp[]) b.clone();
    }
}
