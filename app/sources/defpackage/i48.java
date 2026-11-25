package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i48 extends ndg {
    public final eor b = jl9.a(bb20.j);
    public final ew6 c;
    public final eor d;
    public final ew6 e;
    public final eor f;
    public final eor g;

    public i48(Context context) {
        if (context == null) {
            k530.j("instance cannot be null");
            throw null;
        }
        ew6 ew6Var = new ew6(context, (byte) 3);
        this.c = ew6Var;
        byte b = 0;
        this.d = jl9.a(new n2l(ew6Var, new ew6(ew6Var, b), b));
        ew6 ew6Var2 = this.c;
        this.e = new ew6(ew6Var2, (byte) 2);
        byte b2 = 1;
        eor eorVarA = jl9.a(new n2l(this.e, jl9.a(new ew6(ew6Var2, b2)), b2));
        this.f = eorVarA;
        sya syaVar = new sya((byte) 2);
        ew6 ew6Var3 = this.c;
        cwu cwuVar = new cwu(ew6Var3, eorVarA, syaVar, b);
        eor eorVar = this.b;
        eor eorVar2 = this.d;
        this.g = jl9.a(new cwu(new lq8(eorVar, eorVar2, cwuVar, eorVarA, eorVarA), new ei10(ew6Var3, eorVar2, eorVarA, cwuVar, eorVar, eorVarA, eorVarA), new v830(eorVar, eorVarA, cwuVar, eorVarA), b2));
    }

    @Override // defpackage.ndg
    public final tfu b() {
        return (tfu) this.f.get();
    }

    public final br00 f() {
        return (br00) this.g.get();
    }
}
