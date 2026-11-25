package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.alltrails.alltrails.community.feedpages.CommunityFeedPagesFragment;
import com.alltrails.alltrails.ui.areas.AreaTrailListActivity;
import com.alltrails.alltrails.ui.authentication.AuthActivity;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.alltrails.alltrails.ui.guides.GuideActivity;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.homepage.hybrid.compose.ExploreFragment;
import com.alltrails.crop.recording.ui.CropRecordingActivity;
import com.alltrails.custom.route.details.ui.CustomRouteDetailsActivity;
import com.alltrails.inspiration.content.ui.InspirationalContentActivity;
import com.alltrails.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.alltrails.shared.custom.route.gallery.ui.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: loaded from: classes4.dex */
public final class x5 implements Function0 {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public x5(s4e s4eVar, m410 m410Var) {
        this.b = (byte) 24;
        this.d = s4eVar;
        this.c = m410Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IOException {
        KTypeProjection kTypeProjectionA;
        KTypeProjection kTypeProjection;
        byte b = 0;
        byte b2 = 3;
        byte b3 = 2;
        byte b4 = 1;
        switch (this.b) {
            case 0:
                List list = (List) this.c;
                keh kehVar = (keh) this.d;
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    zmh zmhVarW = kehVar.W((zmh) it.next());
                    if (zmhVarW != null) {
                        arrayList.add(zmhVarW);
                    }
                }
                return arrayList;
            case 1:
                ((Function1) this.c).invoke(((zdv) this.d).b);
                return Unit.a;
            case 2:
                Class cls = (Class) this.c;
                Map map = (Map) this.d;
                StringBuilder sb = new StringBuilder();
                sb.append('@');
                sb.append(cls.getCanonicalName());
                CollectionsKt.a0(map.entrySet(), sb, ", ", "(", ")", f6.d, 48);
                return sb.toString();
            case 3:
                ll20 viewModelStore = ((AreaTrailListActivity) this.c).getViewModelStore();
                viewModelStore.getClass();
                AreaTrailListActivity areaTrailListActivity = (AreaTrailListActivity) this.d;
                aqu aquVar = areaTrailListActivity.q;
                if (aquVar == null) {
                    Intrinsics.l("savedStateViewModelFactory");
                    throw null;
                }
                zpu zpuVar = new zpu(areaTrailListActivity, areaTrailListActivity.getIntent().getExtras(), aquVar);
                fw6 fw6Var = fw6.b;
                return euw.m(cy3.e(fw6Var, viewModelStore, zpuVar, fw6Var), tos.a.b(a42.class));
            case 4:
                AuthActivity authActivity = (AuthActivity) this.c;
                ll20 viewModelStore2 = authActivity.getViewModelStore();
                viewModelStore2.getClass();
                qf2 qf2Var = new qf2(authActivity, (AuthActivity) this.d, b);
                fw6 fw6Var2 = fw6.b;
                fw6Var2.getClass();
                return euw.m(new euw(viewModelStore2, qf2Var, fw6Var2), tos.a.b(dm2.class));
            case 5:
                Function2 function2 = (Function2) this.c;
                ca4 ca4Var = (ca4) this.d;
                function2.invoke(ca4Var.d, ca4Var.e);
                return Unit.a;
            case 6:
                return new qf2((CommunityFeedPagesFragment) this.c, (CommunityFeedPagesFragment) this.d, b4);
            case 7:
                a4e a4eVar = (a4e) this.c;
                ln5 ln5Var = ((xn5) this.d).b;
                a4eVar.invoke(ln5Var != null ? ln5Var.d : null, null, null, null);
                return Unit.a;
            case 8:
                return new qf2((ContentListFragment) this.c, (ContentListFragment) this.d, b3);
            case 9:
                opv opvVar = (opv) this.c;
                zg1 annotations = ((on4) this.d).getAnnotations();
                opvVar.getClass();
                annotations.getClass();
                return a1.b((ug1) ((b00) opvVar.b).j, (d7h) ((xvh) opvVar.d).getValue(), annotations);
            case 10:
                opv opvVar2 = (opv) this.c;
                zg1 zg1Var = (zg1) this.d;
                opvVar2.getClass();
                zg1Var.getClass();
                return a1.b((ug1) ((b00) opvVar2.b).j, (d7h) ((xvh) opvVar2.d).getValue(), zg1Var);
            case 11:
                nkh nkhVar = (nkh) this.c;
                ClassLoader classLoader = (ClassLoader) this.d;
                nkhVar.getClass();
                ArrayList arrayList2 = uwm.A(nkhVar).b;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    evd evdVarA = wv7.M(((cjh) obj).a).a();
                    evd evdVar = cbh.a;
                    evdVarA.getClass();
                    if (!evdVarA.equals(bbh.q) && !evdVarA.b().equals(c2x.f)) {
                        arrayList3.add(obj);
                    }
                }
                ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(wv7.K((cjh) it2.next(), classLoader));
                }
                return arrayList4;
            case 12:
                ll20 viewModelStore3 = ((CropRecordingActivity) this.c).getViewModelStore();
                viewModelStore3.getClass();
                CropRecordingActivity cropRecordingActivity = (CropRecordingActivity) this.d;
                aqu aquVar2 = cropRecordingActivity.d;
                if (aquVar2 == null) {
                    Intrinsics.l("savedStateHandleViewModelFactory");
                    throw null;
                }
                zpu zpuVar2 = new zpu(cropRecordingActivity, cropRecordingActivity.getIntent().getExtras(), aquVar2);
                fw6 fw6Var3 = fw6.b;
                return euw.m(cy3.e(fw6Var3, viewModelStore3, zpuVar2, fw6Var3), tos.a.b(uad.class));
            case 13:
                ll20 viewModelStore4 = ((CustomRouteDetailsActivity) this.c).getViewModelStore();
                viewModelStore4.getClass();
                CustomRouteDetailsActivity customRouteDetailsActivity = (CustomRouteDetailsActivity) this.d;
                aqu aquVar3 = customRouteDetailsActivity.c;
                if (aquVar3 == null) {
                    Intrinsics.l("savedStateFactory");
                    throw null;
                }
                zpu zpuVar3 = new zpu(customRouteDetailsActivity, customRouteDetailsActivity.getIntent().getExtras(), aquVar3);
                fw6 fw6Var4 = fw6.b;
                return euw.m(cy3.e(fw6Var4, viewModelStore4, zpuVar3, fw6Var4), tos.a.b(ka7.class));
            case 14:
                ((t77) this.c).r0(((l77) this.d).d);
                return Unit.a;
            case 15:
                ((Function1) this.c).invoke(((uhl) this.d).getValue());
                return Unit.a;
            case 16:
                ll20 viewModelStore5 = ((CustomRoutePhotoTourActivity) this.c).getViewModelStore();
                viewModelStore5.getClass();
                CustomRoutePhotoTourActivity customRoutePhotoTourActivity = (CustomRoutePhotoTourActivity) this.d;
                aqu aquVar4 = customRoutePhotoTourActivity.d;
                if (aquVar4 == null) {
                    Intrinsics.l("savedStateFactory");
                    throw null;
                }
                zpu zpuVar4 = new zpu(customRoutePhotoTourActivity, customRoutePhotoTourActivity.getIntent().getExtras(), aquVar4);
                fw6 fw6Var5 = fw6.b;
                return euw.m(cy3.e(fw6Var5, viewModelStore5, zpuVar4, fw6Var5), tos.a.b(b.class));
            case 17:
                t49 t49Var = (t49) this.c;
                beh behVar = (beh) this.d;
                List typeParameters = t49Var.I().getTypeParameters();
                typeParameters.getClass();
                List<t310> list2 = typeParameters;
                ArrayList<jgh> arrayList5 = new ArrayList(jz4.q(10, list2));
                for (t310 t310Var : list2) {
                    dos dosVarU = fos.U(t49Var);
                    t310Var.getClass();
                    arrayList5.add(new jgh(dosVarU, t310Var));
                }
                pgh pghVarB = behVar.b(t49Var.getName(), arrayList5);
                for (jgh jghVar : arrayList5) {
                    List upperBounds = jghVar.getUpperBounds();
                    ArrayList arrayList6 = new ArrayList(jz4.q(10, upperBounds));
                    Iterator it3 = upperBounds.iterator();
                    while (it3.hasNext()) {
                        arrayList6.add(pghVarB.c((fgh) it3.next(), t49Var.getName()));
                    }
                    jghVar.h = arrayList6;
                }
                return arrayList5;
            case 18:
                w49 w49Var = (w49) this.c;
                String str = (String) this.d;
                cfh cfhVar = w49Var.i;
                String str2 = w49Var.j;
                cfhVar.getClass();
                str.getClass();
                str2.getClass();
                Collection collectionM0 = str.equals("<init>") ? CollectionsKt.M0(cfhVar.O()) : cfhVar.Q(ckl.e(str));
                ArrayList arrayList7 = new ArrayList();
                for (Object obj2 : collectionM0) {
                    if (Intrinsics.f(peu.c((q4e) obj2).t(), str2)) {
                        arrayList7.add(obj2);
                    }
                }
                if (arrayList7.size() == 1) {
                    return (q4e) CollectionsKt.x0(arrayList7);
                }
                String strB0 = CollectionsKt.b0(collectionM0, "\n", null, null, x4h.j, 30);
                StringBuilder sbW = rr4.w("Function '", str, "' (JVM signature: ", str2, ") not resolved in ");
                sbW.append(cfhVar);
                sbW.append(CoreConstants.COLON_CHAR);
                sbW.append(strB0.length() == 0 ? " no members found" : "\n".concat(strB0));
                throw new zo6(sbW.toString());
            case 19:
                b69 b69Var = (b69) this.c;
                Function0 function0 = (Function0) this.d;
                List listR = b69Var.c.R();
                if (listR.isEmpty()) {
                    return y9a.b;
                }
                List list3 = listR;
                ArrayList arrayList8 = new ArrayList(jz4.q(10, list3));
                int i = 0;
                for (Object obj3 : list3) {
                    int i2 = i + 1;
                    if (i < 0) {
                        iz4.p();
                        throw null;
                    }
                    c410 c410Var = (c410) obj3;
                    e01 e01Var = function0 == null ? null : new e01(new z59(b69Var, b3), i, b4);
                    if (c410Var.c()) {
                        KTypeProjection.c.getClass();
                        kTypeProjectionA = KTypeProjection.d;
                    } else {
                        vmh vmhVarB = c410Var.b();
                        vmhVarB.getClass();
                        b69 b69Var2 = new b69(vmhVarB, e01Var, false);
                        int i3 = a69.a[c410Var.a().ordinal()];
                        if (i3 != 1) {
                            if (i3 == 2) {
                                KTypeProjection.c.getClass();
                                kTypeProjection = new KTypeProjection(b69Var2, rgh.IN);
                            } else {
                                if (i3 != 3) {
                                    k530.a();
                                    return null;
                                }
                                KTypeProjection.c.getClass();
                                kTypeProjection = new KTypeProjection(b69Var2, rgh.OUT);
                            }
                            kTypeProjectionA = kTypeProjection;
                        } else {
                            KTypeProjection.c.getClass();
                            kTypeProjectionA = mgh.a(b69Var2);
                        }
                    }
                    arrayList8.add(kTypeProjectionA);
                    i = i2;
                }
                return arrayList8;
            case 20:
                n79 n79Var = (n79) this.c;
                return CollectionsKt.M0(((b79) n79Var.m.a).e.d(n79Var.v, (slr) this.d));
            case 21:
                return new qf2((ExploreFragment) this.c, (ExploreFragment) this.d, b2);
            case 22:
                ((Function1) this.c).invoke((olb) this.d);
                return Unit.a;
            case 23:
                ((Function1) this.c).invoke(new fzc(((hzc) this.d).a()));
                return Unit.a;
            case 24:
                ymw ymwVar = new ymw();
                Iterator it4 = ((s4e) this.d).i().iterator();
                while (it4.hasNext()) {
                    ymwVar.add(((q4e) it4.next()).e((m410) this.c));
                }
                return ymwVar;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ll20 viewModelStore6 = ((GuideActivity) this.c).getViewModelStore();
                viewModelStore6.getClass();
                GuideActivity guideActivity = (GuideActivity) this.d;
                aqu aquVar5 = guideActivity.q;
                if (aquVar5 == null) {
                    Intrinsics.l("savedStateViewModelFactory");
                    throw null;
                }
                zpu zpuVar5 = new zpu(guideActivity, guideActivity.getIntent().getExtras(), aquVar5);
                fw6 fw6Var6 = fw6.b;
                return euw.m(cy3.e(fw6Var6, viewModelStore6, zpuVar5, fw6Var6), tos.a.b(idf.class));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Function1) this.c).invoke(new psf(((rsf) this.d).a));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                HomepageActivity homepageActivity = (HomepageActivity) this.c;
                int i4 = HomepageActivity.O1;
                swp swpVarX = homepageActivity.X();
                mwp mwpVar = (mwp) this.d;
                return Boolean.valueOf(swpVarX.j(mwpVar.a, mwpVar.b, true, homepageActivity.Y()));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ll20 viewModelStore7 = ((InspirationalContentActivity) this.c).getViewModelStore();
                viewModelStore7.getClass();
                InspirationalContentActivity inspirationalContentActivity = (InspirationalContentActivity) this.d;
                aqu aquVar6 = inspirationalContentActivity.c;
                if (aquVar6 == null) {
                    Intrinsics.l("savedStateViewModelFactory");
                    throw null;
                }
                zpu zpuVar6 = new zpu(inspirationalContentActivity, inspirationalContentActivity.getIntent().getExtras(), aquVar6);
                fw6 fw6Var7 = fw6.b;
                return euw.m(cy3.e(fw6Var7, viewModelStore7, zpuVar6, fw6Var7), tos.a.b(uqg.class));
            default:
                return ((aal) ((b00) ((opv) this.c).b).h).f.j(((a5h) this.d).a).H();
        }
    }

    public /* synthetic */ x5(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
