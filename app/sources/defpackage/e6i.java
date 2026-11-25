package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e6i {
    public final f6i a;
    public final i6i b;
    public final q700 c;

    public e6i(f6i f6iVar, i6i i6iVar, q700 q700Var) {
        f6iVar.getClass();
        this.a = f6iVar;
        this.b = i6iVar;
        this.c = q700Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public final Enum a(laz lazVar, yk6 yk6Var) {
        b6i b6iVar;
        Object fctVar;
        laz lazVar2 = lazVar;
        pfj pfjVar = pfj.a;
        q700 q700Var = this.c;
        v0s v0sVar = q700Var.a;
        if (yk6Var instanceof b6i) {
            b6iVar = (b6i) yk6Var;
            int i = b6iVar.k;
            if ((i & Level.ALL_INT) != 0) {
                b6iVar.k = i - Level.ALL_INT;
            } else {
                b6iVar = new b6i(this, yk6Var);
            }
        } else {
            b6iVar = new b6i(this, yk6Var);
        }
        Object objB = b6iVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = b6iVar.k;
        aaa aaaVar = null;
        try {
            if (i2 == 0) {
                hzg.W(objB);
                if (((Boolean) v0sVar.getValue(q700Var, q700.b[0])).booleanValue()) {
                    tfj.c(lazVar2.d, "LegacyTrailEvacuator", "Evacuation already complete; no-op.", null, 12);
                    return a6i.AlreadyComplete;
                }
                ect ectVar = gct.c;
                b6iVar.h = lazVar2;
                b6iVar.k = 1;
                objB = b(lazVar2, b6iVar);
                if (objB == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                lazVar2 = b6iVar.h;
                hzg.W(objB);
            }
            fctVar = (Boolean) objB;
            fctVar.getClass();
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            lazVar2.getClass();
            Set setB = luv.b(pfjVar);
            kvw kvwVar = lazVar2.d;
            Throwable th2 = (8 & 4) != 0 ? null : thB;
            if ((8 & 8) != 0) {
                aaaVar = aaa.b;
                aaaVar.getClass();
            }
            kvwVar.e("LegacyTrailEvacuator", "Evacuation failed.", th2, aaaVar, setB);
            return a6i.Failure;
        }
        boolean zBooleanValue = ((Boolean) fctVar).booleanValue();
        ofy ofyVar = lazVar2.a;
        eaz eazVar = lazVar2.b;
        ruw ruwVar = new ruw("finalize", lazVar2.c);
        lvw lvwVar = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("finalize", ofyVar.o(), eazVar, ruwVar);
        try {
            v0sVar.setValue(q700Var, q700.b[0], Boolean.TRUE);
            kvw kvwVar2 = lvwVar.d;
            if (zBooleanValue) {
                Set setB2 = luv.b(pfjVar);
                aaa aaaVar2 = aaa.b;
                aaaVar2.getClass();
                kvwVar2.l("LegacyTrailEvacuator", "Evacuation complete; cleared TrailsTable.", aaaVar2, setB2);
            } else {
                tfj.c(kvwVar2, "LegacyTrailEvacuator", "No trails processed during evacuation. Evacuation complete.", null, 12);
            }
            Unit unit = Unit.a;
            phd.k("finalize", ofyVar.o(), eazVar, ruwVar);
            return a6i.Success;
        } catch (Throwable th3) {
            phd.k("finalize", ofyVar.o(), eazVar, lvwVar.c);
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00bf A[Catch: all -> 0x00dd, TRY_LEAVE, TryCatch #3 {all -> 0x00dd, blocks: (B:24:0x00b9, B:26:0x00bf), top: B:47:0x00b9 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[LOOP:0: B:47:0x00b9->B:52:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b(lvw lvwVar, yk6 yk6Var) throws Throwable {
        c6i c6iVar;
        lvw lvwVar2;
        String str;
        lvw lvwVar3;
        Iterator it;
        List list;
        lvw lvwVar4;
        List list2;
        List list3;
        if (yk6Var instanceof c6i) {
            c6iVar = (c6i) yk6Var;
            int i = c6iVar.p;
            if ((i & Level.ALL_INT) != 0) {
                c6iVar.p = i - Level.ALL_INT;
            } else {
                c6iVar = new c6i(this, yk6Var);
            }
        } else {
            c6iVar = new c6i(this, yk6Var);
        }
        Object obj = c6iVar.n;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = c6iVar.p;
        if (i2 == 0) {
            hzg.W(obj);
            ofy ofyVar = lvwVar.a;
            eaz eazVar = lvwVar.b;
            ruw ruwVar = new ruw("evacuateAll", lvwVar.c);
            lvw lvwVar5 = new lvw(ofyVar, eazVar, ruwVar);
            phd.r("evacuateAll", lvwVar.a.o(), eazVar, ruwVar);
            try {
                ArrayList arrayListN = ((v78) this.a).n();
                boolean zIsEmpty = arrayListN.isEmpty();
                kvw kvwVar = lvwVar5.d;
                if (zIsEmpty) {
                    tfj.c(kvwVar, "LegacyTrailEvacuator", "No trails to evacuate, skipping.", null, 12);
                    lvwVar2 = lvwVar5;
                    str = "evacuateAll";
                    list2 = arrayListN;
                } else {
                    Set setB = luv.b(pfj.a);
                    String str2 = "Found " + arrayListN.size() + " legacy trails to evacuate.";
                    Map mapB = rjk.b(new Pair("evac_count", new Integer(arrayListN.size())));
                    mapB.getClass();
                    kvwVar.l("LegacyTrailEvacuator", str2, mapB, setB);
                    lvwVar2 = lvwVar5;
                    str = "evacuateAll";
                    lvwVar3 = lvwVar;
                    it = CollectionsKt.R0(arrayListN, 10, 10, true).iterator();
                    list = arrayListN;
                    lvwVar4 = lvwVar2;
                    while (it.hasNext()) {
                        list3 = (List) it.next();
                        c6iVar.h = lvwVar3;
                        c6iVar.i = str;
                        c6iVar.j = lvwVar2;
                        c6iVar.k = lvwVar4;
                        c6iVar.l = list;
                        c6iVar.m = it;
                        c6iVar.p = 1;
                        if (c(lvwVar4, list3, c6iVar) == obj2) {
                            return obj2;
                        }
                    }
                    lvwVar = lvwVar3;
                    list2 = list;
                }
                Boolean boolValueOf = Boolean.valueOf(!list2.isEmpty());
                phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
                return boolValueOf;
            } catch (Throwable th) {
                th = th;
                lvwVar2 = lvwVar5;
                str = "evacuateAll";
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = c6iVar.m;
            List list4 = c6iVar.l;
            lvwVar4 = c6iVar.k;
            lvwVar2 = c6iVar.j;
            str = c6iVar.i;
            lvw lvwVar6 = c6iVar.h;
            try {
                hzg.W(obj);
                lvwVar3 = lvwVar6;
                list = list4;
                while (it.hasNext()) {
                    try {
                        list3 = (List) it.next();
                        c6iVar.h = lvwVar3;
                        c6iVar.i = str;
                        c6iVar.j = lvwVar2;
                        c6iVar.k = lvwVar4;
                        c6iVar.l = list;
                        c6iVar.m = it;
                        c6iVar.p = 1;
                        if (c(lvwVar4, list3, c6iVar) == obj2) {
                            return obj2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        lvwVar = lvwVar3;
                    }
                }
                lvwVar = lvwVar3;
                list2 = list;
                try {
                    Boolean boolValueOf2 = Boolean.valueOf(!list2.isEmpty());
                    phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
                    return boolValueOf2;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                lvwVar = lvwVar6;
            }
        }
        phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007d A[Catch: all -> 0x00b8, TRY_ENTER, TryCatch #0 {all -> 0x00b8, blocks: (B:21:0x0073, B:24:0x007d, B:26:0x008f, B:30:0x00bd, B:36:0x0103), top: B:43:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x008f A[Catch: all -> 0x00b8, TryCatch #0 {all -> 0x00b8, blocks: (B:21:0x0073, B:24:0x007d, B:26:0x008f, B:30:0x00bd, B:36:0x0103), top: B:43:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00bd A[Catch: all -> 0x00b8, TryCatch #0 {all -> 0x00b8, blocks: (B:21:0x0073, B:24:0x007d, B:26:0x008f, B:30:0x00bd, B:36:0x0103), top: B:43:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:36:0x0103 A[Catch: all -> 0x00b8, TRY_LEAVE, TryCatch #0 {all -> 0x00b8, blocks: (B:21:0x0073, B:24:0x007d, B:26:0x008f, B:30:0x00bd, B:36:0x0103), top: B:43:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008f -> B:35:0x00ff). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00f1 -> B:34:0x00f8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.lvw r24, java.util.List r25, defpackage.yk6 r26) {
        /*
            Method dump skipped, instruction units count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e6i.c(lvw, java.util.List, yk6):java.lang.Object");
    }
}
