package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import com.qazaqtour.qazaqtour.db.a;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageFragment;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageState;
import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.qazaqtour.explore.header.ui.ExploreHeaderViewState;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class um2 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ um2(a aVar, hvp hvpVar) {
        this.b = HttpConstants.CR;
        this.d = aVar;
        this.c = hvpVar;
    }

    /* JADX WARN: Code duplicated, block: B:198:0x0723  */
    /* JADX WARN: Code duplicated, block: B:201:0x0734  */
    /* JADX WARN: Code duplicated, block: B:203:0x0745  */
    /* JADX WARN: Code duplicated, block: B:225:0x0796  */
    /* JADX WARN: Code duplicated, block: B:228:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:230:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:253:0x080c  */
    /* JADX WARN: Code duplicated, block: B:256:0x081d  */
    /* JADX WARN: Code duplicated, block: B:258:0x082e  */
    /* JADX WARN: Code duplicated, block: B:262:0x083a  */
    /* JADX WARN: Code duplicated, block: B:264:0x0845  */
    /* JADX WARN: Code duplicated, block: B:269:0x085c  */
    /* JADX WARN: Code duplicated, block: B:271:0x0864  */
    /* JADX WARN: Code duplicated, block: B:272:0x0866  */
    /* JADX WARN: Code duplicated, block: B:274:0x086e  */
    /* JADX WARN: Code duplicated, block: B:275:0x0870  */
    /* JADX WARN: Code duplicated, block: B:277:0x0876  */
    /* JADX WARN: Code duplicated, block: B:278:0x0878  */
    /* JADX WARN: Code duplicated, block: B:280:0x0880  */
    /* JADX WARN: Code duplicated, block: B:285:0x0889  */
    /* JADX WARN: Code duplicated, block: B:288:0x089a  */
    /* JADX WARN: Code duplicated, block: B:290:0x08ab  */
    /* JADX WARN: Code duplicated, block: B:292:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:348:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:349:0x09c8  */
    /* JADX WARN: Code duplicated, block: B:409:0x0748 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:418:0x07bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:0x0831 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:430:0x0884 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:438:0x08ae A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        Pair pair;
        Object k510Var;
        Object objInvoke;
        Object objInvoke2;
        ArrayList arrayList;
        int size;
        int i;
        grd grdVar;
        int size2;
        grd grdVar2;
        grd grdVar3;
        int i2;
        int size3;
        int i3;
        Object obj2;
        grd grdVar4;
        int i4;
        Object obj3;
        int size4;
        int i5;
        Object obj4;
        int size5;
        int i6;
        Object obj5;
        Typeface typefaceC;
        l510 l510Var;
        HomepageState homepageState;
        String str;
        String strR;
        byte b = 2;
        byte b2 = 0;
        switch (this.b) {
            case 0:
                hvp hvpVar = (hvp) this.c;
                ihn ihnVar = (ihn) this.d;
                Throwable th = (Throwable) obj;
                th.getClass();
                hvpVar.c("Error updating me", th instanceof Exception ? (Exception) th : null);
                ihnVar.b(th);
                return Unit.a;
            case 1:
                rx2 rx2Var = (rx2) this.c;
                vi5 vi5Var = (vi5) this.d;
                rx2Var.a(vi5Var);
                return new wx2(rx2Var, vi5Var, (byte) 0);
            case 2:
                vly vlyVar = (vly) this.c;
                Function1 function1 = (Function1) this.d;
                vly vlyVar2 = (vly) obj;
                if (!Intrinsics.f(vlyVar, vlyVar2)) {
                    function1.invoke(vlyVar2);
                }
                return Unit.a;
            case 3:
                v71 v71Var = (v71) this.c;
                yl3 yl3Var = (yl3) this.d;
                dvh dvhVar = (dvh) obj;
                dvhVar.a();
                yr9.I(dvhVar, v71Var, yl3Var, 0.0f, null, 60);
                return Unit.a;
            case 4:
                Function0 function0 = (Function0) this.c;
                Function0 function2 = (Function0) this.d;
                List list = (List) obj;
                list.getClass();
                List list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    function0.invoke();
                } else {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (!((Boolean) ((Pair) it.next()).c).booleanValue()) {
                            function2.invoke();
                        }
                    }
                    function0.invoke();
                }
                return Unit.a;
            case 5:
                hqd hqdVar = (hqd) this.c;
                j510 j510Var = (j510) this.d;
                Function1 function3 = (Function1) obj;
                lqd lqdVar = hqdVar.d;
                a61 a61Var = hqdVar.a;
                vz vzVar = hqdVar.e;
                gqd gqdVar = j510Var.a;
                if (gqdVar instanceof kqd) {
                    List list3 = ((kqd) gqdVar).d;
                    grd grdVar5 = j510Var.b;
                    int i7 = j510Var.c;
                    ArrayList arrayList2 = new ArrayList(list3.size());
                    List list4 = list3;
                    int size6 = list4.size();
                    for (int i8 = 0; i8 < size6; i8++) {
                        Object obj6 = list3.get(i8);
                        if (Intrinsics.f(((uat) ((bqd) obj6)).b, grdVar5) && i7 == 0) {
                            arrayList2.add(obj6);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList(list3.size());
                        int size7 = list4.size();
                        for (int i9 = 0; i9 < size7; i9++) {
                            Object obj7 = list3.get(i9);
                            ((uat) ((bqd) obj7)).getClass();
                            if (i7 == 0) {
                                arrayList3.add(obj7);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            list3 = arrayList3;
                        }
                        List list5 = list3;
                        int iCompareTo = grdVar5.compareTo(grd.c);
                        int i10 = grdVar5.b;
                        if (iCompareTo < 0) {
                            List list6 = list5;
                            int size8 = list6.size();
                            grd grdVar6 = null;
                            grd grdVar7 = null;
                            for (int i11 = 0; i11 < size8; i11++) {
                                grd grdVar8 = ((uat) ((bqd) list5.get(i11))).b;
                                int i12 = grdVar8.b;
                                if (Intrinsics.g(i12, i10) < 0) {
                                    if (grdVar6 == null || Intrinsics.g(i12, grdVar6.b) > 0) {
                                        grdVar6 = grdVar8;
                                    }
                                } else if (Intrinsics.g(i12, i10) <= 0) {
                                    grdVar6 = grdVar8;
                                    grdVar7 = grdVar6;
                                    if (grdVar6 == null) {
                                        grdVar6 = grdVar7;
                                    }
                                    arrayList2 = new ArrayList(list5.size());
                                    size5 = list6.size();
                                    for (i6 = 0; i6 < size5; i6++) {
                                        obj5 = list5.get(i6);
                                        if (Intrinsics.f(((uat) ((bqd) obj5)).b, grdVar6)) {
                                            arrayList2.add(obj5);
                                        }
                                    }
                                } else if (grdVar7 == null || Intrinsics.g(i12, grdVar7.b) < 0) {
                                    grdVar7 = grdVar8;
                                }
                            }
                            if (grdVar6 == null) {
                                grdVar6 = grdVar7;
                            }
                            arrayList2 = new ArrayList(list5.size());
                            size5 = list6.size();
                            while (i6 < size5) {
                                obj5 = list5.get(i6);
                                if (Intrinsics.f(((uat) ((bqd) obj5)).b, grdVar6)) {
                                    arrayList2.add(obj5);
                                }
                            }
                        } else {
                            grd grdVar9 = grd.d;
                            if (grdVar5.compareTo(grdVar9) > 0) {
                                List list7 = list5;
                                int size9 = list7.size();
                                grd grdVar10 = null;
                                grd grdVar11 = null;
                                for (int i13 = 0; i13 < size9; i13++) {
                                    grd grdVar12 = ((uat) ((bqd) list5.get(i13))).b;
                                    int i14 = grdVar12.b;
                                    if (Intrinsics.g(i14, i10) < 0) {
                                        if (grdVar10 == null || Intrinsics.g(i14, grdVar10.b) > 0) {
                                            grdVar10 = grdVar12;
                                        }
                                    } else if (Intrinsics.g(i14, i10) <= 0) {
                                        grdVar10 = grdVar12;
                                        grdVar11 = grdVar10;
                                        if (grdVar11 != null) {
                                            grdVar10 = grdVar11;
                                        }
                                        arrayList2 = new ArrayList(list5.size());
                                        size4 = list7.size();
                                        for (i5 = 0; i5 < size4; i5++) {
                                            obj4 = list5.get(i5);
                                            if (Intrinsics.f(((uat) ((bqd) obj4)).b, grdVar10)) {
                                                arrayList2.add(obj4);
                                            }
                                        }
                                    } else if (grdVar11 == null || Intrinsics.g(i14, grdVar11.b) < 0) {
                                        grdVar11 = grdVar12;
                                    }
                                }
                                if (grdVar11 != null) {
                                    grdVar10 = grdVar11;
                                }
                                arrayList2 = new ArrayList(list5.size());
                                size4 = list7.size();
                                while (i5 < size4) {
                                    obj4 = list5.get(i5);
                                    if (Intrinsics.f(((uat) ((bqd) obj4)).b, grdVar10)) {
                                        arrayList2.add(obj4);
                                    }
                                }
                            } else {
                                List list8 = list5;
                                int size10 = list8.size();
                                grd grdVar13 = null;
                                grd grdVar14 = null;
                                for (int i15 = 0; i15 < size10; i15++) {
                                    grd grdVar15 = ((uat) ((bqd) list5.get(i15))).b;
                                    if (Intrinsics.g(grdVar15.b, grdVar9.b) <= 0) {
                                        int i16 = grdVar15.b;
                                        if (Intrinsics.g(i16, i10) < 0) {
                                            if (grdVar13 == null || Intrinsics.g(i16, grdVar13.b) > 0) {
                                                grdVar13 = grdVar15;
                                            }
                                        } else if (Intrinsics.g(i16, i10) <= 0) {
                                            grdVar13 = grdVar15;
                                            grdVar14 = grdVar13;
                                            if (grdVar14 != null) {
                                                grdVar13 = grdVar14;
                                            }
                                            arrayList = new ArrayList(list5.size());
                                            size = list8.size();
                                            for (i = 0; i < size; i++) {
                                                obj3 = list5.get(i);
                                                if (Intrinsics.f(((uat) ((bqd) obj3)).b, grdVar13)) {
                                                    arrayList.add(obj3);
                                                }
                                            }
                                            if (arrayList.isEmpty()) {
                                                grdVar = grd.d;
                                                size2 = list8.size();
                                                grdVar2 = null;
                                                grdVar3 = null;
                                                for (i2 = 0; i2 < size2; i2++) {
                                                    grdVar4 = ((uat) ((bqd) list5.get(i2))).b;
                                                    if (grdVar != null || Intrinsics.g(grdVar4.b, grdVar.b) >= 0) {
                                                        i4 = grdVar4.b;
                                                        if (Intrinsics.g(i4, i10) < 0) {
                                                            if (grdVar2 != null || Intrinsics.g(i4, grdVar2.b) > 0) {
                                                                grdVar2 = grdVar4;
                                                            }
                                                        } else if (Intrinsics.g(i4, i10) <= 0) {
                                                            grdVar2 = grdVar4;
                                                            grdVar3 = grdVar2;
                                                            if (grdVar3 != null) {
                                                                grdVar2 = grdVar3;
                                                            }
                                                            arrayList2 = new ArrayList(list5.size());
                                                            size3 = list8.size();
                                                            for (i3 = 0; i3 < size3; i3++) {
                                                                obj2 = list5.get(i3);
                                                                if (Intrinsics.f(((uat) ((bqd) obj2)).b, grdVar2)) {
                                                                    arrayList2.add(obj2);
                                                                }
                                                            }
                                                        } else if (grdVar3 != null || Intrinsics.g(i4, grdVar3.b) < 0) {
                                                            grdVar3 = grdVar4;
                                                        }
                                                    }
                                                }
                                                if (grdVar3 != null) {
                                                    grdVar2 = grdVar3;
                                                }
                                                arrayList2 = new ArrayList(list5.size());
                                                size3 = list8.size();
                                                while (i3 < size3) {
                                                    obj2 = list5.get(i3);
                                                    if (Intrinsics.f(((uat) ((bqd) obj2)).b, grdVar2)) {
                                                        arrayList2.add(obj2);
                                                    }
                                                }
                                            } else {
                                                arrayList2 = arrayList;
                                            }
                                        } else if (grdVar14 == null || Intrinsics.g(i16, grdVar14.b) < 0) {
                                            grdVar14 = grdVar15;
                                        }
                                    }
                                }
                                if (grdVar14 != null) {
                                    grdVar13 = grdVar14;
                                }
                                arrayList = new ArrayList(list5.size());
                                size = list8.size();
                                while (i < size) {
                                    obj3 = list5.get(i);
                                    if (Intrinsics.f(((uat) ((bqd) obj3)).b, grdVar13)) {
                                        arrayList.add(obj3);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    grdVar = grd.d;
                                    size2 = list8.size();
                                    grdVar2 = null;
                                    grdVar3 = null;
                                    while (i2 < size2) {
                                        grdVar4 = ((uat) ((bqd) list5.get(i2))).b;
                                        if (grdVar != null) {
                                            i4 = grdVar4.b;
                                            if (Intrinsics.g(i4, i10) < 0) {
                                                if (grdVar2 != null) {
                                                    grdVar2 = grdVar4;
                                                } else {
                                                    grdVar2 = grdVar4;
                                                }
                                            } else if (Intrinsics.g(i4, i10) <= 0) {
                                                grdVar2 = grdVar4;
                                                grdVar3 = grdVar2;
                                                if (grdVar3 != null) {
                                                    grdVar2 = grdVar3;
                                                }
                                                arrayList2 = new ArrayList(list5.size());
                                                size3 = list8.size();
                                                while (i3 < size3) {
                                                    obj2 = list5.get(i3);
                                                    if (Intrinsics.f(((uat) ((bqd) obj2)).b, grdVar2)) {
                                                        arrayList2.add(obj2);
                                                    }
                                                }
                                            } else if (grdVar3 != null) {
                                                grdVar3 = grdVar4;
                                            } else {
                                                grdVar3 = grdVar4;
                                            }
                                        } else {
                                            i4 = grdVar4.b;
                                            if (Intrinsics.g(i4, i10) < 0) {
                                                if (grdVar2 != null) {
                                                    grdVar2 = grdVar4;
                                                } else {
                                                    grdVar2 = grdVar4;
                                                }
                                            } else if (Intrinsics.g(i4, i10) <= 0) {
                                                grdVar2 = grdVar4;
                                                grdVar3 = grdVar2;
                                                if (grdVar3 != null) {
                                                    grdVar2 = grdVar3;
                                                }
                                                arrayList2 = new ArrayList(list5.size());
                                                size3 = list8.size();
                                                while (i3 < size3) {
                                                    obj2 = list5.get(i3);
                                                    if (Intrinsics.f(((uat) ((bqd) obj2)).b, grdVar2)) {
                                                        arrayList2.add(obj2);
                                                    }
                                                }
                                            } else if (grdVar3 != null) {
                                                grdVar3 = grdVar4;
                                            } else {
                                                grdVar3 = grdVar4;
                                            }
                                        }
                                    }
                                    if (grdVar3 != null) {
                                        grdVar2 = grdVar3;
                                    }
                                    arrayList2 = new ArrayList(list5.size());
                                    size3 = list8.size();
                                    while (i3 < size3) {
                                        obj2 = list5.get(i3);
                                        if (Intrinsics.f(((uat) ((bqd) obj2)).b, grdVar2)) {
                                            arrayList2.add(obj2);
                                        }
                                    }
                                } else {
                                    arrayList2 = arrayList;
                                }
                            }
                        }
                    }
                    rt60 rt60Var = lqdVar.a;
                    if (arrayList2.size() > 0) {
                        bqd bqdVar = (bqd) arrayList2.get(0);
                        ((uat) bqdVar).getClass();
                        synchronized (((s7x) rt60Var.d)) {
                            try {
                                g82 g82Var = new g82(bqdVar);
                                f82 f82Var = (f82) ((onj) rt60Var.b).c(g82Var);
                                if (f82Var == null) {
                                    f82Var = (f82) ((nhl) rt60Var.c).g(g82Var);
                                }
                                if (f82Var != null) {
                                    objInvoke2 = f82Var.a;
                                } else {
                                    Unit unit = Unit.a;
                                    try {
                                        Context context = a61Var.a;
                                        if (bqdVar instanceof uat) {
                                            uat uatVar = (uat) bqdVar;
                                            Typeface typefaceA = gbt.a(uatVar.a, context);
                                            typefaceA.getClass();
                                            objInvoke = vbh.d0(typefaceA, uatVar.c, context);
                                        } else {
                                            objInvoke = null;
                                        }
                                    } catch (Exception unused) {
                                        objInvoke = vzVar.invoke(j510Var);
                                    }
                                    rt60Var.getClass();
                                    g82 g82Var2 = new g82(bqdVar);
                                    synchronized (((s7x) rt60Var.d)) {
                                        try {
                                            if (objInvoke == null) {
                                                ((nhl) rt60Var.c).l(g82Var2, new f82(null));
                                                Unit unit2 = Unit.a;
                                            } else {
                                                ((onj) rt60Var.b).d(g82Var2, new f82(objInvoke));
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                        break;
                                    }
                                    objInvoke2 = objInvoke;
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                            break;
                        }
                        if (objInvoke2 == null) {
                            objInvoke2 = vzVar.invoke(j510Var);
                        }
                        pair = new Pair(null, szr.T(j510Var.d, objInvoke2, bqdVar, j510Var.b, j510Var.c));
                    } else {
                        pair = new Pair(null, vzVar.invoke(j510Var));
                    }
                    List list9 = (List) pair.b;
                    Object obj8 = pair.c;
                    if (list9 == null) {
                        k510Var = new l510(obj8, true);
                    } else {
                        c72 c72Var = new c72(list9, obj8, j510Var, lqdVar.a, function3, a61Var);
                        ln1.f0(lqdVar.b, null, yo6.UNDISPATCHED, new jn5((Object) c72Var, (Continuation) null, (byte) 24), 1);
                        k510Var = new k510(c72Var);
                    }
                } else {
                    k510Var = null;
                }
                if (k510Var == null) {
                    gqd gqdVar2 = j510Var.a;
                    int i17 = j510Var.c;
                    grd grdVar16 = j510Var.b;
                    if (gqdVar2 == null || (gqdVar2 instanceof dn8)) {
                        k510Var = null;
                        typefaceC = c66.c(null, grdVar16, i17);
                    } else {
                        if (gqdVar2 instanceof gie) {
                            typefaceC = c66.c(((gie) gqdVar2).d, grdVar16, i17);
                            k510Var = null;
                        } else {
                            k510Var = null;
                            l510Var = null;
                        }
                        if (l510Var != null) {
                            return l510Var;
                        }
                        k530.f("Could not load font");
                    }
                    l510Var = new l510(typefaceC, true);
                    if (l510Var != null) {
                        return l510Var;
                    }
                    k530.f("Could not load font");
                }
                return k510Var;
            case 6:
                ((zhf) this.c).b.removeCallbacks((z21) this.d);
                return Unit.a;
            case 7:
                HomepageFragment homepageFragment = (HomepageFragment) this.c;
                Bundle bundle = (Bundle) this.d;
                laz lazVar = (laz) obj;
                c56 c56Var = HomepageFragment.G;
                lazVar.getClass();
                HomepageActivity homepageActivityC0 = homepageFragment.c0();
                vnh vnhVarD0 = ln1.D0(homepageActivityC0.J1.m(500L), "HomepageFragment", null, null, new lxf(homepageFragment, (byte) 1), 6);
                al5 al5Var = homepageFragment.v;
                al5Var.getClass();
                al5Var.a(vnhVarD0);
                al5Var.a(ln1.D0(homepageActivityC0.K1.m(500L), "HomepageFragment", null, null, new lxf(homepageFragment, b), 6));
                al5Var.a(ln1.D0(homepageActivityC0.L1.m(500L), "HomepageFragment", null, null, new lxf(homepageFragment, (byte) 3), 6));
                al5Var.a(ln1.D0(homepageActivityC0.M1.m(200L).w(tvu.e), "HomepageFragment", "Error searching for query", null, new lxf(homepageFragment, (byte) 4), 4));
                if (bundle == null || (homepageState = (HomepageState) bundle.getParcelable("saved_state")) == null) {
                    homepageState = HomepageState.Default.c;
                }
                tfj tfjVarA = homepageFragment.getTelemetry().a();
                if (homepageState instanceof HomepageState.Default) {
                    str = "Default";
                } else if (homepageState instanceof HomepageState.InputMode) {
                    str = "InputMode";
                } else if (homepageState instanceof HomepageState.HybridMapResults) {
                    str = "HybridMapResults";
                } else if (homepageState instanceof HomepageState.HybridListResults) {
                    str = "HybridListResults";
                } else {
                    if (!(homepageState instanceof HomepageState.HybridSplitResults)) {
                        k530.a();
                        return null;
                    }
                    str = "HybridSplitResults";
                }
                tfj.i(tfjVarA, "HomepageFragment", "restoring state ".concat(str), null, 12);
                lvw lvwVar = new lvw(lazVar.e(), lazVar.f(), new ruw("updateHomepageState", lazVar.d()));
                lazVar.e().o().n(lazVar.f(), lvwVar.d(), hvw.a("updateHomepageState"));
                try {
                    homepageFragment.b0().i7(homepageState);
                    Unit unit3 = Unit.a;
                    lazVar.e().o().y(lazVar.f(), lvwVar.d(), hvw.a("updateHomepageState"));
                    homepageFragment.u.g(pd.a);
                    return Unit.a;
                } catch (Throwable th4) {
                    lazVar.e().o().y(lazVar.f(), lvwVar.d(), hvw.a("updateHomepageState"));
                    throw th4;
                }
            case 8:
                c cVar = (c) this.c;
                String str2 = (String) this.d;
                ((ExploreHeaderViewState) obj).getClass();
                ga6 ga6Var = cVar.f;
                ExploreHeaderViewState exploreHeaderViewStateC6 = cVar.U4();
                ga6Var.getClass();
                return ga6.l(exploreHeaderViewStateC6, str2);
            case 9:
                gkg gkgVar = (gkg) this.c;
                ekg ekgVar = (ekg) this.d;
                gkgVar.a.c(ekgVar);
                ((nqw) gkgVar.b).setValue(Boolean.TRUE);
                return new wx2(gkgVar, ekgVar, (byte) 6);
            case 10:
                q1i q1iVar = (q1i) this.c;
                Object obj9 = this.d;
                q1iVar.d.i(obj9);
                return new wx2(q1iVar, obj9, (byte) 7);
            case 11:
                zpk zpkVar = (zpk) this.c;
                Boolean bool = (Boolean) this.d;
                ysk yskVar = zpkVar.g;
                xsk xskVar = (xsk) zpkVar.d.d.b.getValue();
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                yskVar.getClass();
                return ysk.b(xskVar, zBooleanValue);
            case 12:
                ArrayList arrayList4 = (ArrayList) this.c;
                ggz.b bVar = (ggz.b) this.d;
                Throwable th5 = (Throwable) obj;
                th5.getClass();
                arrayList4.clear();
                y.b("MetadataUpdater", "Error processing attributes for type " + bVar, th5);
                return Unit.a;
            case 13:
                a aVar = (a) this.d;
                hvp hvpVar2 = (hvp) this.c;
                ggz ggzVar = (ggz) obj;
                ggzVar.getClass();
                v78 v78Var = aVar.c;
                ggz.b attributeType = ggzVar.getAttributeType();
                attributeType.getClass();
                String uid = ggzVar.getUid();
                uid.getClass();
                v78Var.updateAttributeActive(attributeType, uid, false);
                hvpVar2.e("Deactivating " + ggzVar.getUid());
                return Unit.a;
            case 14:
                f2o f2oVar = (f2o) this.c;
                jdq jdqVar = (jdq) this.d;
                idq idqVar = (idq) obj;
                boolean z = f2oVar.r;
                float f = f2oVar.p;
                if (z) {
                    idqVar.r(jdqVar, idqVar.N(f), idqVar.N(f2oVar.q), 0.0f);
                } else {
                    idqVar.h(jdqVar, idqVar.N(f), idqVar.N(f2oVar.q), 0.0f);
                }
                return Unit.a;
            case 15:
                zro zroVar = (zro) this.c;
                jdq jdqVar2 = (jdq) this.d;
                idq idqVar2 = (idq) obj;
                boolean z2 = zroVar.t;
                float f2 = zroVar.p;
                if (z2) {
                    idqVar2.r(jdqVar2, idqVar2.N(f2), idqVar2.N(zroVar.q), 0.0f);
                } else {
                    idqVar2.h(jdqVar2, idqVar2.N(f2), idqVar2.N(zroVar.q), 0.0f);
                }
                return Unit.a;
            case 16:
                fqw fqwVar = (fqw) this.c;
                w5x w5xVar = (w5x) this.d;
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.C(fqwVar.g());
                rdtVar.c(((Number) w5xVar.getValue()).floatValue());
                return Unit.a;
            case 17:
                List list10 = (List) this.c;
                opv opvVar = (opv) this.d;
                final List list11 = (List) obj;
                list11.getClass();
                if (list11.isEmpty()) {
                    return he5.b;
                }
                y.a("LogDownloadRetryLimitReached", "dont retry input:");
                y.a("LogDownloadRetryLimitReached", CollectionsKt.b0(list10, null, null, null, new qhv((byte) 9), 31));
                y.a("LogDownloadRetryLimitReached", "wasntPreviouslyPermanentlyFailed:");
                List<s0k> list12 = list11;
                y.a("LogDownloadRetryLimitReached", CollectionsKt.b0(list12, null, null, null, new qhv((byte) 10), 31));
                for (s0k s0kVar : list12) {
                    ((hz0) opvVar.b).b(new f1k(String.valueOf(s0kVar.h()), String.valueOf(s0kVar.j()), s0kVar.g()));
                }
                final qty qtyVar = (qty) ((ya30) opvVar.c);
                qtyVar.getClass();
                final byte b3 = 1;
                byte b4 = 0;
                return new zd5(new zd5(uq50.k(qtyVar.e), new de5(new wb() { // from class: fty
                    @Override // defpackage.wb
                    public final void run() {
                        byte b5 = b3;
                        List list13 = list11;
                        qty qtyVar2 = qtyVar;
                        switch (b5) {
                            case 0:
                                s58 s58VarZ = qtyVar2.d().z();
                                List list14 = list13;
                                ArrayList arrayList5 = new ArrayList(jz4.q(10, list14));
                                Iterator it2 = list14.iterator();
                                while (it2.hasNext()) {
                                    arrayList5.add(Long.valueOf(((s0k) it2.next()).a));
                                }
                                s58VarZ.getClass();
                                StringBuilder sb = new StringBuilder();
                                sb.append("UPDATE MAP_LAYER_DOWNLOAD SET DOWNLOAD_STATUS = 3 WHERE _id IN (");
                                p45.l(arrayList5.size(), sb);
                                sb.append(")");
                                khg.x0(s58VarZ.a, false, true, new ej5(sb.toString(), arrayList5, (byte) 1));
                                break;
                            default:
                                s58 s58VarZ2 = qtyVar2.d().z();
                                List list15 = list13;
                                ArrayList arrayList6 = new ArrayList(jz4.q(10, list15));
                                Iterator it3 = list15.iterator();
                                while (it3.hasNext()) {
                                    arrayList6.add(Long.valueOf(((s0k) it3.next()).a));
                                }
                                s58VarZ2.getClass();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("UPDATE MAP_LAYER_DOWNLOAD SET analyticsDownloadId = \"\"WHERE _id IN (");
                                p45.l(arrayList6.size(), sb2);
                                sb2.append(")");
                                khg.x0(s58VarZ2.a, false, true, new ej5(sb2.toString(), arrayList6, (byte) 2));
                                break;
                        }
                    }
                }, b), b4), o41.S((io6) opvVar.e, new buv(list11, opvVar, null)), b4);
            case 18:
                er9 er9Var = (er9) this.c;
                bls blsVar = (bls) this.d;
                hb1 hb1Var = (hb1) obj;
                er9Var.a(((Number) hb1Var.e()).floatValue() - blsVar.b);
                blsVar.b = ((Number) hb1Var.e()).floatValue();
                return Unit.a;
            case 19:
                final qty qtyVar2 = (qty) this.c;
                List list13 = (List) this.d;
                final List list14 = (List) obj;
                list14.getClass();
                String str3 = qtyVar2.d;
                y.a(str3, "setInadequateMapDownloadStatus: downloads: " + list13);
                y.a(str3, "setInadequateMapDownloadStatus: downloadsToMark: " + list14);
                if (list14.isEmpty()) {
                    return he5.b;
                }
                final byte b5 = 0;
                return new zd5(uq50.k(qtyVar2.e), new de5(new wb() { // from class: fty
                    @Override // defpackage.wb
                    public final void run() {
                        byte b6 = b5;
                        List list15 = list14;
                        qty qtyVar3 = qtyVar2;
                        switch (b6) {
                            case 0:
                                s58 s58VarZ = qtyVar3.d().z();
                                List list16 = list15;
                                ArrayList arrayList5 = new ArrayList(jz4.q(10, list16));
                                Iterator it2 = list16.iterator();
                                while (it2.hasNext()) {
                                    arrayList5.add(Long.valueOf(((s0k) it2.next()).a));
                                }
                                s58VarZ.getClass();
                                StringBuilder sb = new StringBuilder();
                                sb.append("UPDATE MAP_LAYER_DOWNLOAD SET DOWNLOAD_STATUS = 3 WHERE _id IN (");
                                p45.l(arrayList5.size(), sb);
                                sb.append(")");
                                khg.x0(s58VarZ.a, false, true, new ej5(sb.toString(), arrayList5, (byte) 1));
                                break;
                            default:
                                s58 s58VarZ2 = qtyVar3.d().z();
                                List list17 = list15;
                                ArrayList arrayList6 = new ArrayList(jz4.q(10, list17));
                                Iterator it3 = list17.iterator();
                                while (it3.hasNext()) {
                                    arrayList6.add(Long.valueOf(((s0k) it3.next()).a));
                                }
                                s58VarZ2.getClass();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("UPDATE MAP_LAYER_DOWNLOAD SET analyticsDownloadId = \"\"WHERE _id IN (");
                                p45.l(arrayList6.size(), sb2);
                                sb2.append(")");
                                khg.x0(s58VarZ2.a, false, true, new ej5(sb2.toString(), arrayList6, (byte) 2));
                                break;
                        }
                    }
                }, b), b5);
            case 20:
                liz lizVar = (liz) this.c;
                Context context2 = (Context) this.d;
                int iIntValue = ((Integer) obj).intValue();
                int i18 = lizVar.f;
                y60 y60Var = lizVar.a;
                if (i18 == 0) {
                    strR = lizVar.i;
                } else if (iIntValue != 0 || StringsKt.T(lizVar.g)) {
                    ri1.a.getClass();
                    String strA = ri1.a(context2);
                    long jB = y60Var.b();
                    strR = new oeg(strA, "trails/" + jB + "/photos/" + iIntValue, eeg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
                } else {
                    ri1.a.getClass();
                    String strA2 = ri1.a(context2);
                    long jB2 = y60Var.b();
                    eeg eegVar = eeg.c;
                    strR = d0f.R(jB2, strA2);
                }
                return new leb(odg.m580constructorimpl(strR), lizVar.l, null, null, 12);
            case 21:
                pp00 pp00Var = (pp00) this.c;
                pp00 pp00Var2 = (pp00) this.d;
                pp00Var.j.add(pp00Var2);
                return new wx2(pp00Var, pp00Var2, (byte) 27);
            case 22:
                return new wx2((pp00) this.c, (cp00) this.d, (byte) 28);
            case 23:
                pp00 pp00Var3 = (pp00) this.c;
                ip00 ip00Var = (ip00) this.d;
                pp00Var3.i.add(ip00Var);
                return new o530(pp00Var3, ip00Var, (byte) 1);
            case 24:
                fzq fzqVar = (fzq) this.c;
                j510 j510Var2 = (j510) this.d;
                m510 m510Var = (m510) obj;
                synchronized (((s7x) fzqVar.c)) {
                    try {
                        boolean zA = m510Var.a();
                        onj onjVar = (onj) fzqVar.d;
                        if (zA) {
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                mt10 mt10Var = (mt10) this.c;
                lt10 lt10Var = (lt10) this.d;
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                mt10Var.b.E(ofuVar, lt10Var);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                py10 py10Var = (py10) this.c;
                m020 m020Var = (m020) this.d;
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                return Long.valueOf(py10Var.b.G(ofuVar2, m020Var));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                String str4 = (String) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI1 = ofuVar3.i1(str4);
                try {
                    Iterator it2 = arrayList5.iterator();
                    int i19 = 1;
                    while (it2.hasNext()) {
                        ufuVarI1.p(i19, ((Number) it2.next()).longValue());
                        i19++;
                    }
                    int iT = iyi.t(ufuVarI1, "id");
                    int iT2 = iyi.t(ufuVarI1, "remoteId");
                    int iT3 = iyi.t(ufuVarI1, r020.LIST_LOCAL_ID_COLUMN);
                    int iT4 = iyi.t(ufuVarI1, LinkHeader.Parameters.Type);
                    int iT5 = iyi.t(ufuVarI1, r020.ITEM_REMOTE_ID_COLUMN);
                    int iT6 = iyi.t(ufuVarI1, "itemLocalId");
                    int iT7 = iyi.t(ufuVarI1, "sortOrder");
                    int iT8 = iyi.t(ufuVarI1, "markedForSync");
                    int iT9 = iyi.t(ufuVarI1, r020.MARKED_FOR_DELETION_COLUMN);
                    int iT10 = iyi.t(ufuVarI1, "createdAt");
                    int iT11 = iyi.t(ufuVarI1, "updatedAt");
                    ArrayList arrayList6 = new ArrayList();
                    while (ufuVarI1.g1()) {
                        long j = ufuVarI1.getLong(iT);
                        Long lValueOf = ufuVarI1.isNull(iT2) ? null : Long.valueOf(ufuVarI1.getLong(iT2));
                        long j2 = ufuVarI1.getLong(iT3);
                        String strQ0 = ufuVarI1.Q0(iT4);
                        c120.a aVar2 = c120.Companion;
                        arrayList6.add(new r020(j, lValueOf, j2, aVar2.toListItemType(strQ0), ufuVarI1.isNull(iT5) ? null : Long.valueOf(ufuVarI1.getLong(iT5)), ufuVarI1.isNull(iT6) ? null : Long.valueOf(ufuVarI1.getLong(iT6)), ufuVarI1.getLong(iT7), ((int) ufuVarI1.getLong(iT8)) != 0, ((int) ufuVarI1.getLong(iT9)) != 0, aVar2.instantFromIsoDateTimeString(ufuVarI1.isNull(iT10) ? null : ufuVarI1.Q0(iT10)), aVar2.instantFromIsoDateTimeString(ufuVarI1.isNull(iT11) ? null : ufuVarI1.Q0(iT11))));
                        break;
                    }
                    return arrayList6;
                } finally {
                    ufuVarI1.close();
                }
            default:
                p530 p530Var = (p530) this.c;
                View view = (View) this.d;
                p530Var.a(view);
                return new o530(p530Var, view, b2);
        }
    }

    public /* synthetic */ um2(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
