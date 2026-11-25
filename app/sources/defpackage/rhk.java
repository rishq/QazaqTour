package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rhk extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ o7l i;
    public final /* synthetic */ kj5 j;
    public final /* synthetic */ y3e k;
    public final /* synthetic */ y3e l;
    public final /* synthetic */ y3e m;
    public final /* synthetic */ y3e n;
    public final /* synthetic */ rek o;
    public final /* synthetic */ obk p;
    public final /* synthetic */ o5o q;
    public final /* synthetic */ s5o r;
    public final /* synthetic */ gh5 s;
    public final /* synthetic */ y3e t;
    public final /* synthetic */ int u;
    public final /* synthetic */ short v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rhk(o7l o7lVar, kj5 kj5Var, y3e y3eVar, y3e y3eVar2, y3e y3eVar3, y3e y3eVar4, rek rekVar, obk obkVar, o5o o5oVar, s5o s5oVar, gh5 gh5Var, y3e y3eVar5, int i, int i2, byte b) {
        super(2);
        this.h = b;
        this.i = o7lVar;
        this.j = kj5Var;
        this.k = y3eVar;
        this.l = y3eVar2;
        this.m = y3eVar3;
        this.n = y3eVar4;
        this.o = rekVar;
        this.p = obkVar;
        this.q = o5oVar;
        this.r = s5oVar;
        this.s = gh5Var;
        this.t = y3eVar5;
        this.u = i;
        this.v = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        int i = this.u;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                int i2 = i | 1;
                short s = this.v;
                mri.d(this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, (rk5) obj, i2, s);
                break;
            default:
                ((Number) obj2).intValue();
                short s2 = this.v;
                mri.d(this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, (rk5) obj, i | 1, s2);
                break;
        }
        return Unit.a;
    }
}
