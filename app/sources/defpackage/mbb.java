package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.google.android.filament.Engine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mbb extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ float i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mbb(nbb nbbVar, String str, float f, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.j = nbbVar;
        this.k = str;
        this.i = f;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        float f = this.i;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new mbb((nbb) this.j, (String) obj2, f, continuation);
            case 1:
                mbb mbbVar = new mbb(obj2, f, continuation, (byte) 1);
                mbbVar.j = obj;
                return mbbVar;
            default:
                mbb mbbVar2 = new mbb(obj2, f, continuation, (byte) 2);
                mbbVar2.j = obj;
                return mbbVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((mbb) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((mbb) create((Map) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((mbb) create((xyu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x01d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:? A[LOOP:5: B:52:0x01aa->B:134:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0114  */
    /* JADX WARN: Code duplicated, block: B:40:0x013b  */
    /* JADX WARN: Code duplicated, block: B:41:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x014d  */
    /* JADX WARN: Code duplicated, block: B:43:0x015d  */
    /* JADX WARN: Code duplicated, block: B:47:0x017c A[LOOP:4: B:45:0x0176->B:47:0x017c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:57:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:59:0x020c  */
    /* JADX WARN: Code duplicated, block: B:60:0x020f  */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x01d6, please report this as an issue */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Map map;
        Set set;
        ofy ofyVar;
        Iterator it;
        Object next;
        xuf xufVar;
        Iterator it2;
        Object next2;
        xuf xufVar2;
        Float fValueOf;
        ubd ubdVarC;
        LinkedHashSet linkedHashSet;
        Iterator it3;
        zw1 zw1Var;
        Iterator it4;
        l4n l4nVar;
        l4n l4nVar2;
        l4n l4nVar3;
        byte b = this.h;
        float f = this.i;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                nbb nbbVar = (nbb) this.j;
                kw2 kw2VarD6 = nbbVar.D6((String) obj2);
                if (kw2VarD6 != null) {
                    if (kw2VarD6 instanceof cyr) {
                        Object objFirstOrNull = CollectionsKt.firstOrNull(kw2VarD6.d);
                        fyr fyrVar = objFirstOrNull instanceof fyr ? (fyr) objFirstOrNull : null;
                        if (fyrVar != null) {
                            wra entries = hyr.getEntries();
                            int i = (int) f;
                            hyr hyrVar = (hyr) ((i < 0 || i >= entries.size()) ? hyr.Any : entries.get(i));
                            hyrVar.getClass();
                            fyrVar.c = hyrVar;
                            nbbVar.n = ((cyr) kw2VarD6).a(nbbVar.n, fyrVar);
                            nbbVar.B6();
                            nbbVar.C6();
                        }
                    } else if (kw2VarD6 instanceof rj9) {
                        nbbVar.s = new Float(f);
                        if (!nbbVar.x) {
                            nbbVar.i.K(new lab(nbbVar.c));
                            nbbVar.x = true;
                        }
                        nbbVar.t.a(Unit.a);
                    }
                    break;
                }
                break;
            case 1:
                Map map2 = (Map) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Set setKeySet = map2.keySet();
                yuu yuuVar = (yuu) obj2;
                SnapshotStateList snapshotStateList = yuuVar.a;
                SnapshotStateList snapshotStateList2 = yuuVar.a;
                ofy ofyVar2 = yuuVar.f;
                yuf yufVar = yuuVar.g;
                ArrayList arrayList = new ArrayList();
                ListIterator listIterator = snapshotStateList.listIterator();
                while (true) {
                    uei ueiVar = (uei) listIterator;
                    if (!ueiVar.hasNext()) {
                        Set setQ0 = CollectionsKt.Q0(arrayList);
                        Iterator it5 = nuv.f(setKeySet, setQ0).iterator();
                        while (it5.hasNext()) {
                            gz1 gz1Var = (gz1) it5.next();
                            long j = gz1Var.a;
                            zw1 zw1Var2 = (zw1) map2.get(gz1Var);
                            if (zw1Var2 != null) {
                                ubd ubdVar = zw1Var2.c;
                                yufVar.getClass();
                                uz4 uz4Var = (uz4) yufVar.c;
                                map = map2;
                                set = setKeySet;
                                Iterator it6 = CollectionsKt.Q0(uz4Var.a(new tzr(ubdVar, new ubd(0.0f, 1.0f, 0.0f)))).iterator();
                                do {
                                    if (it6.hasNext()) {
                                        next = it6.next();
                                        l4nVar3 = ((xuf) next).c;
                                        l4nVar3.getClass();
                                    } else {
                                        next = null;
                                    }
                                    xufVar = (xuf) next;
                                    y.a("ArFinder-HitResultUseCaseImpl", "upAdjustment: " + xufVar);
                                    ofyVar = ofyVar2;
                                    it = it5;
                                    it2 = CollectionsKt.Q0(uz4Var.a(new tzr(ubdVar, new ubd(0.0f, -1.0f, 0.0f)))).iterator();
                                    do {
                                        if (it2.hasNext()) {
                                            next2 = it2.next();
                                            l4nVar2 = ((xuf) next2).c;
                                            l4nVar2.getClass();
                                        } else {
                                            next2 = null;
                                        }
                                        xufVar2 = (xuf) next2;
                                        y.a("ArFinder-HitResultUseCaseImpl", "downAdjustment: " + xufVar2);
                                        if (xufVar != null) {
                                            l4n l4nVar4 = xufVar.c;
                                            l4nVar4.getClass();
                                            fValueOf = Float.valueOf(l4nVar4.c().b);
                                        } else if (xufVar2 != null) {
                                            l4n l4nVar5 = xufVar2.c;
                                            l4nVar5.getClass();
                                            fValueOf = Float.valueOf(l4nVar5.c().b);
                                        } else {
                                            fValueOf = null;
                                        }
                                        ubdVarC = yuuVar.b.c();
                                        yufVar.getClass();
                                        List listC = a.c(ubdVar);
                                        linkedHashSet = new LinkedHashSet();
                                        for (it3 = listC.iterator(); it3.hasNext(); it3 = it3) {
                                            linkedHashSet.addAll(CollectionsKt.Q0(((uz4) yufVar.c).a(new tzr(ubdVarC, (ubd) it3.next()))));
                                        }
                                        if (linkedHashSet.isEmpty()) {
                                            tfj.i(ofyVar.a(), "ArFinder-SceneNodeManipulator", "Added FlagNode(" + gz1.b(j) + ") at " + ubdVar + ", yOffset=" + fValueOf, null, 12);
                                            Engine engine = yuuVar.d;
                                            cfz cfzVar = yuuVar.b;
                                            if (fValueOf == null) {
                                                zw1Var = zw1Var2;
                                            } else {
                                                zw1Var = new zw1(zw1Var2.a, zw1Var2.b, ubd.a(ubdVar, fValueOf.floatValue() + ubdVar.b, 5));
                                            }
                                            snapshotStateList2.add(new d6d(engine, cfzVar, this.i, j, zw1Var));
                                        } else {
                                            it4 = linkedHashSet.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    l4nVar = ((xuf) it4.next()).c;
                                                    l4nVar.getClass();
                                                    if (l4nVar instanceof rgy) {
                                                        tfj.i(ofyVar.a(), "ArFinder-SceneNodeManipulator", d6e.B("Flag ", gz1.b(j), " is occluded by terrain, hiding it."), null, 12);
                                                    }
                                                } else {
                                                    tfj.i(ofyVar.a(), "ArFinder-SceneNodeManipulator", "Added FlagNode(" + gz1.b(j) + ") at " + ubdVar + ", yOffset=" + fValueOf, null, 12);
                                                    Engine engine2 = yuuVar.d;
                                                    cfz cfzVar2 = yuuVar.b;
                                                    if (fValueOf == null) {
                                                        zw1Var = zw1Var2;
                                                    } else {
                                                        zw1Var = new zw1(zw1Var2.a, zw1Var2.b, ubd.a(ubdVar, fValueOf.floatValue() + ubdVar.b, 5));
                                                    }
                                                    snapshotStateList2.add(new d6d(engine2, cfzVar2, this.i, j, zw1Var));
                                                }
                                            }
                                        }
                                    } while (!(l4nVar2 instanceof rgy));
                                    xufVar2 = (xuf) next2;
                                    y.a("ArFinder-HitResultUseCaseImpl", "downAdjustment: " + xufVar2);
                                    if (xufVar != null) {
                                        l4n l4nVar6 = xufVar.c;
                                        l4nVar6.getClass();
                                        fValueOf = Float.valueOf(l4nVar6.c().b);
                                    } else if (xufVar2 != null) {
                                        l4n l4nVar7 = xufVar2.c;
                                        l4nVar7.getClass();
                                        fValueOf = Float.valueOf(l4nVar7.c().b);
                                    } else {
                                        fValueOf = null;
                                    }
                                    ubdVarC = yuuVar.b.c();
                                    yufVar.getClass();
                                    List listC2 = a.c(ubdVar);
                                    linkedHashSet = new LinkedHashSet();
                                    while (it3.hasNext()) {
                                        linkedHashSet.addAll(CollectionsKt.Q0(((uz4) yufVar.c).a(new tzr(ubdVarC, (ubd) it3.next()))));
                                    }
                                    if (linkedHashSet.isEmpty()) {
                                        tfj.i(ofyVar.a(), "ArFinder-SceneNodeManipulator", "Added FlagNode(" + gz1.b(j) + ") at " + ubdVar + ", yOffset=" + fValueOf, null, 12);
                                        Engine engine3 = yuuVar.d;
                                        cfz cfzVar3 = yuuVar.b;
                                        if (fValueOf == null) {
                                            zw1Var = zw1Var2;
                                        } else {
                                            zw1Var = new zw1(zw1Var2.a, zw1Var2.b, ubd.a(ubdVar, fValueOf.floatValue() + ubdVar.b, 5));
                                        }
                                        snapshotStateList2.add(new d6d(engine3, cfzVar3, this.i, j, zw1Var));
                                    } else {
                                        it4 = linkedHashSet.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                l4nVar = ((xuf) it4.next()).c;
                                                l4nVar.getClass();
                                                if (l4nVar instanceof rgy) {
                                                    tfj.i(ofyVar.a(), "ArFinder-SceneNodeManipulator", d6e.B("Flag ", gz1.b(j), " is occluded by terrain, hiding it."), null, 12);
                                                }
                                            } else {
                                                tfj.i(ofyVar.a(), "ArFinder-SceneNodeManipulator", "Added FlagNode(" + gz1.b(j) + ") at " + ubdVar + ", yOffset=" + fValueOf, null, 12);
                                                Engine engine4 = yuuVar.d;
                                                cfz cfzVar4 = yuuVar.b;
                                                if (fValueOf == null) {
                                                    zw1Var = zw1Var2;
                                                } else {
                                                    zw1Var = new zw1(zw1Var2.a, zw1Var2.b, ubd.a(ubdVar, fValueOf.floatValue() + ubdVar.b, 5));
                                                }
                                                snapshotStateList2.add(new d6d(engine4, cfzVar4, this.i, j, zw1Var));
                                            }
                                        }
                                    }
                                } while (!(l4nVar3 instanceof rgy));
                                xufVar = (xuf) next;
                                y.a("ArFinder-HitResultUseCaseImpl", "upAdjustment: " + xufVar);
                                ofyVar = ofyVar2;
                                it = it5;
                                it2 = CollectionsKt.Q0(uz4Var.a(new tzr(ubdVar, new ubd(0.0f, -1.0f, 0.0f)))).iterator();
                                do {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                        l4nVar2 = ((xuf) next2).c;
                                        l4nVar2.getClass();
                                    } else {
                                        next2 = null;
                                    }
                                    xufVar2 = (xuf) next2;
                                    y.a("ArFinder-HitResultUseCaseImpl", "downAdjustment: " + xufVar2);
                                    if (xufVar != null) {
                                        l4n l4nVar8 = xufVar.c;
                                        l4nVar8.getClass();
                                        fValueOf = Float.valueOf(l4nVar8.c().b);
                                    } else if (xufVar2 != null) {
                                        l4n l4nVar9 = xufVar2.c;
                                        l4nVar9.getClass();
                                        fValueOf = Float.valueOf(l4nVar9.c().b);
                                    } else {
                                        fValueOf = null;
                                    }
                                    ubdVarC = yuuVar.b.c();
                                    yufVar.getClass();
                                    List listC3 = a.c(ubdVar);
                                    linkedHashSet = new LinkedHashSet();
                                    while (it3.hasNext()) {
                                        linkedHashSet.addAll(CollectionsKt.Q0(((uz4) yufVar.c).a(new tzr(ubdVarC, (ubd) it3.next()))));
                                    }
                                    if (linkedHashSet.isEmpty()) {
                                        tfj.i(ofyVar.a(), "ArFinder-SceneNodeManipulator", "Added FlagNode(" + gz1.b(j) + ") at " + ubdVar + ", yOffset=" + fValueOf, null, 12);
                                        Engine engine5 = yuuVar.d;
                                        cfz cfzVar5 = yuuVar.b;
                                        if (fValueOf == null) {
                                            zw1Var = zw1Var2;
                                        } else {
                                            zw1Var = new zw1(zw1Var2.a, zw1Var2.b, ubd.a(ubdVar, fValueOf.floatValue() + ubdVar.b, 5));
                                        }
                                        snapshotStateList2.add(new d6d(engine5, cfzVar5, this.i, j, zw1Var));
                                    } else {
                                        it4 = linkedHashSet.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                l4nVar = ((xuf) it4.next()).c;
                                                l4nVar.getClass();
                                                if (l4nVar instanceof rgy) {
                                                    tfj.i(ofyVar.a(), "ArFinder-SceneNodeManipulator", d6e.B("Flag ", gz1.b(j), " is occluded by terrain, hiding it."), null, 12);
                                                }
                                            } else {
                                                tfj.i(ofyVar.a(), "ArFinder-SceneNodeManipulator", "Added FlagNode(" + gz1.b(j) + ") at " + ubdVar + ", yOffset=" + fValueOf, null, 12);
                                                Engine engine6 = yuuVar.d;
                                                cfz cfzVar6 = yuuVar.b;
                                                if (fValueOf == null) {
                                                    zw1Var = zw1Var2;
                                                } else {
                                                    zw1Var = new zw1(zw1Var2.a, zw1Var2.b, ubd.a(ubdVar, fValueOf.floatValue() + ubdVar.b, 5));
                                                }
                                                snapshotStateList2.add(new d6d(engine6, cfzVar6, this.i, j, zw1Var));
                                            }
                                        }
                                    }
                                } while (!(l4nVar2 instanceof rgy));
                                xufVar2 = (xuf) next2;
                                y.a("ArFinder-HitResultUseCaseImpl", "downAdjustment: " + xufVar2);
                                if (xufVar != null) {
                                    l4n l4nVar10 = xufVar.c;
                                    l4nVar10.getClass();
                                    fValueOf = Float.valueOf(l4nVar10.c().b);
                                } else if (xufVar2 != null) {
                                    l4n l4nVar11 = xufVar2.c;
                                    l4nVar11.getClass();
                                    fValueOf = Float.valueOf(l4nVar11.c().b);
                                } else {
                                    fValueOf = null;
                                }
                                ubdVarC = yuuVar.b.c();
                                yufVar.getClass();
                                List listC4 = a.c(ubdVar);
                                linkedHashSet = new LinkedHashSet();
                                while (it3.hasNext()) {
                                    linkedHashSet.addAll(CollectionsKt.Q0(((uz4) yufVar.c).a(new tzr(ubdVarC, (ubd) it3.next()))));
                                }
                                if (linkedHashSet.isEmpty()) {
                                    tfj.i(ofyVar.a(), "ArFinder-SceneNodeManipulator", "Added FlagNode(" + gz1.b(j) + ") at " + ubdVar + ", yOffset=" + fValueOf, null, 12);
                                    Engine engine7 = yuuVar.d;
                                    cfz cfzVar7 = yuuVar.b;
                                    if (fValueOf == null) {
                                        zw1Var = zw1Var2;
                                    } else {
                                        zw1Var = new zw1(zw1Var2.a, zw1Var2.b, ubd.a(ubdVar, fValueOf.floatValue() + ubdVar.b, 5));
                                    }
                                    snapshotStateList2.add(new d6d(engine7, cfzVar7, this.i, j, zw1Var));
                                } else {
                                    it4 = linkedHashSet.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            l4nVar = ((xuf) it4.next()).c;
                                            l4nVar.getClass();
                                            if (l4nVar instanceof rgy) {
                                                tfj.i(ofyVar.a(), "ArFinder-SceneNodeManipulator", d6e.B("Flag ", gz1.b(j), " is occluded by terrain, hiding it."), null, 12);
                                            }
                                        } else {
                                            tfj.i(ofyVar.a(), "ArFinder-SceneNodeManipulator", "Added FlagNode(" + gz1.b(j) + ") at " + ubdVar + ", yOffset=" + fValueOf, null, 12);
                                            Engine engine8 = yuuVar.d;
                                            cfz cfzVar8 = yuuVar.b;
                                            if (fValueOf == null) {
                                                zw1Var = zw1Var2;
                                            } else {
                                                zw1Var = new zw1(zw1Var2.a, zw1Var2.b, ubd.a(ubdVar, fValueOf.floatValue() + ubdVar.b, 5));
                                            }
                                            snapshotStateList2.add(new d6d(engine8, cfzVar8, this.i, j, zw1Var));
                                        }
                                    }
                                }
                            } else {
                                map = map2;
                                set = setKeySet;
                                ofyVar = ofyVar2;
                                it = it5;
                            }
                            map2 = map;
                            setKeySet = set;
                            ofyVar2 = ofyVar;
                            it5 = it;
                        }
                        ofy ofyVar3 = ofyVar2;
                        for (gz1 gz1Var2 : nuv.f(setQ0, setKeySet)) {
                            long j2 = gz1Var2.a;
                            tfj.i(ofyVar3.a(), "ArFinder-SceneNodeManipulator", d6e.B("Removing FlagNode(", gz1.b(j2), ")"), null, 12);
                            yuuVar.e.a.remove(gz1Var2);
                            ArrayList arrayList2 = new ArrayList();
                            ListIterator listIterator2 = snapshotStateList2.listIterator();
                            while (true) {
                                uei ueiVar2 = (uei) listIterator2;
                                if (ueiVar2.hasNext()) {
                                    Object next3 = ueiVar2.next();
                                    l4n l4nVar12 = (l4n) next3;
                                    d6d d6dVar = l4nVar12 instanceof d6d ? (d6d) l4nVar12 : null;
                                    gz1 gz1Var3 = d6dVar != null ? new gz1(d6dVar.q) : null;
                                    if (gz1Var3 == null ? false : gz1.a(gz1Var3.a, j2)) {
                                        arrayList2.add(next3);
                                    }
                                } else {
                                    Iterator it7 = arrayList2.iterator();
                                    while (it7.hasNext()) {
                                        ((l4n) it7.next()).a();
                                    }
                                    snapshotStateList2.removeIf(new qe(new f9s(j2, (byte) 14), (byte) 3));
                                }
                            }
                        }
                        break;
                    } else {
                        l4n l4nVar13 = (l4n) ueiVar.next();
                        d6d d6dVar2 = l4nVar13 instanceof d6d ? (d6d) l4nVar13 : null;
                        gz1 gz1Var4 = d6dVar2 != null ? new gz1(d6dVar2.q) : null;
                        if (gz1Var4 != null) {
                            arrayList.add(gz1Var4);
                        }
                    }
                }
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((bls) obj2).b = ((xyu) this.j).a(f);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mbb(Object obj, float f, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.i = f;
    }
}
