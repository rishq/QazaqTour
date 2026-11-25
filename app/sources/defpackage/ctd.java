package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ctd implements bsd {
    public final jsd b;
    public final dgn c;
    public final n030 d;
    public final anc e;
    public final gwo f;
    public final tfj g;
    public final e6x h;
    public final g1s i;
    public final e6x j;
    public final g1s k;
    public final e6x l;
    public List m;
    public final e6x n;
    public boolean o;

    public ctd(jsd jsdVar, dgn dgnVar, n030 n030Var, anc ancVar, gwo gwoVar, tfj tfjVar) {
        jsdVar.getClass();
        gwoVar.getClass();
        tfjVar.getClass();
        this.b = jsdVar;
        this.c = dgnVar;
        this.d = n030Var;
        this.e = ancVar;
        this.f = gwoVar;
        this.g = tfjVar;
        e6x e6xVarO = al6.O(vtd.a);
        this.h = e6xVarO;
        this.i = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(Boolean.FALSE);
        this.j = e6xVarO2;
        this.k = oo3.s(e6xVarO2);
        this.l = al6.O(new wsd(0, false));
        this.m = y9a.b;
        this.n = al6.O(jaa.b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, yk6 yk6Var) {
        xsd xsdVar;
        e6x e6xVar;
        Object value;
        if (yk6Var instanceof xsd) {
            xsdVar = (xsd) yk6Var;
            int i = xsdVar.j;
            if ((i & Level.ALL_INT) != 0) {
                xsdVar.j = i - Level.ALL_INT;
            } else {
                xsdVar = new xsd(this, yk6Var);
            }
        } else {
            xsdVar = new xsd(this, yk6Var);
        }
        Object obj = xsdVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xsdVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            do {
                e6xVar = this.n;
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, nuv.g(new a9v(str), (Set) value)));
            xsdVar.j = 1;
            if (this.b.a(str, xsdVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            Object obj2 = ((gct) obj).b;
        }
        return Unit.a;
    }

    @Override // defpackage.bsd
    public final Object r4(asd asdVar, Continuation continuation) {
        Object value;
        Object value2;
        if (asdVar instanceof htd) {
            htd htdVar = (htd) asdVar;
            boolean zEquals = htdVar.equals(gtd.a);
            e6x e6xVar = this.l;
            if (zEquals) {
                do {
                    value2 = e6xVar.getValue();
                } while (!e6xVar.k(value2, new wsd(((wsd) value2).a + 1, false)));
            } else if (htdVar.equals(ftd.a)) {
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, new wsd(((wsd) value).a + 1, true)));
            } else {
                if (!htdVar.equals(dtd.a)) {
                    if (htdVar instanceof etd) {
                        Object objA = a(((etd) asdVar).a, (yk6) continuation);
                        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
                    }
                    k530.a();
                    return null;
                }
                this.j.m(null, Boolean.FALSE);
            }
        }
        return Unit.a;
    }
}
