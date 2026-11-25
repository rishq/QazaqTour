package defpackage;

import android.os.Bundle;
import com.qazaqtour.invalid.localmunity.feed.review.AddOrEditReviewBottomSheet;
import com.qazaqtour.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e6 implements Function0 {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ e6(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String string;
        int iHashCode;
        ?? arrayList;
        byte b = this.b;
        int iHashCode2 = 0;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new g6(((h6) obj).a());
            case 1:
                StringBuilder sb = new StringBuilder("Scope for type parameter ");
                i6 i6Var = (i6) obj;
                sb.append(((ckl) i6Var.d).b());
                return b3j.w(((k6) i6Var.c).getUpperBounds(), sb.toString());
            case 2:
                Bundle arguments = ((AddOrEditReviewBottomSheet) obj).getArguments();
                if (arguments != null && (string = arguments.getString("AddReviewBottomSheet.feed_post_remote_id_key")) != null) {
                    return new vzs(string);
                }
                k530.f("Feed post remote ID must be present");
                return null;
            case 3:
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof boolean[]) {
                        iHashCode = Arrays.hashCode((boolean[]) value);
                    } else if (value instanceof char[]) {
                        iHashCode = Arrays.hashCode((char[]) value);
                    } else if (value instanceof byte[]) {
                        iHashCode = Arrays.hashCode((byte[]) value);
                    } else if (value instanceof short[]) {
                        iHashCode = Arrays.hashCode((short[]) value);
                    } else if (value instanceof int[]) {
                        iHashCode = Arrays.hashCode((int[]) value);
                    } else if (value instanceof float[]) {
                        iHashCode = Arrays.hashCode((float[]) value);
                    } else if (value instanceof long[]) {
                        iHashCode = Arrays.hashCode((long[]) value);
                    } else if (value instanceof double[]) {
                        iHashCode = Arrays.hashCode((double[]) value);
                    } else {
                        iHashCode = value instanceof Object[] ? Arrays.hashCode((Object[]) value) : value.hashCode();
                    }
                    iHashCode2 += iHashCode ^ (str.hashCode() * ModuleDescriptor.MODULE_VERSION);
                }
                return Integer.valueOf(iHashCode2);
            case 4:
                no3 no3Var = (no3) obj;
                return no3Var.a.j(no3Var.b).H();
            case 5:
                vmh vmhVarB = ((c410) obj).b();
                vmhVarB.getClass();
                return vmhVarB;
            case 6:
                ((tu4) obj).invoke();
                return Unit.a;
            case 7:
                ll20 viewModelStore = ((CommunityFeedPagesFragment) obj).getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            case 8:
                ll20 viewModelStore2 = ((ContentListFragment) obj).getViewModelStore();
                viewModelStore2.getClass();
                return viewModelStore2;
            case 9:
                return (Class) obj;
            case 10:
                Object obj2 = ((els) obj).b;
                if (obj2 != null) {
                    return (kcw) obj2;
                }
                Intrinsics.l("result");
                throw null;
            case 11:
                mos mosVar = ((p3) obj).b;
                Type type = mosVar != null ? (Type) mosVar.invoke() : null;
                type.getClass();
                return zms.c(type);
            case 12:
                return new x49((y49) obj);
            case 13:
                return new z49((a59) obj);
            case 14:
                return new b59((c59) obj);
            case 15:
                return new d59((e59) obj);
            case 16:
                return new x59((y59) obj);
            case 17:
                t69 t69Var = ((p69) obj).a;
                t69 t69Var2 = new t69();
                u04 u04Var = t69Var.s;
                dgh[] dghVarArr = t69.Z;
                Boolean bool = (Boolean) u04Var.getValue(t69Var, dghVarArr[17]);
                bool.booleanValue();
                t69Var2.s.setValue(t69Var2, dghVarArr[17], bool);
                t69Var2.O.setValue(t69Var2, dghVarArr[39], Boolean.valueOf(t69Var.m()));
                ag1 ag1VarE = t69Var.e();
                ag1VarE.getClass();
                t69Var2.N.setValue(t69Var2, dghVarArr[38], ag1VarE);
                t69Var2.M.setValue(t69Var2, dghVarArr[37], (Function1) t69Var.M.getValue(t69Var, dghVarArr[37]));
                t69Var2.X.setValue(t69Var2, dghVarArr[48], Boolean.valueOf(t69Var.n()));
                Boolean bool2 = (Boolean) t69Var.i.getValue(t69Var, dghVarArr[7]);
                bool2.booleanValue();
                t69Var2.i.setValue(t69Var2, dghVarArr[7], bool2);
                t69Var2.k(t69Var.o());
                t69Var2.h(t69Var.p());
                t69Var2.z.setValue(t69Var2, dghVarArr[24], t69Var.q());
                Boolean bool3 = (Boolean) t69Var.J.getValue(t69Var, dghVarArr[34]);
                bool3.booleanValue();
                t69Var2.J.setValue(t69Var2, dghVarArr[34], bool3);
                t69Var2.m.setValue(t69Var2, dghVarArr[11], Boolean.valueOf(t69Var.r()));
                Set set = (Set) t69Var.K.getValue(t69Var, dghVarArr[35]);
                set.getClass();
                t69Var2.K.setValue(t69Var2, dghVarArr[35], set);
                t69Var2.F(t69Var.s());
                t69Var2.T.setValue(t69Var2, dghVarArr[44], Boolean.valueOf(t69Var.t()));
                Boolean bool4 = (Boolean) t69Var.u.getValue(t69Var, dghVarArr[19]);
                bool4.booleanValue();
                t69Var2.u.setValue(t69Var2, dghVarArr[19], bool4);
                Boolean bool5 = (Boolean) t69Var.Y.getValue(t69Var, dghVarArr[49]);
                bool5.booleanValue();
                t69Var2.Y.setValue(t69Var2, dghVarArr[49], bool5);
                t69Var2.f(t69Var.u());
                Boolean bool6 = (Boolean) t69Var.n.getValue(t69Var, dghVarArr[12]);
                bool6.booleanValue();
                t69Var2.n.setValue(t69Var2, dghVarArr[12], bool6);
                nqo nqoVarV = t69Var.v();
                nqoVarV.getClass();
                t69Var2.B.setValue(t69Var2, dghVarArr[26], nqoVarV);
                t69Var2.j((h3p) t69Var.E.getValue(t69Var, dghVarArr[29]));
                Boolean bool7 = (Boolean) t69Var.U.getValue(t69Var, dghVarArr[45]);
                bool7.booleanValue();
                t69Var2.U.setValue(t69Var2, dghVarArr[45], bool7);
                Boolean bool8 = (Boolean) t69Var.W.getValue(t69Var, dghVarArr[47]);
                bool8.booleanValue();
                t69Var2.W.setValue(t69Var2, dghVarArr[47], bool8);
                bkr bkrVarW = t69Var.w();
                bkrVarW.getClass();
                t69Var2.H.setValue(t69Var2, dghVarArr[32], bkrVarW);
                t69Var2.v.setValue(t69Var2, dghVarArr[20], (Function1) t69Var.v.getValue(t69Var, dghVarArr[20]));
                t69Var2.d(((Boolean) t69Var.F.getValue(t69Var, dghVarArr[30])).booleanValue());
                Boolean bool9 = (Boolean) t69Var.S.getValue(t69Var, dghVarArr[43]);
                bool9.booleanValue();
                t69Var2.S.setValue(t69Var2, dghVarArr[43], bool9);
                t69Var2.i(((Boolean) t69Var.G.getValue(t69Var, dghVarArr[31])).booleanValue());
                Boolean bool10 = (Boolean) t69Var.q.getValue(t69Var, dghVarArr[15]);
                bool10.booleanValue();
                t69Var2.q.setValue(t69Var2, dghVarArr[15], bool10);
                Boolean bool11 = (Boolean) t69Var.P.getValue(t69Var, dghVarArr[40]);
                bool11.booleanValue();
                t69Var2.P.setValue(t69Var2, dghVarArr[40], bool11);
                Boolean bool12 = (Boolean) t69Var.I.getValue(t69Var, dghVarArr[33]);
                bool12.booleanValue();
                t69Var2.I.setValue(t69Var2, dghVarArr[33], bool12);
                Boolean bool13 = (Boolean) t69Var.p.getValue(t69Var, dghVarArr[14]);
                bool13.booleanValue();
                t69Var2.p.setValue(t69Var2, dghVarArr[14], bool13);
                t69Var2.o.setValue(t69Var2, dghVarArr[13], Boolean.valueOf(t69Var.x()));
                Boolean bool14 = (Boolean) t69Var.V.getValue(t69Var, dghVarArr[46]);
                bool14.getClass();
                t69Var2.V.setValue(t69Var2, dghVarArr[46], bool14);
                Boolean bool15 = (Boolean) t69Var.r.getValue(t69Var, dghVarArr[16]);
                bool15.booleanValue();
                t69Var2.r.setValue(t69Var2, dghVarArr[16], bool15);
                Boolean bool16 = (Boolean) t69Var.R.getValue(t69Var, dghVarArr[42]);
                bool16.booleanValue();
                t69Var2.R.setValue(t69Var2, dghVarArr[42], bool16);
                Boolean bool17 = (Boolean) t69Var.Q.getValue(t69Var, dghVarArr[41]);
                bool17.booleanValue();
                t69Var2.Q.setValue(t69Var2, dghVarArr[41], bool17);
                t69Var2.A.setValue(t69Var2, dghVarArr[25], Boolean.valueOf(t69Var.y()));
                t69Var2.g.setValue(t69Var2, dghVarArr[5], Boolean.valueOf(t69Var.z()));
                t69Var2.a(t69Var.A());
                t69Var2.g(t69Var.B());
                Function1 function1 = (Function1) t69Var.y.getValue(t69Var, dghVarArr[23]);
                function1.getClass();
                t69Var2.y.setValue(t69Var2, dghVarArr[23], function1);
                Boolean bool18 = (Boolean) t69Var.t.getValue(t69Var, dghVarArr[18]);
                bool18.booleanValue();
                t69Var2.t.setValue(t69Var2, dghVarArr[18], bool18);
                Boolean bool19 = (Boolean) t69Var.k.getValue(t69Var, dghVarArr[9]);
                bool19.booleanValue();
                t69Var2.k.setValue(t69Var2, dghVarArr[9], bool19);
                k69 k69VarC = t69Var.C();
                k69VarC.getClass();
                t69Var2.C.setValue(t69Var2, dghVarArr[27], k69VarC);
                t69Var2.j.setValue(t69Var2, dghVarArr[8], Boolean.valueOf(t69Var.D()));
                t69Var2.b(((Boolean) t69Var.c.getValue(t69Var, dghVarArr[1])).booleanValue());
                Boolean bool20 = (Boolean) t69Var.d.getValue(t69Var, dghVarArr[2]);
                bool20.booleanValue();
                t69Var2.d.setValue(t69Var2, dghVarArr[2], bool20);
                Boolean bool21 = (Boolean) t69Var.l.getValue(t69Var, dghVarArr[10]);
                bool21.booleanValue();
                t69Var2.l.setValue(t69Var2, dghVarArr[10], bool21);
                t69Var2.c(((Boolean) t69Var.x.getValue(t69Var, dghVarArr[22])).booleanValue());
                t69Var2.l(t69Var.E());
                p69 p69Var = p69.c;
                t69Var2.F(nuv.h(t69Var2.s(), iz4.j(j2x.p, j2x.q)));
                Unit unit = Unit.a;
                t69Var2.a = true;
                return new p69(t69Var2);
            case 18:
                g69 g69Var = g69.m;
                kuk.a.getClass();
                return ((k79) obj).i(g69Var, x4h.y, y3n.WHEN_GET_ALL_DESCRIPTORS);
            case 19:
                HashSet hashSet = new HashSet();
                n79 n79Var = (n79) ((q3y) obj).e;
                l79 l79Var = n79Var.o;
                iu iuVar = n79Var.m;
                flr flrVar = n79Var.f;
                Iterator it = l79Var.c().iterator();
                while (it.hasNext()) {
                    for (eh8 eh8Var : rzi.L(((vmh) it.next()).w(), null, 3)) {
                        if ((eh8Var instanceof gcw) || (eh8Var instanceof ekr)) {
                            hashSet.add(((fw3) eh8Var).getName());
                        }
                    }
                }
                List list = flrVar.r;
                list.getClass();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    hashSet.add(szr.y((dkl) iuVar.b, ((xlr) it2.next()).g));
                }
                List list2 = flrVar.s;
                list2.getClass();
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    hashSet.add(szr.y((dkl) iuVar.b, ((emr) it3.next()).g));
                }
                return nuv.h(hashSet, hashSet);
            case 20:
                w79 w79Var = (w79) obj;
                Set setN = w79Var.n();
                if (setN == null) {
                    return null;
                }
                return nuv.h(nuv.h(w79Var.m(), w79Var.c.c.keySet()), setN);
            case 21:
                Set setKeySet = ((LinkedHashMap) ((yo3) obj).k.e).keySet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : setKeySet) {
                    jn4 jn4Var = (jn4) obj3;
                    if (!jn4Var.g() && !hn4.c.contains(jn4Var)) {
                        arrayList2.add(obj3);
                    }
                }
                ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(((jn4) it4.next()).f());
                }
                return arrayList3;
            case 22:
                c89 c89Var = (c89) obj;
                iu iuVar2 = c89Var.m;
                return CollectionsKt.M0(((b79) iuVar2.a).e.i(c89Var.n, (dkl) iuVar2.b));
            case 23:
                csa csaVar = (csa) obj;
                HashSet hashSet2 = new HashSet();
                for (ckl cklVar : (Set) csaVar.e.j.invoke()) {
                    y3n y3nVar = y3n.FOR_NON_TRACKED_SCOPE;
                    hashSet2.addAll(csaVar.b(cklVar, y3nVar));
                    hashSet2.addAll(csaVar.d(cklVar, y3nVar));
                }
                return hashSet2;
            case 24:
                return (List) obj;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ArrayList arrayList4 = ((zce) obj).a;
                nhl nhlVar = new nhl(arrayList4.size());
                int size = arrayList4.size();
                while (iHashCode2 < size) {
                    mhh mhhVar = (mhh) arrayList4.get(iHashCode2);
                    Object obj4 = mhhVar.b;
                    int i = mhhVar.a;
                    rfl.a(nhlVar, obj4 != null ? new o8h(Integer.valueOf(i), mhhVar.b) : Integer.valueOf(i), mhhVar);
                    iHashCode2++;
                }
                return new rfl(nhlVar);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                a0f a0fVar = (a0f) obj;
                List listH = a0fVar.h();
                List list3 = listH;
                ArrayList arrayList5 = new ArrayList(3);
                l1 l1Var = a0fVar.b;
                Collection collectionC = l1Var.f().c();
                collectionC.getClass();
                ArrayList arrayList6 = new ArrayList();
                Iterator it5 = collectionC.iterator();
                while (it5.hasNext()) {
                    oz4.w(arrayList6, rzi.L(((vmh) it5.next()).w(), null, 3));
                }
                ArrayList arrayList7 = new ArrayList();
                for (Object obj5 : arrayList6) {
                    if (obj5 instanceof fw3) {
                        arrayList7.add(obj5);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj6 : arrayList7) {
                    ckl name = ((fw3) obj6).getName();
                    Object arrayList8 = linkedHashMap.get(name);
                    if (arrayList8 == null) {
                        arrayList8 = new ArrayList();
                        linkedHashMap.put(name, arrayList8);
                    }
                    ((List) arrayList8).add(obj6);
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    Object key = entry2.getKey();
                    key.getClass();
                    ckl cklVar2 = (ckl) key;
                    List list4 = (List) entry2.getValue();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Object obj7 : list4) {
                        Boolean boolValueOf = Boolean.valueOf(((fw3) obj7) instanceof q4e);
                        Object arrayList9 = linkedHashMap2.get(boolValueOf);
                        if (arrayList9 == null) {
                            arrayList9 = new ArrayList();
                            linkedHashMap2.put(boolValueOf, arrayList9);
                        }
                        ((List) arrayList9).add(obj7);
                    }
                    for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                        boolean zBooleanValue = ((Boolean) entry3.getKey()).booleanValue();
                        List list5 = (List) entry3.getValue();
                        rqo rqoVar = rqo.c;
                        List list6 = list5;
                        if (zBooleanValue) {
                            arrayList = new ArrayList();
                            for (Object obj8 : listH) {
                                if (Intrinsics.f(((fh8) ((q4e) obj8)).getName(), cklVar2)) {
                                    arrayList.add(obj8);
                                }
                            }
                        } else {
                            arrayList = y9a.b;
                        }
                        rqoVar.h(cklVar2, list6, (Collection) arrayList, l1Var, new zze(arrayList5, a0fVar));
                    }
                }
                return CollectionsKt.s0(list3, a930.w(arrayList5));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Boolean.valueOf(((AtomicBoolean) ((c9j) obj).e).get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Type genericReturnType = ((z4h) obj).c.getGenericReturnType();
                genericReturnType.getClass();
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                return ml6.P(genericReturnType, aaaVar, s310.NOT_NULL, true, false, null, 24);
            default:
                z5h z5hVar = (z5h) obj;
                return ml6.Q(z5hVar.H(), z5hVar);
        }
    }
}
