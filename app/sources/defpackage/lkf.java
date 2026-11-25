package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lkf extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ukf j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lkf(ukf ukfVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ukfVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ukf ukfVar = this.j;
        switch (b) {
            case 0:
                lkf lkfVar = new lkf(ukfVar, continuation, (byte) 0);
                lkfVar.i = obj;
                return lkfVar;
            default:
                lkf lkfVar2 = new lkf(ukfVar, continuation, (byte) 1);
                lkfVar2.i = obj;
                return lkfVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((lkf) create((mkf) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((lkf) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b5  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        String strB;
        int i;
        bf5 bf5Var;
        boolean z;
        Object value;
        Object objA;
        byte b = this.h;
        ukf ukfVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                mkf mkfVar = (mkf) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                t60 t60Var = mkfVar.a;
                Map map = mkfVar.c;
                e6x e6xVar = ukfVar.o;
                e6x e6xVar2 = ukfVar.s;
                Boolean boolValueOf = Boolean.valueOf(mkfVar.d && t60Var.k.a >= 5);
                e6xVar2.getClass();
                e6xVar2.m(null, boolValueOf);
                if (!mkfVar.b || !StringsKt.T(t60Var.c.c)) {
                    m80 m80Var = t60Var.l;
                    long j = t60Var.f.b;
                    double d = m80Var.a.e;
                    int i2 = t60Var.k.a;
                    s60 s60Var = t60Var.c;
                    String str = s60Var.c;
                    String str2 = s60Var.d;
                    if (str2.length() <= 0) {
                        str2 = null;
                    }
                    if (str2 == null) {
                        str2 = str;
                    }
                    k60 k60Var = t60Var.b;
                    if (k60Var == null || (strB = k60Var.e) == null) {
                        strB = ukfVar.k.b(t60Var.g.a);
                        if (strB == null) {
                            strB = "";
                        }
                    } else {
                        if (strB.length() == 0) {
                            strB = null;
                        }
                        if (strB == null) {
                            strB = ukfVar.k.b(t60Var.g.a);
                            if (strB == null) {
                                strB = "";
                            }
                        }
                    }
                    h80 h80Var = t60Var.l.a.c;
                    if (h80Var != null) {
                        if (h80Var instanceof d80) {
                            i = R.string.easy;
                        } else if (h80Var instanceof f80) {
                            i = R.string.moderate;
                        } else if (h80Var instanceof e80) {
                            i = R.string.hard;
                        } else if (h80Var instanceof g80) {
                            i = R.string.trail_difficulty_strenuous;
                        }
                        wqo wqoVar = new wqo(str2, strB, new bpy(i), d, i2);
                        e6xVar.getClass();
                        e6xVar.m(null, wqoVar);
                        e6x e6xVar3 = ukfVar.l;
                        ukfVar.j.getClass();
                        nf5 nf5VarC = hw5.c(map, j);
                        if (nf5VarC.equals(kf5.a)) {
                            bf5Var = af5.a;
                        } else if (nf5VarC.equals(jf5.a)) {
                            bf5Var = ye5.a;
                        } else {
                            if (!nf5VarC.equals(mf5.a)) {
                                k530.a();
                                return null;
                            }
                            bf5Var = ze5.a;
                        }
                        bf5 bf5Var2 = bf5Var;
                        Iterable iterable = (List) map.get(new v30(j));
                        if (iterable == null) {
                            iterable = y9a.b;
                        }
                        Iterable iterable2 = iterable;
                        if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                            z = false;
                        } else {
                            Iterator it = iterable2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    long j2 = ((l220) it.next()).a;
                                    if (!l220.b(j2, 1001L) && !l220.b(j2, 1003L)) {
                                        z = true;
                                    }
                                } else {
                                    z = false;
                                }
                            }
                        }
                        bb9 bb9Var = mkfVar.e;
                        boolean z2 = mkfVar.d;
                        cxz cxzVar = new cxz(bf5Var2, z2, z, bb9Var, z2 && mkfVar.f, 24);
                        e6xVar3.getClass();
                        e6xVar3.m(null, cxzVar);
                    }
                    k530.a();
                    return null;
                }
                e6xVar.getClass();
                e6xVar.m(null, vqo.a);
                return Unit.a;
            default:
                String str3 = (String) obj2;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar4 = ukfVar.q;
                do {
                    value = e6xVar4.getValue();
                    objA = (t2v) value;
                    s2v s2vVar = objA instanceof s2v ? (s2v) objA : null;
                    if (s2vVar != null) {
                        objA = s2v.a(s2vVar, str3, 0, 5);
                    }
                } while (!e6xVar4.k(value, objA));
                return Unit.a;
        }
    }
}
