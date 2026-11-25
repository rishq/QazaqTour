package defpackage;

import android.view.SurfaceView;
import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.qazaqtour.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailFragment;
import com.qazaqtour.growth.plus.upsell.ui.modular.ModularUpsellFragment;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.text.c;

/* JADX INFO: loaded from: classes6.dex */
public final class a6h implements Function0 {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ a6h(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        fsa fsaVar;
        Map mapB;
        smh smhVar;
        p52 p52VarA;
        ?? C;
        List<String> listAsList;
        kz2 kz2Var;
        String property;
        List listX;
        byte b = this.b;
        int length = 0;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new b6h((c6h) obj);
            case 1:
                return nie.t((k6h) obj, true);
            case 2:
                Map map = d5h.a;
                bns bnsVar = ((r6h) obj).d;
                qns qnsVar = bnsVar instanceof qns ? (qns) bnsVar : null;
                if (qnsVar == null || (smhVar = (smh) d5h.b.get(ckl.e(qnsVar.b.name()).b())) == null) {
                    fsaVar = null;
                } else {
                    evd evdVar = j2x.v;
                    evdVar.getClass();
                    fsaVar = new fsa(new jn4(evdVar.b(), evdVar.a.g()), ckl.e(smhVar.name()));
                }
                mapB = fsaVar != null ? rjk.b(new Pair(b5h.c, fsaVar)) : null;
                if (mapB != null) {
                    return mapB;
                }
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                return aaaVar;
            case 3:
                bns bnsVar2 = ((t6h) obj).d;
                if (bnsVar2 instanceof dns) {
                    Map map2 = d5h.a;
                    p52VarA = d5h.a(((dns) bnsVar2).a());
                } else if (bnsVar2 instanceof qns) {
                    Map map3 = d5h.a;
                    p52VarA = d5h.a(a.c(bnsVar2));
                } else {
                    p52VarA = null;
                }
                mapB = p52VarA != null ? rjk.b(new Pair(b5h.b, p52VarA)) : null;
                if (mapB != null) {
                    return mapB;
                }
                aaa aaaVar2 = aaa.b;
                aaaVar2.getClass();
                return aaaVar2;
            case 4:
                zah zahVar = (zah) obj;
                vei veiVarB = a.b();
                veiVarB.add(zahVar.a.getDescription());
                z5t z5tVar = zahVar.b;
                if (z5tVar != null) {
                    veiVarB.add("under-migration:" + z5tVar.getDescription());
                }
                for (Map.Entry entry : zahVar.c.entrySet()) {
                    veiVarB.add("@" + entry.getKey() + CoreConstants.COLON_CHAR + ((z5t) entry.getValue()).getDescription());
                }
                return (String[]) a.a(veiVarB).toArray(new String[0]);
            case 5:
                kbh kbhVar = (kbh) obj;
                gbh gbhVar = kbhVar.f;
                if (gbhVar == null) {
                    k530.h("JvmBuiltins instance has not been initialized properly");
                    return null;
                }
                ibh ibhVar = (ibh) gbhVar.invoke();
                kbhVar.f = null;
                return ibhVar;
            case 6:
                uch uchVar = (uch) obj;
                qxh qxhVar = uchVar.c;
                Collection collectionValues = ((Map) bb20.V(qxhVar.k, qxh.o[0])).values();
                ArrayList arrayList = new ArrayList();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    y79 y79VarA = ((r79) ((b00) uchVar.b.b).d).a(qxhVar, (jos) it.next());
                    if (y79VarA != null) {
                        arrayList.add(y79VarA);
                    }
                }
                return (kuk[]) vbh.T(arrayList).toArray(new kuk[0]);
            case 7:
                sfh sfhVar = (sfh) obj;
                jos josVarB = sfhVar.b();
                if (josVarB == null) {
                    return juk.b;
                }
                Class cls = josVarB.a;
                mos mosVar = sfhVar.a;
                dgh dghVar = bfh.b[0];
                Object objInvoke = mosVar.invoke();
                objInvoke.getClass();
                c9j c9jVar = ((neu) objInvoke).b;
                r79 r79Var = (r79) c9jVar.c;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c9jVar.e;
                jn4 jn4VarA = zms.a(cls);
                Object obj2 = concurrentHashMap.get(jn4VarA);
                if (obj2 == null) {
                    evd evdVar2 = zms.a(cls).a;
                    k3g k3gVar = josVarB.b;
                    blh blhVar = (blh) k3gVar.d;
                    blh blhVar2 = blh.MULTIFILE_CLASS;
                    if (blhVar == blhVar2) {
                        String[] strArr = (String[]) k3gVar.f;
                        if (blhVar != blhVar2) {
                            strArr = null;
                        }
                        if (strArr != null) {
                            listAsList = Arrays.asList(strArr);
                            listAsList.getClass();
                        } else {
                            listAsList = null;
                        }
                        if (listAsList == null) {
                            listAsList = y9a.b;
                        }
                        C = new ArrayList();
                        for (String str : listAsList) {
                            if (str == null) {
                                wbh.a(0);
                                throw null;
                            }
                            evd evdVar3 = new evd(str.replace('/', CoreConstants.DOT));
                            jn4 jn4Var = new jn4(evdVar3.b(), evdVar3.a.g());
                            lns lnsVar = (lns) c9jVar.d;
                            r79Var.c().c.getClass();
                            jos josVarA = dl5.A(lnsVar, jn4Var, b3l.g);
                            if (josVarA != null) {
                                C.add(josVarA);
                            }
                        }
                    } else {
                        C = a.c(josVarB);
                    }
                    baa baaVar = new baa(r79Var.c().b, evdVar2);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = ((Iterable) C).iterator();
                    while (it2.hasNext()) {
                        y79 y79VarA2 = r79Var.a(baaVar, (jos) it2.next());
                        if (y79VarA2 != null) {
                            arrayList2.add(y79VarA2);
                        }
                    }
                    kuk kukVarG = oo3.G("package " + evdVar2 + " (" + josVarB + CoreConstants.RIGHT_PARENTHESIS_CHAR, CollectionsKt.M0(arrayList2));
                    Object objPutIfAbsent = concurrentHashMap.putIfAbsent(jn4VarA, kukVarG);
                    obj2 = objPutIfAbsent == null ? kukVarG : objPutIfAbsent;
                }
                obj2.getClass();
                return (kuk) obj2;
            case 8:
                return new tlh((ulh) obj);
            case 9:
                return new vlh((wlh) obj);
            case 10:
                return new xlh((ylh) obj);
            case 11:
                cmh cmhVar = (cmh) obj;
                plh plhVar = cmhVar.b;
                if ((plhVar.B() instanceof tfh) || fos.I(plhVar)) {
                    return (Type) plhVar.v().a().get(cmhVar.d);
                }
                StringBuilder sb = new StringBuilder("Only constructors and top-level callables are supported for now: ");
                sb.append(plhVar.B());
                ktg.m(sb, plhVar.getName(), cmhVar.f);
                return null;
            case 12:
                return d0f.I((fmh) obj, true);
            case 13:
                return new pmh((qmh) obj);
            case 14:
                return (SurfaceView) ((nqw) ((xtx) obj).c).getValue();
            case 15:
                ((wxh) obj).o.g.getClass();
                return null;
            case 16:
                zmh zmhVar = (zmh) ((j2i) obj).d.invoke();
                zmhVar.getClass();
                return (vmh) zmhVar;
            case 17:
                ll20 viewModelStore = ((MapLayerMenuSheetFragment) obj).getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            case 18:
                ll20 viewModelStore2 = ((ModularUpsellFragment) obj).getViewModelStore();
                viewModelStore2.getClass();
                return viewModelStore2;
            case 19:
                tfg tfgVar = ((plm) obj).i.a;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, tfgVar));
                for (vie vieVar : tfgVar.b) {
                    arrayList3.add(new l010(vieVar.b, vieVar.c));
                }
                return new k010(arrayList3);
            case 20:
                Function0 function0 = ((s0n) obj).c;
                if (function0 != null) {
                    return (List) function0.invoke();
                }
                return null;
            case 21:
                ((n7h) obj).a(null);
                return Unit.a;
            case 22:
                ll20 viewModelStore3 = ((RecordingDetailFragment) obj).getViewModelStore();
                viewModelStore3.getClass();
                return viewModelStore3;
            case 23:
                hos hosVar = (hos) obj;
                if (fos.F(hosVar.d())) {
                    if (!(hosVar instanceof cmh)) {
                        return y9a.b;
                    }
                    cmh cmhVar2 = (cmh) hosVar;
                    ArrayList arrayList4 = cmhVar2.c.e;
                    ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        arrayList5.add(wv7.K((cjh) it3.next(), zms.d(cmhVar2.b.B().s())));
                    }
                    return arrayList5;
                }
                Member memberB = hosVar.d().v().b();
                if (memberB instanceof Method) {
                    kz2Var = new kz2((Executable) memberB, hosVar.getIndex() + (Modifier.isStatic(((Method) memberB).getModifiers()) ? 0 : -1), (byte) 4);
                } else {
                    if (!(memberB instanceof Constructor)) {
                        ktg.o(memberB, "Unsupported parameter owner: ");
                        return null;
                    }
                    Constructor constructor = (Constructor) memberB;
                    Class declaringClass = constructor.getDeclaringClass();
                    declaringClass.getClass();
                    if (tos.a.b(declaringClass).g() && (property = System.getProperty("java.version")) != null && c.t(property, "1.", false)) {
                        length = -1;
                    } else if (constructor.getDeclaringClass().isEnum()) {
                        length = (constructor.getParameterAnnotations().length - constructor.getParameterTypes().length) + 2;
                    }
                    kz2Var = new kz2((Executable) memberB, hosVar.getIndex() + length, (byte) 4);
                }
                int i = kz2Var.c;
                Executable executable = (Executable) kz2Var.d;
                if (executable instanceof Method) {
                    Annotation[] annotationArr = ((Method) executable).getParameterAnnotations()[i];
                    annotationArr.getClass();
                    listX = w52.X(annotationArr);
                } else if (executable instanceof Constructor) {
                    Annotation[] annotationArr2 = ((Constructor) executable).getParameterAnnotations()[i];
                    annotationArr2.getClass();
                    listX = w52.X(annotationArr2);
                } else {
                    listX = y9a.b;
                }
                return xa20.t(listX);
            case 24:
                return (kuk) ((hxu) obj).b.invoke(bnh.k);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return zti.S(((r2x) obj).a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new m410(((m410) obj).a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                unx unxVar = (unx) obj;
                return unxVar.i(rzi.L(unxVar.b, null, 3));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return oua.c(mua.CANNOT_COMPUTE_ERASED_BOUND, ((s39) obj).toString());
            default:
                return Float.valueOf(((rkj) obj).f());
        }
    }

    public /* synthetic */ a6h(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj2;
    }
}
