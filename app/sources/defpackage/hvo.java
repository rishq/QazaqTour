package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import androidx.media3.common.ParserException;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.navigator.listdetails.ListDetailsFragment;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class hvo {
    public static final gh5 a = new gh5(false, -1290742299, new if4(23));
    public static final gh5 b = new gh5(false, -653245840, new qh5(22));
    public static final gh5 c = new gh5(false, -1650090205, new hi5(4));
    public static final gh5 d = new gh5(false, 1682939981, new gi5(6));
    public static final gh5 e = new gh5(false, -1168624695, new qi5((byte) 2));
    public static final Object f = new Object();
    public static final Object g = new Object();
    public static final Object h = new Object();
    public static final Object i = new Object();
    public static final Object j = new Object();
    public static final i650 k = new i650(10);

    public static ArrayList A(ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        int childCount = viewGroup.getChildCount();
        if (childCount > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getVisibility() == 0) {
                    arrayList.add(childAt);
                }
                if (i3 >= childCount) {
                    break;
                }
                i2 = i3;
            }
        }
        return arrayList;
    }

    public static final o7l B(o7l o7lVar, Function1 function1) {
        return o7lVar.d(new qmd(new smd(function1)));
    }

    public static final void C(vb2 vb2Var, String str, List list) {
        List list2 = list;
        boolean z = list2 instanceof Collection;
        if (!z || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof String)) {
                    if (!z || !list2.isEmpty()) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (!(it2.next() instanceof Boolean)) {
                                if (!z || !list2.isEmpty()) {
                                    Iterator it3 = list2.iterator();
                                    while (it3.hasNext()) {
                                        if (!(it3.next() instanceof Long)) {
                                            if (!z || !list2.isEmpty()) {
                                                Iterator it4 = list2.iterator();
                                                while (it4.hasNext()) {
                                                    if (!(it4.next() instanceof Number)) {
                                                        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                                                        Iterator it5 = list2.iterator();
                                                        while (it5.hasNext()) {
                                                            Object next = it5.next();
                                                            arrayList.add(next != null ? next.toString() : null);
                                                        }
                                                        C(vb2Var, str, arrayList);
                                                        return;
                                                    }
                                                }
                                            }
                                            ArrayList<Number> arrayList2 = new ArrayList();
                                            for (Object obj : list2) {
                                                if (obj instanceof Number) {
                                                    arrayList2.add(obj);
                                                }
                                            }
                                            if (!arrayList2.isEmpty()) {
                                                for (Number number : arrayList2) {
                                                    double dDoubleValue = number.doubleValue();
                                                    if (Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue) || dDoubleValue != number.longValue()) {
                                                        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                                                        Iterator it6 = arrayList2.iterator();
                                                        while (it6.hasNext()) {
                                                            arrayList3.add(Double.valueOf(((Number) it6.next()).doubleValue()));
                                                        }
                                                        vb2Var.l(str, arrayList3);
                                                        return;
                                                    }
                                                }
                                            }
                                            ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList2));
                                            Iterator it7 = arrayList2.iterator();
                                            while (it7.hasNext()) {
                                                arrayList4.add(Long.valueOf(((Number) it7.next()).longValue()));
                                            }
                                            vb2Var.F(str, arrayList4);
                                            return;
                                        }
                                    }
                                }
                                list.getClass();
                                vb2Var.F(str, list);
                                return;
                            }
                        }
                    }
                    list.getClass();
                    vb2Var.B(str, list);
                    return;
                }
            }
        }
        list.getClass();
        vb2Var.D(str, list);
    }

    public static final double D(long j2, Long l) {
        vu9 vu9Var = wu9.c;
        return wu9.p(bb20.H0(j2 - (l != null ? l.longValue() : 0L), cv9.NANOSECONDS), cv9.SECONDS);
    }

    public static final h8v E(svo svoVar, np4 np4Var) {
        u8v u8vVarB = svoVar.b();
        p3h p3hVar = null;
        if (u8vVarB != null) {
            String strA = u8vVarB.a();
            Long lC = u8vVarB.c();
            String strD = u8vVarB.d();
            List listB = u8vVarB.b();
            String str = listB != null ? (String) CollectionsKt.firstOrNull(listB) : null;
            s8v s8vVar = u8vVarB instanceof s8v ? (s8v) u8vVarB : null;
            p3hVar = new p3h(strA, lC, strD, str, s8vVar != null ? s8vVar.e : null, null);
        }
        return new h8v(np4Var, p3hVar);
    }

    public static final void F(u8h u8hVar, Fragment fragment, String str, qzi qziVar, boolean z) {
        u8hVar.getClass();
        fragment.getClass();
        str.getClass();
        qziVar.getClass();
        ListDetailsFragment.p.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("arg:title", str);
        bundle.putString("arg:config", u8hVar.c(qzi.Companion.serializer(), qziVar));
        bundle.putBoolean("arg:log_activation_analytics", z);
        ListDetailsFragment listDetailsFragment = new ListDetailsFragment();
        listDetailsFragment.setArguments(bundle);
        y supportFragmentManager = fragment.requireActivity().getSupportFragmentManager();
        supportFragmentManager.getClass();
        a aVar = new a(supportFragmentManager);
        aVar.n(R.id.content_root, listDetailsFragment, "ListDetailsFragment");
        aVar.d("ListDetailsFragment");
        aVar.g();
    }

    public static void G(Throwable th) {
        throw jza.d(th);
    }

    public static final uex H(String str, w6f w6fVar, boolean z, rk5 rk5Var) {
        str.getClass();
        b2p b2pVarO0 = cn3.o0(z ? R.drawable.condition_pin_selected : R.drawable.condition_pin_default, rk5Var, 0);
        sd20 sd20VarC = lpy.c(w6fVar.a.a(w6fVar.d, rk5Var), rk5Var);
        long j2 = w6fVar.b.a(rk5Var, 0).a;
        long j3 = w6fVar.c.a(rk5Var, 0).a;
        boolean zH = ((wce) rk5Var).h(str);
        wce wceVar = (wce) rk5Var;
        boolean zH2 = zH | wceVar.h(b2pVarO0) | wceVar.h(sd20VarC) | wceVar.g(j2) | wceVar.g(j3);
        Object objO0 = wceVar.o0();
        if (zH2 || objO0 == qk5.a) {
            objO0 = v(b2pVarO0, j2, z ? 0.38709676f : 0.33333334f, sd20VarC, z ? 0.38709676f : 0.44444445f, j3, 8);
            wceVar.R0(objO0);
        }
        return wgj.S(str, (l61) objO0, null, wceVar, 124);
    }

    public static final void I(vb2 vb2Var, Map map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof kh1) {
                vb2Var.z((String) entry.getKey(), (kh1) value);
            } else if (value instanceof String) {
                vb2Var.s((String) entry.getKey(), (String) value);
            } else if (value instanceof Boolean) {
                vb2Var.p((String) entry.getKey(), ((Boolean) value).booleanValue());
            } else if (value instanceof Long) {
                vb2Var.u(((Number) value).longValue(), (String) entry.getKey());
            } else if (value instanceof Number) {
                String str = (String) entry.getKey();
                Number number = (Number) value;
                if (!(number instanceof Long)) {
                    double dDoubleValue = number.doubleValue();
                    if (Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue) || dDoubleValue != number.longValue()) {
                        vb2Var.k(number.doubleValue(), str);
                    }
                }
                vb2Var.u(number.longValue(), str);
            } else if (value instanceof byte[]) {
                vb2Var.x((String) entry.getKey(), (byte[]) value);
            } else if (value instanceof Collection) {
                C(vb2Var, (String) entry.getKey(), CollectionsKt.M0((Iterable) value));
            } else if (value instanceof Object[]) {
                C(vb2Var, (String) entry.getKey(), w52.X((Object[]) value));
            } else {
                vb2Var.s((String) entry.getKey(), entry.getValue().toString());
            }
        }
    }

    public static final void J(RecyclerView recyclerView, l8i l8iVar, ycd ycdVar, boolean z, Function2 function2) {
        recyclerView.getClass();
        l8iVar.getClass();
        Context context = recyclerView.getContext();
        context.getClass();
        recyclerView.i(new l0g(context));
        c adapter = recyclerView.getAdapter();
        wx8 wx8Var = adapter instanceof wx8 ? (wx8) adapter : null;
        if (wx8Var == null) {
            wx8Var = new wx8(z);
        }
        wx8 wx8Var2 = wx8Var;
        recyclerView.setAdapter(wx8Var2);
        ln1.f0(vbh.B(l8iVar.getLifecycle()), null, null, new a01(new un8(l8iVar), k7i.STARTED, ycdVar, (Continuation) null, (Object) wx8Var2, (Object) function2, (byte) 14), 3);
    }

    public static void K(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    public static final String L(vie vieVar) {
        return vieVar.b + "," + vieVar.c;
    }

    public static final Pair M(ngv ngvVar, long j2, Resources resources) {
        resources.getClass();
        if (ngvVar instanceof kgv) {
            return new Pair(resources.getString(R.string.plan_tab_favorites_title), hzi.INSTANCE);
        }
        if (ngvVar instanceof mgv) {
            String string = resources.getString(R.string.custom_routes_list_item_title);
            string.getClass();
            return new Pair(string, new fzi(true, j2));
        }
        if (!(ngvVar instanceof lgv)) {
            k530.a();
            return null;
        }
        lgv lgvVar = (lgv) ngvVar;
        return new Pair(lgvVar.a, new kzi(j2, true, lgvVar.c, lgvVar.b, 48));
    }

    public static final ArrayList N(ws10 ws10Var) {
        String strM;
        String strH0;
        Pair pair = new Pair("isLoggedIn:", Boolean.valueOf(ws10Var.t()));
        Pair pair2 = new Pair("isFree:", Boolean.valueOf(ws10Var.s()));
        m930 m930Var = ws10Var.a;
        ct10 ct10VarI = m930Var.i();
        Pair pair3 = new Pair("featureAudiences:", ct10VarI != null ? ct10VarI.S() : null);
        Pair pair4 = new Pair("userReferralCode:", ws10Var.o());
        ct10 ct10VarI2 = m930Var.i();
        if (ct10VarI2 == null || (strM = ct10VarI2.M()) == null) {
            strM = "";
        }
        Pair pair5 = new Pair("userCreatedDate:", strM);
        Pair pair6 = new Pair("authToken:", ws10Var.a());
        Pair pair7 = new Pair("userRemoteId:", Long.valueOf(ws10Var.p()));
        Pair pair8 = new Pair("isMetric:", Boolean.valueOf(ws10Var.u()));
        Pair pair9 = new Pair("userLocalId:", Long.valueOf(ws10Var.n()));
        Pair pair10 = new Pair("userFirstName:", ws10Var.m());
        ct10 ct10VarI3 = m930Var.i();
        Pair pair11 = new Pair("userLastName:", ct10VarI3 != null ? ct10VarI3.e0() : null);
        Pair pair12 = new Pair("userEmail:", ws10Var.l());
        ct10 ct10VarI4 = m930Var.i();
        Pair pair13 = new Pair("userCity:", ct10VarI4 != null ? ct10VarI4.I() : null);
        ct10 ct10VarI5 = m930Var.i();
        Pair pair14 = new Pair("userRegion:", ct10VarI5 != null ? ct10VarI5.m0() : null);
        Pair pair15 = new Pair("userCountry:", ws10Var.k());
        Pair pair16 = new Pair("userCityId:", ws10Var.j());
        ct10 ct10VarI6 = m930Var.i();
        Pair pair17 = new Pair("userReputation:", Integer.valueOf(ct10VarI6 != null ? ct10VarI6.o0() : -1));
        ct10 ct10VarI7 = m930Var.i();
        if (ct10VarI7 == null || (strH0 = ct10VarI7.h0()) == null) {
            strH0 = "";
        }
        Pair pair18 = new Pair("marketingLanguage:", strH0);
        Pair pair19 = new Pair("authType:", ws10Var.b());
        Pair pair20 = new Pair("isTrialEligible:", Boolean.valueOf(ws10Var.i().b));
        Pair pair21 = new Pair("isPlusToPeakDiscountEligible:", Boolean.valueOf(ws10Var.i().c));
        Pair pair22 = new Pair("canPurchaseNewSubscription:", Boolean.valueOf(ws10Var.i().d));
        Pair pair23 = new Pair("featureEntitlements:", "Entitlements section below");
        Pair pair24 = new Pair("serverPreviewableFeatures:", ws10Var.h());
        Pair pair25 = new Pair("reiMemberId:", ws10Var.g());
        Pair pair26 = new Pair("phoneNumber:", ws10Var.f());
        Pair pair27 = new Pair("identityAuthToken:", ws10Var.d());
        Pair pair28 = new Pair("identityAuthTokenExpirySeconds:", Long.valueOf(ws10Var.e()));
        ct10 ct10VarI8 = m930Var.i();
        List<Pair> listJ = iz4.j(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, pair24, pair25, pair26, pair27, pair28, new Pair("identityRefreshToken:", ct10VarI8 != null ? ct10VarI8.Z() : null));
        ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
        for (Pair pair29 : listJ) {
            arrayList.add(new Pair(dpy.f((String) pair29.b), new apy(String.valueOf(pair29.c))));
        }
        return arrayList;
    }

    public static final ArrayList O(List list) {
        wkg qkgVar;
        wkg vkgVar;
        list.getClass();
        List<jnp> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (jnp jnpVar : list2) {
            if (jnpVar != null) {
                if (jnpVar instanceof anp) {
                    ArrayList arrayList2 = ((anp) jnpVar).b;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(uwm.M((zep) it.next()));
                    }
                    vkgVar = new okg(arrayList3);
                } else {
                    if (jnpVar instanceof bnp) {
                        qkgVar = new pkg(((bnp) jnpVar).b);
                    } else if (jnpVar instanceof cnp) {
                        qkgVar = new rkg(((cnp) jnpVar).b);
                    } else if (jnpVar instanceof dnp) {
                        dnp dnpVar = (dnp) jnpVar;
                        qkgVar = new skg(dnpVar.b, dnpVar.c);
                    } else if (jnpVar instanceof enp) {
                        enp enpVar = (enp) jnpVar;
                        String str = enpVar.b;
                        String str2 = enpVar.c;
                        ArrayList<n48> arrayList4 = enpVar.d;
                        ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
                        for (n48 n48Var : arrayList4) {
                            arrayList5.add(new m48(n48Var.a.name(), n48Var.b));
                        }
                        vkgVar = new tkg(str, str2, arrayList5);
                    } else if (jnpVar instanceof fnp) {
                        fnp fnpVar = (fnp) jnpVar;
                        String str3 = fnpVar.b;
                        String str4 = fnpVar.c;
                        String str5 = fnpVar.e;
                        List list3 = fnpVar.d;
                        ArrayList arrayList6 = new ArrayList(jz4.q(10, list3));
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            arrayList6.add(uwm.M((zep) it2.next()));
                        }
                        vkgVar = new ukg(str3, str4, str5, arrayList6);
                    } else if (jnpVar instanceof hnp) {
                        hnp hnpVar = (hnp) jnpVar;
                        String str6 = hnpVar.b;
                        List list4 = hnpVar.c;
                        ArrayList arrayList7 = new ArrayList(jz4.q(10, list4));
                        Iterator it3 = list4.iterator();
                        while (it3.hasNext()) {
                            arrayList7.add(uwm.M((zep) it3.next()));
                        }
                        vkgVar = new vkg(str6, arrayList7);
                    } else if (jnpVar instanceof inp) {
                        inp inpVar = (inp) jnpVar;
                        qkgVar = new qkg(inpVar.b, inpVar.c, inpVar.d);
                    }
                    vkgVar = qkgVar;
                }
                arrayList.add(vkgVar);
            }
            k530.a();
            return null;
        }
        return arrayList;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(uvb uvbVar, boolean z, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        String str;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(356112366);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(uvbVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            boolean z2 = (i3 & 14) == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = uvbVar != null ? lwi.j0(uvbVar.a, context, ma4.Subtle) : null;
                wceVar.R0(objO0);
            }
            ffp ffpVar = (ffp) objO0;
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            float f2 = hw9.a;
            a0t a0tVar = a0t.g;
            bpy bpyVar = new bpy(R.string.explore_park_dynamic_button_title);
            bpy bpyVar2 = new bpy(R.string.explore_park_dynamic_button_title);
            if (ffpVar == null || (str = ffpVar.b) == null) {
                str = null;
            }
            boolean zH = ((i3 & 896) == 256) | wceVar.h(ffpVar);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new zd1(function1, ffpVar, (byte) 0);
                wceVar.R0(objO1);
            }
            a0tVar.z(bpyVar, bpyVar2, (Function0) objO1, null, str != null ? new fw9(str) : null, null, null, null, 0, false, z, false, 0.0f, 0.0f, wceVar, 0, (i3 >> 3) & 14, 15336);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) uvbVar, z, (Object) function1, (Object) o7lVar, i2, (byte) 0);
        }
    }

    public static final void b(int i2, boolean z, Function0 function0, Function0 function1, rk5 rk5Var, int i3) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-315090579);
        int i4 = i3 | (wceVar2.f(i2) ? 4 : 2) | (wceVar2.i(z) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024);
        if (wceVar2.t0(i4 & 1, (i4 & 1171) != 1170)) {
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, l7l.b);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf.u.I(new bpy(R.string.garmin_settings_auto_send_label), null, null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1022);
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            vlfVar.x(ex8.i, uq50.d0(wceVar2, R.string.garmin_settings_auto_send_info_dialog_show_more_details), uq50.d0(wceVar2, R.string.garmin_settings_auto_send_info_dialog_ok), null, false, null, null, null, function1, wceVar2, (i4 << 15) & 234881024, 248);
            wceVar = wceVar2;
            e78.d(wceVar, new uvh(1.0f, true));
            egc.z.i(uq50.d0(wceVar, i2), z, null, false, function0, null, wceVar, (i4 & SyslogConstants.LOG_ALERT) | (57344 & (i4 << 6)), 44);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rz5(i2, z, function0, function1, i3);
        }
    }

    public static final void c(i1r i1rVar, bpy bpyVar, bpy bpyVar2, iy5 iy5Var, boolean z, Function1 function1, gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        iy5 iy5Var2;
        m1r m1rVarA;
        l7l l7lVar;
        gh5 gh5Var2 = gh5Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1005849054);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.f(i1rVar == null ? -1 : i1rVar.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(bpyVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(bpyVar2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.f(iy5Var.ordinal()) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.i(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar.j(gh5Var2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i4 = i3;
        if (wceVar.t0(i4 & 1, (i4 & 599187) != 599186)) {
            l7l l7lVar2 = l7l.b;
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarE, ry8.d.d(wceVar), pwt.b(y29.m));
            float f2 = y29.E;
            o7l o7lVarF0 = ut3.F0(o7lVarN, f2);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            if (i1rVar != null) {
                i1r.Companion.getClass();
                m1rVarA = h1r.a(i1rVar);
            } else {
                m1rVarA = null;
            }
            if (m1rVarA == null) {
                wceVar.F0(-900497664);
                wceVar.w(false);
            } else {
                wceVar.F0(-900497663);
                m1rVarA.c(j1r.Small, wceVar, 6);
                e78.d(wceVar, phw.g(l7lVar2, f2));
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            o7l o7lVarE2 = phw.e(l7lVar2, 1.0f);
            ja3 ja3Var = jy9.l;
            h42 h42Var = al6.b;
            idu iduVarA = hdu.a(h42Var, ja3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, uvhVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            idu iduVarA2 = hdu.a(h42Var, jy9.m, wceVar, 48);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, l7lVar2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            vlf vlfVar = vlf.u;
            riy riyVar = riy.Size200;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            boolean z2 = true;
            vlfVar.y(bpyVar, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, null, riyVar, null, null, 0, 0, null, wceVar, ((i4 >> 3) & 14) | 24576, 0, 1004);
            iy5Var2 = iy5Var;
            if (iy5Var2 == iy5.Coros) {
                wceVar.F0(-480208568);
                if (function1 == null) {
                    wceVar.F0(-2001563719);
                    wceVar.w(false);
                    l7lVar = l7lVar2;
                } else {
                    wceVar.F0(-2001563718);
                    l7lVar = l7lVar2;
                    evg.t.j(z, function1, null, wceVar, (i4 >> 12) & 126, 4);
                    Unit unit2 = Unit.a;
                    wceVar.w(false);
                }
                wceVar.w(false);
            } else {
                l7lVar = l7lVar2;
                z2 = true;
                wceVar.F0(-2001309332);
                wceVar.w(false);
            }
            wceVar.w(z2);
            e78.d(wceVar, phw.g(l7lVar, y29.C));
            boolean z3 = z2;
            vlfVar.I(bpyVar2, null, null, l29.d, uiy.Size100, 0, 0, null, null, null, wceVar, ((i4 >> 6) & 14) | 24576, 0, 998);
            wceVar.w(z3);
            wceVar.w(z3);
            gh5Var2 = gh5Var;
            hza.i((i4 >> 18) & 14, gh5Var2, wceVar, z3);
        } else {
            iy5Var2 = iy5Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sz5(i1rVar, bpyVar, bpyVar2, iy5Var2, z, function1, gh5Var2, i2);
        }
    }

    public static final void d(ba9 ba9Var, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function1 function4, Function1 function5, Function0 function6, Function0 function7, Function0 function8, Function0 function9, rk5 rk5Var, int i2) {
        wce wceVar;
        Function0 function10;
        pz5 pz5Var;
        wce wceVar2;
        float f2;
        boolean z;
        boolean z2;
        boolean z3;
        ss4 ss4Var;
        ss4 ss4Var2 = ss4.i;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        function7.getClass();
        function8.getClass();
        function9.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(2105690726);
        int i3 = (wceVar3.j(function8) ? 536870912 : 268435456) | i2 | (wceVar3.h(ba9Var) ? 4 : 2) | (wceVar3.j(function0) ? 32 : 16) | (wceVar3.j(function1) ? 256 : 128) | (wceVar3.j(function2) ? 2048 : 1024) | (wceVar3.j(function3) ? 16384 : 8192) | (wceVar3.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar3.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar3.j(function6) ? 8388608 : 4194304) | (wceVar3.j(function7) ? 67108864 : 33554432);
        int i4 = wceVar3.j(function9) ? 4 : 2;
        if (wceVar3.t0(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 3) == 2) ? false : true)) {
            int i5 = tz5.a[ba9Var.a.ordinal()];
            if (i5 == 1) {
                pz5Var = new pz5(R.string.garmin_settings_connected_setting_upload_activities_title, R.string.garmin_settings_connected_setting_upload_activities_description, R.string.garmin_settings_connected_setting_send_routes_title, R.string.garmin_settings_connected_setting_send_routes_description, R.string.garmin_settings_disconnect_garmin_cta, R.string.garmin_settings_disconnect_dialog_title, R.string.garmin_settings_disconnect_dialog_description, R.string.garmin_settings_auto_send_toggle_content_description, R.string.garmin_settings_auto_send_info_dialog_description);
            } else {
                if (i5 != 2) {
                    k530.a();
                    return;
                }
                pz5Var = new pz5(R.string.coros_settings_connected_setting_upload_activities_title, R.string.coros_settings_connected_setting_upload_activities_description, R.string.coros_settings_connected_setting_send_routes_title, R.string.coros_settings_connected_setting_send_routes_description, R.string.coros_settings_disconnect_coros_cta, R.string.coros_settings_disconnect_dialog_title, R.string.coros_settings_disconnect_dialog_description, R.string.coros_settings_auto_send_toggle_content_description, R.string.coros_settings_auto_send_info_dialog_description);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            o7l o7lVarF = e78.F(wceVar3, o7lVarD);
            jk5.j0.getClass();
            int i6 = i4;
            vuh vuhVar = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar3, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar3, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar3, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar3, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar3, o7lVarF, wa1Var4);
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar3, 0);
            int iHashCode2 = Long.hashCode(wceVar3.T);
            q2q q2qVarP2 = wceVar3.p();
            o7l o7lVarF2 = e78.F(wceVar3, o7lVarD2);
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, x05VarA, wa1Var);
            h7z.f(wceVar3, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar3, wa1Var3, wceVar3, qa0Var);
            o7l o7lVarV = szr.V(sh5.c(wceVar3, o7lVarF2, wa1Var4, 1.0f, true), szr.L(wceVar3), 14);
            float f3 = y29.E;
            o7l o7lVarJ0 = ut3.J0(ut3.H0(o7lVarV, f3, 0.0f, 2), 0.0f, y29.H, 0.0f, 0.0f, 13);
            x05 x05VarA2 = v05.a(new j42(y29.C, true, new b31((byte) 25)), ia3Var, wceVar3, 0);
            int iHashCode3 = Long.hashCode(wceVar3.T);
            q2q q2qVarP3 = wceVar3.p();
            o7l o7lVarF3 = e78.F(wceVar3, o7lVarJ0);
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, x05VarA2, wa1Var);
            h7z.f(wceVar3, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar3, wa1Var3, wceVar3, qa0Var);
            h7z.f(wceVar3, o7lVarF3, wa1Var4);
            int i7 = i3 << 9;
            int i8 = 57344 & i7;
            n(new bpy(pz5Var.a), new bpy(pz5Var.b), ba9Var.b, ba9Var.a, function0, function4, null, wceVar3, i8 | (i3 & 458752), 64);
            boolean z4 = ba9Var.e;
            int i9 = pz5Var.d;
            int i10 = pz5Var.c;
            if (z4) {
                wceVar2 = wceVar3;
                f2 = 1.0f;
                n(yjx.h(1394215236, i10, wceVar2), new bpy(i9), ba9Var.c, ba9Var.a, function0, function5, szr.K(-1049081666, wceVar2, new oa((Object) ba9Var, (Object) pz5Var, (Object) function6, (Object) function7, (byte) 17)), wceVar2, 1572864 | i8 | ((i3 >> 3) & 458752), 0);
                z = false;
                wceVar2.w(false);
            } else {
                o(yjx.h(1393700636, i10, wceVar3), new bpy(i9), ba9Var.f, ba9Var.c, ba9Var.a, function9, wceVar3, (i6 << 15) & 458752);
                wceVar2 = wceVar3;
                z = false;
                wceVar2.w(false);
                f2 = 1.0f;
            }
            wceVar2.w(true);
            jy9 jy9Var = jy9.r;
            int i11 = pz5Var.e;
            bpy bpyVar = new bpy(i11);
            bpy bpyVar2 = new bpy(i11);
            o7l o7lVarJ1 = ut3.J0(ut3.H0(phw.e(l7lVar, f2), f3, 0.0f, 2), 0.0f, 0.0f, 0.0f, y29.G, 7);
            mx8 mx8Var = zfx.a;
            d29 d29Var = d29.d;
            c29 c29Var = c29.d;
            zp3 zp3Var = new zp3(d29Var, c29Var);
            float f4 = bq3.a;
            jy9Var.v(bpyVar, bpyVar2, function1, zp3Var, bq3.a(d19.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0), xp3.MEDIUM, true, o7lVarJ1, null, false, null, null, 0, 0, wceVar2, (i3 & 896) | 1769472, 0, 32512);
            wceVar2.w(true);
            if (ba9Var.g) {
                wceVar2.F0(559335348);
                function10 = function2;
                int i12 = i7 & 29360128;
                wce wceVar4 = wceVar2;
                z3 = z;
                z2 = true;
                ss4Var = ss4Var2;
                ss4Var.a(new bpy(pz5Var.f), new tb60(new bpy(R.string.garmin_settings_disconnect_dialog_disconnect_button), function10), new tb60(new bpy(R.string.garmin_settings_disconnect_dialog_cancel_button), function3), null, null, new bpy(pz5Var.g), null, function3, null, null, wceVar4, i12, 0, 856);
                wceVar = wceVar4;
                wceVar.w(z3);
            } else {
                function10 = function2;
                wceVar = wceVar2;
                z2 = true;
                z3 = z;
                ss4Var = ss4Var2;
                wceVar.F0(560035266);
                wceVar.w(z3);
            }
            if (ba9Var.h) {
                ss4Var.k(yjx.h(560139705, R.string.garmin_settings_auto_send_info_dialog_title, wceVar), new tb60(new bpy(R.string.garmin_settings_auto_send_info_dialog_ok), function8), null, new bpy(pz5Var.i), null, function8, null, null, wceVar, (i3 >> 12) & 458752, 212);
                wceVar.w(z3);
            } else {
                wceVar.F0(560619554);
                wceVar.w(z3);
            }
            wceVar.w(z2);
        } else {
            wceVar = wceVar3;
            function10 = function2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qz5(ba9Var, function0, function1, function10, function3, function4, function5, function6, function7, function8, function9, i2);
        }
    }

    public static final void e(w5x w5xVar, m1i m1iVar, i8e i8eVar, Function1 function1, y3e y3eVar, y3e y3eVar2, l42 l42Var, Function1 function2, Function0 function0, aso asoVar, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        int i5;
        w5x w5xVar2;
        boolean z;
        w5x w5xVar3;
        Integer num;
        vlf vlfVar = vlf.t;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1786956468);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(w5xVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? wceVar.h(m1iVar) : wceVar.j(m1iVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.f(i8eVar.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar.j(y3eVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= wceVar.j(y3eVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i4 |= wceVar.h(l42Var) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= wceVar.j(function2) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= wceVar.j(function0) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= wceVar.h(asoVar) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (wceVar.h(o7lVar) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if (wceVar.t0(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 3) == 2) ? false : true)) {
            e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            int i6 = i4;
            Boolean boolValueOf = Boolean.valueOf(e1iVarA.j.b());
            boolean zH = wceVar.h(e1iVarA);
            Object objO1 = wceVar.o0();
            Continuation continuation = null;
            if (zH || objO1 == pk5Var) {
                objO1 = new w9e(e1iVarA, uhlVar, continuation, (byte) 1);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, boolValueOf, (Function2) objO1);
            e1i e1iVarA2 = h1i.a(0, 0, wceVar, 3);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO2);
            }
            uhl uhlVar2 = (uhl) objO2;
            Boolean boolValueOf2 = Boolean.valueOf(e1iVarA2.j.b());
            boolean zH2 = wceVar.h(e1iVarA2);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var) {
                objO3 = new w9e(e1iVarA2, uhlVar2, null, (byte) 2);
                wceVar.R0(objO3);
            }
            isg.k(wceVar, boolValueOf2, (Function2) objO3);
            int i7 = oae.a[i8eVar.ordinal()];
            if (i7 == 1) {
                wceVar.F0(-897329109);
                byte b2 = 5;
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    wceVar.F0(-897303317);
                    Object objO4 = wceVar.o0();
                    if (objO4 == pk5Var) {
                        objO4 = pqw.b(new sd1(e1iVarA, b2));
                        wceVar.R0(objO4);
                    }
                    w5xVar2 = (w5x) objO4;
                    wceVar.w(false);
                } else {
                    wceVar.F0(-897201110);
                    wceVar.w(false);
                    w5xVar2 = null;
                }
                Integer num2 = (Integer) w5xVar.getValue();
                if (num2 == null) {
                    num2 = w5xVar2 != null ? (Integer) w5xVar2.getValue() : null;
                }
                boolean z2 = w5xVar.getValue() != null;
                boolean z3 = (i6 & 29360128) == 8388608;
                Object objO5 = wceVar.o0();
                if (z3 || objO5 == pk5Var) {
                    objO5 = new ou(function2, uhlVar2, b2);
                    wceVar.R0(objO5);
                }
                f9j.l(e1iVarA2, m1iVar, o7lVar, null, y3eVar, y3eVar2, l42Var, (Function1) objO5, num2, z2, function0, wceVar, 64 | (i6 & SyslogConstants.LOG_ALERT) | ((i5 << 6) & 896) | (i6 & 57344) | (i6 & 458752) | (i6 & 3670016), (i6 >> 24) & 14);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                if (i7 != 2) {
                    throw yjx.p(wceVar, -721712670, false);
                }
                wceVar.F0(-898240478);
                if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                    wceVar.F0(-898207029);
                    Object objO6 = wceVar.o0();
                    if (objO6 == pk5Var) {
                        objO6 = pqw.b(new sd1(e1iVarA2, (byte) 4));
                        wceVar.R0(objO6);
                    }
                    w5xVar3 = (w5x) objO6;
                    z = false;
                    wceVar.w(false);
                } else {
                    z = false;
                    wceVar.F0(-898104822);
                    wceVar.w(false);
                    w5xVar3 = null;
                }
                Integer num3 = (Integer) w5xVar.getValue();
                if (num3 == null) {
                    num = w5xVar3 != null ? (Integer) w5xVar3.getValue() : null;
                } else {
                    num = num3;
                }
                d8j.u(e1iVarA, m1iVar, function1, num, w5xVar.getValue() != null ? true : z, function0, o7lVar, asoVar, wceVar, 64 | (i6 & SyslogConstants.LOG_ALERT) | ((i6 >> 3) & 896) | ((i6 >> 9) & 458752) | ((i5 << 18) & 3670016) | ((i6 >> 6) & 29360128));
                wceVar.w(z);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nae(w5xVar, m1iVar, i8eVar, function1, y3eVar, y3eVar2, l42Var, function2, function0, asoVar, o7lVar, i2, i3, (byte) 1);
        }
    }

    public static final void f(float f2, int i2, rk5 rk5Var, o7l o7lVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-790027643);
        int i3 = i2 | 6;
        if ((i2 & 48) == 0) {
            i3 |= wceVar.e(f2) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            o7lVar = l7l.b;
            o7l o7lVarN = jq6.n(f2, phw.e(o7lVar, 1.0f), false);
            zfx.b.getClass();
            jy9Var.F(o7lVarN, y29.m, false, wceVar, 0, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ks1(o7lVar, f2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:72:0x0103  */
    /* JADX WARN: Code duplicated, block: B:74:0x0106  */
    /* JADX WARN: Code duplicated, block: B:75:0x010d  */
    /* JADX WARN: Code duplicated, block: B:78:0x011c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0120  */
    /* JADX WARN: Code duplicated, block: B:81:0x0124  */
    /* JADX WARN: Code duplicated, block: B:82:0x0134  */
    /* JADX WARN: Code duplicated, block: B:84:0x017e  */
    /* JADX WARN: Code duplicated, block: B:87:0x018e  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    public static final void g(pae paeVar, i8e i8eVar, w5x w5xVar, Function0 function0, Function1 function1, Function1 function2, o7l o7lVar, aso asoVar, l42 l42Var, y3e y3eVar, y3e y3eVar2, rk5 rk5Var, int i2, int i3, int i4) {
        aso asoVar2;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z;
        l42 l42Var2;
        y3e y3eVar3;
        y3e y3eVar4;
        aso asoVar3;
        f6s f6sVarE;
        aso asoVarM;
        y3e y3eVar5;
        y3e y3eVarK;
        i8eVar.getClass();
        w5xVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(981693457);
        int i9 = i2 | (wceVar.j(paeVar) ? 4 : 2) | (wceVar.f(i8eVar.ordinal()) ? 32 : 16) | (wceVar.h(w5xVar) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | (wceVar.j(function1) ? 16384 : 8192) | (wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if ((i2 & 1572864) == 0) {
            i9 |= wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i10 = i4 & 128;
        if (i10 != 0) {
            i5 = i9 | 12582912;
            asoVar2 = asoVar;
        } else {
            asoVar2 = asoVar;
            i5 = i9 | (wceVar.h(asoVar2) ? 8388608 : 4194304);
        }
        int i11 = 100663296 | i5;
        int i12 = i4 & 512;
        if (i12 == 0) {
            if ((i2 & 805306368) == 0) {
                i11 |= wceVar.j(y3eVar) ? 536870912 : 268435456;
            }
            i6 = i4 & 1024;
            if (i6 != 0) {
                i7 = 6;
            } else if ((i3 & 6) == 0) {
                if (wceVar.j(y3eVar2)) {
                    i8 = 4;
                } else {
                    i8 = 2;
                }
                i7 = i3 | i8;
            } else {
                i7 = i3;
            }
            if ((i11 & 306783379) == 306783378 || (i7 & 3) != 2) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i11 & 1, z)) {
                if (i10 != 0) {
                    asoVarM = ut3.M(3, 0.0f, 0.0f);
                } else {
                    asoVarM = asoVar2;
                }
                j42 j42Var = new j42(0.0f, true, new b31((byte) 25));
                if (i12 != 0) {
                    y3eVar5 = b0f.f;
                } else {
                    y3eVar5 = y3eVar;
                }
                if (i6 != 0) {
                    y3eVarK = szr.K(112434458, wceVar, new vr(function1, o7lVar, (byte) 28));
                } else {
                    y3eVarK = y3eVar2;
                }
                int i13 = i11 << 6;
                h(w5xVar, p1i.a(paeVar.c, wceVar), i8eVar, function1, y3eVar5, y3eVarK, j42Var, function2, function0, asoVarM, o7lVar, wceVar, ((i11 >> 6) & 14) | 64 | ((i11 << 3) & 896) | ((i11 >> 3) & 7168) | ((i11 >> 15) & 57344) | (458752 & (i7 << 15)) | 1572864 | (29360128 & i13) | ((i11 << 15) & 234881024) | (i13 & 1879048192), (i11 >> 18) & 14);
                y3eVar3 = y3eVar5;
                l42Var2 = j42Var;
                asoVar3 = asoVarM;
                y3eVar4 = y3eVarK;
            } else {
                wceVar.w0();
                l42Var2 = l42Var;
                y3eVar3 = y3eVar;
                y3eVar4 = y3eVar2;
                asoVar3 = asoVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new tc9(paeVar, i8eVar, w5xVar, function0, function1, function2, o7lVar, asoVar3, l42Var2, y3eVar3, y3eVar4, i2, i3, i4);
            }
        }
        i11 = 905969664 | i5;
        i6 = i4 & 1024;
        if (i6 != 0) {
            i7 = 6;
        } else if ((i3 & 6) == 0) {
            if (wceVar.j(y3eVar2)) {
                i8 = 4;
            } else {
                i8 = 2;
            }
            i7 = i3 | i8;
        } else {
            i7 = i3;
        }
        if ((i11 & 306783379) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if (wceVar.t0(i11 & 1, z)) {
            if (i10 != 0) {
                asoVarM = ut3.M(3, 0.0f, 0.0f);
            } else {
                asoVarM = asoVar2;
            }
            j42 j42Var2 = new j42(0.0f, true, new b31((byte) 25));
            if (i12 != 0) {
                y3eVar5 = b0f.f;
            } else {
                y3eVar5 = y3eVar;
            }
            if (i6 != 0) {
                y3eVarK = szr.K(112434458, wceVar, new vr(function1, o7lVar, (byte) 28));
            } else {
                y3eVarK = y3eVar2;
            }
            int i14 = i11 << 6;
            h(w5xVar, p1i.a(paeVar.c, wceVar), i8eVar, function1, y3eVar5, y3eVarK, j42Var2, function2, function0, asoVarM, o7lVar, wceVar, ((i11 >> 6) & 14) | 64 | ((i11 << 3) & 896) | ((i11 >> 3) & 7168) | ((i11 >> 15) & 57344) | (458752 & (i7 << 15)) | 1572864 | (29360128 & i14) | ((i11 << 15) & 234881024) | (i14 & 1879048192), (i11 >> 18) & 14);
            y3eVar3 = y3eVar5;
            l42Var2 = j42Var2;
            asoVar3 = asoVarM;
            y3eVar4 = y3eVarK;
        } else {
            wceVar.w0();
            l42Var2 = l42Var;
            y3eVar3 = y3eVar;
            y3eVar4 = y3eVar2;
            asoVar3 = asoVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tc9(paeVar, i8eVar, w5xVar, function0, function1, function2, o7lVar, asoVar3, l42Var2, y3eVar3, y3eVar4, i2, i3, i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v29 */
    public static final void h(w5x w5xVar, m1i m1iVar, i8e i8eVar, Function1 function1, y3e y3eVar, y3e y3eVar2, l42 l42Var, Function1 function2, Function0 function0, aso asoVar, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        w5x w5xVar2;
        int i4;
        Function1 function3;
        y3e y3eVar3;
        y3e y3eVar4;
        l42 l42Var2;
        Function1 function4;
        Function0 function5;
        aso asoVar2;
        o7l o7lVar2;
        int i5;
        boolean z;
        ?? r3;
        Object obj;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(255302865);
        if ((i2 & 6) == 0) {
            w5xVar2 = w5xVar;
            i4 = (wceVar.h(w5xVar2) ? 4 : 2) | i2;
        } else {
            w5xVar2 = w5xVar;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? wceVar.h(m1iVar) : wceVar.j(m1iVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.f(i8eVar.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            function3 = function1;
            i4 |= wceVar.j(function3) ? 2048 : 1024;
        } else {
            function3 = function1;
        }
        if ((i2 & 24576) == 0) {
            y3eVar3 = y3eVar;
            i4 |= wceVar.j(y3eVar3) ? 16384 : 8192;
        } else {
            y3eVar3 = y3eVar;
        }
        if ((196608 & i2) == 0) {
            y3eVar4 = y3eVar2;
            i4 |= wceVar.j(y3eVar4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            y3eVar4 = y3eVar2;
        }
        if ((1572864 & i2) == 0) {
            l42Var2 = l42Var;
            i4 |= wceVar.h(l42Var2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            l42Var2 = l42Var;
        }
        if ((12582912 & i2) == 0) {
            function4 = function2;
            i4 |= wceVar.j(function4) ? 8388608 : 4194304;
        } else {
            function4 = function2;
        }
        if ((100663296 & i2) == 0) {
            function5 = function0;
            i4 |= wceVar.j(function5) ? 67108864 : 33554432;
        } else {
            function5 = function0;
        }
        if ((805306368 & i2) == 0) {
            asoVar2 = asoVar;
            i4 |= wceVar.h(asoVar2) ? 536870912 : 268435456;
        } else {
            asoVar2 = asoVar;
        }
        if ((i3 & 6) == 0) {
            o7lVar2 = o7lVar;
            i5 = i3 | (wceVar.h(o7lVar2) ? 4 : 2);
        } else {
            o7lVar2 = o7lVar;
            i5 = i3;
        }
        boolean z2 = true;
        if (wceVar.t0(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 3) == 2) ? false : true)) {
            c1j c1jVar = m1iVar.e().a;
            if (c1jVar == null) {
                z = false;
            } else if (c1jVar instanceof a1j) {
                wceVar.F0(532939082);
                l(i8eVar, wceVar, (i4 >> 6) & 14);
                wceVar.w(false);
            } else if (c1jVar instanceof z0j) {
                wceVar.F0(532940904);
                if ((i4 & SyslogConstants.LOG_ALERT) != 32 && ((i4 & 64) == 0 || !wceVar.j(m1iVar))) {
                    z2 = false;
                }
                Object objO0 = wceVar.o0();
                if (z2 || objO0 == qk5.a) {
                    r3 = 0;
                    mae maeVar = new mae(m1iVar, false ? 1 : 0);
                    wceVar.R0(maeVar);
                    obj = maeVar;
                } else {
                    r3 = 0;
                    obj = objO0;
                }
                s7j.r((Function0) obj, wceVar, r3);
                wceVar.w(r3);
            } else if (c1jVar instanceof b1j) {
                wceVar.F0(-658592596);
                e(w5xVar2, m1iVar, i8eVar, function3, y3eVar3, y3eVar4, l42Var2, function4, function5, asoVar2, o7lVar2, wceVar, (i4 & 14) | 64 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (3670016 & i4) | (29360128 & i4) | (234881024 & i4) | (i4 & 1879048192), i5 & 14);
                wceVar.w(false);
            } else {
                z = false;
            }
            throw yjx.p(wceVar, 532937623, z);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nae(w5xVar, m1iVar, i8eVar, function1, y3eVar, y3eVar2, l42Var, function2, function0, asoVar, o7lVar, i2, i3, (byte) 0);
        }
    }

    public static final void i(boolean z, Function0 function0, rk5 rk5Var, int i2) {
        ofj ofjVar = ofj.p;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(243312921);
        int i3 = i2 | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            if (z) {
                wceVar.F0(-1369439624);
                mx8 mx8Var = mx8.a;
                bx8 bx8Var = bx8.s;
                mx8 mx8Var2 = zfx.a;
                ofjVar.h(bx8Var, null, null, null, sy8.d, wceVar, 48, 12);
                wceVar.w(false);
            } else {
                wceVar.F0(-1369194445);
                ofjVar.g(new l8g(R.drawable.clear_filled), null, null, null, null, wceVar, 48, 28);
                wceVar.w(false);
            }
            e78.d(wceVar, phw.r(l7l.b, y29.C));
            vlf.u.J(new bpy(z ? R.string.garmin_settings_on : R.string.garmin_settings_off), null, null, null, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 1006);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            e78.d(wceVar, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            jy9.r.y(new bpy(R.string.garmin_settings_change_cta), new bpy(R.string.garmin_settings_change_cta), function0, null, xp3.SMALL, false, false, null, null, 0, 0, wceVar, (i3 & 896) | 24576, 4072);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cq5(z, function0, i2, (byte) 1);
        }
    }

    public static final void j(final m1i m1iVar, final ywh ywhVar, final gh5 gh5Var, final float f2, rk5 rk5Var, final int i2) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(583964743);
        int i3 = (wceVar2.j(m1iVar) ? 4 : 2) | i2 | (wceVar2.h(ywhVar) ? 32 : 16);
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.e(f2) ? 2048 : 1024;
        }
        boolean z = true;
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            b5f b5fVar = new b5f(2);
            o7l o7lVarH0 = ut3.H0(l7l.b, 8.0f, 0.0f, 2);
            byte b2 = 25;
            j42 j42Var = new j42(4.0f, true, new b31(b2));
            j42 j42Var2 = new j42(4.0f, true, new b31(b2));
            cso csoVarN = ut3.N(0.0f, f2, 0.0f, 0.0f, 13);
            if ((i3 & 14) != 4 && !wceVar2.j(m1iVar)) {
                z = false;
            }
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new uxd((Object) m1iVar, (Object) gh5Var, (byte) 12);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            cm60.o(b5fVar, o7lVarH0, ywhVar, csoVarN, j42Var, j42Var2, null, false, null, (Function1) objO0, wceVar, ((i3 << 3) & 896) | 48, 0, 912);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: hqf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    hvo.j(m1iVar, ywhVar, gh5Var, f2, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void k(yoh yohVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        yohVar.getClass();
        String str = yohVar.b;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1974545733);
        int i3 = i2 | (wceVar.h(yohVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            o7l o7lVarC = androidx.compose.foundation.b.c(jq6.n(1.0f, phw.e(o7lVar, 1.0f), false), false, null, null, function0, 15);
            float f2 = y29.p;
            o7l o7lVarI = hzg.i(o7lVarC, pwt.b(f2));
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            String str2 = yohVar.c;
            l7l l7lVar = l7l.b;
            p45.c(str2, str, hzg.i(phw.d(l7lVar, 1.0f), pwt.b(f2)), null, ofj.g, wceVar, 1572864, 4024);
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new cpg((byte) 12);
                wceVar.R0(objO0);
            }
            b0f.e(o7lVarD, 0.8f, (Function1) objO0, false, wceVar, 438, 8);
            vlf vlfVar = vlf.j;
            mx8 mx8Var2 = mx8.a;
            dx8 dx8Var = dx8.r;
            y7g y7gVar = y7g.b;
            a8g a8gVar = a8g.SMALL;
            ka3 ka3Var = jy9.e;
            fk3 fk3Var = fk3.a;
            o7l o7lVarA = fk3Var.a(l7lVar, ka3Var);
            float f3 = y29.G;
            vlfVar.x(dx8Var, null, null, ut3.F0(o7lVarA, f3), true, a8gVar, a9g.b, y7gVar, function1, wceVar, ((i3 << 18) & 234881024) | 14377392, 0);
            o7l o7lVarF0 = ut3.F0(fk3Var.a(l7lVar, jy9.i), f3);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarF0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar2 = vlf.u;
            apy apyVar = new apy(str);
            riy riyVar = riy.Size300;
            f29 f29Var = f29.d;
            vlfVar2.y(apyVar, null, null, f29Var, riyVar, null, null, 2, 3, null, wceVar, 113270784, 0, 614);
            e78.d(wceVar, phw.g(l7lVar, y29.A));
            vlfVar2.I(new apy("100 MB"), null, null, f29Var, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar = wceVar;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) yohVar, (Object) function0, (Object) function1, (Object) o7lVar, i2, (byte) 8);
        }
    }

    public static final void l(i8e i8eVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(457762988);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.f(i8eVar.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            int i4 = oae.a[i8eVar.ordinal()];
            if (i4 == 1) {
                wceVar.F0(696121783);
                a3j.e(300.0f, 6, 48, 0, wceVar);
                wceVar.w(false);
            } else {
                if (i4 != 2) {
                    throw yjx.p(wceVar, 1823569583, false);
                }
                wceVar.F0(696283014);
                x2j.h(2.0f, 3, 12, 54, wceVar);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v9e(i8eVar, i2, b2);
        }
    }

    public static final void m(tfg tfgVar, p8v p8vVar, Function1 function1, osd osdVar, vok vokVar, Set set, o7l o7lVar, e1i e1iVar, aso asoVar, l42 l42Var, Function2 function2, rk5 rk5Var, int i2, int i3, int i4) {
        int i5;
        p8v p8vVar2;
        Function1 function3;
        osd osdVar2;
        e1i e1iVar2;
        l42 l42Var2;
        int i6;
        wce wceVar;
        Function2 function4;
        Function2 function5;
        tfgVar.getClass();
        p8vVar.getClass();
        function1.getClass();
        osdVar.getClass();
        vokVar.getClass();
        set.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(449876239);
        if ((i2 & 6) == 0) {
            i5 = (wceVar2.h(tfgVar) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            p8vVar2 = p8vVar;
            i5 |= wceVar2.h(p8vVar2) ? 32 : 16;
        } else {
            p8vVar2 = p8vVar;
        }
        if ((i2 & 384) == 0) {
            function3 = function1;
            i5 |= wceVar2.j(function3) ? 256 : 128;
        } else {
            function3 = function1;
        }
        if ((i2 & 3072) == 0) {
            osdVar2 = osdVar;
            i5 |= wceVar2.h(osdVar2) ? 2048 : 1024;
        } else {
            osdVar2 = osdVar;
        }
        if ((i2 & 24576) == 0) {
            i5 |= wceVar2.f(vokVar.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= (i2 & 262144) == 0 ? wceVar2.h(set) : wceVar2.j(set) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i5 |= wceVar2.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            e1iVar2 = e1iVar;
            i5 |= wceVar2.h(e1iVar2) ? 8388608 : 4194304;
        } else {
            e1iVar2 = e1iVar;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= wceVar2.h(asoVar) ? 67108864 : 33554432;
        }
        int i7 = i4 & 512;
        if (i7 != 0) {
            i5 |= 805306368;
            l42Var2 = l42Var;
        } else {
            l42Var2 = l42Var;
            if ((i2 & 805306368) == 0) {
                i5 |= wceVar2.h(l42Var2) ? 536870912 : 268435456;
            }
        }
        int i8 = i4 & 1024;
        if (i8 != 0) {
            i6 = 6;
        } else if ((i3 & 6) == 0) {
            i6 = i3 | (wceVar2.j(function2) ? 4 : 2);
        } else {
            i6 = i3;
        }
        boolean z = true;
        if (wceVar2.t0(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 3) == 2) ? false : true)) {
            wceVar2.y0();
            if ((i2 & 1) == 0 || wceVar2.R()) {
                l42 l42Var3 = i7 != 0 ? al6.d : l42Var2;
                if (i8 != 0) {
                    l42Var2 = l42Var3;
                    function5 = null;
                } else {
                    function5 = function2;
                    l42Var2 = l42Var3;
                }
            } else {
                wceVar2.w0();
                function5 = function2;
            }
            wceVar2.x();
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            evo evoVar = evo.b;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = fvo.b;
                wceVar2.R0(objO0);
            }
            Function2 function6 = (Function2) ((dfh) objO0);
            int i9 = i5;
            boolean z2 = ((i5 & 7168) == 2048) | ((i5 & SyslogConstants.LOG_ALERT) == 32) | ((i9 & 57344) == 16384);
            if ((i9 & 458752) != 131072 && ((i9 & 262144) == 0 || !wceVar2.j(set))) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object objO1 = wceVar2.o0();
            if (z3 || objO1 == pk5Var) {
                iqf iqfVar = new iqf((Object) p8vVar2, (Object) osdVar2, (Object) vokVar, (Object) set, (byte) 29);
                wceVar2.R0(iqfVar);
                objO1 = iqfVar;
            }
            int i10 = i9 >> 9;
            wceVar = wceVar2;
            z7j.q(tfgVar, function6, function3, e1iVar2, asoVar, o7lVarE, l42Var2, function5, (Function2) objO1, wceVar, (i9 & 14) | 384 | ((i9 << 3) & 7168) | (i10 & 57344) | (i10 & 458752) | (29360128 & (i9 >> 6)) | ((i6 << 24) & 234881024));
            function4 = function5;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            function4 = function2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tc9(tfgVar, p8vVar, function1, osdVar, vokVar, set, o7lVar, e1iVar, asoVar, l42Var2, function4, i2, i3, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public static final void n(bpy bpyVar, bpy bpyVar2, boolean z, iy5 iy5Var, Function0 function0, Function1 function1, Function2 function2, rk5 rk5Var, int i2, int i3) {
        int i4;
        Function2 function3;
        boolean z2;
        Function2 function4;
        f6s f6sVarE;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(357380461);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(bpyVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(bpyVar2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.i(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.f(iy5Var.ordinal()) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar.j(function0) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i5 = i3 & 64;
        if (i5 == 0) {
            if ((1572864 & i2) == 0) {
                function3 = function2;
                i4 |= wceVar.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            }
            if ((599187 & i4) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i5 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                int i6 = i4 << 3;
                c(null, bpyVar, bpyVar2, iy5Var, z, function1, szr.K(286351244, wceVar, new bj(function4, iy5Var, z, function0)), wceVar, (i6 & 896) | (i6 & SyslogConstants.LOG_ALERT) | 1572870 | (i4 & 7168) | (57344 & (i4 << 6)) | (i4 & 458752));
            } else {
                wceVar.w0();
                function4 = function3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ow2(bpyVar, bpyVar2, z, iy5Var, function0, function1, function4, i2, i3);
            }
        }
        i4 |= 1572864;
        function3 = function2;
        if ((599187 & i4) != 599186) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i4 & 1, z2)) {
            if (i5 != 0) {
                function4 = null;
            } else {
                function4 = function3;
            }
            int i7 = i4 << 3;
            c(null, bpyVar, bpyVar2, iy5Var, z, function1, szr.K(286351244, wceVar, new bj(function4, iy5Var, z, function0)), wceVar, (i7 & 896) | (i7 & SyslogConstants.LOG_ALERT) | 1572870 | (i4 & 7168) | (57344 & (i4 << 6)) | (i4 & 458752));
        } else {
            wceVar.w0();
            function4 = function3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ow2(bpyVar, bpyVar2, z, iy5Var, function0, function1, function4, i2, i3);
        }
    }

    public static final void o(bpy bpyVar, bpy bpyVar2, i1r i1rVar, boolean z, iy5 iy5Var, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1399041158);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(bpyVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(bpyVar2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.f(i1rVar.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.i(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.f(iy5Var.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            int i4 = i3 << 3;
            c(i1rVar, bpyVar, bpyVar2, iy5Var, z, null, szr.K(1502550983, wceVar, new zw(function0, (byte) 7)), wceVar, ((i3 >> 3) & 7168) | ((i3 >> 6) & 14) | 1769472 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (57344 & i4));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq(bpyVar, bpyVar2, i1rVar, z, iy5Var, function0, i2);
        }
    }

    public static final String p(rie rieVar) {
        String strL = L(rieVar.a);
        String strL2 = L(rieVar.b);
        String strL3 = L(rieVar.c);
        return u.q(rr4.w(strL, ",red,square,TL\n", strL2, ",yellow,square,TR\n", strL3), ",green,square,BL\n", L(rieVar.d), ",blue,square,BR");
    }

    public static /* synthetic */ void r(e98 e98Var, Function0 function0, Function1 function1, int i2) {
        if ((i2 & 1) != 0) {
            function0 = new b97((byte) 21);
        }
        e98Var.e(function0, new b97((byte) 22), function1);
    }

    public static final uhl s(ycd ycdVar, Object obj, m7i m7iVar, k7i k7iVar, CoroutineContext coroutineContext, rk5 rk5Var, int i2) {
        Object[] objArr = {ycdVar, m7iVar, k7iVar, coroutineContext};
        wce wceVar = (wce) rk5Var;
        boolean zJ = ((((i2 & 7168) ^ 3072) > 2048 && wceVar.f(k7iVar.ordinal())) || (i2 & 3072) == 2048) | wceVar.j(m7iVar) | wceVar.j(coroutineContext) | wceVar.j(ycdVar);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (zJ || objO0 == pk5Var) {
            a01 a01Var = new a01((Object) m7iVar, (Object) k7iVar, (Object) coroutineContext, (Object) ycdVar, (Continuation) null, (byte) 16);
            wceVar.R0(a01Var);
            objO0 = a01Var;
        }
        Function2 function2 = (Function2) objO0;
        Object objO1 = wceVar.o0();
        if (objO1 == pk5Var) {
            objO1 = b.d(obj, vlf.t);
            wceVar.R0(objO1);
        }
        uhl uhlVar = (uhl) objO1;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 4);
        boolean zJ2 = wceVar.j(function2);
        Object objO2 = wceVar.o0();
        if (zJ2 || objO2 == pk5Var) {
            objO2 = new qqw(function2, uhlVar, null, (byte) 3);
            wceVar.R0(objO2);
        }
        isg.n(objArrCopyOf, (Function2) objO2, wceVar);
        return uhlVar;
    }

    public static final uhl t(ycd ycdVar, Object obj, l8i l8iVar, k7i k7iVar, CoroutineContext coroutineContext, rk5 rk5Var, int i2, int i3) {
        if ((i3 & 2) != 0) {
            l8iVar = (l8i) ((wce) rk5Var).n(s5j.a);
        }
        if ((i3 & 4) != 0) {
            k7iVar = k7i.STARTED;
        }
        k7i k7iVar2 = k7iVar;
        if ((i3 & 8) != 0) {
            coroutineContext = h.b;
        }
        return s(ycdVar, obj, l8iVar.getLifecycle(), k7iVar2, coroutineContext, rk5Var, (i2 & 14) | (((i2 >> 3) & 8) << 3) | (i2 & SyslogConstants.LOG_ALERT) | (i2 & 7168) | (57344 & i2));
    }

    public static final uhl u(c6x c6xVar, rk5 rk5Var, int i2) {
        l8i l8iVar = (l8i) ((wce) rk5Var).n(s5j.a);
        k7i k7iVar = k7i.STARTED;
        h hVar = h.b;
        Object value = c6xVar.getValue();
        m7i lifecycle = l8iVar.getLifecycle();
        int i3 = i2 & 14;
        int i4 = i2 << 3;
        return s(c6xVar, value, lifecycle, k7iVar, hVar, rk5Var, i3 | (i4 & 7168) | (i4 & 57344));
    }

    public static l61 v(b2p b2pVar, long j2, float f2, sd20 sd20Var, float f3, long j3, int i2) {
        float f4 = (i2 & 8) != 0 ? 0.46f : 0.5f;
        sd20 sd20Var2 = (i2 & 16) != 0 ? null : sd20Var;
        float f5 = (i2 & 32) != 0 ? 0.0f : f3;
        long j4 = (i2 & 64) != 0 ? vz4.j : j3;
        long jG = b2pVar.g();
        int i3 = (int) (jG >> 32);
        int i4 = (int) (jG & 4294967295L);
        l61 l61VarF = eo1.f((int) Float.intBitsToFloat(i3), (int) Float.intBitsToFloat(i4), 0, 28);
        d31 d31VarA = e31.a(l61VarF);
        m74 m74Var = new m74();
        m39 m39VarE = eo1.e();
        huh huhVar = huh.Ltr;
        l74 l74Var = m74Var.b;
        j39 j39Var = l74Var.a;
        huh huhVar2 = l74Var.b;
        float f6 = f4;
        k74 k74Var = l74Var.c;
        sd20 sd20Var3 = sd20Var2;
        float f7 = f5;
        long j5 = l74Var.d;
        l74Var.a = m39VarE;
        l74Var.b = huhVar;
        l74Var.c = d31VarA;
        l74Var.d = jG;
        d31VarA.q();
        b2p.f(b2pVar, m74Var, jG, null, 6);
        yr9.J0(m74Var, j2, Float.intBitsToFloat(i3) * f2, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i3) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i4) * f6)) & 4294967295L), 0.0f, null, SyslogConstants.LOG_CLOCK);
        if (sd20Var3 != null) {
            float fIntBitsToFloat = Float.intBitsToFloat(i3) * f7;
            float fIntBitsToFloat2 = (Float.intBitsToFloat(i3) - fIntBitsToFloat) / 2.0f;
            float fIntBitsToFloat3 = (Float.intBitsToFloat(i4) * f6) - (fIntBitsToFloat / 2.0f);
            rt60 rt60Var = m74Var.c;
            ((s0f) rt60Var.b).C(fIntBitsToFloat2, fIntBitsToFloat3);
            try {
                b2p.f(sd20Var3, m74Var, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), new ee3(j4, 5), 2);
                ((s0f) rt60Var.b).C(-fIntBitsToFloat2, -fIntBitsToFloat3);
            } catch (Throwable th) {
                ((s0f) rt60Var.b).C(-fIntBitsToFloat2, -fIntBitsToFloat3);
                throw th;
            }
        }
        d31VarA.i();
        l74Var.a = j39Var;
        l74Var.b = huhVar2;
        l74Var.c = k74Var;
        l74Var.d = j5;
        return l61VarF;
    }

    public static Bitmap w(byte[] bArr, int i2, int i3) throws IOException {
        BitmapFactory.Options options;
        int i4 = 0;
        if (i3 != -1) {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, i2, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = 1;
            for (int iMax = Math.max(options.outWidth, options.outHeight); iMax > i3; iMax /= 2) {
                options.inSampleSize *= 2;
            }
        } else {
            options = null;
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i2, options);
        if (options != null) {
            options.inSampleSize = 1;
        }
        if (bitmapDecodeByteArray == null) {
            throw ParserException.a("Could not decode image data", new IllegalStateException());
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            k1b k1bVar = new k1b(byteArrayInputStream);
            byteArrayInputStream.close();
            switch (k1bVar.f(1, "Orientation")) {
                case 3:
                case 4:
                    i4 = 180;
                    break;
                case 5:
                case 8:
                    i4 = 270;
                    break;
                case 6:
                case 7:
                    i4 = 90;
                    break;
            }
            if (i4 == 0) {
                return bitmapDecodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(i4);
            return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static void x(Canvas canvas, CharSequence charSequence, int i2, int i3, int i4, int i5, float f2, float f3, boolean z, Paint paint) {
        canvas.drawTextRun(charSequence, i2, i3, i4, i5, f2, f3, z, paint);
    }

    public static void y(Canvas canvas, char[] cArr, int i2, int i3, int i4, int i5, float f2, float f3, boolean z, Paint paint) {
        canvas.drawTextRun(cArr, i2, i3, i4, i5, f2, f3, z, paint);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    /* JADX WARN: Code duplicated, block: B:47:0x0108  */
    /* JADX WARN: Code duplicated, block: B:49:0x0113  */
    /* JADX WARN: Code duplicated, block: B:51:0x011b  */
    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0133  */
    /* JADX WARN: Code duplicated, block: B:58:0x013b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0144  */
    /* JADX WARN: Code duplicated, block: B:62:0x0158  */
    /* JADX WARN: Code duplicated, block: B:65:0x015f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0168  */
    /* JADX WARN: Code duplicated, block: B:70:0x0171  */
    /* JADX WARN: Code duplicated, block: B:73:0x0187  */
    /* JADX WARN: Code duplicated, block: B:78:0x0196  */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x018b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.f(r11, r1) == false) goto L87;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x0108, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList z(android.view.View r8, java.util.List r9, int r10, int r11, java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hvo.z(android.view.View, java.util.List, int, int, java.lang.String):java.util.ArrayList");
    }

    public abstract String q();
}
