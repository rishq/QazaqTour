package defpackage;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pgk extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public final /* synthetic */ rgk j;
    public final /* synthetic */ List k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pgk(rgk rgkVar, List list, Continuation continuation) {
        super(2, continuation);
        this.j = rgkVar;
        this.k = list;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        List list = this.k;
        rgk rgkVar = this.j;
        switch (b) {
            case 0:
                return new pgk(list, rgkVar, continuation);
            default:
                return new pgk(rgkVar, list, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((pgk) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        byte b = this.h;
        List list = this.k;
        rgk rgkVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Long lJ = ((s0k) it.next()).j();
                        if (lJ != null) {
                            arrayList.add(lJ);
                        }
                    }
                    List listM0 = CollectionsKt.M0(CollectionsKt.P0(arrayList));
                    y6x y6xVar = rgkVar.e;
                    Context context = rgkVar.b;
                    this.i = true;
                    y6xVar.getClass();
                    if (o2o.B()) {
                        Iterator it2 = listM0.iterator();
                        while (it2.hasNext()) {
                            long jLongValue = ((Number) it2.next()).longValue();
                            try {
                                File fileA = y6x.a(jLongValue, context);
                                if (fileA.exists()) {
                                    y.a("StaticMapWorker", "Deleting file: " + fileA);
                                    fileA.delete();
                                }
                            } catch (IOException e) {
                                y.b("StaticMapWorker", "Error deleting static map image file. Remote Id = " + jLongValue, e);
                            }
                        }
                        unit = Unit.a;
                    } else {
                        y.h("StaticMapWorker", "cannot delete image file -- external storage not available");
                        unit = Unit.a;
                    }
                    if (unit == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                HashSet hashSet = new HashSet();
                ArrayList<s0k> arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (hashSet.add(new Long(((s0k) obj2).i()))) {
                        arrayList2.add(obj2);
                    }
                }
                for (s0k s0kVar : arrayList2) {
                    rb20 rb20Var = rgkVar.i;
                    rb20Var.c(new ogk(s0kVar, njk.DETAIL), true);
                    rb20Var.c(new ogk(s0kVar, njk.OVERVIEW), true);
                    rb20Var.c(new ogk(s0kVar, njk.Zoom0to16), true);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    io6 io6Var = rgkVar.d;
                    pgk pgkVar = new pgk(list, rgkVar, (Continuation) null);
                    this.i = true;
                    if (ln1.K0(io6Var, pgkVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pgk(List list, rgk rgkVar, Continuation continuation) {
        super(2, continuation);
        this.k = list;
        this.j = rgkVar;
    }
}
