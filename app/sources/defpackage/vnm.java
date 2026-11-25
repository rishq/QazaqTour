package defpackage;

import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vnm implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dom c;

    public /* synthetic */ vnm(dom domVar, byte b) {
        this.b = b;
        this.c = domVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        Object obj2;
        edv edvVar;
        byte b = this.b;
        dom domVar = this.c;
        switch (b) {
            case 0:
                aom aomVar = (aom) obj;
                e6x e6xVar = domVar.f;
                ecf ecfVar = domVar.b;
                okm okmVar = aomVar.a;
                qnd qndVar = aomVar.b;
                boolean z = aomVar.c;
                Object fomVar = gom.a;
                if (okmVar == null) {
                    obj2 = null;
                } else {
                    ArrayList arrayList = okmVar.b;
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                    Iterator it = arrayList.iterator();
                    double d = 0.0d;
                    int i = 0;
                    while (true) {
                        obj2 = null;
                        if (it.hasNext()) {
                            Object next = it.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                iz4.p();
                                throw null;
                            }
                            mkm mkmVar = (mkm) next;
                            phm phmVar = (phm) ecfVar.c;
                            String str = mkmVar.a;
                            nkm nkmVar = mkmVar.c;
                            ecf ecfVar2 = ecfVar;
                            boolean z2 = z;
                            double d2 = nkmVar.a;
                            cpy apyVar = str != null ? new apy(str) : dpy.e(R.string.custom_route_segment_label, dpy.f(String.valueOf(i2)));
                            ufx ufxVarE0 = x9j.e0(mkmVar.b);
                            uoy uoyVarC = phmVar.C(new n3l(d2));
                            cpy cpyVarE = phm.E(phmVar, new n3l(nkmVar.b));
                            cpy cpyVarE2 = phm.E(phmVar, new n3l(nkmVar.c));
                            cpy[] cpyVarArr = {phmVar.C(new n3l(d))};
                            d = d2 + d;
                            arrayList2.add(new hom(i, apyVar, ufxVarE0, uoyVarC, cpyVarE, cpyVarE2, dpy.e(R.string.navigator_segments_starts_at, cpyVarArr)));
                            i = i2;
                            ecfVar = ecfVar2;
                            z = z2;
                            fomVar = fomVar;
                        } else {
                            boolean z3 = z;
                            Object obj3 = fomVar;
                            tfg tfgVarC0 = isg.c0(arrayList2);
                            List list = tfgVarC0.b;
                            hom homVar = qndVar != null ? (hom) CollectionsKt.W(qndVar.b, tfgVarC0) : null;
                            if (arrayList.size() < 2) {
                                arrayList = null;
                            }
                            if (arrayList != null) {
                                apy apyVar2 = new apy(okmVar.a);
                                ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
                                int i3 = 0;
                                for (Object obj4 : arrayList) {
                                    int i4 = i3 + 1;
                                    if (i3 < 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    mkm mkmVar2 = (mkm) obj4;
                                    String str2 = mkmVar2.a;
                                    arrayList3.add(new idv(i3, str2 != null ? new apy(str2) : dpy.e(R.string.custom_route_segment_label, dpy.f(String.valueOf(i4))), x9j.e0(mkmVar2.b)));
                                    i3 = i4;
                                }
                                edvVar = new edv(apyVar2, isg.c0(arrayList3));
                            } else {
                                edvVar = null;
                            }
                            iom iomVar = new iom(z3 ? new bpy(R.string.multi_day_segments_section_title) : dpy.e(R.string.custom_routes_split_segments_count, dpy.f(String.valueOf(list.size()))), tfgVarC0, z3 ? eom.HeaderLink : eom.Inline, !z3);
                            fomVar = list.isEmpty() ? obj3 : (homVar == null || edvVar == null) ? iomVar : new fom(homVar, edvVar, iomVar);
                        }
                    }
                }
                e6xVar.getClass();
                e6xVar.m(obj2, fomVar);
                return Unit.a;
            default:
                Object objH = domVar.e.H((tnm) obj, continuation);
                return objH == vo6.COROUTINE_SUSPENDED ? objH : Unit.a;
        }
    }
}
