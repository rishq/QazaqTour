package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.core.content.FileProvider;
import androidx.fragment.app.q;
import co.datadome.sdk.DataDomeWebView;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.apiclient.ConfigInformationServiceRequestInterceptor;
import com.alltrails.alltrails.apiclient.DeviceInformationServiceRequestInterceptor;
import com.alltrails.alltrails.apiclient.EndpointUpdateMapMetadata;
import com.alltrails.alltrails.apiclient.HttpClientName;
import com.alltrails.alltrails.apiclient.NetworkUsageEventListener;
import com.alltrails.alltrails.apiclient.SwitchApiEnvironmentInterceptor;
import com.alltrails.alltrails.ui.sharing.BaseShareFragment;
import com.alltrails.model.MapIdentifier;
import com.google.android.filament.View;
import com.mapbox.geojson.Point;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nw1 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ nw1(fqw fqwVar, fqw fqwVar2, bls blsVar, bls blsVar2, uhl uhlVar, pr4 pr4Var) {
        this.b = (byte) 11;
        this.d = fqwVar;
        this.e = fqwVar2;
        this.c = blsVar;
        this.g = blsVar2;
        this.f = uhlVar;
        this.h = pr4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1;
        e6d e6dVar;
        Integer numValueOf;
        MapIdentifier mapIdentifier;
        byte b = this.b;
        byte b2 = 6;
        byte b3 = 10;
        int i = 0;
        Object[] objArr = 0;
        Continuation continuation = null;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.g;
        Object obj5 = this.e;
        Object obj6 = this.c;
        Object obj7 = this.d;
        switch (b) {
            case 0:
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj7;
                g6d g6dVar = (g6d) obj5;
                Function1 function2 = (Function1) obj6;
                View view = (View) obj4;
                cfz cfzVar = (cfz) obj2;
                ((Long) obj).getClass();
                if (!((Boolean) ((uhl) obj3).getValue()).booleanValue()) {
                    return Unit.a;
                }
                snapshotStateList.getClass();
                ArrayList arrayList = new ArrayList();
                ListIterator listIterator = snapshotStateList.listIterator();
                while (true) {
                    uei ueiVar = (uei) listIterator;
                    if (!ueiVar.hasNext()) {
                        if (arrayList.isEmpty()) {
                            function1 = function2;
                        } else {
                            sqw sqwVar = g6dVar.a;
                            int iA = rjk.a(jz4.q(10, arrayList));
                            if (iA < 16) {
                                iA = 16;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                d6d d6dVar = (d6d) it.next();
                                gz1 gz1Var = new gz1(d6dVar.q);
                                cfzVar.getClass();
                                double d = cfzVar.u;
                                double d2 = cfzVar.v;
                                zw1 zw1Var = d6dVar.r;
                                Iterator it2 = it;
                                Function1 function3 = function2;
                                boolean zC = d6d.C(zw1Var.a, d);
                                boolean zC2 = d6d.C(zw1Var.b, d2);
                                if (zC && zC2) {
                                    sbd sbdVarB = d6dVar.B(view);
                                    ixu ixuVar = new ixu(sbdVarB.a, sbdVarB.b);
                                    d0g d0gVar = d6dVar.s;
                                    double d3 = cfzVar.w;
                                    d0gVar.getClass();
                                    sbd sbdVarB2 = d0gVar.B(view);
                                    double radians = Math.toRadians(d3);
                                    float f = sbdVarB2.a;
                                    double d4 = d0gVar.q;
                                    e6dVar = new e6d(ixuVar, new ixu(f - ((float) (Math.sin(radians) * d4)), sbdVarB2.b - ((float) (Math.cos(radians) * d4))), cfzVar.w);
                                } else {
                                    e6dVar = null;
                                }
                                linkedHashMap.put(gz1Var, e6dVar);
                                function2 = function3;
                                it = it2;
                                view = view;
                            }
                            function1 = function2;
                            sqwVar.putAll(linkedHashMap);
                        }
                        function1.invoke(ws1.a);
                        return Unit.a;
                    }
                    Object next = ueiVar.next();
                    if (next instanceof d6d) {
                        arrayList.add(next);
                    }
                }
                break;
            case 1:
                xsk xskVar = (xsk) obj7;
                o7l o7lVar = (o7l) obj5;
                Function1 function4 = (Function1) obj3;
                dk2 dk2Var = (dk2) obj4;
                vnl vnlVar = (vnl) obj;
                vnlVar.getClass();
                uq50.t(vnlVar, "auth_initial_screen", null, null, null, null, null, new gh5(true, 115948561, new fv1((byte) 3, (Object) xskVar, (Object) o7lVar, (Object) function4, (Function1) obj6)), 254);
                uq50.t(vnlVar, "enter_email_address", null, null, null, null, null, new gh5(true, 1468181384, new mg2(dk2Var, function4, o7lVar)), 254);
                uq50.t(vnlVar, "register_with_email", null, null, null, null, null, new gh5(true, -879055479, new mg2(function4, dk2Var, o7lVar)), 254);
                uq50.t(vnlVar, "enter_name", null, null, null, null, null, new gh5(true, 1068674954, new fv1((byte) 1, (Object) dk2Var, (Object) xskVar, (Object) o7lVar, function4)), 254);
                uq50.t(vnlVar, "login_with_email", null, null, null, null, null, new gh5(true, -1278561909, new mg2(dk2Var, o7lVar, function4)), 254);
                uq50.t(vnlVar, "forgot_password", null, null, null, null, null, new gh5(true, 669168524, new fv1((Object) dk2Var, (Object) o7lVar, function4, (b4e) obj2, (byte) 2)), 254);
                return Unit.a;
            case 2:
                Integer num = (Integer) obj7;
                uhl uhlVar = (uhl) obj3;
                List list = (List) obj6;
                b05 b05Var = (b05) obj4;
                b05 b05Var2 = (b05) obj2;
                yr9 yr9Var = (yr9) obj;
                long j = a13.b;
                yr9Var.getClass();
                if (((fp9) ((w5x) obj5).getValue()) == null || ((bhw) uhlVar.getValue()) == null) {
                    uhlVar.setValue(new bhw(yr9Var.e()));
                }
                v71 v71VarA = z71.a();
                for (Object obj8 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        iz4.p();
                        throw null;
                    }
                    zis zisVar = (zis) obj8;
                    if (num == null || i != num.intValue()) {
                        v71.c(v71VarA, j740.j(zisVar, j));
                    }
                    i = i2;
                }
                rt60 rt60VarB0 = yr9Var.B0();
                long jO = rt60VarB0.o();
                rt60VarB0.k().q();
                try {
                    ((s0f) rt60VarB0.b).i(v71VarA, 1);
                    b2p.f(b05Var, yr9Var, yr9Var.e(), null, 6);
                    u.D(rt60VarB0, jO);
                    if (num != null) {
                        int iIntValue = num.intValue();
                        v71 v71VarA2 = z71.a();
                        zis zisVar2 = (zis) CollectionsKt.W(iIntValue, list);
                        if (zisVar2 != null) {
                            v71.c(v71VarA2, j740.j(zisVar2, j));
                        }
                        rt60 rt60VarB1 = yr9Var.B0();
                        long jO2 = rt60VarB1.o();
                        rt60VarB1.k().q();
                        try {
                            ((s0f) rt60VarB1.b).i(v71VarA2, 1);
                            b2p.f(b05Var2, yr9Var, yr9Var.e(), null, 6);
                        } finally {
                            u.D(rt60VarB1, jO2);
                        }
                    }
                    return Unit.a;
                } catch (Throwable th) {
                    u.D(rt60VarB0, jO);
                    throw th;
                }
            case 3:
                BaseShareFragment baseShareFragment = (BaseShareFragment) obj5;
                els elsVar = (els) obj6;
                Context context = (Context) obj3;
                String str = (String) obj4;
                w3w w3wVar = (w3w) obj2;
                File file = (File) obj;
                dgh[] dghVarArr = BaseShareFragment.r;
                ((hvp) obj7).e("Image retrieved");
                baseShareFragment.l0();
                if (file != null) {
                    try {
                        elsVar.b = FileProvider.c(context, "com.alltrails.alltrails.provider", file);
                    } catch (Exception e) {
                        y.b("BaseShareFragment", "Unable to build content uri for file", e);
                    }
                    break;
                }
                Uri uri = (Uri) elsVar.b;
                if (uri != null) {
                    String displayText = w3wVar.getDisplayText();
                    Context contextRequireContext = baseShareFragment.requireContext();
                    contextRequireContext.getClass();
                    lie lieVar = new lie(contextRequireContext);
                    q qVarRequireActivity = baseShareFragment.requireActivity();
                    qVarRequireActivity.getClass();
                    int i3 = 0;
                    Class<BaseShareFragment> cls = BaseShareFragment.class;
                    d0f.V0(qVarRequireActivity, null, null, null, lieVar.b(uri, str, displayText), new z0(1, baseShareFragment, cls, "onShareChannelSelected", "onShareChannelSelected(Landroid/content/ComponentName;)V", i3, (byte) 21), new jg2(0, baseShareFragment, cls, "onShareCanceled", "onShareCanceled()V", i3, (byte) 4), 14);
                } else {
                    y.h("BaseShareFragment", "No content URI created for file " + file);
                    baseShareFragment.c0();
                }
                return Unit.a;
            case 4:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                oy2.A(m0iVar, (xg4) ((zg4) obj7), (iom) obj5, (Function1) obj6, (Function2) obj3, (Function1) obj4, (Function1) obj2);
                return Unit.a;
            case 5:
                kj4 kj4Var = (kj4) obj7;
                w5x w5xVar = (w5x) obj3;
                w5x w5xVar2 = (w5x) obj4;
                w5x w5xVar3 = (w5x) obj2;
                yr9 yr9Var2 = (yr9) obj;
                float fFloor = (float) Math.floor(yr9Var2.x0(2.0f));
                long j2 = ((vz4) ((w5x) obj5).getValue()).a;
                long j3 = ((vz4) ((w5x) obj6).getValue()).a;
                float fX0 = yr9Var2.x0(2.0f);
                cyc cycVar = cyc.g;
                float f2 = fFloor / 2.0f;
                tdx tdxVar = new tdx(fFloor, 0.0f, 0, 0, null, 30);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var2.e() >> 32));
                int i4 = vz4.k;
                if (l610.a(j2, j3)) {
                    yr9.t0(yr9Var2, j2, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(fX0)) << 32) | (((long) Float.floatToRawIntBits(fX0)) & 4294967295L), cycVar, 0.0f, 226);
                } else {
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fFloor)) << 32) | (((long) Float.floatToRawIntBits(fFloor)) & 4294967295L);
                    float f3 = fIntBitsToFloat - (fFloor * 2.0f);
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
                    float fMax = Math.max(0.0f, fX0 - fFloor);
                    yr9.t0(yr9Var2, j2, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L), cycVar, 0.0f, 224);
                    float f4 = fIntBitsToFloat - fFloor;
                    float f5 = fX0 - f2;
                    yr9.t0(yr9Var2, j3, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), tdxVar, 0.0f, 224);
                    yr9Var2 = yr9Var2;
                }
                long j4 = ((vz4) w5xVar.getValue()).a;
                float fFloatValue = ((Number) w5xVar2.getValue()).floatValue();
                float fFloatValue2 = ((Number) w5xVar3.getValue()).floatValue();
                tdx tdxVar2 = new tdx(fFloor, 0.0f, 2, 0, null, 26);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (yr9Var2.e() >> 32));
                float fV = p45.V(0.4f, 0.5f, fFloatValue2);
                float fV2 = p45.V(0.7f, 0.5f, fFloatValue2);
                float fV3 = p45.V(0.5f, 0.5f, fFloatValue2);
                float fV4 = p45.V(0.3f, 0.5f, fFloatValue2);
                v71 v71Var = kj4Var.a;
                v71 v71Var2 = kj4Var.c;
                v71Var.j();
                v71 v71Var3 = kj4Var.a;
                v71Var3.g(0.2f * fIntBitsToFloat2, fV3 * fIntBitsToFloat2);
                v71Var3.f(fV * fIntBitsToFloat2, fV2 * fIntBitsToFloat2);
                v71Var3.f(0.8f * fIntBitsToFloat2, fV4 * fIntBitsToFloat2);
                x71 x71Var = kj4Var.b;
                x71Var.d(v71Var3);
                v71Var2.j();
                x71Var.c(0.0f, x71Var.a.getLength() * fFloatValue, v71Var2);
                yr9.L(yr9Var2, v71Var2, j4, 0.0f, tdxVar2, 52);
                return Unit.a;
            case 6:
                SwitchApiEnvironmentInterceptor switchApiEnvironmentInterceptor = (SwitchApiEnvironmentInterceptor) obj4;
                NetworkUsageEventListener networkUsageEventListener = (NetworkUsageEventListener) obj2;
                t2o t2oVar = (t2o) obj;
                t2oVar.getClass();
                t2oVar.k = (ys3) obj7;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                t2oVar.d(60L, timeUnit);
                t2oVar.f(120L, timeUnit);
                t2oVar.h = true;
                ArrayList arrayList2 = t2oVar.c;
                arrayList2.add((DeviceInformationServiceRequestInterceptor) obj5);
                arrayList2.add((ConfigInformationServiceRequestInterceptor) obj6);
                Iterator<E> it3 = ((cgg) obj3).iterator();
                while (it3.hasNext()) {
                    t2oVar.a((nvg) it3.next());
                }
                nn3.Companion.getClass();
                if (mn3.a() != nn3.Prod) {
                    arrayList2.add(switchApiEnvironmentInterceptor);
                    networkUsageEventListener.setClientName(HttpClientName.ShareImageClient);
                    t2oVar.e = new o6s(networkUsageEventListener, (byte) 17);
                }
                return Unit.a;
            case 7:
                sfk sfkVar = (sfk) obj7;
                String str2 = (String) obj6;
                ihn ihnVar = (ihn) obj3;
                hvp hvpVar = (hvp) obj4;
                b40 b40Var = (b40) obj2;
                Throwable th2 = (Throwable) obj;
                tfj tfjVar = sfkVar.F;
                String str3 = "Error updating map, mapUpdateRequest:\n" + ((EndpointUpdateMapMetadata.MapUpdateRequest) obj5);
                if (str2 == null) {
                    str2 = "";
                }
                tfjVar.e("MapWorker", str3, th2, d6e.w("flexiblePrivacy", str2), luv.b(pfj.a));
                ihnVar.b(th2);
                sfkVar.z.c(hvpVar, b40Var.getLocalId());
                hvpVar.b("");
                return Unit.a;
            case 8:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                zt9 zt9Var = ((gyi) obj7).i;
                ln1.f0((to6) zt9Var.f, null, null, new tqg(zt9Var, continuation, (byte) 4), 3);
                return ln1.f0((to6) obj5, null, null, new uam((aum) obj6, (Activity) obj3, (foj) obj4, (t6m) obj2, zBooleanValue, null), 3);
            case 9:
                Function0 function0 = (Function0) obj7;
                dol dolVar = (dol) obj5;
                el20 el20Var = (el20) obj3;
                vnl vnlVar2 = (vnl) obj;
                vnlVar2.getClass();
                byte b4 = 18;
                gh5 gh5Var = new gh5(true, -1992390640, new fr(function0, dolVar, b4));
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                y9a y9aVar = y9a.b;
                uos uosVar = tos.a;
                uq50.s(vnlVar2, uosVar.b(bss.class), aaaVar, y9aVar, null, null, null, null, gh5Var);
                uq50.s(vnlVar2, uosVar.b(ass.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -510130105, new nb(function0, dolVar, el20Var, b4)));
                uq50.s(vnlVar2, uosVar.b(css.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 1579194824, new zjf(function0, (Function2) obj4, (Function1) obj6, (Function0) obj2, el20Var, (byte) 3)));
                return Unit.a;
            case 10:
                hnt hntVar = (hnt) obj7;
                vs5 vs5Var = hntVar.e;
                jnt jntVarU4 = hntVar.U4();
                xr10 xr10Var = (xr10) hntVar.f.d.b.getValue();
                long jP = hntVar.i.k.p();
                vs5Var.getClass();
                return vs5.b(jntVarU4, (List) obj5, (Map) obj6, (Map) obj3, xr10Var, jP, (xkt) obj4, (Context) obj2);
            case 11:
                fqw fqwVar = (fqw) obj7;
                fqw fqwVar2 = (fqw) obj5;
                bls blsVar = (bls) obj6;
                bls blsVar2 = (bls) obj4;
                pr4 pr4Var = (pr4) obj2;
                fqwVar.h(fqwVar2.g() + fqwVar.g() + ((Float) obj).floatValue());
                fqwVar2.h(0.0f);
                ((Function1) ((uhl) obj3).getValue()).invoke(Float.valueOf(rjw.k(blsVar.b, blsVar2.b, ixr.c(fqwVar.g(), blsVar.b, blsVar2.b), ((Number) pr4Var.f()).floatValue(), ((Number) pr4Var.l()).floatValue())));
                return Unit.a;
            case 12:
                m45 m45Var = (m45) obj7;
                s0k s0kVar = (s0k) obj5;
                fdk fdkVar = (fdk) obj6;
                Point point = (Point) obj3;
                olw olwVar = (olw) obj4;
                cx0 cx0Var = (cx0) obj2;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                v3x v3xVar = (v3x) m45Var.b;
                s0kVar.getClass();
                fdkVar.getClass();
                unm unmVar = v3xVar.a;
                boolean z = ug5.n(fdkVar) != null;
                ya30 ya30Var = (ya30) unmVar.d;
                long j5 = s0kVar.a;
                qty qtyVar = (qty) ya30Var;
                if (uq50.p(qtyVar.e)) {
                    return new fin(new nhn(new bfw(qtyVar.d().A().a(j5), new s3x(new e43(s0kVar, unmVar, z, b3), (byte) 0), (byte) 0).m().s(new s3x(new mdw(unmVar, s0kVar, b2), (byte) 1), Integer.MAX_VALUE).E(v3xVar.e).w(v3xVar.f).s(new s3x(new qks(v3xVar, fdkVar, s0kVar, (byte) 20), (byte) 5), Integer.MAX_VALUE), (byte) 3), new bis(new tx4(bool, m45Var, s0kVar, fdkVar, point, olwVar, cx0Var, (byte) 9), (byte) 27));
                }
                throw new q2((byte) 10);
            case 13:
                final wb00 wb00Var = (wb00) obj7;
                to6 to6Var = (to6) obj5;
                osy osyVar = (osy) obj3;
                final Function1 function5 = (Function1) obj6;
                final Function1 function6 = (Function1) obj2;
                rb00 rb00Var = (rb00) obj;
                rb00Var.getClass();
                rb00Var.C.setText(wb00Var.d);
                rb00Var.z.setText(wb00Var.e);
                rb00Var.B.setText(wb00Var.f);
                ImageView imageView = rb00Var.v;
                sf9 sf9Var = wb00Var.l;
                imageView.setImageResource(sf9Var.getIconResourceId());
                android.view.View view2 = rb00Var.d;
                imageView.setImageTintList(szr.v(sf9Var.getColorResourceId(), view2.getContext()));
                TextView textView = rb00Var.u;
                List list2 = wb00Var.g;
                Context context2 = view2.getContext();
                context2.getClass();
                textView.setText(ofj.u(list2, context2, null, new lox(Integer.valueOf(R.string.space), 2), 12));
                ImageView imageView2 = rb00Var.y;
                imageView2.getClass();
                oy2.R(imageView2, new String[]{wb00Var.j}, null, null, null, null, null, null, null, null, null, 4094);
                CardView cardView = rb00Var.D;
                final Object[] objArr2 = objArr == true ? 1 : 0;
                cardView.setOnClickListener(new android.view.View.OnClickListener() { // from class: ub00
                    @Override // android.view.View.OnClickListener
                    public final void onClick(android.view.View view3) {
                        byte b5 = objArr2;
                        wb00 wb00Var2 = wb00Var;
                        Function1 function7 = function5;
                        switch (b5) {
                            case 0:
                                function7.invoke(wb00Var2.b);
                                break;
                            default:
                                view3.performHapticFeedback(1);
                                function7.invoke(wb00Var2.b);
                                break;
                        }
                    }
                });
                final byte b5 = 1;
                rb00Var.w.setOnClickListener(new i6c((Function0) obj4, (byte) 1));
                rb00Var.s.setVisibility(4);
                ImageView imageView3 = rb00Var.A;
                imageView3.setVisibility(0);
                imageView3.setSelected(wb00Var.h);
                imageView3.setOnClickListener(new android.view.View.OnClickListener() { // from class: ub00
                    @Override // android.view.View.OnClickListener
                    public final void onClick(android.view.View view3) {
                        byte b6 = b5;
                        wb00 wb00Var2 = wb00Var;
                        Function1 function7 = function6;
                        switch (b6) {
                            case 0:
                                function7.invoke(wb00Var2.b);
                                break;
                            default:
                                view3.performHapticFeedback(1);
                                function7.invoke(wb00Var2.b);
                                break;
                        }
                    }
                });
                nf5 nf5Var = wb00Var.i;
                if (nf5Var instanceof mf5) {
                    numValueOf = null;
                } else {
                    if (!(nf5Var instanceof lf5)) {
                        k530.a();
                        return null;
                    }
                    numValueOf = Integer.valueOf(R.drawable.ic_denali_check_completed);
                }
                rb00Var.t.setImageDrawable(numValueOf != null ? cn1.Q(view2.getContext(), numValueOf.intValue()) : null);
                tc5 tc5Var = wb00Var.c;
                if (tc5Var != null && (mapIdentifier = tc5Var.toMapIdentifier()) != null && osyVar != null) {
                    uq50.O(new ced(cn1.i(osyVar.c(mapIdentifier)), new s1z(rb00Var, mapIdentifier, continuation, (byte) 5), (byte) 2), to6Var);
                }
                return Unit.a;
            case 14:
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                m0i.e(m0iVar2, "user-list-header-loading", null, new gh5(true, -432041547, new dl4((d020) obj7, (Function0) obj5, (Function0) obj6, (Function0) obj3, (Function0) obj4, (Function0) obj2)), 2);
                m0i.e(m0iVar2, "user-list-sort-menu-loading", null, j62.g, 2);
                m0i.g(m0iVar2, 5, null, j62.h, 6);
                m0i.e(m0iVar2, "user-list-bottom-spacer-loading", null, j62.i, 2);
                return Unit.a;
            default:
                d030 d030Var = (d030) obj7;
                Function1 function7 = (Function1) obj6;
                tfj tfjVar2 = (tfj) obj5;
                String str4 = (String) obj4;
                uhl uhlVar2 = (uhl) obj3;
                uhl uhlVar3 = (uhl) obj2;
                Context context3 = (Context) obj;
                context3.getClass();
                DataDomeWebView dataDomeWebView = new DataDomeWebView(context3, null, 0, 6, null);
                dataDomeWebView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                dataDomeWebView.getSettings().setJavaScriptEnabled(true);
                dataDomeWebView.getSettings().setDomStorageEnabled(true);
                if (d030Var.f) {
                    WebSettings settings = dataDomeWebView.getSettings();
                    if (!k130.i.b()) {
                        throw k130.a();
                    }
                    x030.a(settings).r();
                } else {
                    function7.invoke(vz20.a);
                }
                dataDomeWebView.setImportantForAutofill(1);
                rj6 rj6Var = new rj6(str4, uhlVar2, (byte) 1);
                ou ouVar = new ou(function7, uhlVar3, (byte) 15);
                tfjVar2.getClass();
                dataDomeWebView.setWebViewClient(new f030(d030Var, tfjVar2, ouVar, rj6Var));
                CookieManager cookieManager = CookieManager.getInstance();
                cookieManager.setAcceptCookie(true);
                Iterator it4 = d030Var.e.iterator();
                while (it4.hasNext()) {
                    cookieManager.setCookie(d030Var.b, (String) it4.next());
                }
                cookieManager.flush();
                dataDomeWebView.loadUrl(str4, new LinkedHashMap(d030Var.d));
                return dataDomeWebView;
        }
    }

    public /* synthetic */ nw1(xsk xskVar, Function1 function1, o7l o7lVar, Function1 function2, dk2 dk2Var, Function0 function0) {
        this.b = (byte) 1;
        this.d = xskVar;
        this.c = function1;
        this.e = o7lVar;
        this.f = function2;
        this.g = dk2Var;
        this.h = function0;
    }

    public /* synthetic */ nw1(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, boolean z) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = obj4;
        this.g = obj5;
        this.h = obj6;
    }

    public /* synthetic */ nw1(d030 d030Var, Function1 function1, tfj tfjVar, String str, uhl uhlVar, uhl uhlVar2) {
        this.b = (byte) 15;
        this.d = d030Var;
        this.c = function1;
        this.e = tfjVar;
        this.g = str;
        this.f = uhlVar;
        this.h = uhlVar2;
    }

    public /* synthetic */ nw1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.g = obj5;
        this.h = obj6;
    }

    public /* synthetic */ nw1(Function0 function0, dol dolVar, el20 el20Var, Function2 function2, Function1 function1, Function0 function3) {
        this.b = (byte) 9;
        this.d = function0;
        this.e = dolVar;
        this.f = el20Var;
        this.g = function2;
        this.c = function1;
        this.h = function3;
    }
}
