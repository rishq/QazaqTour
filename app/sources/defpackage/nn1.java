package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.google.android.filament.Engine;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.date.GMTDateParser;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class nn1 {
    public static boolean a = false;
    public static final lav b = new lav(1.0f, 0.0f, 0.0f);
    public static final gh5 c = new gh5(false, -820714056, new rh5(12));
    public static final gh5 d = new gh5(false, 1233383440, new rh5(HttpConstants.CR));
    public static final gh5 e = new gh5(false, 1225990077, new rh5(14));
    public static final gh5 f = new gh5(false, -1535259574, new zh5(15));
    public static final gh5 g = new gh5(false, 125261518, new hi5(14));
    public static final gh5 h = new gh5(false, -1269492126, new qi5((byte) 14));
    public static final StackTraceElement[] i = new StackTraceElement[0];
    public static final char[] j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f'};
    public static final eig k = new eig((byte) 18, false);
    public static final int l = 9;
    public static final int m = 10;
    public static final int n = 12;

    public static final int A(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        return u84.O(j62.m, wceVar) + (-((u84.O(((Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a)).screenWidthDp, wceVar) - u84.O(280.0f, wceVar)) / 2));
    }

    public static boolean B() {
        return a;
    }

    public static final void C(Intent intent, u8h u8hVar, oul oulVar) {
        intent.getClass();
        u8hVar.getClass();
        if (oulVar != null) {
            intent.putExtra("CURRENT_NAVIGATION_ENTRY_KEY", u8hVar.c(jq6.i0(u8hVar.b, tos.b(oul.class)), oulVar));
        }
    }

    public static final void D(Engine engine) {
        engine.getClass();
        try {
            ect ectVar = gct.c;
            engine.destroy();
            Log.d("Sceneview", "Engine destroyed");
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
    }

    public static void E(HashMap map) {
        SharedPreferences sharedPreferences = y8c.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences == null) {
            return;
        }
        uuv uuvVar = uuv.DATASETID;
        Object obj = map.get(uuvVar.getRawValue());
        uuv uuvVar2 = uuv.URL;
        Object obj2 = map.get(uuvVar2.getRawValue());
        uuv uuvVar3 = uuv.ACCESSKEY;
        Object obj3 = map.get(uuvVar3.getRawValue());
        if (obj == null || obj2 == null || obj3 == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(uuvVar.getRawValue(), obj.toString());
        editorEdit.putString(uuvVar2.getRawValue(), obj2.toString());
        editorEdit.putString(uuvVar3.getRawValue(), obj3.toString());
        editorEdit.apply();
        ug5 ug5Var = ahj.d;
        ug5.q(ohj.APP_EVENTS, "nn1", " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", obj, obj2, obj3);
    }

    public static final o7l F(x5i x5iVar, vly vlyVar, e2o e2oVar, wrw wrwVar, boolean z) {
        l7l l7lVar = l7l.b;
        return z ? e78.p(l7lVar, new o5w(wrwVar, x5iVar, vlyVar, e2oVar, (byte) 3)) : l7lVar;
    }

    public static final o7l G(x5i x5iVar, vly vlyVar, e2o e2oVar) {
        return yg8.x(l7l.b, new lr((Object) x5iVar, (Object) vlyVar, (Object) e2oVar, (byte) 23));
    }

    public static final w7i H(Fragment fragment) {
        fragment.getClass();
        return vbh.B(fragment.getViewLifecycleOwner().getLifecycle());
    }

    public static final int I(s0i s0iVar) {
        List list = s0iVar.k;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += ((t0i) list.get(i3)).p;
        }
        return (i2 / list.size()) + s0iVar.q;
    }

    public static long J(double d2, DisplayMetrics displayMetrics) {
        return Math.round(d2 / ((double) displayMetrics.density));
    }

    public static byte[] K(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            k530.l("String must be of even-length");
            return null;
        }
        byte[] bArr = new byte[length / 2];
        for (int i2 = 0; i2 < length; i2 += 2) {
            bArr[i2 / 2] = (byte) (Character.digit(str.charAt(i2 + 1), 16) + (Character.digit(str.charAt(i2), 16) << 4));
        }
        return bArr;
    }

    public static final void a(dl dlVar, jm jmVar, i75 i75Var, Map map, c55 c55Var, q5z q5zVar, rk5 rk5Var, int i2) {
        c55 c55Var2;
        q5z q5zVar2;
        wce wceVar;
        int i3;
        q5z q5zVar3;
        c55 c55Var3;
        boolean z;
        Object obj;
        i75Var.getClass();
        map.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2076388314);
        int i4 = i2 | (wceVar2.j(dlVar) ? 4 : 2) | (wceVar2.j(jmVar) ? 32 : 16) | (wceVar2.j(i75Var) ? 256 : 128) | (wceVar2.h(map) ? 2048 : 1024) | 73728;
        boolean z2 = true;
        if (wceVar2.t0(i4 & 1, (74899 & i4) != 74898)) {
            wceVar2.y0();
            int i5 = i2 & 1;
            pk5 pk5Var = qk5.a;
            byte b2 = 6;
            if (i5 == 0 || wceVar2.R()) {
                Object objN = wceVar2.n(s3j.a);
                objN.getClass();
                ComponentActivity componentActivity = (ComponentActivity) objN;
                el20 el20Var = (el20) dlVar.c;
                hw6 defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                uos uosVar = tos.a;
                c55 c55Var4 = (c55) s9j.A(componentActivity, uosVar.b(c55.class), null, el20Var, defaultViewModelCreationExtras);
                boolean z3 = (i4 & 14) == 4 || wceVar2.j(dlVar);
                Object objO0 = wceVar2.o0();
                if (z3 || objO0 == pk5Var) {
                    objO0 = new w1(dlVar, b2);
                    wceVar2.R0(objO0);
                }
                Function1 function1 = (Function1) objO0;
                ol20 ol20VarA = r7j.a(wceVar2);
                if (ol20VarA == null) {
                    k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                ceh cehVarB = uosVar.b(q5z.class);
                swf swfVar = new swf((byte) 1);
                swfVar.w(uosVar.b(q5z.class), function1);
                i3 = i4 & (-516097);
                q5zVar3 = (q5z) s9j.A(ol20VarA, cehVarB, null, swfVar.x(), ol20VarA instanceof ijf ? ((ijf) ol20VarA).getDefaultViewModelCreationExtras() : fw6.b);
                c55Var3 = c55Var4;
            } else {
                wceVar2.w0();
                i3 = i4 & (-516097);
                c55Var3 = c55Var;
                q5zVar3 = q5zVar;
            }
            wceVar2.x();
            uhl uhlVarU = hvo.u(jmVar.g, wceVar2, 0);
            int i6 = i3 & 14;
            boolean z4 = i6 == 4 || wceVar2.h(dlVar);
            Object objO1 = wceVar2.o0();
            if (z4 || objO1 == pk5Var) {
                Set set = (Set) dlVar.e;
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : set) {
                    boolean z5 = z2;
                    if (hashSet.add(((d3i) obj2).b())) {
                        arrayList.add(obj2);
                    }
                    z2 = z5;
                }
                z = z2;
                int iA = rjk.a(jz4.q(10, arrayList));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA >= 16 ? iA : 16);
                for (Object obj3 : arrayList) {
                    linkedHashMap.put(((d3i) obj3).b(), obj3);
                }
                wceVar2.R0(linkedHashMap);
                obj = linkedHashMap;
            } else {
                z = true;
                obj = objO1;
            }
            Map map2 = (Map) obj;
            boolean zH = wceVar2.h(((im) uhlVarU.getValue()).a) | wceVar2.h(map2);
            Object objO2 = wceVar2.o0();
            if (zH || objO2 == pk5Var) {
                List list = ((im) uhlVarU.getValue()).a;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    d3i d3iVar = (d3i) map2.get((al) it.next());
                    if (d3iVar != null) {
                        arrayList2.add(d3iVar);
                    }
                }
                objO2 = isg.c0(arrayList2);
                wceVar2.R0(objO2);
            }
            tfg tfgVar = (tfg) objO2;
            s0o s0oVar = (s0o) dlVar.g;
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = b.d(Boolean.valueOf(!s0oVar.isConnected()), vlf.t);
                wceVar2.R0(objO3);
            }
            uhl uhlVar = (uhl) objO3;
            boolean zJ = wceVar2.j(s0oVar);
            Object objO4 = wceVar2.o0();
            if (zJ || objO4 == pk5Var) {
                objO4 = new e0((Object) s0oVar, (Object) uhlVar, (Continuation) null, (byte) 11);
                wceVar2.R0(objO4);
            }
            isg.k(wceVar2, s0oVar, (Function2) objO4);
            al alVar = ((im) uhlVarU.getValue()).b;
            int i7 = i3 & SyslogConstants.LOG_ALERT;
            int i8 = i3 & 896;
            int i9 = q5z.q;
            pjf.a(alVar, jmVar, i75Var, c55Var3, q5zVar3, wceVar2, 36864 | i7 | 576 | i8);
            c55 c55Var5 = c55Var3;
            q5z q5zVar4 = q5zVar3;
            Object objO5 = wceVar2.o0();
            if (objO5 == pk5Var) {
                objO5 = new k9(uhlVar, (byte) 3);
                wceVar2.R0(objO5);
            }
            Function0 function0 = (Function0) objO5;
            int i10 = i8 | i6 | 24648 | i7 | 512 | 4096;
            function0.getClass();
            Activity activity = (Activity) wceVar2.n(s3j.a);
            boolean zH2 = (((((i10 & 14) ^ 6) <= 4 || !wceVar2.h(dlVar)) && (i10 & 6) != 4) ? false : z) | wceVar2.h(activity) | (((((i10 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 || !wceVar2.h(jmVar)) && (i10 & 48) != 32) ? false : z);
            if ((((i10 & 896) ^ 384) <= 256 || !wceVar2.h(i75Var)) && (i10 & 384) != 256) {
                z = false;
            }
            boolean zH3 = zH2 | z | wceVar2.h(q5zVar4);
            Object objO6 = wceVar2.o0();
            if (zH3 || objO6 == pk5Var) {
                kk8 kk8Var = new kk8(activity, dlVar, jmVar, i75Var, q5zVar4, function0);
                wceVar2.R0(kk8Var);
                objO6 = kk8Var;
            }
            wce wceVar3 = wceVar2;
            b39.b(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(292856553, wceVar3, new em(q5zVar4, tfgVar, i75Var, c55Var5, map, jmVar, (kk8) objO6, uhlVarU, uhlVar, (byte) 0)), wceVar3, 3072, 6);
            q5zVar2 = q5zVar4;
            c55Var2 = c55Var5;
            wceVar = wceVar3;
        } else {
            wce wceVar4 = wceVar2;
            wceVar4.w0();
            c55Var2 = c55Var;
            q5zVar2 = q5zVar;
            wceVar = wceVar4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fm(dlVar, jmVar, i75Var, map, c55Var2, q5zVar2, i2, (byte) 0);
        }
    }

    public static final void b(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1267734161);
        int i3 = i2 | 6;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            chg chgVar = chg.v;
            l7l l7lVar = l7l.b;
            chgVar.s(l7lVar, wceVar, 6);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, (byte) 7);
        }
    }

    public static final void c(cpy cpyVar, ufx ufxVar, uiy uiyVar, o7l o7lVar, rk5 rk5Var, int i2) {
        ufxVar.getClass();
        uiyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1325187212);
        int i3 = i2 | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.h(ufxVar) ? 32 : 16) | (wceVar.f(uiyVar.ordinal()) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            vlf vlfVar = vlf.u;
            cpy apyVar = cpyVar == null ? new apy("") : cpyVar;
            int i4 = (i3 >> 6) & SyslogConstants.LOG_ALERT;
            int i5 = i3 << 6;
            vlfVar.I(apyVar, o7lVar, null, ufxVar, uiyVar, 0, 0, null, null, null, wceVar, i4 | (i5 & 7168) | (i5 & 57344), 0, 996);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) cpyVar, (Object) ufxVar, (Object) uiyVar, (Object) o7lVar, i2, (byte) 6);
        }
    }

    public static final void d(qrw qrwVar, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1377174147);
        int i3 = (wceVar.h(qrwVar) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        if (!wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            wceVar.w0();
        } else if (qrwVar instanceof prw) {
            wceVar.F0(614433383);
            wceVar.w(false);
        } else {
            if (!(qrwVar instanceof orw)) {
                throw yjx.p(wceVar, 614432281, false);
            }
            wceVar.F0(1867636092);
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            orw orwVar = (orw) qrwVar;
            e3o.c.k(orwVar.a, null, null, qw2.XSmall, wceVar, 27648, 6);
            vlf.u.J(dpy.f(orwVar.b), null, null, o29.d, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 998);
            wceVar.w(true);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(qrwVar, o7lVar, i2, (byte) 7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v17 */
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
    public static final void e(final qc5 qc5Var, final Function0 function0, final o7l o7lVar, final Function0 function1, Function0 function2, rk5 rk5Var, final int i2) {
        final Function0 function3;
        f6s f6sVarE;
        Function2 function4;
        pc5 pc5Var;
        l7l l7lVar;
        String str;
        boolean z;
        vlf vlfVar;
        ?? r10;
        boolean z2;
        String str2;
        String str3;
        vlf vlfVar2 = vlf.u;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2026749597);
        int i3 = i2 | (wceVar.h(qc5Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | 24576;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            Object objO0 = wceVar.o0();
            byte b3 = 15;
            Object obj = qk5.a;
            if (objO0 == obj) {
                objO0 = new te4(b3);
                wceVar.R0(objO0);
            }
            final Function0 function5 = (Function0) objO0;
            boolean z3 = qc5Var.e;
            i1r i1rVar = qc5Var.a;
            if (z3) {
                Object objO1 = wceVar.o0();
                Continuation continuation = null;
                if (objO1 == obj) {
                    objO1 = new mc5(function5, continuation, b2);
                    wceVar.R0(objO1);
                }
                isg.k(wceVar, null, (Function2) objO1);
                pc5 pc5Var2 = qc5Var.d;
                ufx ufxVarY = chj.Y(i1rVar);
                o7l o7lVarE = phw.e(yg8.n(hzg.i(o7lVar, pwt.b(y29.l)), ((tfx) chj.R(i1rVar)).a(wceVar, 0).a, bb20.k), 1.0f);
                boolean z4 = (i3 & SyslogConstants.LOG_ALERT) == 32;
                Object objO2 = wceVar.o0();
                if (z4 || objO2 == obj) {
                    objO2 = new aj(function0, (byte) 9);
                    wceVar.R0(objO2);
                }
                o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarE, false, null, null, (Function0) objO2, 15);
                float f2 = y29.E;
                o7l o7lVarE0 = ut3.E0(o7lVarC, new cso(f2, f2, f2, f2));
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarE0);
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
                l7l l7lVar2 = l7l.b;
                o7l o7lVarE2 = phw.e(l7lVar2, 1.0f);
                ofj ofjVar = al6.h;
                ja3 ja3Var = jy9.m;
                idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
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
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, l7lVar2);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA, wa1Var);
                h7z.f(wceVar, q2qVarP3, wa1Var2);
                u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF3, wa1Var4);
                idu iduVarA2 = hdu.a(al6.b, ja3Var, wceVar, 48);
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
                i1r.Companion.getClass();
                h1r.a(i1rVar).e(k1r.Small, wceVar, 6);
                cpy cpyVar = qc5Var.b;
                if (cpyVar == null) {
                    wceVar.F0(-1153596810);
                    wceVar.w(false);
                    l7lVar = l7lVar2;
                    z = false;
                    pc5Var = pc5Var2;
                    vlfVar = vlfVar2;
                    str = null;
                } else {
                    wceVar.F0(-1153596809);
                    zfx.b.getClass();
                    pc5Var = pc5Var2;
                    l7lVar = l7lVar2;
                    vlf vlfVar3 = vlfVar2;
                    str = null;
                    vlfVar3.t(cpyVar, uiy.Size50, ut3.J0(l7lVar2, y29.C, 0.0f, 0.0f, 0.0f, 14), false, null, null, null, ufxVarY, null, null, 0, 0, null, 0, wceVar, 48, 0, 32504);
                    Unit unit = Unit.a;
                    z = false;
                    wceVar.w(false);
                    vlfVar = vlfVar3;
                }
                wceVar.w(true);
                cpy cpyVar2 = qc5Var.c;
                if (cpyVar2 == null) {
                    wceVar.F0(-201369228);
                    wceVar.w(z);
                    r10 = z;
                    z2 = true;
                } else {
                    wceVar.F0(-201369227);
                    zfx.b.getClass();
                    e78.d(wceVar, phw.g(l7lVar, y29.A));
                    vlfVar.t(cpyVar2, riy.Size100, null, false, null, null, null, l29.d, null, null, 0, 0, null, 0, wceVar, 48, 0, 32508);
                    Unit unit2 = Unit.a;
                    r10 = 0;
                    wceVar.w(false);
                    z2 = true;
                }
                wceVar.w(z2);
                vlf vlfVar4 = vlf.j;
                x8g x8gVarB = pc5Var.b();
                a8g a8gVar = a8g.SMALL;
                bpy bpyVarA = pc5Var.a();
                if (bpyVarA == 0) {
                    wceVar.F0(488183817);
                    wceVar.w(r10);
                    str2 = str;
                } else {
                    wceVar.F0(-1092630792);
                    String strC = bpyVarA.c(wceVar, r10);
                    wceVar.w(r10);
                    str2 = strC;
                }
                bpy bpyVarC = pc5Var.c();
                if (bpyVarC == 0) {
                    wceVar.F0(488269129);
                    wceVar.w(r10);
                    str3 = str;
                } else {
                    wceVar.F0(-1092628040);
                    String strC2 = bpyVarC.c(wceVar, r10);
                    wceVar.w(r10);
                    str3 = strC2;
                }
                vlfVar4.x(x8gVarB, str2, str3, null, false, a8gVar, null, null, function1, wceVar, (234881024 & (i3 << 15)) | 196608, 216);
                wceVar.w(z2);
                wceVar.w(z2);
                function3 = function5;
            } else {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b4 = 0;
                function4 = new Function2(qc5Var, function0, o7lVar, function1, function5, i2, b4) { // from class: lc5
                    public final /* synthetic */ byte b;
                    public final /* synthetic */ qc5 c;
                    public final /* synthetic */ Function0 d;
                    public final /* synthetic */ o7l e;
                    public final /* synthetic */ Function0 f;
                    public final /* synthetic */ Function0 g;

                    {
                        this.b = b4;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        switch (this.b) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int iI0 = p45.i0(1);
                                nn1.e(this.c, this.d, this.e, this.f, this.g, (rk5) obj2, iI0);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int iI1 = p45.i0(1);
                                nn1.e(this.c, this.d, this.e, this.f, this.g, (rk5) obj2, iI1);
                                break;
                        }
                        return Unit.a;
                    }
                };
            }
            f6sVarE.d = function4;
        }
        wceVar.w0();
        function3 = function2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b5 = 1;
            function4 = new Function2(qc5Var, function0, o7lVar, function1, function3, i2, b5) { // from class: lc5
                public final /* synthetic */ byte b;
                public final /* synthetic */ qc5 c;
                public final /* synthetic */ Function0 d;
                public final /* synthetic */ o7l e;
                public final /* synthetic */ Function0 f;
                public final /* synthetic */ Function0 g;

                {
                    this.b = b5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    switch (this.b) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iI0 = p45.i0(1);
                            nn1.e(this.c, this.d, this.e, this.f, this.g, (rk5) obj2, iI0);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iI1 = p45.i0(1);
                            nn1.e(this.c, this.d, this.e, this.f, this.g, (rk5) obj2, iI1);
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function4;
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
    public static final void f(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-504448260);
        int i3 = i2 | 6;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            String strD0 = uq50.d0(wceVar, R.string.accessibility_sights_section_status_completed);
            ka3 ka3Var = jy9.g;
            l7l l7lVar = l7l.b;
            o7l o7lVarN = phw.n(l7lVar, 32.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN2 = yg8.n(o7lVarN, vy8.d.d(wceVar), pwt.a);
            boolean zH = wceVar.h(strD0);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new uk(strD0, (byte) 4);
                wceVar.R0(objO0);
            }
            o7l o7lVarB = yhv.b(o7lVarN2, (Function1) objO0);
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarB);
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
            ofj ofjVar = ofj.p;
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(bx8.t, null, null, m8g.Small, l29.d, wceVar, 3120, 4);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, (byte) 6);
        }
    }

    public static final void g(w5x w5xVar, yho yhoVar, w5x w5xVar2, Function1 function1, Function0 function0, lf7 lf7Var, boolean z, boolean z2, boolean z3, rk5 rk5Var, int i2) {
        boolean z4;
        wce wceVar;
        w5xVar.getClass();
        w5xVar2.getClass();
        function1.getClass();
        function0.getClass();
        lf7Var.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1634964829);
        byte b2 = 16;
        int i3 = (wceVar2.i(z3) ? 67108864 : 33554432) | i2 | (wceVar2.h(w5xVar) ? 4 : 2) | (wceVar2.h(yhoVar) ? 32 : 16) | (wceVar2.h(w5xVar2) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(function0) ? 16384 : 8192) | (wceVar2.h(lf7Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.i(z) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.i(z2) ? 8388608 : 4194304);
        if (wceVar2.t0(i3 & 1, (38347923 & i3) != 38347922)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = pqw.b(new rd1(w5xVar, (byte) 15));
                wceVar2.R0(objO0);
            }
            w5x w5xVar3 = (w5x) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = pqw.b(new rd1(w5xVar, b2));
                wceVar2.R0(objO1);
            }
            z4 = z2;
            wceVar = wceVar2;
            j62.g(w5xVar3, lf7Var, ((Boolean) ((w5x) objO1).getValue()).booleanValue() && !z3, szr.K(-1989779692, wceVar2, new mk7(w5xVar, yhoVar, z, z2, z3, function1, lf7Var)), szr.K(1304131733, wceVar2, new dy(z4, (Object) w5xVar2, (Object) function0, (byte) 7)), wceVar, ((i3 >> 12) & SyslogConstants.LOG_ALERT) | 27654);
        } else {
            z4 = z2;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk7(w5xVar, yhoVar, w5xVar2, function1, function0, lf7Var, z, z4, z3, i2);
        }
    }

    public static final void h(w5x w5xVar, Function1 function1, Function1 function2, Function0 function0, Function1 function3, Function1 function4, o7l o7lVar, rk5 rk5Var, int i2) {
        w5x w5xVar2 = w5xVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2133792043);
        int i3 = i2 | (wceVar.h(w5xVar2) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | (wceVar.j(function3) ? 16384 : 8192) | (wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i3 & 1, (i3 & 599187) != 599186)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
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
            l7l l7lVar = l7l.b;
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            w5xVar2 = w5xVar;
            j740.g(((nk7) w5xVar.getValue()).c, fk3.a.a(l7lVar, jy9.h), bpa.f(null, 3), bpa.g(null, 3), null, szr.K(181329153, wceVar, new kzh((Object) function1, (Object) function2, (Object) function0, (Object) w5xVar, (byte) 8)), wceVar, 200064, 16);
            j740.g(((nk7) w5xVar2.getValue()).f, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(966068586, wceVar, new jk7(function3, w5xVar2)), wceVar, 200064, 18);
            wceVar.w(true);
            if (((nk7) w5xVar2.getValue()).g) {
                wceVar.F0(-1008595435);
                zfx.b.getClass();
                e78.d(wceVar, phw.g(l7lVar, y29.C));
                ta20.n(((nk7) w5xVar2.getValue()).h, function4, phw.e(l7lVar, 1.0f), wceVar, ((i3 >> 12) & SyslogConstants.LOG_ALERT) | 384);
                wceVar.w(false);
            } else {
                wceVar.F0(-1008305213);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf((Object) w5xVar2, (Object) function1, (Object) function2, (Object) function0, (Object) function3, (b4e) function4, (Object) o7lVar, i2, (byte) 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void i(final s6w s6wVar, r3c r3cVar, final huj hujVar, final boolean z, k7w k7wVar, final Function0 function0, final uad uadVar, final q3c q3cVar, final q5z q5zVar, final rhb rhbVar, qhb qhbVar, rk5 rk5Var, final int i2) {
        int i3;
        k7w k7wVar2;
        wce wceVar;
        qhb qhbVar2;
        r3c r3cVar2;
        String strB0;
        String strC0;
        pk5 pk5Var;
        char c2;
        int i4;
        wce wceVar2;
        qhb qhbVar3;
        uad uadVar2;
        pk5 pk5Var2;
        ofy ofyVar;
        Object adbVar;
        int i5;
        q3c q3cVar2;
        uhl uhlVar;
        boolean z2;
        boolean z3;
        wce wceVar3;
        int i6;
        int i7;
        vlf vlfVar = vlf.t;
        r3cVar.getClass();
        hujVar.getClass();
        k7wVar.getClass();
        function0.getClass();
        uadVar.getClass();
        jad jadVar = uadVar.g;
        q3cVar.getClass();
        q5zVar.getClass();
        wce wceVar4 = (wce) rk5Var;
        wceVar4.H0(-314371981);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar4.h(s6wVar) : wceVar4.j(s6wVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar4.h(r3cVar) : wceVar4.j(r3cVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? wceVar4.h(hujVar) : wceVar4.j(hujVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar4.i(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar4.h(k7wVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar4.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i2 & 1572864) == 0) {
            i3 |= (i2 & 2097152) == 0 ? wceVar4.h(uadVar) : wceVar4.j(uadVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= wceVar4.h(q3cVar) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= (i2 & 134217728) == 0 ? wceVar4.h(q5zVar) : wceVar4.j(q5zVar) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= wceVar4.j(rhbVar) ? 536870912 : 268435456;
        }
        int i8 = i3;
        char c3 = wceVar4.h(qhbVar) ? (char) 4 : (char) 2;
        if (wceVar4.t0(i8 & 1, ((i8 & 306783379) == 306783378 && (c3 & 3) == 2) ? false : true)) {
            Object objO0 = wceVar4.o0();
            pk5 pk5Var3 = qk5.a;
            if (objO0 == pk5Var3) {
                objO0 = b.d(null, vlfVar);
                wceVar4.R0(objO0);
            }
            uhl uhlVar2 = (uhl) objO0;
            Object objO1 = wceVar4.o0();
            if (objO1 == pk5Var3) {
                objO1 = b.d(null, vlfVar);
                wceVar4.R0(objO1);
            }
            uhl uhlVar3 = (uhl) objO1;
            qhbVar.a.invoke(s6wVar, Float.valueOf((int) (((i2i) ((e430) wceVar4.n(lm5.u))).b() & 4294967295L)));
            int i9 = i8 >> 3;
            int i10 = (i9 & 14) | 8;
            int i11 = i8 >> 15;
            int i12 = i11 & 896;
            int i13 = (i9 & SyslogConstants.LOG_ALERT) | i10 | i12;
            int i14 = uad.t;
            int i15 = ((i8 >> 9) & 7168) | i13 | 4096;
            boolean z4 = ((p7k) hvo.u(jadVar.c, wceVar4, 0).getValue()).e;
            uhl uhlVarD0 = ut3.d0((g1s) q3cVar.c.e, wceVar4, 0);
            boolean zH = wceVar4.h((Set) uhlVarD0.getValue());
            Object objO2 = wceVar4.o0();
            byte b2 = 12;
            if (zH || objO2 == pk5Var3) {
                objO2 = pqw.b(new ki7(uhlVarD0, b2));
                wceVar4.R0(objO2);
            }
            w5x w5xVar = (w5x) objO2;
            List listM0 = CollectionsKt.M0((Set) uhlVarD0.getValue());
            listM0.getClass();
            wceVar4.F0(-1105020584);
            ArrayList arrayList = new ArrayList();
            Iterator it = listM0.iterator();
            while (it.hasNext()) {
                Iterator it2 = it;
                Object next = it2.next();
                if (((qlo) next).getParentOverlayType() == null) {
                    arrayList.add(next);
                }
                it = it2;
            }
            int size = arrayList.size();
            if (size == 0) {
                strC0 = hza.d(wceVar4, 1256324324, R.string.overlays_none_selected, wceVar4, false);
                wceVar4.w(false);
            } else {
                wceVar4.F0(1256391594);
                wceVar4.w(false);
                wceVar4.F0(-1067848447);
                List listF0 = CollectionsKt.F0(3, arrayList);
                ArrayList arrayList2 = new ArrayList(jz4.q(10, listF0));
                Iterator it3 = listF0.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(uq50.d0(wceVar4, mcj.U((qlo) it3.next())));
                }
                wceVar4.w(false);
                int size2 = size - arrayList2.size();
                if (size2 < 0) {
                    size2 = 0;
                }
                String strD0 = uq50.d0(wceVar4, R.string.and_word);
                if (size2 > 0) {
                    wceVar4.F0(1256632123);
                    arrayList2 = CollectionsKt.t0(arrayList2, ((Resources) wceVar4.n(AndroidCompositionLocals_androidKt.c)).getQuantityString(R.plurals.other_word, size2));
                    wceVar4.w(false);
                } else {
                    wceVar4.F0(1256714645);
                    wceVar4.w(false);
                }
                strD0.getClass();
                int size3 = arrayList2.size();
                if (size3 == 0) {
                    strB0 = "";
                } else if (size3 == 1) {
                    strB0 = (String) arrayList2.get(0);
                } else if (size3 != 2) {
                    strB0 = CollectionsKt.b0(CollectionsKt.R(1, arrayList2), ", ", null, null, null, 62) + ServerSentEventKt.SPACE + strD0 + ServerSentEventKt.SPACE + CollectionsKt.d0(arrayList2);
                } else {
                    strB0 = CollectionsKt.b0(arrayList2, d6e.B(ServerSentEventKt.SPACE, strD0, ServerSentEventKt.SPACE), null, null, null, 62);
                }
                strC0 = uq50.c0(R.string.overlays_selected_full_sentence, new Object[]{uq50.V(R.plurals.overlays_selected_prefix, size, new Object[]{Integer.valueOf(size)}, wceVar4), strB0}, wceVar4);
                wceVar4.w(false);
            }
            String str = strC0;
            boolean zF = wceVar4.f(((Number) w5xVar.getValue()).intValue()) | ((((i15 & 14) ^ 6) > 4 && wceVar4.h(r3cVar)) || (i15 & 6) == 4) | ((((i15 & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar4.h(hujVar)) || (i15 & 48) == 32) | wceVar4.i(z4);
            Object objO3 = wceVar4.o0();
            if (zF || objO3 == pk5Var3) {
                pk5Var = pk5Var3;
                c2 = 0;
                i4 = 8388608;
                wceVar2 = wceVar4;
                objO3 = pqw.b(new qd1((Object) hujVar, (Object) r3cVar, z4, (Object) str, (Object) w5xVar, (byte) 1));
                wceVar2.R0(objO3);
            } else {
                pk5Var = pk5Var3;
                c2 = 0;
                i4 = 8388608;
                wceVar2 = wceVar4;
            }
            w5x w5xVar2 = (w5x) objO3;
            final int iIntValue = ((Number) rhbVar.e.invoke()).intValue();
            final j39 j39Var = (j39) wceVar2.n(lm5.h);
            WeakHashMap weakHashMap = p530.x;
            final float fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
            h7w h7wVar = (h7w) s6wVar.f.get(f7w.MidExpanded);
            final uhl uhlVarN0 = al6.N0(Float.valueOf(h7wVar != null ? h7wVar.a : 0.0f), wceVar2);
            final uhl uhlVarN1 = al6.N0(Float.valueOf(s6wVar.e()), wceVar2);
            final uhl uhlVarN2 = al6.N0(Float.valueOf(s6wVar.c()), wceVar2);
            Object objO4 = wceVar2.o0();
            if (objO4 == pk5Var) {
                objO4 = pqw.b(new Function0() { // from class: rv3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float fFloatValue = ((Number) uhlVarN1.getValue()).floatValue() - Math.max(((Number) uhlVarN2.getValue()).floatValue(), ((Number) uhlVarN0.getValue()).floatValue());
                        j39 j39Var2 = j39Var;
                        return new mug(((long) Math.min(-iIntValue, (int) ((j39Var2.x0(y29.A) + (fFloatValue - ((int) j39Var2.x0(fA)))) * (-1.0f)))) & 4294967295L);
                    }
                });
                wceVar2.R0(objO4);
            }
            w5x w5xVar3 = (w5x) objO4;
            uhl uhlVarU = hvo.u(q3cVar.N2, wceVar2, 0);
            uhl uhlVarU2 = hvo.u((g1s) q3cVar.h.g, wceVar2, 0);
            int i16 = uad.t;
            int i17 = i8 >> 18;
            int i18 = i17 & SyslogConstants.LOG_ALERT;
            w5x w5xVarM = waj.M(jadVar.c, wceVar2);
            uhl uhlVarU3 = hvo.u(q3cVar.j.d, wceVar2, 0);
            boolean zH2 = wceVar2.h((List) w5xVarM.getValue()) | wceVar2.h((cr1) uhlVarU3.getValue());
            Object objO5 = wceVar2.o0();
            if (zH2 || objO5 == pk5Var) {
                qhbVar3 = qhbVar;
                uadVar2 = uadVar;
                pk5Var2 = pk5Var;
                xq1 xq1Var = new xq1((List) w5xVarM.getValue(), (cr1) uhlVarU3.getValue(), q3cVar, new a8b(uadVar, (byte) 0), new a8b(uadVar, (byte) 1), qhbVar.n, new p37(qhbVar, (byte) 24));
                wceVar2.R0(xq1Var);
                objO5 = xq1Var;
            } else {
                pk5Var2 = pk5Var;
                uadVar2 = uadVar;
                qhbVar3 = qhbVar;
            }
            xq1 xq1Var2 = (xq1) objO5;
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar2, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            boolean zH3 = wceVar2.h(w5xVar3);
            Object objO6 = wceVar2.o0();
            if (zH3 || objO6 == pk5Var2) {
                objO6 = new rd1(w5xVar3, (byte) 18);
                wceVar2.R0(objO6);
            }
            Function0 function1 = (Function0) objO6;
            String str2 = r11.a;
            t7k t7kVar = r11.b;
            ofy ofyVar2 = r11.c;
            un8 un8Var = rhbVar.d;
            acb acbVar = qhbVar3.b;
            ybb ybbVar = qhbVar3.c;
            z7b z7bVar = qhbVar3.d;
            int i19 = i8 & 29360128;
            boolean z5 = i19 == i4;
            Object objO7 = wceVar2.o0();
            if (z5 || objO7 == pk5Var2) {
                ofyVar = ofyVar2;
                i5 = i19;
                adbVar = new adb(1, q3cVar, q3c.class, "onMapPinClick", "onMapPinClick(Lcom/qazaqtour/shared/flexmap/android/models/layers/MapPin;)V", 0, (byte) 5);
                wceVar2.R0(adbVar);
            } else {
                adbVar = objO7;
                ofyVar = ofyVar2;
                i5 = i19;
            }
            Function1 function2 = (Function1) ((dfh) adbVar);
            boolean zBooleanValue = ((Boolean) uhlVarU.getValue()).booleanValue();
            boolean z6 = i5 == 8388608;
            Object objO8 = wceVar2.o0();
            if (z6 || objO8 == pk5Var2) {
                adb adbVar2 = new adb(1, q3cVar, q3c.class, "onFeaturePinClick", "onFeaturePinClick(Lcom/qazaqtour/shared/flexmap/ui/model/FeatureData;)V", 0, (byte) 6);
                wceVar2.R0(adbVar2);
                objO8 = adbVar2;
            }
            Function1 function3 = (Function1) ((dfh) objO8);
            boolean z7 = i5 == 8388608;
            Object objO9 = wceVar2.o0();
            if (z7 || objO9 == pk5Var2) {
                q3cVar2 = q3cVar;
                adb adbVar3 = new adb(1, q3cVar2, q3c.class, "onCommunityWaypointClick", "onCommunityWaypointClick(Lcom/qazaqtour/flexmap/ui/providers/mapbox/waypoints/CommunityWaypointFeatureData;)V", 0, (byte) 7);
                wceVar2.R0(adbVar3);
                objO9 = adbVar3;
            } else {
                q3cVar2 = q3cVar;
            }
            Function1 function4 = (Function1) ((dfh) objO9);
            int i20 = i8 & 3670016;
            boolean z8 = (i5 == 8388608) | (i20 == 1048576 || ((i8 & 2097152) != 0 && wceVar2.j(uadVar2)));
            Object objO10 = wceVar2.o0();
            if (z8 || objO10 == pk5Var2) {
                objO10 = new p2a(q3cVar2, uadVar2, (byte) 9);
                wceVar2.R0(objO10);
            }
            Function0 function5 = (Function0) objO10;
            boolean z9 = (i5 == 8388608) | (i20 == 1048576 || ((i8 & 2097152) != 0 && wceVar2.j(uadVar2)));
            Object objO11 = wceVar2.o0();
            if (z9 || objO11 == pk5Var2) {
                objO11 = new b6a((Object) q3cVar2, (Object) uadVar2, (byte) 11);
                wceVar2.R0(objO11);
            }
            Function1 function6 = (Function1) objO11;
            boolean z10 = (i5 == 8388608) | ((c3 & 14) == 4);
            Object objO12 = wceVar2.o0();
            if (z10 || objO12 == pk5Var2) {
                objO12 = new b6a((Object) q3cVar2, (Object) qhbVar3, (byte) 12);
                wceVar2.R0(objO12);
            }
            Function1 function7 = (Function1) objO12;
            Object objO13 = wceVar2.o0();
            if (objO13 == pk5Var2) {
                objO13 = new vf(uhlVar2, (byte) 27);
                wceVar2.R0(objO13);
            }
            Function1 function8 = (Function1) objO13;
            Object objO14 = wceVar2.o0();
            if (objO14 == pk5Var2) {
                uhlVar = uhlVar3;
                objO14 = new vf(uhlVar, (byte) 28);
                wceVar2.R0(objO14);
            } else {
                uhlVar = uhlVar3;
            }
            uhl uhlVar4 = uhlVar;
            pk5 pk5Var4 = pk5Var2;
            wce wceVar5 = wceVar2;
            gn1.m(function1, uadVar2, q3cVar2, str2, t7kVar, ofyVar, un8Var, acbVar, ybbVar, z7bVar, function2, zBooleanValue, uhlVarU2, function3, function4, function5, function6, function7, function8, (Function1) objO14, wceVar5, 64 | (i11 & SyslogConstants.LOG_ALERT) | i12 | 2097152);
            v9r v9rVar = (v9r) r22.getValue();
            int i21 = 39;
            if (v9rVar == null) {
                wceVar5.F0(1638314988);
                wceVar5.w(false);
                z2 = false;
            } else {
                wceVar5.F0(1638314989);
                Object objO15 = wceVar5.o0();
                if (objO15 == pk5Var4) {
                    objO15 = new g4b((byte) 12);
                    wceVar5.R0(objO15);
                }
                Function0 function9 = (Function0) objO15;
                z2 = false;
                waj.x(function9, new vd9(i21, 0 == true ? 1 : 0), false, szr.K(808227259, wceVar5, new lk7(v9rVar, r22, (byte) 24)), wceVar5, 3510, 0);
                Unit unit = Unit.a;
                wceVar5.w(false);
            }
            k330 k330Var = (k330) uhlVar4.getValue();
            if (k330Var == null) {
                wceVar5.F0(1638830425);
                wceVar5.w(z2);
                z3 = z2;
                wceVar3 = wceVar5;
            } else {
                wceVar5.F0(1638830426);
                Object objO16 = wceVar5.o0();
                if (objO16 == pk5Var4) {
                    objO16 = new g4b(HttpConstants.CR);
                    wceVar5.R0(objO16);
                }
                z3 = false;
                waj.x((Function0) objO16, new vd9(i21, 0 == true ? 1 : 0), false, szr.K(-1271613125, wceVar5, new ld7(k330Var, uhlVar4, (byte) 1)), wceVar5, 3510, 0);
                wceVar3 = wceVar5;
                Unit unit2 = Unit.a;
                wceVar3.w(false);
            }
            double dDoubleValue = ((Number) rhbVar.f.invoke()).doubleValue();
            qhbVar2 = qhbVar;
            vi7 vi7Var = qhbVar2.f;
            int i22 = i5;
            boolean z11 = i22 == 8388608 ? true : z3;
            Object objO17 = wceVar3.o0();
            if (z11 || objO17 == pk5Var4) {
                i6 = 8388608;
                i7 = i22;
                z7b z7bVar2 = new z7b(0, q3cVar, q3c.class, "consumeDownloadAreaBottomSheetEvent", "consumeDownloadAreaBottomSheetEvent()V", 0, (byte) 25);
                wceVar3.R0(z7bVar2);
                objO17 = z7bVar2;
            } else {
                i7 = i22;
                i6 = 8388608;
            }
            Function0 function10 = (Function0) ((dfh) objO17);
            boolean z12 = i7 == i6;
            Object objO18 = wceVar3.o0();
            if (z12 || objO18 == pk5Var4) {
                z7b z7bVar3 = new z7b(0, q3cVar, q3c.class, "onCloseDownloadAreaClick", "onCloseDownloadAreaClick()V", 0, (byte) 26);
                wceVar3.R0(z7bVar3);
                objO18 = z7bVar3;
            }
            Function0 function11 = (Function0) ((dfh) objO18);
            boolean z13 = i7 == i6;
            Object objO19 = wceVar3.o0();
            if (z13 || objO19 == pk5Var4) {
                z7b z7bVar4 = new z7b(0, q3cVar, q3c.class, "onDownloadAreaClick", "onDownloadAreaClick()V", 0, (byte) 27);
                wceVar3.R0(z7bVar4);
                objO19 = z7bVar4;
            }
            Function0 function12 = (Function0) ((dfh) objO19);
            acb acbVar2 = qhbVar2.g;
            boolean z14 = i7 == i6;
            Object objO20 = wceVar3.o0();
            if (z14 || objO20 == pk5Var4) {
                adb adbVar4 = new adb(1, q3cVar, q3c.class, "onDownloadAreaInfoToastShown", "onDownloadAreaInfoToastShown(Lcom/qazaqtour/shared/download/area/ui/DownloadAreaToastType;)V", 0, (byte) 4);
                wceVar3.R0(adbVar4);
                objO20 = adbVar4;
            }
            int i23 = i8 >> 6;
            wce wceVar6 = wceVar3;
            cb60.f(r3cVar, z, k7wVar, dDoubleValue, vi7Var, function10, function11, function12, acbVar2, (Function1) ((dfh) objO20), wceVar6, (i23 & 896) | i10 | (i23 & SyslogConstants.LOG_ALERT));
            k7wVar2 = k7wVar;
            r3cVar2 = r3cVar;
            zgb zgbVar = (zgb) w5xVar2.getValue();
            ybb ybbVar2 = qhbVar2.h;
            z7b z7bVar5 = qhbVar2.j;
            z7b z7bVar6 = qhbVar2.i;
            z7b z7bVar7 = qhbVar2.k;
            o7l o7lVarA = fk3.a.a(ut3.J0(l7lVar, 0.0f, cn1.b0(wceVar6, k7wVar2.g), 0.0f, 0.0f, 13), jy9.e);
            int i24 = (i8 >> 12) & SyslogConstants.LOG_ALERT;
            int i25 = q5z.q;
            l6z.a(zgbVar, function0, q5zVar, ybbVar2, z7bVar5, z7bVar6, z7bVar7, o7lVarA, xq1Var2, wceVar6, i24 | 512 | (i17 & 896));
            wceVar = wceVar6;
            ml6.f(r3cVar2, qhbVar2.l, qhbVar2.m, wceVar, i10);
            b8b.a(xq1Var2, q3cVar, ((Number) rhbVar.g.invoke()).intValue(), qhbVar2.o, wceVar, i18);
            wceVar.w(true);
        } else {
            k7wVar2 = k7wVar;
            wceVar = wceVar4;
            qhbVar2 = qhbVar;
            r3cVar2 = r3cVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final r3c r3cVar3 = r3cVar2;
            final k7w k7wVar3 = k7wVar2;
            final qhb qhbVar4 = qhbVar2;
            f6sVarE.d = new Function2() { // from class: shb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    nn1.i(s6wVar, r3cVar3, hujVar, z, k7wVar3, function0, uadVar, q3cVar, q5zVar, rhbVar, qhbVar4, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void j(tfg tfgVar, c4e c4eVar, o7l o7lVar, rk5 rk5Var, int i2) {
        tfgVar.getClass();
        List list = tfgVar.b;
        c4eVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1930739039);
        int i3 = i2 | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.j(c4eVar) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            boolean zF = wceVar.f(list.size());
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zF || objO0 == pk5Var) {
                objO0 = Integer.valueOf(Math.min(2, list.size() - 1));
                wceVar.R0(objO0);
            }
            e1i e1iVarA = h1i.a(((Number) objO0).intValue(), A(wceVar), wceVar, 0);
            float f2 = j62.m;
            cso csoVarM = ut3.M(2, 70.0f, 0.0f);
            j42 j42Var = new j42(2.0f, true, new b31((byte) 25));
            e1iVarA.getClass();
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new ti5((byte) 11);
                wceVar.R0(objO1);
            }
            y3e y3eVar = (y3e) objO1;
            wceVar.G0(340674139);
            giv givVar = giv.l;
            ch8 ch8VarA = hxw.a(wceVar);
            qzw qzwVar = vpw.a;
            wceVar.G0(-1015087902);
            wceVar.G0(511388516);
            boolean zH = wceVar.h(e1iVarA) | wceVar.h(givVar);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new x0i(e1iVarA, givVar);
                wceVar.R0(objO2);
            }
            wceVar.w(false);
            x0i x0iVar = (x0i) objO2;
            wceVar.w(false);
            x0iVar.getClass();
            y3eVar.getClass();
            wceVar.G0(1638456080);
            Object[] objArr = {x0iVar, ch8VarA, qzwVar, y3eVar};
            wceVar.G0(-568225417);
            int i4 = 0;
            boolean zH2 = false;
            for (int i5 = 4; i4 < i5; i5 = 4) {
                zH2 |= wceVar.h(objArr[i4]);
                i4++;
            }
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var) {
                objO3 = new upw(x0iVar, ch8VarA, qzwVar, y3eVar);
                wceVar.R0(objO3);
            }
            wceVar.w(false);
            upw upwVar = (upw) objO3;
            wceVar.w(false);
            wceVar.w(false);
            boolean zH3 = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32) | wceVar.h(e1iVarA);
            Object objO4 = wceVar.o0();
            if (zH3 || objO4 == pk5Var) {
                objO4 = new gd8((Object) tfgVar, (Object) e1iVarA, (Object) c4eVar, (byte) 12);
                wceVar.R0(objO4);
            }
            p45.f(o7lVar, e1iVarA, csoVarM, j42Var, null, upwVar, false, null, (Function1) objO4, wceVar, ((i3 >> 6) & 14) | 24960, 424);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kic(tfgVar, c4eVar, o7lVar, i2, (byte) 0);
        }
    }

    public static final void k(o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1957896053);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            List listJ = iz4.j(1, 2, 3);
            boolean zF = wceVar.f(listJ.size());
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zF || objO0 == pk5Var) {
                objO0 = Integer.valueOf(listJ.size() / 2);
                wceVar.R0(objO0);
            }
            e1i e1iVarA = h1i.a(((Number) objO0).intValue(), A(wceVar), wceVar, 0);
            cso csoVarM = ut3.M(2, j62.m, 0.0f);
            j42 j42Var = new j42(2.0f, true, new b31((byte) 25));
            boolean zH = wceVar.h(e1iVarA);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new b6a((Object) listJ, (Object) e1iVarA, (byte) 24);
                wceVar.R0(objO1);
            }
            o7lVar2 = o7lVar;
            p45.f(o7lVar2, e1iVarA, csoVarM, j42Var, null, null, false, null, (Function1) objO1, wceVar, (i3 & 14) | 12607872, 360);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar2, i2, (byte) 28);
        }
    }

    public static final void l(Function1 function1, rk5 rk5Var, int i2) {
        pk5 pk5Var;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(144933533);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            tff[] tffVarArrValues = tff.values();
            ArrayList arrayList = new ArrayList(tffVarArrValues.length);
            for (tff tffVar : tffVarArrValues) {
                arrayList.add(Integer.valueOf(tffVar.getTextResId()));
            }
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = b.d(arrayList.get(0), vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            int iIntValue = ((Number) uhlVar.component1()).intValue();
            Function1 function1Component2 = uhlVar.component2();
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarE, py8.d.d(wceVar), bb20.k);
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
            WeakHashMap weakHashMap = p530.x;
            Function1 function2 = function1Component2;
            o7l o7lVarC = yhv.c(phw.e(ut3.I0(ut3.E0(l7lVar, uq50.j(wsy.a(wceVar).e, wceVar)), 24.0f, 16.0f, 24.0f, 24.0f), 1.0f), false, new gru((byte) 23));
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarC);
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
            pk5 pk5Var3 = pk5Var2;
            vlf.u.y(new bpy(R.string.menu_sort_by), ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 32.0f, 7), null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24624, 0, 1004);
            wceVar.F0(-688543294);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Number) it.next()).intValue();
                fb20 fb20Var = fb20.n;
                boolean z = iIntValue2 == iIntValue;
                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                ofj ofjVar = al6.h;
                Function1 function3 = function2;
                boolean zH = wceVar.h(function3) | wceVar.f(iIntValue2);
                Object objO1 = wceVar.o0();
                if (zH) {
                    pk5Var = pk5Var3;
                } else {
                    pk5Var = pk5Var3;
                    if (objO1 == pk5Var) {
                    }
                    wce wceVar2 = wceVar;
                    function2 = function3;
                    fb20Var.w(z, (Function0) objO1, o7lVarE2, false, ofjVar, null, false, szr.K(-304116999, wceVar, new x25((byte) 3, iIntValue2, false)), wceVar2, 12607872, SyslogConstants.LOG_AUDIT);
                    wceVar = wceVar2;
                    pk5Var3 = pk5Var;
                }
                objO1 = new ura((Object) function3, iIntValue2, (Object) function1, (byte) 2);
                wceVar.R0(objO1);
                wce wceVar3 = wceVar;
                function2 = function3;
                fb20Var.w(z, (Function0) objO1, o7lVarE2, false, ofjVar, null, false, szr.K(-304116999, wceVar, new x25((byte) 3, iIntValue2, false)), wceVar3, 12607872, SyslogConstants.LOG_AUDIT);
                wceVar = wceVar3;
                pk5Var3 = pk5Var;
            }
            jwo.r(wceVar, false, true, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new de(function1, i2, (byte) 11);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r14v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v10 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v10 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v10 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v10 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v11 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v11 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v11 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v11 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v12 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v12 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v13 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v13 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v14 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v14 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v15 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v15 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v16 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v16 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v17 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v17 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v18 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v18 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v19 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v19 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v2 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v2 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v2 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v2 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v4 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v4 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v4 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v4 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v5 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v5 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v5 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v5 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v7 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v7 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v7 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v7 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v8 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v8 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v8 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v8 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v1 wce, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    public static final void m(rd30 rd30Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        boolean z;
        wce wceVar2;
        vlf vlfVar;
        wce wceVar3;
        wce wceVar4;
        rd30 rd30Var2 = rd30Var;
        vlf vlfVar2 = vlf.u;
        function0.getClass();
        wce wceVar5 = (wce) rk5Var;
        wceVar5.H0(-2035618604);
        if ((i2 & 48) == 0) {
            i3 = (wceVar5.h(rd30Var2) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar5.j(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar5.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar5.t0(i3 & 1, (i3 & 1169) != 1168)) {
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar5, 0);
            int iHashCode = Long.hashCode(wceVar5.T);
            q2q q2qVarP = wceVar5.p();
            o7l o7lVarF = e78.F(wceVar5, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar5.J0();
            if (wceVar5.S) {
                wceVar5.o(vuhVar);
            } else {
                wceVar5.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar5, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar5, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar5, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar5, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar5, o7lVarF, wa1Var4);
            tc30 tc30Var = rd30Var2.c;
            ce30 ce30Var = rd30Var2.b;
            yfx yfxVar = ce30Var.e;
            String str = tc30Var.a;
            String str2 = tc30Var.b;
            yh6 yh6Var = ofj.g;
            o7l o7lVarN = jq6.n(1.0f, phw.e(l7l.b, 1.0f), false);
            int i4 = i3 & 896;
            boolean z2 = i4 == 256;
            Object objO0 = wceVar5.o0();
            Object obj = qk5.a;
            if (z2 || objO0 == obj) {
                objO0 = new qk(function0, (byte) 17);
                wceVar5.R0(objO0);
            }
            Function1 function1 = (Function1) objO0;
            boolean z3 = i4 == 256;
            Object objO1 = wceVar5.o0();
            if (z3 || objO1 == obj) {
                objO1 = new qk(function0, (byte) 18);
                wceVar5.R0(objO1);
            }
            p45.b(str, str2, o7lVarN, null, null, function1, (Function1) objO1, yh6Var, wceVar5, 384, 6, 64120);
            ofj ofjVar = al6.h;
            uvh uvhVar = new uvh(1.0f, true);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(ut3.J0(uvhVar, 0.0f, y29.G, 0.0f, y29.F * 2.0f, 5), y29.E * 2.0f, 0.0f, 2);
            x05 x05VarA2 = v05.a(ofjVar, ia3Var, wceVar5, 6);
            int iHashCode2 = Long.hashCode(wceVar5.T);
            q2q q2qVarP2 = wceVar5.p();
            o7l o7lVarF2 = e78.F(wceVar5, o7lVarH0);
            wceVar5.J0();
            if (wceVar5.S) {
                wceVar5.o(vuhVar);
            } else {
                wceVar5.U0();
            }
            h7z.f(wceVar5, x05VarA2, wa1Var);
            h7z.f(wceVar5, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar5, wa1Var3, wceVar5, qa0Var);
            h7z.f(wceVar5, o7lVarF2, wa1Var4);
            rd30Var2 = rd30Var;
            cpy cpyVar = rd30Var2.d;
            if (cpyVar == null) {
                wceVar5.F0(-1532597538);
                z = false;
                wceVar5.w(false);
                vlfVar = vlfVar2;
                wceVar2 = wceVar5;
            } else {
                z = false;
                wceVar5.F0(-1532597537);
                vlf vlfVar3 = vlfVar2;
                vlfVar3.I(cpyVar, null, null, yfxVar, uiy.Size300, 0, 0, null, null, null, wceVar5, 24576, 0, 998);
                wce wceVar6 = wceVar5;
                Unit unit = Unit.a;
                wceVar6.w(false);
                vlfVar = vlfVar3;
                wceVar2 = wceVar6;
            }
            cpy cpyVar2 = rd30Var2.e;
            if (cpyVar2 == null) {
                wceVar2.F0(-1532314973);
                wceVar2.w(z);
                wceVar3 = wceVar2;
            } else {
                wceVar2.F0(-1532314972);
                ufx ufxVar = ce30Var.g;
                wce wceVar7 = wceVar2;
                vlfVar.y(cpyVar2, null, null, ufxVar == null ? yfxVar : ufxVar, riy.Size500, null, null, 0, 0, null, wceVar7, 24576, 0, 998);
                wce wceVar8 = wceVar7;
                Unit unit2 = Unit.a;
                wceVar8.w(z);
                wceVar3 = wceVar8;
            }
            cpy cpyVar3 = rd30Var2.f;
            if (cpyVar3 == null) {
                wceVar3.F0(-1532011266);
                wceVar3.w(z);
                wceVar4 = wceVar3;
            } else {
                wceVar3.F0(-1532011265);
                wce wceVar9 = wceVar3;
                vlfVar.I(cpyVar3, null, null, yfxVar, uiy.Size100, 0, 0, null, null, null, wceVar9, 24576, 0, 998);
                wce wceVar10 = wceVar9;
                Unit unit3 = Unit.a;
                wceVar10.w(z);
                wceVar4 = wceVar10;
            }
            wceVar4.w(r5);
            wceVar4.w(true);
            wceVar = wceVar4;
        } else {
            wceVar5.w0();
            wceVar = wceVar5;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) rd30Var2, (Object) function0, (Object) o7lVar, i2, (byte) 14);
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
    public static final void n(float f2, int i2, rk5 rk5Var, o7l o7lVar) {
        byte b2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-937209905);
        int i3 = (wceVar.e(f2) ? 4 : 2) | i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            String strC0 = uq50.c0(R.string.accessibility_sights_section_status_in_progress, new Object[]{String.valueOf((int) (100.0f * f2))}, wceVar);
            mx8 mx8Var = zfx.a;
            long jD = vy8.d.d(wceVar);
            long jD2 = l29.d.d(wceVar);
            float fX0 = ((j39) wceVar.n(lm5.h)).x0(3.0f);
            o7lVar2 = l7l.b;
            o7l o7lVarN = phw.n(o7lVar2, 32.0f);
            boolean zH = wceVar.h(strC0);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new uk(strC0, (byte) 3);
                wceVar.R0(objO0);
            }
            o7l o7lVarB = yhv.b(o7lVarN, (Function1) objO0);
            boolean zG = wceVar.g(jD) | wceVar.e(fX0) | ((i3 & 14) == 4) | wceVar.g(jD2);
            Object objO1 = wceVar.o0();
            if (zG || objO1 == pk5Var) {
                g90 g90Var = new g90(jD, fX0, f2, jD2);
                wceVar.R0(g90Var);
                objO1 = g90Var;
            }
            b2 = 0;
            o41.a(0, wceVar, o7lVarB, (Function1) objO1);
        } else {
            b2 = 0;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h90(f2, o7lVar2, i2, b2);
        }
    }

    public static final void o(cpy cpyVar, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(410763907);
        int i3 = (wceVar.h(cpyVar) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            vlf vlfVar = vlf.u;
            tbi tbiVar = p80.a;
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            Boolean bool = Boolean.TRUE;
            int i4 = (i3 & 14) | 100687872 | (i3 & SyslogConstants.LOG_ALERT);
            tbi tbiVar2 = tbi.d;
            vlfVar.I(cpyVar, o7lVar, null, o29Var, uiyVar, 0, 0, null, bool, tbiVar, wceVar, i4, 0, 228);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hy(cpyVar, o7lVar, i2, (byte) 1);
        }
    }

    public static final void p(qu7 qu7Var, Function1 function1, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(18450887);
        int i3 = (wceVar.h(qu7Var) ? 4 : 2) | i2 | (wceVar.j(function1) ? 32 : 16);
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(ut3.H0(l7lVar, 90.0f, 0.0f, 2), 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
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
            owt owtVar = qdv.a;
            elv.q.N(qu7Var.b, qu7Var.a, function1, fk3.a.a(l7lVar, jy9.g), false, false, false, null, wceVar, (i3 << 3) & 896, 240);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(qu7Var, function1, i2, b2);
        }
    }

    public static final void q(our ourVar, Function1 function1, Function1 function2, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-950150419);
        int i3 = (wceVar.h(ourVar) ? 4 : 2) | i2 | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(new z1o(0L), vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            j39 j39Var = (j39) wceVar.n(lm5.h);
            String strD0 = uq50.d0(wceVar, R.string.accessibility_custom_routes_quick_action_menu_button_content_description);
            boolean zH = ((i3 & 896) == 256) | wceVar.h(j39Var);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new lr((Object) uhlVar, (Object) function2, (Object) j39Var, (byte) 28);
                wceVar.R0(objO1);
            }
            o7l o7lVarF = eo1.F(l7l.b, (Function1) objO1);
            boolean zH2 = wceVar.h(strD0);
            Object objO2 = wceVar.o0();
            if (zH2 || objO2 == pk5Var) {
                objO2 = new uk(strD0, (byte) 14);
                wceVar.R0(objO2);
            }
            o7l o7lVarC = yhv.c(o7lVarF, true, (Function1) objO2);
            if (ourVar instanceof kur) {
                wceVar.F0(-909878525);
                wceVar.w(false);
            } else {
                wceVar.F0(-909899264);
                wceVar.F0(1910956988);
                String strD1 = uq50.d0(wceVar, ourVar.b());
                boolean zH3 = wceVar.h(function1);
                Object objO3 = wceVar.o0();
                if (zH3 || objO3 == pk5Var) {
                    objO3 = new x5(function1, uhlVar, (byte) 15);
                    wceVar.R0(objO3);
                }
                o7lVarC = a930.v(o7lVarC, strD1, (Function0) objO3, 1);
                wceVar.w(false);
                wceVar.w(false);
            }
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarC);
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
            h7z.f(wceVar, o7lVarF2, ik5.d);
            k4q.c(null, ourVar, function0, wceVar, ((i3 >> 3) & 896) | ((i3 << 3) & SyslogConstants.LOG_ALERT));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) ourVar, (Object) function1, (Object) function2, (Object) function0, i2, (byte) 0);
        }
    }

    public static final void r(w5x w5xVar, yho yhoVar, boolean z, boolean z2, Function1 function1, Function1 function2, Function1 function3, Function0 function0, Function1 function4, Function1 function5, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1526436418);
        int i3 = i2 | (wceVar2.h(w5xVar) ? 4 : 2) | (wceVar2.h(yhoVar) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128) | (wceVar2.i(z2) ? 2048 : 1024) | (wceVar2.j(function1) ? 16384 : 8192) | (wceVar2.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function0) ? 8388608 : 4194304) | (wceVar2.j(function4) ? 67108864 : 33554432) | (wceVar2.j(function5) ? 536870912 : 268435456);
        if (wceVar2.t0(i3 & 1, (306783379 & i3) != 306783378)) {
            zfx.b.getClass();
            float f2 = y29.E;
            j42 j42Var = new j42(f2, true, new b31((byte) 25));
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(phw.v(ut3.F0(l7lVar, f2), 3), 1.0f);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            wceVar = wceVar2;
            j740.b(y05.a, !z2, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(1142023692, wceVar2, new dl4((Object) w5xVar, function2, function3, function0, function4, function5, (byte) 4)), wceVar, 1600518, 18);
            if (z) {
                wceVar.F0(392747308);
                cac.a(gbc.a(wceVar), new bpy(R.string.accessibility_fall_foliage_week_picker), phw.e(l7lVar, 1.0f), wceVar, 384, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(392995246);
                wceVar.w(false);
            }
            if (yhoVar == null) {
                wceVar.F0(393044442);
                wceVar.w(false);
            } else {
                wceVar.F0(393044443);
                if (yhoVar.a() == qlo.HeatmapOverlay) {
                    wceVar.F0(1151895888);
                    v5g.t(yhoVar, function1, phw.e(l7lVar, 1.0f), wceVar, ((i3 >> 9) & SyslogConstants.LOG_ALERT) | 384);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1152122157);
                    tho.f(yhoVar, function1, phw.e(l7lVar, 1.0f), wceVar, ((i3 >> 9) & SyslogConstants.LOG_ALERT) | 384);
                    wceVar.w(false);
                }
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ik7(w5xVar, yhoVar, z, z2, function1, function2, function3, function0, function4, function5, o7lVar2, i2);
        }
    }

    public static String s(Resources resources, double d2, boolean z, String str) {
        char c2;
        if (resources.getString(R.string.preference_coordinates_decimal_degrees).equals(str)) {
            return Double.toString(d2);
        }
        if (!resources.getString(R.string.preference_coordinates_deg_min_sec).equals(str)) {
            return "";
        }
        if (z) {
            c2 = d2 >= 0.0d ? 'N' : 'S';
        } else {
            c2 = d2 >= 0.0d ? 'E' : 'W';
        }
        double dAbs = Math.abs(d2);
        double d3 = (int) dAbs;
        double d4 = dAbs - d3;
        double d5 = (int) (d4 * 60.0d);
        return String.format(Locale.US, "%d° %d'%d\"%c", Integer.valueOf((int) d3), Integer.valueOf((int) d5), Integer.valueOf((int) ((d4 - (d5 / 60.0d)) * 3600.0d)), Character.valueOf(c2));
    }

    public static final String t(String str, xh8 xh8Var) {
        xh8Var.getClass();
        return "Cannot deserialize " + str + " with '" + tos.a.b(xh8Var.getClass()).A() + "'. This serializer can only be used with SavedStateDecoder. Use 'decodeFromSavedState' instead.";
    }

    public static final double u(double d2) {
        double dM = ghj.M(d2);
        return Math.sqrt((Math.pow(Math.sin(dM) * 4.040829980355529E13d, 2.0d) + Math.pow(Math.cos(dM) * 4.0680631590769E13d, 2.0d)) / (Math.pow(Math.sin(dM) * 6356752.3d, 2.0d) + Math.pow(Math.cos(dM) * 6378137.0d, 2.0d)));
    }

    public static final void v() {
        try {
            e4f e4fVar = new e4f(null, Intrinsics.j("/cloudbridge_settings", y8c.b()), null, v4g.GET, new mn1((byte) 0));
            ug5 ug5Var = ahj.d;
            ug5.q(ohj.APP_EVENTS, "nn1", " \n\nCreating Graph Request: \n=============\n%s\n\n ", e4fVar);
            e4fVar.d();
        } catch (JSONException e2) {
            ug5 ug5Var2 = ahj.d;
            ug5.q(ohj.APP_EVENTS, "nn1", " \n\nGraph Request Exception: \n=============\n%s\n\n ", lza.b(e2));
        }
    }

    public static final String w(String str, taa taaVar) {
        taaVar.getClass();
        return "Cannot serialize " + str + " with '" + tos.a.b(taaVar.getClass()).A() + "'. This serializer can only be used with SavedStateEncoder. Use 'encodeToSavedState' instead.";
    }

    public static final boolean x(int i2, int i3) {
        return i2 == i3;
    }

    public static String y(Activity activity) {
        try {
            ActivityInfo activityInfo = activity.getPackageManager().getActivityInfo(activity.getComponentName(), 128);
            activityInfo.getClass();
            CharSequence title = activity.getTitle();
            title.getClass();
            if (!StringsKt.T(title)) {
                return activity.getTitle().toString();
            }
            int i2 = activityInfo.labelRes;
            if (i2 != 0) {
                String string = activity.getString(i2);
                string.getClass();
                return string;
            }
            CharSequence charSequence = activityInfo.nonLocalizedLabel;
            charSequence.getClass();
            if (!StringsKt.T(charSequence)) {
                return activityInfo.nonLocalizedLabel.toString();
            }
            String str = activityInfo.name;
            str.getClass();
            if (StringsKt.T(str)) {
                String localClassName = activity.getLocalClassName();
                localClassName.getClass();
                return localClassName;
            }
            String str2 = activityInfo.name;
            str2.getClass();
            return str2;
        } catch (Exception unused) {
            return activity.getApplicationInfo().loadLabel(activity.getPackageManager()).toString();
        }
    }

    public static final double z(f8j f8jVar, f8j f8jVar2, boolean z) {
        f8jVar.getClass();
        f8jVar2.getClass();
        j8j j8jVarE = f8jVar.e();
        j8jVarE.getClass();
        double dU = u(j8jVarE.a);
        j8j j8jVarE2 = f8jVar2.e();
        j8jVarE2.getClass();
        double dU2 = (u(j8jVarE2.a) + dU) * 0.5d;
        double dA = f8jVar.a();
        double d2 = f8jVar.d();
        double dA2 = f8jVar2.a();
        double d3 = f8jVar2.d();
        double dM = ghj.M(dA - dA2);
        double dM2 = ghj.M(dA);
        double dM3 = ghj.M(dA2);
        double dM4 = ghj.M(d2);
        double dM5 = ghj.M(d3);
        double dAsin = Math.asin(Math.sqrt((((1.0d - Math.cos(dM5 - dM4)) * (Math.cos(dM3) * Math.cos(dM2))) + (1.0d - Math.cos(dM))) / 2.0d)) * 2.0d * dU2;
        if (!z) {
            return dAsin;
        }
        double dAbs = Math.abs(f8jVar.f() - f8jVar2.f());
        return Math.sqrt((dAbs * dAbs) + (dAsin * dAsin));
    }
}
