package defpackage;

import java.util.Iterator;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kwl implements hhm, uo6 {
    public final mfm b;
    public final mum c;
    public final kvf d;
    public final v4m e;
    public final ntd f;
    public final tq1 g;
    public final lng h;
    public final mq50 i;
    public final io6 j;
    public final e6x k;
    public final e6x l;
    public final g1s m;
    public final e6x n;
    public final g1s o;
    public final e6x p;

    public kwl(mfm mfmVar, mum mumVar, kvf kvfVar, v4m v4mVar, ntd ntdVar, tq1 tq1Var, lng lngVar, mq50 mq50Var, io6 io6Var) {
        io6Var.getClass();
        this.b = mfmVar;
        this.c = mumVar;
        this.d = kvfVar;
        this.e = v4mVar;
        this.f = ntdVar;
        this.g = tq1Var;
        this.h = lngVar;
        this.i = mq50Var;
        this.j = io6Var;
        Boolean bool = Boolean.FALSE;
        this.k = al6.O(bool);
        e6x e6xVarO = al6.O(new lwl(false, isg.I(new awl[0])));
        this.l = e6xVarO;
        this.m = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(bool);
        this.n = e6xVarO2;
        this.o = oo3.s(e6xVarO2);
        this.p = al6.O(bool);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        fhmVar.getClass();
        boolean zEquals = fhmVar.equals(ewl.b);
        e6x e6xVar = this.k;
        if (zEquals) {
            e6xVar.m(null, Boolean.TRUE);
            return;
        }
        if (fhmVar.equals(dwl.b)) {
            e6xVar.m(null, Boolean.FALSE);
            return;
        }
        if (fhmVar.equals(fwl.b)) {
            Set set = ((lwl) this.m.b.getValue()).b.b;
            if (set.isEmpty()) {
                return;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (((awl) it.next()).d() == uhs.AutoPause) {
                    v4m v4mVar = this.e;
                    v0s v0sVar = v4mVar.c;
                    dgh[] dghVarArr = v4m.d;
                    if (((Number) v0sVar.getValue(v4mVar, dghVarArr[1])).intValue() < 10) {
                        v0sVar.setValue(v4mVar, dghVarArr[1], Integer.valueOf(((Number) v0sVar.getValue(v4mVar, dghVarArr[1])).intValue() + 1));
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        ln1.f0(mr4Var, this.j, null, new wdj((Object) this, (Continuation) null, (byte) 12), 2);
    }
}
