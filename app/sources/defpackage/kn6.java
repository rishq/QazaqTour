package defpackage;

import android.graphics.Bitmap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kn6 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public Object k;
    public Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kn6(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = obj4;
        this.n = obj5;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        Object obj3 = this.m;
        switch (b) {
            case 0:
                return new kn6((x5i) this.j, (uhl) this.k, (jmy) this.l, (lly) obj3, (yeg) obj2, continuation, (byte) 0);
            case 1:
                return new kn6((rjl) obj3, (v13) obj2, continuation);
            case 2:
                return new kn6((rcg) this.j, (u1s) this.k, (dhw) this.l, (lxa) obj3, (Bitmap) obj2, continuation, (byte) 2);
            case 3:
                kn6 kn6Var = new kn6((m6s) this.l, (l6s) obj3, (lal) obj2, continuation);
                kn6Var.k = obj;
                return kn6Var;
            case 4:
                return new kn6((sxx) this.j, (LinkedHashMap) this.k, (g8t) this.l, (j39) obj3, (Function2) obj2, continuation, (byte) 4);
            default:
                kn6 kn6Var2 = new kn6((wsq) this.k, (bly) this.l, (kbx) obj3, (a4r) obj2, continuation);
                kn6Var2.j = obj;
                return kn6Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((kn6) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0200 A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:97:0x01f0, B:99:0x01f4, B:102:0x01fa, B:104:0x0200, B:105:0x0205), top: B:178:0x01f0 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x021e  */
    /* JADX WARN: Code duplicated, block: B:172:0x01aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x015b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x01f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0225 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0169 A[Catch: all -> 0x017c, LOOP:3: B:62:0x0167->B:63:0x0169, LOOP_END, TryCatch #8 {all -> 0x017c, blocks: (B:57:0x0154, B:58:0x015a, B:60:0x015f, B:61:0x0160, B:63:0x0169, B:67:0x017e, B:93:0x01e4, B:94:0x01e5, B:59:0x015b), top: B:186:0x0154, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x019c  */
    /* JADX WARN: Code duplicated, block: B:70:0x019e  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ae A[Catch: all -> 0x01b1, TryCatch #1 {all -> 0x01b1, blocks: (B:73:0x01aa, B:75:0x01ae, B:78:0x01b4, B:80:0x01ba, B:81:0x01bf), top: B:172:0x01aa }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ba A[Catch: all -> 0x01b1, TryCatch #1 {all -> 0x01b1, blocks: (B:73:0x01aa, B:75:0x01ae, B:78:0x01b4, B:80:0x01ba, B:81:0x01bf), top: B:172:0x01aa }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f4 A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:97:0x01f0, B:99:0x01f4, B:102:0x01fa, B:104:0x0200, B:105:0x0205), top: B:178:0x01f0 }] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        rjl rjlVar;
        oil oilVar;
        v13 v13Var;
        e6x e6xVar;
        c3q c3qVar;
        c3q c3qVarF;
        m7h m7hVar;
        Throwable th;
        o6s o6sVar;
        m6s m6sVar;
        List listH;
        int size;
        gmq gmqVar;
        m6s m6sVar2;
        ug5 ug5Var;
        e6x e6xVar2;
        c3q c3qVar2;
        c3q c3qVarK;
        m6s m6sVar3;
        ug5 ug5Var2;
        e6x e6xVar3;
        c3q c3qVar3;
        c3q c3qVarK2;
        switch (this.h) {
            case 0:
                x5i x5iVar = (x5i) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                try {
                    if (!z) {
                        hzg.W(obj);
                        cgu cguVarN0 = ut3.N0(new k9((uhl) this.k, (byte) 22));
                        jn6 jn6Var = new jn6(x5iVar, (jmy) this.l, (lly) this.m, (yeg) this.n, (byte) 0);
                        this.i = true;
                        if (cguVarN0.collect(jn6Var, this) == vo6Var) {
                            return vo6Var;
                        }
                    } else {
                        if (!z) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    cn3.J(x5iVar);
                    return Unit.a;
                } catch (Throwable th2) {
                    cn3.J(x5iVar);
                    throw th2;
                }
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    rjlVar = (rjl) this.m;
                    oil oilVar2 = rjlVar.d;
                    v13 v13Var2 = (v13) this.n;
                    this.j = oilVar2;
                    this.k = rjlVar;
                    this.l = v13Var2;
                    this.i = true;
                    if (oilVar2.a(this) == vo6Var2) {
                        return vo6Var2;
                    }
                    oilVar = oilVar2;
                    v13Var = v13Var2;
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    v13Var = (v13) this.l;
                    rjlVar = (rjl) this.k;
                    oilVar = (oil) this.j;
                    hzg.W(obj);
                }
                try {
                    s63 s63VarG6 = rjlVar.G6(v13Var, (s63) rjlVar.E6().getValue());
                    e6x e6xVar4 = (e6x) ((vhl) rjlVar.e.getValue());
                    e6xVar4.getClass();
                    e6xVar4.m(null, s63VarG6);
                    rjlVar.F6(v13Var);
                    Unit unit = Unit.a;
                    return Unit.a;
                } finally {
                    oilVar.c(null);
                }
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (z3) {
                    if (z3) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                rcg rcgVar = (rcg) this.j;
                x1s x1sVar = new x1s(rcgVar, ((u1s) this.k).l, 0, rcgVar, (dhw) this.l, (lxa) this.m, ((Bitmap) this.n) != null);
                this.i = true;
                Object objB = x1sVar.b(rcgVar, this);
                return objB == vo6Var3 ? vo6Var3 : objB;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                Continuation continuation = null;
                if (z4) {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    o6sVar = (o6s) this.j;
                    m7hVar = (m7h) this.k;
                    try {
                        hzg.W(obj);
                        o6sVar.d();
                        m6sVar3 = (m6s) this.l;
                        synchronized (m6sVar3.c) {
                            try {
                                if (m6sVar3.d == m7hVar) {
                                    m6sVar3.d = null;
                                }
                                if (m6sVar3.C() != null) {
                                    wk5.a("called outside of runRecomposeAndApplyChanges");
                                }
                                Unit unit2 = Unit.a;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        e6x e6xVar5 = m6s.z;
                        ug5Var2 = ((m6s) this.l).y;
                        do {
                            e6xVar3 = m6s.z;
                            c3qVar3 = (c3q) e6xVar3.getValue();
                            c3qVarK2 = c3qVar3.k(ug5Var2);
                            if (c3qVar3 != c3qVarK2) {
                            }
                            return Unit.a;
                        } while (!e6xVar3.k(c3qVar3, c3qVarK2));
                        return Unit.a;
                    } catch (Throwable th4) {
                        th = th4;
                        o6sVar.d();
                        m6sVar2 = (m6s) this.l;
                        synchronized (m6sVar2.c) {
                            try {
                                if (m6sVar2.d == m7hVar) {
                                    m6sVar2.d = null;
                                }
                                if (m6sVar2.C() != null) {
                                    wk5.a("called outside of runRecomposeAndApplyChanges");
                                }
                                Unit unit3 = Unit.a;
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                        e6x e6xVar6 = m6s.z;
                        ug5Var = ((m6s) this.l).y;
                        do {
                            e6xVar2 = m6s.z;
                            c3qVar2 = (c3q) e6xVar2.getValue();
                            c3qVarK = c3qVar2.k(ug5Var);
                            if (c3qVar2 != c3qVarK) {
                                throw th;
                            }
                        } while (!e6xVar2.k(c3qVar2, c3qVarK));
                        throw th;
                    }
                }
                hzg.W(obj);
                m7h m7hVarU = cn3.U(((to6) this.k).getCoroutineContext());
                m6s m6sVar4 = (m6s) this.l;
                e6x e6xVar7 = m6s.z;
                synchronized (m6sVar4.c) {
                    try {
                        Throwable th6 = m6sVar4.e;
                        if (th6 != null) {
                            throw th6;
                        }
                        if (((j6s) m6sVar4.u.getValue()).compareTo(j6s.ShuttingDown) <= 0) {
                            throw new IllegalStateException("Recomposer shut down");
                        }
                        if (m6sVar4.d != null) {
                            throw new IllegalStateException("Recomposer already running");
                        }
                        m6sVar4.d = m7hVarU;
                        if (m6sVar4.C() != null) {
                            wk5.a("called outside of runRecomposeAndApplyChanges");
                        }
                        Unit unit4 = Unit.a;
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
                zi5 zi5Var = new zi5(this.l, (byte) 3);
                cqw.b(cqw.a);
                synchronized (cqw.c) {
                    cqw.h = CollectionsKt.t0(cqw.h, zi5Var);
                }
                o6s o6sVar2 = new o6s(zi5Var, (byte) 6);
                ug5 ug5Var3 = ((m6s) this.l).y;
                try {
                    do {
                        e6xVar = m6s.z;
                        c3qVar = (c3q) e6xVar.getValue();
                        c3qVarF = c3qVar.f(ug5Var3);
                        if (c3qVar != c3qVarF) {
                        }
                        m6sVar = (m6s) this.l;
                        synchronized (m6sVar.c) {
                            listH = m6sVar.H();
                        }
                        size = listH.size();
                        for (int i = 0; i < size; i++) {
                            ((cm5) listH.get(i)).g.u();
                        }
                        gmqVar = new gmq(this.m, false, this.n, continuation, (byte) 11);
                        this.k = m7hVarU;
                        this.j = o6sVar2;
                        this.i = true;
                        if (al6.a0(gmqVar, this) == vo6Var4) {
                            return vo6Var4;
                        }
                        m7hVar = m7hVarU;
                        o6sVar = o6sVar2;
                        o6sVar.d();
                        m6sVar3 = (m6s) this.l;
                        synchronized (m6sVar3.c) {
                            if (m6sVar3.d == m7hVar) {
                                m6sVar3.d = null;
                            }
                            if (m6sVar3.C() != null) {
                                wk5.a("called outside of runRecomposeAndApplyChanges");
                            }
                            Unit unit5 = Unit.a;
                            e6x e6xVar8 = m6s.z;
                            ug5Var2 = ((m6s) this.l).y;
                            do {
                                e6xVar3 = m6s.z;
                                c3qVar3 = (c3q) e6xVar3.getValue();
                                c3qVarK2 = c3qVar3.k(ug5Var2);
                                if (c3qVar3 != c3qVarK2) {
                                }
                                return Unit.a;
                            } while (!e6xVar3.k(c3qVar3, c3qVarK2));
                            return Unit.a;
                        }
                    } while (!e6xVar.k(c3qVar, c3qVarF));
                    m6sVar = (m6s) this.l;
                    synchronized (m6sVar.c) {
                        listH = m6sVar.H();
                        size = listH.size();
                        while (i < size) {
                            ((cm5) listH.get(i)).g.u();
                        }
                        gmqVar = new gmq(this.m, false, this.n, continuation, (byte) 11);
                        this.k = m7hVarU;
                        this.j = o6sVar2;
                        this.i = true;
                        if (al6.a0(gmqVar, this) == vo6Var4) {
                            return vo6Var4;
                        }
                        m7hVar = m7hVarU;
                        o6sVar = o6sVar2;
                        o6sVar.d();
                        m6sVar3 = (m6s) this.l;
                        synchronized (m6sVar3.c) {
                            if (m6sVar3.d == m7hVar) {
                                m6sVar3.d = null;
                            }
                            if (m6sVar3.C() != null) {
                                wk5.a("called outside of runRecomposeAndApplyChanges");
                            }
                            Unit unit6 = Unit.a;
                            e6x e6xVar9 = m6s.z;
                            ug5Var2 = ((m6s) this.l).y;
                            do {
                                e6xVar3 = m6s.z;
                                c3qVar3 = (c3q) e6xVar3.getValue();
                                c3qVarK2 = c3qVar3.k(ug5Var2);
                                if (c3qVar3 != c3qVarK2) {
                                }
                                return Unit.a;
                            } while (!e6xVar3.k(c3qVar3, c3qVarK2));
                            return Unit.a;
                        }
                    }
                } catch (Throwable th8) {
                    m7hVar = m7hVarU;
                    th = th8;
                    o6sVar = o6sVar2;
                    o6sVar.d();
                    m6sVar2 = (m6s) this.l;
                    synchronized (m6sVar2.c) {
                        if (m6sVar2.d == m7hVar) {
                            m6sVar2.d = null;
                        }
                        if (m6sVar2.C() != null) {
                            wk5.a("called outside of runRecomposeAndApplyChanges");
                        }
                        Unit unit7 = Unit.a;
                        e6x e6xVar10 = m6s.z;
                        ug5Var = ((m6s) this.l).y;
                        do {
                            e6xVar2 = m6s.z;
                            c3qVar2 = (c3q) e6xVar2.getValue();
                            c3qVarK = c3qVar2.k(ug5Var);
                            if (c3qVar2 != c3qVarK) {
                                throw th;
                            }
                        } while (!e6xVar2.k(c3qVar2, c3qVarK));
                        throw th;
                    }
                }
            case 4:
                j39 j39Var = (j39) this.m;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.k;
                sxx sxxVar = (sxx) this.j;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    Map map = (Map) ((nqw) sxxVar.i).getValue();
                    ((nqw) sxxVar.i).setValue(linkedHashMap);
                    ((nqw) sxxVar.o).setValue((g8t) this.l);
                    ((nqw) sxxVar.m).setValue(new zmu((byte) 24, linkedHashMap, (Function2) this.n, j39Var));
                    sxxVar.n.h(j39Var.x0(125.0f));
                    this.i = true;
                    if (sxxVar.b(map, linkedHashMap, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    to6 to6Var = (to6) this.j;
                    wsq wsqVar = (wsq) this.k;
                    mdy mdyVar = new mdy(to6Var, (bly) this.l, (kbx) this.m, (a4r) this.n, null);
                    this.i = true;
                    if (bb20.j(wsqVar, mdyVar, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn6(wsq wsqVar, bly blyVar, kbx kbxVar, a4r a4rVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 5;
        this.k = wsqVar;
        this.l = blyVar;
        this.m = kbxVar;
        this.n = a4rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn6(m6s m6sVar, l6s l6sVar, lal lalVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 3;
        this.l = m6sVar;
        this.m = l6sVar;
        this.n = lalVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn6(rjl rjlVar, v13 v13Var, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 1;
        this.m = rjlVar;
        this.n = v13Var;
    }
}
