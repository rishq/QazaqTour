package com.alltrails.shared.poi.ui.page;

import defpackage.boq;
import defpackage.e6x;
import defpackage.eoq;
import defpackage.hzg;
import defpackage.ilq;
import defpackage.inq;
import defpackage.isg;
import defpackage.jnq;
import defpackage.jz4;
import defpackage.k3l;
import defpackage.k530;
import defpackage.lwx;
import defpackage.mnq;
import defpackage.mpq;
import defpackage.mri;
import defpackage.n030;
import defpackage.nnq;
import defpackage.onq;
import defpackage.pnq;
import defpackage.tfg;
import defpackage.to6;
import defpackage.vo6;
import defpackage.vok;
import defpackage.wzs;
import defpackage.ylq;
import defpackage.znq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends lwx implements Function2 {
    public e6x h;
    public boolean i;
    public final /* synthetic */ boq j;
    public final /* synthetic */ PoiPageType k;
    public final /* synthetic */ ilq l;
    public final /* synthetic */ Set m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(boq boqVar, PoiPageType poiPageType, ilq ilqVar, Set set, Continuation continuation) {
        super(2, continuation);
        this.j = boqVar;
        this.k = poiPageType;
        this.l = ilqVar;
        this.m = set;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.j, this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        e6x e6xVar;
        Object objF;
        tfg tfgVarH;
        boq boqVar = this.j;
        n030 n030Var = boqVar.e;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            e6xVar = boqVar.n;
            PoiPageType poiPageType = this.k;
            boolean z2 = poiPageType instanceof PoiPageType.Explore;
            Set set = this.m;
            ilq ilqVar = this.l;
            if (z2) {
                jnq jnqVar = new jnq(ilqVar.b, ilqVar.e);
                onq onqVar = new onq(boqVar.D6(ilqVar, false), boqVar.E6(ilqVar, false), true, n030Var.k() == vok.Metric);
                inq inqVar = new inq(ilqVar.a, ilqVar.d, ilqVar.c, false);
                List list = ilqVar.m;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(mri.Z((wzs) it.next()));
                }
                tfgVarH = isg.H(jnqVar, onqVar, inqVar, new nnq(arrayList), new pnq(boqVar.B6(ilqVar.l, set), false, true));
            } else if (poiPageType instanceof PoiPageType.Navigator) {
                PoiPageType.Navigator navigator = (PoiPageType.Navigator) poiPageType;
                if (navigator.b) {
                    ylq ylqVar = ilqVar.k;
                    mpq mpqVar = ilqVar.j;
                    long j = ilqVar.a;
                    String str = ilqVar.e;
                    String str2 = ilqVar.b;
                    if ((ylqVar == null ? -1 : znq.a[ylqVar.ordinal()]) == 1) {
                        tfgVarH = isg.H(new jnq(str2, str), new onq(boqVar.D6(ilqVar, false), boqVar.E6(ilqVar, false), true, n030Var.k() == vok.Metric), new mnq(j, mpqVar));
                    } else {
                        boolean z3 = navigator.c;
                        jnq jnqVar2 = new jnq(str2, str);
                        onq onqVar2 = new onq(boqVar.D6(ilqVar, z3), boqVar.E6(ilqVar, z3), !z3, n030Var.k() == vok.Metric);
                        inq inqVar2 = new inq(ilqVar.a, ilqVar.d, ilqVar.c, false);
                        mnq mnqVar = new mnq(j, mpqVar);
                        List list2 = ilqVar.m;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(mri.Z((wzs) it2.next()));
                        }
                        tfgVarH = isg.H(jnqVar2, onqVar2, inqVar2, mnqVar, new nnq(arrayList2));
                    }
                } else {
                    jnq jnqVar3 = new jnq(ilqVar.b, ilqVar.e);
                    inq inqVar3 = new inq(ilqVar.a, ilqVar.d, ilqVar.c, false);
                    mnq mnqVar2 = new mnq(ilqVar.a, ilqVar.j);
                    List list3 = ilqVar.m;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(mri.Z((wzs) it3.next()));
                    }
                    tfgVarH = isg.H(jnqVar3, inqVar3, mnqVar2, new nnq(arrayList3), new pnq(boqVar.B6(ilqVar.l, set), false, true));
                }
            } else {
                if (!poiPageType.equals(PoiPageType.ArFinder.b)) {
                    k530.a();
                    return null;
                }
                k3l k3lVar = boqVar.m;
                ArrayList arrayListB6 = boqVar.B6(ilqVar.l, set);
                this.h = e6xVar;
                this.i = true;
                objF = k3lVar.f(ilqVar, arrayListB6, this);
                if (objF == vo6Var) {
                    return vo6Var;
                }
            }
            eoq eoqVar = new eoq(tfgVarH);
            e6xVar.getClass();
            e6xVar.m(null, eoqVar);
            return Unit.a;
        }
        if (!z) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        e6x e6xVar2 = this.h;
        hzg.W(obj);
        e6xVar = e6xVar2;
        objF = obj;
        tfgVarH = (tfg) objF;
        eoq eoqVar2 = new eoq(tfgVarH);
        e6xVar.getClass();
        e6xVar.m(null, eoqVar2);
        return Unit.a;
    }
}
