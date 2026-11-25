package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lgb implements bib, uo6 {
    public final izb b;
    public final xme c;
    public final ofy d;
    public final e6x e;
    public final g1s f;
    public final e6x g;
    public final e6x h;
    public final e6x i;
    public final e6x j;
    public final e6x k;

    public lgb(izb izbVar, xme xmeVar, ofy ofyVar) {
        izbVar.getClass();
        ofyVar.getClass();
        this.b = izbVar;
        this.c = xmeVar;
        this.d = ofyVar;
        e6x e6xVarO = al6.O(yfb.a);
        this.e = e6xVarO;
        this.f = oo3.s(e6xVarO);
        this.g = al6.O(jgb.d);
        this.h = al6.O(zkb.c);
        this.i = al6.O(isg.H(new nuq[0]));
        this.j = al6.O(Boolean.FALSE);
        this.k = al6.O(null);
    }

    public static void a(e6x e6xVar, Function1 function1) {
        Object value;
        List list;
        List list2;
        List list3;
        do {
            value = e6xVar.getValue();
            jgb jgbVar = (jgb) value;
            list = (List) function1.invoke(jgbVar.a);
            list2 = jgbVar.b;
            list3 = jgbVar.c;
            list.getClass();
            list2.getClass();
            list3.getClass();
        } while (!e6xVar.k(value, new jgb(list, list2, list3)));
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        Continuation continuation = null;
        ln1.f0(mr4Var, null, null, new kgb(this, continuation, (byte) 0), 3);
        ln1.f0(mr4Var, null, null, new kgb(this, continuation, (byte) 1), 3);
        ln1.f0(mr4Var, null, null, new kgb(this, continuation, (byte) 2), 3);
        ln1.f0(mr4Var, null, null, new kgb(this, continuation, (byte) 3), 3);
        ln1.f0(mr4Var, null, null, new kgb(this, continuation, (byte) 4), 3);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.bib
    public final void k3(final aib aibVar) {
        Object value;
        bgb bgbVarA;
        Object value2;
        bgb bgbVarA2;
        nuq nuqVar;
        y60 y60Var;
        if (aibVar instanceof hgb) {
            hgb hgbVar = (hgb) aibVar;
            if (hgbVar instanceof opb) {
                return;
            }
            boolean z = hgbVar instanceof egb;
            e6x e6xVar = this.g;
            if (z) {
                final byte b = 0;
                a(e6xVar, new Function1() { // from class: igb
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        boolean z2;
                        kb00 kb00VarA;
                        byte b2 = b;
                        aib aibVar2 = aibVar;
                        List list = (List) obj;
                        switch (b2) {
                            case 0:
                                list.getClass();
                                wak wakVar = ((egb) aibVar2).a;
                                if ((wakVar instanceof nak) || (wakVar instanceof sak)) {
                                    return rzi.Y(list);
                                }
                                return wakVar instanceof tak ? rzi.a0(list, ((tak) wakVar).b) : list;
                            default:
                                list.getClass();
                                Set set = ((ggb) aibVar2).a;
                                set.getClass();
                                List<kb00> list2 = list;
                                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                                for (kb00 kb00Var : list2) {
                                    if (kb00Var != null) {
                                        if (kb00Var instanceof jb00) {
                                            jb00 jb00Var = (jb00) kb00Var;
                                            kb00VarA = jb00.a(jb00Var, false, set.contains(new v30(jb00Var.d)), 447);
                                        } else if (kb00Var instanceof ib00) {
                                            ib00 ib00Var = (ib00) kb00Var;
                                            List list3 = ib00Var.e;
                                            if ((list3 instanceof Collection) && list3.isEmpty()) {
                                                z2 = false;
                                            } else {
                                                Iterator it = list3.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        v30 v30Var = (v30) it.next();
                                                        long j = v30Var.a;
                                                        if (set.contains(v30Var)) {
                                                            z2 = true;
                                                        }
                                                    } else {
                                                        z2 = false;
                                                    }
                                                }
                                            }
                                            kb00VarA = ib00.a(ib00Var, false, z2, 223);
                                        }
                                        arrayList.add(kb00VarA);
                                    }
                                    k530.a();
                                    return null;
                                }
                                return arrayList;
                        }
                    }
                });
                return;
            }
            if (hgbVar instanceof ggb) {
                final byte b2 = 1;
                a(e6xVar, new Function1() { // from class: igb
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        boolean z2;
                        kb00 kb00VarA;
                        byte b3 = b2;
                        aib aibVar2 = aibVar;
                        List list = (List) obj;
                        switch (b3) {
                            case 0:
                                list.getClass();
                                wak wakVar = ((egb) aibVar2).a;
                                if ((wakVar instanceof nak) || (wakVar instanceof sak)) {
                                    return rzi.Y(list);
                                }
                                return wakVar instanceof tak ? rzi.a0(list, ((tak) wakVar).b) : list;
                            default:
                                list.getClass();
                                Set set = ((ggb) aibVar2).a;
                                set.getClass();
                                List<kb00> list2 = list;
                                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                                for (kb00 kb00Var : list2) {
                                    if (kb00Var != null) {
                                        if (kb00Var instanceof jb00) {
                                            jb00 jb00Var = (jb00) kb00Var;
                                            kb00VarA = jb00.a(jb00Var, false, set.contains(new v30(jb00Var.d)), 447);
                                        } else if (kb00Var instanceof ib00) {
                                            ib00 ib00Var = (ib00) kb00Var;
                                            List list3 = ib00Var.e;
                                            if ((list3 instanceof Collection) && list3.isEmpty()) {
                                                z2 = false;
                                            } else {
                                                Iterator it = list3.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        v30 v30Var = (v30) it.next();
                                                        long j = v30Var.a;
                                                        if (set.contains(v30Var)) {
                                                            z2 = true;
                                                        }
                                                    } else {
                                                        z2 = false;
                                                    }
                                                }
                                            }
                                            kb00VarA = ib00.a(ib00Var, false, z2, 223);
                                        }
                                        arrayList.add(kb00VarA);
                                    }
                                    k530.a();
                                    return null;
                                }
                                return arrayList;
                        }
                    }
                });
                return;
            }
            if (hgbVar instanceof fgb) {
                jgb jgbVar = jgb.d;
                fgb fgbVar = (fgb) aibVar;
                e6xVar.m(null, new jgb(fgbVar.a, fgbVar.b, fgbVar.c));
                return;
            }
            if (hgbVar instanceof jpb) {
                List list = ((jpb) aibVar).a;
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    yob yobVar = ((ty4) it.next()).a;
                    ysb ysbVar = yobVar.d;
                    if (ysbVar == null || (y60Var = ysbVar.c) == null) {
                        nuqVar = null;
                    } else {
                        long j = y60Var.b;
                        String str = yobVar.q;
                        if (str == null) {
                            nuqVar = null;
                        } else {
                            List listJ = iz4.j(fg9.LATITUDE, fg9.LONGITUDE);
                            Double dValueOf = Double.valueOf(100000.0d);
                            nuqVar = new nuq(j, l3j.D(str, new guq(listJ, iz4.j(dValueOf, dValueOf))));
                        }
                    }
                    if (nuqVar != null) {
                        arrayList.add(nuqVar);
                    }
                }
                this.i.m(null, isg.c0(arrayList));
                return;
            }
            boolean z2 = hgbVar instanceof htb;
            e6x e6xVar2 = this.j;
            if (z2) {
                e6xVar2.m(null, Boolean.TRUE);
                return;
            }
            boolean z3 = hgbVar instanceof itb;
            e6x e6xVar3 = this.k;
            e6x e6xVar4 = this.e;
            if (z3) {
                e6xVar2.m(null, Boolean.FALSE);
                do {
                    value2 = e6xVar4.getValue();
                    bgbVarA2 = (bgb) value2;
                    agb agbVarV = ta20.v(bgbVarA2);
                    if (agbVarV != null) {
                        bgbVarA2 = agb.a(agbVarV, null, (dj3) e6xVar3.getValue(), null, 5);
                    }
                } while (!e6xVar4.k(value2, bgbVarA2));
                return;
            }
            if (!(hgbVar instanceof dgb)) {
                k530.a();
                return;
            }
            dgb dgbVar = (dgb) aibVar;
            dj3 bounds = dgbVar.getBounds();
            e6xVar3.l(bounds instanceof bj3 ? (bj3) bounds : null);
            do {
                value = e6xVar4.getValue();
                bgbVarA = (bgb) value;
                agb agbVarV2 = ta20.v(bgbVarA);
                if (agbVarV2 != null) {
                    bgbVarA = agb.a(agbVarV2, null, dgbVar.getBounds(), null, 5);
                }
            } while (!e6xVar4.k(value, bgbVarA));
        }
    }
}
