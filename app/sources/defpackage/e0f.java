package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e0f extends ContextWrapper {
    public static final mie i = new mie();
    public final lwh a;
    public final yna b;
    public final sx5 c;
    public final List d;
    public final j52 e;
    public final zna f;
    public final n030 g;
    public q7t h;

    public e0f(Context context, lwh lwhVar, rc2 rc2Var, sx5 sx5Var, ga6 ga6Var, j52 j52Var, List list, zna znaVar, n030 n030Var) {
        super(context.getApplicationContext());
        this.a = lwhVar;
        this.c = sx5Var;
        this.d = list;
        this.e = j52Var;
        this.f = znaVar;
        this.g = n030Var;
        this.b = new yna(rc2Var, (byte) 1);
    }

    public final bqs a() {
        return (bqs) this.b.get();
    }
}
