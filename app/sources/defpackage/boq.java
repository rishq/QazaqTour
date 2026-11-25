package defpackage;

import android.icu.text.DecimalFormat;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.cmty.saving.ui.SaveToListItem;
import com.qazaqtour.shared.poi.ui.page.PoiPageType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class boq extends bl20 {
    public final spu c;
    public final pcz d;
    public final n030 e;
    public final wpq f;
    public final jiu g;
    public final om9 h;
    public final o220 i;
    public final s9 j;
    public final xyb k;
    public final vi l;
    public final k3l m;
    public final e6x n;
    public final sm3 o;
    public final eh4 p;
    public y1x q;

    public boq(spu spuVar, pcz pczVar, n030 n030Var, wpq wpqVar, jiu jiuVar, om9 om9Var, o220 o220Var, s9 s9Var, xyb xybVar, vi viVar, k3l k3lVar) {
        wpqVar.getClass();
        jiuVar.getClass();
        om9Var.getClass();
        o220Var.getClass();
        s9Var.getClass();
        this.c = spuVar;
        this.d = pczVar;
        this.e = n030Var;
        this.f = wpqVar;
        this.g = jiuVar;
        this.h = om9Var;
        this.i = o220Var;
        this.j = s9Var;
        this.k = xybVar;
        this.l = viVar;
        this.m = k3lVar;
        this.n = al6.O(doq.a);
        sm3 sm3VarI = ut3.I(-2, null, null, 6);
        this.o = sm3VarI;
        this.p = j740.S(sm3VarI);
    }

    public final ArrayList B6(List list, Set set) {
        uoy uoyVarE;
        bpy bpyVar;
        List<iqq> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (iqq iqqVar : list2) {
            if (this.e.k() == vok.Imperial) {
                DecimalFormat decimalFormat = new DecimalFormat();
                decimalFormat.setMinimumFractionDigits(1);
                decimalFormat.setMaximumFractionDigits(1);
                Unit unit = Unit.a;
                String str = decimalFormat.format(n3l.j(iqqVar.e));
                str.getClass();
                uoyVarE = dpy.e(R.string.distance_miles_label, new apy(str));
            } else {
                DecimalFormat decimalFormat2 = new DecimalFormat();
                decimalFormat2.setMaximumFractionDigits(0);
                Unit unit2 = Unit.a;
                String str2 = decimalFormat2.format(n3l.i(iqqVar.e));
                str2.getClass();
                uoyVarE = dpy.e(R.string.distance_kilometers_label, new apy(str2));
            }
            uoy uoyVar = uoyVarE;
            int i = xnq.a[k600.Companion.parseFromRating(gmk.a(iqqVar.f)).ordinal()];
            if (i == 1) {
                bpyVar = new bpy(R.string.trail_difficulty_easy);
            } else if (i == 2) {
                bpyVar = new bpy(R.string.trail_difficulty_medium);
            } else if (i == 3) {
                bpyVar = new bpy(R.string.trail_difficulty_hard);
            } else {
                if (i != 4) {
                    k530.a();
                    return null;
                }
                bpyVar = new bpy(R.string.trail_difficulty_strenuous);
            }
            bpy bpyVar2 = bpyVar;
            long j = iqqVar.a;
            long j2 = iqqVar.b;
            boolean zContains = set.contains(Long.valueOf(j));
            g1s g1sVarU = oo3.U(this.h.a(j, j2), a930.G(this), i5w.b, pm9.c);
            String str3 = iqqVar.c;
            double d = iqqVar.d;
            arrayList.add(new yhz(j, d > 0.0d ? Double.valueOf(d) : null, str3, uoyVar, bpyVar2, sm30.E(Integer.valueOf(gmk.a(iqqVar.f))), null, zContains, iqqVar.b, g1sVarU, false, false, null, 31744));
        }
        return arrayList;
    }

    public final void C6(long j, PoiPageType poiPageType) {
        Long lValueOf = Long.valueOf(j);
        spu spuVar = this.c;
        spuVar.c(lValueOf, "key_poi_id");
        spuVar.c(poiPageType, "key_poi_page_type");
        ws10 ws10Var = this.j.a.k;
        ws10Var.getClass();
        long jP = ws10Var.p();
        y1x y1xVar = this.q;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        hmq hmqVar = (hmq) this.f;
        hmqVar.getClass();
        this.q = uq50.O(new ced(new ced(new nfd(new cgu(new wc1(hmqVar, j, continuation, (byte) 11)), ((p320) this.i).d(jP), ynq.b), new sno(this, continuation, (byte) 5)), new n4l((Object) this, (Object) poiPageType, continuation, (byte) 12), (byte) 2), a930.G(this));
    }

    public final String D6(ilq ilqVar, boolean z) {
        vie vieVar = ilqVar.g;
        double d = vieVar.b;
        double d2 = vieVar.c;
        n3l n3lVar = vieVar.d;
        j8j j8jVar = new j8j(d, d2, n3lVar != null ? n3lVar.a : 0.0d);
        rj00 rj00Var = this.d.p0;
        Double dValueOf = rj00Var != null ? Double.valueOf(rj00Var.g(j8jVar, z)) : null;
        n3l n3lVar2 = dValueOf != null ? new n3l(dValueOf.doubleValue()) : null;
        if (this.e.k() != vok.Imperial) {
            DecimalFormat decimalFormat = new DecimalFormat();
            decimalFormat.setMaximumFractionDigits(1);
            return decimalFormat.format(n3lVar2 != null ? n3l.i(n3lVar2.a) : 0.0d).toString();
        }
        DecimalFormat decimalFormat2 = new DecimalFormat();
        decimalFormat2.setMinimumFractionDigits(1);
        decimalFormat2.setMaximumFractionDigits(1);
        return decimalFormat2.format(n3lVar2 != null ? n3l.j(n3lVar2.a) : 0.0d).toString();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    public final String E6(ilq ilqVar, boolean z) {
        Double dValueOf;
        vie vieVar = ilqVar.g;
        double d = vieVar.b;
        double d2 = vieVar.c;
        n3l n3lVar = vieVar.d;
        double d3 = n3lVar != null ? n3lVar.a : 0.0d;
        new j8j(d, d2, d3);
        rj00 rj00Var = this.d.p0;
        Double dValueOf2 = null;
        if (rj00Var != null) {
            if (z) {
                rj00Var.e();
            }
            if (z) {
                y620 y620Var = rj00Var.e;
                if (y620Var != null) {
                    dValueOf = Double.valueOf(y620Var.f.b.f());
                } else {
                    dValueOf = null;
                }
            } else {
                qbv qbvVar = (qbv) CollectionsKt.firstOrNull(rj00Var.b.a);
                oig oigVar = qbvVar != null ? qbvVar.a : null;
                if (oigVar != null) {
                    dValueOf = Double.valueOf(oigVar.b.f());
                } else {
                    dValueOf = null;
                }
            }
            if (dValueOf != null) {
                dValueOf2 = Double.valueOf(d3 - dValueOf.doubleValue());
            }
        }
        double dDoubleValue = dValueOf2 != null ? dValueOf2.doubleValue() : 0.0d;
        double d4 = dDoubleValue >= 0.0d ? dDoubleValue : 0.0d;
        if (this.e.k() == vok.Imperial) {
            DecimalFormat decimalFormat = new DecimalFormat();
            decimalFormat.setMaximumFractionDigits(0);
            return decimalFormat.format(n3l.h(d4)).toString();
        }
        DecimalFormat decimalFormat2 = new DecimalFormat();
        decimalFormat2.setMaximumFractionDigits(0);
        return decimalFormat2.format(d4).toString();
    }

    public final void F6() {
        zt9 zt9Var = this.c.b;
        Long l = (Long) zt9Var.h("key_poi_id");
        ulq ulqVar = l != null ? new ulq(l.longValue()) : null;
        if (ulqVar != null) {
            long j = ulqVar.a;
            PoiPageType poiPageType = (PoiPageType) zt9Var.h("key_poi_page_type");
            if (poiPageType != null) {
                C6(j, poiPageType);
            }
        }
    }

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
    public final void G6(boolean z) {
        e6x e6xVar;
        Object value;
        Object eoqVar;
        do {
            e6xVar = this.n;
            value = e6xVar.getValue();
            foq foqVar = (foq) value;
            boolean z2 = foqVar instanceof eoq;
            eoqVar = foqVar;
            if (z2) {
                eoq eoqVar2 = (eoq) foqVar;
                tfg tfgVar = eoqVar2.a;
                ArrayList<pnq> arrayList = new ArrayList();
                for (Object obj : tfgVar.b) {
                    if (obj instanceof pnq) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                for (pnq pnqVar : arrayList) {
                    List list = pnqVar.a;
                    boolean z3 = pnqVar.c;
                    pnqVar.getClass();
                    list.getClass();
                    arrayList2.add(new pnq(list, z, z3));
                }
                pnq pnqVar2 = (pnq) CollectionsKt.firstOrNull(arrayList2);
                eoqVar = eoqVar2;
                if (pnqVar2 != null) {
                    this.l.f(at0.TopTrails);
                    ArrayList arrayList3 = new ArrayList(tfgVar);
                    Iterator it = arrayList3.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                            break;
                        } else if (((qnq) it.next()) instanceof pnq) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (i != -1) {
                        arrayList3.set(i, pnqVar2);
                    }
                    eoqVar = new eoq(isg.c0(arrayList3));
                }
            }
        } while (!e6xVar.k(value, eoqVar));
    }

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
    public final void H6() {
        e6x e6xVar;
        Object value;
        Object eoqVar;
        do {
            e6xVar = this.n;
            value = e6xVar.getValue();
            foq foqVar = (foq) value;
            boolean z = foqVar instanceof eoq;
            eoqVar = foqVar;
            if (z) {
                eoq eoqVar2 = (eoq) foqVar;
                tfg tfgVar = eoqVar2.a;
                ArrayList<nnq> arrayList = new ArrayList();
                for (Object obj : tfgVar.b) {
                    if (obj instanceof nnq) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                for (nnq nnqVar : arrayList) {
                    arrayList2.add(nnq.a(nnqVar, Math.min(nnqVar.b + 3, nnqVar.a.size())));
                }
                nnq nnqVar2 = (nnq) CollectionsKt.firstOrNull(arrayList2);
                eoqVar = eoqVar2;
                if (nnqVar2 != null) {
                    this.l.f(at0.Reviews);
                    ArrayList arrayList3 = new ArrayList(tfgVar);
                    Iterator it = arrayList3.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                            break;
                        } else if (((qnq) it.next()) instanceof nnq) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (i != -1) {
                        arrayList3.set(i, nnqVar2);
                    }
                    eoqVar = new eoq(isg.c0(arrayList3));
                }
            }
        } while (!e6xVar.k(value, eoqVar));
    }

    public final void I6(boolean z) {
        e6x e6xVar;
        Object value;
        foq eoqVar;
        do {
            e6xVar = this.n;
            value = e6xVar.getValue();
            eoqVar = (foq) value;
            if (eoqVar instanceof eoq) {
                tfg tfgVar = ((eoq) eoqVar).a;
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                for (Object objA : tfgVar.b) {
                    if (objA instanceof inq) {
                        objA = inq.a((inq) objA, z);
                    }
                    arrayList.add(objA);
                }
                eoqVar = new eoq(isg.c0(arrayList));
            }
        } while (!e6xVar.k(value, eoqVar));
    }

    public final void c6(long j) {
        this.g.a(new SaveToListItem(j, x120.Trail, 0L, 12), a930.G(this));
        foq foqVar = (foq) this.n.getValue();
        if (foqVar instanceof eoq) {
            tfg tfgVar = ((eoq) foqVar).a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : tfgVar.b) {
                if (obj instanceof inq) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(inq.a((inq) it.next(), true));
            }
            inq inqVar = (inq) CollectionsKt.firstOrNull(arrayList2);
            if (inqVar == null) {
                return;
            }
            long j2 = inqVar.a;
            hz0 hz0Var = this.l.a;
            ol0 ol0Var = ol0.Trail;
            hz0Var.b(new fhu(ae0.PoiPage, null, Long.valueOf(j2), ol0Var, null, null, kl0.Navigator, null, 870));
        }
    }

    public final void p3() {
        foq foqVar = (foq) this.n.getValue();
        if (foqVar instanceof eoq) {
            tfg tfgVar = ((eoq) foqVar).a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : tfgVar.b) {
                if (obj instanceof inq) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(inq.a((inq) it.next(), true));
            }
            inq inqVar = (inq) CollectionsKt.firstOrNull(arrayList2);
            if (inqVar == null) {
                return;
            }
            long j = inqVar.a;
            lqq lqqVar = inqVar.b;
            gh0 gh0Var = gh0.XOut;
            lqqVar.getClass();
            gh0Var.getClass();
            this.l.a.b(new iro(gh0Var, null, Long.valueOf(j), null, null, shj.Y(lqqVar), 26));
        }
    }
}
