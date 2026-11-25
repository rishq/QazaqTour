package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class le6 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ le6(add addVar, ArrayList arrayList, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x010a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        ke6 ke6Var;
        rre rreVar;
        lkq lkqVar;
        byte b = this.b;
        ArrayList arrayList = this.d;
        add addVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof ke6) {
                    ke6Var = (ke6) continuation;
                    int i = ke6Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        ke6Var.i = i - Level.ALL_INT;
                    } else {
                        ke6Var = new ke6(this, continuation);
                    }
                } else {
                    ke6Var = new ke6(this, continuation);
                }
                Object obj2 = ke6Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = ke6Var.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    List listB0 = CollectionsKt.B0(arrayList, new ne6(new ne6(obj, (byte) 0), b2));
                    ke6Var.i = 1;
                    if (addVar.emit(listB0, ke6Var) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof rre) {
                    rreVar = (rre) continuation;
                    int i3 = rreVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        rreVar.i = i3 - Level.ALL_INT;
                    } else {
                        rreVar = new rre(this, continuation);
                    }
                } else {
                    rreVar = new rre(this, continuation);
                }
                Object obj3 = rreVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = rreVar.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    List list = (List) obj;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj4 : arrayList) {
                        if (!list.contains(new Long(((ysb) obj4).c.d))) {
                            arrayList2.add(obj4);
                        }
                    }
                    rreVar.i = 1;
                    if (addVar.emit(arrayList2, rreVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            default:
                if (continuation instanceof lkq) {
                    lkqVar = (lkq) continuation;
                    int i5 = lkqVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        lkqVar.i = i5 - Level.ALL_INT;
                    } else {
                        lkqVar = new lkq(this, continuation);
                    }
                } else {
                    lkqVar = new lkq(this, continuation);
                }
                Object obj5 = lkqVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = lkqVar.i;
                if (i6 == 0) {
                    hzg.W(obj5);
                    ghl ghlVar = (ghl) obj;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj6 : arrayList) {
                        if (Intrinsics.f(ghlVar.c((d0r) ((Pair) obj6).c), Boolean.TRUE)) {
                            arrayList3.add(obj6);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        arrayList4.add((ikq) ((Pair) it.next()).b);
                    }
                    lkqVar.i = 1;
                    if (addVar.emit(arrayList4, lkqVar) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
        }
    }
}
