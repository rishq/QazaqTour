package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.foundation.b;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.amplitude.core.platform.Plugin;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a3j {
    public static final /* synthetic */ int a = 0;

    public static String A() {
        return z7v.a("AisvFjdHQRwlLXcNDCpVER8fYGQjLxsgFzwHKj0/A1soAQg2NRp8");
    }

    public static void B(va0 va0Var) {
        try {
            Object objNewInstance = Class.forName("com.amplitude.android.streaming.StreamingAnalyticsPlugin").getDeclaredConstructor(null).newInstance(null);
            Plugin plugin = objNewInstance instanceof Plugin ? (Plugin) objNewInstance : null;
            if (plugin == null) {
                return;
            }
            va0Var.g.d(plugin);
        } catch (ClassNotFoundException unused) {
        } catch (Throwable th) {
            va0Var.f().error("Failed to install StreamingAnalyticsPlugin: " + th.getMessage());
        }
    }

    public static final boolean C(d030 d030Var, String str) {
        d030Var.getClass();
        List<String> purchasePaths = d030Var.a.getPurchasePaths();
        if (!(purchasePaths instanceof Collection) || !purchasePaths.isEmpty()) {
            for (String str2 : purchasePaths) {
                if (str != null && c.m(str, str2, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final String F(d030 d030Var, int i) {
        d030Var.getClass();
        e030 e030Var = d030Var.a;
        String str = (String) CollectionsKt.W(i, e030Var.getPurchasePaths());
        if (str == null) {
            str = (String) CollectionsKt.U(e030Var.getPurchasePaths());
        }
        String strB0 = CollectionsKt.b0(d030Var.c.entrySet(), "&", null, null, new pu10(HttpConstants.CR), 30);
        int length = strB0.length();
        String str2 = d030Var.b;
        return length == 0 ? d6e.m(str2, str) : fbu.j(str2, str, CallerData.NA, strB0);
    }

    public static final Integer G(d030 d030Var, String str) {
        d030Var.getClass();
        if (str == null) {
            return null;
        }
        Iterator<String> it = d030Var.a.getPurchasePaths().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (StringsKt.L(str, it.next(), false)) {
                break;
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (i >= 0) {
            return numValueOf;
        }
        return null;
    }

    public static final Object H(Set set, Enum r2, Enum r3, Enum r4, boolean z) {
        Set setQ0;
        Enum r1;
        if (!z) {
            if (r4 != null && (setQ0 = CollectionsKt.Q0(nuv.g(r4, set))) != null) {
                set = setQ0;
            }
            return CollectionsKt.y0(set);
        }
        if (set.contains(r2)) {
            r1 = r2;
        } else {
            r1 = set.contains(r3) ? r3 : null;
        }
        if (Intrinsics.f(r1, r2) && Intrinsics.f(r4, r3)) {
            return null;
        }
        return r4 == null ? r1 : r4;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    public static final void I(RecyclerView recyclerView, int i) {
        wci c2oVar;
        recyclerView.getClass();
        if (i > 0) {
            Context context = recyclerView.getContext();
            context.getClass();
            c2oVar = new c2o(context, recyclerView.getContext().getResources().getDimensionPixelSize(R.dimen.photo_peek_offset));
        } else {
            androidx.recyclerview.widget.c adapter = recyclerView.getAdapter();
            if (i < (adapter != null ? adapter.getItemCount() : 0) - 1) {
                Context context2 = recyclerView.getContext();
                context2.getClass();
                c2oVar = new c2o(context2, recyclerView.getContext().getResources().getDimensionPixelSize(R.dimen.photo_peek_offset));
            } else {
                c2oVar = new wci(recyclerView.getContext());
            }
        }
        c2oVar.a = i;
        e layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.J0(c2oVar);
        }
    }

    public static void J(RecyclerView recyclerView, int i, int i2) {
        recyclerView.getClass();
        c2o c2oVar = new c2o(i2, recyclerView.getContext());
        c2oVar.a = i;
        e layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.J0(c2oVar);
        }
    }

    public static final ArrayList K(double[][] dArr) {
        dArr.getClass();
        ArrayList arrayList = new ArrayList();
        for (double[] dArr2 : dArr) {
            dArr2.getClass();
            vie vieVar = dArr2.length == 2 ? new vie(dArr2[0], dArr2[1], (n3l) null) : null;
            if (vieVar != null) {
                arrayList.add(vieVar);
            }
        }
        return arrayList;
    }

    public static final String L(int i) {
        if (i == 200) {
            return "200";
        }
        if (i == 201) {
            return "201";
        }
        if (i == 204) {
            return "204";
        }
        if (i == 304) {
            return "304";
        }
        if (i == 500) {
            return "500";
        }
        if (i == 503) {
            return "503";
        }
        if (i == 400) {
            return "400";
        }
        if (i == 401) {
            return "401";
        }
        if (i != 403) {
            return i != 404 ? String.valueOf(i) : "404";
        }
        return "403";
    }

    public static ArrayList M(byte[] bArr) {
        long j = ((bArr[11] & 255) << 8) | (bArr[10] & 255);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((j * 1000000000) / 48000).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static long N(byte b, byte b2) {
        int i;
        int i2;
        int i3 = b & 255;
        int i4 = b & 3;
        if (i4 != 0) {
            i = 2;
            if (i4 != 1 && i4 != 2) {
                i = b2 & 63;
            }
        } else {
            i = 1;
        }
        int i5 = i3 >> 3;
        int i6 = i5 & 3;
        if (i5 >= 16) {
            i2 = 2500 << i6;
        } else if (i5 >= 12) {
            i2 = 10000 << (i5 & 1);
        } else {
            i2 = i6 == 3 ? 60000 : 10000 << i6;
        }
        return ((long) i) * ((long) i2);
    }

    public static final void a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-210789384);
        if (wceVar.t0(i & 1, i != 0)) {
            chg.y.C(new apy("Pin Toolbox"), null, 0.0f, 0.0f, null, null, false, null, nat.d, wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wwp(i, (byte) 9);
        }
    }

    public static final void b(mvp mvpVar, apy apyVar, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1501634066);
        int i2 = i | (wceVar.h(mvpVar) ? 4 : 2) | (wceVar.h(apyVar) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = u.d(wceVar);
            }
            c(mvpVar, null, z, b.b(o7lVar, (lgl) objO0, (sig) wceVar.n(tig.a), false, apyVar.c(wceVar, (i2 >> 3) & 14), new put(6), function0, 4), wceVar, (i2 & 14) | 48 | (i2 & 896), 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk(mvpVar, apyVar, z, function0, o7lVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141  */
    /* JADX WARN: Code duplicated, block: B:64:0x0155  */
    /* JADX WARN: Code duplicated, block: B:65:0x0157  */
    /* JADX WARN: Code duplicated, block: B:71:0x0169  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:82:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x0236  */
    /* JADX WARN: Code duplicated, block: B:88:0x0240  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void c(mvp mvpVar, yjo yjoVar, boolean z, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        boolean z2;
        o7l o7lVar3;
        f6s f6sVarE;
        l7l l7lVar;
        o7l o7lVar4;
        vuh vuhVar;
        vlf vlfVar;
        Object objO0;
        pk5 pk5Var;
        hb1 hb1Var;
        boolean z3;
        boolean zJ;
        Object objO1;
        boolean zJ2;
        Object objO2;
        yjo yjoVar2 = yjoVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(531393487);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? wceVar.h(mvpVar) : wceVar.j(mvpVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? wceVar.h(yjoVar2) : wceVar.j(yjoVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.i(z) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i3 & 1, z2)) {
                l7lVar = l7l.b;
                if (i4 != 0) {
                    o7lVar4 = l7lVar;
                } else {
                    o7lVar4 = o7lVar2;
                }
                jy9 jy9Var = al6.f;
                ia3 ia3Var = jy9.o;
                x05 x05VarA = v05.a(jy9Var, ia3Var, wceVar, 6);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVar4);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                o7l o7lVar5 = o7lVar4;
                idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
                vlfVar = vlf.u;
                vlfVar.J(mvpVar.b, null, null, null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1006);
                wceVar = wceVar;
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = cn3.a(0.0f);
                    wceVar.R0(objO0);
                }
                hb1Var = (hb1) objO0;
                Boolean boolValueOf = Boolean.valueOf(z);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zJ = wceVar.j(hb1Var) | z3;
                objO1 = wceVar.o0();
                if (zJ || objO1 == pk5Var) {
                    objO1 = new f0(z, hb1Var, null, (byte) 4);
                    wceVar.R0(objO1);
                }
                isg.k(wceVar, boolValueOf, (Function2) objO1);
                m8g m8gVar = m8g.ExtraSmall;
                o7l o7lVarN = phw.n(l7lVar, m8gVar.mo568getMeasurementD9Ej5fM());
                x05 x05VarA2 = v05.a(al6.d, ia3Var, wceVar, 0);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarN);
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
                ofj ofjVar = ofj.p;
                zJ2 = wceVar.j(hb1Var);
                objO2 = wceVar.o0();
                if (zJ2 || objO2 == pk5Var) {
                    objO2 = new kw9(hb1Var, (byte) 5);
                    wceVar.R0(objO2);
                }
                o7l o7lVarZ = ln1.Z(l7lVar, (Function1) objO2);
                mx8 mx8Var = mx8.a;
                ofjVar.o(bx8.u, "Expand period selector", o7lVarZ, m8gVar, null, wceVar, 3120, 16);
                wceVar.w(true);
                wceVar.w(true);
                if (yjoVar == null) {
                    wceVar.F0(-1176645417);
                    wceVar.w(false);
                    yjoVar2 = yjoVar;
                } else {
                    wceVar.F0(-1176645416);
                    e78.d(wceVar, phw.g(l7lVar, y29.A));
                    yjoVar2 = yjoVar;
                    apy apyVar = yjoVar2.b;
                    uiy uiyVar = uiy.Size100;
                    mx8 mx8Var2 = zfx.a;
                    vlfVar.I(apyVar, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                    wceVar = wceVar;
                    Unit unit = Unit.a;
                    wceVar.w(false);
                }
                wceVar.w(true);
                o7lVar3 = o7lVar5;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gk3((byte) 6, i, i2, o7lVar3, (Object) mvpVar, (Object) yjoVar2, z);
            }
        }
        i3 |= 3072;
        o7lVar2 = o7lVar;
        if ((i3 & 1171) != 1170) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i3 & 1, z2)) {
            l7lVar = l7l.b;
            if (i4 != 0) {
                o7lVar4 = l7lVar;
            } else {
                o7lVar4 = o7lVar2;
            }
            jy9 jy9Var2 = al6.f;
            ia3 ia3Var2 = jy9.o;
            x05 x05VarA3 = v05.a(jy9Var2, ia3Var2, wceVar, 6);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVar4);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar, x05VarA3, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar, q2qVarP4, wa1Var6);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar, numValueOf2, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar, o7lVarF4, wa1Var8);
            o7l o7lVar6 = o7lVar4;
            idu iduVarA2 = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode5 = Long.hashCode(wceVar.T);
            q2q q2qVarP5 = wceVar.p();
            o7l o7lVarF5 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var5);
            h7z.f(wceVar, q2qVarP5, wa1Var6);
            u.A(iHashCode5, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF5, wa1Var8);
            vlfVar = vlf.u;
            vlfVar.J(mvpVar.b, null, null, null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1006);
            wceVar = wceVar;
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = cn3.a(0.0f);
                wceVar.R0(objO0);
            }
            hb1Var = (hb1) objO0;
            Boolean boolValueOf2 = Boolean.valueOf(z);
            if ((i3 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            zJ = wceVar.j(hb1Var) | z3;
            objO1 = wceVar.o0();
            if (zJ) {
                objO1 = new f0(z, hb1Var, null, (byte) 4);
                wceVar.R0(objO1);
            } else {
                objO1 = new f0(z, hb1Var, null, (byte) 4);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, boolValueOf2, (Function2) objO1);
            m8g m8gVar2 = m8g.ExtraSmall;
            o7l o7lVarN2 = phw.n(l7lVar, m8gVar2.mo568getMeasurementD9Ej5fM());
            x05 x05VarA4 = v05.a(al6.d, ia3Var2, wceVar, 0);
            int iHashCode6 = Long.hashCode(wceVar.T);
            q2q q2qVarP6 = wceVar.p();
            o7l o7lVarF6 = e78.F(wceVar, o7lVarN2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA4, wa1Var5);
            h7z.f(wceVar, q2qVarP6, wa1Var6);
            u.A(iHashCode6, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF6, wa1Var8);
            ofj ofjVar2 = ofj.p;
            zJ2 = wceVar.j(hb1Var);
            objO2 = wceVar.o0();
            if (zJ2) {
                objO2 = new kw9(hb1Var, (byte) 5);
                wceVar.R0(objO2);
            } else {
                objO2 = new kw9(hb1Var, (byte) 5);
                wceVar.R0(objO2);
            }
            o7l o7lVarZ2 = ln1.Z(l7lVar, (Function1) objO2);
            mx8 mx8Var3 = mx8.a;
            ofjVar2.o(bx8.u, "Expand period selector", o7lVarZ2, m8gVar2, null, wceVar, 3120, 16);
            wceVar.w(true);
            wceVar.w(true);
            if (yjoVar == null) {
                wceVar.F0(-1176645417);
                wceVar.w(false);
                yjoVar2 = yjoVar;
            } else {
                wceVar.F0(-1176645416);
                e78.d(wceVar, phw.g(l7lVar, y29.A));
                yjoVar2 = yjoVar;
                apy apyVar2 = yjoVar2.b;
                uiy uiyVar2 = uiy.Size100;
                mx8 mx8Var4 = zfx.a;
                vlfVar.I(apyVar2, null, null, o29.d, uiyVar2, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                wceVar = wceVar;
                Unit unit2 = Unit.a;
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar3 = o7lVar6;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gk3((byte) 6, i, i2, o7lVar3, (Object) mvpVar, (Object) yjoVar2, z);
        }
    }

    public static final void d(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1039187072);
        if (wceVar.t0(i & 1, i != 0)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new fmt((byte) 21);
                wceVar.R0(objO0);
            }
            p45.d(null, null, null, null, null, null, false, null, (Function1) objO0, wceVar, 805306368, 511);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lus(i, (byte) 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:23:0x004b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x0090  */
    /* JADX WARN: Code duplicated, block: B:42:0x009a  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static final void e(final float f, int i, final int i2, final int i3, rk5 rk5Var) {
        int i4;
        boolean z;
        final int i5;
        f6s f6sVarE;
        boolean z2;
        boolean z3;
        Object objO0;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-572675301);
        int i6 = (wceVar.e(f) ? 4 : 2) | i2;
        int i7 = i3 & 2;
        if (i7 == 0) {
            if ((i2 & 48) == 0) {
                i4 = i;
                i6 |= wceVar.f(i4) ? 32 : 16;
            }
            if ((i6 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i6 & 1, z)) {
                if (i7 != 0) {
                    i5 = 2;
                } else {
                    i5 = i4;
                }
                j42 j42Var = new j42(2.0f, true, new b31((byte) 25));
                if ((i6 & SyslogConstants.LOG_ALERT) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | ((i6 & 14) == 4);
                objO0 = wceVar.o0();
                if (z3 || objO0 == qk5.a) {
                    objO0 = new Function1() { // from class: y2j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            m0i m0iVar = (m0i) obj;
                            m0iVar.getClass();
                            m0i.g(m0iVar, i5, null, new gh5(true, 2070021049, new b99(f, (byte) 1)), 6);
                            return Unit.a;
                        }
                    };
                    wceVar.R0(objO0);
                }
                p45.d(null, null, null, j42Var, null, null, false, null, (Function1) objO0, wceVar, 24576, 495);
            } else {
                wceVar.w0();
                i5 = i4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: z2j
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        a3j.e(f, i5, iI0, i3, (rk5) obj);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 48;
        i4 = i;
        if ((i6 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i6 & 1, z)) {
            if (i7 != 0) {
                i5 = 2;
            } else {
                i5 = i4;
            }
            j42 j42Var2 = new j42(2.0f, true, new b31((byte) 25));
            if ((i6 & SyslogConstants.LOG_ALERT) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | ((i6 & 14) == 4);
            objO0 = wceVar.o0();
            if (z3) {
                objO0 = new Function1() { // from class: y2j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        m0i m0iVar = (m0i) obj;
                        m0iVar.getClass();
                        m0i.g(m0iVar, i5, null, new gh5(true, 2070021049, new b99(f, (byte) 1)), 6);
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            } else {
                objO0 = new Function1() { // from class: y2j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        m0i m0iVar = (m0i) obj;
                        m0iVar.getClass();
                        m0i.g(m0iVar, i5, null, new gh5(true, 2070021049, new b99(f, (byte) 1)), 6);
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            p45.d(null, null, null, j42Var2, null, null, false, null, (Function1) objO0, wceVar, 24576, 495);
        } else {
            wceVar.w0();
            i5 = i4;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: z2j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    a3j.e(f, i5, iI0, i3, (rk5) obj);
                    return Unit.a;
                }
            };
        }
    }

    public static final void f(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-713139977);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarF0 = ut3.F0(o7lVar, yg8.w(wceVar, R.dimen.space_16));
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            float fW = yg8.w(wceVar, R.dimen.trail_card_image_pager_height);
            l7l l7lVar = l7l.b;
            jy9Var.F(jq6.n(1.5f, phw.g(l7lVar, fW), false), 0.0f, false, wceVar, 0, 6);
            jy9Var.F(phw.r(phw.g(ut3.J0(l7lVar, 0.0f, yg8.w(wceVar, R.dimen.space_12), 0.0f, 0.0f, 13), 14.0f), 250.0f), 0.0f, false, wceVar, 0, 6);
            jy9Var.F(phw.r(phw.g(ut3.J0(l7lVar, 0.0f, yg8.w(wceVar, R.dimen.space_4), 0.0f, 0.0f, 13), 16.0f), 220.0f), 0.0f, false, wceVar, 0, 6);
            jy9Var.F(phw.r(phw.g(ut3.J0(l7lVar, 0.0f, yg8.w(wceVar, R.dimen.space_4), 0.0f, 0.0f, 13), 14.0f), 200.0f), 0.0f, false, wceVar, 0, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i, (byte) 21);
        }
    }

    public static final void g(mvp mvpVar, tfg tfgVar, boolean z, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-114107278);
        int i2 = (wceVar.h(mvpVar) ? 4 : 2) | i | (wceVar.h(tfgVar) ? 32 : 16) | (wceVar.i(z) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Iterator it = tfgVar.b.iterator();
            while (it.hasNext()) {
                c(mvpVar, (yjo) it.next(), z, null, wceVar, i2 & 910, 8);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy((Object) mvpVar, (Object) tfgVar, z, i, (byte) 28);
        }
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
    public static final void h(final p1a p1aVar, final fbi fbiVar, final jai jaiVar, final o7l o7lVar, final hai haiVar, d0v d0vVar, final y3e y3eVar, Function0 function0, rk5 rk5Var, final int i, final int i2) {
        Function0 function1;
        int i3;
        wce wceVar;
        final d0v d0vVar2;
        d0v d0vVar3;
        String strC;
        boolean z;
        gh5 gh5Var;
        boolean z2;
        w2l w2lVar = w2l.p;
        p1aVar.getClass();
        fbiVar.getClass();
        jaiVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-923288988);
        fbi fbiVar2 = fbiVar;
        int i4 = i | (wceVar2.h(p1aVar) ? 4 : 2) | (wceVar2.h(fbiVar2) ? 32 : 16) | (wceVar2.h(jaiVar) ? 256 : 128) | (wceVar2.h(o7lVar) ? 2048 : 1024) | (wceVar2.h(haiVar) ? 16384 : 8192);
        int i5 = 196608 | i4;
        int i6 = i2 & 128;
        if (i6 != 0) {
            i3 = i4 | 12779520;
            function1 = function0;
        } else {
            function1 = function0;
            i3 = i5 | (wceVar2.j(function1) ? 8388608 : 4194304);
        }
        if (wceVar2.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            wceVar2.y0();
            if ((i & 1) == 0 || wceVar2.R()) {
                d0vVar3 = d0v.a;
                if (i6 != 0) {
                    function1 = null;
                }
            } else {
                wceVar2.w0();
                d0vVar3 = d0vVar;
            }
            wceVar2.x();
            if (p1aVar.a()) {
                wceVar2.F0(-731025217);
                String strResolve = l8.LineGraph.resolve(wceVar2, 6);
                cpy cpyVar = (cpy) CollectionsKt.f0(p1aVar.b());
                if (cpyVar == null) {
                    wceVar2.F0(-2043678779);
                    wceVar2.w(false);
                    strC = null;
                } else {
                    wceVar2.F0(2012284860);
                    strC = cpyVar.c(wceVar2, 0);
                    wceVar2.w(false);
                }
                Iterator it = p1aVar.d().b.iterator();
                if (!it.hasNext()) {
                    ea20.f();
                    return;
                }
                Object next = it.next();
                if (it.hasNext()) {
                    double d = ((t2a) next).b;
                    while (true) {
                        Object next2 = it.next();
                        double d2 = ((t2a) next2).b;
                        if (Double.compare(d, d2) < 0) {
                            next = next2;
                            d = d2;
                        }
                        if (!it.hasNext()) {
                            break;
                        } else {
                            fbiVar2 = fbiVar;
                        }
                    }
                }
                t2a t2aVar = (t2a) next;
                float f = t2aVar.h;
                vok vokVar = t2aVar.d;
                uoy uoyVarC = w0a.c(f, vokVar);
                uoy uoyVarB = w0a.b(t2aVar.g, vokVar);
                if (strC == null) {
                    strC = "";
                }
                String strO = d6e.o(strResolve, ". ", uq50.c0(R.string.navigator_elevation_chart_content_description, new Object[]{strC, uoyVarC.c(wceVar2, 0), uoyVarB.c(wceVar2, 0)}, wceVar2));
                o7l o7lVarG = phw.g(phw.e(o7lVar, 1.0f), 128.0f);
                Object objO0 = wceVar2.o0();
                byte b = 21;
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new gsj(b);
                    wceVar2.R0(objO0);
                }
                o7l o7lVarR = yg8.R(o7lVarG, function1, (Function2) objO0);
                boolean zH = wceVar2.h(strO);
                Object objO1 = wceVar2.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new zac(strO, (byte) 29);
                    wceVar2.R0(objO1);
                }
                o7l o7lVarB = yhv.b(o7lVarR, (Function1) objO1);
                if (y3eVar == null) {
                    wceVar2.F0(-730758215);
                    z = false;
                    wceVar2.w(false);
                    gh5Var = null;
                } else {
                    z = false;
                    wceVar2.F0(-730758214);
                    gh5 gh5VarK = szr.K(251649265, wceVar2, new ssj(y3eVar, (byte) 2));
                    wceVar2.w(false);
                    gh5Var = gh5VarK;
                }
                if (p1aVar instanceof n1a) {
                    wceVar2.F0(1777552361);
                    n1a n1aVar = (n1a) p1aVar;
                    fbi fbiVar3 = fbiVar2;
                    d0v d0vVar4 = d0vVar3;
                    z2 = z;
                    w2lVar.X0(n1aVar.c, haiVar, jaiVar, o7lVarB, n1aVar.e, null, n1aVar.g, n1aVar.f, fbiVar3, d0vVar4, null, gh5Var, wceVar2, ((i3 << 21) & 234881024) | ((i3 >> 9) & SyslogConstants.LOG_ALERT) | (i3 & 896) | 805306368, 0, 1056);
                    wceVar = wceVar2;
                    d0vVar3 = d0vVar4;
                    wceVar.w(z2);
                } else {
                    wceVar = wceVar2;
                    z2 = z;
                    gh5 gh5Var2 = gh5Var;
                    if (p1aVar instanceof o1a) {
                        wceVar.F0(-729775204);
                        o1a o1aVar = (o1a) p1aVar;
                        d3a d3aVar = o1aVar.d;
                        boolean zH2 = wceVar.h(d3aVar);
                        Object objO2 = wceVar.o0();
                        if (zH2 || objO2 == pk5Var) {
                            objO2 = pqw.b(new tck(d3aVar, (byte) 14));
                            wceVar.R0(objO2);
                        }
                        w2lVar.W0(o1aVar.c, haiVar, jaiVar, o7lVarB, (tfg) ((w5x) objO2).getValue(), o1aVar.e, null, o1aVar.f, null, o1aVar.h, o1aVar.g, fbiVar, d0vVar3, null, gh5Var2, wceVar, ((i3 >> 9) & SyslogConstants.LOG_ALERT) | (i3 & 896), (i3 & SyslogConstants.LOG_ALERT) | 384);
                        z2 = false;
                        wceVar.w(false);
                    } else {
                        if (!(p1aVar instanceof m1a)) {
                            throw yjx.p(wceVar, 1777549694, z2);
                        }
                        wceVar.F0(1777605608);
                        wceVar.w(z2);
                    }
                }
                wceVar.w(z2);
            } else {
                wceVar = wceVar2;
                wceVar.F0(-728781282);
                wceVar.w(false);
            }
            d0vVar2 = d0vVar3;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            d0vVar2 = d0vVar;
        }
        final Function0 function2 = function1;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(fbiVar, jaiVar, o7lVar, haiVar, d0vVar2, y3eVar, function2, i, i2) { // from class: tcm
                public final /* synthetic */ fbi c;
                public final /* synthetic */ jai d;
                public final /* synthetic */ o7l e;
                public final /* synthetic */ hai f;
                public final /* synthetic */ d0v g;
                public final /* synthetic */ y3e h;
                public final /* synthetic */ Function0 i;
                public final /* synthetic */ short j;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.j = i2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1572865);
                    a3j.h(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj, iI0, this.j);
                    return Unit.a;
                }
            };
        }
    }

    public static final void i(Object obj, boolean z, o7l o7lVar, ipa ipaVar, w1b w1bVar, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        boolean z2;
        o7l o7lVar2;
        ipa ipaVarA;
        w1b w1bVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-163206389);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? wceVar.h(obj) : wceVar.j(obj) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            z2 = z;
            i2 |= wceVar.i(z2) ? 32 : 16;
        } else {
            z2 = z;
        }
        int i3 = i2 | 28032;
        if ((i & 196608) == 0) {
            i3 |= wceVar.j(gh5Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            byte b = 6;
            if (objO0 == pk5Var) {
                objO0 = new z9(b);
                wceVar.R0(objO0);
            }
            ipaVarA = bpa.p(1, (Function1) objO0).a(bpa.e(null, null, 15));
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new z9(b);
                wceVar.R0(objO1);
            }
            w1b w1bVarA = bpa.t(1, (Function1) objO1).a(bpa.l(null, null, 15));
            gh5 gh5VarK = szr.K(-802539037, wceVar, new sbe(obj, gh5Var, (byte) 27));
            int i4 = i3 >> 3;
            int i5 = 196608 | (i4 & 14) | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168);
            l7l l7lVar = l7l.b;
            j740.g(z2, l7lVar, ipaVarA, w1bVarA, null, gh5VarK, wceVar, i5, 16);
            o7lVar2 = l7lVar;
            w1bVar2 = w1bVarA;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            ipaVarA = ipaVar;
            w1bVar2 = w1bVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq(obj, z, o7lVar2, ipaVarA, w1bVar2, gh5Var, i);
        }
    }

    public static final void j(y7p y7pVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        y7pVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-569854800);
        int i2 = i | (wceVar.h(y7pVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
            vlf vlfVar = vlf.u;
            uvh uvhVar = new uvh(1.0f, true);
            zfx.b.getClass();
            vlfVar.y(new apy(y7pVar.a), ut3.J0(uvhVar, 0.0f, 0.0f, y29.G, 0.0f, 11), null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            yg8.f(y7pVar.d, ry8.d, a8g.MEDIUM, function1, null, false, wceVar, ((i2 << 3) & 7168) | 384, 48);
            wceVar.w(true);
            e78.d(wceVar, phw.g(l7lVar, y29.C));
            int i3 = y7pVar.b;
            vlfVar.I(dpy.f(uq50.V(R.plurals.park_list_trails_and_location, i3, new Object[]{Integer.valueOf(i3), y7pVar.c}, wceVar)), null, null, o29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            e78.d(wceVar, phw.g(l7lVar, y29.H));
            gsv.o.o(y7pVar.e, function0, null, wceVar, (i2 & SyslogConstants.LOG_ALERT) | 3072, 4);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) y7pVar, function0, (Object) function1, (Object) o7lVar, i, (byte) 2);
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
    public static final void k(zjo zjoVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2138230395);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(zjoVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = u.d(wceVar);
            }
            lgl lglVar = (lgl) objO0;
            String strC = zjoVar.f.c(wceVar, 0);
            boolean zH = ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 14) == 4) | wceVar.h(strC);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new d5p(zjoVar, lglVar, strC, function1);
                wceVar.R0(objO1);
            }
            jq6.k(null, (Function2) objO1, wceVar, 0, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new svp(zjoVar, function1, i, b);
        }
    }

    public static final void l(String str, final lzq lzqVar, final lzq lzqVar2, final float f, final float f2, final or4 or4Var, final float f3, rk5 rk5Var, final int i) {
        String str2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-690441889);
        int i2 = i | (wceVar.e(f) ? 2048 : 1024) | (wceVar.e(f2) ? 16384 : 8192) | (wceVar.h(or4Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            ozq ozqVar = (ozq) wceVar.n(l1z.a);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = androidx.compose.runtime.b.b(0);
                wceVar.R0(objO0);
            }
            str2 = str;
            syi.l(new apy(str2), null, false, false, szr.K(-304899968, wceVar, new bdq(lzqVar, or4Var, f3, f, lzqVar2, f2, ozqVar, (hqw) objO0, ut3.c0(ozqVar.b(lzqVar, Float.valueOf(f)), Float.valueOf(f), null, wceVar, (i2 >> 6) & SyslogConstants.LOG_ALERT, 2), ut3.c0(ozqVar.b(lzqVar2, Float.valueOf(f2)), Float.valueOf(f2), null, wceVar, (i2 >> 9) & SyslogConstants.LOG_ALERT, 2))), wceVar, 24576, 14);
            wceVar = wceVar;
        } else {
            str2 = str;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final String str3 = str2;
            f6sVarE.d = new Function2(str3, lzqVar, lzqVar2, f, f2, or4Var, f3, i) { // from class: cdq
                public final /* synthetic */ String b;
                public final /* synthetic */ lzq c;
                public final /* synthetic */ lzq d;
                public final /* synthetic */ float e;
                public final /* synthetic */ float f;
                public final /* synthetic */ or4 g;
                public final /* synthetic */ float h;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1573303);
                    a3j.l(this.b, this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void m(cso csoVar, o7l o7lVar, int i, zyu zyuVar, final gh5 gh5Var, rk5 rk5Var, int i2, int i3) {
        o7l o7lVar2;
        int i4;
        zyu zyuVar2;
        o7l o7lVar3;
        int i5;
        zyu zyuVarL;
        final int i6;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1015062827);
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 = i2 | 384;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = (wceVar.h(o7lVar2) ? 256 : 128) | i2;
        }
        int i8 = i4 | 11264;
        if (wceVar.t0(i8 & 1, (74899 & i8) != 74898)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                o7lVar3 = i7 != 0 ? l7l.b : o7lVar2;
                zyuVarL = szr.L(wceVar);
                i6 = 2;
            } else {
                wceVar.w0();
                i6 = i;
                o7lVar3 = o7lVar2;
                zyuVarL = zyuVar;
            }
            wceVar.x();
            huh huhVar = (huh) wceVar.n(lm5.n);
            final int iO = u84.O(csoVar.b(huhVar), wceVar);
            final int iO2 = u84.O(csoVar.c(huhVar), wceVar);
            final int iO3 = u84.O(8.0f, wceVar);
            o7l o7lVarQ = szr.Q(phw.e(o7lVar3, 1.0f), zyuVarL, true, false);
            boolean zF = wceVar.f(iO3) | wceVar.f(iO) | wceVar.f(iO2);
            Object objO0 = wceVar.o0();
            if (zF || objO0 == qk5.a) {
                Function2 function2 = new Function2() { // from class: lhr
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i9;
                        final shr rhrVar;
                        fhx fhxVar = (fhx) obj;
                        b96 b96Var = (b96) obj2;
                        fhxVar.getClass();
                        final gh5 gh5Var2 = gh5Var;
                        int i10 = ((znk) fhxVar.j(thr.HeightMeasure, new gh5(true, -1289364455, new zom(gh5Var2, (byte) 5))).get(0)).S(e96.b(0, 0, 0, 0, 15)).c;
                        int i11 = ((znk) fhxVar.j(thr.WidthMeasure, new gh5(true, 1273881292, new zom(gh5Var2, (byte) 4))).get(0)).S(e96.b(0, 0, 0, 0, 15)).b;
                        final int i12 = iO;
                        int i13 = i12 + iO2;
                        int iJ = b96.j(b96Var.a) - i13;
                        final byte b = i6;
                        int i14 = iO3;
                        int i15 = (b - 1) * i14;
                        int i16 = (iJ / b) - i15;
                        if (i11 >= i16) {
                            i16 = i11;
                        }
                        if ((i16 * b) + i15 <= iJ) {
                            i9 = i14;
                            rhrVar = new qhr(i16, i10, i9, i13, b);
                        } else {
                            i9 = i14;
                            rhrVar = new rhr(i16, i10, i9, i13);
                        }
                        final long jA = e96.a(rhrVar.d(), rhrVar.d(), rhrVar.a(), rhrVar.a());
                        final int i17 = i9;
                        jdq jdqVarS = ((znk) fhxVar.j(thr.FinalPlacement, new gh5(true, 156339938, new Function2() { // from class: nhr
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                rk5 rk5Var2 = (rk5) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    long j = jA;
                                    boolean zG = wceVar2.g(j);
                                    shr shrVar = rhrVar;
                                    boolean zJ = zG | wceVar2.j(shrVar);
                                    int i18 = i12;
                                    boolean zF2 = zJ | wceVar2.f(i18);
                                    byte b2 = b;
                                    boolean zF3 = zF2 | wceVar2.f(b2);
                                    int i19 = i17;
                                    boolean zF4 = zF3 | wceVar2.f(i19);
                                    Object objO1 = wceVar2.o0();
                                    if (zF4 || objO1 == qk5.a) {
                                        phr phrVar = new phr(shrVar, j, i18, b2, i19);
                                        wceVar2.R0(phrVar);
                                        objO1 = phrVar;
                                    }
                                    mok mokVar = (mok) objO1;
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
                                    h7z.f(wceVar2, mokVar, ik5.g);
                                    h7z.f(wceVar2, q2qVarP, ik5.f);
                                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                                    h7z.e(wceVar2, ik5.k);
                                    h7z.f(wceVar2, o7lVarF, ik5.d);
                                    hza.i(0, gh5Var2, wceVar2, true);
                                } else {
                                    wceVar2.w0();
                                }
                                return Unit.a;
                            }
                        })).get(0)).S(b96Var.a);
                        return ook.w0(fhxVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 22));
                    }
                };
                wceVar.R0(function2);
                objO0 = function2;
            }
            jq6.k(o7lVarQ, (Function2) objO0, wceVar, 0, 0);
            zyuVar2 = zyuVarL;
            i5 = i6;
        } else {
            wceVar.w0();
            zyuVar2 = zyuVar;
            o7lVar3 = o7lVar2;
            i5 = i;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mhr(csoVar, o7lVar3, i5, zyuVar2, gh5Var, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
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
    public static final void n(cpy cpyVar, adt adtVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        boolean z;
        wce wceVar;
        f6s f6sVarE;
        o7l o7lVar3;
        int i4;
        jy9 jy9Var = jy9.r;
        cpyVar.getClass();
        adtVar.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-500591246);
        if ((i & 6) == 0) {
            i3 = (wceVar2.h(cpyVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar2.f(adtVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar2.j(function0) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i3 & 1, z)) {
                if (i5 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                i4 = bdt.a[adtVar.ordinal()];
                if (i4 != 1) {
                    wceVar = wceVar2;
                    wceVar.F0(-31842606);
                    jy9Var.E(cpyVar, null, function0, o7lVar3, null, false, false, null, null, 0, 0, wceVar, (i3 & 14) | 48 | (i3 & 896) | (i3 & 7168), 4080);
                    wceVar.w(false);
                } else {
                    if (i4 == 2) {
                        throw yjx.p(wceVar2, -31845156, false);
                    }
                    wceVar2.F0(-31835118);
                    jy9Var.y(cpyVar, null, function0, o7lVar3, null, false, false, null, null, 0, 0, wceVar2, (i3 & 14) | 48 | (i3 & 896) | (i3 & 7168), 4080);
                    wceVar = wceVar2;
                    wceVar.w(false);
                }
                o7lVar2 = o7lVar3;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new oq4((Object) cpyVar, (Object) adtVar, (Object) function0, o7lVar2, i, i2, (byte) 8);
            }
        }
        i3 |= 3072;
        o7lVar2 = o7lVar;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i3 & 1, z)) {
            if (i5 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            i4 = bdt.a[adtVar.ordinal()];
            if (i4 != 1) {
                wceVar = wceVar2;
                wceVar.F0(-31842606);
                jy9Var.E(cpyVar, null, function0, o7lVar3, null, false, false, null, null, 0, 0, wceVar, (i3 & 14) | 48 | (i3 & 896) | (i3 & 7168), 4080);
                wceVar.w(false);
            } else {
                if (i4 == 2) {
                    throw yjx.p(wceVar2, -31845156, false);
                }
                wceVar2.F0(-31835118);
                jy9Var.y(cpyVar, null, function0, o7lVar3, null, false, false, null, null, 0, 0, wceVar2, (i3 & 14) | 48 | (i3 & 896) | (i3 & 7168), 4080);
                wceVar = wceVar2;
                wceVar.w(false);
            }
            o7lVar2 = o7lVar3;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq4((Object) cpyVar, (Object) adtVar, (Object) function0, o7lVar2, i, i2, (byte) 8);
        }
    }

    public static final void o(utt uttVar, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        y3e y3eVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-471861570);
        int i2 = i | (wceVar.f(uttVar.ordinal()) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ofj ofjVar = al6.h;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            idu iduVarA = hdu.a(ofjVar, jy9.l, wceVar, 6);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.y(new bpy(uttVar.getResId()), e78.T(l7l.b, "trail_details_reviews_title"), null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24624, 0, 1004);
            y3eVar = gh5Var;
            y3eVar.invoke(kdu.a, wceVar, 54);
            wceVar.w(true);
        } else {
            y3eVar = gh5Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q((Object) uttVar, (Object) o7lVar, (b4e) y3eVar, i, (byte) 25);
        }
    }

    public static final void p(gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(450634026);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            mx8 mx8Var = zfx.a;
            o7l o7lVarF0 = ut3.F0(yg8.n(l7l.b, my8.d.d(wceVar), pwt.b(8.0f)), 8.0f);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hza.i(6, gh5Var, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ux(gh5Var, i, (byte) 25);
        }
    }

    public static final void q(final int i, final int i2, rk5 rk5Var, final boolean z) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(803108239);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (wceVar.i(z) ? 4 : 2) | i;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            boolean z2 = i4 != 0 ? true : z;
            j740.g(z2, null, bpa.f(null, 3), bpa.g(null, 3), null, keh.d, wceVar, (i3 & 14) | 200064, 18);
            z = z2;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(z, i, i2) { // from class: gzv
                public final /* synthetic */ boolean b;
                public final /* synthetic */ boolean c;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.c = i2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    boolean z3 = this.c;
                    boolean z4 = this.b;
                    a3j.q(iI0, z3 ? 1 : 0, (rk5) obj, z4);
                    return Unit.a;
                }
            };
        }
    }

    public static final void r(rux ruxVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(302646587);
        int i2 = i | (wceVar2.h(ruxVar) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | 384;
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            f7w f7wVar = f7w.Expanded;
            WeakHashMap weakHashMap = p530.x;
            Map mapB = rjk.b(new Pair(f7wVar, Float.valueOf(u84.Q(uq50.j(wsy.a(wceVar2).g, wceVar2).d(), wceVar2))));
            egc egcVar = egc.w;
            Pair pair = new Pair(f7wVar, k6w.b);
            f7w f7wVar2 = f7w.MidExpanded;
            Map mapE = sjk.e(pair, new Pair(f7wVar2, n6w.b), new Pair(f7w.Hidden, m6w.b));
            o7lVar2 = l7l.b;
            wceVar = wceVar2;
            egcVar.j(o7lVar2, szr.K(1466640415, wceVar2, new x9w(ruxVar, function0, (byte) 6)), mapE, false, f7wVar2, null, null, null, null, null, function0, mapB, null, wceVar, 25526, (i2 >> 3) & 14, 5096);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((Object) ruxVar, (Object) function0, (Object) o7lVar2, i, (byte) 23);
        }
    }

    public static final void s(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1897387545);
        if (wceVar.t0(i & 1, i != 0)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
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
            t2j.M(new qg20(new uzi(), ii20.All), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ih10(i, (byte) 11);
        }
    }

    public static final float t(int i, int i2, int i3, int i4, int i5, int i6, gjk gjkVar, int i7) {
        return i5 - gjkVar.V0(i, i4, i2, i3);
    }

    public static void u(long j, String str) {
        if (j >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j + ") must be >= 0");
    }

    public static void v(boolean z) {
        if (!z) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    public static final hr10 w(lr10 lr10Var) {
        Object obj;
        lr10Var.getClass();
        List list = lr10Var.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (hr10.e.contains(((hr10) obj2).b)) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int iIndexOf = hr10.e.indexOf(((hr10) next).b);
                do {
                    Object next2 = it.next();
                    int iIndexOf2 = hr10.e.indexOf(((hr10) next2).b);
                    if (iIndexOf > iIndexOf2) {
                        next = next2;
                        iIndexOf = iIndexOf2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (hr10) obj;
    }

    public static final cq0 x(List list) {
        if (list.isEmpty()) {
            return cq0.Unknown;
        }
        if (list.size() == 2) {
            return cq0.PlusPeak;
        }
        if (Intrinsics.f(CollectionsKt.U(list), mnx.INSTANCE)) {
            return cq0.Plus;
        }
        return Intrinsics.f(CollectionsKt.U(list), lnx.INSTANCE) ? cq0.Peak : cq0.Unknown;
    }

    public static final hr10 y(lr10 lr10Var) {
        Object next;
        Iterator it = lr10Var.d.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((hr10) next).b == gr10.Deny) {
                return (hr10) next;
            }
        }
        next = null;
        return (hr10) next;
    }

    public static final hr10 z(lr10 lr10Var) {
        Object next;
        Iterator it = lr10Var.d.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((hr10) next).b == gr10.Dismiss) {
                return (hr10) next;
            }
        }
        next = null;
        return (hr10) next;
    }

    public abstract void D(int i);

    public abstract void E(Typeface typeface, boolean z);
}
