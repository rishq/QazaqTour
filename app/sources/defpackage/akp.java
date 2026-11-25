package defpackage;

import java.text.DecimalFormat;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class akp {
    public static final DecimalFormat d;
    public final n030 a;
    public final tfj b;
    public final anc c;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setMinimumFractionDigits(1);
        decimalFormat.setMaximumFractionDigits(1);
        d = decimalFormat;
    }

    public akp(n030 n030Var, tfj tfjVar, ga6 ga6Var, anc ancVar) {
        tfjVar.getClass();
        this.a = n030Var;
        this.b = tfjVar;
        this.c = ancVar;
    }

    public static x8g b(wgp wgpVar) {
        int i = vjp.d[wgpVar.ordinal()];
        if (i == 1) {
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            return cx8.q;
        }
        if (i != 2) {
            k530.a();
            return null;
        }
        zfx.a.getClass();
        mx8 mx8Var2 = mx8.a;
        return fx8.C;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x02be -> B:85:0x02ca). Please report as a decompilation issue!!! */
    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public final java.io.Serializable a(defpackage.bgp r41, defpackage.d4y r42, defpackage.om9 r43, boolean r44, defpackage.mr4 r45, defpackage.yk6 r46) {
        /*
            Method dump skipped, instruction units count: 1538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.akp.a(bgp, d4y, om9, boolean, mr4, yk6):java.io.Serializable");
    }
}
