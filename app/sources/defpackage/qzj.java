package defpackage;

import android.content.res.Resources;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.model.filter.Filter;
import com.alltrails.model.filter.FilterKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qzj implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ Resources d;

    public /* synthetic */ qzj(add addVar, Resources resources, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = resources;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        pzj pzjVar;
        List list;
        cpy bpyVar;
        cpy cpyVarE;
        int i;
        int i2;
        int i3;
        p9s p9sVar;
        cas casVar;
        byte b = this.b;
        Resources resources = this.d;
        add addVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof pzj) {
                    pzjVar = (pzj) continuation;
                    int i4 = pzjVar.i;
                    if ((i4 & Level.ALL_INT) != 0) {
                        pzjVar.i = i4 - Level.ALL_INT;
                    } else {
                        pzjVar = new pzj(this, continuation);
                    }
                } else {
                    pzjVar = new pzj(this, continuation);
                }
                Object obj2 = pzjVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i5 = pzjVar.i;
                if (i5 == 0) {
                    hzg.W(obj2);
                    afo afoVar = (afo) obj;
                    int i6 = afoVar.a;
                    Filter filter = afoVar.b;
                    List list2 = afoVar.c;
                    List list3 = afoVar.d;
                    boolean z = afoVar.e;
                    boolean z2 = afoVar.f;
                    boolean z3 = afoVar.g;
                    boolean z4 = FilterKt.appliedFilterCount(filter) > 0;
                    boolean z5 = !z2 && z3 && FilterKt.appliedFilterCount(filter) == 0;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list2) {
                        if (!((kw2) obj3).e().isEmpty()) {
                            arrayList.add(obj3);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        kw2 kw2Var = (kw2) it.next();
                        ArrayList<vzc> arrayListE = kw2Var.e();
                        ArrayList arrayList3 = new ArrayList();
                        for (vzc vzcVar : arrayListE) {
                            Iterator it2 = it;
                            if (kw2Var instanceof rj9) {
                                rj9 rj9Var = (rj9) kw2Var;
                                if (rj9Var.g) {
                                    Object objU = CollectionsKt.U(rj9Var.e());
                                    objU.getClass();
                                    int i7 = ((sj9) objU).d;
                                    if (i7 != 0) {
                                        i2 = 1;
                                        i3 = i7 != 1 ? (i7 - 1) * 20 : 10;
                                    } else {
                                        i2 = 1;
                                        i3 = 0;
                                    }
                                    apy apyVarF = dpy.f(String.valueOf(i3));
                                    cpy[] cpyVarArr = new cpy[i2];
                                    cpyVarArr[0] = apyVarF;
                                    cpyVarE = dpy.e(R.string.distance_away_pill_kilometers, cpyVarArr);
                                } else {
                                    Object objU2 = CollectionsKt.U(rj9Var.e());
                                    objU2.getClass();
                                    int i8 = ((sj9) objU2).d;
                                    if (i8 == 0) {
                                        i = 0;
                                    } else if (i8 != 1) {
                                        i = i8 != 2 ? (i8 - 2) * 20 : 10;
                                    } else {
                                        i = 5;
                                    }
                                    cpyVarE = dpy.e(R.string.distance_away_pill_miles, dpy.f(String.valueOf(i)));
                                }
                                list = list3;
                            } else if (kw2Var instanceof h0a) {
                                resources.getClass();
                                list = list3;
                                cpyVarE = dpy.e(R.string.collection_overfiltered_chip_elevation, new apy(new k0a(resources, ((h0a) kw2Var).g, (byte) 0).g((gxr) kw2Var)));
                            } else {
                                list = list3;
                                if (kw2Var instanceof w6i) {
                                    resources.getClass();
                                    cpyVarE = dpy.e(R.string.collection_overfiltered_chip_length, new apy(new k0a(resources, ((w6i) kw2Var).g, (byte) 2).g((gxr) kw2Var)));
                                } else {
                                    if (kw2Var instanceof zpf) {
                                        resources.getClass();
                                        bpyVar = dpy.e(R.string.collection_overfiltered_chip_highest_point, new apy(new k0a(resources, ((zpf) kw2Var).g, (byte) 1).g((gxr) kw2Var)));
                                    } else if (vzcVar instanceof fyr) {
                                        cpyVarE = dpy.e(R.string.collection_overfiltered_chip_rating, dpy.f(((fyr) vzcVar).c.toString()));
                                    } else {
                                        bpyVar = new bpy(vzcVar.a());
                                    }
                                    cpyVarE = bpyVar;
                                }
                            }
                            String strB = vzcVar.b();
                            strB.getClass();
                            arrayList3.add(new ezc(cpyVarE, strB));
                            it = it2;
                            list3 = list;
                        }
                        oz4.w(arrayList2, arrayList3);
                    }
                    List<String> list4 = list3;
                    ArrayList arrayList4 = new ArrayList(jz4.q(10, list4));
                    for (String str : list4) {
                        str.getClass();
                        arrayList4.add(new gzc(str));
                    }
                    bfo bfoVar = new bfo(z4, z, z5, new vyc(CollectionsKt.B0(CollectionsKt.s0(arrayList2, arrayList4), new lff((byte) 19))));
                    pzjVar.i = 1;
                    if (addVar.emit(bfoVar, pzjVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i5 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof p9s) {
                    p9sVar = (p9s) continuation;
                    int i9 = p9sVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        p9sVar.i = i9 - Level.ALL_INT;
                    } else {
                        p9sVar = new p9s(this, continuation);
                    }
                } else {
                    p9sVar = new p9s(this, continuation);
                }
                Object obj4 = p9sVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i10 = p9sVar.i;
                if (i10 == 0) {
                    hzg.W(obj4);
                    String string = resources.getString(((ecs) obj).k);
                    p9sVar.i = 1;
                    if (addVar.emit(string, p9sVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            default:
                if (continuation instanceof cas) {
                    casVar = (cas) continuation;
                    int i11 = casVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        casVar.i = i11 - Level.ALL_INT;
                    } else {
                        casVar = new cas(this, continuation);
                    }
                } else {
                    casVar = new cas(this, continuation);
                }
                Object obj5 = casVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i12 = casVar.i;
                if (i12 == 0) {
                    hzg.W(obj5);
                    String string2 = resources.getString(((ecs) obj).l.d);
                    casVar.i = 1;
                    if (addVar.emit(string2, casVar) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i12 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
        }
    }
}
