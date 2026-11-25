package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class apu extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ epu i;
    public final /* synthetic */ List j;
    public final /* synthetic */ String k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ apu(epu epuVar, List list, String str, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = epuVar;
        this.j = list;
        this.k = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new apu(this.i, this.j, this.k, continuation, (byte) 0);
            default:
                return new apu(this.i, this.j, this.k, continuation, (byte) 1);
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
        return ((apu) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        List listB0;
        Pair pair;
        Object obj2;
        j020 j020Var;
        String name;
        String str;
        byte b = this.h;
        String str2 = this.k;
        List list = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                list.getClass();
                str2.getClass();
                String strA = e5v.a(str2);
                if (strA.length() == 0) {
                    List list2 = list;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((d5v) it.next()).a);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : arrayList) {
                        if (((vou) obj3).b != null) {
                            arrayList2.add(obj3);
                        }
                    }
                    listB0 = CollectionsKt.F0(3, arrayList2);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj4 : list) {
                        d5v d5vVar = (d5v) obj4;
                        if (StringsKt.L(d5vVar.b, strA, false) || StringsKt.L(d5vVar.c, strA, false)) {
                            arrayList3.add(obj4);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        arrayList4.add(((d5v) it2.next()).a);
                    }
                    listB0 = CollectionsKt.B0(arrayList4, new y0o((byte) 25));
                }
                List<vou> list3 = listB0;
                ArrayList arrayList5 = new ArrayList(jz4.q(10, list3));
                for (vou vouVar : list3) {
                    gx8 gx8Var = gx8.C;
                    vouVar.getClass();
                    qou qouVar = vouVar.a;
                    pou pouVar = qouVar instanceof pou ? (pou) qouVar : null;
                    boolean z = (pouVar == null || (j020Var = pouVar.a) == null || !j020Var.h()) ? false : true;
                    if (qouVar != null) {
                        if (qouVar instanceof oou) {
                            Integer numValueOf = Integer.valueOf(R.string.saved_search_type_trail);
                            zfx.a.getClass();
                            mx8 mx8Var = mx8.a;
                            pair = new Pair(numValueOf, gx8Var);
                        } else if ((qouVar instanceof jou) || (qouVar instanceof lou) || (qouVar instanceof mou)) {
                            Integer numValueOf2 = Integer.valueOf(R.string.map);
                            zfx.a.getClass();
                            mx8 mx8Var2 = mx8.a;
                            pair = new Pair(numValueOf2, gx8Var);
                        } else if (qouVar instanceof pou) {
                            Integer numValueOf3 = Integer.valueOf(R.string.saved_search_type_list);
                            if (z) {
                                zfx.a.getClass();
                                mx8 mx8Var3 = mx8.a;
                                obj2 = fx8.i;
                            } else {
                                zfx.a.getClass();
                                mx8 mx8Var4 = mx8.a;
                                obj2 = ex8.j;
                            }
                            pair = new Pair(numValueOf3, obj2);
                        } else if (qouVar instanceof nou) {
                            Integer numValueOf4 = Integer.valueOf(R.string.saved_search_type_park);
                            zfx.a.getClass();
                            mx8 mx8Var5 = mx8.a;
                            pair = new Pair(numValueOf4, ex8.p);
                        } else if (qouVar instanceof kou) {
                            Integer numValueOf5 = Integer.valueOf(R.string.saved_search_type_area);
                            zfx.a.getClass();
                            mx8 mx8Var6 = mx8.a;
                            pair = new Pair(numValueOf5, gx8.g);
                        }
                        int iIntValue = ((Number) pair.b).intValue();
                        x8g x8gVar = (x8g) pair.c;
                        arrayList5.add(new you(qouVar.getId(), z ? new bpy(R.string.favorites) : dpy.f(qouVar.getName()), vouVar.c ? dpy.e(R.string.saved_search_download_type, new bpy(iIntValue)) : new bpy(iIntValue), x8gVar));
                    }
                    k530.a();
                    return null;
                }
                return new Pair(listB0, isg.c0(arrayList5));
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                list.getClass();
                str2.getClass();
                List list4 = list;
                ArrayList arrayList6 = new ArrayList();
                for (Object obj5 : list4) {
                    if (((vou) obj5).c) {
                        arrayList6.add(obj5);
                    }
                }
                ArrayList arrayList7 = new ArrayList(jz4.q(10, arrayList6));
                Iterator it3 = arrayList6.iterator();
                while (it3.hasNext()) {
                    arrayList7.add(((vou) it3.next()).a.getId());
                }
                Set setQ0 = CollectionsKt.Q0(arrayList7);
                List listB1 = CollectionsKt.B0(list4, new y0o((byte) 26));
                HashSet hashSet = new HashSet();
                ArrayList<vou> arrayList8 = new ArrayList();
                for (Object obj6 : listB1) {
                    if (hashSet.add(((vou) obj6).a.getId())) {
                        arrayList8.add(obj6);
                    }
                }
                ArrayList arrayList9 = new ArrayList(jz4.q(10, arrayList8));
                for (vou vouVar2 : arrayList8) {
                    qou qouVar2 = vouVar2.a;
                    if (qouVar2 instanceof pou) {
                        j020 j020Var2 = ((pou) qouVar2).a;
                        name = j020Var2.h() ? str2 : j020Var2.getName();
                    } else {
                        name = qouVar2.getName();
                    }
                    vou vouVar3 = new vou(qouVar2, vouVar2.b, setQ0.contains(qouVar2.getId()));
                    String strA2 = e5v.a(name);
                    if (qouVar2 instanceof nou) {
                        str = ((nou) qouVar2).c;
                    } else if (qouVar2 instanceof oou) {
                        str = ((oou) qouVar2).c;
                    } else if (qouVar2 instanceof jou) {
                        str = ((jou) qouVar2).d;
                    } else if (qouVar2 instanceof lou) {
                        str = ((lou) qouVar2).d;
                    } else {
                        str = qouVar2 instanceof mou ? ((mou) qouVar2).d : "";
                    }
                    arrayList9.add(new d5v(vouVar3, strA2, e5v.a(str)));
                }
                return arrayList9;
        }
    }
}
