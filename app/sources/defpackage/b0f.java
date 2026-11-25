package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.Trace;
import android.view.InputDevice;
import android.view.MotionEvent;
import androidx.compose.runtime.b;
import androidx.datastore.core.CorruptionException;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.areas.AreaTrailListActivity;
import com.google.gson.Gson;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b0f {
    public static final gh5 a = new gh5(false, 1293597228, new xx4((byte) 4));
    public static final gh5 b = new gh5(false, -126597343, new xx4((byte) 5));
    public static final gh5 c = new gh5(false, -906310363, new xx4((byte) 6));
    public static final gh5 d = new gh5(false, 1306425623, new xx4((byte) 7));
    public static final gh5 e = new gh5(false, -1831009383, new xx4((byte) 8));
    public static final gh5 f = new gh5(false, -474153882, new rh5(22));
    public static final gh5 g = new gh5(false, 1882678965, new yh5(24));
    public static final gh5 h = new gh5(false, 1704011583, new hi5(29));
    public static final gh5 i = new gh5(false, -2017691953, new li5(0));
    public static final ms7 j = new ms7((byte) 5);
    public static final zis k = new zis(0.0f, 0.0f, 10.0f, 10.0f);
    public static final v540 l = new v540((byte) 15);
    public static final /* synthetic */ int m = 0;

    public static boolean A(sqb sqbVar) {
        sqbVar.getClass();
        oqb oqbVar = sqbVar instanceof oqb ? (oqb) sqbVar : null;
        return (oqbVar != null ? oqbVar.c : null) == nqb.Poi;
    }

    public static final boolean B(yns ynsVar) {
        bos bosVar = ynsVar instanceof bos ? (bos) ynsVar : null;
        return (bosVar == null || bosVar.c() == null || bosVar.d()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:? A[LOOP:1: B:75:0x01eb->B:159:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:43:0x0120  */
    /* JADX WARN: Code duplicated, block: B:61:0x019b  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f1  */
    public static final Object C(vmh vmhVar, r310 r310Var, y3e y3eVar) {
        l5r l5rVarU;
        l5r l5rVarS;
        boolean z;
        fvd fvdVarF;
        jn4 jn4VarG;
        Object sdhVar;
        List list;
        Iterator it;
        tdh tdhVar;
        boolean z2;
        vmh vmhVar2;
        r310 r310Var2;
        Object objC;
        zad zadVarY;
        e0t e0tVar = e0t.w;
        vmhVar.getClass();
        y3eVar.getClass();
        if (d0f.I0(vmhVar)) {
            bgl bglVar = kwx.a;
            d0f.I0(vmhVar);
            zkh zkhVarI = z7j.I(vmhVar);
            zg1 annotations = vmhVar.getAnnotations();
            vmh vmhVarZ = d0f.Z(vmhVar);
            List listW = d0f.W(vmhVar);
            List listF0 = d0f.f0(vmhVar);
            ArrayList arrayList = new ArrayList(jz4.q(10, listF0));
            Iterator it2 = listF0.iterator();
            while (it2.hasNext()) {
                arrayList.add(((c410) it2.next()).b());
            }
            t210.c.getClass();
            ArrayList arrayListT0 = CollectionsKt.t0(arrayList, isg.Z(t210.d, kwx.a.f(), a.c(new d410(d0f.b0(vmhVar))), false));
            vcw vcwVarP = z7j.I(vmhVar).p();
            vcwVarP.getClass();
            return C(d0f.P(zkhVarI, annotations, vmhVarZ, listW, arrayListT0, vcwVarP, false).h0(vmhVar.d0()), r310Var, y3eVar);
        }
        vcw vcwVarZ = d0f.z(vmhVar);
        if (vcwVarZ == null && ((zadVarY = d0f.y(vmhVar)) == null || (vcwVarZ = d0f.J0(zadVarY)) == null)) {
            vcwVarZ = d0f.z(vmhVar);
            vcwVarZ.getClass();
        }
        y210 y210VarA1 = d0f.a1(vcwVarZ);
        if (d0f.o0(y210VarA1)) {
            y210VarA1.getClass();
            if (y210VarA1 instanceof y210) {
                do4 do4VarC = y210VarA1.C();
                do4VarC.getClass();
                l5rVarU = zkh.u((x9l) do4VarC);
            } else {
                wg3.l(fbu.g(tos.a, y210VarA1.getClass(), jg3.h("ClassicTypeSystemContext couldn't handle: ", y210VarA1, ", ")));
                l5rVarU = null;
            }
            if (l5rVarU != null) {
                switch (wdh.a[l5rVarU.ordinal()]) {
                    case 1:
                        tdhVar = udh.a;
                        break;
                    case 2:
                        tdhVar = udh.b;
                        break;
                    case 3:
                        tdhVar = udh.c;
                        break;
                    case 4:
                        tdhVar = udh.d;
                        break;
                    case 5:
                        tdhVar = udh.e;
                        break;
                    case 6:
                        tdhVar = udh.f;
                        break;
                    case 7:
                        tdhVar = udh.g;
                        break;
                    case 8:
                        tdhVar = udh.h;
                        break;
                    default:
                        k530.a();
                        return null;
                }
                if (d0f.A0(vmhVar)) {
                    z2 = true;
                } else {
                    evd evdVar = bbh.q;
                    evdVar.getClass();
                    if (d0f.i0(vmhVar, evdVar)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                sdhVar = vzd.k(tdhVar, z2);
            } else {
                y210VarA1.getClass();
                if (y210VarA1 instanceof y210) {
                    do4 do4VarC2 = y210VarA1.C();
                    do4VarC2.getClass();
                    l5rVarS = zkh.s((x9l) do4VarC2);
                } else {
                    wg3.l(fbu.g(tos.a, y210VarA1.getClass(), jg3.h("ClassicTypeSystemContext couldn't handle: ", y210VarA1, ", ")));
                    l5rVarS = null;
                }
                if (l5rVarS != null) {
                    sdhVar = w2l.P0("[" + vch.get(l5rVarS).getDesc());
                } else {
                    y210VarA1.getClass();
                    if (y210VarA1 instanceof y210) {
                        do4 do4VarC3 = y210VarA1.C();
                        if (do4VarC3 != null && zkh.K(do4VarC3)) {
                            z = true;
                        }
                        if (z) {
                            y210VarA1.getClass();
                            if (y210VarA1 instanceof y210) {
                                do4 do4VarC4 = y210VarA1.C();
                                do4VarC4.getClass();
                                int i2 = y69.a;
                                fvdVarF = w69.f((x9l) do4VarC4);
                                fvdVarF.getClass();
                            } else {
                                wg3.l(fbu.g(tos.a, y210VarA1.getClass(), jg3.h("ClassicTypeSystemContext couldn't handle: ", y210VarA1, ", ")));
                                fvdVarF = null;
                            }
                            String str = v6h.a;
                            jn4VarG = v6h.g(fvdVarF);
                            if (jn4VarG == null) {
                                sdhVar = null;
                            } else {
                                if (!r310Var.d) {
                                    list = v6h.o;
                                    if ((list instanceof Collection) || !list.isEmpty()) {
                                        it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (((u6h) it.next()).a.equals(jn4VarG)) {
                                                    sdhVar = null;
                                                }
                                            }
                                        }
                                    }
                                }
                                sdhVar = new sdh(wbh.b(jn4VarG));
                            }
                        } else {
                            sdhVar = null;
                        }
                    } else {
                        wg3.l(fbu.g(tos.a, y210VarA1.getClass(), jg3.h("ClassicTypeSystemContext couldn't handle: ", y210VarA1, ", ")));
                    }
                    z = false;
                    if (z) {
                        y210VarA1.getClass();
                        if (y210VarA1 instanceof y210) {
                            do4 do4VarC5 = y210VarA1.C();
                            do4VarC5.getClass();
                            int i3 = y69.a;
                            fvdVarF = w69.f((x9l) do4VarC5);
                            fvdVarF.getClass();
                        } else {
                            wg3.l(fbu.g(tos.a, y210VarA1.getClass(), jg3.h("ClassicTypeSystemContext couldn't handle: ", y210VarA1, ", ")));
                            fvdVarF = null;
                        }
                        String str2 = v6h.a;
                        jn4VarG = v6h.g(fvdVarF);
                        if (jn4VarG == null) {
                            sdhVar = null;
                        } else {
                            if (!r310Var.d) {
                                list = v6h.o;
                                if (list instanceof Collection) {
                                    it = list.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (((u6h) it.next()).a.equals(jn4VarG)) {
                                                sdhVar = null;
                                            }
                                        }
                                    }
                                } else {
                                    it = list.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (((u6h) it.next()).a.equals(jn4VarG)) {
                                                sdhVar = null;
                                            }
                                        }
                                    }
                                }
                            }
                            sdhVar = new sdh(wbh.b(jn4VarG));
                        }
                    } else {
                        sdhVar = null;
                    }
                }
            }
        } else {
            sdhVar = null;
        }
        if (sdhVar != null) {
            Object objK = vzd.k(sdhVar, r310Var.a);
            y3eVar.invoke(vmhVar, objK, r310Var);
            return objK;
        }
        y210 y210VarC0 = vmhVar.c0();
        if (y210VarC0 instanceof iyg) {
            iyg iygVar = (iyg) y210VarC0;
            vmh vmhVar3 = iygVar.b;
            if (vmhVar3 != null) {
                return C(z7j.U(vmhVar3), r310Var, y3eVar);
            }
            k530.h("There should be no intersection type in existing descriptors, but found: ".concat(CollectionsKt.b0(iygVar.c, null, null, null, null, 63)));
            return null;
        }
        do4 do4VarC6 = y210VarC0.C();
        if (do4VarC6 == null) {
            qfu.k(vmhVar, "no descriptor for type constructor of ");
            return null;
        }
        if (oua.f(do4VarC6)) {
            return new sdh("error/NonExistentClass");
        }
        boolean z3 = do4VarC6 instanceof x9l;
        if (z3 && zkh.z(vmhVar)) {
            if (vmhVar.R().size() != 1) {
                k530.o("arrays must have one type argument");
                return null;
            }
            c410 c410Var = (c410) vmhVar.R().get(0);
            vmh vmhVarB = c410Var.b();
            vmhVarB.getClass();
            if (c410Var.a() == sc20.IN_VARIANCE) {
                objC = new sdh("java/lang/Object");
            } else {
                sc20 sc20VarA = c410Var.a();
                sc20VarA.getClass();
                int i4 = q310.a[sc20VarA.ordinal()];
                if (i4 == 1 ? (r310Var2 = r310Var.e) != null : i4 == 2 ? (r310Var2 = r310Var.f) != null : (r310Var2 = r310Var.c) != null) {
                    r310Var = r310Var2;
                }
                objC = C(vmhVarB, r310Var, y3eVar);
            }
            return w2l.P0("[".concat(w2l.e1((udh) objC)));
        }
        if (!z3) {
            if (do4VarC6 instanceof t310) {
                vmh vmhVarM = z7j.M((t310) do4VarC6);
                if (vmhVar.d0()) {
                    vmhVarM = t410.g(vmhVarM);
                }
                return C(vmhVarM, r310Var, th5.e);
            }
            if ((do4VarC6 instanceof b89) && r310Var.g) {
                return C(((b89) do4VarC6).r0(), r310Var, y3eVar);
            }
            qfu.k(vmhVar, "Unknown type ");
            return null;
        }
        if (lmg.a(do4VarC6) && !r310Var.b && (vmhVar2 = (vmh) z0v.y(vmhVar, new HashSet())) != null) {
            return C(vmhVar2, new r310(r310Var.a, true, r310Var.c, r310Var.d, r310Var.e, r310Var.f, r310Var.g, r310Var.h), y3eVar);
        }
        x9l x9lVar = (x9l) do4VarC6;
        x9lVar.q0().getClass();
        if (x9lVar.L() == ln4.ENUM_ENTRY) {
            eh8 eh8VarH = x9lVar.h();
            eh8VarH.getClass();
            x9lVar = (x9l) eh8VarH;
        }
        x9l x9lVarC0 = x9lVar.q0();
        x9lVarC0.getClass();
        sdh sdhVar2 = new sdh(h(x9lVarC0, e0tVar));
        y3eVar.invoke(vmhVar, sdhVar2, r310Var);
        return sdhVar2;
    }

    public static Intent D(long j2, Context context) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) AreaTrailListActivity.class);
        intent.putExtra("areaIdKey", j2);
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object E(File file, Function1 function1, yk6 yk6Var) throws IOException {
        jxc jxcVar;
        if (yk6Var instanceof jxc) {
            jxcVar = (jxc) yk6Var;
            int i2 = jxcVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                jxcVar.j = i2 - Level.ALL_INT;
            } else {
                jxcVar = new jxc(yk6Var);
            }
        } else {
            jxcVar = new jxc(yk6Var);
        }
        Object obj = jxcVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i3 = jxcVar.j;
        try {
            if (i3 == 0) {
                hzg.W(obj);
                jxcVar.h = file;
                jxcVar.j = 1;
                Object objInvoke = function1.invoke(jxcVar);
                return objInvoke == obj2 ? obj2 : objInvoke;
            }
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            File file2 = jxcVar.h;
            hzg.W(obj);
            return obj;
        } catch (IOException e2) {
            if (e2 instanceof CorruptionException) {
                throw e2;
            }
            file.getClass();
            if (!file.exists()) {
                throw nie.r(file, e2);
            }
            if (file.isFile()) {
                if (file.canRead()) {
                    if (file.canWrite()) {
                        throw nie.r(file, e2);
                    }
                    throw nie.r(file, e2);
                }
                if (file.canWrite()) {
                    throw nie.r(file, e2);
                }
                throw nie.r(file, e2);
            }
            if (file.canRead()) {
                if (file.canWrite()) {
                    throw nie.r(file, e2);
                }
                throw nie.r(file, e2);
            }
            if (file.canWrite()) {
                throw nie.r(file, e2);
            }
            throw nie.r(file, e2);
        }
    }

    public static final x8g F(cy20 cy20Var) {
        cy20Var.getClass();
        switch (io5.a[cy20Var.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                mx8 mx8Var = mx8.a;
                return ix8.t;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                mx8 mx8Var2 = mx8.a;
                return ix8.u;
            case 13:
                mx8 mx8Var3 = mx8.a;
                return ix8.A;
            case 14:
            case 15:
                mx8 mx8Var4 = mx8.a;
                return hx8.p;
            case 16:
            case 17:
                mx8 mx8Var5 = mx8.a;
                return ex8.C;
            case 18:
                mx8 mx8Var6 = mx8.a;
                return gx8.r;
            case 19:
                mx8 mx8Var7 = mx8.a;
                return ex8.B;
            case 20:
            case 21:
                mx8 mx8Var8 = mx8.a;
                return ix8.l;
            case 22:
            case 23:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                mx8 mx8Var9 = mx8.a;
                return hx8.s;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                mx8 mx8Var10 = mx8.a;
                return kx8.m;
            default:
                k530.a();
                return null;
        }
    }

    public static final void a(o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(555490862);
        int i3 = i2 | 6;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            mx8 mx8Var = zfx.a;
            py8 py8Var = py8.d;
            gh5 gh5VarK = szr.K(1268644570, wceVar, new kb((byte) 10));
            l7l l7lVar = l7l.b;
            cpk.b(l7lVar, py8Var, 0.0f, 0.0f, null, gh5VarK, wceVar, 196614, 28);
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarE, y29.H, 0.0f, 2);
            x05 x05VarA = v05.a(al6.f, jy9.p, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            l7l l7lVar2 = l7lVar;
            vlfVar.y(new bpy(R.string.base_user_offline_sheet_title), null, new uhy(3), l29.d, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            vlfVar.C(jwo.g(l7lVar2, 8.0f, wceVar, R.string.base_user_offline_sheet_body), tiy.Size200, null, null, new uhy(3), o29.d, 0, 0, null, wceVar, 48, 0, 972);
            wceVar = wceVar;
            wceVar.w(true);
            o7lVar2 = l7lVar2;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar2, i2, (byte) 12);
        }
    }

    public static final void b(boolean z, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        Function0 function1;
        uhl uhlVar;
        pk5 pk5Var;
        boolean z2;
        uhl uhlVar2;
        boolean z3 = z;
        vlf vlfVar = vlf.t;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(814467489);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.i(z3) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        int i4 = i3;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO0);
            }
            uhl uhlVar3 = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var2) {
                objO1 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO1);
            }
            uhl uhlVar4 = (uhl) objO1;
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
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
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarO = o41.O(yg8.n(o7lVarD2, py8.d.d(wceVar), bb20.k));
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarO);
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
            a(null, wceVar, 0);
            zfx.b.getClass();
            e78.d(wceVar, phw.g(l7lVar, y29.G));
            jy9 jy9Var = jy9.r;
            bpy bpyVar = z ? new bpy(R.string.base_user_offline_sheet_cta) : new bpy(R.string.base_user_offline_sheet_sent);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var2) {
                objO2 = new k9(uhlVar3, (byte) 10);
                wceVar.R0(objO2);
            }
            bpy bpyVar2 = bpyVar;
            z3 = z;
            jy9Var.E(bpyVar2, null, (Function0) objO2, null, null, z3, false, null, null, 0, 0, wceVar, ((i4 << 15) & 458752) | 432, 4056);
            e78.d(wceVar, phw.g(l7lVar, y29.J));
            wceVar.w(true);
            if (((Boolean) uhlVar3.getValue()).booleanValue()) {
                wceVar.F0(83283889);
                ss4 ss4Var = ss4.i;
                bpy bpyVar3 = new bpy(R.string.base_user_offline_sheet_cta);
                bpy bpyVar4 = new bpy(R.string.pro_upsell_remind_me_button);
                boolean z4 = (i4 & SyslogConstants.LOG_ALERT) == 32;
                Object objO3 = wceVar.o0();
                pk5Var = pk5Var2;
                if (z4 || objO3 == pk5Var) {
                    function1 = function0;
                    uhlVar2 = uhlVar3;
                    uhlVar = uhlVar4;
                    objO3 = new ga(function1, uhlVar2, uhlVar, (byte) 9);
                    wceVar.R0(objO3);
                } else {
                    function1 = function0;
                    uhlVar2 = uhlVar3;
                    uhlVar = uhlVar4;
                }
                tb60 tb60Var = new tb60(bpyVar4, (Function0) objO3);
                bpy bpyVar5 = new bpy(R.string.cancel);
                Object objO4 = wceVar.o0();
                if (objO4 == pk5Var) {
                    objO4 = new k9(uhlVar2, (byte) 11);
                    wceVar.R0(objO4);
                }
                ss4Var.a(bpyVar3, tb60Var, new tb60(bpyVar5, (Function0) objO4), null, null, new bpy(R.string.base_user_offline_sheet_dialog_description), null, null, null, null, wceVar, 0, 0, 984);
                z2 = false;
                wceVar.w(false);
            } else {
                function1 = function0;
                uhlVar = uhlVar4;
                pk5Var = pk5Var2;
                z2 = false;
                wceVar.F0(84031547);
                wceVar.w(false);
            }
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar.F0(84128205);
                e3o e3oVar = e3o.u;
                o7l o7lVarA = fk3.a.a(l7lVar, jy9.j);
                iwy iwyVar = iwy.a;
                c39 c39Var = c39.SHORT;
                Object objO5 = wceVar.o0();
                if (objO5 == pk5Var) {
                    objO5 = new k9(uhlVar, (byte) 12);
                    wceVar.R0(objO5);
                }
                e3oVar.e(iwyVar, (Function0) objO5, o7lVarA, c39Var, null, lwy.b, null, null, false, null, uwm.b, wceVar, 224310, 960);
                wceVar.w(z2);
            } else {
                wceVar.F0(85166395);
                wceVar.w(z2);
            }
            wceVar.w(true);
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o73(z3, function1, i2);
        }
    }

    public static final void c(oh7 oh7Var, lf7 lf7Var, rk5 rk5Var, int i2) {
        int i3;
        oh7Var.getClass();
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-170929742);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(oh7Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 16;
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(lf7Var) ? 32 : 16;
        }
        if (!wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            wceVar.w0();
        } else if (oh7Var instanceof mh7) {
            wceVar.F0(-1054717098);
            wceVar.w(false);
        } else {
            if (!(oh7Var instanceof nh7)) {
                throw yjx.p(wceVar, -1054719293, false);
            }
            wceVar.F0(-1054714370);
            f((nh7) oh7Var, lf7Var, wceVar, i3 & 126);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(oh7Var, lf7Var, i2, b2);
        }
    }

    public static final void d(tfg tfgVar, qqu qquVar, lse lseVar, o7l o7lVar, e1i e1iVar, rk5 rk5Var, int i2) {
        int i3;
        e1i e1iVar2;
        wce wceVar;
        o7l o7lVar2;
        o7l o7lVar3;
        qquVar.getClass();
        lseVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1414757035);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(tfgVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar2.h(qquVar) : wceVar2.j(qquVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? wceVar2.h(lseVar) : wceVar2.j(lseVar) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        if ((i2 & 24576) == 0) {
            e1iVar2 = e1iVar;
            i4 |= wceVar2.h(e1iVar2) ? 16384 : 8192;
        } else {
            e1iVar2 = e1iVar;
        }
        if (wceVar2.t0(i4 & 1, (i4 & 9363) != 9362)) {
            wceVar2.y0();
            if ((i2 & 1) == 0 || wceVar2.R()) {
                o7lVar3 = l7l.b;
            } else {
                wceVar2.w0();
                o7lVar3 = o7lVar;
            }
            wceVar2.x();
            o7l o7lVarD = phw.d(o7lVar3, 1.0f);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarD, y29.G, 0.0f, 2);
            boolean z = ((i4 & SyslogConstants.LOG_ALERT) == 32 || ((i4 & 64) != 0 && wceVar2.j(qquVar))) | ((i4 & 14) == 4) | ((i4 & 896) == 256 || ((i4 & 512) != 0 && wceVar2.j(lseVar)));
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new gd8(tfgVar, qquVar, lseVar, b2);
                wceVar2.R0(objO0);
            }
            int i5 = (i4 >> 9) & SyslogConstants.LOG_ALERT;
            o7lVar2 = o7lVar3;
            wceVar = wceVar2;
            p45.d(o7lVarH0, e1iVar2, null, null, null, null, false, null, (Function1) objO0, wceVar, i5, 508);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob(tfgVar, qquVar, lseVar, o7lVar2, e1iVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ed A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:73:0x0104  */
    /* JADX WARN: Code duplicated, block: B:76:0x010f  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    public static final void e(o7l o7lVar, float f2, Function1 function1, boolean z, rk5 rk5Var, int i2, int i3) {
        int i4;
        float f3;
        int i5;
        Function1 function2;
        int i6;
        int i7;
        boolean z2;
        int i8;
        byte b2;
        boolean z3;
        float f4;
        Function1 function3;
        boolean z4;
        f6s f6sVarE;
        float f5;
        pk5 pk5Var;
        List listJ;
        boolean z5;
        boolean z6;
        Object objO0;
        Object objO1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1632785497);
        byte b3 = 4;
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i9 = i3 & 2;
        if (i9 == 0) {
            if ((i2 & 48) == 0) {
                f3 = f2;
                i4 |= wceVar.e(f3) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    function2 = function1;
                    if (wceVar.j(function2)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & 3072) == 0) {
                        z2 = z;
                        if (wceVar.i(z2)) {
                            i8 = 2048;
                        } else {
                            i8 = 1024;
                        }
                        i4 |= i8;
                    }
                    b2 = 1;
                    if ((i4 & 1171) != 1170) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (wceVar.t0(i4 & 1, z3)) {
                        if (i9 != 0) {
                            f5 = 0.7f;
                        } else {
                            f5 = f3;
                        }
                        pk5Var = qk5.a;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new bxe(b3);
                                wceVar.R0(objO1);
                            }
                            function2 = (Function1) objO1;
                        }
                        if (i7 != 0) {
                            z2 = false;
                        }
                        if (z2) {
                            listJ = iz4.j(new vz4(vz4.c(vz4.b, f5)), new vz4(vz4.i));
                        } else {
                            listJ = iz4.j(new vz4(vz4.i), new vz4(vz4.c(vz4.b, f5)));
                        }
                        boolean zJ = wceVar.j(listJ);
                        if ((i4 & 896) == 256) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        z6 = z5 | zJ;
                        objO0 = wceVar.o0();
                        if (z6 || objO0 == pk5Var) {
                            objO0 = new x03(listJ, function2, b2);
                            wceVar.R0(objO0);
                        }
                        rj3.a(yg8.x(o7lVar, (Function1) objO0), wceVar, 0);
                        f4 = f5;
                    } else {
                        wceVar.w0();
                        f4 = f3;
                    }
                    function3 = function2;
                    z4 = z2;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new tcd(o7lVar, f4, function3, z4, i2, i3);
                    }
                }
                i4 |= 3072;
                z2 = z;
                b2 = 1;
                if ((i4 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar.t0(i4 & 1, z3)) {
                    if (i9 != 0) {
                        f5 = 0.7f;
                    } else {
                        f5 = f3;
                    }
                    pk5Var = qk5.a;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new bxe(b3);
                            wceVar.R0(objO1);
                        }
                        function2 = (Function1) objO1;
                    }
                    if (i7 != 0) {
                        z2 = false;
                    }
                    if (z2) {
                        listJ = iz4.j(new vz4(vz4.c(vz4.b, f5)), new vz4(vz4.i));
                    } else {
                        listJ = iz4.j(new vz4(vz4.i), new vz4(vz4.c(vz4.b, f5)));
                    }
                    boolean zJ2 = wceVar.j(listJ);
                    if ((i4 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z5 | zJ2;
                    objO0 = wceVar.o0();
                    if (z6) {
                        objO0 = new x03(listJ, function2, b2);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new x03(listJ, function2, b2);
                        wceVar.R0(objO0);
                    }
                    rj3.a(yg8.x(o7lVar, (Function1) objO0), wceVar, 0);
                    f4 = f5;
                } else {
                    wceVar.w0();
                    f4 = f3;
                }
                function3 = function2;
                z4 = z2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new tcd(o7lVar, f4, function3, z4, i2, i3);
                }
            }
            i4 |= 384;
            function2 = function1;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    z2 = z;
                    if (wceVar.i(z2)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                b2 = 1;
                if ((i4 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar.t0(i4 & 1, z3)) {
                    if (i9 != 0) {
                        f5 = 0.7f;
                    } else {
                        f5 = f3;
                    }
                    pk5Var = qk5.a;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new bxe(b3);
                            wceVar.R0(objO1);
                        }
                        function2 = (Function1) objO1;
                    }
                    if (i7 != 0) {
                        z2 = false;
                    }
                    if (z2) {
                        listJ = iz4.j(new vz4(vz4.c(vz4.b, f5)), new vz4(vz4.i));
                    } else {
                        listJ = iz4.j(new vz4(vz4.i), new vz4(vz4.c(vz4.b, f5)));
                    }
                    boolean zJ3 = wceVar.j(listJ);
                    if ((i4 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z5 | zJ3;
                    objO0 = wceVar.o0();
                    if (z6) {
                        objO0 = new x03(listJ, function2, b2);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new x03(listJ, function2, b2);
                        wceVar.R0(objO0);
                    }
                    rj3.a(yg8.x(o7lVar, (Function1) objO0), wceVar, 0);
                    f4 = f5;
                } else {
                    wceVar.w0();
                    f4 = f3;
                }
                function3 = function2;
                z4 = z2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new tcd(o7lVar, f4, function3, z4, i2, i3);
                }
            }
            i4 |= 3072;
            z2 = z;
            b2 = 1;
            if ((i4 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i4 & 1, z3)) {
                if (i9 != 0) {
                    f5 = 0.7f;
                } else {
                    f5 = f3;
                }
                pk5Var = qk5.a;
                if (i5 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new bxe(b3);
                        wceVar.R0(objO1);
                    }
                    function2 = (Function1) objO1;
                }
                if (i7 != 0) {
                    z2 = false;
                }
                if (z2) {
                    listJ = iz4.j(new vz4(vz4.c(vz4.b, f5)), new vz4(vz4.i));
                } else {
                    listJ = iz4.j(new vz4(vz4.i), new vz4(vz4.c(vz4.b, f5)));
                }
                boolean zJ4 = wceVar.j(listJ);
                if ((i4 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z5 | zJ4;
                objO0 = wceVar.o0();
                if (z6) {
                    objO0 = new x03(listJ, function2, b2);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new x03(listJ, function2, b2);
                    wceVar.R0(objO0);
                }
                rj3.a(yg8.x(o7lVar, (Function1) objO0), wceVar, 0);
                f4 = f5;
            } else {
                wceVar.w0();
                f4 = f3;
            }
            function3 = function2;
            z4 = z2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new tcd(o7lVar, f4, function3, z4, i2, i3);
            }
        }
        i4 |= 48;
        f3 = f2;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                function2 = function1;
                if (wceVar.j(function2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    z2 = z;
                    if (wceVar.i(z2)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                b2 = 1;
                if ((i4 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar.t0(i4 & 1, z3)) {
                    if (i9 != 0) {
                        f5 = 0.7f;
                    } else {
                        f5 = f3;
                    }
                    pk5Var = qk5.a;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new bxe(b3);
                            wceVar.R0(objO1);
                        }
                        function2 = (Function1) objO1;
                    }
                    if (i7 != 0) {
                        z2 = false;
                    }
                    if (z2) {
                        listJ = iz4.j(new vz4(vz4.c(vz4.b, f5)), new vz4(vz4.i));
                    } else {
                        listJ = iz4.j(new vz4(vz4.i), new vz4(vz4.c(vz4.b, f5)));
                    }
                    boolean zJ5 = wceVar.j(listJ);
                    if ((i4 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z5 | zJ5;
                    objO0 = wceVar.o0();
                    if (z6) {
                        objO0 = new x03(listJ, function2, b2);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new x03(listJ, function2, b2);
                        wceVar.R0(objO0);
                    }
                    rj3.a(yg8.x(o7lVar, (Function1) objO0), wceVar, 0);
                    f4 = f5;
                } else {
                    wceVar.w0();
                    f4 = f3;
                }
                function3 = function2;
                z4 = z2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new tcd(o7lVar, f4, function3, z4, i2, i3);
                }
            }
            i4 |= 3072;
            z2 = z;
            b2 = 1;
            if ((i4 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i4 & 1, z3)) {
                if (i9 != 0) {
                    f5 = 0.7f;
                } else {
                    f5 = f3;
                }
                pk5Var = qk5.a;
                if (i5 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new bxe(b3);
                        wceVar.R0(objO1);
                    }
                    function2 = (Function1) objO1;
                }
                if (i7 != 0) {
                    z2 = false;
                }
                if (z2) {
                    listJ = iz4.j(new vz4(vz4.c(vz4.b, f5)), new vz4(vz4.i));
                } else {
                    listJ = iz4.j(new vz4(vz4.i), new vz4(vz4.c(vz4.b, f5)));
                }
                boolean zJ6 = wceVar.j(listJ);
                if ((i4 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z5 | zJ6;
                objO0 = wceVar.o0();
                if (z6) {
                    objO0 = new x03(listJ, function2, b2);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new x03(listJ, function2, b2);
                    wceVar.R0(objO0);
                }
                rj3.a(yg8.x(o7lVar, (Function1) objO0), wceVar, 0);
                f4 = f5;
            } else {
                wceVar.w0();
                f4 = f3;
            }
            function3 = function2;
            z4 = z2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new tcd(o7lVar, f4, function3, z4, i2, i3);
            }
        }
        i4 |= 384;
        function2 = function1;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & 3072) == 0) {
                z2 = z;
                if (wceVar.i(z2)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            b2 = 1;
            if ((i4 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i4 & 1, z3)) {
                if (i9 != 0) {
                    f5 = 0.7f;
                } else {
                    f5 = f3;
                }
                pk5Var = qk5.a;
                if (i5 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new bxe(b3);
                        wceVar.R0(objO1);
                    }
                    function2 = (Function1) objO1;
                }
                if (i7 != 0) {
                    z2 = false;
                }
                if (z2) {
                    listJ = iz4.j(new vz4(vz4.c(vz4.b, f5)), new vz4(vz4.i));
                } else {
                    listJ = iz4.j(new vz4(vz4.i), new vz4(vz4.c(vz4.b, f5)));
                }
                boolean zJ7 = wceVar.j(listJ);
                if ((i4 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z5 | zJ7;
                objO0 = wceVar.o0();
                if (z6) {
                    objO0 = new x03(listJ, function2, b2);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new x03(listJ, function2, b2);
                    wceVar.R0(objO0);
                }
                rj3.a(yg8.x(o7lVar, (Function1) objO0), wceVar, 0);
                f4 = f5;
            } else {
                wceVar.w0();
                f4 = f3;
            }
            function3 = function2;
            z4 = z2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new tcd(o7lVar, f4, function3, z4, i2, i3);
            }
        }
        i4 |= 3072;
        z2 = z;
        b2 = 1;
        if ((i4 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i4 & 1, z3)) {
            if (i9 != 0) {
                f5 = 0.7f;
            } else {
                f5 = f3;
            }
            pk5Var = qk5.a;
            if (i5 != 0) {
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new bxe(b3);
                    wceVar.R0(objO1);
                }
                function2 = (Function1) objO1;
            }
            if (i7 != 0) {
                z2 = false;
            }
            if (z2) {
                listJ = iz4.j(new vz4(vz4.c(vz4.b, f5)), new vz4(vz4.i));
            } else {
                listJ = iz4.j(new vz4(vz4.i), new vz4(vz4.c(vz4.b, f5)));
            }
            boolean zJ8 = wceVar.j(listJ);
            if ((i4 & 896) == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z5 | zJ8;
            objO0 = wceVar.o0();
            if (z6) {
                objO0 = new x03(listJ, function2, b2);
                wceVar.R0(objO0);
            } else {
                objO0 = new x03(listJ, function2, b2);
                wceVar.R0(objO0);
            }
            rj3.a(yg8.x(o7lVar, (Function1) objO0), wceVar, 0);
            f4 = f5;
        } else {
            wceVar.w0();
            f4 = f3;
        }
        function3 = function2;
        z4 = z2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tcd(o7lVar, f4, function3, z4, i2, i3);
        }
    }

    public static final void f(nh7 nh7Var, lf7 lf7Var, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        nh7Var.getClass();
        lf7Var.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-916413657);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(nh7Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(lf7Var) ? 32 : 16;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 19) != 18)) {
            bqj bqjVar = new bqj();
            f7w f7wVar = f7w.MidExpanded;
            bqjVar.put(f7wVar, new l6w(400.0f));
            wceVar = wceVar2;
            egc.w.j(null, szr.K(247580171, wceVar2, new vr(nh7Var, lf7Var, (byte) 15)), bqjVar.b(), false, f7wVar, null, null, null, null, null, null, null, null, wceVar, 27696, 0, 8161);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(nh7Var, lf7Var, i2, (byte) 17);
        }
    }

    public static String g(qbt qbtVar) {
        String strE;
        String strF = null;
        if (qbtVar == null) {
            return null;
        }
        vd50 vd50Var = qbtVar.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (vd50Var != null) {
            try {
                strE = vd50Var.e();
            } catch (RemoteException e2) {
                zvz.U("Could not forward getResponseId to ResponseInfo.", e2);
                strE = null;
            }
        } else {
            strE = null;
        }
        linkedHashMap.put("responseId", strE);
        if (vd50Var != null) {
            try {
                strF = vd50Var.f();
            } catch (RemoteException e3) {
                zvz.U("Could not forward getMediationAdapterClassName to ResponseInfo.", e3);
            }
        }
        linkedHashMap.put("mediationAdapterClassName", strF);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        Bundle bundleA = qbtVar.a();
        bundleA.getClass();
        for (String str : bundleA.keySet()) {
            Object obj = linkedHashMap2.get(str);
            String string = bundleA.getString(str);
            if (!(obj instanceof String) || string == null) {
                if (string != null) {
                    obj = string;
                }
                linkedHashMap2.put(str, obj);
            } else {
                linkedHashMap2.put(str, obj + ServerSentEventKt.SPACE + string);
            }
        }
        return new Gson().toJson(linkedHashMap2);
    }

    public static final String h(x9l x9lVar, e0t e0tVar) {
        x9lVar.getClass();
        e0tVar.getClass();
        eh8 eh8VarH = x9lVar.h();
        eh8VarH.getClass();
        ckl name = x9lVar.getName();
        ckl cklVar = vww.a;
        if (name == null || name.c) {
            name = vww.c;
        }
        String strC = name.c();
        if (eh8VarH instanceof nro) {
            evd evdVar = ((oro) ((nro) eh8VarH)).g;
            if (evdVar.a.c()) {
                return strC;
            }
            return c.r(evdVar.a.a, CoreConstants.DOT, '/') + '/' + strC;
        }
        x9l x9lVar2 = eh8VarH instanceof x9l ? (x9l) eh8VarH : null;
        if (x9lVar2 == null) {
            ea20.i("Unexpected container: ", eh8VarH, " for ", x9lVar);
            return null;
        }
        return h(x9lVar2, e0tVar) + CoreConstants.DOLLAR + strC;
    }

    public static t4e i(l4e l4eVar, boolean z) {
        String lowerCase;
        l4eVar.getClass();
        List list = l4eVar.l;
        t4e t4eVar = new t4e(l4eVar, null, ew3.DECLARATION, z);
        e3s e3sVarF0 = l4eVar.f0();
        y9a y9aVar = y9a.b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((t310) obj).s() != sc20.IN_VARIANCE) {
                break;
            }
            arrayList.add(obj);
        }
        u52 u52VarT0 = CollectionsKt.T0(arrayList);
        ArrayList arrayList2 = new ArrayList(jz4.q(10, u52VarT0));
        Iterator it = u52VarT0.iterator();
        while (true) {
            s3 s3Var = (s3) it;
            if (!((Iterator) s3Var.d).hasNext()) {
                t4eVar.v0(null, e3sVarF0, y9aVar, y9aVar, arrayList2, ((t310) CollectionsKt.d0(list)).H(), i6l.ABSTRACT, a79.e);
                t4e t4eVar2 = t4eVar;
                t4eVar2.y = true;
                return t4eVar2;
            }
            IndexedValue indexedValue = (IndexedValue) s3Var.next();
            int i2 = indexedValue.a;
            t310 t310Var = (t310) indexedValue.b;
            String strB = t310Var.getName().b();
            strB.getClass();
            if (strB.equals("T")) {
                lowerCase = "instance";
            } else if (strB.equals("E")) {
                lowerCase = "receiver";
            } else {
                lowerCase = strB.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            }
            t4e t4eVar3 = t4eVar;
            yg1 yg1Var = ofj.d;
            ckl cklVarE = ckl.e(lowerCase);
            vcw vcwVarH = t310Var.H();
            vcwVarH.getClass();
            arrayList2.add(new lc20(t4eVar3, null, i2, yg1Var, cklVarE, vcwVarH, false, false, false, null, ysw.P0));
            t4eVar = t4eVar3;
        }
    }

    public static p14 j(p14... p14VarArr) {
        List listAsList = Arrays.asList(p14VarArr);
        if (listAsList.isEmpty()) {
            return new r14();
        }
        return listAsList.size() == 1 ? (p14) listAsList.get(0) : new q14(listAsList);
    }

    public static final boolean k(Object obj, Object... objArr) {
        obj.getClass();
        for (Object obj2 : objArr) {
            if (Intrinsics.f(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    public static String l(String str, long j2, k92 k92Var, boolean z) {
        str.getClass();
        k92Var.getClass();
        return new oeg(str, d6e.j(j2, "v4/trails/", "/static_map"), new ydg(343, 220), new sdg(2), null, false, k92Var, false, z, null, null, null, null, null, null, 65200).p;
    }

    public static Long m(qbt qbtVar) {
        Bundle bundleA;
        String string = (qbtVar == null || (bundleA = qbtVar.a()) == null) ? null : bundleA.getString("line_item_id");
        if (string != null) {
            return StringsKt.p0(10, string);
        }
        return null;
    }

    public static final jgl n(fiv fivVar, Function1 function1) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            civ civVarA = fivVar.a();
            bvh bvhVar = civVarA.c;
            if (bvhVar.J() && bvhVar.I()) {
                zis zisVarG = civVarA.g();
                jgl jglVar = new jgl(48);
                kvf kvfVar = new kvf((byte) 24);
                kvfVar.w(gn1.T(zisVarG));
                q(new kvf((byte) 24), kvfVar, jglVar, civVarA, civVarA, function1);
                return jglVar;
            }
            jgl jglVar2 = lug.a;
            jglVar2.getClass();
            return jglVar2;
        } finally {
            Trace.endSection();
        }
    }

    public static final void o(kvf kvfVar, kvf kvfVar2, jgl jglVar, civ civVar, civ civVar2, Function1 function1) {
        kvf kvfVar3 = kvfVar;
        Region region = (Region) kvfVar3.b;
        kvf kvfVar4 = kvfVar2;
        Region region2 = (Region) kvfVar4.b;
        bvh bvhVar = civVar2.c;
        bvh bvhVar2 = civVar2.c;
        if (!bvhVar.J() || !bvhVar2.I() || region2.isEmpty()) {
            if (civVar2.n()) {
                p(jglVar, civVar, civVar2);
                return;
            }
            return;
        }
        zis zisVarM = civVar2.m();
        if (zisVarM.g()) {
            Object objF = civVar2.f();
            if (objF == null) {
                smg smgVar = (smg) bvhVar2.G.d;
                zisVarM = szr.t(smgVar).A(smgVar, false);
            } else {
                n7l n7lVar = ((n7l) objF).b;
                Object objG = civVar2.d.b.g(vhv.b);
                if (objG == null) {
                    objG = null;
                }
                zisVarM = cn3.I(n7lVar, objG != null, false);
            }
        }
        qug qugVarT = gn1.T(zisVarM);
        kvfVar3.w(qugVarT);
        if (region.op(region2, Region.Op.INTERSECT)) {
            int i2 = civVar2.f;
            civ civVar3 = civVar;
            if (i2 == civVar3.f) {
                i2 = -1;
            }
            Rect bounds = region.getBounds();
            eiv eivVar = new eiv(civVar2, new qug(bounds.left, bounds.top, bounds.right, bounds.bottom));
            jgl jglVar2 = jglVar;
            jglVar2.i(i2, eivVar);
            List listJ = civ.j(4, civVar2);
            int size = listJ.size() - 1;
            while (-1 < size) {
                if (!((Boolean) function1.invoke(listJ.get(size))).booleanValue()) {
                    o(kvfVar3, kvfVar4, jglVar2, civVar3, (civ) listJ.get(size), function1);
                }
                size--;
                kvfVar3 = kvfVar;
                kvfVar4 = kvfVar2;
                jglVar2 = jglVar;
                civVar3 = civVar;
            }
            if (y(civVar2)) {
                region2.op(qugVarT.a, qugVarT.b, qugVarT.c, qugVarT.d, Region.Op.DIFFERENCE);
            }
        }
    }

    public static final void p(jgl jglVar, civ civVar, civ civVar2) {
        bvh bvhVar;
        civ civVarL = civVar2.l();
        zis zisVarG = (civVarL == null || (bvhVar = civVarL.c) == null || !bvhVar.J()) ? k : civVarL.g();
        int i2 = civVar2.f;
        if (i2 == civVar.f) {
            i2 = -1;
        }
        jglVar.i(i2, new eiv(civVar2, gn1.T(zisVarG)));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x015b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0165  */
    /* JADX WARN: Code duplicated, block: B:82:0x0175  */
    /* JADX WARN: Code duplicated, block: B:83:0x0178  */
    public static final void q(kvf kvfVar, kvf kvfVar2, jgl jglVar, civ civVar, civ civVar2, Function1 function1) {
        int size;
        boolean z;
        zis zisVarI;
        civ civVar3 = civVar;
        Function1 function2 = function1;
        int i2 = civVar3.f;
        Region region = (Region) kvfVar.b;
        kvf kvfVar3 = kvfVar2;
        Region region2 = (Region) kvfVar3.b;
        bvh bvhVar = civVar2.c;
        whv whvVar = civVar2.d;
        bvh bvhVar2 = civVar2.c;
        int i3 = civVar2.f;
        boolean z2 = (bvhVar.J() && bvhVar2.I()) ? false : true;
        if (!region2.isEmpty() || i3 == i2) {
            if (!z2 || civVar2.n()) {
                qug qugVarT = gn1.T(civVar2.m());
                kvfVar.w(qugVarT);
                if (i3 == i2) {
                    i3 = -1;
                }
                if (!region.op(region2, Region.Op.INTERSECT)) {
                    if (civVar2.n()) {
                        p(jglVar, civVar, civVar2);
                        return;
                    } else {
                        if (i3 == -1) {
                            Rect bounds = region.getBounds();
                            jglVar.i(i3, new eiv(civVar2, new qug(bounds.left, bounds.top, bounds.right, bounds.bottom)));
                            return;
                        }
                        return;
                    }
                }
                Rect bounds2 = region.getBounds();
                jglVar.i(i3, new eiv(civVar2, new qug(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom)));
                List listJ = civ.j(4, civVar2);
                if (whvVar.d) {
                    civ civVarL = civVar2.l();
                    while (true) {
                        if (civVarL == null) {
                            civVarL = null;
                            break;
                        }
                        nhl nhlVar = civVarL.d.b;
                        if (nhlVar.c(hiv.w) || nhlVar.c(hiv.v)) {
                            break;
                        } else {
                            civVarL = civVarL.l();
                        }
                    }
                    if (civVarL == null) {
                        z = false;
                    } else {
                        w4n w4nVarD = civVar2.d();
                        if (w4nVarD == null) {
                            w4nVarD = null;
                        } else {
                            if (!w4nVarD.i1().o) {
                                w4nVarD = null;
                            }
                            if (w4nVarD == null) {
                                w4nVarD = null;
                            }
                        }
                        w4n w4nVarD2 = civVarL.d();
                        if (w4nVarD2 == null) {
                            w4nVarD2 = null;
                        } else {
                            if (!w4nVarD2.i1().o) {
                                w4nVarD2 = null;
                            }
                            if (w4nVarD2 == null) {
                                w4nVarD2 = null;
                            }
                        }
                        if (w4nVarD == null || w4nVarD2 == null) {
                            z = false;
                        } else {
                            zis zisVarA = w4nVarD2.A(w4nVarD, false);
                            z = !zisVarA.equals(zisVarA.f(cn1.e(0L, bb20.K0(w4nVarD2.d))));
                        }
                    }
                    if (z) {
                        kvf kvfVar4 = new kvf((byte) 24);
                        Object objF = civVar2.f();
                        if (objF == null) {
                            smg smgVar = (smg) bvhVar2.G.d;
                            zisVarI = szr.t(smgVar).A(smgVar, false);
                        } else {
                            n7l n7lVar = ((n7l) objF).b;
                            Object objG = whvVar.b.g(vhv.b);
                            zisVarI = cn3.I(n7lVar, (objG == null ? null : objG) != null, false);
                        }
                        kvfVar4.w(gn1.T(zisVarI));
                        int size2 = listJ.size() - 1;
                        while (-1 < size2) {
                            if (!((Boolean) function2.invoke(listJ.get(size2))).booleanValue()) {
                                o(new kvf((byte) 24), kvfVar4, jglVar, civVar3, (civ) listJ.get(size2), function2);
                            }
                            size2--;
                            civVar3 = civVar;
                        }
                    } else {
                        size = listJ.size() - 1;
                        while (-1 < size) {
                            if (((Boolean) function2.invoke(listJ.get(size))).booleanValue()) {
                                q(kvfVar, kvfVar3, jglVar, civVar, (civ) listJ.get(size), function2);
                            }
                            size--;
                            kvfVar3 = kvfVar2;
                            function2 = function1;
                        }
                    }
                } else {
                    size = listJ.size() - 1;
                    while (-1 < size) {
                        if (((Boolean) function2.invoke(listJ.get(size))).booleanValue()) {
                            q(kvfVar, kvfVar3, jglVar, civVar, (civ) listJ.get(size), function2);
                        }
                        size--;
                        kvfVar3 = kvfVar2;
                        function2 = function1;
                    }
                }
                if (y(civVar2)) {
                    region2.op(qugVarT.a, qugVarT.b, qugVarT.c, qugVarT.d, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final /* synthetic */ v6i r(int i2) {
        double d2 = i2;
        o6i o6iVar = v6i.d;
        return o6i.a(d2);
    }

    public static Paint s(int i2, float f2) {
        if (f2 <= 0.0f) {
            return null;
        }
        Paint paint = new Paint();
        paint.setColor(i2);
        paint.setStrokeWidth(f2);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        return paint;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    public static jos t(b1 b1Var, boolean z, boolean z2, Boolean bool, boolean z3, lns lnsVar, b3l b3lVar) {
        tch tchVar;
        jos josVar;
        enr enrVar;
        elr elrVar;
        b1Var.getClass();
        ysw yswVar = (ysw) b1Var.e;
        b3lVar.getClass();
        if (z) {
            if (bool == null) {
                throw new IllegalStateException(("isConst should not be null for property (container=" + b1Var + CoreConstants.RIGHT_PARENTHESIS_CHAR).toString());
            }
            if (b1Var instanceof enr) {
                enr enrVar2 = (enr) b1Var;
                if (enrVar2.i == elr.INTERFACE) {
                    return dl5.A(lnsVar, enrVar2.h.d(ckl.e("DefaultImpls")), b3lVar);
                }
            }
            if (bool.booleanValue() && (b1Var instanceof fnr)) {
                tch tchVar2 = yswVar instanceof tch ? (tch) yswVar : null;
                wbh wbhVar = tchVar2 != null ? tchVar2.c : null;
                if (wbhVar != null) {
                    String str = wbhVar.a;
                    if (str == null) {
                        wbh.a(10);
                        throw null;
                    }
                    String strReplace = str.replace('/', CoreConstants.DOT);
                    strReplace.getClass();
                    evd evdVar = new evd(strReplace);
                    return dl5.A(lnsVar, new jn4(evdVar.b(), evdVar.a.g()), b3lVar);
                }
            }
        }
        if (z2 && (b1Var instanceof enr)) {
            enr enrVar3 = (enr) b1Var;
            if (enrVar3.i == elr.COMPANION_OBJECT && (enrVar = enrVar3.g) != null && ((elrVar = enrVar.i) == elr.CLASS || elrVar == elr.ENUM_CLASS || (z3 && (elrVar == elr.INTERFACE || elrVar == elr.ANNOTATION_CLASS)))) {
                ysw yswVar2 = (ysw) enrVar.e;
                olh olhVar = yswVar2 instanceof olh ? (olh) yswVar2 : null;
                if (olhVar != null) {
                    return olhVar.b;
                }
            } else if (b1Var instanceof fnr) {
                tchVar = (tch) yswVar;
                josVar = tchVar.d;
                if (josVar == null) {
                    return dl5.A(lnsVar, tchVar.a(), b3lVar);
                }
                return josVar;
            }
        } else if ((b1Var instanceof fnr) && (yswVar instanceof tch)) {
            tchVar = (tch) yswVar;
            josVar = tchVar.d;
            if (josVar == null) {
                return dl5.A(lnsVar, tchVar.a(), b3lVar);
            }
            return josVar;
        }
        return null;
    }

    public static boolean u(fw3 fw3Var) {
        fw3Var.getClass();
        if (!ep3.d.contains(fw3Var.getName())) {
            return false;
        }
        if (CollectionsKt.O(y69.c(fw3Var), ep3.c) && fw3Var.x().isEmpty()) {
            return true;
        }
        if (!zkh.A(fw3Var)) {
            return false;
        }
        Collection collectionI = fw3Var.i();
        collectionI.getClass();
        Collection<fw3> collection = collectionI;
        if (collection.isEmpty()) {
            return false;
        }
        for (fw3 fw3Var2 : collection) {
            fw3Var2.getClass();
            if (u(fw3Var2)) {
                return true;
            }
        }
        return false;
    }

    public static final int v(Object... objArr) {
        int length = objArr.length;
        int iHashCode = 0;
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = objArr[i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public static final int w(MotionEvent motionEvent) {
        if (!motionEvent.isFromSource(2097152)) {
            k530.l("MotionEvent must be a touch navigation source");
            return 0;
        }
        InputDevice device = motionEvent.getDevice();
        if (device != null) {
            InputDevice.MotionRange motionRange = device.getMotionRange(0);
            InputDevice.MotionRange motionRange2 = device.getMotionRange(1);
            if (motionRange == null || motionRange2 != null) {
                if (motionRange2 != null && motionRange == null) {
                    return 2;
                }
                if (motionRange != null && motionRange2 != null) {
                    float range = motionRange.getRange();
                    float range2 = motionRange2.getRange();
                    if (range <= range2 || (range2 != 0.0f && range / range2 < 5.0f)) {
                        if (range2 > range && (range == 0.0f || range2 / range >= 5.0f)) {
                            return 2;
                        }
                    }
                }
            }
            return 1;
        }
        return 0;
    }

    public static final boolean x(civ civVar) {
        w4n w4nVarD = civVar.d();
        nhl nhlVar = civVar.d.b;
        return (w4nVarD != null ? w4nVarD.q1() : false) || nhlVar.c(hiv.q) || nhlVar.c(hiv.p);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[LOOP:0: B:9:0x001b->B:21:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x005b A[SYNTHETIC] */
    public static final boolean y(civ civVar) {
        if (!x(civVar)) {
            whv whvVar = civVar.d;
            if (whvVar.d) {
                return true;
            }
            nhl nhlVar = whvVar.b;
            Object[] objArr = nhlVar.b;
            Object[] objArr2 = nhlVar.c;
            long[] jArr = nhlVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j2 = jArr[i2];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j2) < 128) {
                                int i5 = (i2 << 3) + i4;
                                Object obj = objArr[i5];
                                Object obj2 = objArr2[i5];
                                if (((liv) obj).c) {
                                    return true;
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i3 == 8) {
                            if (i2 != length) {
                                i2++;
                            }
                        }
                    } else if (i2 != length) {
                        i2++;
                    }
                }
            }
        }
        return false;
    }

    public static boolean z(sqb sqbVar) {
        sqbVar.getClass();
        jqb jqbVar = sqbVar instanceof jqb ? (jqb) sqbVar : null;
        return (jqbVar != null ? jqbVar.b.c : null) == nqb.Poi;
    }
}
