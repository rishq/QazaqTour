package defpackage;

import java.text.DecimalFormat;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d1a {
    public static final DecimalFormat d;
    public final n030 a;
    public final tyk b;
    public final io6 c;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setMinimumFractionDigits(1);
        decimalFormat.setMaximumFractionDigits(1);
        d = decimalFormat;
    }

    public d1a(n030 n030Var, tyk tykVar, io6 io6Var) {
        tykVar.getClass();
        io6Var.getClass();
        this.a = n030Var;
        this.b = tykVar;
        this.c = io6Var;
    }
}
