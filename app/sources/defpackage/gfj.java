package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class gfj {
    public static Thread b;
    public static final /* synthetic */ int c = 0;
    public final /* synthetic */ byte a;

    public static final void A(tsu tsuVar, pqu pquVar, qqu qquVar, jru jruVar, lse lseVar, o7l o7lVar, e1i e1iVar, rk5 rk5Var, int i) {
        int i2;
        jru jruVar2;
        boolean z;
        ssu ssuVar;
        uo9 uo9Var;
        boolean z2;
        pk5 pk5Var;
        int i3;
        boolean z3;
        wce wceVar;
        boolean z4;
        pk5 pk5Var2;
        Object sfsVar;
        List list;
        pqu pquVar2;
        l7l l7lVar;
        pqu pquVar3 = pquVar;
        tsuVar.getClass();
        pquVar3.getClass();
        qquVar.getClass();
        jruVar.getClass();
        lseVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(79105207);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(tsuVar) : wceVar2.j(tsuVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar2.h(pquVar3) : wceVar2.j(pquVar3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar2.h(qquVar) : wceVar2.j(qquVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? wceVar2.h(jruVar) : wceVar2.j(jruVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? wceVar2.h(lseVar) : wceVar2.j(lseVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar2.h(e1iVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i4 = i2;
        if (wceVar2.t0(i4 & 1, (i4 & 599187) != 599186)) {
            wceVar2.y0();
            if ((i & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            Object objO0 = wceVar2.o0();
            pk5 pk5Var3 = qk5.a;
            if (objO0 == pk5Var3) {
                objO0 = pqw.b(new sd1(e1iVar, (byte) 18));
                wceVar2.R0(objO0);
            }
            w5x w5xVar = (w5x) objO0;
            ssu ssuVar2 = tsuVar.b;
            uo9 uo9Var2 = tsuVar.c;
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            l7l l7lVar2 = l7l.b;
            o7l o7lVarD2 = phw.d(l7lVar2, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarD2);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            int i5 = i4 & SyslogConstants.LOG_ALERT;
            B(tsuVar, pquVar3, wceVar2, i4 & 126);
            if (ssuVar2 != null) {
                int i6 = 6;
                if (ssuVar2 instanceof rsu) {
                    wceVar2.F0(63974477);
                    C(null, wceVar2, 0);
                    wceVar2.w(false);
                    Unit unit = Unit.a;
                    ssuVar = ssuVar2;
                    wceVar = wceVar2;
                    pk5Var = pk5Var3;
                    uo9Var = uo9Var2;
                    z2 = false;
                    z3 = true;
                    i3 = 32;
                } else if (ssuVar2 instanceof psu) {
                    wceVar2.F0(1979547503);
                    uo9Var = uo9Var2;
                    wceVar2.A0(63977817, uo9Var);
                    int i7 = i4 >> 6;
                    ssuVar = ssuVar2;
                    b0f.d(((psu) ssuVar2).a, qquVar, lseVar, null, e1iVar, wceVar2, ((i4 >> 3) & SyslogConstants.LOG_ALERT) | (i7 & 896) | (i7 & 57344));
                    z2 = false;
                    wceVar2.w(false);
                    wceVar2.w(false);
                    Unit unit2 = Unit.a;
                    pk5Var = pk5Var3;
                    z3 = true;
                    i3 = 32;
                    wceVar = wceVar2;
                } else {
                    ssuVar = ssuVar2;
                    uo9Var = uo9Var2;
                    z2 = false;
                    if (ssuVar instanceof qsu) {
                        wceVar2.F0(1983743818);
                        o7l o7lVarD3 = phw.d(l7lVar2, 1.0f);
                        boolean zJ = wceVar2.j(ssuVar) | (i5 == 32 || ((i4 & 64) != 0 && wceVar2.j(pquVar3)));
                        Object objO1 = wceVar2.o0();
                        if (zJ || objO1 == pk5Var3) {
                            objO1 = new lgt(ssuVar, pquVar3, (byte) 27);
                            wceVar2.R0(objO1);
                        }
                        pk5Var = pk5Var3;
                        i3 = 32;
                        z3 = true;
                        p45.d(o7lVarD3, e1iVar, null, null, null, null, false, null, (Function1) objO1, wceVar2, ((i4 >> 15) & SyslogConstants.LOG_ALERT) | 6, 508);
                        wceVar = wceVar2;
                        wceVar.w(false);
                        Unit unit3 = Unit.a;
                    } else {
                        z = false;
                        wceVar2 = wceVar2;
                    }
                }
                wceVar.w(z3);
                if ((ssuVar instanceof psu) && uo9Var == uo9.Trails) {
                    wceVar.F0(-654322745);
                    boolean zBooleanValue = ((Boolean) w5xVar.getValue()).booleanValue();
                    boolean z5 = (i5 == i3 || ((i4 & 64) != 0 && wceVar.j(pquVar3))) ? z3 : z2;
                    Object objO2 = wceVar.o0();
                    if (z5 || objO2 == pk5Var) {
                        l7lVar = l7lVar2;
                        z4 = z2;
                        pk5Var2 = pk5Var;
                        fru fruVar = new fru(0, pquVar3, pqu.class, "mapControlClicked", "mapControlClicked()V", 0, (byte) 10);
                        wceVar.R0(fruVar);
                        objO2 = fruVar;
                    } else {
                        z4 = z2;
                        l7lVar = l7lVar2;
                        pk5Var2 = pk5Var;
                    }
                    zfx.b.getClass();
                    wce wceVar3 = wceVar;
                    sao.n(zBooleanValue, (Function0) ((dfh) objO2), y29.G, fk3.a.a(l7lVar, jy9.j), wceVar3, 6, 0);
                    wceVar2 = wceVar3;
                    wceVar2.w(z4);
                } else {
                    pquVar3 = pquVar3;
                    z4 = z2;
                    i6 = 6;
                    wceVar2 = wceVar;
                    pk5Var2 = pk5Var;
                    wceVar2.F0(-654047899);
                    wceVar2.w(z4);
                }
                boolean z6 = tsuVar.f;
                wo9 wo9Var = tsuVar.d;
                List list2 = tsuVar.e;
                boolean z7 = (i5 == i3 || ((i4 & 64) != 0 && wceVar2.j(pquVar3))) ? true : z4;
                Object objO3 = wceVar2.o0();
                if (z7 || objO3 == pk5Var2) {
                    list = list2;
                    pquVar2 = pquVar;
                    sfsVar = new sfs(1, pquVar2, pqu.class, "sortSelected", "sortSelected(Lcom/alltrails/feature/saved/tab/downloads/ui/DownloadsSortOrder;)V", 0, (byte) 29);
                    wceVar2.R0(sfsVar);
                } else {
                    list = list2;
                    sfsVar = objO3;
                    pquVar2 = pquVar3;
                }
                Function1 function1 = (Function1) ((dfh) sfsVar);
                boolean z8 = (i5 == i3 || ((i4 & 64) != 0 && wceVar2.j(pquVar2))) ? true : z4;
                Object objO4 = wceVar2.o0();
                if (z8 || objO4 == pk5Var2) {
                    fru fruVar2 = new fru(0, pquVar2, pqu.class, "sortSheetDismissed", "sortSheetDismissed()V", 0, (byte) 11);
                    wceVar2.R0(fruVar2);
                    objO4 = fruVar2;
                }
                c0f.i(z6, wo9Var, list, function1, (Function0) ((dfh) objO4), wceVar2, 0);
                dru druVar = tsuVar.g;
                boolean z9 = (i5 == i3 || ((i4 & 64) != 0 && wceVar2.j(pquVar2))) ? true : z4;
                Object objO5 = wceVar2.o0();
                if (z9 || objO5 == pk5Var2) {
                    fru fruVar3 = new fru(0, pquVar, pqu.class, "plusReminderConfirmed", "plusReminderConfirmed()V", 0, (byte) 12);
                    wceVar2.R0(fruVar3);
                    objO5 = fruVar3;
                }
                jruVar2 = jruVar;
                mcj.v(druVar, jruVar2, (Function0) ((dfh) objO5), wceVar2, i6 | ((i4 >> 3) & 896));
                wceVar2.w(true);
            } else {
                z = false;
            }
            throw yjx.p(wceVar2, 63973212, z);
        }
        jruVar2 = jruVar;
        wceVar2.w0();
        f6s f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3((p73) tsuVar, (Object) pquVar, (Object) qquVar, (Object) jruVar2, (Object) lseVar, o7lVar, (Object) e1iVar, i, (byte) 11);
        }
    }

    public static final void B(tsu tsuVar, pqu pquVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        uo9 uo9Var;
        int i3;
        pk5 pk5Var;
        tsuVar.getClass();
        pquVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-269333135);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(tsuVar) : wceVar2.j(tsuVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar2.h(pquVar) : wceVar2.j(pquVar) ? 32 : 16;
        }
        int i4 = i2;
        if (wceVar2.t0(i4 & 1, (i4 & 19) != 18)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(o7lVarE, y29.G, y29.C);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarG0);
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
            uo9 uo9Var2 = tsuVar.c;
            int i5 = i4 & SyslogConstants.LOG_ALERT;
            boolean z = i5 == 32 || ((i4 & 64) != 0 && wceVar2.j(pquVar));
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO0 == pk5Var2) {
                uo9Var = uo9Var2;
                i3 = i5;
                pk5Var = pk5Var2;
                esu esuVar = new esu(1, pquVar, pqu.class, "filterSelected", "filterSelected(Lcom/alltrails/feature/saved/tab/downloads/ui/DownloadsFilter;)V", 0, (byte) 0);
                wceVar2.R0(esuVar);
                objO0 = esuVar;
            } else {
                uo9Var = uo9Var2;
                i3 = i5;
                pk5Var = pk5Var2;
            }
            b(uo9Var, (Function1) ((dfh) objO0), new uvh(1.0f, true), wceVar2, 0);
            if (tsuVar.b instanceof qsu) {
                wceVar = wceVar2;
                wceVar.F0(1318101069);
                wceVar.w(false);
            } else {
                wceVar2.F0(1317671502);
                vlf vlfVar = vlf.j;
                mx8 mx8Var = mx8.a;
                gx8 gx8Var = gx8.G;
                String strD0 = uq50.d0(wceVar2, R.string.saved_tab_downloads_sort_button_content_description);
                String strD1 = uq50.d0(wceVar2, R.string.list_sort_dropdown_click_label);
                a8g a8gVar = a8g.SMALL;
                boolean z2 = i3 == 32 || ((i4 & 64) != 0 && wceVar2.j(pquVar));
                Object objO1 = wceVar2.o0();
                if (z2 || objO1 == pk5Var) {
                    fru fruVar = new fru(0, pquVar, pqu.class, "sortControlClicked", "sortControlClicked()V", 0, HttpConstants.CR);
                    wceVar2.R0(fruVar);
                    objO1 = fruVar;
                }
                vlfVar.x(gx8Var, strD0, strD1, null, false, a8gVar, null, null, (Function0) ((dfh) objO1), wceVar2, 196608, 216);
                wceVar = wceVar2;
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(tsuVar, pquVar, i, (byte) 19);
        }
    }

    public static final void C(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1024933377);
        int i2 = i | 6;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.g, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hct hctVar = hct.k;
            mx8 mx8Var = zfx.a;
            hctVar.g(0, 2, wceVar, null, l29.d);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, b2);
        }
    }

    public static final void D(osu osuVar, lse lseVar, o7l o7lVar, pqu pquVar, qqu qquVar, jru jruVar, e1i e1iVar, rk5 rk5Var, int i) {
        pqu pquVar2;
        qqu qquVar2;
        jru jruVar2;
        int i2;
        jru jruVar3;
        qqu qquVar3;
        pqu pquVar3;
        osuVar.getClass();
        lseVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(649630126);
        byte b2 = 4;
        int i3 = i | (wceVar.j(osuVar) ? 4 : 2) | (wceVar.h(lseVar) ? 32 : 16) | 74752 | (wceVar.h(e1iVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        boolean z = true;
        if (wceVar.t0(i3 & 1, (599187 & i3) != 599186)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                qqu qquVar4 = (qqu) osuVar.u.getValue();
                i2 = i3 & (-523265);
                jruVar3 = (jru) osuVar.t.getValue();
                qquVar3 = qquVar4;
                pquVar3 = osuVar;
            } else {
                wceVar.w0();
                i2 = i3 & (-523265);
                pquVar3 = pquVar;
                qquVar3 = qquVar;
                jruVar3 = jruVar;
            }
            wceVar.x();
            Unit unit = Unit.a;
            if ((i2 & 14) != 4 && !wceVar.j(osuVar)) {
                z = false;
            }
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new kiu(osuVar, b2);
                wceVar.R0(objO0);
            }
            d0f.i(unit, null, (Function1) objO0, wceVar, 6);
            A((tsu) hvo.u(osuVar.c.d, wceVar, 0).getValue(), pquVar3, qquVar3, jruVar3, lseVar, o7lVar, e1iVar, wceVar, ((i2 << 9) & 57344) | 196608 | (i2 & 3670016));
            jruVar2 = jruVar3;
            qquVar2 = qquVar3;
            pquVar2 = pquVar3;
        } else {
            wceVar.w0();
            pquVar2 = pquVar;
            qquVar2 = qquVar;
            jruVar2 = jruVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf((Object) osuVar, (Object) lseVar, o7lVar, (Object) pquVar2, (Object) qquVar2, (Object) jruVar2, (Object) e1iVar, i, (byte) 19);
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
    public static final void E(hm10 hm10Var, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        Object next;
        boolean z;
        vlf vlfVar = vlf.u;
        hm10Var.getClass();
        List<gm10> list = hm10Var.b;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1265535144);
        int i2 = i | (wceVar.h(hm10Var) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | 384;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.D, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            vlfVar.J(cy3.f(wceVar, o7lVarF, ik5.d, R.string.mod_upsell_select_plan_header), null, new uhy(5), null, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 1002);
            wceVar = wceVar;
            wceVar.F0(-1668181071);
            String str = hm10Var.a;
            for (gm10 gm10Var : list) {
                boolean zF = Intrinsics.f(gm10Var.a, str);
                boolean zH = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.h(gm10Var);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new ycv(function1, gm10Var, b2);
                    wceVar.R0(objO0);
                }
                q(zF, gm10Var, (Function0) objO0, 0.0f, wceVar, 0);
            }
            wceVar.w(false);
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.f(((gm10) next).a, str));
            gm10 gm10Var2 = (gm10) next;
            if (gm10Var2 == null) {
                wceVar.F0(-173670321);
                wceVar.w(false);
            } else {
                wceVar.F0(-173670320);
                cpy cpyVar = gm10Var2.e;
                if (cpyVar == null) {
                    wceVar.F0(907063936);
                    wceVar.w(false);
                    z = false;
                } else {
                    wceVar.F0(907063937);
                    uiy uiyVar = uiy.Size100;
                    mx8 mx8Var = zfx.a;
                    z = false;
                    vlfVar.I(cpyVar, null, new uhy(5), o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 994);
                    wceVar = wceVar;
                    wceVar.w(false);
                }
                wceVar.w(z);
            }
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((byte) 6, i, (Object) hm10Var, (Object) o7lVar2, function1);
        }
    }

    public static final void F(vun vunVar, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1157518190);
        int i2 = i | (wceVar.j(vunVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            o7l o7lVarH0 = ut3.H0(l7l.b, y29.G, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            pcg pcgVar = new pcg(context);
            pcgVar.c = vunVar.a;
            thj.s(pcgVar.a(), context.getString(R.string.flyovers_main_cta_text), null, nw4.e, szr.K(389680631, wceVar, new fr(function1, vunVar, (byte) 11)), nw4.f, null, null, null, null, wceVar, 1794048, 0, 130956);
            e(vunVar, function0, wceVar, i2 & 126);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi((Object) vunVar, (Object) function0, (Object) function1, i, (byte) 24);
        }
    }

    public static final void G(o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1183453707);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            bx9 bx9Var = biw.a;
            o7lVar2 = o7lVar;
            jy9.G.F(o7lVar2, y29.A, false, wceVar, 6, 4);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar2, i, (byte) 25);
        }
    }

    public static final void H(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-127311961);
        if (wceVar.t0(i & 1, i != 0)) {
            idu iduVarA = hdu.a(new j42(y29.G, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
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
            G(phw.n(l7lVar, 24.0f), wceVar, 6);
            G(phw.g(phw.e(l7lVar, 0.9f), 16.0f), wceVar, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsj(i, HttpConstants.CR);
        }
    }

    public static final void I(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(881583998);
        if (wceVar.t0(i & 1, i != 0)) {
            byte b2 = 25;
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31(b2)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            j42 j42Var = new j42(y29.C, true, new b31(b2));
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVar);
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
            G(phw.g(phw.e(l7lVar, 0.5f), 20.0f), wceVar, 6);
            G(phw.g(phw.e(l7lVar, 1.0f), 20.0f), wceVar, 6);
            G(phw.g(phw.e(l7lVar, 0.75f), 20.0f), wceVar, 6);
            wceVar.w(true);
            G(phw.n(l7lVar, 96.0f), wceVar, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsj(i, (byte) 12);
        }
    }

    public static final void J(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1028885874);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = t94.a;
            ss4 ss4Var = ss4.f;
            mx8 mx8Var = zfx.a;
            ss4Var.g(new pa4(py8.d), phw.e(l7l.b, 1.0f), na4.Lg, oa4.Outline, null, null, wv7.f, wceVar, 12586416, SyslogConstants.LOG_ALERT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsj(i, (byte) 11);
        }
    }

    public static final void K(final cpy cpyVar, final o7l o7lVar, int i, rk5 rk5Var, final int i2, final int i3) {
        cpy cpyVar2;
        int i4;
        final int i5;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1275535715);
        if ((i2 & 6) == 0) {
            cpyVar2 = cpyVar;
            i4 = (wceVar2.h(cpyVar2) ? 4 : 2) | i2;
        } else {
            cpyVar2 = cpyVar;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.h(o7lVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                i5 = i;
                int i6 = wceVar2.f(i5) ? 256 : 128;
                i4 |= i6;
            } else {
                i5 = i;
            }
            i4 |= i6;
        } else {
            i5 = i;
        }
        if (wceVar2.t0(i4 & 1, (i4 & 147) != 146)) {
            wceVar2.y0();
            if ((i2 & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                }
            } else if ((i3 & 4) != 0) {
                i4 &= -897;
                i5 = 5;
            }
            wceVar2.x();
            vlf vlfVar = vlf.u;
            uiy uiyVar = uiy.Size50;
            mx8 mx8Var = zfx.a;
            wceVar = wceVar2;
            vlfVar.I(cpyVar2, o7lVar, new uhy(i5), l29.d, uiyVar, 0, 1, null, null, null, wceVar, (i4 & 14) | 1597440 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896), 0, 928);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: eyw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    gfj.K(cpyVar, o7lVar, i5, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void L(bpy bpyVar, rk5 rk5Var, int i) {
        bpy bpyVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1728330365);
        int i2 = (wceVar.h(bpyVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.A, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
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
            bpyVar2 = bpyVar;
            O(bpyVar2, cy3.f(wceVar, o7lVarF, ik5.d, R.string.split_pace_label), null, new bpy(R.string.elevation_gain_label_short), wceVar, (i2 & 14) | 384);
            rj3.a(yg8.n(phw.g(phw.e(l7lVar, 1.0f), 1.0f), cz8.d.d(wceVar), bb20.k), wceVar, 0);
            wceVar.w(true);
        } else {
            bpyVar2 = bpyVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new an9(bpyVar2, i, (byte) 3);
        }
    }

    public static final void M(gyw gywVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2069006369);
        int i2 = i | (wceVar.h(gywVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            byte b2 = 25;
            j42 j42Var = new j42(y29.E, true, new b31(b2));
            z24 z24Var = new z24(y29.J, (byte) 7);
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(phw.e(vbh.S(l7lVar, z24Var), 1.0f), y29.H, 0.0f, 2);
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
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
            x05 x05VarA2 = v05.a(new j42(y29.C, true, new b31(b2)), ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf.u.I(new bpy(R.string.share_memory_splits_title), null, null, l29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            L(gywVar.a, wceVar, 0);
            x05 x05VarA3 = v05.a(new j42(y29.A, true, new b31((byte) 25)), ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA3, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            wceVar.F0(367707402);
            Iterator it = gywVar.b.b.iterator();
            while (it.hasNext()) {
                N((fyw) it.next(), wceVar, 0);
            }
            jwo.r(wceVar, false, true, true);
            tsi.B(0, 1, wceVar, null);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sau(gywVar, i, (byte) 23);
        }
    }

    public static final void N(fyw fywVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(864452768);
        int i2 = (wceVar.h(fywVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            O(fywVar.a, fywVar.b, Float.valueOf(fywVar.c), fywVar.d, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sau(fywVar, i, (byte) 24);
        }
    }

    public static final void O(cpy cpyVar, cpy cpyVar2, Float f, cpy cpyVar3, rk5 rk5Var, int i) {
        boolean z;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(395384370);
        int i2 = (wceVar.h(cpyVar) ? 4 : 2) | i | (wceVar.h(cpyVar2) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= wceVar.h(f) ? 256 : 128;
        }
        int i3 = i2 | (wceVar.h(cpyVar3) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            zfx.b.getClass();
            j42 j42Var = new j42(y29.C, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            K(cpyVar, phw.r(l7lVar, 32.0f), 0, wceVar, (i3 & 14) | 48, 4);
            j42 j42Var2 = new j42(y29.A, true, new b31((byte) 25));
            kdu kduVar = kdu.a;
            o7l o7lVarA = kduVar.a(1.0f, l7lVar, true);
            idu iduVarA2 = hdu.a(j42Var2, ja3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarA);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            K(cpyVar2, phw.r(l7lVar, 40.0f), 0, wceVar, ((i3 >> 3) & 14) | 48, 4);
            if (f != null) {
                wceVar.F0(-1085184267);
                z = true;
                l(f.floatValue(), (i3 >> 6) & 14, wceVar, kduVar.a(1.0f, l7lVar, true));
                wceVar.w(false);
            } else {
                z = true;
                wceVar.F0(-1085081347);
                e78.d(wceVar, kduVar.a(1.0f, l7lVar, true));
                wceVar.w(false);
            }
            wceVar.w(z);
            K(cpyVar3, phw.r(l7lVar, 56.0f), 6, wceVar, ((i3 >> 9) & 14) | 48, 0);
            wceVar.w(z);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yz1((Object) cpyVar, (Object) cpyVar2, (Object) f, (Object) cpyVar3, i, (byte) 12);
        }
    }

    public static final void P(wb00 wb00Var, Function1 function1, Function1 function2, Function0 function0, osy osyVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        wb00Var.getClass();
        function1.getClass();
        function2.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1763457831);
        int i2 = (wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | i | (wceVar2.j(wb00Var) ? 4 : 2) | (wceVar2.j(function1) ? 32 : 16) | (wceVar2.j(function2) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024) | (wceVar2.h(osyVar) ? 16384 : 8192);
        if (wceVar2.t0(i2 & 1, (74899 & i2) != 74898)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = isg.y(h.b, wceVar2);
                wceVar2.R0(objO0);
            }
            to6 to6Var = (to6) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = vb00.b;
                wceVar2.R0(objO1);
            }
            y3e y3eVar = (y3e) ((dfh) objO1);
            boolean zJ = ((i2 & 14) == 4 || wceVar2.j(wb00Var)) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 7168) == 2048) | ((i2 & 896) == 256) | wceVar2.j(to6Var) | ((57344 & i2) == 16384);
            Object objO2 = wceVar2.o0();
            if (zJ || objO2 == pk5Var) {
                nw1 nw1Var = new nw1(HttpConstants.CR, wb00Var, to6Var, osyVar, function1, function0, function2, false);
                wceVar2.R0(nw1Var);
                objO2 = nw1Var;
            }
            wceVar = wceVar2;
            uwm.c(y3eVar, o7lVar, (Function1) objO2, wceVar, ((i2 >> 12) & SyslogConstants.LOG_ALERT) | 6, 0);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new row(wb00Var, function1, function2, function0, osyVar, o7lVar, i);
        }
    }

    public static final void Q(uwl uwlVar, Set set, o7l o7lVar, rk5 rk5Var, int i) {
        set.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(813232594);
        int i2 = i | (wceVar.h(uwlVar) ? 4 : 2) | (wceVar.h(set) ? 32 : 16);
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            SnapshotStateList snapshotStateList = uwlVar.a;
            sra sraVar = new sra(hbw.l);
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(sraVar);
            }
            oq9 oq9Var = new oq9((Object) sraVar, (byte) 12);
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new vu00(uwlVar, b2);
                wceVar.R0(objO0);
            }
            wgj.e(snapshotStateList, o7lVar, null, (Function0) objO0, null, null, null, null, null, null, oq9Var, wceVar, 48, 0, 4084);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(uwlVar, set, o7lVar, i, (byte) 20);
        }
    }

    public static final void R(w820 w820Var, Function1 function1, Function1 function2, Function2 function3, Function1 function4, Function0 function0, Function0 function5, Function0 function6, o7l o7lVar, rk5 rk5Var, int i) {
        Function1 function7;
        Function1 function8;
        Function2 function9;
        Function1 function10;
        Function0 function11;
        Function0 function12;
        wce wceVar;
        w820Var.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function0.getClass();
        function5.getClass();
        function6.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(326405732);
        int i2 = (wceVar2.h(w820Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            function7 = function1;
            i2 |= wceVar2.j(function7) ? 32 : 16;
        } else {
            function7 = function1;
        }
        if ((i & 384) == 0) {
            function8 = function2;
            i2 |= wceVar2.j(function8) ? 256 : 128;
        } else {
            function8 = function2;
        }
        if ((i & 3072) == 0) {
            function9 = function3;
            i2 |= wceVar2.j(function9) ? 2048 : 1024;
        } else {
            function9 = function3;
        }
        if ((i & 24576) == 0) {
            function10 = function4;
            i2 |= wceVar2.j(function10) ? 16384 : 8192;
        } else {
            function10 = function4;
        }
        if ((196608 & i) == 0) {
            function11 = function0;
            i2 |= wceVar2.j(function11) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function11 = function0;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar2.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            function12 = function6;
            i2 |= wceVar2.j(function12) ? 8388608 : 4194304;
        } else {
            function12 = function6;
        }
        if (wceVar2.t0(i2 & 1, (38347923 & i2) != 38347922)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            int i3 = i2;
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
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(0, vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            mx8 mx8Var = zfx.a;
            long jD = d19.d.d(wceVar2);
            o7l o7lVarY = o41.Y(l7l.b);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = new kbx(uhlVar, (byte) 15);
                wceVar2.R0(objO1);
            }
            fk1.d(oy2.g, eo1.F(o7lVarY, (Function1) objO1), szr.K(602966484, wceVar2, new c820(function5)), null, jD, 0L, 0.0f, wceVar2, 1573254, 40);
            rgr.f(w820Var, function7, function8, function9, function10, function11, function12, new uvh(1.0f, true), ((Number) uhlVar.getValue()).intValue(), wceVar2, (i3 & 524286) | ((i3 >> 3) & 3670016), 0);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pgr(w820Var, function1, function2, function3, function4, function0, function5, function6, o7lVar, i);
        }
    }

    public static final void S(String str, StringBuilder sb, List list) {
        sb.append(jwo.j(list.size(), "-- ", str, " (", ") --"));
        sb.append('\n');
        if (list.isEmpty()) {
            sb.append("(none)");
            sb.append('\n');
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sb.append(i0((ua4) it.next()));
                sb.append('\n');
            }
        }
        sb.append('\n');
    }

    public static final void T(String str, StringBuilder sb, List list) {
        sb.append(jwo.j(list.size(), "-- ", str, " (", ") --"));
        sb.append('\n');
        if (list.isEmpty()) {
            sb.append("(none)");
            sb.append('\n');
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
                sb.append('\n');
            }
        }
        sb.append('\n');
    }

    public static final int U(Collection collection) {
        collection.getClass();
        Collection collection2 = collection;
        int i = 0;
        if (collection2.isEmpty()) {
            return 0;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (((qlo) it.next()).getParentOverlayType() == null && (i = i + 1) < 0) {
                iz4.o();
                throw null;
            }
        }
        return i;
    }

    public static final String V(Number number, Number number2) {
        return "Random range is empty: [" + number + ", " + number2 + ").";
    }

    public static final String W(lex lexVar, ArrayList arrayList, ArrayList arrayList2) {
        StringBuilder sbN = coi.n("=== AllTrails Mapbox style composition ===\n");
        sbN.append(lexVar.b);
        sbN.append("\n\n-- Summary --\n");
        for (z4x z4xVar : lexVar.a.b) {
            sbN.append(z4xVar.a + ": " + z4xVar.b);
            sbN.append('\n');
        }
        sbN.append('\n');
        S("Expected base map styles", sbN, lexVar.c);
        S("Style files", sbN, arrayList);
        S("Tilesets", sbN, arrayList2);
        S("Style packs", sbN, lexVar.h);
        T("Style id disagreements", sbN, lexVar.i);
        T("Duplicate style packs for one style", sbN, lexVar.j);
        T("Style packs with no matching style file", sbN, lexVar.k);
        T("Bundled assets served over localhost", sbN, lexVar.l);
        T("Tilesets with no maxzoom cap applied", sbN, lexVar.m);
        T("Downloaded tilesets no style references", sbN, lexVar.n);
        T("Expected but not cached", sbN, lexVar.o);
        T("Read errors", sbN, lexVar.p);
        return sbN.toString();
    }

    public static void X(Object obj, String str) {
        if (obj != null) {
            return;
        }
        k530.j(str);
    }

    public static final void Y(int i, int i2) {
        if (i2 > i) {
            return;
        }
        wg3.l(V(Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static final void Z(long j) {
        if (j > 0) {
            return;
        }
        wg3.l(V(0L, Long.valueOf(j)));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00f8  */
    public static final void a(vn9 vn9Var, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        dx8 dx8Var = dx8.r;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-793339134);
        int i2 = i | (wceVar.h(vn9Var) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            a9g a9gVar = a9g.b;
            if (vn9Var == null) {
                bpy bpyVarH = yjx.h(840390629, R.string.park_download_education_download, wceVar);
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                zvz.d(bpyVarH, function0, true, o7lVar, dx8Var, a9gVar, true, false, null, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 1769856 | (i2 & 7168), 384);
                wceVar.w(false);
            } else if (vn9Var instanceof rn9) {
                wceVar.F0(839137330);
                bpy bpyVar = new bpy(R.string.downloading);
                float f = ((rn9) vn9Var).a;
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                int i3 = i2 >> 3;
                r2j.m(new efr(bpyVar, f, dx8Var, 24), function0, o7lVar, wceVar, (i3 & 896) | (i3 & SyslogConstants.LOG_ALERT) | 8);
                wceVar.w(false);
            } else if (vn9Var instanceof pn9) {
                bpy bpyVarH2 = yjx.h(839578522, R.string.downloaded, wceVar);
                zfx.a.getClass();
                mx8 mx8Var3 = mx8.a;
                zvz.d(bpyVarH2, function0, false, o7lVar, dx8Var, a9gVar, true, false, null, wceVar, 1769856 | ((i2 >> 3) & SyslogConstants.LOG_ALERT) | (i2 & 7168), 384);
                wceVar.w(false);
            } else if (vn9Var instanceof tn9) {
                bpy bpyVarH3 = yjx.h(839985304, R.string.park_download_education_download, wceVar);
                zfx.a.getClass();
                mx8 mx8Var4 = mx8.a;
                zvz.d(bpyVarH3, function0, true, o7lVar, dx8Var, a9gVar, z, false, null, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 196992 | (i2 & 7168) | ((i2 << 15) & 3670016), 384);
                wceVar.w(false);
            } else {
                bpy bpyVarH4 = yjx.h(840390629, R.string.park_download_education_download, wceVar);
                zfx.a.getClass();
                mx8 mx8Var5 = mx8.a;
                zvz.d(bpyVarH4, function0, true, o7lVar, dx8Var, a9gVar, true, false, null, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 1769856 | (i2 & 7168), 384);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) vn9Var, z, (Object) function0, (Object) o7lVar, i, (byte) 24);
        }
    }

    public static zb30 a0(List list) {
        Float fValueOf;
        Float fValueOf2;
        int iB;
        int iB2;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Math.abs(((x3f) obj).c()) <= Float.MAX_VALUE) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            float fC = ((x3f) it.next()).c();
            while (it.hasNext()) {
                fC = Math.min(fC, ((x3f) it.next()).c());
            }
            fValueOf = Float.valueOf(fC);
        } else {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.0f;
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            float fC2 = ((x3f) it2.next()).c();
            while (it2.hasNext()) {
                fC2 = Math.max(fC2, ((x3f) it2.next()).c());
            }
            fValueOf2 = Float.valueOf(fC2);
        } else {
            fValueOf2 = null;
        }
        float fFloatValue2 = fValueOf2 != null ? fValueOf2.floatValue() : 0.0f;
        boolean z = fFloatValue >= 0.0f;
        float fAbs = Math.abs(fFloatValue);
        if (z) {
            iB = gmk.b((fAbs - 10.0f) / 10.0f) * 10;
        } else {
            if (z) {
                k530.a();
                return null;
            }
            iB = gmk.b((fAbs + 10.0f) / 10.0f) * (-10);
        }
        boolean z2 = fFloatValue2 >= 0.0f;
        float fAbs2 = Math.abs(fFloatValue2);
        if (z2) {
            iB2 = gmk.b((fAbs2 + 10.0f) / 10.0f) * 10;
        } else {
            if (z2) {
                k530.a();
                return null;
            }
            iB2 = gmk.b((fAbs2 - 10.0f) / 10.0f) * (-10);
        }
        return new zb30(iB, iB2);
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
    public static final void b(uo9 uo9Var, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        uo9 uo9Var2;
        uo9Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1043662379);
        int i2 = i | (wceVar.f(uo9Var.ordinal()) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.F0(2062807288);
            wra entries = uo9.getEntries();
            ArrayList arrayList = new ArrayList(jz4.q(10, entries));
            Iterator<E> it = entries.iterator();
            while (it.hasNext()) {
                arrayList.add(new jl4(uq50.d0(wceVar, ((uo9) it.next()).getLabel()), null));
            }
            wceVar.w(false);
            tfg tfgVarC0 = isg.c0(arrayList);
            uo9Var2 = uo9Var;
            int iIndexOf = uo9.getEntries().indexOf(uo9Var2);
            egc egcVar = egc.j;
            jl4 jl4Var = (jl4) CollectionsKt.W(iIndexOf, tfgVarC0);
            boolean zH = wceVar.h(tfgVarC0) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new kl(function1, tfgVarC0);
                wceVar.R0(objO0);
            }
            egcVar.A(tfgVarC0, o7lVar, jl4Var, (Function1) objO0, null, wceVar, (i2 >> 3) & SyslogConstants.LOG_ALERT, 36);
        } else {
            uo9Var2 = uo9Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((byte) 3, i, (Object) uo9Var2, (Object) o7lVar, function1);
        }
    }

    public static final int b0(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    public static final void c(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(939204690);
        if (wceVar.t0(i & 1, i != 0)) {
            mcj.g(wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsj(i, (byte) 29);
        }
    }

    public static final ViewParent c0(View view) {
        view.getClass();
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(R.id.view_tree_disjoint_parent);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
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
    public static final void d(tjt tjtVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(128045720);
        byte b2 = 2;
        int i2 = (wceVar.h(tjtVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            apy apyVar = tjtVar.a;
            Object[] objArr = {apyVar};
            Object objO0 = wceVar.o0();
            Object obj = qk5.a;
            if (objO0 == obj) {
                objO0 = new lws((byte) 12);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar, 48);
            boolean zH = wceVar.h(apyVar);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == obj) {
                objO1 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO1);
            }
            uhl uhlVar2 = (uhl) objO1;
            String strH = cy3.h(R.string.review_gpt_summary_inline_title, 0, wceVar);
            String strC = apyVar.c(wceVar, 0);
            vlf vlfVar = vlf.u;
            tf1 tf1Var = new tf1();
            int iH = tf1Var.h(new nvw(0L, 0L, grd.j, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, (ujy) null, (fwv) null, 65531));
            try {
                tf1Var.e(strH);
                Unit unit = Unit.a;
                tf1Var.g(iH);
                tf1Var.e(ServerSentEventKt.SPACE);
                tf1Var.e(strC);
                cpy toyVar = new toy(tf1Var.i());
                tiy tiyVar = tiy.Size100;
                int i3 = ((Boolean) uhlVar.getValue()).booleanValue() ? Integer.MAX_VALUE : 3;
                o7l o7lVarE = phw.e(l7l.b, 1.0f);
                boolean z = ((Boolean) uhlVar2.getValue()).booleanValue() || ((Boolean) uhlVar.getValue()).booleanValue();
                boolean zH2 = wceVar.h(uhlVar);
                Object objO2 = wceVar.o0();
                if (zH2 || objO2 == obj) {
                    objO2 = new vyp(uhlVar, (byte) 28);
                    wceVar.R0(objO2);
                }
                o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarE, z, null, null, (Function0) objO2, 14);
                boolean zH3 = wceVar.h(uhlVar) | wceVar.h(uhlVar2);
                Object objO3 = wceVar.o0();
                if (zH3 || objO3 == obj) {
                    objO3 = new t3a(uhlVar, uhlVar2, b2);
                    wceVar.R0(objO3);
                }
                vlfVar.C(toyVar, tiyVar, o7lVarC, null, null, null, 2, i3, (Function1) objO3, wceVar, 1572912, 0, 568);
            } catch (Throwable th) {
                tf1Var.g(iH);
                throw th;
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f8q(tjtVar, i, (byte) 27);
        }
    }

    public static d0r d0(iy5 iy5Var, long j) {
        iy5Var.getClass();
        return new d0r("route_sent_" + iy5Var.name() + "_" + j);
    }

    public static final void e(vun vunVar, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar;
        boolean z;
        boolean z2;
        Function0 function1 = function0;
        vunVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1889189855);
        int i2 = i | (wceVar2.j(vunVar) ? 4 : 2) | (wceVar2.j(function1) ? 32 : 16);
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new s2n((byte) 11);
                wceVar2.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarC = yhv.c(l7lVar, true, (Function1) objO0);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarC);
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
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.observation_image_label);
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            vlfVar.I(bpyVar, null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 998);
            wceVar = wceVar2;
            String str = vunVar.c;
            if (str == null) {
                wceVar.F0(-1992143973);
                wceVar.w(false);
                z2 = true;
                function1 = function1;
            } else {
                wceVar.F0(-1992143972);
                if (vunVar.b != null) {
                    wceVar.F0(785696405);
                    egc egcVar = egc.p;
                    apy apyVar = new apy(str);
                    siy siyVar = siy.Size100;
                    o7l o7lVarH0 = ut3.H0(l7lVar, 4.0f, 0.0f, 2);
                    Object objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new s2n((byte) 10);
                        wceVar.R0(objO1);
                    }
                    z = false;
                    egcVar.k(apyVar, siyVar, yhv.c(o7lVarH0, false, (Function1) objO1), null, o29Var, null, null, null, false, function1, 0, 0, wceVar, ((i2 << 24) & 1879048192) | 48, 0, 3560);
                    wceVar.w(false);
                } else {
                    z = false;
                    vlfVar.J(jg3.d(wceVar, 786107930, str), ut3.H0(l7lVar, 4.0f, 0.0f, 2), null, o29Var, viy.Size100, 0, 0, null, null, null, wceVar, 24624, 996);
                    wceVar = wceVar;
                    wceVar.w(false);
                }
                wceVar.w(z);
                z2 = true;
            }
            wceVar.w(z2);
        } else {
            function1 = function1;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(vunVar, function1, i, (byte) 19);
        }
    }

    public static final int e0(cxr cxrVar, IntRange intRange) {
        cxrVar.getClass();
        if (intRange.isEmpty()) {
            i1f.i(intRange, "Cannot get random in empty range: ");
            return 0;
        }
        int i = intRange.c;
        int i2 = intRange.b;
        if (i < Integer.MAX_VALUE) {
            return cxrVar.f(i2, i + 1);
        }
        return i2 > Integer.MIN_VALUE ? cxrVar.f(i2 - 1, i) + 1 : cxrVar.e();
    }

    public static final void f(List list, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1966823651);
        byte b2 = 2;
        int i2 = (wceVar.h(list) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
        } else if (list.size() == 1) {
            wceVar.F0(-1699341994);
            vun vunVar = (vun) CollectionsKt.U(list);
            boolean zJ = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(vunVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new drn(vunVar, function1, b2);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            boolean zJ2 = wceVar.j(vunVar) | ((i2 & 896) == 256);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new drn(function2, vunVar, (byte) 3);
                wceVar.R0(objO1);
            }
            F(vunVar, function0, (Function0) objO1, wceVar, 0);
            wceVar.w(false);
        } else {
            wceVar.F0(-1699070465);
            i(list, function1, function2, wceVar, i2 & 1022);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi((Object) list, (Object) function1, (Object) function2, i, (byte) 23);
        }
    }

    public static final void f0(View view, ViewGroup viewGroup) {
        view.getClass();
        view.setTag(R.id.view_tree_disjoint_parent, viewGroup);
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
    public static final void g(int i, rk5 rk5Var, o7l o7lVar, Function0 function0, boolean z) {
        ex8 ex8Var = ex8.l;
        jy9 jy9Var = jy9.r;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(589649354);
        int i2 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            a9g a9gVar = a9g.b;
            if (z) {
                bpy bpyVarH = yjx.h(-172157529, R.string.map, wceVar);
                xp3 xp3Var = xp3.MEDIUM;
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                int i3 = i2 << 3;
                jy9Var.t(bpyVarH, null, function0, o7lVar, xp3Var, false, false, a9gVar, ex8Var, 0, 0, wceVar, 12607536 | (i3 & 896) | (i3 & 7168), 0, 3680);
                wceVar.w(false);
            } else {
                bpy bpyVarH2 = yjx.h(-171810298, R.string.map, wceVar);
                xp3 xp3Var2 = xp3.MEDIUM;
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                int i4 = i2 << 3;
                jy9Var.y(bpyVarH2, null, function0, o7lVar, xp3Var2, false, false, a9gVar, ex8Var, 0, 0, wceVar, 12607536 | (i4 & 896) | (i4 & 7168), 3680);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new moh(z, function0, o7lVar, i, (byte) 3);
        }
    }

    public static final int g0(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }

    public static final void h(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1390750788);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(988489713, wceVar, new zrd(o7lVar, (byte) 23)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i, (byte) 24);
        }
    }

    public static final long h0() {
        return System.currentTimeMillis();
    }

    public static final void i(List list, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        int i2;
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(724688996);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(list) : wceVar.j(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function2) ? 256 : 128;
        }
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            int i3 = i2 & 14;
            boolean zH = wceVar.h(e1iVarA) | (i3 == 4 || ((i2 & 8) != 0 && wceVar.j(list)));
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new f01(e1iVarA, list, null, b2);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, list, (Function2) objO0);
            j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            cso csoVarM = ut3.M(2, y29.G, 0.0f);
            int i4 = ((i3 == 4 || ((i2 & 8) != 0 && wceVar.j(list))) ? (char) 1 : (char) 0) | ((i2 & 896) == 256 ? (char) 1 : (char) 0) | ((i2 & SyslogConstants.LOG_ALERT) != 32 ? (byte) 0 : (byte) 1);
            Object objO1 = wceVar.o0();
            if (i4 != 0 || objO1 == pk5Var) {
                objO1 = new voi((Object) list, (Object) function1, (Object) function2, (byte) 16);
                wceVar.R0(objO1);
            }
            p45.f(null, e1iVarA, csoVarM, j42Var, ja3Var, null, false, null, (Function1) objO1, wceVar, 196608, 457);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((Object) list, (Object) function1, (Object) function2, i, (byte) 6);
        }
    }

    public static final String i0(ua4 ua4Var) {
        ua4Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(ua4Var.a);
        String str = ua4Var.c;
        if (str != null) {
            sb.append("  [" + str + "]");
        }
        sb.append('\n');
        String str2 = ua4Var.f;
        String str3 = ua4Var.b;
        sb.append(str2 != null ? u.j("  ", str2, ": ", str3) : rr4.l("  ", str3));
        sb.append('\n');
        for (j89 j89Var : ua4Var.d) {
            sb.append("  " + j89Var.a + ": " + j89Var.b);
            sb.append('\n');
        }
        return sb.toString();
    }

    public static final void j(mom momVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        momVar.getClass();
        i1r i1rVar = momVar.a;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(639610667);
        int i2 = i | (wceVar.h(momVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            owt owtVarB = pwt.b(16.0f);
            o7l o7lVarC = androidx.compose.foundation.b.c(phw.e(o7lVar, 1.0f), false, null, null, function0, 15);
            o7lVarC.getClass();
            o7l o7lVarG0 = ut3.G0(thj.C(isg.X(o7lVarC, 2.0f, owtVarB, false, 28), i1rVar, owtVarB, wceVar), 24.0f, 16.0f);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVar);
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
            i1r.Companion.getClass();
            h1r.a(i1rVar).e(k1r.Small, wceVar, 6);
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, 4.0f));
            vlf.u.y(momVar.b, null, null, null, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            wceVar.w(true);
            e78.d(wceVar, phw.r(l7lVar, 8.0f));
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.k, "Navigate to Premium Upsell", null, null, null, wceVar, 48, 28);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi((Object) momVar, (Object) function0, (Object) o7lVar, i, (byte) 20);
        }
    }

    public static final Object j0(nml nmlVar, ceh cehVar) {
        nmlVar.getClass();
        cehVar.getClass();
        Bundle bundleB = nmlVar.i.b();
        if (bundleB == null) {
            aaa.b.getClass();
            bundleB = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
        }
        Map mapF = nmlVar.c.f();
        LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(mapF.size()));
        for (Map.Entry entry : mapF.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((mml) entry.getValue()).a);
        }
        return jq6.g0(cehVar).deserialize(new vyt(bundleB, linkedHashMap));
    }

    public static final void k(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(546958992);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            float f = y29.I;
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(phw.n(l7lVar, f), ry8.d.d(wceVar), pwt.a);
            mok mokVarC = rj3.c(jy9.g, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.r, null, null, null, l29.d, wceVar, 48, 12);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar, i, (byte) 19);
        }
    }

    public static final tfg k0(List list) {
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new p6y(((h6y) it.next()).b));
        }
        return isg.c0(arrayList);
    }

    public static final void l(float f, int i, rk5 rk5Var, o7l o7lVar) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1289832872);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = (wceVar.e(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            owt owtVarB = pwt.b(2.0f);
            o7l o7lVarG = phw.g(o7lVar, 8.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarG, wy8.d.d(wceVar), owtVarB);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            rj3.a(yg8.n(phw.c(phw.e(l7l.b, f), 1.0f), yx8.d.d(wceVar), owtVarB), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ks1(f, o7lVar, i, b2);
        }
    }

    public static final List l0(List list, qlo qloVar, boolean z) {
        list.getClass();
        qloVar.getClass();
        LinkedHashSet linkedHashSetP0 = CollectionsKt.P0(list);
        if (z) {
            linkedHashSetP0.add(qloVar);
        } else {
            linkedHashSetP0.remove(qloVar);
        }
        return CollectionsKt.M0(linkedHashSetP0);
    }

    public static final void m(final vn9 vn9Var, final boolean z, final boolean z2, final Function0 function0, final Function0 function1, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        int i4;
        o7l o7lVar3;
        vn9Var.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1394386419);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(vn9Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.i(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= wceVar.j(function1) ? 16384 : 8192;
        }
        int i5 = i2 & 32;
        if (i5 != 0) {
            i4 = i3 | 196608;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i3 | (wceVar.h(o7lVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        }
        if (wceVar.t0(i4 & 1, (74899 & i4) != 74898)) {
            l7l l7lVar = l7l.b;
            o7l o7lVar4 = i5 != 0 ? l7lVar : o7lVar2;
            o7l o7lVarE = phw.e(o7lVar4, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            o7l o7lVar5 = o7lVar4;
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            o7l o7lVarG = phw.g(phw.e(l7lVar, 1.0f), 8.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.m(o7lVarG, ofj.M(iz4.j(new vz4(d19.d.d(wceVar)), new vz4(y19.d.d(wceVar))), 0.0f, 0.0f, 14), null, 0.12f, 2), wceVar, 0);
            o7l o7lVarN = yg8.n(phw.e(l7lVar, 1.0f), py8.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            float f = y29.G;
            e250.c(ut3.I0(o7lVarN, f, y29.E, f, y29.A), null, false, szr.K(1486539711, wceVar, new y3e() { // from class: lfp
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    o7l o7lVarS;
                    ik3 ik3Var = (ik3) obj;
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ik3Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((wce) rk5Var2).h(ik3Var) ? 4 : 2;
                    }
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float fC = ik3Var.c() / 2.0f;
                        mx8 mx8Var2 = zfx.a;
                        l29 l29Var = l29.d;
                        xp3 xp3Var = xp3.MEDIUM;
                        ioy ioyVarR = vlf.R(null, l29Var, ujy.b, xp3Var.getTextSize(), new tbi(0, qbi.b, 0), null, 1, wceVar2, 196998);
                        float fMo568getMeasurementD9Ej5fM = m8g.Small.mo568getMeasurementD9Ej5fM();
                        zfx.b.getClass();
                        float fM672getPaddingHorizontalD9Ej5fM = (xp3Var.m672getPaddingHorizontalD9Ej5fM() * 2.0f) + xp3Var.m672getPaddingHorizontalD9Ej5fM() + ((j39) wceVar2.n(lm5.h)).p0((int) (lny.a(f9j.z(wceVar2), uq50.d0(wceVar2, R.string.map), ioyVarR, 0, 0L, 1020).c >> 32)) + fMo568getMeasurementD9Ej5fM + y29.D;
                        if (fp9.a(fM672getPaddingHorizontalD9Ej5fM, fC) > 0) {
                            fM672getPaddingHorizontalD9Ej5fM = fC;
                        }
                        o7l o7lVarS2 = l7l.b;
                        o7l o7lVarE2 = phw.e(o7lVarS2, 1.0f);
                        idu iduVarA = hdu.a(new j42(y29.C, true, new e42(jy9.p, (byte) 0)), jy9.m, wceVar2, 48);
                        int iHashCode2 = Long.hashCode(wceVar2.T);
                        q2q q2qVarP2 = wceVar2.p();
                        o7l o7lVarF2 = e78.F(wceVar2, o7lVarE2);
                        jk5.j0.getClass();
                        vuh vuhVar2 = ik5.b;
                        wceVar2.J0();
                        if (wceVar2.S) {
                            wceVar2.o(vuhVar2);
                        } else {
                            wceVar2.U0();
                        }
                        h7z.f(wceVar2, iduVarA, ik5.g);
                        h7z.f(wceVar2, q2qVarP2, ik5.f);
                        h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
                        h7z.e(wceVar2, ik5.k);
                        h7z.f(wceVar2, o7lVarF2, ik5.d);
                        vn9 vn9Var2 = vn9Var;
                        boolean z3 = vn9Var2 instanceof pn9;
                        if (z2) {
                            wceVar2.F0(-1756033533);
                            if (z3) {
                                o7lVarS = o7lVarS2;
                            } else {
                                if (1.0f <= 0.0d) {
                                    emg.a("invalid weight; must be greater than zero");
                                }
                                o7lVarS = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                            }
                            if (z3) {
                                o7lVarS = phw.s(o7lVarS, fC, ik3Var.c() - fM672getPaddingHorizontalD9Ej5fM);
                            }
                            gfj.a(vn9Var2, z, function0, o7lVarS, wceVar2, 0);
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(-1755391585);
                            wceVar2.w(false);
                        }
                        if (z3) {
                            o7lVarS2 = phw.s(o7lVarS2, fM672getPaddingHorizontalD9Ej5fM, fC);
                        }
                        if (1.0f <= 0.0d) {
                            emg.a("invalid weight; must be greater than zero");
                        }
                        gfj.g(0, wceVar2, o7lVarS2.d(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), function1, z3);
                        wceVar2.w(true);
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, 3072, 6);
            wceVar.w(true);
            o7lVar3 = o7lVar5;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mfp(vn9Var, z, z2, function0, function1, o7lVar3, i, i2);
        }
    }

    public static final hfj m0(List list) {
        list.getClass();
        return new hfj(list);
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
    public static final void n(o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        gh5 gh5Var = yqk.d;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2077835296);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            Function0 function0 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(function0);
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
            o7l o7lVarG = phw.g(phw.e(l7lVar, 1.0f), 8.0f);
            mx8 mx8Var = zfx.a;
            int i3 = i2;
            rj3.a(yg8.m(o7lVarG, ofj.M(iz4.j(new vz4(d19.d.d(wceVar)), new vz4(y19.d.d(wceVar))), 0.0f, 0.0f, 14), null, 0.12f, 2), wceVar, 0);
            o7l o7lVarN = yg8.n(phw.e(l7lVar, 1.0f), py8.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarI0 = ut3.I0(o7lVarN, f, y29.E, f, y29.A);
            idu iduVarA = hdu.a(new j42(y29.C, true, new e42(jy9.p, (byte) 0)), jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarI0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(function0);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            gh5Var.invoke(kdu.a, wceVar, Integer.valueOf((i3 & SyslogConstants.LOG_ALERT) | 6));
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qk4(o7lVar, i, (byte) 7);
        }
    }

    public static HashMap n0(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return (HashMap) new ObjectInputStream(new ByteArrayInputStream(Base64.decode(str.getBytes(), 0))).readObject();
        } catch (IOException | ClassNotFoundException unused) {
            Log.d("gfj", "decode object failure");
            return null;
        }
    }

    public static final void o(int i, int i2, rk5 rk5Var, o7l o7lVar) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(575987940);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                o7lVar = l7l.b;
            }
            n(o7lVar, wceVar, (i3 & 14) | 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e51((byte) 5, i, i2, o7lVar);
        }
    }

    public static final void p(Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1590114501);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.j(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ss4.i.a(new bpy(R.string.permit_reminder_notifications_off_title), new tb60(new bpy(R.string.permit_reminder_notifications_off_manage_settings), function0), new tb60(new bpy(R.string.permit_reminder_notifications_off_cancel), function1), null, null, new bpy(R.string.permit_reminder_notifications_off_body), k4q.d, function1, null, null, wceVar, 1572864 | ((i2 << 18) & 29360128), 0, 792);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i0q(function0, function1, i, (byte) 0);
        }
    }

    public static final void q(boolean z, gm10 gm10Var, Function0 function0, float f, rk5 rk5Var, int i) {
        float f2;
        long jD;
        long jD2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1459336933);
        int i2 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.h(gm10Var) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            float f3 = z ? 4.0f : 0.0f;
            owt owtVarB = pwt.b(16.0f);
            l7l l7lVar = l7l.b;
            o7l o7lVarX = isg.X(l7lVar, f3, owtVarB, false, 28);
            float f4 = z ? 1.5f : 1.0f;
            if (z) {
                wceVar.F0(-1855388101);
                mx8 mx8Var = zfx.a;
                jD = cz8.d.d(wceVar);
                wceVar.w(false);
            } else {
                wceVar.F0(-1855326442);
                mx8 mx8Var2 = zfx.a;
                jD = gz8.d.d(wceVar);
                wceVar.w(false);
            }
            o7l o7lVarI = hzg.i(uq50.m(o7lVarX, f4, jD, pwt.b(16.0f)), pwt.b(16.0f));
            if (z) {
                wceVar.F0(1684770264);
                jD2 = py8.d.d(wceVar);
                wceVar.w(false);
            } else {
                wceVar.F0(1684836790);
                jD2 = ry8.d.d(wceVar);
                wceVar.w(false);
            }
            o7l o7lVarE = phw.e(yg8.n(o7lVarI, jD2, bb20.k), 1.0f);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = u.d(wceVar);
            }
            o7l o7lVarB = u2j.B(ut3.F0(androidx.compose.foundation.b.b(o7lVarE, (lgl) objO0, null, false, null, null, function0, 28), 16.0f), new ykg((Object) gm10Var, (byte) 22), wceVar, 0);
            mok mokVarC = rj3.c(jy9.c, false);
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
            o7l o7lVarR = ut3.R(phw.e(phw.v(l7lVar, 3), 1.0f), null, 3);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarR);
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
            int i3 = (i2 >> 3) & 14;
            s(gm10Var, wceVar, i3);
            r(gm10Var, wceVar, i3);
            wceVar.w(true);
            wceVar.w(true);
            f2 = 16.0f;
        } else {
            wceVar.w0();
            f2 = f;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xt4(z, gm10Var, function0, f2, i);
        }
    }

    public static final void r(gm10 gm10Var, rk5 rk5Var, int i) {
        int i2;
        byte b2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2054710947);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(gm10Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(phw.v(l7lVar, 3), 1.0f);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            cpy cpyVar = gm10Var.b;
            uiy uiyVar = uiy.Size150;
            mx8 mx8Var = zfx.a;
            vlfVar.I(cpyVar, ut3.J0(l7lVar, 0.0f, 4.0f, 0.0f, 0.0f, 13), null, l29.d, uiyVar, 0, 0, null, Boolean.TRUE, null, wceVar, 100687920, 0, 740);
            cpy cpyVar2 = gm10Var.c;
            if (cpyVar2 == null) {
                wceVar.F0(-1418511185);
                wceVar.w(false);
            } else {
                wceVar.F0(-1418511184);
                vlfVar.I(cpyVar2, ut3.J0(l7lVar, 0.0f, 4.0f, 0.0f, 0.0f, 13), null, o29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24624, 0, 996);
                wceVar.w(false);
            }
            b2 = 1;
            wceVar.w(true);
        } else {
            b2 = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xdv(gm10Var, i, b2);
        }
    }

    public static final void s(gm10 gm10Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1970469660);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(gm10Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarV = phw.v(phw.e(l7l.b, 1.0f), 3);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarV);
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
            h1r h1rVar = i1r.Companion;
            i1r i1rVar = gm10Var.d;
            h1rVar.getClass();
            h1r.a(i1rVar).e(k1r.Medium, wceVar, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xdv(gm10Var, i, b2);
        }
    }

    public static final void t(dol dolVar, Function0 function0, List list, Function0 function1, Function1 function2, Function0 function3, Function1 function4, Function1 function5, rk5 rk5Var, int i) {
        dolVar.getClass();
        function0.getClass();
        list.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1775890162);
        int i2 = i | (wceVar.j(dolVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(list) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.j(function2) ? 16384 : 8192) | (wceVar.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function4) ? 1048576 : 524288) | (wceVar.j(function5) ? 8388608 : 4194304);
        if (wceVar.t0(i2 & 1, (i2 & 4793491) != 4793490)) {
            boolean zJ = ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256) | ((458752 & i2) == 131072) | ((3670016 & i2) == 1048576) | wceVar.j(dolVar) | ((i2 & 7168) == 2048) | ((57344 & i2) == 16384) | ((29360128 & i2) == 8388608);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                bkq bkqVar = new bkq(list, function3, function4, function0, dolVar, function1, function2, function5);
                wceVar.R0(bkqVar);
                objO0 = bkqVar;
            }
            p45.i(dolVar, "education_menu", null, null, null, null, null, null, (Function1) objO0, wceVar, i2 & 14, 1020);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ff(dolVar, function0, list, function1, function2, function3, function4, function5, i, (byte) 7);
        }
    }

    public static final void u(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-19889383);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, nw4.g, wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsj(i, (byte) 28);
        }
    }

    public static final void v(final vws vwsVar, final int i, final uws uwsVar, final Function1 function1, final Function1 function2, final Function1 function3, final Function1 function4, o7l o7lVar, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        o7l o7lVar2;
        final o7l o7lVar3;
        byte b2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-670066446);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(vwsVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.f(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.h(uwsVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar.j(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= wceVar.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i4 |= wceVar.j(function4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i5 = i3 & 128;
        if (i5 != 0) {
            i4 |= 12582912;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            if ((i2 & 12582912) == 0) {
                i4 |= wceVar.h(o7lVar2) ? 8388608 : 4194304;
            }
        }
        if (wceVar.t0(i4 & 1, (i4 & 4793491) != 4793490)) {
            l7l l7lVar = l7l.b;
            if (i5 != 0) {
                o7lVar2 = l7lVar;
            }
            e78.d(wceVar, phw.g(l7lVar, 36.0f));
            float f = y29.G;
            o7l o7lVarD = ut3.H0(l7lVar, f, 0.0f, 2).d(o7lVar2);
            int i6 = i4 & 896;
            boolean z = ((3670016 & i4) == 1048576) | (i6 == 256);
            Object objO0 = wceVar.o0();
            int i7 = i4;
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new jws(function4, uwsVar, (byte) 0);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarD, false, null, null, (Function0) objO0, 15);
            boolean z2 = vwsVar.f;
            boolean z3 = ((i7 & 57344) == 16384) | (i6 == 256);
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                objO1 = new jws(function2, uwsVar, (byte) 1);
                wceVar.R0(objO1);
            }
            Function0 function0 = (Function0) objO1;
            boolean z4 = ((i7 & 458752) == 131072) | (i6 == 256);
            Object objO2 = wceVar.o0();
            if (z4 || objO2 == pk5Var) {
                b2 = 2;
                objO2 = new jws(function3, uwsVar, b2);
                wceVar.R0(objO2);
            } else {
                b2 = 2;
            }
            byte b3 = b2;
            o7l o7lVar4 = o7lVar2;
            scj.h(uwsVar, z2, function1, function0, (Function0) objO2, o7lVarC, 0, wceVar, ((i7 >> 6) & 14) | ((i7 >> 3) & 896), 64);
            wceVar = wceVar;
            if (i != iz4.i(vwsVar.g)) {
                wceVar.F0(1059423878);
                e78.d(wceVar, phw.g(l7lVar, y29.H));
                jy9.t.C(ut3.H0(l7lVar, f, 0.0f, b3), null, 0.0f, wceVar, 0, 6);
                wceVar.w(false);
            } else {
                wceVar.F0(1059618000);
                wceVar.w(false);
            }
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: kws
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    gfj.v(vwsVar, i, uwsVar, function1, function2, function3, function4, o7lVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0131 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0133  */
    /* JADX WARN: Code duplicated, block: B:103:0x0136  */
    /* JADX WARN: Code duplicated, block: B:106:0x013b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0141  */
    /* JADX WARN: Code duplicated, block: B:110:0x014e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0151  */
    /* JADX WARN: Code duplicated, block: B:114:0x0157  */
    /* JADX WARN: Code duplicated, block: B:116:0x0164  */
    /* JADX WARN: Code duplicated, block: B:118:0x0167  */
    /* JADX WARN: Code duplicated, block: B:120:0x016d  */
    /* JADX WARN: Code duplicated, block: B:122:0x017a  */
    /* JADX WARN: Code duplicated, block: B:124:0x017d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0183  */
    /* JADX WARN: Code duplicated, block: B:128:0x018f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0193  */
    /* JADX WARN: Code duplicated, block: B:132:0x0199  */
    /* JADX WARN: Code duplicated, block: B:134:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:138:0x01af  */
    /* JADX WARN: Code duplicated, block: B:140:0x01be  */
    /* JADX WARN: Code duplicated, block: B:143:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:145:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:146:0x0200  */
    /* JADX WARN: Code duplicated, block: B:149:0x0224  */
    /* JADX WARN: Code duplicated, block: B:150:0x0247  */
    /* JADX WARN: Code duplicated, block: B:154:0x0275  */
    /* JADX WARN: Code duplicated, block: B:156:0x027d A[LOOP:0: B:152:0x026e->B:156:0x027d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:161:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:163:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:165:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:167:0x02da  */
    /* JADX WARN: Code duplicated, block: B:169:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:172:0x0304  */
    /* JADX WARN: Code duplicated, block: B:174:0x02a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x029e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:90:0x0107  */
    /* JADX WARN: Code duplicated, block: B:91:0x010a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0111  */
    /* JADX WARN: Code duplicated, block: B:97:0x0126  */
    /* JADX WARN: Code duplicated, block: B:98:0x0128  */
    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void w(vws vwsVar, Function0 function0, o7l o7lVar, Function1 function1, Function1 function2, Function1 function3, Function0 function4, Function0 function5, Function1 function6, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        int i4;
        Function1 function7;
        int i5;
        int i6;
        Function1 function8;
        int i7;
        int i8;
        Function1 function9;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        byte b2;
        byte b3;
        boolean z;
        Function0 function10;
        o7l o7lVar3;
        Function1 function11;
        Function1 function12;
        Function1 function13;
        Function0 function14;
        Function1 function15;
        f6s f6sVarE;
        o7l o7lVar4;
        Object obj;
        Function1 function16;
        Function1 function17;
        Function1 function18;
        Function0 function19;
        Function0 function20;
        Function1 function21;
        rws rwsVar;
        int i17;
        Function0 function22;
        int i18;
        Iterator it;
        boolean z2;
        Object next;
        int i19;
        Object objO0;
        Object objO1;
        Object objO2;
        Object objO3;
        Object objO4;
        Object objO5;
        vws vwsVar2 = vwsVar;
        Function0 function23 = function0;
        vwsVar2.getClass();
        List list = vwsVar2.g;
        function23.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1239618664);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(vwsVar2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function23) ? 32 : 16;
        }
        int i20 = i2 & 4;
        if (i20 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function7 = function1;
                    if (wceVar.j(function7)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        function8 = function2;
                        if (wceVar.j(function8)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        if ((196608 & i) == 0) {
                            function9 = function3;
                            if (wceVar.j(function9)) {
                                i9 = 131072;
                            } else {
                                i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i3 |= i9;
                        }
                        i10 = i2 & 64;
                        if (i10 != 0) {
                            if ((i & 1572864) == 0) {
                                if (wceVar.j(function4)) {
                                    i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                                } else {
                                    i11 = 524288;
                                }
                                i3 |= i11;
                            }
                            i12 = i2 & 128;
                            if (i12 != 0) {
                                if ((i & 12582912) == 0) {
                                    if (wceVar.j(function5)) {
                                        i13 = 8388608;
                                    } else {
                                        i13 = 4194304;
                                    }
                                    i3 |= i13;
                                }
                                i14 = i2 & 256;
                                if (i14 != 0) {
                                    i14 = i14;
                                    i15 = i3 | 100663296;
                                } else {
                                    if ((i & 100663296) != 0) {
                                        if (wceVar.j(function6)) {
                                            i16 = 67108864;
                                        } else {
                                            i16 = 33554432;
                                        }
                                        i3 |= i16;
                                    }
                                    i15 = i3;
                                }
                                b2 = 1;
                                b3 = 0;
                                if ((i15 & 38347923) != 38347922) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (wceVar.t0(i15 & 1, z)) {
                                    if (i20 != 0) {
                                        o7lVar4 = l7l.b;
                                    } else {
                                        o7lVar4 = o7lVar2;
                                    }
                                    obj = qk5.a;
                                    if (i4 != 0) {
                                        objO5 = wceVar.o0();
                                        if (objO5 == obj) {
                                            objO5 = new ais((byte) 10);
                                            wceVar.R0(objO5);
                                        }
                                        function16 = (Function1) objO5;
                                    } else {
                                        function16 = function7;
                                    }
                                    if (i6 != 0) {
                                        objO4 = wceVar.o0();
                                        if (objO4 == obj) {
                                            objO4 = new ais((byte) 11);
                                            wceVar.R0(objO4);
                                        }
                                        function17 = (Function1) objO4;
                                    } else {
                                        function17 = function8;
                                    }
                                    if (i8 != 0) {
                                        objO3 = wceVar.o0();
                                        if (objO3 == obj) {
                                            objO3 = new ais((byte) 12);
                                            wceVar.R0(objO3);
                                        }
                                        function18 = (Function1) objO3;
                                    } else {
                                        function18 = function9;
                                    }
                                    if (i10 != 0) {
                                        objO2 = wceVar.o0();
                                        if (objO2 == obj) {
                                            objO2 = new lws(b3);
                                            wceVar.R0(objO2);
                                        }
                                        function19 = (Function0) objO2;
                                    } else {
                                        function19 = function4;
                                    }
                                    if (i12 != 0) {
                                        objO1 = wceVar.o0();
                                        if (objO1 == obj) {
                                            objO1 = new lws(b2);
                                            wceVar.R0(objO1);
                                        }
                                        function20 = (Function0) objO1;
                                    } else {
                                        function20 = function5;
                                    }
                                    if (i14 != 0) {
                                        objO0 = wceVar.o0();
                                        if (objO0 == obj) {
                                            objO0 = new ais((byte) 14);
                                            wceVar.R0(objO0);
                                        }
                                        function21 = (Function1) objO0;
                                    } else {
                                        function21 = function6;
                                    }
                                    rwsVar = vwsVar2.d;
                                    if (!list.isEmpty()) {
                                        wceVar.F0(1351337326);
                                        i17 = i15 >> 6;
                                        x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                                        int iHashCode = Long.hashCode(wceVar.T);
                                        q2q q2qVarP = wceVar.p();
                                        o7l o7lVarF = e78.F(wceVar, o7lVar4);
                                        jk5.j0.getClass();
                                        function22 = ik5.b;
                                        wceVar.J0();
                                        if (wceVar.S) {
                                            wceVar.o(function22);
                                        } else {
                                            wceVar.U0();
                                        }
                                        h7z.f(wceVar, x05VarA, ik5.g);
                                        h7z.f(wceVar, q2qVarP, ik5.f);
                                        h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                                        h7z.e(wceVar, ik5.k);
                                        h7z.f(wceVar, o7lVarF, ik5.d);
                                        if (vwsVar2.c) {
                                            wceVar.F0(2052827271);
                                            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                            i18 = 0;
                                            wceVar.w(false);
                                        } else {
                                            i18 = 0;
                                            wceVar.F0(2052892619);
                                            wceVar.w(false);
                                        }
                                        int i21 = i15 >> 15;
                                        y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i21 & SyslogConstants.LOG_ALERT) | (i21 & 896));
                                        wceVar.F0(620420459);
                                        it = list.iterator();
                                        z2 = i18;
                                        while (true) {
                                            if (it.hasNext()) {
                                                wceVar.w(z2);
                                                if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                                    wceVar.F0(2053663340);
                                                    wceVar.w(z2);
                                                    function23 = function0;
                                                } else {
                                                    wceVar.F0(2053663341);
                                                    function23 = function0;
                                                    x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                                    wceVar.w(z2);
                                                }
                                                wceVar.w(true);
                                                wceVar.w(z2);
                                                break;
                                            }
                                            next = it.next();
                                            i19 = i18 + 1;
                                            if (i18 >= 0) {
                                                iz4.p();
                                                throw null;
                                            }
                                            v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                            vwsVar2 = vwsVar;
                                            i18 = i19;
                                            it = it;
                                        }
                                    } else {
                                        wceVar.F0(1352363674);
                                        wceVar.w(false);
                                    }
                                    function15 = function21;
                                    function10 = function19;
                                    function14 = function20;
                                    function13 = function18;
                                    function12 = function17;
                                    function11 = function16;
                                    o7lVar3 = o7lVar4;
                                } else {
                                    wceVar.w0();
                                    function10 = function4;
                                    o7lVar3 = o7lVar2;
                                    function11 = function7;
                                    function12 = function8;
                                    function13 = function9;
                                    function14 = function5;
                                    function15 = function6;
                                }
                                f6sVarE = wceVar.E();
                                if (f6sVarE != null) {
                                    f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                                }
                            }
                            i3 |= 12582912;
                            i14 = i2 & 256;
                            if (i14 != 0) {
                                i14 = i14;
                                i15 = i3 | 100663296;
                            } else {
                                if ((i & 100663296) != 0) {
                                    if (wceVar.j(function6)) {
                                        i16 = 67108864;
                                    } else {
                                        i16 = 33554432;
                                    }
                                    i3 |= i16;
                                }
                                i15 = i3;
                            }
                            b2 = 1;
                            b3 = 0;
                            if ((i15 & 38347923) != 38347922) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (wceVar.t0(i15 & 1, z)) {
                                if (i20 != 0) {
                                    o7lVar4 = l7l.b;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                obj = qk5.a;
                                if (i4 != 0) {
                                    objO5 = wceVar.o0();
                                    if (objO5 == obj) {
                                        objO5 = new ais((byte) 10);
                                        wceVar.R0(objO5);
                                    }
                                    function16 = (Function1) objO5;
                                } else {
                                    function16 = function7;
                                }
                                if (i6 != 0) {
                                    objO4 = wceVar.o0();
                                    if (objO4 == obj) {
                                        objO4 = new ais((byte) 11);
                                        wceVar.R0(objO4);
                                    }
                                    function17 = (Function1) objO4;
                                } else {
                                    function17 = function8;
                                }
                                if (i8 != 0) {
                                    objO3 = wceVar.o0();
                                    if (objO3 == obj) {
                                        objO3 = new ais((byte) 12);
                                        wceVar.R0(objO3);
                                    }
                                    function18 = (Function1) objO3;
                                } else {
                                    function18 = function9;
                                }
                                if (i10 != 0) {
                                    objO2 = wceVar.o0();
                                    if (objO2 == obj) {
                                        objO2 = new lws(b3);
                                        wceVar.R0(objO2);
                                    }
                                    function19 = (Function0) objO2;
                                } else {
                                    function19 = function4;
                                }
                                if (i12 != 0) {
                                    objO1 = wceVar.o0();
                                    if (objO1 == obj) {
                                        objO1 = new lws(b2);
                                        wceVar.R0(objO1);
                                    }
                                    function20 = (Function0) objO1;
                                } else {
                                    function20 = function5;
                                }
                                if (i14 != 0) {
                                    objO0 = wceVar.o0();
                                    if (objO0 == obj) {
                                        objO0 = new ais((byte) 14);
                                        wceVar.R0(objO0);
                                    }
                                    function21 = (Function1) objO0;
                                } else {
                                    function21 = function6;
                                }
                                rwsVar = vwsVar2.d;
                                if (!list.isEmpty()) {
                                    wceVar.F0(1351337326);
                                    i17 = i15 >> 6;
                                    x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, 0);
                                    int iHashCode2 = Long.hashCode(wceVar.T);
                                    q2q q2qVarP2 = wceVar.p();
                                    o7l o7lVarF2 = e78.F(wceVar, o7lVar4);
                                    jk5.j0.getClass();
                                    function22 = ik5.b;
                                    wceVar.J0();
                                    if (wceVar.S) {
                                        wceVar.o(function22);
                                    } else {
                                        wceVar.U0();
                                    }
                                    h7z.f(wceVar, x05VarA2, ik5.g);
                                    h7z.f(wceVar, q2qVarP2, ik5.f);
                                    h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                                    h7z.e(wceVar, ik5.k);
                                    h7z.f(wceVar, o7lVarF2, ik5.d);
                                    if (vwsVar2.c) {
                                        wceVar.F0(2052827271);
                                        jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                        i18 = 0;
                                        wceVar.w(false);
                                    } else {
                                        i18 = 0;
                                        wceVar.F0(2052892619);
                                        wceVar.w(false);
                                    }
                                    int i22 = i15 >> 15;
                                    y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i22 & SyslogConstants.LOG_ALERT) | (i22 & 896));
                                    wceVar.F0(620420459);
                                    it = list.iterator();
                                    z2 = i18;
                                    while (true) {
                                        if (it.hasNext()) {
                                            wceVar.w(z2);
                                            if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                                wceVar.F0(2053663340);
                                                wceVar.w(z2);
                                                function23 = function0;
                                            } else {
                                                wceVar.F0(2053663341);
                                                function23 = function0;
                                                x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                                wceVar.w(z2);
                                            }
                                            wceVar.w(true);
                                            wceVar.w(z2);
                                            break;
                                        }
                                        next = it.next();
                                        i19 = i18 + 1;
                                        if (i18 >= 0) {
                                            iz4.p();
                                            throw null;
                                        }
                                        v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                        vwsVar2 = vwsVar;
                                        i18 = i19;
                                        it = it;
                                    }
                                } else {
                                    wceVar.F0(1352363674);
                                    wceVar.w(false);
                                }
                                function15 = function21;
                                function10 = function19;
                                function14 = function20;
                                function13 = function18;
                                function12 = function17;
                                function11 = function16;
                                o7lVar3 = o7lVar4;
                            } else {
                                wceVar.w0();
                                function10 = function4;
                                o7lVar3 = o7lVar2;
                                function11 = function7;
                                function12 = function8;
                                function13 = function9;
                                function14 = function5;
                                function15 = function6;
                            }
                            f6sVarE = wceVar.E();
                            if (f6sVarE != null) {
                                f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                            }
                        }
                        i3 |= 1572864;
                        i12 = i2 & 128;
                        if (i12 != 0) {
                            if ((i & 12582912) == 0) {
                                if (wceVar.j(function5)) {
                                    i13 = 8388608;
                                } else {
                                    i13 = 4194304;
                                }
                                i3 |= i13;
                            }
                            i14 = i2 & 256;
                            if (i14 != 0) {
                                i14 = i14;
                                i15 = i3 | 100663296;
                            } else {
                                if ((i & 100663296) != 0) {
                                    if (wceVar.j(function6)) {
                                        i16 = 67108864;
                                    } else {
                                        i16 = 33554432;
                                    }
                                    i3 |= i16;
                                }
                                i15 = i3;
                            }
                            b2 = 1;
                            b3 = 0;
                            if ((i15 & 38347923) != 38347922) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (wceVar.t0(i15 & 1, z)) {
                                if (i20 != 0) {
                                    o7lVar4 = l7l.b;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                obj = qk5.a;
                                if (i4 != 0) {
                                    objO5 = wceVar.o0();
                                    if (objO5 == obj) {
                                        objO5 = new ais((byte) 10);
                                        wceVar.R0(objO5);
                                    }
                                    function16 = (Function1) objO5;
                                } else {
                                    function16 = function7;
                                }
                                if (i6 != 0) {
                                    objO4 = wceVar.o0();
                                    if (objO4 == obj) {
                                        objO4 = new ais((byte) 11);
                                        wceVar.R0(objO4);
                                    }
                                    function17 = (Function1) objO4;
                                } else {
                                    function17 = function8;
                                }
                                if (i8 != 0) {
                                    objO3 = wceVar.o0();
                                    if (objO3 == obj) {
                                        objO3 = new ais((byte) 12);
                                        wceVar.R0(objO3);
                                    }
                                    function18 = (Function1) objO3;
                                } else {
                                    function18 = function9;
                                }
                                if (i10 != 0) {
                                    objO2 = wceVar.o0();
                                    if (objO2 == obj) {
                                        objO2 = new lws(b3);
                                        wceVar.R0(objO2);
                                    }
                                    function19 = (Function0) objO2;
                                } else {
                                    function19 = function4;
                                }
                                if (i12 != 0) {
                                    objO1 = wceVar.o0();
                                    if (objO1 == obj) {
                                        objO1 = new lws(b2);
                                        wceVar.R0(objO1);
                                    }
                                    function20 = (Function0) objO1;
                                } else {
                                    function20 = function5;
                                }
                                if (i14 != 0) {
                                    objO0 = wceVar.o0();
                                    if (objO0 == obj) {
                                        objO0 = new ais((byte) 14);
                                        wceVar.R0(objO0);
                                    }
                                    function21 = (Function1) objO0;
                                } else {
                                    function21 = function6;
                                }
                                rwsVar = vwsVar2.d;
                                if (!list.isEmpty()) {
                                    wceVar.F0(1351337326);
                                    i17 = i15 >> 6;
                                    x05 x05VarA3 = v05.a(al6.d, jy9.o, wceVar, 0);
                                    int iHashCode3 = Long.hashCode(wceVar.T);
                                    q2q q2qVarP3 = wceVar.p();
                                    o7l o7lVarF3 = e78.F(wceVar, o7lVar4);
                                    jk5.j0.getClass();
                                    function22 = ik5.b;
                                    wceVar.J0();
                                    if (wceVar.S) {
                                        wceVar.o(function22);
                                    } else {
                                        wceVar.U0();
                                    }
                                    h7z.f(wceVar, x05VarA3, ik5.g);
                                    h7z.f(wceVar, q2qVarP3, ik5.f);
                                    h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                                    h7z.e(wceVar, ik5.k);
                                    h7z.f(wceVar, o7lVarF3, ik5.d);
                                    if (vwsVar2.c) {
                                        wceVar.F0(2052827271);
                                        jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                        i18 = 0;
                                        wceVar.w(false);
                                    } else {
                                        i18 = 0;
                                        wceVar.F0(2052892619);
                                        wceVar.w(false);
                                    }
                                    int i23 = i15 >> 15;
                                    y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i23 & SyslogConstants.LOG_ALERT) | (i23 & 896));
                                    wceVar.F0(620420459);
                                    it = list.iterator();
                                    z2 = i18;
                                    while (true) {
                                        if (it.hasNext()) {
                                            wceVar.w(z2);
                                            if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                                wceVar.F0(2053663340);
                                                wceVar.w(z2);
                                                function23 = function0;
                                            } else {
                                                wceVar.F0(2053663341);
                                                function23 = function0;
                                                x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                                wceVar.w(z2);
                                            }
                                            wceVar.w(true);
                                            wceVar.w(z2);
                                            break;
                                        }
                                        next = it.next();
                                        i19 = i18 + 1;
                                        if (i18 >= 0) {
                                            iz4.p();
                                            throw null;
                                        }
                                        v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                        vwsVar2 = vwsVar;
                                        i18 = i19;
                                        it = it;
                                    }
                                } else {
                                    wceVar.F0(1352363674);
                                    wceVar.w(false);
                                }
                                function15 = function21;
                                function10 = function19;
                                function14 = function20;
                                function13 = function18;
                                function12 = function17;
                                function11 = function16;
                                o7lVar3 = o7lVar4;
                            } else {
                                wceVar.w0();
                                function10 = function4;
                                o7lVar3 = o7lVar2;
                                function11 = function7;
                                function12 = function8;
                                function13 = function9;
                                function14 = function5;
                                function15 = function6;
                            }
                            f6sVarE = wceVar.E();
                            if (f6sVarE != null) {
                                f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                            }
                        }
                        i3 |= 12582912;
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i14 = i14;
                            i15 = i3 | 100663296;
                        } else {
                            if ((i & 100663296) != 0) {
                                if (wceVar.j(function6)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i3 |= i16;
                            }
                            i15 = i3;
                        }
                        b2 = 1;
                        b3 = 0;
                        if ((i15 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i15 & 1, z)) {
                            if (i20 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            obj = qk5.a;
                            if (i4 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == obj) {
                                    objO5 = new ais((byte) 10);
                                    wceVar.R0(objO5);
                                }
                                function16 = (Function1) objO5;
                            } else {
                                function16 = function7;
                            }
                            if (i6 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == obj) {
                                    objO4 = new ais((byte) 11);
                                    wceVar.R0(objO4);
                                }
                                function17 = (Function1) objO4;
                            } else {
                                function17 = function8;
                            }
                            if (i8 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == obj) {
                                    objO3 = new ais((byte) 12);
                                    wceVar.R0(objO3);
                                }
                                function18 = (Function1) objO3;
                            } else {
                                function18 = function9;
                            }
                            if (i10 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == obj) {
                                    objO2 = new lws(b3);
                                    wceVar.R0(objO2);
                                }
                                function19 = (Function0) objO2;
                            } else {
                                function19 = function4;
                            }
                            if (i12 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == obj) {
                                    objO1 = new lws(b2);
                                    wceVar.R0(objO1);
                                }
                                function20 = (Function0) objO1;
                            } else {
                                function20 = function5;
                            }
                            if (i14 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == obj) {
                                    objO0 = new ais((byte) 14);
                                    wceVar.R0(objO0);
                                }
                                function21 = (Function1) objO0;
                            } else {
                                function21 = function6;
                            }
                            rwsVar = vwsVar2.d;
                            if (!list.isEmpty()) {
                                wceVar.F0(1351337326);
                                i17 = i15 >> 6;
                                x05 x05VarA4 = v05.a(al6.d, jy9.o, wceVar, 0);
                                int iHashCode4 = Long.hashCode(wceVar.T);
                                q2q q2qVarP4 = wceVar.p();
                                o7l o7lVarF4 = e78.F(wceVar, o7lVar4);
                                jk5.j0.getClass();
                                function22 = ik5.b;
                                wceVar.J0();
                                if (wceVar.S) {
                                    wceVar.o(function22);
                                } else {
                                    wceVar.U0();
                                }
                                h7z.f(wceVar, x05VarA4, ik5.g);
                                h7z.f(wceVar, q2qVarP4, ik5.f);
                                h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
                                h7z.e(wceVar, ik5.k);
                                h7z.f(wceVar, o7lVarF4, ik5.d);
                                if (vwsVar2.c) {
                                    wceVar.F0(2052827271);
                                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                    i18 = 0;
                                    wceVar.w(false);
                                } else {
                                    i18 = 0;
                                    wceVar.F0(2052892619);
                                    wceVar.w(false);
                                }
                                int i24 = i15 >> 15;
                                y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i24 & SyslogConstants.LOG_ALERT) | (i24 & 896));
                                wceVar.F0(620420459);
                                it = list.iterator();
                                z2 = i18;
                                while (true) {
                                    if (it.hasNext()) {
                                        wceVar.w(z2);
                                        if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                            wceVar.F0(2053663340);
                                            wceVar.w(z2);
                                            function23 = function0;
                                        } else {
                                            wceVar.F0(2053663341);
                                            function23 = function0;
                                            x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                            wceVar.w(z2);
                                        }
                                        wceVar.w(true);
                                        wceVar.w(z2);
                                        break;
                                    }
                                    next = it.next();
                                    i19 = i18 + 1;
                                    if (i18 >= 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                    vwsVar2 = vwsVar;
                                    i18 = i19;
                                    it = it;
                                }
                            } else {
                                wceVar.F0(1352363674);
                                wceVar.w(false);
                            }
                            function15 = function21;
                            function10 = function19;
                            function14 = function20;
                            function13 = function18;
                            function12 = function17;
                            function11 = function16;
                            o7lVar3 = o7lVar4;
                        } else {
                            wceVar.w0();
                            function10 = function4;
                            o7lVar3 = o7lVar2;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function5;
                            function15 = function6;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                        }
                    }
                    i3 |= 196608;
                    function9 = function3;
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        if ((i & 1572864) == 0) {
                            if (wceVar.j(function4)) {
                                i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i11 = 524288;
                            }
                            i3 |= i11;
                        }
                        i12 = i2 & 128;
                        if (i12 != 0) {
                            if ((i & 12582912) == 0) {
                                if (wceVar.j(function5)) {
                                    i13 = 8388608;
                                } else {
                                    i13 = 4194304;
                                }
                                i3 |= i13;
                            }
                            i14 = i2 & 256;
                            if (i14 != 0) {
                                i14 = i14;
                                i15 = i3 | 100663296;
                            } else {
                                if ((i & 100663296) != 0) {
                                    if (wceVar.j(function6)) {
                                        i16 = 67108864;
                                    } else {
                                        i16 = 33554432;
                                    }
                                    i3 |= i16;
                                }
                                i15 = i3;
                            }
                            b2 = 1;
                            b3 = 0;
                            if ((i15 & 38347923) != 38347922) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (wceVar.t0(i15 & 1, z)) {
                                if (i20 != 0) {
                                    o7lVar4 = l7l.b;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                obj = qk5.a;
                                if (i4 != 0) {
                                    objO5 = wceVar.o0();
                                    if (objO5 == obj) {
                                        objO5 = new ais((byte) 10);
                                        wceVar.R0(objO5);
                                    }
                                    function16 = (Function1) objO5;
                                } else {
                                    function16 = function7;
                                }
                                if (i6 != 0) {
                                    objO4 = wceVar.o0();
                                    if (objO4 == obj) {
                                        objO4 = new ais((byte) 11);
                                        wceVar.R0(objO4);
                                    }
                                    function17 = (Function1) objO4;
                                } else {
                                    function17 = function8;
                                }
                                if (i8 != 0) {
                                    objO3 = wceVar.o0();
                                    if (objO3 == obj) {
                                        objO3 = new ais((byte) 12);
                                        wceVar.R0(objO3);
                                    }
                                    function18 = (Function1) objO3;
                                } else {
                                    function18 = function9;
                                }
                                if (i10 != 0) {
                                    objO2 = wceVar.o0();
                                    if (objO2 == obj) {
                                        objO2 = new lws(b3);
                                        wceVar.R0(objO2);
                                    }
                                    function19 = (Function0) objO2;
                                } else {
                                    function19 = function4;
                                }
                                if (i12 != 0) {
                                    objO1 = wceVar.o0();
                                    if (objO1 == obj) {
                                        objO1 = new lws(b2);
                                        wceVar.R0(objO1);
                                    }
                                    function20 = (Function0) objO1;
                                } else {
                                    function20 = function5;
                                }
                                if (i14 != 0) {
                                    objO0 = wceVar.o0();
                                    if (objO0 == obj) {
                                        objO0 = new ais((byte) 14);
                                        wceVar.R0(objO0);
                                    }
                                    function21 = (Function1) objO0;
                                } else {
                                    function21 = function6;
                                }
                                rwsVar = vwsVar2.d;
                                if (!list.isEmpty()) {
                                    wceVar.F0(1351337326);
                                    i17 = i15 >> 6;
                                    x05 x05VarA5 = v05.a(al6.d, jy9.o, wceVar, 0);
                                    int iHashCode5 = Long.hashCode(wceVar.T);
                                    q2q q2qVarP5 = wceVar.p();
                                    o7l o7lVarF5 = e78.F(wceVar, o7lVar4);
                                    jk5.j0.getClass();
                                    function22 = ik5.b;
                                    wceVar.J0();
                                    if (wceVar.S) {
                                        wceVar.o(function22);
                                    } else {
                                        wceVar.U0();
                                    }
                                    h7z.f(wceVar, x05VarA5, ik5.g);
                                    h7z.f(wceVar, q2qVarP5, ik5.f);
                                    h7z.b(wceVar, Integer.valueOf(iHashCode5), ik5.j);
                                    h7z.e(wceVar, ik5.k);
                                    h7z.f(wceVar, o7lVarF5, ik5.d);
                                    if (vwsVar2.c) {
                                        wceVar.F0(2052827271);
                                        jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                        i18 = 0;
                                        wceVar.w(false);
                                    } else {
                                        i18 = 0;
                                        wceVar.F0(2052892619);
                                        wceVar.w(false);
                                    }
                                    int i25 = i15 >> 15;
                                    y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i25 & SyslogConstants.LOG_ALERT) | (i25 & 896));
                                    wceVar.F0(620420459);
                                    it = list.iterator();
                                    z2 = i18;
                                    while (true) {
                                        if (it.hasNext()) {
                                            wceVar.w(z2);
                                            if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                                wceVar.F0(2053663340);
                                                wceVar.w(z2);
                                                function23 = function0;
                                            } else {
                                                wceVar.F0(2053663341);
                                                function23 = function0;
                                                x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                                wceVar.w(z2);
                                            }
                                            wceVar.w(true);
                                            wceVar.w(z2);
                                            break;
                                        }
                                        next = it.next();
                                        i19 = i18 + 1;
                                        if (i18 >= 0) {
                                            iz4.p();
                                            throw null;
                                        }
                                        v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                        vwsVar2 = vwsVar;
                                        i18 = i19;
                                        it = it;
                                    }
                                } else {
                                    wceVar.F0(1352363674);
                                    wceVar.w(false);
                                }
                                function15 = function21;
                                function10 = function19;
                                function14 = function20;
                                function13 = function18;
                                function12 = function17;
                                function11 = function16;
                                o7lVar3 = o7lVar4;
                            } else {
                                wceVar.w0();
                                function10 = function4;
                                o7lVar3 = o7lVar2;
                                function11 = function7;
                                function12 = function8;
                                function13 = function9;
                                function14 = function5;
                                function15 = function6;
                            }
                            f6sVarE = wceVar.E();
                            if (f6sVarE != null) {
                                f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                            }
                        }
                        i3 |= 12582912;
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i14 = i14;
                            i15 = i3 | 100663296;
                        } else {
                            if ((i & 100663296) != 0) {
                                if (wceVar.j(function6)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i3 |= i16;
                            }
                            i15 = i3;
                        }
                        b2 = 1;
                        b3 = 0;
                        if ((i15 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i15 & 1, z)) {
                            if (i20 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            obj = qk5.a;
                            if (i4 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == obj) {
                                    objO5 = new ais((byte) 10);
                                    wceVar.R0(objO5);
                                }
                                function16 = (Function1) objO5;
                            } else {
                                function16 = function7;
                            }
                            if (i6 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == obj) {
                                    objO4 = new ais((byte) 11);
                                    wceVar.R0(objO4);
                                }
                                function17 = (Function1) objO4;
                            } else {
                                function17 = function8;
                            }
                            if (i8 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == obj) {
                                    objO3 = new ais((byte) 12);
                                    wceVar.R0(objO3);
                                }
                                function18 = (Function1) objO3;
                            } else {
                                function18 = function9;
                            }
                            if (i10 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == obj) {
                                    objO2 = new lws(b3);
                                    wceVar.R0(objO2);
                                }
                                function19 = (Function0) objO2;
                            } else {
                                function19 = function4;
                            }
                            if (i12 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == obj) {
                                    objO1 = new lws(b2);
                                    wceVar.R0(objO1);
                                }
                                function20 = (Function0) objO1;
                            } else {
                                function20 = function5;
                            }
                            if (i14 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == obj) {
                                    objO0 = new ais((byte) 14);
                                    wceVar.R0(objO0);
                                }
                                function21 = (Function1) objO0;
                            } else {
                                function21 = function6;
                            }
                            rwsVar = vwsVar2.d;
                            if (!list.isEmpty()) {
                                wceVar.F0(1351337326);
                                i17 = i15 >> 6;
                                x05 x05VarA6 = v05.a(al6.d, jy9.o, wceVar, 0);
                                int iHashCode6 = Long.hashCode(wceVar.T);
                                q2q q2qVarP6 = wceVar.p();
                                o7l o7lVarF6 = e78.F(wceVar, o7lVar4);
                                jk5.j0.getClass();
                                function22 = ik5.b;
                                wceVar.J0();
                                if (wceVar.S) {
                                    wceVar.o(function22);
                                } else {
                                    wceVar.U0();
                                }
                                h7z.f(wceVar, x05VarA6, ik5.g);
                                h7z.f(wceVar, q2qVarP6, ik5.f);
                                h7z.b(wceVar, Integer.valueOf(iHashCode6), ik5.j);
                                h7z.e(wceVar, ik5.k);
                                h7z.f(wceVar, o7lVarF6, ik5.d);
                                if (vwsVar2.c) {
                                    wceVar.F0(2052827271);
                                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                    i18 = 0;
                                    wceVar.w(false);
                                } else {
                                    i18 = 0;
                                    wceVar.F0(2052892619);
                                    wceVar.w(false);
                                }
                                int i26 = i15 >> 15;
                                y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i26 & SyslogConstants.LOG_ALERT) | (i26 & 896));
                                wceVar.F0(620420459);
                                it = list.iterator();
                                z2 = i18;
                                while (true) {
                                    if (it.hasNext()) {
                                        wceVar.w(z2);
                                        if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                            wceVar.F0(2053663340);
                                            wceVar.w(z2);
                                            function23 = function0;
                                        } else {
                                            wceVar.F0(2053663341);
                                            function23 = function0;
                                            x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                            wceVar.w(z2);
                                        }
                                        wceVar.w(true);
                                        wceVar.w(z2);
                                        break;
                                    }
                                    next = it.next();
                                    i19 = i18 + 1;
                                    if (i18 >= 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                    vwsVar2 = vwsVar;
                                    i18 = i19;
                                    it = it;
                                }
                            } else {
                                wceVar.F0(1352363674);
                                wceVar.w(false);
                            }
                            function15 = function21;
                            function10 = function19;
                            function14 = function20;
                            function13 = function18;
                            function12 = function17;
                            function11 = function16;
                            o7lVar3 = o7lVar4;
                        } else {
                            wceVar.w0();
                            function10 = function4;
                            o7lVar3 = o7lVar2;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function5;
                            function15 = function6;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                        }
                    }
                    i3 |= 1572864;
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        if ((i & 12582912) == 0) {
                            if (wceVar.j(function5)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i14 = i14;
                            i15 = i3 | 100663296;
                        } else {
                            if ((i & 100663296) != 0) {
                                if (wceVar.j(function6)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i3 |= i16;
                            }
                            i15 = i3;
                        }
                        b2 = 1;
                        b3 = 0;
                        if ((i15 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i15 & 1, z)) {
                            if (i20 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            obj = qk5.a;
                            if (i4 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == obj) {
                                    objO5 = new ais((byte) 10);
                                    wceVar.R0(objO5);
                                }
                                function16 = (Function1) objO5;
                            } else {
                                function16 = function7;
                            }
                            if (i6 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == obj) {
                                    objO4 = new ais((byte) 11);
                                    wceVar.R0(objO4);
                                }
                                function17 = (Function1) objO4;
                            } else {
                                function17 = function8;
                            }
                            if (i8 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == obj) {
                                    objO3 = new ais((byte) 12);
                                    wceVar.R0(objO3);
                                }
                                function18 = (Function1) objO3;
                            } else {
                                function18 = function9;
                            }
                            if (i10 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == obj) {
                                    objO2 = new lws(b3);
                                    wceVar.R0(objO2);
                                }
                                function19 = (Function0) objO2;
                            } else {
                                function19 = function4;
                            }
                            if (i12 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == obj) {
                                    objO1 = new lws(b2);
                                    wceVar.R0(objO1);
                                }
                                function20 = (Function0) objO1;
                            } else {
                                function20 = function5;
                            }
                            if (i14 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == obj) {
                                    objO0 = new ais((byte) 14);
                                    wceVar.R0(objO0);
                                }
                                function21 = (Function1) objO0;
                            } else {
                                function21 = function6;
                            }
                            rwsVar = vwsVar2.d;
                            if (!list.isEmpty()) {
                                wceVar.F0(1351337326);
                                i17 = i15 >> 6;
                                x05 x05VarA7 = v05.a(al6.d, jy9.o, wceVar, 0);
                                int iHashCode7 = Long.hashCode(wceVar.T);
                                q2q q2qVarP7 = wceVar.p();
                                o7l o7lVarF7 = e78.F(wceVar, o7lVar4);
                                jk5.j0.getClass();
                                function22 = ik5.b;
                                wceVar.J0();
                                if (wceVar.S) {
                                    wceVar.o(function22);
                                } else {
                                    wceVar.U0();
                                }
                                h7z.f(wceVar, x05VarA7, ik5.g);
                                h7z.f(wceVar, q2qVarP7, ik5.f);
                                h7z.b(wceVar, Integer.valueOf(iHashCode7), ik5.j);
                                h7z.e(wceVar, ik5.k);
                                h7z.f(wceVar, o7lVarF7, ik5.d);
                                if (vwsVar2.c) {
                                    wceVar.F0(2052827271);
                                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                    i18 = 0;
                                    wceVar.w(false);
                                } else {
                                    i18 = 0;
                                    wceVar.F0(2052892619);
                                    wceVar.w(false);
                                }
                                int i27 = i15 >> 15;
                                y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i27 & SyslogConstants.LOG_ALERT) | (i27 & 896));
                                wceVar.F0(620420459);
                                it = list.iterator();
                                z2 = i18;
                                while (true) {
                                    if (it.hasNext()) {
                                        wceVar.w(z2);
                                        if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                            wceVar.F0(2053663340);
                                            wceVar.w(z2);
                                            function23 = function0;
                                        } else {
                                            wceVar.F0(2053663341);
                                            function23 = function0;
                                            x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                            wceVar.w(z2);
                                        }
                                        wceVar.w(true);
                                        wceVar.w(z2);
                                        break;
                                    }
                                    next = it.next();
                                    i19 = i18 + 1;
                                    if (i18 >= 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                    vwsVar2 = vwsVar;
                                    i18 = i19;
                                    it = it;
                                }
                            } else {
                                wceVar.F0(1352363674);
                                wceVar.w(false);
                            }
                            function15 = function21;
                            function10 = function19;
                            function14 = function20;
                            function13 = function18;
                            function12 = function17;
                            function11 = function16;
                            o7lVar3 = o7lVar4;
                        } else {
                            wceVar.w0();
                            function10 = function4;
                            o7lVar3 = o7lVar2;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function5;
                            function15 = function6;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                        }
                    }
                    i3 |= 12582912;
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA8 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode8 = Long.hashCode(wceVar.T);
                            q2q q2qVarP8 = wceVar.p();
                            o7l o7lVarF8 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA8, ik5.g);
                            h7z.f(wceVar, q2qVarP8, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode8), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF8, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i28 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i28 & SyslogConstants.LOG_ALERT) | (i28 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 24576;
                function8 = function2;
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        function9 = function3;
                        if (wceVar.j(function9)) {
                            i9 = 131072;
                        } else {
                            i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        if ((i & 1572864) == 0) {
                            if (wceVar.j(function4)) {
                                i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i11 = 524288;
                            }
                            i3 |= i11;
                        }
                        i12 = i2 & 128;
                        if (i12 != 0) {
                            if ((i & 12582912) == 0) {
                                if (wceVar.j(function5)) {
                                    i13 = 8388608;
                                } else {
                                    i13 = 4194304;
                                }
                                i3 |= i13;
                            }
                            i14 = i2 & 256;
                            if (i14 != 0) {
                                i14 = i14;
                                i15 = i3 | 100663296;
                            } else {
                                if ((i & 100663296) != 0) {
                                    if (wceVar.j(function6)) {
                                        i16 = 67108864;
                                    } else {
                                        i16 = 33554432;
                                    }
                                    i3 |= i16;
                                }
                                i15 = i3;
                            }
                            b2 = 1;
                            b3 = 0;
                            if ((i15 & 38347923) != 38347922) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (wceVar.t0(i15 & 1, z)) {
                                if (i20 != 0) {
                                    o7lVar4 = l7l.b;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                obj = qk5.a;
                                if (i4 != 0) {
                                    objO5 = wceVar.o0();
                                    if (objO5 == obj) {
                                        objO5 = new ais((byte) 10);
                                        wceVar.R0(objO5);
                                    }
                                    function16 = (Function1) objO5;
                                } else {
                                    function16 = function7;
                                }
                                if (i6 != 0) {
                                    objO4 = wceVar.o0();
                                    if (objO4 == obj) {
                                        objO4 = new ais((byte) 11);
                                        wceVar.R0(objO4);
                                    }
                                    function17 = (Function1) objO4;
                                } else {
                                    function17 = function8;
                                }
                                if (i8 != 0) {
                                    objO3 = wceVar.o0();
                                    if (objO3 == obj) {
                                        objO3 = new ais((byte) 12);
                                        wceVar.R0(objO3);
                                    }
                                    function18 = (Function1) objO3;
                                } else {
                                    function18 = function9;
                                }
                                if (i10 != 0) {
                                    objO2 = wceVar.o0();
                                    if (objO2 == obj) {
                                        objO2 = new lws(b3);
                                        wceVar.R0(objO2);
                                    }
                                    function19 = (Function0) objO2;
                                } else {
                                    function19 = function4;
                                }
                                if (i12 != 0) {
                                    objO1 = wceVar.o0();
                                    if (objO1 == obj) {
                                        objO1 = new lws(b2);
                                        wceVar.R0(objO1);
                                    }
                                    function20 = (Function0) objO1;
                                } else {
                                    function20 = function5;
                                }
                                if (i14 != 0) {
                                    objO0 = wceVar.o0();
                                    if (objO0 == obj) {
                                        objO0 = new ais((byte) 14);
                                        wceVar.R0(objO0);
                                    }
                                    function21 = (Function1) objO0;
                                } else {
                                    function21 = function6;
                                }
                                rwsVar = vwsVar2.d;
                                if (!list.isEmpty()) {
                                    wceVar.F0(1351337326);
                                    i17 = i15 >> 6;
                                    x05 x05VarA9 = v05.a(al6.d, jy9.o, wceVar, 0);
                                    int iHashCode9 = Long.hashCode(wceVar.T);
                                    q2q q2qVarP9 = wceVar.p();
                                    o7l o7lVarF9 = e78.F(wceVar, o7lVar4);
                                    jk5.j0.getClass();
                                    function22 = ik5.b;
                                    wceVar.J0();
                                    if (wceVar.S) {
                                        wceVar.o(function22);
                                    } else {
                                        wceVar.U0();
                                    }
                                    h7z.f(wceVar, x05VarA9, ik5.g);
                                    h7z.f(wceVar, q2qVarP9, ik5.f);
                                    h7z.b(wceVar, Integer.valueOf(iHashCode9), ik5.j);
                                    h7z.e(wceVar, ik5.k);
                                    h7z.f(wceVar, o7lVarF9, ik5.d);
                                    if (vwsVar2.c) {
                                        wceVar.F0(2052827271);
                                        jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                        i18 = 0;
                                        wceVar.w(false);
                                    } else {
                                        i18 = 0;
                                        wceVar.F0(2052892619);
                                        wceVar.w(false);
                                    }
                                    int i29 = i15 >> 15;
                                    y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i29 & SyslogConstants.LOG_ALERT) | (i29 & 896));
                                    wceVar.F0(620420459);
                                    it = list.iterator();
                                    z2 = i18;
                                    while (true) {
                                        if (it.hasNext()) {
                                            wceVar.w(z2);
                                            if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                                wceVar.F0(2053663340);
                                                wceVar.w(z2);
                                                function23 = function0;
                                            } else {
                                                wceVar.F0(2053663341);
                                                function23 = function0;
                                                x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                                wceVar.w(z2);
                                            }
                                            wceVar.w(true);
                                            wceVar.w(z2);
                                            break;
                                        }
                                        next = it.next();
                                        i19 = i18 + 1;
                                        if (i18 >= 0) {
                                            iz4.p();
                                            throw null;
                                        }
                                        v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                        vwsVar2 = vwsVar;
                                        i18 = i19;
                                        it = it;
                                    }
                                } else {
                                    wceVar.F0(1352363674);
                                    wceVar.w(false);
                                }
                                function15 = function21;
                                function10 = function19;
                                function14 = function20;
                                function13 = function18;
                                function12 = function17;
                                function11 = function16;
                                o7lVar3 = o7lVar4;
                            } else {
                                wceVar.w0();
                                function10 = function4;
                                o7lVar3 = o7lVar2;
                                function11 = function7;
                                function12 = function8;
                                function13 = function9;
                                function14 = function5;
                                function15 = function6;
                            }
                            f6sVarE = wceVar.E();
                            if (f6sVarE != null) {
                                f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                            }
                        }
                        i3 |= 12582912;
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i14 = i14;
                            i15 = i3 | 100663296;
                        } else {
                            if ((i & 100663296) != 0) {
                                if (wceVar.j(function6)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i3 |= i16;
                            }
                            i15 = i3;
                        }
                        b2 = 1;
                        b3 = 0;
                        if ((i15 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i15 & 1, z)) {
                            if (i20 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            obj = qk5.a;
                            if (i4 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == obj) {
                                    objO5 = new ais((byte) 10);
                                    wceVar.R0(objO5);
                                }
                                function16 = (Function1) objO5;
                            } else {
                                function16 = function7;
                            }
                            if (i6 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == obj) {
                                    objO4 = new ais((byte) 11);
                                    wceVar.R0(objO4);
                                }
                                function17 = (Function1) objO4;
                            } else {
                                function17 = function8;
                            }
                            if (i8 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == obj) {
                                    objO3 = new ais((byte) 12);
                                    wceVar.R0(objO3);
                                }
                                function18 = (Function1) objO3;
                            } else {
                                function18 = function9;
                            }
                            if (i10 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == obj) {
                                    objO2 = new lws(b3);
                                    wceVar.R0(objO2);
                                }
                                function19 = (Function0) objO2;
                            } else {
                                function19 = function4;
                            }
                            if (i12 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == obj) {
                                    objO1 = new lws(b2);
                                    wceVar.R0(objO1);
                                }
                                function20 = (Function0) objO1;
                            } else {
                                function20 = function5;
                            }
                            if (i14 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == obj) {
                                    objO0 = new ais((byte) 14);
                                    wceVar.R0(objO0);
                                }
                                function21 = (Function1) objO0;
                            } else {
                                function21 = function6;
                            }
                            rwsVar = vwsVar2.d;
                            if (!list.isEmpty()) {
                                wceVar.F0(1351337326);
                                i17 = i15 >> 6;
                                x05 x05VarA10 = v05.a(al6.d, jy9.o, wceVar, 0);
                                int iHashCode10 = Long.hashCode(wceVar.T);
                                q2q q2qVarP10 = wceVar.p();
                                o7l o7lVarF10 = e78.F(wceVar, o7lVar4);
                                jk5.j0.getClass();
                                function22 = ik5.b;
                                wceVar.J0();
                                if (wceVar.S) {
                                    wceVar.o(function22);
                                } else {
                                    wceVar.U0();
                                }
                                h7z.f(wceVar, x05VarA10, ik5.g);
                                h7z.f(wceVar, q2qVarP10, ik5.f);
                                h7z.b(wceVar, Integer.valueOf(iHashCode10), ik5.j);
                                h7z.e(wceVar, ik5.k);
                                h7z.f(wceVar, o7lVarF10, ik5.d);
                                if (vwsVar2.c) {
                                    wceVar.F0(2052827271);
                                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                    i18 = 0;
                                    wceVar.w(false);
                                } else {
                                    i18 = 0;
                                    wceVar.F0(2052892619);
                                    wceVar.w(false);
                                }
                                int i210 = i15 >> 15;
                                y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i210 & SyslogConstants.LOG_ALERT) | (i210 & 896));
                                wceVar.F0(620420459);
                                it = list.iterator();
                                z2 = i18;
                                while (true) {
                                    if (it.hasNext()) {
                                        wceVar.w(z2);
                                        if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                            wceVar.F0(2053663340);
                                            wceVar.w(z2);
                                            function23 = function0;
                                        } else {
                                            wceVar.F0(2053663341);
                                            function23 = function0;
                                            x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                            wceVar.w(z2);
                                        }
                                        wceVar.w(true);
                                        wceVar.w(z2);
                                        break;
                                    }
                                    next = it.next();
                                    i19 = i18 + 1;
                                    if (i18 >= 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                    vwsVar2 = vwsVar;
                                    i18 = i19;
                                    it = it;
                                }
                            } else {
                                wceVar.F0(1352363674);
                                wceVar.w(false);
                            }
                            function15 = function21;
                            function10 = function19;
                            function14 = function20;
                            function13 = function18;
                            function12 = function17;
                            function11 = function16;
                            o7lVar3 = o7lVar4;
                        } else {
                            wceVar.w0();
                            function10 = function4;
                            o7lVar3 = o7lVar2;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function5;
                            function15 = function6;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                        }
                    }
                    i3 |= 1572864;
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        if ((i & 12582912) == 0) {
                            if (wceVar.j(function5)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i14 = i14;
                            i15 = i3 | 100663296;
                        } else {
                            if ((i & 100663296) != 0) {
                                if (wceVar.j(function6)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i3 |= i16;
                            }
                            i15 = i3;
                        }
                        b2 = 1;
                        b3 = 0;
                        if ((i15 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i15 & 1, z)) {
                            if (i20 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            obj = qk5.a;
                            if (i4 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == obj) {
                                    objO5 = new ais((byte) 10);
                                    wceVar.R0(objO5);
                                }
                                function16 = (Function1) objO5;
                            } else {
                                function16 = function7;
                            }
                            if (i6 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == obj) {
                                    objO4 = new ais((byte) 11);
                                    wceVar.R0(objO4);
                                }
                                function17 = (Function1) objO4;
                            } else {
                                function17 = function8;
                            }
                            if (i8 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == obj) {
                                    objO3 = new ais((byte) 12);
                                    wceVar.R0(objO3);
                                }
                                function18 = (Function1) objO3;
                            } else {
                                function18 = function9;
                            }
                            if (i10 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == obj) {
                                    objO2 = new lws(b3);
                                    wceVar.R0(objO2);
                                }
                                function19 = (Function0) objO2;
                            } else {
                                function19 = function4;
                            }
                            if (i12 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == obj) {
                                    objO1 = new lws(b2);
                                    wceVar.R0(objO1);
                                }
                                function20 = (Function0) objO1;
                            } else {
                                function20 = function5;
                            }
                            if (i14 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == obj) {
                                    objO0 = new ais((byte) 14);
                                    wceVar.R0(objO0);
                                }
                                function21 = (Function1) objO0;
                            } else {
                                function21 = function6;
                            }
                            rwsVar = vwsVar2.d;
                            if (!list.isEmpty()) {
                                wceVar.F0(1351337326);
                                i17 = i15 >> 6;
                                x05 x05VarA11 = v05.a(al6.d, jy9.o, wceVar, 0);
                                int iHashCode11 = Long.hashCode(wceVar.T);
                                q2q q2qVarP11 = wceVar.p();
                                o7l o7lVarF11 = e78.F(wceVar, o7lVar4);
                                jk5.j0.getClass();
                                function22 = ik5.b;
                                wceVar.J0();
                                if (wceVar.S) {
                                    wceVar.o(function22);
                                } else {
                                    wceVar.U0();
                                }
                                h7z.f(wceVar, x05VarA11, ik5.g);
                                h7z.f(wceVar, q2qVarP11, ik5.f);
                                h7z.b(wceVar, Integer.valueOf(iHashCode11), ik5.j);
                                h7z.e(wceVar, ik5.k);
                                h7z.f(wceVar, o7lVarF11, ik5.d);
                                if (vwsVar2.c) {
                                    wceVar.F0(2052827271);
                                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                    i18 = 0;
                                    wceVar.w(false);
                                } else {
                                    i18 = 0;
                                    wceVar.F0(2052892619);
                                    wceVar.w(false);
                                }
                                int i211 = i15 >> 15;
                                y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i211 & SyslogConstants.LOG_ALERT) | (i211 & 896));
                                wceVar.F0(620420459);
                                it = list.iterator();
                                z2 = i18;
                                while (true) {
                                    if (it.hasNext()) {
                                        wceVar.w(z2);
                                        if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                            wceVar.F0(2053663340);
                                            wceVar.w(z2);
                                            function23 = function0;
                                        } else {
                                            wceVar.F0(2053663341);
                                            function23 = function0;
                                            x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                            wceVar.w(z2);
                                        }
                                        wceVar.w(true);
                                        wceVar.w(z2);
                                        break;
                                    }
                                    next = it.next();
                                    i19 = i18 + 1;
                                    if (i18 >= 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                    vwsVar2 = vwsVar;
                                    i18 = i19;
                                    it = it;
                                }
                            } else {
                                wceVar.F0(1352363674);
                                wceVar.w(false);
                            }
                            function15 = function21;
                            function10 = function19;
                            function14 = function20;
                            function13 = function18;
                            function12 = function17;
                            function11 = function16;
                            o7lVar3 = o7lVar4;
                        } else {
                            wceVar.w0();
                            function10 = function4;
                            o7lVar3 = o7lVar2;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function5;
                            function15 = function6;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                        }
                    }
                    i3 |= 12582912;
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA12 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode12 = Long.hashCode(wceVar.T);
                            q2q q2qVarP12 = wceVar.p();
                            o7l o7lVarF12 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA12, ik5.g);
                            h7z.f(wceVar, q2qVarP12, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode12), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF12, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i212 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i212 & SyslogConstants.LOG_ALERT) | (i212 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 196608;
                function9 = function3;
                i10 = i2 & 64;
                if (i10 != 0) {
                    if ((i & 1572864) == 0) {
                        if (wceVar.j(function4)) {
                            i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        if ((i & 12582912) == 0) {
                            if (wceVar.j(function5)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i14 = i14;
                            i15 = i3 | 100663296;
                        } else {
                            if ((i & 100663296) != 0) {
                                if (wceVar.j(function6)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i3 |= i16;
                            }
                            i15 = i3;
                        }
                        b2 = 1;
                        b3 = 0;
                        if ((i15 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i15 & 1, z)) {
                            if (i20 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            obj = qk5.a;
                            if (i4 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == obj) {
                                    objO5 = new ais((byte) 10);
                                    wceVar.R0(objO5);
                                }
                                function16 = (Function1) objO5;
                            } else {
                                function16 = function7;
                            }
                            if (i6 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == obj) {
                                    objO4 = new ais((byte) 11);
                                    wceVar.R0(objO4);
                                }
                                function17 = (Function1) objO4;
                            } else {
                                function17 = function8;
                            }
                            if (i8 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == obj) {
                                    objO3 = new ais((byte) 12);
                                    wceVar.R0(objO3);
                                }
                                function18 = (Function1) objO3;
                            } else {
                                function18 = function9;
                            }
                            if (i10 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == obj) {
                                    objO2 = new lws(b3);
                                    wceVar.R0(objO2);
                                }
                                function19 = (Function0) objO2;
                            } else {
                                function19 = function4;
                            }
                            if (i12 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == obj) {
                                    objO1 = new lws(b2);
                                    wceVar.R0(objO1);
                                }
                                function20 = (Function0) objO1;
                            } else {
                                function20 = function5;
                            }
                            if (i14 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == obj) {
                                    objO0 = new ais((byte) 14);
                                    wceVar.R0(objO0);
                                }
                                function21 = (Function1) objO0;
                            } else {
                                function21 = function6;
                            }
                            rwsVar = vwsVar2.d;
                            if (!list.isEmpty()) {
                                wceVar.F0(1351337326);
                                i17 = i15 >> 6;
                                x05 x05VarA13 = v05.a(al6.d, jy9.o, wceVar, 0);
                                int iHashCode13 = Long.hashCode(wceVar.T);
                                q2q q2qVarP13 = wceVar.p();
                                o7l o7lVarF13 = e78.F(wceVar, o7lVar4);
                                jk5.j0.getClass();
                                function22 = ik5.b;
                                wceVar.J0();
                                if (wceVar.S) {
                                    wceVar.o(function22);
                                } else {
                                    wceVar.U0();
                                }
                                h7z.f(wceVar, x05VarA13, ik5.g);
                                h7z.f(wceVar, q2qVarP13, ik5.f);
                                h7z.b(wceVar, Integer.valueOf(iHashCode13), ik5.j);
                                h7z.e(wceVar, ik5.k);
                                h7z.f(wceVar, o7lVarF13, ik5.d);
                                if (vwsVar2.c) {
                                    wceVar.F0(2052827271);
                                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                    i18 = 0;
                                    wceVar.w(false);
                                } else {
                                    i18 = 0;
                                    wceVar.F0(2052892619);
                                    wceVar.w(false);
                                }
                                int i213 = i15 >> 15;
                                y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i213 & SyslogConstants.LOG_ALERT) | (i213 & 896));
                                wceVar.F0(620420459);
                                it = list.iterator();
                                z2 = i18;
                                while (true) {
                                    if (it.hasNext()) {
                                        wceVar.w(z2);
                                        if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                            wceVar.F0(2053663340);
                                            wceVar.w(z2);
                                            function23 = function0;
                                        } else {
                                            wceVar.F0(2053663341);
                                            function23 = function0;
                                            x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                            wceVar.w(z2);
                                        }
                                        wceVar.w(true);
                                        wceVar.w(z2);
                                        break;
                                    }
                                    next = it.next();
                                    i19 = i18 + 1;
                                    if (i18 >= 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                    vwsVar2 = vwsVar;
                                    i18 = i19;
                                    it = it;
                                }
                            } else {
                                wceVar.F0(1352363674);
                                wceVar.w(false);
                            }
                            function15 = function21;
                            function10 = function19;
                            function14 = function20;
                            function13 = function18;
                            function12 = function17;
                            function11 = function16;
                            o7lVar3 = o7lVar4;
                        } else {
                            wceVar.w0();
                            function10 = function4;
                            o7lVar3 = o7lVar2;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function5;
                            function15 = function6;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                        }
                    }
                    i3 |= 12582912;
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA14 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode14 = Long.hashCode(wceVar.T);
                            q2q q2qVarP14 = wceVar.p();
                            o7l o7lVarF14 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA14, ik5.g);
                            h7z.f(wceVar, q2qVarP14, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode14), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF14, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i214 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i214 & SyslogConstants.LOG_ALERT) | (i214 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 1572864;
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (wceVar.j(function5)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA15 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode15 = Long.hashCode(wceVar.T);
                            q2q q2qVarP15 = wceVar.p();
                            o7l o7lVarF15 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA15, ik5.g);
                            h7z.f(wceVar, q2qVarP15, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode15), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF15, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i215 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i215 & SyslogConstants.LOG_ALERT) | (i215 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 12582912;
                i14 = i2 & 256;
                if (i14 != 0) {
                    i14 = i14;
                    i15 = i3 | 100663296;
                } else {
                    if ((i & 100663296) != 0) {
                        if (wceVar.j(function6)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i3 |= i16;
                    }
                    i15 = i3;
                }
                b2 = 1;
                b3 = 0;
                if ((i15 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i15 & 1, z)) {
                    if (i20 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    obj = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == obj) {
                            objO5 = new ais((byte) 10);
                            wceVar.R0(objO5);
                        }
                        function16 = (Function1) objO5;
                    } else {
                        function16 = function7;
                    }
                    if (i6 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == obj) {
                            objO4 = new ais((byte) 11);
                            wceVar.R0(objO4);
                        }
                        function17 = (Function1) objO4;
                    } else {
                        function17 = function8;
                    }
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == obj) {
                            objO3 = new ais((byte) 12);
                            wceVar.R0(objO3);
                        }
                        function18 = (Function1) objO3;
                    } else {
                        function18 = function9;
                    }
                    if (i10 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == obj) {
                            objO2 = new lws(b3);
                            wceVar.R0(objO2);
                        }
                        function19 = (Function0) objO2;
                    } else {
                        function19 = function4;
                    }
                    if (i12 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == obj) {
                            objO1 = new lws(b2);
                            wceVar.R0(objO1);
                        }
                        function20 = (Function0) objO1;
                    } else {
                        function20 = function5;
                    }
                    if (i14 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == obj) {
                            objO0 = new ais((byte) 14);
                            wceVar.R0(objO0);
                        }
                        function21 = (Function1) objO0;
                    } else {
                        function21 = function6;
                    }
                    rwsVar = vwsVar2.d;
                    if (!list.isEmpty()) {
                        wceVar.F0(1351337326);
                        i17 = i15 >> 6;
                        x05 x05VarA16 = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode16 = Long.hashCode(wceVar.T);
                        q2q q2qVarP16 = wceVar.p();
                        o7l o7lVarF16 = e78.F(wceVar, o7lVar4);
                        jk5.j0.getClass();
                        function22 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(function22);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, x05VarA16, ik5.g);
                        h7z.f(wceVar, q2qVarP16, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode16), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF16, ik5.d);
                        if (vwsVar2.c) {
                            wceVar.F0(2052827271);
                            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                            i18 = 0;
                            wceVar.w(false);
                        } else {
                            i18 = 0;
                            wceVar.F0(2052892619);
                            wceVar.w(false);
                        }
                        int i216 = i15 >> 15;
                        y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i216 & SyslogConstants.LOG_ALERT) | (i216 & 896));
                        wceVar.F0(620420459);
                        it = list.iterator();
                        z2 = i18;
                        while (true) {
                            if (it.hasNext()) {
                                wceVar.w(z2);
                                if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                    wceVar.F0(2053663340);
                                    wceVar.w(z2);
                                    function23 = function0;
                                } else {
                                    wceVar.F0(2053663341);
                                    function23 = function0;
                                    x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                    wceVar.w(z2);
                                }
                                wceVar.w(true);
                                wceVar.w(z2);
                                break;
                            }
                            next = it.next();
                            i19 = i18 + 1;
                            if (i18 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                            vwsVar2 = vwsVar;
                            i18 = i19;
                            it = it;
                        }
                    } else {
                        wceVar.F0(1352363674);
                        wceVar.w(false);
                    }
                    function15 = function21;
                    function10 = function19;
                    function14 = function20;
                    function13 = function18;
                    function12 = function17;
                    function11 = function16;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    function10 = function4;
                    o7lVar3 = o7lVar2;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function5;
                    function15 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                }
            }
            i3 |= 3072;
            function7 = function1;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function8 = function2;
                    if (wceVar.j(function8)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        function9 = function3;
                        if (wceVar.j(function9)) {
                            i9 = 131072;
                        } else {
                            i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        if ((i & 1572864) == 0) {
                            if (wceVar.j(function4)) {
                                i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i11 = 524288;
                            }
                            i3 |= i11;
                        }
                        i12 = i2 & 128;
                        if (i12 != 0) {
                            if ((i & 12582912) == 0) {
                                if (wceVar.j(function5)) {
                                    i13 = 8388608;
                                } else {
                                    i13 = 4194304;
                                }
                                i3 |= i13;
                            }
                            i14 = i2 & 256;
                            if (i14 != 0) {
                                i14 = i14;
                                i15 = i3 | 100663296;
                            } else {
                                if ((i & 100663296) != 0) {
                                    if (wceVar.j(function6)) {
                                        i16 = 67108864;
                                    } else {
                                        i16 = 33554432;
                                    }
                                    i3 |= i16;
                                }
                                i15 = i3;
                            }
                            b2 = 1;
                            b3 = 0;
                            if ((i15 & 38347923) != 38347922) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (wceVar.t0(i15 & 1, z)) {
                                if (i20 != 0) {
                                    o7lVar4 = l7l.b;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                obj = qk5.a;
                                if (i4 != 0) {
                                    objO5 = wceVar.o0();
                                    if (objO5 == obj) {
                                        objO5 = new ais((byte) 10);
                                        wceVar.R0(objO5);
                                    }
                                    function16 = (Function1) objO5;
                                } else {
                                    function16 = function7;
                                }
                                if (i6 != 0) {
                                    objO4 = wceVar.o0();
                                    if (objO4 == obj) {
                                        objO4 = new ais((byte) 11);
                                        wceVar.R0(objO4);
                                    }
                                    function17 = (Function1) objO4;
                                } else {
                                    function17 = function8;
                                }
                                if (i8 != 0) {
                                    objO3 = wceVar.o0();
                                    if (objO3 == obj) {
                                        objO3 = new ais((byte) 12);
                                        wceVar.R0(objO3);
                                    }
                                    function18 = (Function1) objO3;
                                } else {
                                    function18 = function9;
                                }
                                if (i10 != 0) {
                                    objO2 = wceVar.o0();
                                    if (objO2 == obj) {
                                        objO2 = new lws(b3);
                                        wceVar.R0(objO2);
                                    }
                                    function19 = (Function0) objO2;
                                } else {
                                    function19 = function4;
                                }
                                if (i12 != 0) {
                                    objO1 = wceVar.o0();
                                    if (objO1 == obj) {
                                        objO1 = new lws(b2);
                                        wceVar.R0(objO1);
                                    }
                                    function20 = (Function0) objO1;
                                } else {
                                    function20 = function5;
                                }
                                if (i14 != 0) {
                                    objO0 = wceVar.o0();
                                    if (objO0 == obj) {
                                        objO0 = new ais((byte) 14);
                                        wceVar.R0(objO0);
                                    }
                                    function21 = (Function1) objO0;
                                } else {
                                    function21 = function6;
                                }
                                rwsVar = vwsVar2.d;
                                if (!list.isEmpty()) {
                                    wceVar.F0(1351337326);
                                    i17 = i15 >> 6;
                                    x05 x05VarA17 = v05.a(al6.d, jy9.o, wceVar, 0);
                                    int iHashCode17 = Long.hashCode(wceVar.T);
                                    q2q q2qVarP17 = wceVar.p();
                                    o7l o7lVarF17 = e78.F(wceVar, o7lVar4);
                                    jk5.j0.getClass();
                                    function22 = ik5.b;
                                    wceVar.J0();
                                    if (wceVar.S) {
                                        wceVar.o(function22);
                                    } else {
                                        wceVar.U0();
                                    }
                                    h7z.f(wceVar, x05VarA17, ik5.g);
                                    h7z.f(wceVar, q2qVarP17, ik5.f);
                                    h7z.b(wceVar, Integer.valueOf(iHashCode17), ik5.j);
                                    h7z.e(wceVar, ik5.k);
                                    h7z.f(wceVar, o7lVarF17, ik5.d);
                                    if (vwsVar2.c) {
                                        wceVar.F0(2052827271);
                                        jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                        i18 = 0;
                                        wceVar.w(false);
                                    } else {
                                        i18 = 0;
                                        wceVar.F0(2052892619);
                                        wceVar.w(false);
                                    }
                                    int i217 = i15 >> 15;
                                    y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i217 & SyslogConstants.LOG_ALERT) | (i217 & 896));
                                    wceVar.F0(620420459);
                                    it = list.iterator();
                                    z2 = i18;
                                    while (true) {
                                        if (it.hasNext()) {
                                            wceVar.w(z2);
                                            if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                                wceVar.F0(2053663340);
                                                wceVar.w(z2);
                                                function23 = function0;
                                            } else {
                                                wceVar.F0(2053663341);
                                                function23 = function0;
                                                x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                                wceVar.w(z2);
                                            }
                                            wceVar.w(true);
                                            wceVar.w(z2);
                                            break;
                                        }
                                        next = it.next();
                                        i19 = i18 + 1;
                                        if (i18 >= 0) {
                                            iz4.p();
                                            throw null;
                                        }
                                        v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                        vwsVar2 = vwsVar;
                                        i18 = i19;
                                        it = it;
                                    }
                                } else {
                                    wceVar.F0(1352363674);
                                    wceVar.w(false);
                                }
                                function15 = function21;
                                function10 = function19;
                                function14 = function20;
                                function13 = function18;
                                function12 = function17;
                                function11 = function16;
                                o7lVar3 = o7lVar4;
                            } else {
                                wceVar.w0();
                                function10 = function4;
                                o7lVar3 = o7lVar2;
                                function11 = function7;
                                function12 = function8;
                                function13 = function9;
                                function14 = function5;
                                function15 = function6;
                            }
                            f6sVarE = wceVar.E();
                            if (f6sVarE != null) {
                                f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                            }
                        }
                        i3 |= 12582912;
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i14 = i14;
                            i15 = i3 | 100663296;
                        } else {
                            if ((i & 100663296) != 0) {
                                if (wceVar.j(function6)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i3 |= i16;
                            }
                            i15 = i3;
                        }
                        b2 = 1;
                        b3 = 0;
                        if ((i15 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i15 & 1, z)) {
                            if (i20 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            obj = qk5.a;
                            if (i4 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == obj) {
                                    objO5 = new ais((byte) 10);
                                    wceVar.R0(objO5);
                                }
                                function16 = (Function1) objO5;
                            } else {
                                function16 = function7;
                            }
                            if (i6 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == obj) {
                                    objO4 = new ais((byte) 11);
                                    wceVar.R0(objO4);
                                }
                                function17 = (Function1) objO4;
                            } else {
                                function17 = function8;
                            }
                            if (i8 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == obj) {
                                    objO3 = new ais((byte) 12);
                                    wceVar.R0(objO3);
                                }
                                function18 = (Function1) objO3;
                            } else {
                                function18 = function9;
                            }
                            if (i10 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == obj) {
                                    objO2 = new lws(b3);
                                    wceVar.R0(objO2);
                                }
                                function19 = (Function0) objO2;
                            } else {
                                function19 = function4;
                            }
                            if (i12 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == obj) {
                                    objO1 = new lws(b2);
                                    wceVar.R0(objO1);
                                }
                                function20 = (Function0) objO1;
                            } else {
                                function20 = function5;
                            }
                            if (i14 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == obj) {
                                    objO0 = new ais((byte) 14);
                                    wceVar.R0(objO0);
                                }
                                function21 = (Function1) objO0;
                            } else {
                                function21 = function6;
                            }
                            rwsVar = vwsVar2.d;
                            if (!list.isEmpty()) {
                                wceVar.F0(1351337326);
                                i17 = i15 >> 6;
                                x05 x05VarA18 = v05.a(al6.d, jy9.o, wceVar, 0);
                                int iHashCode18 = Long.hashCode(wceVar.T);
                                q2q q2qVarP18 = wceVar.p();
                                o7l o7lVarF18 = e78.F(wceVar, o7lVar4);
                                jk5.j0.getClass();
                                function22 = ik5.b;
                                wceVar.J0();
                                if (wceVar.S) {
                                    wceVar.o(function22);
                                } else {
                                    wceVar.U0();
                                }
                                h7z.f(wceVar, x05VarA18, ik5.g);
                                h7z.f(wceVar, q2qVarP18, ik5.f);
                                h7z.b(wceVar, Integer.valueOf(iHashCode18), ik5.j);
                                h7z.e(wceVar, ik5.k);
                                h7z.f(wceVar, o7lVarF18, ik5.d);
                                if (vwsVar2.c) {
                                    wceVar.F0(2052827271);
                                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                    i18 = 0;
                                    wceVar.w(false);
                                } else {
                                    i18 = 0;
                                    wceVar.F0(2052892619);
                                    wceVar.w(false);
                                }
                                int i218 = i15 >> 15;
                                y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i218 & SyslogConstants.LOG_ALERT) | (i218 & 896));
                                wceVar.F0(620420459);
                                it = list.iterator();
                                z2 = i18;
                                while (true) {
                                    if (it.hasNext()) {
                                        wceVar.w(z2);
                                        if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                            wceVar.F0(2053663340);
                                            wceVar.w(z2);
                                            function23 = function0;
                                        } else {
                                            wceVar.F0(2053663341);
                                            function23 = function0;
                                            x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                            wceVar.w(z2);
                                        }
                                        wceVar.w(true);
                                        wceVar.w(z2);
                                        break;
                                    }
                                    next = it.next();
                                    i19 = i18 + 1;
                                    if (i18 >= 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                    vwsVar2 = vwsVar;
                                    i18 = i19;
                                    it = it;
                                }
                            } else {
                                wceVar.F0(1352363674);
                                wceVar.w(false);
                            }
                            function15 = function21;
                            function10 = function19;
                            function14 = function20;
                            function13 = function18;
                            function12 = function17;
                            function11 = function16;
                            o7lVar3 = o7lVar4;
                        } else {
                            wceVar.w0();
                            function10 = function4;
                            o7lVar3 = o7lVar2;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function5;
                            function15 = function6;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                        }
                    }
                    i3 |= 1572864;
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        if ((i & 12582912) == 0) {
                            if (wceVar.j(function5)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i14 = i14;
                            i15 = i3 | 100663296;
                        } else {
                            if ((i & 100663296) != 0) {
                                if (wceVar.j(function6)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i3 |= i16;
                            }
                            i15 = i3;
                        }
                        b2 = 1;
                        b3 = 0;
                        if ((i15 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i15 & 1, z)) {
                            if (i20 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            obj = qk5.a;
                            if (i4 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == obj) {
                                    objO5 = new ais((byte) 10);
                                    wceVar.R0(objO5);
                                }
                                function16 = (Function1) objO5;
                            } else {
                                function16 = function7;
                            }
                            if (i6 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == obj) {
                                    objO4 = new ais((byte) 11);
                                    wceVar.R0(objO4);
                                }
                                function17 = (Function1) objO4;
                            } else {
                                function17 = function8;
                            }
                            if (i8 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == obj) {
                                    objO3 = new ais((byte) 12);
                                    wceVar.R0(objO3);
                                }
                                function18 = (Function1) objO3;
                            } else {
                                function18 = function9;
                            }
                            if (i10 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == obj) {
                                    objO2 = new lws(b3);
                                    wceVar.R0(objO2);
                                }
                                function19 = (Function0) objO2;
                            } else {
                                function19 = function4;
                            }
                            if (i12 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == obj) {
                                    objO1 = new lws(b2);
                                    wceVar.R0(objO1);
                                }
                                function20 = (Function0) objO1;
                            } else {
                                function20 = function5;
                            }
                            if (i14 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == obj) {
                                    objO0 = new ais((byte) 14);
                                    wceVar.R0(objO0);
                                }
                                function21 = (Function1) objO0;
                            } else {
                                function21 = function6;
                            }
                            rwsVar = vwsVar2.d;
                            if (!list.isEmpty()) {
                                wceVar.F0(1351337326);
                                i17 = i15 >> 6;
                                x05 x05VarA19 = v05.a(al6.d, jy9.o, wceVar, 0);
                                int iHashCode19 = Long.hashCode(wceVar.T);
                                q2q q2qVarP19 = wceVar.p();
                                o7l o7lVarF19 = e78.F(wceVar, o7lVar4);
                                jk5.j0.getClass();
                                function22 = ik5.b;
                                wceVar.J0();
                                if (wceVar.S) {
                                    wceVar.o(function22);
                                } else {
                                    wceVar.U0();
                                }
                                h7z.f(wceVar, x05VarA19, ik5.g);
                                h7z.f(wceVar, q2qVarP19, ik5.f);
                                h7z.b(wceVar, Integer.valueOf(iHashCode19), ik5.j);
                                h7z.e(wceVar, ik5.k);
                                h7z.f(wceVar, o7lVarF19, ik5.d);
                                if (vwsVar2.c) {
                                    wceVar.F0(2052827271);
                                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                    i18 = 0;
                                    wceVar.w(false);
                                } else {
                                    i18 = 0;
                                    wceVar.F0(2052892619);
                                    wceVar.w(false);
                                }
                                int i219 = i15 >> 15;
                                y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i219 & SyslogConstants.LOG_ALERT) | (i219 & 896));
                                wceVar.F0(620420459);
                                it = list.iterator();
                                z2 = i18;
                                while (true) {
                                    if (it.hasNext()) {
                                        wceVar.w(z2);
                                        if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                            wceVar.F0(2053663340);
                                            wceVar.w(z2);
                                            function23 = function0;
                                        } else {
                                            wceVar.F0(2053663341);
                                            function23 = function0;
                                            x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                            wceVar.w(z2);
                                        }
                                        wceVar.w(true);
                                        wceVar.w(z2);
                                        break;
                                    }
                                    next = it.next();
                                    i19 = i18 + 1;
                                    if (i18 >= 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                    vwsVar2 = vwsVar;
                                    i18 = i19;
                                    it = it;
                                }
                            } else {
                                wceVar.F0(1352363674);
                                wceVar.w(false);
                            }
                            function15 = function21;
                            function10 = function19;
                            function14 = function20;
                            function13 = function18;
                            function12 = function17;
                            function11 = function16;
                            o7lVar3 = o7lVar4;
                        } else {
                            wceVar.w0();
                            function10 = function4;
                            o7lVar3 = o7lVar2;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function5;
                            function15 = function6;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                        }
                    }
                    i3 |= 12582912;
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA110 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode110 = Long.hashCode(wceVar.T);
                            q2q q2qVarP110 = wceVar.p();
                            o7l o7lVarF110 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA110, ik5.g);
                            h7z.f(wceVar, q2qVarP110, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode110), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF110, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i2110 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2110 & SyslogConstants.LOG_ALERT) | (i2110 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 196608;
                function9 = function3;
                i10 = i2 & 64;
                if (i10 != 0) {
                    if ((i & 1572864) == 0) {
                        if (wceVar.j(function4)) {
                            i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        if ((i & 12582912) == 0) {
                            if (wceVar.j(function5)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i14 = i14;
                            i15 = i3 | 100663296;
                        } else {
                            if ((i & 100663296) != 0) {
                                if (wceVar.j(function6)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i3 |= i16;
                            }
                            i15 = i3;
                        }
                        b2 = 1;
                        b3 = 0;
                        if ((i15 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i15 & 1, z)) {
                            if (i20 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            obj = qk5.a;
                            if (i4 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == obj) {
                                    objO5 = new ais((byte) 10);
                                    wceVar.R0(objO5);
                                }
                                function16 = (Function1) objO5;
                            } else {
                                function16 = function7;
                            }
                            if (i6 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == obj) {
                                    objO4 = new ais((byte) 11);
                                    wceVar.R0(objO4);
                                }
                                function17 = (Function1) objO4;
                            } else {
                                function17 = function8;
                            }
                            if (i8 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == obj) {
                                    objO3 = new ais((byte) 12);
                                    wceVar.R0(objO3);
                                }
                                function18 = (Function1) objO3;
                            } else {
                                function18 = function9;
                            }
                            if (i10 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == obj) {
                                    objO2 = new lws(b3);
                                    wceVar.R0(objO2);
                                }
                                function19 = (Function0) objO2;
                            } else {
                                function19 = function4;
                            }
                            if (i12 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == obj) {
                                    objO1 = new lws(b2);
                                    wceVar.R0(objO1);
                                }
                                function20 = (Function0) objO1;
                            } else {
                                function20 = function5;
                            }
                            if (i14 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == obj) {
                                    objO0 = new ais((byte) 14);
                                    wceVar.R0(objO0);
                                }
                                function21 = (Function1) objO0;
                            } else {
                                function21 = function6;
                            }
                            rwsVar = vwsVar2.d;
                            if (!list.isEmpty()) {
                                wceVar.F0(1351337326);
                                i17 = i15 >> 6;
                                x05 x05VarA111 = v05.a(al6.d, jy9.o, wceVar, 0);
                                int iHashCode111 = Long.hashCode(wceVar.T);
                                q2q q2qVarP111 = wceVar.p();
                                o7l o7lVarF111 = e78.F(wceVar, o7lVar4);
                                jk5.j0.getClass();
                                function22 = ik5.b;
                                wceVar.J0();
                                if (wceVar.S) {
                                    wceVar.o(function22);
                                } else {
                                    wceVar.U0();
                                }
                                h7z.f(wceVar, x05VarA111, ik5.g);
                                h7z.f(wceVar, q2qVarP111, ik5.f);
                                h7z.b(wceVar, Integer.valueOf(iHashCode111), ik5.j);
                                h7z.e(wceVar, ik5.k);
                                h7z.f(wceVar, o7lVarF111, ik5.d);
                                if (vwsVar2.c) {
                                    wceVar.F0(2052827271);
                                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                    i18 = 0;
                                    wceVar.w(false);
                                } else {
                                    i18 = 0;
                                    wceVar.F0(2052892619);
                                    wceVar.w(false);
                                }
                                int i2111 = i15 >> 15;
                                y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2111 & SyslogConstants.LOG_ALERT) | (i2111 & 896));
                                wceVar.F0(620420459);
                                it = list.iterator();
                                z2 = i18;
                                while (true) {
                                    if (it.hasNext()) {
                                        wceVar.w(z2);
                                        if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                            wceVar.F0(2053663340);
                                            wceVar.w(z2);
                                            function23 = function0;
                                        } else {
                                            wceVar.F0(2053663341);
                                            function23 = function0;
                                            x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                            wceVar.w(z2);
                                        }
                                        wceVar.w(true);
                                        wceVar.w(z2);
                                        break;
                                    }
                                    next = it.next();
                                    i19 = i18 + 1;
                                    if (i18 >= 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                    vwsVar2 = vwsVar;
                                    i18 = i19;
                                    it = it;
                                }
                            } else {
                                wceVar.F0(1352363674);
                                wceVar.w(false);
                            }
                            function15 = function21;
                            function10 = function19;
                            function14 = function20;
                            function13 = function18;
                            function12 = function17;
                            function11 = function16;
                            o7lVar3 = o7lVar4;
                        } else {
                            wceVar.w0();
                            function10 = function4;
                            o7lVar3 = o7lVar2;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function5;
                            function15 = function6;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                        }
                    }
                    i3 |= 12582912;
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA112 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode112 = Long.hashCode(wceVar.T);
                            q2q q2qVarP112 = wceVar.p();
                            o7l o7lVarF112 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA112, ik5.g);
                            h7z.f(wceVar, q2qVarP112, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode112), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF112, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i2112 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2112 & SyslogConstants.LOG_ALERT) | (i2112 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 1572864;
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (wceVar.j(function5)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA113 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode113 = Long.hashCode(wceVar.T);
                            q2q q2qVarP113 = wceVar.p();
                            o7l o7lVarF113 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA113, ik5.g);
                            h7z.f(wceVar, q2qVarP113, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode113), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF113, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i2113 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2113 & SyslogConstants.LOG_ALERT) | (i2113 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 12582912;
                i14 = i2 & 256;
                if (i14 != 0) {
                    i14 = i14;
                    i15 = i3 | 100663296;
                } else {
                    if ((i & 100663296) != 0) {
                        if (wceVar.j(function6)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i3 |= i16;
                    }
                    i15 = i3;
                }
                b2 = 1;
                b3 = 0;
                if ((i15 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i15 & 1, z)) {
                    if (i20 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    obj = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == obj) {
                            objO5 = new ais((byte) 10);
                            wceVar.R0(objO5);
                        }
                        function16 = (Function1) objO5;
                    } else {
                        function16 = function7;
                    }
                    if (i6 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == obj) {
                            objO4 = new ais((byte) 11);
                            wceVar.R0(objO4);
                        }
                        function17 = (Function1) objO4;
                    } else {
                        function17 = function8;
                    }
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == obj) {
                            objO3 = new ais((byte) 12);
                            wceVar.R0(objO3);
                        }
                        function18 = (Function1) objO3;
                    } else {
                        function18 = function9;
                    }
                    if (i10 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == obj) {
                            objO2 = new lws(b3);
                            wceVar.R0(objO2);
                        }
                        function19 = (Function0) objO2;
                    } else {
                        function19 = function4;
                    }
                    if (i12 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == obj) {
                            objO1 = new lws(b2);
                            wceVar.R0(objO1);
                        }
                        function20 = (Function0) objO1;
                    } else {
                        function20 = function5;
                    }
                    if (i14 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == obj) {
                            objO0 = new ais((byte) 14);
                            wceVar.R0(objO0);
                        }
                        function21 = (Function1) objO0;
                    } else {
                        function21 = function6;
                    }
                    rwsVar = vwsVar2.d;
                    if (!list.isEmpty()) {
                        wceVar.F0(1351337326);
                        i17 = i15 >> 6;
                        x05 x05VarA114 = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode114 = Long.hashCode(wceVar.T);
                        q2q q2qVarP114 = wceVar.p();
                        o7l o7lVarF114 = e78.F(wceVar, o7lVar4);
                        jk5.j0.getClass();
                        function22 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(function22);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, x05VarA114, ik5.g);
                        h7z.f(wceVar, q2qVarP114, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode114), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF114, ik5.d);
                        if (vwsVar2.c) {
                            wceVar.F0(2052827271);
                            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                            i18 = 0;
                            wceVar.w(false);
                        } else {
                            i18 = 0;
                            wceVar.F0(2052892619);
                            wceVar.w(false);
                        }
                        int i2114 = i15 >> 15;
                        y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2114 & SyslogConstants.LOG_ALERT) | (i2114 & 896));
                        wceVar.F0(620420459);
                        it = list.iterator();
                        z2 = i18;
                        while (true) {
                            if (it.hasNext()) {
                                wceVar.w(z2);
                                if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                    wceVar.F0(2053663340);
                                    wceVar.w(z2);
                                    function23 = function0;
                                } else {
                                    wceVar.F0(2053663341);
                                    function23 = function0;
                                    x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                    wceVar.w(z2);
                                }
                                wceVar.w(true);
                                wceVar.w(z2);
                                break;
                            }
                            next = it.next();
                            i19 = i18 + 1;
                            if (i18 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                            vwsVar2 = vwsVar;
                            i18 = i19;
                            it = it;
                        }
                    } else {
                        wceVar.F0(1352363674);
                        wceVar.w(false);
                    }
                    function15 = function21;
                    function10 = function19;
                    function14 = function20;
                    function13 = function18;
                    function12 = function17;
                    function11 = function16;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    function10 = function4;
                    o7lVar3 = o7lVar2;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function5;
                    function15 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                }
            }
            i3 |= 24576;
            function8 = function2;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    function9 = function3;
                    if (wceVar.j(function9)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    if ((i & 1572864) == 0) {
                        if (wceVar.j(function4)) {
                            i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        if ((i & 12582912) == 0) {
                            if (wceVar.j(function5)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i14 = i14;
                            i15 = i3 | 100663296;
                        } else {
                            if ((i & 100663296) != 0) {
                                if (wceVar.j(function6)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i3 |= i16;
                            }
                            i15 = i3;
                        }
                        b2 = 1;
                        b3 = 0;
                        if ((i15 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i15 & 1, z)) {
                            if (i20 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            obj = qk5.a;
                            if (i4 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == obj) {
                                    objO5 = new ais((byte) 10);
                                    wceVar.R0(objO5);
                                }
                                function16 = (Function1) objO5;
                            } else {
                                function16 = function7;
                            }
                            if (i6 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == obj) {
                                    objO4 = new ais((byte) 11);
                                    wceVar.R0(objO4);
                                }
                                function17 = (Function1) objO4;
                            } else {
                                function17 = function8;
                            }
                            if (i8 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == obj) {
                                    objO3 = new ais((byte) 12);
                                    wceVar.R0(objO3);
                                }
                                function18 = (Function1) objO3;
                            } else {
                                function18 = function9;
                            }
                            if (i10 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == obj) {
                                    objO2 = new lws(b3);
                                    wceVar.R0(objO2);
                                }
                                function19 = (Function0) objO2;
                            } else {
                                function19 = function4;
                            }
                            if (i12 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == obj) {
                                    objO1 = new lws(b2);
                                    wceVar.R0(objO1);
                                }
                                function20 = (Function0) objO1;
                            } else {
                                function20 = function5;
                            }
                            if (i14 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == obj) {
                                    objO0 = new ais((byte) 14);
                                    wceVar.R0(objO0);
                                }
                                function21 = (Function1) objO0;
                            } else {
                                function21 = function6;
                            }
                            rwsVar = vwsVar2.d;
                            if (!list.isEmpty()) {
                                wceVar.F0(1351337326);
                                i17 = i15 >> 6;
                                x05 x05VarA115 = v05.a(al6.d, jy9.o, wceVar, 0);
                                int iHashCode115 = Long.hashCode(wceVar.T);
                                q2q q2qVarP115 = wceVar.p();
                                o7l o7lVarF115 = e78.F(wceVar, o7lVar4);
                                jk5.j0.getClass();
                                function22 = ik5.b;
                                wceVar.J0();
                                if (wceVar.S) {
                                    wceVar.o(function22);
                                } else {
                                    wceVar.U0();
                                }
                                h7z.f(wceVar, x05VarA115, ik5.g);
                                h7z.f(wceVar, q2qVarP115, ik5.f);
                                h7z.b(wceVar, Integer.valueOf(iHashCode115), ik5.j);
                                h7z.e(wceVar, ik5.k);
                                h7z.f(wceVar, o7lVarF115, ik5.d);
                                if (vwsVar2.c) {
                                    wceVar.F0(2052827271);
                                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                    i18 = 0;
                                    wceVar.w(false);
                                } else {
                                    i18 = 0;
                                    wceVar.F0(2052892619);
                                    wceVar.w(false);
                                }
                                int i2115 = i15 >> 15;
                                y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2115 & SyslogConstants.LOG_ALERT) | (i2115 & 896));
                                wceVar.F0(620420459);
                                it = list.iterator();
                                z2 = i18;
                                while (true) {
                                    if (it.hasNext()) {
                                        wceVar.w(z2);
                                        if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                            wceVar.F0(2053663340);
                                            wceVar.w(z2);
                                            function23 = function0;
                                        } else {
                                            wceVar.F0(2053663341);
                                            function23 = function0;
                                            x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                            wceVar.w(z2);
                                        }
                                        wceVar.w(true);
                                        wceVar.w(z2);
                                        break;
                                    }
                                    next = it.next();
                                    i19 = i18 + 1;
                                    if (i18 >= 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                    vwsVar2 = vwsVar;
                                    i18 = i19;
                                    it = it;
                                }
                            } else {
                                wceVar.F0(1352363674);
                                wceVar.w(false);
                            }
                            function15 = function21;
                            function10 = function19;
                            function14 = function20;
                            function13 = function18;
                            function12 = function17;
                            function11 = function16;
                            o7lVar3 = o7lVar4;
                        } else {
                            wceVar.w0();
                            function10 = function4;
                            o7lVar3 = o7lVar2;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function5;
                            function15 = function6;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                        }
                    }
                    i3 |= 12582912;
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA116 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode116 = Long.hashCode(wceVar.T);
                            q2q q2qVarP116 = wceVar.p();
                            o7l o7lVarF116 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA116, ik5.g);
                            h7z.f(wceVar, q2qVarP116, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode116), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF116, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i2116 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2116 & SyslogConstants.LOG_ALERT) | (i2116 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 1572864;
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (wceVar.j(function5)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA117 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode117 = Long.hashCode(wceVar.T);
                            q2q q2qVarP117 = wceVar.p();
                            o7l o7lVarF117 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA117, ik5.g);
                            h7z.f(wceVar, q2qVarP117, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode117), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF117, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i2117 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2117 & SyslogConstants.LOG_ALERT) | (i2117 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 12582912;
                i14 = i2 & 256;
                if (i14 != 0) {
                    i14 = i14;
                    i15 = i3 | 100663296;
                } else {
                    if ((i & 100663296) != 0) {
                        if (wceVar.j(function6)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i3 |= i16;
                    }
                    i15 = i3;
                }
                b2 = 1;
                b3 = 0;
                if ((i15 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i15 & 1, z)) {
                    if (i20 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    obj = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == obj) {
                            objO5 = new ais((byte) 10);
                            wceVar.R0(objO5);
                        }
                        function16 = (Function1) objO5;
                    } else {
                        function16 = function7;
                    }
                    if (i6 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == obj) {
                            objO4 = new ais((byte) 11);
                            wceVar.R0(objO4);
                        }
                        function17 = (Function1) objO4;
                    } else {
                        function17 = function8;
                    }
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == obj) {
                            objO3 = new ais((byte) 12);
                            wceVar.R0(objO3);
                        }
                        function18 = (Function1) objO3;
                    } else {
                        function18 = function9;
                    }
                    if (i10 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == obj) {
                            objO2 = new lws(b3);
                            wceVar.R0(objO2);
                        }
                        function19 = (Function0) objO2;
                    } else {
                        function19 = function4;
                    }
                    if (i12 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == obj) {
                            objO1 = new lws(b2);
                            wceVar.R0(objO1);
                        }
                        function20 = (Function0) objO1;
                    } else {
                        function20 = function5;
                    }
                    if (i14 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == obj) {
                            objO0 = new ais((byte) 14);
                            wceVar.R0(objO0);
                        }
                        function21 = (Function1) objO0;
                    } else {
                        function21 = function6;
                    }
                    rwsVar = vwsVar2.d;
                    if (!list.isEmpty()) {
                        wceVar.F0(1351337326);
                        i17 = i15 >> 6;
                        x05 x05VarA118 = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode118 = Long.hashCode(wceVar.T);
                        q2q q2qVarP118 = wceVar.p();
                        o7l o7lVarF118 = e78.F(wceVar, o7lVar4);
                        jk5.j0.getClass();
                        function22 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(function22);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, x05VarA118, ik5.g);
                        h7z.f(wceVar, q2qVarP118, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode118), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF118, ik5.d);
                        if (vwsVar2.c) {
                            wceVar.F0(2052827271);
                            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                            i18 = 0;
                            wceVar.w(false);
                        } else {
                            i18 = 0;
                            wceVar.F0(2052892619);
                            wceVar.w(false);
                        }
                        int i2118 = i15 >> 15;
                        y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2118 & SyslogConstants.LOG_ALERT) | (i2118 & 896));
                        wceVar.F0(620420459);
                        it = list.iterator();
                        z2 = i18;
                        while (true) {
                            if (it.hasNext()) {
                                wceVar.w(z2);
                                if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                    wceVar.F0(2053663340);
                                    wceVar.w(z2);
                                    function23 = function0;
                                } else {
                                    wceVar.F0(2053663341);
                                    function23 = function0;
                                    x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                    wceVar.w(z2);
                                }
                                wceVar.w(true);
                                wceVar.w(z2);
                                break;
                            }
                            next = it.next();
                            i19 = i18 + 1;
                            if (i18 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                            vwsVar2 = vwsVar;
                            i18 = i19;
                            it = it;
                        }
                    } else {
                        wceVar.F0(1352363674);
                        wceVar.w(false);
                    }
                    function15 = function21;
                    function10 = function19;
                    function14 = function20;
                    function13 = function18;
                    function12 = function17;
                    function11 = function16;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    function10 = function4;
                    o7lVar3 = o7lVar2;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function5;
                    function15 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                }
            }
            i3 |= 196608;
            function9 = function3;
            i10 = i2 & 64;
            if (i10 != 0) {
                if ((i & 1572864) == 0) {
                    if (wceVar.j(function4)) {
                        i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (wceVar.j(function5)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA119 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode119 = Long.hashCode(wceVar.T);
                            q2q q2qVarP119 = wceVar.p();
                            o7l o7lVarF119 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA119, ik5.g);
                            h7z.f(wceVar, q2qVarP119, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode119), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF119, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i2119 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2119 & SyslogConstants.LOG_ALERT) | (i2119 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 12582912;
                i14 = i2 & 256;
                if (i14 != 0) {
                    i14 = i14;
                    i15 = i3 | 100663296;
                } else {
                    if ((i & 100663296) != 0) {
                        if (wceVar.j(function6)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i3 |= i16;
                    }
                    i15 = i3;
                }
                b2 = 1;
                b3 = 0;
                if ((i15 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i15 & 1, z)) {
                    if (i20 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    obj = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == obj) {
                            objO5 = new ais((byte) 10);
                            wceVar.R0(objO5);
                        }
                        function16 = (Function1) objO5;
                    } else {
                        function16 = function7;
                    }
                    if (i6 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == obj) {
                            objO4 = new ais((byte) 11);
                            wceVar.R0(objO4);
                        }
                        function17 = (Function1) objO4;
                    } else {
                        function17 = function8;
                    }
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == obj) {
                            objO3 = new ais((byte) 12);
                            wceVar.R0(objO3);
                        }
                        function18 = (Function1) objO3;
                    } else {
                        function18 = function9;
                    }
                    if (i10 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == obj) {
                            objO2 = new lws(b3);
                            wceVar.R0(objO2);
                        }
                        function19 = (Function0) objO2;
                    } else {
                        function19 = function4;
                    }
                    if (i12 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == obj) {
                            objO1 = new lws(b2);
                            wceVar.R0(objO1);
                        }
                        function20 = (Function0) objO1;
                    } else {
                        function20 = function5;
                    }
                    if (i14 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == obj) {
                            objO0 = new ais((byte) 14);
                            wceVar.R0(objO0);
                        }
                        function21 = (Function1) objO0;
                    } else {
                        function21 = function6;
                    }
                    rwsVar = vwsVar2.d;
                    if (!list.isEmpty()) {
                        wceVar.F0(1351337326);
                        i17 = i15 >> 6;
                        x05 x05VarA1110 = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode1110 = Long.hashCode(wceVar.T);
                        q2q q2qVarP1110 = wceVar.p();
                        o7l o7lVarF1110 = e78.F(wceVar, o7lVar4);
                        jk5.j0.getClass();
                        function22 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(function22);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, x05VarA1110, ik5.g);
                        h7z.f(wceVar, q2qVarP1110, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode1110), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF1110, ik5.d);
                        if (vwsVar2.c) {
                            wceVar.F0(2052827271);
                            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                            i18 = 0;
                            wceVar.w(false);
                        } else {
                            i18 = 0;
                            wceVar.F0(2052892619);
                            wceVar.w(false);
                        }
                        int i21110 = i15 >> 15;
                        y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i21110 & SyslogConstants.LOG_ALERT) | (i21110 & 896));
                        wceVar.F0(620420459);
                        it = list.iterator();
                        z2 = i18;
                        while (true) {
                            if (it.hasNext()) {
                                wceVar.w(z2);
                                if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                    wceVar.F0(2053663340);
                                    wceVar.w(z2);
                                    function23 = function0;
                                } else {
                                    wceVar.F0(2053663341);
                                    function23 = function0;
                                    x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                    wceVar.w(z2);
                                }
                                wceVar.w(true);
                                wceVar.w(z2);
                                break;
                            }
                            next = it.next();
                            i19 = i18 + 1;
                            if (i18 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                            vwsVar2 = vwsVar;
                            i18 = i19;
                            it = it;
                        }
                    } else {
                        wceVar.F0(1352363674);
                        wceVar.w(false);
                    }
                    function15 = function21;
                    function10 = function19;
                    function14 = function20;
                    function13 = function18;
                    function12 = function17;
                    function11 = function16;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    function10 = function4;
                    o7lVar3 = o7lVar2;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function5;
                    function15 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                }
            }
            i3 |= 1572864;
            i12 = i2 & 128;
            if (i12 != 0) {
                if ((i & 12582912) == 0) {
                    if (wceVar.j(function5)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 256;
                if (i14 != 0) {
                    i14 = i14;
                    i15 = i3 | 100663296;
                } else {
                    if ((i & 100663296) != 0) {
                        if (wceVar.j(function6)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i3 |= i16;
                    }
                    i15 = i3;
                }
                b2 = 1;
                b3 = 0;
                if ((i15 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i15 & 1, z)) {
                    if (i20 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    obj = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == obj) {
                            objO5 = new ais((byte) 10);
                            wceVar.R0(objO5);
                        }
                        function16 = (Function1) objO5;
                    } else {
                        function16 = function7;
                    }
                    if (i6 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == obj) {
                            objO4 = new ais((byte) 11);
                            wceVar.R0(objO4);
                        }
                        function17 = (Function1) objO4;
                    } else {
                        function17 = function8;
                    }
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == obj) {
                            objO3 = new ais((byte) 12);
                            wceVar.R0(objO3);
                        }
                        function18 = (Function1) objO3;
                    } else {
                        function18 = function9;
                    }
                    if (i10 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == obj) {
                            objO2 = new lws(b3);
                            wceVar.R0(objO2);
                        }
                        function19 = (Function0) objO2;
                    } else {
                        function19 = function4;
                    }
                    if (i12 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == obj) {
                            objO1 = new lws(b2);
                            wceVar.R0(objO1);
                        }
                        function20 = (Function0) objO1;
                    } else {
                        function20 = function5;
                    }
                    if (i14 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == obj) {
                            objO0 = new ais((byte) 14);
                            wceVar.R0(objO0);
                        }
                        function21 = (Function1) objO0;
                    } else {
                        function21 = function6;
                    }
                    rwsVar = vwsVar2.d;
                    if (!list.isEmpty()) {
                        wceVar.F0(1351337326);
                        i17 = i15 >> 6;
                        x05 x05VarA1111 = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode1111 = Long.hashCode(wceVar.T);
                        q2q q2qVarP1111 = wceVar.p();
                        o7l o7lVarF1111 = e78.F(wceVar, o7lVar4);
                        jk5.j0.getClass();
                        function22 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(function22);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, x05VarA1111, ik5.g);
                        h7z.f(wceVar, q2qVarP1111, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode1111), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF1111, ik5.d);
                        if (vwsVar2.c) {
                            wceVar.F0(2052827271);
                            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                            i18 = 0;
                            wceVar.w(false);
                        } else {
                            i18 = 0;
                            wceVar.F0(2052892619);
                            wceVar.w(false);
                        }
                        int i21111 = i15 >> 15;
                        y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i21111 & SyslogConstants.LOG_ALERT) | (i21111 & 896));
                        wceVar.F0(620420459);
                        it = list.iterator();
                        z2 = i18;
                        while (true) {
                            if (it.hasNext()) {
                                wceVar.w(z2);
                                if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                    wceVar.F0(2053663340);
                                    wceVar.w(z2);
                                    function23 = function0;
                                } else {
                                    wceVar.F0(2053663341);
                                    function23 = function0;
                                    x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                    wceVar.w(z2);
                                }
                                wceVar.w(true);
                                wceVar.w(z2);
                                break;
                            }
                            next = it.next();
                            i19 = i18 + 1;
                            if (i18 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                            vwsVar2 = vwsVar;
                            i18 = i19;
                            it = it;
                        }
                    } else {
                        wceVar.F0(1352363674);
                        wceVar.w(false);
                    }
                    function15 = function21;
                    function10 = function19;
                    function14 = function20;
                    function13 = function18;
                    function12 = function17;
                    function11 = function16;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    function10 = function4;
                    o7lVar3 = o7lVar2;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function5;
                    function15 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                }
            }
            i3 |= 12582912;
            i14 = i2 & 256;
            if (i14 != 0) {
                i14 = i14;
                i15 = i3 | 100663296;
            } else {
                if ((i & 100663296) != 0) {
                    if (wceVar.j(function6)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i3 |= i16;
                }
                i15 = i3;
            }
            b2 = 1;
            b3 = 0;
            if ((i15 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i15 & 1, z)) {
                if (i20 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                obj = qk5.a;
                if (i4 != 0) {
                    objO5 = wceVar.o0();
                    if (objO5 == obj) {
                        objO5 = new ais((byte) 10);
                        wceVar.R0(objO5);
                    }
                    function16 = (Function1) objO5;
                } else {
                    function16 = function7;
                }
                if (i6 != 0) {
                    objO4 = wceVar.o0();
                    if (objO4 == obj) {
                        objO4 = new ais((byte) 11);
                        wceVar.R0(objO4);
                    }
                    function17 = (Function1) objO4;
                } else {
                    function17 = function8;
                }
                if (i8 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == obj) {
                        objO3 = new ais((byte) 12);
                        wceVar.R0(objO3);
                    }
                    function18 = (Function1) objO3;
                } else {
                    function18 = function9;
                }
                if (i10 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == obj) {
                        objO2 = new lws(b3);
                        wceVar.R0(objO2);
                    }
                    function19 = (Function0) objO2;
                } else {
                    function19 = function4;
                }
                if (i12 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == obj) {
                        objO1 = new lws(b2);
                        wceVar.R0(objO1);
                    }
                    function20 = (Function0) objO1;
                } else {
                    function20 = function5;
                }
                if (i14 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == obj) {
                        objO0 = new ais((byte) 14);
                        wceVar.R0(objO0);
                    }
                    function21 = (Function1) objO0;
                } else {
                    function21 = function6;
                }
                rwsVar = vwsVar2.d;
                if (!list.isEmpty()) {
                    wceVar.F0(1351337326);
                    i17 = i15 >> 6;
                    x05 x05VarA1112 = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode1112 = Long.hashCode(wceVar.T);
                    q2q q2qVarP1112 = wceVar.p();
                    o7l o7lVarF1112 = e78.F(wceVar, o7lVar4);
                    jk5.j0.getClass();
                    function22 = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(function22);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA1112, ik5.g);
                    h7z.f(wceVar, q2qVarP1112, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode1112), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF1112, ik5.d);
                    if (vwsVar2.c) {
                        wceVar.F0(2052827271);
                        jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                        i18 = 0;
                        wceVar.w(false);
                    } else {
                        i18 = 0;
                        wceVar.F0(2052892619);
                        wceVar.w(false);
                    }
                    int i21112 = i15 >> 15;
                    y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i21112 & SyslogConstants.LOG_ALERT) | (i21112 & 896));
                    wceVar.F0(620420459);
                    it = list.iterator();
                    z2 = i18;
                    while (true) {
                        if (it.hasNext()) {
                            wceVar.w(z2);
                            if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                wceVar.F0(2053663340);
                                wceVar.w(z2);
                                function23 = function0;
                            } else {
                                wceVar.F0(2053663341);
                                function23 = function0;
                                x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                wceVar.w(z2);
                            }
                            wceVar.w(true);
                            wceVar.w(z2);
                            break;
                        }
                        next = it.next();
                        i19 = i18 + 1;
                        if (i18 >= 0) {
                            iz4.p();
                            throw null;
                        }
                        v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                        vwsVar2 = vwsVar;
                        i18 = i19;
                        it = it;
                    }
                } else {
                    wceVar.F0(1352363674);
                    wceVar.w(false);
                }
                function15 = function21;
                function10 = function19;
                function14 = function20;
                function13 = function18;
                function12 = function17;
                function11 = function16;
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                function10 = function4;
                o7lVar3 = o7lVar2;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function5;
                function15 = function6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
            }
        }
        i3 |= 384;
        o7lVar2 = o7lVar;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function7 = function1;
                if (wceVar.j(function7)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function8 = function2;
                    if (wceVar.j(function8)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        function9 = function3;
                        if (wceVar.j(function9)) {
                            i9 = 131072;
                        } else {
                            i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        if ((i & 1572864) == 0) {
                            if (wceVar.j(function4)) {
                                i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i11 = 524288;
                            }
                            i3 |= i11;
                        }
                        i12 = i2 & 128;
                        if (i12 != 0) {
                            if ((i & 12582912) == 0) {
                                if (wceVar.j(function5)) {
                                    i13 = 8388608;
                                } else {
                                    i13 = 4194304;
                                }
                                i3 |= i13;
                            }
                            i14 = i2 & 256;
                            if (i14 != 0) {
                                i14 = i14;
                                i15 = i3 | 100663296;
                            } else {
                                if ((i & 100663296) != 0) {
                                    if (wceVar.j(function6)) {
                                        i16 = 67108864;
                                    } else {
                                        i16 = 33554432;
                                    }
                                    i3 |= i16;
                                }
                                i15 = i3;
                            }
                            b2 = 1;
                            b3 = 0;
                            if ((i15 & 38347923) != 38347922) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (wceVar.t0(i15 & 1, z)) {
                                if (i20 != 0) {
                                    o7lVar4 = l7l.b;
                                } else {
                                    o7lVar4 = o7lVar2;
                                }
                                obj = qk5.a;
                                if (i4 != 0) {
                                    objO5 = wceVar.o0();
                                    if (objO5 == obj) {
                                        objO5 = new ais((byte) 10);
                                        wceVar.R0(objO5);
                                    }
                                    function16 = (Function1) objO5;
                                } else {
                                    function16 = function7;
                                }
                                if (i6 != 0) {
                                    objO4 = wceVar.o0();
                                    if (objO4 == obj) {
                                        objO4 = new ais((byte) 11);
                                        wceVar.R0(objO4);
                                    }
                                    function17 = (Function1) objO4;
                                } else {
                                    function17 = function8;
                                }
                                if (i8 != 0) {
                                    objO3 = wceVar.o0();
                                    if (objO3 == obj) {
                                        objO3 = new ais((byte) 12);
                                        wceVar.R0(objO3);
                                    }
                                    function18 = (Function1) objO3;
                                } else {
                                    function18 = function9;
                                }
                                if (i10 != 0) {
                                    objO2 = wceVar.o0();
                                    if (objO2 == obj) {
                                        objO2 = new lws(b3);
                                        wceVar.R0(objO2);
                                    }
                                    function19 = (Function0) objO2;
                                } else {
                                    function19 = function4;
                                }
                                if (i12 != 0) {
                                    objO1 = wceVar.o0();
                                    if (objO1 == obj) {
                                        objO1 = new lws(b2);
                                        wceVar.R0(objO1);
                                    }
                                    function20 = (Function0) objO1;
                                } else {
                                    function20 = function5;
                                }
                                if (i14 != 0) {
                                    objO0 = wceVar.o0();
                                    if (objO0 == obj) {
                                        objO0 = new ais((byte) 14);
                                        wceVar.R0(objO0);
                                    }
                                    function21 = (Function1) objO0;
                                } else {
                                    function21 = function6;
                                }
                                rwsVar = vwsVar2.d;
                                if (!list.isEmpty()) {
                                    wceVar.F0(1351337326);
                                    i17 = i15 >> 6;
                                    x05 x05VarA1113 = v05.a(al6.d, jy9.o, wceVar, 0);
                                    int iHashCode1113 = Long.hashCode(wceVar.T);
                                    q2q q2qVarP1113 = wceVar.p();
                                    o7l o7lVarF1113 = e78.F(wceVar, o7lVar4);
                                    jk5.j0.getClass();
                                    function22 = ik5.b;
                                    wceVar.J0();
                                    if (wceVar.S) {
                                        wceVar.o(function22);
                                    } else {
                                        wceVar.U0();
                                    }
                                    h7z.f(wceVar, x05VarA1113, ik5.g);
                                    h7z.f(wceVar, q2qVarP1113, ik5.f);
                                    h7z.b(wceVar, Integer.valueOf(iHashCode1113), ik5.j);
                                    h7z.e(wceVar, ik5.k);
                                    h7z.f(wceVar, o7lVarF1113, ik5.d);
                                    if (vwsVar2.c) {
                                        wceVar.F0(2052827271);
                                        jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                        i18 = 0;
                                        wceVar.w(false);
                                    } else {
                                        i18 = 0;
                                        wceVar.F0(2052892619);
                                        wceVar.w(false);
                                    }
                                    int i21113 = i15 >> 15;
                                    y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i21113 & SyslogConstants.LOG_ALERT) | (i21113 & 896));
                                    wceVar.F0(620420459);
                                    it = list.iterator();
                                    z2 = i18;
                                    while (true) {
                                        if (it.hasNext()) {
                                            wceVar.w(z2);
                                            if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                                wceVar.F0(2053663340);
                                                wceVar.w(z2);
                                                function23 = function0;
                                            } else {
                                                wceVar.F0(2053663341);
                                                function23 = function0;
                                                x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                                wceVar.w(z2);
                                            }
                                            wceVar.w(true);
                                            wceVar.w(z2);
                                            break;
                                        }
                                        next = it.next();
                                        i19 = i18 + 1;
                                        if (i18 >= 0) {
                                            iz4.p();
                                            throw null;
                                        }
                                        v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                        vwsVar2 = vwsVar;
                                        i18 = i19;
                                        it = it;
                                    }
                                } else {
                                    wceVar.F0(1352363674);
                                    wceVar.w(false);
                                }
                                function15 = function21;
                                function10 = function19;
                                function14 = function20;
                                function13 = function18;
                                function12 = function17;
                                function11 = function16;
                                o7lVar3 = o7lVar4;
                            } else {
                                wceVar.w0();
                                function10 = function4;
                                o7lVar3 = o7lVar2;
                                function11 = function7;
                                function12 = function8;
                                function13 = function9;
                                function14 = function5;
                                function15 = function6;
                            }
                            f6sVarE = wceVar.E();
                            if (f6sVarE != null) {
                                f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                            }
                        }
                        i3 |= 12582912;
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i14 = i14;
                            i15 = i3 | 100663296;
                        } else {
                            if ((i & 100663296) != 0) {
                                if (wceVar.j(function6)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i3 |= i16;
                            }
                            i15 = i3;
                        }
                        b2 = 1;
                        b3 = 0;
                        if ((i15 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i15 & 1, z)) {
                            if (i20 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            obj = qk5.a;
                            if (i4 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == obj) {
                                    objO5 = new ais((byte) 10);
                                    wceVar.R0(objO5);
                                }
                                function16 = (Function1) objO5;
                            } else {
                                function16 = function7;
                            }
                            if (i6 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == obj) {
                                    objO4 = new ais((byte) 11);
                                    wceVar.R0(objO4);
                                }
                                function17 = (Function1) objO4;
                            } else {
                                function17 = function8;
                            }
                            if (i8 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == obj) {
                                    objO3 = new ais((byte) 12);
                                    wceVar.R0(objO3);
                                }
                                function18 = (Function1) objO3;
                            } else {
                                function18 = function9;
                            }
                            if (i10 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == obj) {
                                    objO2 = new lws(b3);
                                    wceVar.R0(objO2);
                                }
                                function19 = (Function0) objO2;
                            } else {
                                function19 = function4;
                            }
                            if (i12 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == obj) {
                                    objO1 = new lws(b2);
                                    wceVar.R0(objO1);
                                }
                                function20 = (Function0) objO1;
                            } else {
                                function20 = function5;
                            }
                            if (i14 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == obj) {
                                    objO0 = new ais((byte) 14);
                                    wceVar.R0(objO0);
                                }
                                function21 = (Function1) objO0;
                            } else {
                                function21 = function6;
                            }
                            rwsVar = vwsVar2.d;
                            if (!list.isEmpty()) {
                                wceVar.F0(1351337326);
                                i17 = i15 >> 6;
                                x05 x05VarA1114 = v05.a(al6.d, jy9.o, wceVar, 0);
                                int iHashCode1114 = Long.hashCode(wceVar.T);
                                q2q q2qVarP1114 = wceVar.p();
                                o7l o7lVarF1114 = e78.F(wceVar, o7lVar4);
                                jk5.j0.getClass();
                                function22 = ik5.b;
                                wceVar.J0();
                                if (wceVar.S) {
                                    wceVar.o(function22);
                                } else {
                                    wceVar.U0();
                                }
                                h7z.f(wceVar, x05VarA1114, ik5.g);
                                h7z.f(wceVar, q2qVarP1114, ik5.f);
                                h7z.b(wceVar, Integer.valueOf(iHashCode1114), ik5.j);
                                h7z.e(wceVar, ik5.k);
                                h7z.f(wceVar, o7lVarF1114, ik5.d);
                                if (vwsVar2.c) {
                                    wceVar.F0(2052827271);
                                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                    i18 = 0;
                                    wceVar.w(false);
                                } else {
                                    i18 = 0;
                                    wceVar.F0(2052892619);
                                    wceVar.w(false);
                                }
                                int i21114 = i15 >> 15;
                                y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i21114 & SyslogConstants.LOG_ALERT) | (i21114 & 896));
                                wceVar.F0(620420459);
                                it = list.iterator();
                                z2 = i18;
                                while (true) {
                                    if (it.hasNext()) {
                                        wceVar.w(z2);
                                        if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                            wceVar.F0(2053663340);
                                            wceVar.w(z2);
                                            function23 = function0;
                                        } else {
                                            wceVar.F0(2053663341);
                                            function23 = function0;
                                            x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                            wceVar.w(z2);
                                        }
                                        wceVar.w(true);
                                        wceVar.w(z2);
                                        break;
                                    }
                                    next = it.next();
                                    i19 = i18 + 1;
                                    if (i18 >= 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                    vwsVar2 = vwsVar;
                                    i18 = i19;
                                    it = it;
                                }
                            } else {
                                wceVar.F0(1352363674);
                                wceVar.w(false);
                            }
                            function15 = function21;
                            function10 = function19;
                            function14 = function20;
                            function13 = function18;
                            function12 = function17;
                            function11 = function16;
                            o7lVar3 = o7lVar4;
                        } else {
                            wceVar.w0();
                            function10 = function4;
                            o7lVar3 = o7lVar2;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function5;
                            function15 = function6;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                        }
                    }
                    i3 |= 1572864;
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        if ((i & 12582912) == 0) {
                            if (wceVar.j(function5)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i14 = i14;
                            i15 = i3 | 100663296;
                        } else {
                            if ((i & 100663296) != 0) {
                                if (wceVar.j(function6)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i3 |= i16;
                            }
                            i15 = i3;
                        }
                        b2 = 1;
                        b3 = 0;
                        if ((i15 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i15 & 1, z)) {
                            if (i20 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            obj = qk5.a;
                            if (i4 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == obj) {
                                    objO5 = new ais((byte) 10);
                                    wceVar.R0(objO5);
                                }
                                function16 = (Function1) objO5;
                            } else {
                                function16 = function7;
                            }
                            if (i6 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == obj) {
                                    objO4 = new ais((byte) 11);
                                    wceVar.R0(objO4);
                                }
                                function17 = (Function1) objO4;
                            } else {
                                function17 = function8;
                            }
                            if (i8 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == obj) {
                                    objO3 = new ais((byte) 12);
                                    wceVar.R0(objO3);
                                }
                                function18 = (Function1) objO3;
                            } else {
                                function18 = function9;
                            }
                            if (i10 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == obj) {
                                    objO2 = new lws(b3);
                                    wceVar.R0(objO2);
                                }
                                function19 = (Function0) objO2;
                            } else {
                                function19 = function4;
                            }
                            if (i12 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == obj) {
                                    objO1 = new lws(b2);
                                    wceVar.R0(objO1);
                                }
                                function20 = (Function0) objO1;
                            } else {
                                function20 = function5;
                            }
                            if (i14 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == obj) {
                                    objO0 = new ais((byte) 14);
                                    wceVar.R0(objO0);
                                }
                                function21 = (Function1) objO0;
                            } else {
                                function21 = function6;
                            }
                            rwsVar = vwsVar2.d;
                            if (!list.isEmpty()) {
                                wceVar.F0(1351337326);
                                i17 = i15 >> 6;
                                x05 x05VarA1115 = v05.a(al6.d, jy9.o, wceVar, 0);
                                int iHashCode1115 = Long.hashCode(wceVar.T);
                                q2q q2qVarP1115 = wceVar.p();
                                o7l o7lVarF1115 = e78.F(wceVar, o7lVar4);
                                jk5.j0.getClass();
                                function22 = ik5.b;
                                wceVar.J0();
                                if (wceVar.S) {
                                    wceVar.o(function22);
                                } else {
                                    wceVar.U0();
                                }
                                h7z.f(wceVar, x05VarA1115, ik5.g);
                                h7z.f(wceVar, q2qVarP1115, ik5.f);
                                h7z.b(wceVar, Integer.valueOf(iHashCode1115), ik5.j);
                                h7z.e(wceVar, ik5.k);
                                h7z.f(wceVar, o7lVarF1115, ik5.d);
                                if (vwsVar2.c) {
                                    wceVar.F0(2052827271);
                                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                    i18 = 0;
                                    wceVar.w(false);
                                } else {
                                    i18 = 0;
                                    wceVar.F0(2052892619);
                                    wceVar.w(false);
                                }
                                int i21115 = i15 >> 15;
                                y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i21115 & SyslogConstants.LOG_ALERT) | (i21115 & 896));
                                wceVar.F0(620420459);
                                it = list.iterator();
                                z2 = i18;
                                while (true) {
                                    if (it.hasNext()) {
                                        wceVar.w(z2);
                                        if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                            wceVar.F0(2053663340);
                                            wceVar.w(z2);
                                            function23 = function0;
                                        } else {
                                            wceVar.F0(2053663341);
                                            function23 = function0;
                                            x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                            wceVar.w(z2);
                                        }
                                        wceVar.w(true);
                                        wceVar.w(z2);
                                        break;
                                    }
                                    next = it.next();
                                    i19 = i18 + 1;
                                    if (i18 >= 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                    vwsVar2 = vwsVar;
                                    i18 = i19;
                                    it = it;
                                }
                            } else {
                                wceVar.F0(1352363674);
                                wceVar.w(false);
                            }
                            function15 = function21;
                            function10 = function19;
                            function14 = function20;
                            function13 = function18;
                            function12 = function17;
                            function11 = function16;
                            o7lVar3 = o7lVar4;
                        } else {
                            wceVar.w0();
                            function10 = function4;
                            o7lVar3 = o7lVar2;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function5;
                            function15 = function6;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                        }
                    }
                    i3 |= 12582912;
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA1116 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode1116 = Long.hashCode(wceVar.T);
                            q2q q2qVarP1116 = wceVar.p();
                            o7l o7lVarF1116 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA1116, ik5.g);
                            h7z.f(wceVar, q2qVarP1116, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode1116), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF1116, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i21116 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i21116 & SyslogConstants.LOG_ALERT) | (i21116 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 196608;
                function9 = function3;
                i10 = i2 & 64;
                if (i10 != 0) {
                    if ((i & 1572864) == 0) {
                        if (wceVar.j(function4)) {
                            i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        if ((i & 12582912) == 0) {
                            if (wceVar.j(function5)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i14 = i14;
                            i15 = i3 | 100663296;
                        } else {
                            if ((i & 100663296) != 0) {
                                if (wceVar.j(function6)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i3 |= i16;
                            }
                            i15 = i3;
                        }
                        b2 = 1;
                        b3 = 0;
                        if ((i15 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i15 & 1, z)) {
                            if (i20 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            obj = qk5.a;
                            if (i4 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == obj) {
                                    objO5 = new ais((byte) 10);
                                    wceVar.R0(objO5);
                                }
                                function16 = (Function1) objO5;
                            } else {
                                function16 = function7;
                            }
                            if (i6 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == obj) {
                                    objO4 = new ais((byte) 11);
                                    wceVar.R0(objO4);
                                }
                                function17 = (Function1) objO4;
                            } else {
                                function17 = function8;
                            }
                            if (i8 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == obj) {
                                    objO3 = new ais((byte) 12);
                                    wceVar.R0(objO3);
                                }
                                function18 = (Function1) objO3;
                            } else {
                                function18 = function9;
                            }
                            if (i10 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == obj) {
                                    objO2 = new lws(b3);
                                    wceVar.R0(objO2);
                                }
                                function19 = (Function0) objO2;
                            } else {
                                function19 = function4;
                            }
                            if (i12 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == obj) {
                                    objO1 = new lws(b2);
                                    wceVar.R0(objO1);
                                }
                                function20 = (Function0) objO1;
                            } else {
                                function20 = function5;
                            }
                            if (i14 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == obj) {
                                    objO0 = new ais((byte) 14);
                                    wceVar.R0(objO0);
                                }
                                function21 = (Function1) objO0;
                            } else {
                                function21 = function6;
                            }
                            rwsVar = vwsVar2.d;
                            if (!list.isEmpty()) {
                                wceVar.F0(1351337326);
                                i17 = i15 >> 6;
                                x05 x05VarA1117 = v05.a(al6.d, jy9.o, wceVar, 0);
                                int iHashCode1117 = Long.hashCode(wceVar.T);
                                q2q q2qVarP1117 = wceVar.p();
                                o7l o7lVarF1117 = e78.F(wceVar, o7lVar4);
                                jk5.j0.getClass();
                                function22 = ik5.b;
                                wceVar.J0();
                                if (wceVar.S) {
                                    wceVar.o(function22);
                                } else {
                                    wceVar.U0();
                                }
                                h7z.f(wceVar, x05VarA1117, ik5.g);
                                h7z.f(wceVar, q2qVarP1117, ik5.f);
                                h7z.b(wceVar, Integer.valueOf(iHashCode1117), ik5.j);
                                h7z.e(wceVar, ik5.k);
                                h7z.f(wceVar, o7lVarF1117, ik5.d);
                                if (vwsVar2.c) {
                                    wceVar.F0(2052827271);
                                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                    i18 = 0;
                                    wceVar.w(false);
                                } else {
                                    i18 = 0;
                                    wceVar.F0(2052892619);
                                    wceVar.w(false);
                                }
                                int i21117 = i15 >> 15;
                                y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i21117 & SyslogConstants.LOG_ALERT) | (i21117 & 896));
                                wceVar.F0(620420459);
                                it = list.iterator();
                                z2 = i18;
                                while (true) {
                                    if (it.hasNext()) {
                                        wceVar.w(z2);
                                        if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                            wceVar.F0(2053663340);
                                            wceVar.w(z2);
                                            function23 = function0;
                                        } else {
                                            wceVar.F0(2053663341);
                                            function23 = function0;
                                            x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                            wceVar.w(z2);
                                        }
                                        wceVar.w(true);
                                        wceVar.w(z2);
                                        break;
                                    }
                                    next = it.next();
                                    i19 = i18 + 1;
                                    if (i18 >= 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                    vwsVar2 = vwsVar;
                                    i18 = i19;
                                    it = it;
                                }
                            } else {
                                wceVar.F0(1352363674);
                                wceVar.w(false);
                            }
                            function15 = function21;
                            function10 = function19;
                            function14 = function20;
                            function13 = function18;
                            function12 = function17;
                            function11 = function16;
                            o7lVar3 = o7lVar4;
                        } else {
                            wceVar.w0();
                            function10 = function4;
                            o7lVar3 = o7lVar2;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function5;
                            function15 = function6;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                        }
                    }
                    i3 |= 12582912;
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA1118 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode1118 = Long.hashCode(wceVar.T);
                            q2q q2qVarP1118 = wceVar.p();
                            o7l o7lVarF1118 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA1118, ik5.g);
                            h7z.f(wceVar, q2qVarP1118, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode1118), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF1118, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i21118 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i21118 & SyslogConstants.LOG_ALERT) | (i21118 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 1572864;
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (wceVar.j(function5)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA1119 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode1119 = Long.hashCode(wceVar.T);
                            q2q q2qVarP1119 = wceVar.p();
                            o7l o7lVarF1119 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA1119, ik5.g);
                            h7z.f(wceVar, q2qVarP1119, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode1119), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF1119, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i21119 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i21119 & SyslogConstants.LOG_ALERT) | (i21119 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 12582912;
                i14 = i2 & 256;
                if (i14 != 0) {
                    i14 = i14;
                    i15 = i3 | 100663296;
                } else {
                    if ((i & 100663296) != 0) {
                        if (wceVar.j(function6)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i3 |= i16;
                    }
                    i15 = i3;
                }
                b2 = 1;
                b3 = 0;
                if ((i15 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i15 & 1, z)) {
                    if (i20 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    obj = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == obj) {
                            objO5 = new ais((byte) 10);
                            wceVar.R0(objO5);
                        }
                        function16 = (Function1) objO5;
                    } else {
                        function16 = function7;
                    }
                    if (i6 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == obj) {
                            objO4 = new ais((byte) 11);
                            wceVar.R0(objO4);
                        }
                        function17 = (Function1) objO4;
                    } else {
                        function17 = function8;
                    }
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == obj) {
                            objO3 = new ais((byte) 12);
                            wceVar.R0(objO3);
                        }
                        function18 = (Function1) objO3;
                    } else {
                        function18 = function9;
                    }
                    if (i10 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == obj) {
                            objO2 = new lws(b3);
                            wceVar.R0(objO2);
                        }
                        function19 = (Function0) objO2;
                    } else {
                        function19 = function4;
                    }
                    if (i12 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == obj) {
                            objO1 = new lws(b2);
                            wceVar.R0(objO1);
                        }
                        function20 = (Function0) objO1;
                    } else {
                        function20 = function5;
                    }
                    if (i14 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == obj) {
                            objO0 = new ais((byte) 14);
                            wceVar.R0(objO0);
                        }
                        function21 = (Function1) objO0;
                    } else {
                        function21 = function6;
                    }
                    rwsVar = vwsVar2.d;
                    if (!list.isEmpty()) {
                        wceVar.F0(1351337326);
                        i17 = i15 >> 6;
                        x05 x05VarA11110 = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode11110 = Long.hashCode(wceVar.T);
                        q2q q2qVarP11110 = wceVar.p();
                        o7l o7lVarF11110 = e78.F(wceVar, o7lVar4);
                        jk5.j0.getClass();
                        function22 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(function22);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, x05VarA11110, ik5.g);
                        h7z.f(wceVar, q2qVarP11110, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode11110), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF11110, ik5.d);
                        if (vwsVar2.c) {
                            wceVar.F0(2052827271);
                            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                            i18 = 0;
                            wceVar.w(false);
                        } else {
                            i18 = 0;
                            wceVar.F0(2052892619);
                            wceVar.w(false);
                        }
                        int i211110 = i15 >> 15;
                        y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i211110 & SyslogConstants.LOG_ALERT) | (i211110 & 896));
                        wceVar.F0(620420459);
                        it = list.iterator();
                        z2 = i18;
                        while (true) {
                            if (it.hasNext()) {
                                wceVar.w(z2);
                                if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                    wceVar.F0(2053663340);
                                    wceVar.w(z2);
                                    function23 = function0;
                                } else {
                                    wceVar.F0(2053663341);
                                    function23 = function0;
                                    x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                    wceVar.w(z2);
                                }
                                wceVar.w(true);
                                wceVar.w(z2);
                                break;
                            }
                            next = it.next();
                            i19 = i18 + 1;
                            if (i18 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                            vwsVar2 = vwsVar;
                            i18 = i19;
                            it = it;
                        }
                    } else {
                        wceVar.F0(1352363674);
                        wceVar.w(false);
                    }
                    function15 = function21;
                    function10 = function19;
                    function14 = function20;
                    function13 = function18;
                    function12 = function17;
                    function11 = function16;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    function10 = function4;
                    o7lVar3 = o7lVar2;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function5;
                    function15 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                }
            }
            i3 |= 24576;
            function8 = function2;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    function9 = function3;
                    if (wceVar.j(function9)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    if ((i & 1572864) == 0) {
                        if (wceVar.j(function4)) {
                            i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        if ((i & 12582912) == 0) {
                            if (wceVar.j(function5)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i14 = i14;
                            i15 = i3 | 100663296;
                        } else {
                            if ((i & 100663296) != 0) {
                                if (wceVar.j(function6)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i3 |= i16;
                            }
                            i15 = i3;
                        }
                        b2 = 1;
                        b3 = 0;
                        if ((i15 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i15 & 1, z)) {
                            if (i20 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            obj = qk5.a;
                            if (i4 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == obj) {
                                    objO5 = new ais((byte) 10);
                                    wceVar.R0(objO5);
                                }
                                function16 = (Function1) objO5;
                            } else {
                                function16 = function7;
                            }
                            if (i6 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == obj) {
                                    objO4 = new ais((byte) 11);
                                    wceVar.R0(objO4);
                                }
                                function17 = (Function1) objO4;
                            } else {
                                function17 = function8;
                            }
                            if (i8 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == obj) {
                                    objO3 = new ais((byte) 12);
                                    wceVar.R0(objO3);
                                }
                                function18 = (Function1) objO3;
                            } else {
                                function18 = function9;
                            }
                            if (i10 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == obj) {
                                    objO2 = new lws(b3);
                                    wceVar.R0(objO2);
                                }
                                function19 = (Function0) objO2;
                            } else {
                                function19 = function4;
                            }
                            if (i12 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == obj) {
                                    objO1 = new lws(b2);
                                    wceVar.R0(objO1);
                                }
                                function20 = (Function0) objO1;
                            } else {
                                function20 = function5;
                            }
                            if (i14 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == obj) {
                                    objO0 = new ais((byte) 14);
                                    wceVar.R0(objO0);
                                }
                                function21 = (Function1) objO0;
                            } else {
                                function21 = function6;
                            }
                            rwsVar = vwsVar2.d;
                            if (!list.isEmpty()) {
                                wceVar.F0(1351337326);
                                i17 = i15 >> 6;
                                x05 x05VarA11111 = v05.a(al6.d, jy9.o, wceVar, 0);
                                int iHashCode11111 = Long.hashCode(wceVar.T);
                                q2q q2qVarP11111 = wceVar.p();
                                o7l o7lVarF11111 = e78.F(wceVar, o7lVar4);
                                jk5.j0.getClass();
                                function22 = ik5.b;
                                wceVar.J0();
                                if (wceVar.S) {
                                    wceVar.o(function22);
                                } else {
                                    wceVar.U0();
                                }
                                h7z.f(wceVar, x05VarA11111, ik5.g);
                                h7z.f(wceVar, q2qVarP11111, ik5.f);
                                h7z.b(wceVar, Integer.valueOf(iHashCode11111), ik5.j);
                                h7z.e(wceVar, ik5.k);
                                h7z.f(wceVar, o7lVarF11111, ik5.d);
                                if (vwsVar2.c) {
                                    wceVar.F0(2052827271);
                                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                    i18 = 0;
                                    wceVar.w(false);
                                } else {
                                    i18 = 0;
                                    wceVar.F0(2052892619);
                                    wceVar.w(false);
                                }
                                int i211111 = i15 >> 15;
                                y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i211111 & SyslogConstants.LOG_ALERT) | (i211111 & 896));
                                wceVar.F0(620420459);
                                it = list.iterator();
                                z2 = i18;
                                while (true) {
                                    if (it.hasNext()) {
                                        wceVar.w(z2);
                                        if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                            wceVar.F0(2053663340);
                                            wceVar.w(z2);
                                            function23 = function0;
                                        } else {
                                            wceVar.F0(2053663341);
                                            function23 = function0;
                                            x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                            wceVar.w(z2);
                                        }
                                        wceVar.w(true);
                                        wceVar.w(z2);
                                        break;
                                    }
                                    next = it.next();
                                    i19 = i18 + 1;
                                    if (i18 >= 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                    vwsVar2 = vwsVar;
                                    i18 = i19;
                                    it = it;
                                }
                            } else {
                                wceVar.F0(1352363674);
                                wceVar.w(false);
                            }
                            function15 = function21;
                            function10 = function19;
                            function14 = function20;
                            function13 = function18;
                            function12 = function17;
                            function11 = function16;
                            o7lVar3 = o7lVar4;
                        } else {
                            wceVar.w0();
                            function10 = function4;
                            o7lVar3 = o7lVar2;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function5;
                            function15 = function6;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                        }
                    }
                    i3 |= 12582912;
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA11112 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode11112 = Long.hashCode(wceVar.T);
                            q2q q2qVarP11112 = wceVar.p();
                            o7l o7lVarF11112 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA11112, ik5.g);
                            h7z.f(wceVar, q2qVarP11112, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode11112), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF11112, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i211112 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i211112 & SyslogConstants.LOG_ALERT) | (i211112 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 1572864;
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (wceVar.j(function5)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA11113 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode11113 = Long.hashCode(wceVar.T);
                            q2q q2qVarP11113 = wceVar.p();
                            o7l o7lVarF11113 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA11113, ik5.g);
                            h7z.f(wceVar, q2qVarP11113, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode11113), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF11113, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i211113 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i211113 & SyslogConstants.LOG_ALERT) | (i211113 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 12582912;
                i14 = i2 & 256;
                if (i14 != 0) {
                    i14 = i14;
                    i15 = i3 | 100663296;
                } else {
                    if ((i & 100663296) != 0) {
                        if (wceVar.j(function6)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i3 |= i16;
                    }
                    i15 = i3;
                }
                b2 = 1;
                b3 = 0;
                if ((i15 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i15 & 1, z)) {
                    if (i20 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    obj = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == obj) {
                            objO5 = new ais((byte) 10);
                            wceVar.R0(objO5);
                        }
                        function16 = (Function1) objO5;
                    } else {
                        function16 = function7;
                    }
                    if (i6 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == obj) {
                            objO4 = new ais((byte) 11);
                            wceVar.R0(objO4);
                        }
                        function17 = (Function1) objO4;
                    } else {
                        function17 = function8;
                    }
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == obj) {
                            objO3 = new ais((byte) 12);
                            wceVar.R0(objO3);
                        }
                        function18 = (Function1) objO3;
                    } else {
                        function18 = function9;
                    }
                    if (i10 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == obj) {
                            objO2 = new lws(b3);
                            wceVar.R0(objO2);
                        }
                        function19 = (Function0) objO2;
                    } else {
                        function19 = function4;
                    }
                    if (i12 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == obj) {
                            objO1 = new lws(b2);
                            wceVar.R0(objO1);
                        }
                        function20 = (Function0) objO1;
                    } else {
                        function20 = function5;
                    }
                    if (i14 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == obj) {
                            objO0 = new ais((byte) 14);
                            wceVar.R0(objO0);
                        }
                        function21 = (Function1) objO0;
                    } else {
                        function21 = function6;
                    }
                    rwsVar = vwsVar2.d;
                    if (!list.isEmpty()) {
                        wceVar.F0(1351337326);
                        i17 = i15 >> 6;
                        x05 x05VarA11114 = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode11114 = Long.hashCode(wceVar.T);
                        q2q q2qVarP11114 = wceVar.p();
                        o7l o7lVarF11114 = e78.F(wceVar, o7lVar4);
                        jk5.j0.getClass();
                        function22 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(function22);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, x05VarA11114, ik5.g);
                        h7z.f(wceVar, q2qVarP11114, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode11114), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF11114, ik5.d);
                        if (vwsVar2.c) {
                            wceVar.F0(2052827271);
                            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                            i18 = 0;
                            wceVar.w(false);
                        } else {
                            i18 = 0;
                            wceVar.F0(2052892619);
                            wceVar.w(false);
                        }
                        int i211114 = i15 >> 15;
                        y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i211114 & SyslogConstants.LOG_ALERT) | (i211114 & 896));
                        wceVar.F0(620420459);
                        it = list.iterator();
                        z2 = i18;
                        while (true) {
                            if (it.hasNext()) {
                                wceVar.w(z2);
                                if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                    wceVar.F0(2053663340);
                                    wceVar.w(z2);
                                    function23 = function0;
                                } else {
                                    wceVar.F0(2053663341);
                                    function23 = function0;
                                    x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                    wceVar.w(z2);
                                }
                                wceVar.w(true);
                                wceVar.w(z2);
                                break;
                            }
                            next = it.next();
                            i19 = i18 + 1;
                            if (i18 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                            vwsVar2 = vwsVar;
                            i18 = i19;
                            it = it;
                        }
                    } else {
                        wceVar.F0(1352363674);
                        wceVar.w(false);
                    }
                    function15 = function21;
                    function10 = function19;
                    function14 = function20;
                    function13 = function18;
                    function12 = function17;
                    function11 = function16;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    function10 = function4;
                    o7lVar3 = o7lVar2;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function5;
                    function15 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                }
            }
            i3 |= 196608;
            function9 = function3;
            i10 = i2 & 64;
            if (i10 != 0) {
                if ((i & 1572864) == 0) {
                    if (wceVar.j(function4)) {
                        i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (wceVar.j(function5)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA11115 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode11115 = Long.hashCode(wceVar.T);
                            q2q q2qVarP11115 = wceVar.p();
                            o7l o7lVarF11115 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA11115, ik5.g);
                            h7z.f(wceVar, q2qVarP11115, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode11115), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF11115, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i211115 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i211115 & SyslogConstants.LOG_ALERT) | (i211115 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 12582912;
                i14 = i2 & 256;
                if (i14 != 0) {
                    i14 = i14;
                    i15 = i3 | 100663296;
                } else {
                    if ((i & 100663296) != 0) {
                        if (wceVar.j(function6)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i3 |= i16;
                    }
                    i15 = i3;
                }
                b2 = 1;
                b3 = 0;
                if ((i15 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i15 & 1, z)) {
                    if (i20 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    obj = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == obj) {
                            objO5 = new ais((byte) 10);
                            wceVar.R0(objO5);
                        }
                        function16 = (Function1) objO5;
                    } else {
                        function16 = function7;
                    }
                    if (i6 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == obj) {
                            objO4 = new ais((byte) 11);
                            wceVar.R0(objO4);
                        }
                        function17 = (Function1) objO4;
                    } else {
                        function17 = function8;
                    }
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == obj) {
                            objO3 = new ais((byte) 12);
                            wceVar.R0(objO3);
                        }
                        function18 = (Function1) objO3;
                    } else {
                        function18 = function9;
                    }
                    if (i10 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == obj) {
                            objO2 = new lws(b3);
                            wceVar.R0(objO2);
                        }
                        function19 = (Function0) objO2;
                    } else {
                        function19 = function4;
                    }
                    if (i12 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == obj) {
                            objO1 = new lws(b2);
                            wceVar.R0(objO1);
                        }
                        function20 = (Function0) objO1;
                    } else {
                        function20 = function5;
                    }
                    if (i14 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == obj) {
                            objO0 = new ais((byte) 14);
                            wceVar.R0(objO0);
                        }
                        function21 = (Function1) objO0;
                    } else {
                        function21 = function6;
                    }
                    rwsVar = vwsVar2.d;
                    if (!list.isEmpty()) {
                        wceVar.F0(1351337326);
                        i17 = i15 >> 6;
                        x05 x05VarA11116 = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode11116 = Long.hashCode(wceVar.T);
                        q2q q2qVarP11116 = wceVar.p();
                        o7l o7lVarF11116 = e78.F(wceVar, o7lVar4);
                        jk5.j0.getClass();
                        function22 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(function22);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, x05VarA11116, ik5.g);
                        h7z.f(wceVar, q2qVarP11116, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode11116), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF11116, ik5.d);
                        if (vwsVar2.c) {
                            wceVar.F0(2052827271);
                            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                            i18 = 0;
                            wceVar.w(false);
                        } else {
                            i18 = 0;
                            wceVar.F0(2052892619);
                            wceVar.w(false);
                        }
                        int i211116 = i15 >> 15;
                        y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i211116 & SyslogConstants.LOG_ALERT) | (i211116 & 896));
                        wceVar.F0(620420459);
                        it = list.iterator();
                        z2 = i18;
                        while (true) {
                            if (it.hasNext()) {
                                wceVar.w(z2);
                                if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                    wceVar.F0(2053663340);
                                    wceVar.w(z2);
                                    function23 = function0;
                                } else {
                                    wceVar.F0(2053663341);
                                    function23 = function0;
                                    x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                    wceVar.w(z2);
                                }
                                wceVar.w(true);
                                wceVar.w(z2);
                                break;
                            }
                            next = it.next();
                            i19 = i18 + 1;
                            if (i18 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                            vwsVar2 = vwsVar;
                            i18 = i19;
                            it = it;
                        }
                    } else {
                        wceVar.F0(1352363674);
                        wceVar.w(false);
                    }
                    function15 = function21;
                    function10 = function19;
                    function14 = function20;
                    function13 = function18;
                    function12 = function17;
                    function11 = function16;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    function10 = function4;
                    o7lVar3 = o7lVar2;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function5;
                    function15 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                }
            }
            i3 |= 1572864;
            i12 = i2 & 128;
            if (i12 != 0) {
                if ((i & 12582912) == 0) {
                    if (wceVar.j(function5)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 256;
                if (i14 != 0) {
                    i14 = i14;
                    i15 = i3 | 100663296;
                } else {
                    if ((i & 100663296) != 0) {
                        if (wceVar.j(function6)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i3 |= i16;
                    }
                    i15 = i3;
                }
                b2 = 1;
                b3 = 0;
                if ((i15 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i15 & 1, z)) {
                    if (i20 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    obj = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == obj) {
                            objO5 = new ais((byte) 10);
                            wceVar.R0(objO5);
                        }
                        function16 = (Function1) objO5;
                    } else {
                        function16 = function7;
                    }
                    if (i6 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == obj) {
                            objO4 = new ais((byte) 11);
                            wceVar.R0(objO4);
                        }
                        function17 = (Function1) objO4;
                    } else {
                        function17 = function8;
                    }
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == obj) {
                            objO3 = new ais((byte) 12);
                            wceVar.R0(objO3);
                        }
                        function18 = (Function1) objO3;
                    } else {
                        function18 = function9;
                    }
                    if (i10 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == obj) {
                            objO2 = new lws(b3);
                            wceVar.R0(objO2);
                        }
                        function19 = (Function0) objO2;
                    } else {
                        function19 = function4;
                    }
                    if (i12 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == obj) {
                            objO1 = new lws(b2);
                            wceVar.R0(objO1);
                        }
                        function20 = (Function0) objO1;
                    } else {
                        function20 = function5;
                    }
                    if (i14 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == obj) {
                            objO0 = new ais((byte) 14);
                            wceVar.R0(objO0);
                        }
                        function21 = (Function1) objO0;
                    } else {
                        function21 = function6;
                    }
                    rwsVar = vwsVar2.d;
                    if (!list.isEmpty()) {
                        wceVar.F0(1351337326);
                        i17 = i15 >> 6;
                        x05 x05VarA11117 = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode11117 = Long.hashCode(wceVar.T);
                        q2q q2qVarP11117 = wceVar.p();
                        o7l o7lVarF11117 = e78.F(wceVar, o7lVar4);
                        jk5.j0.getClass();
                        function22 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(function22);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, x05VarA11117, ik5.g);
                        h7z.f(wceVar, q2qVarP11117, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode11117), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF11117, ik5.d);
                        if (vwsVar2.c) {
                            wceVar.F0(2052827271);
                            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                            i18 = 0;
                            wceVar.w(false);
                        } else {
                            i18 = 0;
                            wceVar.F0(2052892619);
                            wceVar.w(false);
                        }
                        int i211117 = i15 >> 15;
                        y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i211117 & SyslogConstants.LOG_ALERT) | (i211117 & 896));
                        wceVar.F0(620420459);
                        it = list.iterator();
                        z2 = i18;
                        while (true) {
                            if (it.hasNext()) {
                                wceVar.w(z2);
                                if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                    wceVar.F0(2053663340);
                                    wceVar.w(z2);
                                    function23 = function0;
                                } else {
                                    wceVar.F0(2053663341);
                                    function23 = function0;
                                    x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                    wceVar.w(z2);
                                }
                                wceVar.w(true);
                                wceVar.w(z2);
                                break;
                            }
                            next = it.next();
                            i19 = i18 + 1;
                            if (i18 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                            vwsVar2 = vwsVar;
                            i18 = i19;
                            it = it;
                        }
                    } else {
                        wceVar.F0(1352363674);
                        wceVar.w(false);
                    }
                    function15 = function21;
                    function10 = function19;
                    function14 = function20;
                    function13 = function18;
                    function12 = function17;
                    function11 = function16;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    function10 = function4;
                    o7lVar3 = o7lVar2;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function5;
                    function15 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                }
            }
            i3 |= 12582912;
            i14 = i2 & 256;
            if (i14 != 0) {
                i14 = i14;
                i15 = i3 | 100663296;
            } else {
                if ((i & 100663296) != 0) {
                    if (wceVar.j(function6)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i3 |= i16;
                }
                i15 = i3;
            }
            b2 = 1;
            b3 = 0;
            if ((i15 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i15 & 1, z)) {
                if (i20 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                obj = qk5.a;
                if (i4 != 0) {
                    objO5 = wceVar.o0();
                    if (objO5 == obj) {
                        objO5 = new ais((byte) 10);
                        wceVar.R0(objO5);
                    }
                    function16 = (Function1) objO5;
                } else {
                    function16 = function7;
                }
                if (i6 != 0) {
                    objO4 = wceVar.o0();
                    if (objO4 == obj) {
                        objO4 = new ais((byte) 11);
                        wceVar.R0(objO4);
                    }
                    function17 = (Function1) objO4;
                } else {
                    function17 = function8;
                }
                if (i8 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == obj) {
                        objO3 = new ais((byte) 12);
                        wceVar.R0(objO3);
                    }
                    function18 = (Function1) objO3;
                } else {
                    function18 = function9;
                }
                if (i10 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == obj) {
                        objO2 = new lws(b3);
                        wceVar.R0(objO2);
                    }
                    function19 = (Function0) objO2;
                } else {
                    function19 = function4;
                }
                if (i12 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == obj) {
                        objO1 = new lws(b2);
                        wceVar.R0(objO1);
                    }
                    function20 = (Function0) objO1;
                } else {
                    function20 = function5;
                }
                if (i14 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == obj) {
                        objO0 = new ais((byte) 14);
                        wceVar.R0(objO0);
                    }
                    function21 = (Function1) objO0;
                } else {
                    function21 = function6;
                }
                rwsVar = vwsVar2.d;
                if (!list.isEmpty()) {
                    wceVar.F0(1351337326);
                    i17 = i15 >> 6;
                    x05 x05VarA11118 = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode11118 = Long.hashCode(wceVar.T);
                    q2q q2qVarP11118 = wceVar.p();
                    o7l o7lVarF11118 = e78.F(wceVar, o7lVar4);
                    jk5.j0.getClass();
                    function22 = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(function22);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA11118, ik5.g);
                    h7z.f(wceVar, q2qVarP11118, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode11118), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF11118, ik5.d);
                    if (vwsVar2.c) {
                        wceVar.F0(2052827271);
                        jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                        i18 = 0;
                        wceVar.w(false);
                    } else {
                        i18 = 0;
                        wceVar.F0(2052892619);
                        wceVar.w(false);
                    }
                    int i211118 = i15 >> 15;
                    y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i211118 & SyslogConstants.LOG_ALERT) | (i211118 & 896));
                    wceVar.F0(620420459);
                    it = list.iterator();
                    z2 = i18;
                    while (true) {
                        if (it.hasNext()) {
                            wceVar.w(z2);
                            if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                wceVar.F0(2053663340);
                                wceVar.w(z2);
                                function23 = function0;
                            } else {
                                wceVar.F0(2053663341);
                                function23 = function0;
                                x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                wceVar.w(z2);
                            }
                            wceVar.w(true);
                            wceVar.w(z2);
                            break;
                        }
                        next = it.next();
                        i19 = i18 + 1;
                        if (i18 >= 0) {
                            iz4.p();
                            throw null;
                        }
                        v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                        vwsVar2 = vwsVar;
                        i18 = i19;
                        it = it;
                    }
                } else {
                    wceVar.F0(1352363674);
                    wceVar.w(false);
                }
                function15 = function21;
                function10 = function19;
                function14 = function20;
                function13 = function18;
                function12 = function17;
                function11 = function16;
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                function10 = function4;
                o7lVar3 = o7lVar2;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function5;
                function15 = function6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
            }
        }
        i3 |= 3072;
        function7 = function1;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                function8 = function2;
                if (wceVar.j(function8)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    function9 = function3;
                    if (wceVar.j(function9)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    if ((i & 1572864) == 0) {
                        if (wceVar.j(function4)) {
                            i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        if ((i & 12582912) == 0) {
                            if (wceVar.j(function5)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i14 = i14;
                            i15 = i3 | 100663296;
                        } else {
                            if ((i & 100663296) != 0) {
                                if (wceVar.j(function6)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i3 |= i16;
                            }
                            i15 = i3;
                        }
                        b2 = 1;
                        b3 = 0;
                        if ((i15 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i15 & 1, z)) {
                            if (i20 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            obj = qk5.a;
                            if (i4 != 0) {
                                objO5 = wceVar.o0();
                                if (objO5 == obj) {
                                    objO5 = new ais((byte) 10);
                                    wceVar.R0(objO5);
                                }
                                function16 = (Function1) objO5;
                            } else {
                                function16 = function7;
                            }
                            if (i6 != 0) {
                                objO4 = wceVar.o0();
                                if (objO4 == obj) {
                                    objO4 = new ais((byte) 11);
                                    wceVar.R0(objO4);
                                }
                                function17 = (Function1) objO4;
                            } else {
                                function17 = function8;
                            }
                            if (i8 != 0) {
                                objO3 = wceVar.o0();
                                if (objO3 == obj) {
                                    objO3 = new ais((byte) 12);
                                    wceVar.R0(objO3);
                                }
                                function18 = (Function1) objO3;
                            } else {
                                function18 = function9;
                            }
                            if (i10 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == obj) {
                                    objO2 = new lws(b3);
                                    wceVar.R0(objO2);
                                }
                                function19 = (Function0) objO2;
                            } else {
                                function19 = function4;
                            }
                            if (i12 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == obj) {
                                    objO1 = new lws(b2);
                                    wceVar.R0(objO1);
                                }
                                function20 = (Function0) objO1;
                            } else {
                                function20 = function5;
                            }
                            if (i14 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == obj) {
                                    objO0 = new ais((byte) 14);
                                    wceVar.R0(objO0);
                                }
                                function21 = (Function1) objO0;
                            } else {
                                function21 = function6;
                            }
                            rwsVar = vwsVar2.d;
                            if (!list.isEmpty()) {
                                wceVar.F0(1351337326);
                                i17 = i15 >> 6;
                                x05 x05VarA11119 = v05.a(al6.d, jy9.o, wceVar, 0);
                                int iHashCode11119 = Long.hashCode(wceVar.T);
                                q2q q2qVarP11119 = wceVar.p();
                                o7l o7lVarF11119 = e78.F(wceVar, o7lVar4);
                                jk5.j0.getClass();
                                function22 = ik5.b;
                                wceVar.J0();
                                if (wceVar.S) {
                                    wceVar.o(function22);
                                } else {
                                    wceVar.U0();
                                }
                                h7z.f(wceVar, x05VarA11119, ik5.g);
                                h7z.f(wceVar, q2qVarP11119, ik5.f);
                                h7z.b(wceVar, Integer.valueOf(iHashCode11119), ik5.j);
                                h7z.e(wceVar, ik5.k);
                                h7z.f(wceVar, o7lVarF11119, ik5.d);
                                if (vwsVar2.c) {
                                    wceVar.F0(2052827271);
                                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                    i18 = 0;
                                    wceVar.w(false);
                                } else {
                                    i18 = 0;
                                    wceVar.F0(2052892619);
                                    wceVar.w(false);
                                }
                                int i211119 = i15 >> 15;
                                y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i211119 & SyslogConstants.LOG_ALERT) | (i211119 & 896));
                                wceVar.F0(620420459);
                                it = list.iterator();
                                z2 = i18;
                                while (true) {
                                    if (it.hasNext()) {
                                        wceVar.w(z2);
                                        if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                            wceVar.F0(2053663340);
                                            wceVar.w(z2);
                                            function23 = function0;
                                        } else {
                                            wceVar.F0(2053663341);
                                            function23 = function0;
                                            x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                            wceVar.w(z2);
                                        }
                                        wceVar.w(true);
                                        wceVar.w(z2);
                                        break;
                                    }
                                    next = it.next();
                                    i19 = i18 + 1;
                                    if (i18 >= 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                    vwsVar2 = vwsVar;
                                    i18 = i19;
                                    it = it;
                                }
                            } else {
                                wceVar.F0(1352363674);
                                wceVar.w(false);
                            }
                            function15 = function21;
                            function10 = function19;
                            function14 = function20;
                            function13 = function18;
                            function12 = function17;
                            function11 = function16;
                            o7lVar3 = o7lVar4;
                        } else {
                            wceVar.w0();
                            function10 = function4;
                            o7lVar3 = o7lVar2;
                            function11 = function7;
                            function12 = function8;
                            function13 = function9;
                            function14 = function5;
                            function15 = function6;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                        }
                    }
                    i3 |= 12582912;
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA111110 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode111110 = Long.hashCode(wceVar.T);
                            q2q q2qVarP111110 = wceVar.p();
                            o7l o7lVarF111110 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA111110, ik5.g);
                            h7z.f(wceVar, q2qVarP111110, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode111110), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF111110, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i2111110 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2111110 & SyslogConstants.LOG_ALERT) | (i2111110 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 1572864;
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (wceVar.j(function5)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA111111 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode111111 = Long.hashCode(wceVar.T);
                            q2q q2qVarP111111 = wceVar.p();
                            o7l o7lVarF111111 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA111111, ik5.g);
                            h7z.f(wceVar, q2qVarP111111, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode111111), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF111111, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i2111111 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2111111 & SyslogConstants.LOG_ALERT) | (i2111111 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 12582912;
                i14 = i2 & 256;
                if (i14 != 0) {
                    i14 = i14;
                    i15 = i3 | 100663296;
                } else {
                    if ((i & 100663296) != 0) {
                        if (wceVar.j(function6)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i3 |= i16;
                    }
                    i15 = i3;
                }
                b2 = 1;
                b3 = 0;
                if ((i15 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i15 & 1, z)) {
                    if (i20 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    obj = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == obj) {
                            objO5 = new ais((byte) 10);
                            wceVar.R0(objO5);
                        }
                        function16 = (Function1) objO5;
                    } else {
                        function16 = function7;
                    }
                    if (i6 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == obj) {
                            objO4 = new ais((byte) 11);
                            wceVar.R0(objO4);
                        }
                        function17 = (Function1) objO4;
                    } else {
                        function17 = function8;
                    }
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == obj) {
                            objO3 = new ais((byte) 12);
                            wceVar.R0(objO3);
                        }
                        function18 = (Function1) objO3;
                    } else {
                        function18 = function9;
                    }
                    if (i10 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == obj) {
                            objO2 = new lws(b3);
                            wceVar.R0(objO2);
                        }
                        function19 = (Function0) objO2;
                    } else {
                        function19 = function4;
                    }
                    if (i12 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == obj) {
                            objO1 = new lws(b2);
                            wceVar.R0(objO1);
                        }
                        function20 = (Function0) objO1;
                    } else {
                        function20 = function5;
                    }
                    if (i14 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == obj) {
                            objO0 = new ais((byte) 14);
                            wceVar.R0(objO0);
                        }
                        function21 = (Function1) objO0;
                    } else {
                        function21 = function6;
                    }
                    rwsVar = vwsVar2.d;
                    if (!list.isEmpty()) {
                        wceVar.F0(1351337326);
                        i17 = i15 >> 6;
                        x05 x05VarA111112 = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode111112 = Long.hashCode(wceVar.T);
                        q2q q2qVarP111112 = wceVar.p();
                        o7l o7lVarF111112 = e78.F(wceVar, o7lVar4);
                        jk5.j0.getClass();
                        function22 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(function22);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, x05VarA111112, ik5.g);
                        h7z.f(wceVar, q2qVarP111112, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode111112), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF111112, ik5.d);
                        if (vwsVar2.c) {
                            wceVar.F0(2052827271);
                            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                            i18 = 0;
                            wceVar.w(false);
                        } else {
                            i18 = 0;
                            wceVar.F0(2052892619);
                            wceVar.w(false);
                        }
                        int i2111112 = i15 >> 15;
                        y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2111112 & SyslogConstants.LOG_ALERT) | (i2111112 & 896));
                        wceVar.F0(620420459);
                        it = list.iterator();
                        z2 = i18;
                        while (true) {
                            if (it.hasNext()) {
                                wceVar.w(z2);
                                if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                    wceVar.F0(2053663340);
                                    wceVar.w(z2);
                                    function23 = function0;
                                } else {
                                    wceVar.F0(2053663341);
                                    function23 = function0;
                                    x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                    wceVar.w(z2);
                                }
                                wceVar.w(true);
                                wceVar.w(z2);
                                break;
                            }
                            next = it.next();
                            i19 = i18 + 1;
                            if (i18 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                            vwsVar2 = vwsVar;
                            i18 = i19;
                            it = it;
                        }
                    } else {
                        wceVar.F0(1352363674);
                        wceVar.w(false);
                    }
                    function15 = function21;
                    function10 = function19;
                    function14 = function20;
                    function13 = function18;
                    function12 = function17;
                    function11 = function16;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    function10 = function4;
                    o7lVar3 = o7lVar2;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function5;
                    function15 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                }
            }
            i3 |= 196608;
            function9 = function3;
            i10 = i2 & 64;
            if (i10 != 0) {
                if ((i & 1572864) == 0) {
                    if (wceVar.j(function4)) {
                        i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (wceVar.j(function5)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA111113 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode111113 = Long.hashCode(wceVar.T);
                            q2q q2qVarP111113 = wceVar.p();
                            o7l o7lVarF111113 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA111113, ik5.g);
                            h7z.f(wceVar, q2qVarP111113, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode111113), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF111113, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i2111113 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2111113 & SyslogConstants.LOG_ALERT) | (i2111113 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 12582912;
                i14 = i2 & 256;
                if (i14 != 0) {
                    i14 = i14;
                    i15 = i3 | 100663296;
                } else {
                    if ((i & 100663296) != 0) {
                        if (wceVar.j(function6)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i3 |= i16;
                    }
                    i15 = i3;
                }
                b2 = 1;
                b3 = 0;
                if ((i15 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i15 & 1, z)) {
                    if (i20 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    obj = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == obj) {
                            objO5 = new ais((byte) 10);
                            wceVar.R0(objO5);
                        }
                        function16 = (Function1) objO5;
                    } else {
                        function16 = function7;
                    }
                    if (i6 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == obj) {
                            objO4 = new ais((byte) 11);
                            wceVar.R0(objO4);
                        }
                        function17 = (Function1) objO4;
                    } else {
                        function17 = function8;
                    }
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == obj) {
                            objO3 = new ais((byte) 12);
                            wceVar.R0(objO3);
                        }
                        function18 = (Function1) objO3;
                    } else {
                        function18 = function9;
                    }
                    if (i10 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == obj) {
                            objO2 = new lws(b3);
                            wceVar.R0(objO2);
                        }
                        function19 = (Function0) objO2;
                    } else {
                        function19 = function4;
                    }
                    if (i12 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == obj) {
                            objO1 = new lws(b2);
                            wceVar.R0(objO1);
                        }
                        function20 = (Function0) objO1;
                    } else {
                        function20 = function5;
                    }
                    if (i14 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == obj) {
                            objO0 = new ais((byte) 14);
                            wceVar.R0(objO0);
                        }
                        function21 = (Function1) objO0;
                    } else {
                        function21 = function6;
                    }
                    rwsVar = vwsVar2.d;
                    if (!list.isEmpty()) {
                        wceVar.F0(1351337326);
                        i17 = i15 >> 6;
                        x05 x05VarA111114 = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode111114 = Long.hashCode(wceVar.T);
                        q2q q2qVarP111114 = wceVar.p();
                        o7l o7lVarF111114 = e78.F(wceVar, o7lVar4);
                        jk5.j0.getClass();
                        function22 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(function22);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, x05VarA111114, ik5.g);
                        h7z.f(wceVar, q2qVarP111114, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode111114), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF111114, ik5.d);
                        if (vwsVar2.c) {
                            wceVar.F0(2052827271);
                            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                            i18 = 0;
                            wceVar.w(false);
                        } else {
                            i18 = 0;
                            wceVar.F0(2052892619);
                            wceVar.w(false);
                        }
                        int i2111114 = i15 >> 15;
                        y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2111114 & SyslogConstants.LOG_ALERT) | (i2111114 & 896));
                        wceVar.F0(620420459);
                        it = list.iterator();
                        z2 = i18;
                        while (true) {
                            if (it.hasNext()) {
                                wceVar.w(z2);
                                if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                    wceVar.F0(2053663340);
                                    wceVar.w(z2);
                                    function23 = function0;
                                } else {
                                    wceVar.F0(2053663341);
                                    function23 = function0;
                                    x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                    wceVar.w(z2);
                                }
                                wceVar.w(true);
                                wceVar.w(z2);
                                break;
                            }
                            next = it.next();
                            i19 = i18 + 1;
                            if (i18 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                            vwsVar2 = vwsVar;
                            i18 = i19;
                            it = it;
                        }
                    } else {
                        wceVar.F0(1352363674);
                        wceVar.w(false);
                    }
                    function15 = function21;
                    function10 = function19;
                    function14 = function20;
                    function13 = function18;
                    function12 = function17;
                    function11 = function16;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    function10 = function4;
                    o7lVar3 = o7lVar2;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function5;
                    function15 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                }
            }
            i3 |= 1572864;
            i12 = i2 & 128;
            if (i12 != 0) {
                if ((i & 12582912) == 0) {
                    if (wceVar.j(function5)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 256;
                if (i14 != 0) {
                    i14 = i14;
                    i15 = i3 | 100663296;
                } else {
                    if ((i & 100663296) != 0) {
                        if (wceVar.j(function6)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i3 |= i16;
                    }
                    i15 = i3;
                }
                b2 = 1;
                b3 = 0;
                if ((i15 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i15 & 1, z)) {
                    if (i20 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    obj = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == obj) {
                            objO5 = new ais((byte) 10);
                            wceVar.R0(objO5);
                        }
                        function16 = (Function1) objO5;
                    } else {
                        function16 = function7;
                    }
                    if (i6 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == obj) {
                            objO4 = new ais((byte) 11);
                            wceVar.R0(objO4);
                        }
                        function17 = (Function1) objO4;
                    } else {
                        function17 = function8;
                    }
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == obj) {
                            objO3 = new ais((byte) 12);
                            wceVar.R0(objO3);
                        }
                        function18 = (Function1) objO3;
                    } else {
                        function18 = function9;
                    }
                    if (i10 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == obj) {
                            objO2 = new lws(b3);
                            wceVar.R0(objO2);
                        }
                        function19 = (Function0) objO2;
                    } else {
                        function19 = function4;
                    }
                    if (i12 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == obj) {
                            objO1 = new lws(b2);
                            wceVar.R0(objO1);
                        }
                        function20 = (Function0) objO1;
                    } else {
                        function20 = function5;
                    }
                    if (i14 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == obj) {
                            objO0 = new ais((byte) 14);
                            wceVar.R0(objO0);
                        }
                        function21 = (Function1) objO0;
                    } else {
                        function21 = function6;
                    }
                    rwsVar = vwsVar2.d;
                    if (!list.isEmpty()) {
                        wceVar.F0(1351337326);
                        i17 = i15 >> 6;
                        x05 x05VarA111115 = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode111115 = Long.hashCode(wceVar.T);
                        q2q q2qVarP111115 = wceVar.p();
                        o7l o7lVarF111115 = e78.F(wceVar, o7lVar4);
                        jk5.j0.getClass();
                        function22 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(function22);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, x05VarA111115, ik5.g);
                        h7z.f(wceVar, q2qVarP111115, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode111115), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF111115, ik5.d);
                        if (vwsVar2.c) {
                            wceVar.F0(2052827271);
                            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                            i18 = 0;
                            wceVar.w(false);
                        } else {
                            i18 = 0;
                            wceVar.F0(2052892619);
                            wceVar.w(false);
                        }
                        int i2111115 = i15 >> 15;
                        y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2111115 & SyslogConstants.LOG_ALERT) | (i2111115 & 896));
                        wceVar.F0(620420459);
                        it = list.iterator();
                        z2 = i18;
                        while (true) {
                            if (it.hasNext()) {
                                wceVar.w(z2);
                                if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                    wceVar.F0(2053663340);
                                    wceVar.w(z2);
                                    function23 = function0;
                                } else {
                                    wceVar.F0(2053663341);
                                    function23 = function0;
                                    x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                    wceVar.w(z2);
                                }
                                wceVar.w(true);
                                wceVar.w(z2);
                                break;
                            }
                            next = it.next();
                            i19 = i18 + 1;
                            if (i18 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                            vwsVar2 = vwsVar;
                            i18 = i19;
                            it = it;
                        }
                    } else {
                        wceVar.F0(1352363674);
                        wceVar.w(false);
                    }
                    function15 = function21;
                    function10 = function19;
                    function14 = function20;
                    function13 = function18;
                    function12 = function17;
                    function11 = function16;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    function10 = function4;
                    o7lVar3 = o7lVar2;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function5;
                    function15 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                }
            }
            i3 |= 12582912;
            i14 = i2 & 256;
            if (i14 != 0) {
                i14 = i14;
                i15 = i3 | 100663296;
            } else {
                if ((i & 100663296) != 0) {
                    if (wceVar.j(function6)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i3 |= i16;
                }
                i15 = i3;
            }
            b2 = 1;
            b3 = 0;
            if ((i15 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i15 & 1, z)) {
                if (i20 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                obj = qk5.a;
                if (i4 != 0) {
                    objO5 = wceVar.o0();
                    if (objO5 == obj) {
                        objO5 = new ais((byte) 10);
                        wceVar.R0(objO5);
                    }
                    function16 = (Function1) objO5;
                } else {
                    function16 = function7;
                }
                if (i6 != 0) {
                    objO4 = wceVar.o0();
                    if (objO4 == obj) {
                        objO4 = new ais((byte) 11);
                        wceVar.R0(objO4);
                    }
                    function17 = (Function1) objO4;
                } else {
                    function17 = function8;
                }
                if (i8 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == obj) {
                        objO3 = new ais((byte) 12);
                        wceVar.R0(objO3);
                    }
                    function18 = (Function1) objO3;
                } else {
                    function18 = function9;
                }
                if (i10 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == obj) {
                        objO2 = new lws(b3);
                        wceVar.R0(objO2);
                    }
                    function19 = (Function0) objO2;
                } else {
                    function19 = function4;
                }
                if (i12 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == obj) {
                        objO1 = new lws(b2);
                        wceVar.R0(objO1);
                    }
                    function20 = (Function0) objO1;
                } else {
                    function20 = function5;
                }
                if (i14 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == obj) {
                        objO0 = new ais((byte) 14);
                        wceVar.R0(objO0);
                    }
                    function21 = (Function1) objO0;
                } else {
                    function21 = function6;
                }
                rwsVar = vwsVar2.d;
                if (!list.isEmpty()) {
                    wceVar.F0(1351337326);
                    i17 = i15 >> 6;
                    x05 x05VarA111116 = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode111116 = Long.hashCode(wceVar.T);
                    q2q q2qVarP111116 = wceVar.p();
                    o7l o7lVarF111116 = e78.F(wceVar, o7lVar4);
                    jk5.j0.getClass();
                    function22 = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(function22);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA111116, ik5.g);
                    h7z.f(wceVar, q2qVarP111116, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode111116), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF111116, ik5.d);
                    if (vwsVar2.c) {
                        wceVar.F0(2052827271);
                        jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                        i18 = 0;
                        wceVar.w(false);
                    } else {
                        i18 = 0;
                        wceVar.F0(2052892619);
                        wceVar.w(false);
                    }
                    int i2111116 = i15 >> 15;
                    y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2111116 & SyslogConstants.LOG_ALERT) | (i2111116 & 896));
                    wceVar.F0(620420459);
                    it = list.iterator();
                    z2 = i18;
                    while (true) {
                        if (it.hasNext()) {
                            wceVar.w(z2);
                            if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                wceVar.F0(2053663340);
                                wceVar.w(z2);
                                function23 = function0;
                            } else {
                                wceVar.F0(2053663341);
                                function23 = function0;
                                x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                wceVar.w(z2);
                            }
                            wceVar.w(true);
                            wceVar.w(z2);
                            break;
                        }
                        next = it.next();
                        i19 = i18 + 1;
                        if (i18 >= 0) {
                            iz4.p();
                            throw null;
                        }
                        v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                        vwsVar2 = vwsVar;
                        i18 = i19;
                        it = it;
                    }
                } else {
                    wceVar.F0(1352363674);
                    wceVar.w(false);
                }
                function15 = function21;
                function10 = function19;
                function14 = function20;
                function13 = function18;
                function12 = function17;
                function11 = function16;
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                function10 = function4;
                o7lVar3 = o7lVar2;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function5;
                function15 = function6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
            }
        }
        i3 |= 24576;
        function8 = function2;
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((196608 & i) == 0) {
                function9 = function3;
                if (wceVar.j(function9)) {
                    i9 = 131072;
                } else {
                    i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i9;
            }
            i10 = i2 & 64;
            if (i10 != 0) {
                if ((i & 1572864) == 0) {
                    if (wceVar.j(function4)) {
                        i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    if ((i & 12582912) == 0) {
                        if (wceVar.j(function5)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i14 = i14;
                        i15 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) != 0) {
                            if (wceVar.j(function6)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i3 |= i16;
                        }
                        i15 = i3;
                    }
                    b2 = 1;
                    b3 = 0;
                    if ((i15 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i15 & 1, z)) {
                        if (i20 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        obj = qk5.a;
                        if (i4 != 0) {
                            objO5 = wceVar.o0();
                            if (objO5 == obj) {
                                objO5 = new ais((byte) 10);
                                wceVar.R0(objO5);
                            }
                            function16 = (Function1) objO5;
                        } else {
                            function16 = function7;
                        }
                        if (i6 != 0) {
                            objO4 = wceVar.o0();
                            if (objO4 == obj) {
                                objO4 = new ais((byte) 11);
                                wceVar.R0(objO4);
                            }
                            function17 = (Function1) objO4;
                        } else {
                            function17 = function8;
                        }
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == obj) {
                                objO3 = new ais((byte) 12);
                                wceVar.R0(objO3);
                            }
                            function18 = (Function1) objO3;
                        } else {
                            function18 = function9;
                        }
                        if (i10 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == obj) {
                                objO2 = new lws(b3);
                                wceVar.R0(objO2);
                            }
                            function19 = (Function0) objO2;
                        } else {
                            function19 = function4;
                        }
                        if (i12 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == obj) {
                                objO1 = new lws(b2);
                                wceVar.R0(objO1);
                            }
                            function20 = (Function0) objO1;
                        } else {
                            function20 = function5;
                        }
                        if (i14 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == obj) {
                                objO0 = new ais((byte) 14);
                                wceVar.R0(objO0);
                            }
                            function21 = (Function1) objO0;
                        } else {
                            function21 = function6;
                        }
                        rwsVar = vwsVar2.d;
                        if (!list.isEmpty()) {
                            wceVar.F0(1351337326);
                            i17 = i15 >> 6;
                            x05 x05VarA111117 = v05.a(al6.d, jy9.o, wceVar, 0);
                            int iHashCode111117 = Long.hashCode(wceVar.T);
                            q2q q2qVarP111117 = wceVar.p();
                            o7l o7lVarF111117 = e78.F(wceVar, o7lVar4);
                            jk5.j0.getClass();
                            function22 = ik5.b;
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(function22);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, x05VarA111117, ik5.g);
                            h7z.f(wceVar, q2qVarP111117, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode111117), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF111117, ik5.d);
                            if (vwsVar2.c) {
                                wceVar.F0(2052827271);
                                jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                                i18 = 0;
                                wceVar.w(false);
                            } else {
                                i18 = 0;
                                wceVar.F0(2052892619);
                                wceVar.w(false);
                            }
                            int i2111117 = i15 >> 15;
                            y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2111117 & SyslogConstants.LOG_ALERT) | (i2111117 & 896));
                            wceVar.F0(620420459);
                            it = list.iterator();
                            z2 = i18;
                            while (true) {
                                if (it.hasNext()) {
                                    wceVar.w(z2);
                                    if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                        wceVar.F0(2053663340);
                                        wceVar.w(z2);
                                        function23 = function0;
                                    } else {
                                        wceVar.F0(2053663341);
                                        function23 = function0;
                                        x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                        wceVar.w(z2);
                                    }
                                    wceVar.w(true);
                                    wceVar.w(z2);
                                    break;
                                }
                                next = it.next();
                                i19 = i18 + 1;
                                if (i18 >= 0) {
                                    iz4.p();
                                    throw null;
                                }
                                v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                                vwsVar2 = vwsVar;
                                i18 = i19;
                                it = it;
                            }
                        } else {
                            wceVar.F0(1352363674);
                            wceVar.w(false);
                        }
                        function15 = function21;
                        function10 = function19;
                        function14 = function20;
                        function13 = function18;
                        function12 = function17;
                        function11 = function16;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        function10 = function4;
                        o7lVar3 = o7lVar2;
                        function11 = function7;
                        function12 = function8;
                        function13 = function9;
                        function14 = function5;
                        function15 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                    }
                }
                i3 |= 12582912;
                i14 = i2 & 256;
                if (i14 != 0) {
                    i14 = i14;
                    i15 = i3 | 100663296;
                } else {
                    if ((i & 100663296) != 0) {
                        if (wceVar.j(function6)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i3 |= i16;
                    }
                    i15 = i3;
                }
                b2 = 1;
                b3 = 0;
                if ((i15 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i15 & 1, z)) {
                    if (i20 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    obj = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == obj) {
                            objO5 = new ais((byte) 10);
                            wceVar.R0(objO5);
                        }
                        function16 = (Function1) objO5;
                    } else {
                        function16 = function7;
                    }
                    if (i6 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == obj) {
                            objO4 = new ais((byte) 11);
                            wceVar.R0(objO4);
                        }
                        function17 = (Function1) objO4;
                    } else {
                        function17 = function8;
                    }
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == obj) {
                            objO3 = new ais((byte) 12);
                            wceVar.R0(objO3);
                        }
                        function18 = (Function1) objO3;
                    } else {
                        function18 = function9;
                    }
                    if (i10 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == obj) {
                            objO2 = new lws(b3);
                            wceVar.R0(objO2);
                        }
                        function19 = (Function0) objO2;
                    } else {
                        function19 = function4;
                    }
                    if (i12 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == obj) {
                            objO1 = new lws(b2);
                            wceVar.R0(objO1);
                        }
                        function20 = (Function0) objO1;
                    } else {
                        function20 = function5;
                    }
                    if (i14 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == obj) {
                            objO0 = new ais((byte) 14);
                            wceVar.R0(objO0);
                        }
                        function21 = (Function1) objO0;
                    } else {
                        function21 = function6;
                    }
                    rwsVar = vwsVar2.d;
                    if (!list.isEmpty()) {
                        wceVar.F0(1351337326);
                        i17 = i15 >> 6;
                        x05 x05VarA111118 = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode111118 = Long.hashCode(wceVar.T);
                        q2q q2qVarP111118 = wceVar.p();
                        o7l o7lVarF111118 = e78.F(wceVar, o7lVar4);
                        jk5.j0.getClass();
                        function22 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(function22);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, x05VarA111118, ik5.g);
                        h7z.f(wceVar, q2qVarP111118, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode111118), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF111118, ik5.d);
                        if (vwsVar2.c) {
                            wceVar.F0(2052827271);
                            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                            i18 = 0;
                            wceVar.w(false);
                        } else {
                            i18 = 0;
                            wceVar.F0(2052892619);
                            wceVar.w(false);
                        }
                        int i2111118 = i15 >> 15;
                        y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2111118 & SyslogConstants.LOG_ALERT) | (i2111118 & 896));
                        wceVar.F0(620420459);
                        it = list.iterator();
                        z2 = i18;
                        while (true) {
                            if (it.hasNext()) {
                                wceVar.w(z2);
                                if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                    wceVar.F0(2053663340);
                                    wceVar.w(z2);
                                    function23 = function0;
                                } else {
                                    wceVar.F0(2053663341);
                                    function23 = function0;
                                    x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                    wceVar.w(z2);
                                }
                                wceVar.w(true);
                                wceVar.w(z2);
                                break;
                            }
                            next = it.next();
                            i19 = i18 + 1;
                            if (i18 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                            vwsVar2 = vwsVar;
                            i18 = i19;
                            it = it;
                        }
                    } else {
                        wceVar.F0(1352363674);
                        wceVar.w(false);
                    }
                    function15 = function21;
                    function10 = function19;
                    function14 = function20;
                    function13 = function18;
                    function12 = function17;
                    function11 = function16;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    function10 = function4;
                    o7lVar3 = o7lVar2;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function5;
                    function15 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                }
            }
            i3 |= 1572864;
            i12 = i2 & 128;
            if (i12 != 0) {
                if ((i & 12582912) == 0) {
                    if (wceVar.j(function5)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 256;
                if (i14 != 0) {
                    i14 = i14;
                    i15 = i3 | 100663296;
                } else {
                    if ((i & 100663296) != 0) {
                        if (wceVar.j(function6)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i3 |= i16;
                    }
                    i15 = i3;
                }
                b2 = 1;
                b3 = 0;
                if ((i15 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i15 & 1, z)) {
                    if (i20 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    obj = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == obj) {
                            objO5 = new ais((byte) 10);
                            wceVar.R0(objO5);
                        }
                        function16 = (Function1) objO5;
                    } else {
                        function16 = function7;
                    }
                    if (i6 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == obj) {
                            objO4 = new ais((byte) 11);
                            wceVar.R0(objO4);
                        }
                        function17 = (Function1) objO4;
                    } else {
                        function17 = function8;
                    }
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == obj) {
                            objO3 = new ais((byte) 12);
                            wceVar.R0(objO3);
                        }
                        function18 = (Function1) objO3;
                    } else {
                        function18 = function9;
                    }
                    if (i10 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == obj) {
                            objO2 = new lws(b3);
                            wceVar.R0(objO2);
                        }
                        function19 = (Function0) objO2;
                    } else {
                        function19 = function4;
                    }
                    if (i12 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == obj) {
                            objO1 = new lws(b2);
                            wceVar.R0(objO1);
                        }
                        function20 = (Function0) objO1;
                    } else {
                        function20 = function5;
                    }
                    if (i14 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == obj) {
                            objO0 = new ais((byte) 14);
                            wceVar.R0(objO0);
                        }
                        function21 = (Function1) objO0;
                    } else {
                        function21 = function6;
                    }
                    rwsVar = vwsVar2.d;
                    if (!list.isEmpty()) {
                        wceVar.F0(1351337326);
                        i17 = i15 >> 6;
                        x05 x05VarA111119 = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode111119 = Long.hashCode(wceVar.T);
                        q2q q2qVarP111119 = wceVar.p();
                        o7l o7lVarF111119 = e78.F(wceVar, o7lVar4);
                        jk5.j0.getClass();
                        function22 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(function22);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, x05VarA111119, ik5.g);
                        h7z.f(wceVar, q2qVarP111119, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode111119), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF111119, ik5.d);
                        if (vwsVar2.c) {
                            wceVar.F0(2052827271);
                            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                            i18 = 0;
                            wceVar.w(false);
                        } else {
                            i18 = 0;
                            wceVar.F0(2052892619);
                            wceVar.w(false);
                        }
                        int i2111119 = i15 >> 15;
                        y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i2111119 & SyslogConstants.LOG_ALERT) | (i2111119 & 896));
                        wceVar.F0(620420459);
                        it = list.iterator();
                        z2 = i18;
                        while (true) {
                            if (it.hasNext()) {
                                wceVar.w(z2);
                                if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                    wceVar.F0(2053663340);
                                    wceVar.w(z2);
                                    function23 = function0;
                                } else {
                                    wceVar.F0(2053663341);
                                    function23 = function0;
                                    x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                    wceVar.w(z2);
                                }
                                wceVar.w(true);
                                wceVar.w(z2);
                                break;
                            }
                            next = it.next();
                            i19 = i18 + 1;
                            if (i18 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                            vwsVar2 = vwsVar;
                            i18 = i19;
                            it = it;
                        }
                    } else {
                        wceVar.F0(1352363674);
                        wceVar.w(false);
                    }
                    function15 = function21;
                    function10 = function19;
                    function14 = function20;
                    function13 = function18;
                    function12 = function17;
                    function11 = function16;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    function10 = function4;
                    o7lVar3 = o7lVar2;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function5;
                    function15 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                }
            }
            i3 |= 12582912;
            i14 = i2 & 256;
            if (i14 != 0) {
                i14 = i14;
                i15 = i3 | 100663296;
            } else {
                if ((i & 100663296) != 0) {
                    if (wceVar.j(function6)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i3 |= i16;
                }
                i15 = i3;
            }
            b2 = 1;
            b3 = 0;
            if ((i15 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i15 & 1, z)) {
                if (i20 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                obj = qk5.a;
                if (i4 != 0) {
                    objO5 = wceVar.o0();
                    if (objO5 == obj) {
                        objO5 = new ais((byte) 10);
                        wceVar.R0(objO5);
                    }
                    function16 = (Function1) objO5;
                } else {
                    function16 = function7;
                }
                if (i6 != 0) {
                    objO4 = wceVar.o0();
                    if (objO4 == obj) {
                        objO4 = new ais((byte) 11);
                        wceVar.R0(objO4);
                    }
                    function17 = (Function1) objO4;
                } else {
                    function17 = function8;
                }
                if (i8 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == obj) {
                        objO3 = new ais((byte) 12);
                        wceVar.R0(objO3);
                    }
                    function18 = (Function1) objO3;
                } else {
                    function18 = function9;
                }
                if (i10 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == obj) {
                        objO2 = new lws(b3);
                        wceVar.R0(objO2);
                    }
                    function19 = (Function0) objO2;
                } else {
                    function19 = function4;
                }
                if (i12 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == obj) {
                        objO1 = new lws(b2);
                        wceVar.R0(objO1);
                    }
                    function20 = (Function0) objO1;
                } else {
                    function20 = function5;
                }
                if (i14 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == obj) {
                        objO0 = new ais((byte) 14);
                        wceVar.R0(objO0);
                    }
                    function21 = (Function1) objO0;
                } else {
                    function21 = function6;
                }
                rwsVar = vwsVar2.d;
                if (!list.isEmpty()) {
                    wceVar.F0(1351337326);
                    i17 = i15 >> 6;
                    x05 x05VarA1111110 = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode1111110 = Long.hashCode(wceVar.T);
                    q2q q2qVarP1111110 = wceVar.p();
                    o7l o7lVarF1111110 = e78.F(wceVar, o7lVar4);
                    jk5.j0.getClass();
                    function22 = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(function22);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA1111110, ik5.g);
                    h7z.f(wceVar, q2qVarP1111110, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode1111110), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF1111110, ik5.d);
                    if (vwsVar2.c) {
                        wceVar.F0(2052827271);
                        jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                        i18 = 0;
                        wceVar.w(false);
                    } else {
                        i18 = 0;
                        wceVar.F0(2052892619);
                        wceVar.w(false);
                    }
                    int i21111110 = i15 >> 15;
                    y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i21111110 & SyslogConstants.LOG_ALERT) | (i21111110 & 896));
                    wceVar.F0(620420459);
                    it = list.iterator();
                    z2 = i18;
                    while (true) {
                        if (it.hasNext()) {
                            wceVar.w(z2);
                            if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                wceVar.F0(2053663340);
                                wceVar.w(z2);
                                function23 = function0;
                            } else {
                                wceVar.F0(2053663341);
                                function23 = function0;
                                x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                wceVar.w(z2);
                            }
                            wceVar.w(true);
                            wceVar.w(z2);
                            break;
                        }
                        next = it.next();
                        i19 = i18 + 1;
                        if (i18 >= 0) {
                            iz4.p();
                            throw null;
                        }
                        v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                        vwsVar2 = vwsVar;
                        i18 = i19;
                        it = it;
                    }
                } else {
                    wceVar.F0(1352363674);
                    wceVar.w(false);
                }
                function15 = function21;
                function10 = function19;
                function14 = function20;
                function13 = function18;
                function12 = function17;
                function11 = function16;
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                function10 = function4;
                o7lVar3 = o7lVar2;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function5;
                function15 = function6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
            }
        }
        i3 |= 196608;
        function9 = function3;
        i10 = i2 & 64;
        if (i10 != 0) {
            if ((i & 1572864) == 0) {
                if (wceVar.j(function4)) {
                    i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            i12 = i2 & 128;
            if (i12 != 0) {
                if ((i & 12582912) == 0) {
                    if (wceVar.j(function5)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 256;
                if (i14 != 0) {
                    i14 = i14;
                    i15 = i3 | 100663296;
                } else {
                    if ((i & 100663296) != 0) {
                        if (wceVar.j(function6)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i3 |= i16;
                    }
                    i15 = i3;
                }
                b2 = 1;
                b3 = 0;
                if ((i15 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i15 & 1, z)) {
                    if (i20 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    obj = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar.o0();
                        if (objO5 == obj) {
                            objO5 = new ais((byte) 10);
                            wceVar.R0(objO5);
                        }
                        function16 = (Function1) objO5;
                    } else {
                        function16 = function7;
                    }
                    if (i6 != 0) {
                        objO4 = wceVar.o0();
                        if (objO4 == obj) {
                            objO4 = new ais((byte) 11);
                            wceVar.R0(objO4);
                        }
                        function17 = (Function1) objO4;
                    } else {
                        function17 = function8;
                    }
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == obj) {
                            objO3 = new ais((byte) 12);
                            wceVar.R0(objO3);
                        }
                        function18 = (Function1) objO3;
                    } else {
                        function18 = function9;
                    }
                    if (i10 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == obj) {
                            objO2 = new lws(b3);
                            wceVar.R0(objO2);
                        }
                        function19 = (Function0) objO2;
                    } else {
                        function19 = function4;
                    }
                    if (i12 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == obj) {
                            objO1 = new lws(b2);
                            wceVar.R0(objO1);
                        }
                        function20 = (Function0) objO1;
                    } else {
                        function20 = function5;
                    }
                    if (i14 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == obj) {
                            objO0 = new ais((byte) 14);
                            wceVar.R0(objO0);
                        }
                        function21 = (Function1) objO0;
                    } else {
                        function21 = function6;
                    }
                    rwsVar = vwsVar2.d;
                    if (!list.isEmpty()) {
                        wceVar.F0(1351337326);
                        i17 = i15 >> 6;
                        x05 x05VarA1111111 = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode1111111 = Long.hashCode(wceVar.T);
                        q2q q2qVarP1111111 = wceVar.p();
                        o7l o7lVarF1111111 = e78.F(wceVar, o7lVar4);
                        jk5.j0.getClass();
                        function22 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(function22);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, x05VarA1111111, ik5.g);
                        h7z.f(wceVar, q2qVarP1111111, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode1111111), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF1111111, ik5.d);
                        if (vwsVar2.c) {
                            wceVar.F0(2052827271);
                            jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                            i18 = 0;
                            wceVar.w(false);
                        } else {
                            i18 = 0;
                            wceVar.F0(2052892619);
                            wceVar.w(false);
                        }
                        int i21111111 = i15 >> 15;
                        y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i21111111 & SyslogConstants.LOG_ALERT) | (i21111111 & 896));
                        wceVar.F0(620420459);
                        it = list.iterator();
                        z2 = i18;
                        while (true) {
                            if (it.hasNext()) {
                                wceVar.w(z2);
                                if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                    wceVar.F0(2053663340);
                                    wceVar.w(z2);
                                    function23 = function0;
                                } else {
                                    wceVar.F0(2053663341);
                                    function23 = function0;
                                    x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                    wceVar.w(z2);
                                }
                                wceVar.w(true);
                                wceVar.w(z2);
                                break;
                            }
                            next = it.next();
                            i19 = i18 + 1;
                            if (i18 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                            vwsVar2 = vwsVar;
                            i18 = i19;
                            it = it;
                        }
                    } else {
                        wceVar.F0(1352363674);
                        wceVar.w(false);
                    }
                    function15 = function21;
                    function10 = function19;
                    function14 = function20;
                    function13 = function18;
                    function12 = function17;
                    function11 = function16;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    function10 = function4;
                    o7lVar3 = o7lVar2;
                    function11 = function7;
                    function12 = function8;
                    function13 = function9;
                    function14 = function5;
                    function15 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
                }
            }
            i3 |= 12582912;
            i14 = i2 & 256;
            if (i14 != 0) {
                i14 = i14;
                i15 = i3 | 100663296;
            } else {
                if ((i & 100663296) != 0) {
                    if (wceVar.j(function6)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i3 |= i16;
                }
                i15 = i3;
            }
            b2 = 1;
            b3 = 0;
            if ((i15 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i15 & 1, z)) {
                if (i20 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                obj = qk5.a;
                if (i4 != 0) {
                    objO5 = wceVar.o0();
                    if (objO5 == obj) {
                        objO5 = new ais((byte) 10);
                        wceVar.R0(objO5);
                    }
                    function16 = (Function1) objO5;
                } else {
                    function16 = function7;
                }
                if (i6 != 0) {
                    objO4 = wceVar.o0();
                    if (objO4 == obj) {
                        objO4 = new ais((byte) 11);
                        wceVar.R0(objO4);
                    }
                    function17 = (Function1) objO4;
                } else {
                    function17 = function8;
                }
                if (i8 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == obj) {
                        objO3 = new ais((byte) 12);
                        wceVar.R0(objO3);
                    }
                    function18 = (Function1) objO3;
                } else {
                    function18 = function9;
                }
                if (i10 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == obj) {
                        objO2 = new lws(b3);
                        wceVar.R0(objO2);
                    }
                    function19 = (Function0) objO2;
                } else {
                    function19 = function4;
                }
                if (i12 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == obj) {
                        objO1 = new lws(b2);
                        wceVar.R0(objO1);
                    }
                    function20 = (Function0) objO1;
                } else {
                    function20 = function5;
                }
                if (i14 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == obj) {
                        objO0 = new ais((byte) 14);
                        wceVar.R0(objO0);
                    }
                    function21 = (Function1) objO0;
                } else {
                    function21 = function6;
                }
                rwsVar = vwsVar2.d;
                if (!list.isEmpty()) {
                    wceVar.F0(1351337326);
                    i17 = i15 >> 6;
                    x05 x05VarA1111112 = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode1111112 = Long.hashCode(wceVar.T);
                    q2q q2qVarP1111112 = wceVar.p();
                    o7l o7lVarF1111112 = e78.F(wceVar, o7lVar4);
                    jk5.j0.getClass();
                    function22 = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(function22);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA1111112, ik5.g);
                    h7z.f(wceVar, q2qVarP1111112, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode1111112), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF1111112, ik5.d);
                    if (vwsVar2.c) {
                        wceVar.F0(2052827271);
                        jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                        i18 = 0;
                        wceVar.w(false);
                    } else {
                        i18 = 0;
                        wceVar.F0(2052892619);
                        wceVar.w(false);
                    }
                    int i21111112 = i15 >> 15;
                    y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i21111112 & SyslogConstants.LOG_ALERT) | (i21111112 & 896));
                    wceVar.F0(620420459);
                    it = list.iterator();
                    z2 = i18;
                    while (true) {
                        if (it.hasNext()) {
                            wceVar.w(z2);
                            if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                wceVar.F0(2053663340);
                                wceVar.w(z2);
                                function23 = function0;
                            } else {
                                wceVar.F0(2053663341);
                                function23 = function0;
                                x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                wceVar.w(z2);
                            }
                            wceVar.w(true);
                            wceVar.w(z2);
                            break;
                        }
                        next = it.next();
                        i19 = i18 + 1;
                        if (i18 >= 0) {
                            iz4.p();
                            throw null;
                        }
                        v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                        vwsVar2 = vwsVar;
                        i18 = i19;
                        it = it;
                    }
                } else {
                    wceVar.F0(1352363674);
                    wceVar.w(false);
                }
                function15 = function21;
                function10 = function19;
                function14 = function20;
                function13 = function18;
                function12 = function17;
                function11 = function16;
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                function10 = function4;
                o7lVar3 = o7lVar2;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function5;
                function15 = function6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
            }
        }
        i3 |= 1572864;
        i12 = i2 & 128;
        if (i12 != 0) {
            if ((i & 12582912) == 0) {
                if (wceVar.j(function5)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            i14 = i2 & 256;
            if (i14 != 0) {
                i14 = i14;
                i15 = i3 | 100663296;
            } else {
                if ((i & 100663296) != 0) {
                    if (wceVar.j(function6)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i3 |= i16;
                }
                i15 = i3;
            }
            b2 = 1;
            b3 = 0;
            if ((i15 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i15 & 1, z)) {
                if (i20 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                obj = qk5.a;
                if (i4 != 0) {
                    objO5 = wceVar.o0();
                    if (objO5 == obj) {
                        objO5 = new ais((byte) 10);
                        wceVar.R0(objO5);
                    }
                    function16 = (Function1) objO5;
                } else {
                    function16 = function7;
                }
                if (i6 != 0) {
                    objO4 = wceVar.o0();
                    if (objO4 == obj) {
                        objO4 = new ais((byte) 11);
                        wceVar.R0(objO4);
                    }
                    function17 = (Function1) objO4;
                } else {
                    function17 = function8;
                }
                if (i8 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == obj) {
                        objO3 = new ais((byte) 12);
                        wceVar.R0(objO3);
                    }
                    function18 = (Function1) objO3;
                } else {
                    function18 = function9;
                }
                if (i10 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == obj) {
                        objO2 = new lws(b3);
                        wceVar.R0(objO2);
                    }
                    function19 = (Function0) objO2;
                } else {
                    function19 = function4;
                }
                if (i12 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == obj) {
                        objO1 = new lws(b2);
                        wceVar.R0(objO1);
                    }
                    function20 = (Function0) objO1;
                } else {
                    function20 = function5;
                }
                if (i14 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == obj) {
                        objO0 = new ais((byte) 14);
                        wceVar.R0(objO0);
                    }
                    function21 = (Function1) objO0;
                } else {
                    function21 = function6;
                }
                rwsVar = vwsVar2.d;
                if (!list.isEmpty()) {
                    wceVar.F0(1351337326);
                    i17 = i15 >> 6;
                    x05 x05VarA1111113 = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode1111113 = Long.hashCode(wceVar.T);
                    q2q q2qVarP1111113 = wceVar.p();
                    o7l o7lVarF1111113 = e78.F(wceVar, o7lVar4);
                    jk5.j0.getClass();
                    function22 = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(function22);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA1111113, ik5.g);
                    h7z.f(wceVar, q2qVarP1111113, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode1111113), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF1111113, ik5.d);
                    if (vwsVar2.c) {
                        wceVar.F0(2052827271);
                        jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                        i18 = 0;
                        wceVar.w(false);
                    } else {
                        i18 = 0;
                        wceVar.F0(2052892619);
                        wceVar.w(false);
                    }
                    int i21111113 = i15 >> 15;
                    y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i21111113 & SyslogConstants.LOG_ALERT) | (i21111113 & 896));
                    wceVar.F0(620420459);
                    it = list.iterator();
                    z2 = i18;
                    while (true) {
                        if (it.hasNext()) {
                            wceVar.w(z2);
                            if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                                wceVar.F0(2053663340);
                                wceVar.w(z2);
                                function23 = function0;
                            } else {
                                wceVar.F0(2053663341);
                                function23 = function0;
                                x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                                wceVar.w(z2);
                            }
                            wceVar.w(true);
                            wceVar.w(z2);
                            break;
                        }
                        next = it.next();
                        i19 = i18 + 1;
                        if (i18 >= 0) {
                            iz4.p();
                            throw null;
                        }
                        v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                        vwsVar2 = vwsVar;
                        i18 = i19;
                        it = it;
                    }
                } else {
                    wceVar.F0(1352363674);
                    wceVar.w(false);
                }
                function15 = function21;
                function10 = function19;
                function14 = function20;
                function13 = function18;
                function12 = function17;
                function11 = function16;
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                function10 = function4;
                o7lVar3 = o7lVar2;
                function11 = function7;
                function12 = function8;
                function13 = function9;
                function14 = function5;
                function15 = function6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
            }
        }
        i3 |= 12582912;
        i14 = i2 & 256;
        if (i14 != 0) {
            i14 = i14;
            i15 = i3 | 100663296;
        } else {
            if ((i & 100663296) != 0) {
                if (wceVar.j(function6)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i3 |= i16;
            }
            i15 = i3;
        }
        b2 = 1;
        b3 = 0;
        if ((i15 & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i15 & 1, z)) {
            if (i20 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            obj = qk5.a;
            if (i4 != 0) {
                objO5 = wceVar.o0();
                if (objO5 == obj) {
                    objO5 = new ais((byte) 10);
                    wceVar.R0(objO5);
                }
                function16 = (Function1) objO5;
            } else {
                function16 = function7;
            }
            if (i6 != 0) {
                objO4 = wceVar.o0();
                if (objO4 == obj) {
                    objO4 = new ais((byte) 11);
                    wceVar.R0(objO4);
                }
                function17 = (Function1) objO4;
            } else {
                function17 = function8;
            }
            if (i8 != 0) {
                objO3 = wceVar.o0();
                if (objO3 == obj) {
                    objO3 = new ais((byte) 12);
                    wceVar.R0(objO3);
                }
                function18 = (Function1) objO3;
            } else {
                function18 = function9;
            }
            if (i10 != 0) {
                objO2 = wceVar.o0();
                if (objO2 == obj) {
                    objO2 = new lws(b3);
                    wceVar.R0(objO2);
                }
                function19 = (Function0) objO2;
            } else {
                function19 = function4;
            }
            if (i12 != 0) {
                objO1 = wceVar.o0();
                if (objO1 == obj) {
                    objO1 = new lws(b2);
                    wceVar.R0(objO1);
                }
                function20 = (Function0) objO1;
            } else {
                function20 = function5;
            }
            if (i14 != 0) {
                objO0 = wceVar.o0();
                if (objO0 == obj) {
                    objO0 = new ais((byte) 14);
                    wceVar.R0(objO0);
                }
                function21 = (Function1) objO0;
            } else {
                function21 = function6;
            }
            rwsVar = vwsVar2.d;
            if (!list.isEmpty()) {
                wceVar.F0(1351337326);
                i17 = i15 >> 6;
                x05 x05VarA1111114 = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode1111114 = Long.hashCode(wceVar.T);
                q2q q2qVarP1111114 = wceVar.p();
                o7l o7lVarF1111114 = e78.F(wceVar, o7lVar4);
                jk5.j0.getClass();
                function22 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(function22);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA1111114, ik5.g);
                h7z.f(wceVar, q2qVarP1111114, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode1111114), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF1111114, ik5.d);
                if (vwsVar2.c) {
                    wceVar.F0(2052827271);
                    jy9.t.C(null, null, 0.0f, wceVar, 0, 7);
                    i18 = 0;
                    wceVar.w(false);
                } else {
                    i18 = 0;
                    wceVar.F0(2052892619);
                    wceVar.w(false);
                }
                int i21111114 = i15 >> 15;
                y(vwsVar2, function19, function20, wceVar, (i15 & 14) | (i21111114 & SyslogConstants.LOG_ALERT) | (i21111114 & 896));
                wceVar.F0(620420459);
                it = list.iterator();
                z2 = i18;
                while (true) {
                    if (it.hasNext()) {
                        wceVar.w(z2);
                        if ((rwsVar instanceof pws ? (pws) rwsVar : null) == null) {
                            wceVar.F0(2053663340);
                            wceVar.w(z2);
                            function23 = function0;
                        } else {
                            wceVar.F0(2053663341);
                            function23 = function0;
                            x((pws) rwsVar, function23, wceVar, i15 & SyslogConstants.LOG_ALERT);
                            wceVar.w(z2);
                        }
                        wceVar.w(true);
                        wceVar.w(z2);
                        break;
                    }
                    next = it.next();
                    i19 = i18 + 1;
                    if (i18 >= 0) {
                        iz4.p();
                        throw null;
                    }
                    v(vwsVar2, i18, (uws) next, function16, function17, function18, function21, null, wceVar, (i17 & 3670016) | (i15 & 523278), 128);
                    vwsVar2 = vwsVar;
                    i18 = i19;
                    it = it;
                }
            } else {
                wceVar.F0(1352363674);
                wceVar.w(false);
            }
            function15 = function21;
            function10 = function19;
            function14 = function20;
            function13 = function18;
            function12 = function17;
            function11 = function16;
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            function10 = function4;
            o7lVar3 = o7lVar2;
            function11 = function7;
            function12 = function8;
            function13 = function9;
            function14 = function5;
            function15 = function6;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new uc9(vwsVar, function23, o7lVar3, function11, function12, function13, function10, function14, function15, i, i2);
        }
    }

    public static final void x(pws pwsVar, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(308548620);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(pwsVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2;
            jy9 jy9Var = jy9.r;
            cpy text = pwsVar.getText();
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            float f = y29.H;
            float f2 = y29.G;
            jy9Var.y(text, null, function0, ut3.J0(o7lVarE, f2, f, f2, 0.0f, 8), null, false, false, null, null, 0, 0, wceVar, ((i3 << 3) & 896) | 48, 4080);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(pwsVar, function0, i, (byte) 15);
        }
    }

    public static final void y(vws vwsVar, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1830105907);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(vwsVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function1) ? 256 : 128;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            e78.d(wceVar2, phw.g(l7lVar, 48.0f));
            vlf vlfVar = vlf.u;
            o7l o7lVarH0 = ut3.H0(l7lVar, y29.G, 0.0f, 2);
            boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new zik(function0, (byte) 12);
                wceVar2.R0(objO0);
            }
            o7l o7lVarL = oy2.L(o7lVarH0, true, 100, (Function1) objO0);
            boolean z2 = (i2 & 896) == 256;
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new zyp(function1, (byte) 17);
                wceVar2.R0(objO1);
            }
            wceVar = wceVar2;
            vlfVar.y(new bpy(R.string.poi_page_related_reviews), oy2.C(o7lVarL, null, (Function0) objO1), null, null, vwsVar.e, null, null, 0, 0, null, wceVar, 0, 0, 1004);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((Object) vwsVar, (Object) function0, (Object) function1, i, (byte) 29);
        }
    }

    public static final void z(tjt tjtVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-204586611);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tjtVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            bx9 bx9Var = t94.a;
            ss4 ss4Var = ss4.f;
            mx8 mx8Var = zfx.a;
            ss4Var.g(new pa4(ry8.d), phw.e(o7lVar, 1.0f), sjt.a, oa4.Ghost, null, null, szr.K(1989971989, wceVar, new xun(tjtVar, function0, (byte) 15)), wceVar, 12586368, SyslogConstants.LOG_ALERT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((byte) 1, i, o7lVar, (Object) tjtVar, (Object) function0);
        }
    }

    public HashMap o0() {
        HashMap map = new HashMap();
        map.put(0, 0L);
        map.put(1, 0L);
        return map;
    }

    public String toString() {
        switch (this.a) {
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(o0());
                    objectOutputStream.close();
                    return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                } catch (IOException unused) {
                    return null;
                }
            default:
                return super.toString();
        }
    }
}
