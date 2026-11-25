package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dmi implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ imi c;

    public /* synthetic */ dmi(imi imiVar, byte b) {
        this.b = b;
        this.c = imiVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) throws Exception {
        String str;
        Long l;
        byte b = this.b;
        imi imiVar = this.c;
        switch (b) {
            case 0:
                nmi nmiVar = (nmi) obj;
                if (nmiVar instanceof mmi) {
                    gc2 gc2Var = imiVar.u;
                    xfi xfiVar = new xfi(imiVar, nmiVar, (byte) 2);
                    if (!gc2Var.a) {
                        xfiVar.invoke();
                        gc2Var.a = true;
                    }
                    tfg tfgVar = ((mmi) nmiVar).a;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : tfgVar.b) {
                        if (obj2 instanceof nli) {
                            arrayList.add(obj2);
                        }
                    }
                    nli nliVar = (nli) CollectionsKt.firstOrNull(arrayList);
                    if (nliVar != null) {
                        gc2 gc2Var2 = imiVar.v;
                        xfi xfiVar2 = new xfi(imiVar, nliVar, (byte) 3);
                        if (!gc2Var2.a) {
                            xfiVar2.invoke();
                            gc2Var2.a = true;
                        }
                    }
                }
                imiVar.m.l(nmiVar);
                return Unit.a;
            default:
                wz9 wz9Var = (wz9) obj;
                Iterator it = CollectionsKt.F0(wz9Var.c, wz9Var.a).iterator();
                while (it.hasNext()) {
                    h5s h5sVar = ((lli) it.next()).f;
                    if (h5sVar != null && (str = h5sVar.e) != null && (l = h5sVar.f) != null) {
                        int iLongValue = (int) l.longValue();
                        String str2 = h5sVar.d;
                        if (str2 != null && imiVar.w.add(str)) {
                            jli jliVar = imiVar.g;
                            jliVar.getClass();
                            ofy ofyVar = jliVar.b;
                            caz cazVar = jli.c;
                            ofyVar.f(cazVar);
                            try {
                                new laz(ofyVar, cazVar).a(new tz0(new esg(Long.valueOf(iLongValue), str, str2, wd0.Saved)));
                                ofyVar.c(cazVar);
                            } catch (Exception e) {
                                ofyVar.e(cazVar);
                                throw e;
                            }
                        }
                    }
                }
                return Unit.a;
        }
    }
}
