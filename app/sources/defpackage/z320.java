package defpackage;

import android.os.SystemClock;
import ch.qos.logback.classic.spi.CallerData;
import co.datadome.sdk.DataDomeWebView;
import com.alltrails.alltrails.R;
import com.alltrails.model.rpc.response.UserCollectionResponse;
import io.ktor.client.engine.UtilsKt;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.content.OutgoingContent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z320 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ z320(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        w820 w820VarB6;
        Object value2;
        w820 w820VarB7;
        jb jbVarO;
        cpy apyVar;
        String str;
        ll20 ll20Var;
        byte b = this.b;
        String str2 = "";
        byte b2 = 2;
        Object[] objArr = 0;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                a420 a420Var = (a420) obj2;
                tfj.i(((laz) obj3).d, "UserMotionMonitorImpl", d6e.j(a420Var.k, "Activity recognition updates registered at ", "ms interval"), null, 12);
                a420Var.i = Long.valueOf(SystemClock.elapsedRealtime());
                return Unit.a;
            case 1:
                v820 v820Var = (v820) obj3;
                th3 th3Var = (th3) obj2;
                za zaVar = (za) obj;
                zaVar.getClass();
                long j = v820Var.o;
                pdg pdgVar = v820Var.j;
                n030 n030Var = v820Var.i;
                kmu kmuVar = v820Var.e;
                b6x b6xVar = v820Var.c;
                tfg tfgVar = zaVar.g;
                int size = tfgVar.b.size();
                if (size != 0) {
                    if (size != 1) {
                        b6xVar.getClass();
                        e6x e6xVar = b6xVar.c;
                        do {
                            value2 = e6xVar.getValue();
                            ((w820) b6xVar.U4()).getClass();
                            w820VarB7 = v820Var.U4();
                            jbVarO = p9q.O(zaVar, n030Var.k(), pdgVar);
                            kmuVar.getClass();
                        } while (!e6xVar.k(value2, kmu.k(w820VarB7, jbVarO)));
                        v820Var.l.b(new g7x(zaVar.h, mt0.Achievements, Boolean.valueOf(v820Var.m.a.k.r(j)), String.valueOf(j)));
                    } else {
                        v820Var.C6(((n720) CollectionsKt.U(tfgVar)).c);
                    }
                    return Unit.a;
                }
                jb jbVarO2 = zaVar.a == ya.Other ? p9q.O(zaVar, n030Var.k(), pdgVar) : gb.a;
                b6xVar.getClass();
                e6x e6xVar2 = b6xVar.c;
                do {
                    value = e6xVar2.getValue();
                    ((w820) b6xVar.U4()).getClass();
                    w820VarB6 = v820Var.U4();
                    kmuVar.getClass();
                } while (!e6xVar2.k(value, kmu.k(w820VarB6, jbVarO2)));
                th3Var.c();
                return Unit.a;
            case 2:
                v820 v820Var2 = (v820) obj3;
                tgr tgrVar = (tgr) obj2;
                kmu kmuVar2 = v820Var2.e;
                w820 w820VarB8 = v820Var2.U4();
                int iOrdinal = tgrVar.a.ordinal();
                zfr zfrVar = tgrVar.e;
                DateTimeFormatter dateTimeFormatter = ggr.a;
                if (zfrVar instanceof wfr) {
                    apyVar = new bpy(R.string.progress_subtitle_all_option);
                } else if (zfrVar instanceof yfr) {
                    apyVar = dpy.f(String.valueOf(((yfr) zfrVar).a));
                } else {
                    if (!(zfrVar instanceof xfr)) {
                        k530.a();
                        return null;
                    }
                    LocalDate localDateH0 = s2j.h0(zfrVar);
                    if (localDateH0 != null && (str = ggr.a.format(localDateH0)) != null) {
                        str2 = str;
                    }
                    apyVar = new apy(str2);
                }
                ce8 ce8Var = new ce8(iOrdinal, apyVar);
                kmuVar2.getClass();
                w820VarB8.getClass();
                return w820.c(w820VarB8, null, null, null, ce8Var, false, 0, null, null, null, null, 1015);
            case 3:
                v820 v820Var3 = (v820) obj3;
                kmu kmuVar3 = v820Var3.e;
                w820 w820VarB9 = v820Var3.U4();
                kmuVar3.getClass();
                w820VarB9.getClass();
                return w820.c(w820VarB9, null, null, (lnh) obj2, null, false, 0, null, null, null, null, 1019);
            case 4:
                v820 v820Var4 = (v820) obj3;
                kmu kmuVar4 = v820Var4.e;
                w820 w820VarB10 = v820Var4.U4();
                kmuVar4.getClass();
                return kmu.m(w820VarB10, (xow) obj2);
            case 5:
                v820 v820Var5 = (v820) obj3;
                kmu kmuVar5 = v820Var5.e;
                w820 w820VarB11 = v820Var5.U4();
                kmuVar5.getClass();
                w820VarB11.getClass();
                return w820.c(w820VarB11, null, null, null, null, false, 0, null, null, null, (i1r) obj2, 511);
            case 6:
                UserCollectionResponse userCollectionResponse = (UserCollectionResponse) obj;
                userCollectionResponse.getClass();
                return new rew(new v90((ba20) obj3, userCollectionResponse, (String) obj2), objArr == true ? 1 : 0);
            case 7:
                return UtilsKt.mergeHeaders$lambda$0((Headers) obj3, (OutgoingContent) obj2, (HeadersBuilder) obj);
            case 8:
                ll20 ll20Var2 = (ll20) obj2;
                if (((Boolean) ((Function0) obj3).invoke()).booleanValue() && (ll20Var = (ll20) waj.Q(ll20Var2).c.remove(obj)) != null) {
                    ll20Var.a();
                }
                return Unit.a;
            case 9:
                String str3 = (String) obj;
                str3.getClass();
                ((nr20) obj3).t5(((ur20) obj2).b.a, str3);
                return Unit.a;
            case 10:
                du20 du20Var = (du20) obj3;
                qt20 qt20Var = (qt20) obj2;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                if (du20Var != null) {
                    if (du20Var instanceof cu20) {
                        for (zt20 zt20Var : ((cu20) du20Var).b.b) {
                            if (zt20Var != null) {
                                if (zt20Var instanceof xt20) {
                                    m0i.i(m0iVar, null, new gh5(true, 1498125861, new zjf((xt20) zt20Var, new tt20((byte) 0, qt20Var, du20Var), new tt20((byte) 1, qt20Var, du20Var), new tt20((byte) 2, qt20Var, du20Var), new js10(0, qt20Var, qt20.class, "onWaypointPageCloseClick", "onWaypointPageCloseClick()V", 0, (byte) 17), (byte) 0)), 3);
                                } else {
                                    boolean z = zt20Var instanceof wt20;
                                    l7l l7lVar = l7l.b;
                                    if (z) {
                                        wt20 wt20Var = (wt20) zt20Var;
                                        int i = 0;
                                        int i2 = 0;
                                        Class<qt20> cls = qt20.class;
                                        js10 js10Var = new js10(i2, qt20Var, cls, "onWaypointPageShowMoreDescription", "onWaypointPageShowMoreDescription()V", i, (byte) 18);
                                        js10 js10Var2 = new js10(i2, qt20Var, cls, "onWaypointPageShowLessDescription", "onWaypointPageShowLessDescription()V", i, (byte) 19);
                                        String str4 = wt20Var.a;
                                        if (str4 != null && (!StringsKt.T(str4))) {
                                            m0i.e(m0iVar, null, null, new gh5(true, -1968800706, new kzh((Object) wt20Var, (Object) l7lVar, (Object) js10Var, (Object) js10Var2, (byte) 9)), 3);
                                        }
                                    } else if (zt20Var instanceof yt20) {
                                        m0i.e(m0iVar, null, null, new gh5(true, 968441268, new sbe((yt20) zt20Var, l7lVar, (byte) 15)), 3);
                                    } else if (zt20Var instanceof vt20) {
                                        m0i.e(m0iVar, null, null, new gh5(true, 702067780, new vr((vt20) zt20Var, l7lVar, (byte) 11)), 3);
                                    }
                                }
                            }
                            k530.a();
                            return null;
                        }
                        m0i.e(m0iVar, null, null, si3.h, 3);
                    } else if (du20Var instanceof bu20) {
                        m0i.e(m0iVar, null, null, sm30.d, 3);
                    } else if (du20Var instanceof au20) {
                        m0i.e(m0iVar, null, null, new gh5(true, 1631862468, new uu1(new js10(0, qt20Var, qt20.class, "onWaypointPageRetryClick", "onWaypointPageRetryClick()V", 0, (byte) 20), (byte) 18)), 3);
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 11:
                uhl uhlVar = (uhl) obj3;
                d030 d030Var = (d030) obj2;
                DataDomeWebView dataDomeWebView = (DataDomeWebView) obj;
                dataDomeWebView.getClass();
                String str5 = (String) uhlVar.getValue();
                if (str5 != null) {
                    uhlVar.setValue(null);
                    dataDomeWebView.loadUrl(str5, new LinkedHashMap(d030Var.d));
                }
                return Unit.a;
            case 12:
                String str6 = (String) obj3;
                r130 r130Var = (r130) obj2;
                ufy ufyVar = (ufy) obj;
                ufyVar.getClass();
                String strSubstring = str6 == null ? "" : str6;
                if (!r130Var.i.b.isWebViewBreadcrumbQueryParamCaptureEnabled()) {
                    int iR = str6 != null ? StringsKt.R(str6, CallerData.NA, 0, false, 6) : 0;
                    if (iR > 0) {
                        strSubstring = str6 != null ? str6.substring(0, iR) : "";
                    }
                }
                return Boolean.valueOf(ufyVar.b(new qwu(strSubstring), r130Var.d.d()));
            case 13:
                xr xrVar = (xr) obj;
                xrVar.getClass();
                xr.c(xrVar, new m9v(0.5f), new gh5(true, 812067909, new kz20((Function0) obj3, (w5x) obj2, b2)), 14);
                return Unit.a;
            case 14:
                ArrayList arrayList = (ArrayList) obj2;
                idq idqVar = (idq) obj;
                idqVar.getClass();
                for (rnh rnhVar : (ArrayList) obj3) {
                    idqVar.h((jdq) arrayList.get(rnhVar.a), rnhVar.b, 0, 0.0f);
                }
                return Unit.a;
            default:
                xc30 xc30Var = (xc30) obj2;
                k38 k38Var = (k38) obj;
                k38Var.getClass();
                List list = ((tfg) obj3).b;
                Iterator it = list.iterator();
                int i3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                    } else if (!Intrinsics.f(((de30) it.next()).c(), xc30Var.a)) {
                        i3++;
                    }
                }
                int i4 = i3 >= 0 ? i3 : 0;
                int size2 = list.size();
                l38 l38Var = (l38) k38Var.a.e;
                return new hd30((e89) l38Var.H0.get(), new gj((hz0) l38Var.e.T2.get()), i4, size2);
        }
    }
}
