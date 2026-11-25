package defpackage;

import android.net.Uri;
import androidx.compose.foundation.b;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.maps.ClickInteraction;
import com.mapbox.maps.InteractionContext;
import com.mapbox.maps.MapView;
import com.mapbox.maps.interactions.FeaturesetFeature;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s5p implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ s5p(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = 7;
        bi9Var = null;
        bi9Var = null;
        bi9 bi9Var = null;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        byte b3 = 3;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    r2j.e(function1, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                r2j.a(function1, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                r2j.e(function1, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 3:
                Uri uri = (Uri) obj;
                uri.getClass();
                ((String) obj2).getClass();
                function1.invoke(uri);
                return Unit.a;
            case 4:
                Uri uri2 = (Uri) obj;
                uri2.getClass();
                ((String) obj2).getClass();
                function1.invoke(uri2);
                return Unit.a;
            case 5:
                Uri uri3 = (Uri) obj;
                uri3.getClass();
                ((String) obj2).getClass();
                function1.invoke(uri3);
                return Unit.a;
            case 6:
                MapView mapView = (MapView) obj2;
                ((gj9) obj).getClass();
                mapView.getClass();
                return new je(mapView.getMapboxMapDeprecated().addInteraction(ClickInteraction.Companion.layer$default(ClickInteraction.INSTANCE, "overlay.privateLands.fill", null, null, new s5p(function1, b2), 6, null)), (byte) 2);
            case 7:
                FeaturesetFeature featuresetFeature = (FeaturesetFeature) obj;
                featuresetFeature.getClass();
                ((InteractionContext) obj2).getClass();
                JSONObject properties = featuresetFeature.getProperties();
                String strOptString = properties.optString("land_use");
                strOptString.getClass();
                if (StringsKt.T(strOptString)) {
                    strOptString = null;
                }
                String strOptString2 = properties.optString("address");
                strOptString2.getClass();
                if (StringsKt.T(strOptString2)) {
                    strOptString2 = null;
                }
                double dOptDouble = properties.optDouble("area_acres");
                Double dValueOf = Double.valueOf(dOptDouble);
                if (Double.isNaN(dOptDouble)) {
                    dValueOf = null;
                }
                String strOptString3 = properties.optString("coordinates");
                strOptString3.getClass();
                String str = StringsKt.T(strOptString3) ? null : strOptString3;
                if (str == null) {
                    str = "";
                }
                function1.invoke(new x9r(strOptString, strOptString2, dValueOf, str));
                return Boolean.TRUE;
            case 8:
                MapView mapView2 = (MapView) obj2;
                ((gj9) obj).getClass();
                mapView2.getClass();
                return new je(mapView2.getMapboxMapDeprecated().addInteraction(ClickInteraction.Companion.layer$default(ClickInteraction.INSTANCE, "public-lands-fill", null, null, new s5p(function1, (byte) 9), 6, null)), (byte) 3);
            case 9:
                FeaturesetFeature featuresetFeature2 = (FeaturesetFeature) obj;
                featuresetFeature2.getClass();
                ((InteractionContext) obj2).getClass();
                JSONObject properties2 = featuresetFeature2.getProperties();
                String strOptString4 = properties2.optString("mang_name");
                strOptString4.getClass();
                if (StringsKt.T(strOptString4)) {
                    strOptString4 = null;
                }
                String strOptString5 = properties2.optString("unit_nm");
                strOptString5.getClass();
                if (StringsKt.T(strOptString5)) {
                    strOptString5 = null;
                }
                String strOptString6 = properties2.optString("des_tp");
                strOptString6.getClass();
                if (StringsKt.T(strOptString6)) {
                    strOptString6 = null;
                }
                String strOptString7 = properties2.optString("pub_access");
                strOptString7.getClass();
                function1.invoke(new ror(strOptString4, strOptString5, strOptString6, StringsKt.T(strOptString7) ? null : strOptString7));
                return Boolean.TRUE;
            case 10:
                ((Integer) obj2).getClass();
                iaj.p(function1, (rk5) obj, p45.i0(7));
                return Unit.a;
            case 11:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o7l o7lVarH0 = ut3.H0(l7lVar, 20.0f, 0.0f, 2);
                    WeakHashMap weakHashMap = p530.x;
                    o7l o7lVarE0 = ut3.E0(o7lVarH0, uq50.j(wsy.a(wceVar2).f, wceVar2));
                    boolean zH = wceVar2.h(function1);
                    Object objO0 = wceVar2.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new jrr(function1, (byte) 20);
                        wceVar2.R0(objO0);
                    }
                    uhj.g(o7lVarE0, null, false, null, null, (Function0) objO0, wceVar2, 0, 30);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 12:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    o7l o7lVarH1 = ut3.H0(phw.e(phw.g(l7lVar, 44.0f), 1.0f), 16.0f, 0.0f, 2);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar3.T);
                    q2q q2qVarP = wceVar3.p();
                    o7l o7lVarF = e78.F(wceVar3, o7lVarH1);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, mokVarC, ik5.g);
                    h7z.f(wceVar3, q2qVarP, ik5.f);
                    h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF, ik5.d);
                    ofj ofjVar = ofj.p;
                    ka3 ka3Var = jy9.f;
                    fk3 fk3Var = fk3.a;
                    o7l o7lVarA = fk3Var.a(l7lVar, ka3Var);
                    boolean zH2 = wceVar3.h(function1);
                    Object objO1 = wceVar3.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new vlx(function1, b3);
                        wceVar3.R0(objO1);
                    }
                    o7l o7lVarC = b.c(o7lVarA, false, null, null, (Function0) objO1, 15);
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    ofjVar.o(bx8.l, uq50.d0(wceVar3, R.string.button_back_content_description), o7lVarC, m8g.Large, null, wceVar3, 3072, 16);
                    vlf.u.y(new bpy(R.string.settings_dialog_subscription_title), fk3Var.a(l7lVar, jy9.g), null, null, riy.Size200, null, null, 0, 0, null, wceVar3, 24576, 0, 1004);
                    wceVar3.w(true);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 13:
                di9 di9Var = (di9) obj;
                di9 di9Var2 = (di9) obj2;
                if (di9Var != di9Var2 || di9Var != di9.Default) {
                    if (di9Var == di9Var2 && di9Var == di9.DismissedToEnd) {
                        bi9Var = bi9.StartToEnd;
                    } else if (di9Var == di9Var2 && di9Var == di9.DismissedToStart) {
                        bi9Var = bi9.EndToStart;
                    } else {
                        di9 di9Var3 = di9.Default;
                        if (di9Var == di9Var3 && di9Var2 == di9.DismissedToEnd) {
                            bi9Var = bi9.StartToEnd;
                        } else if (di9Var == di9Var3 && di9Var2 == di9.DismissedToStart) {
                            bi9Var = bi9.EndToStart;
                        } else if (di9Var == di9.DismissedToEnd && di9Var2 == di9Var3) {
                            bi9Var = bi9.StartToEnd;
                        } else if (di9Var == di9.DismissedToStart && di9Var2 == di9Var3) {
                            bi9Var = bi9.EndToStart;
                        }
                    }
                }
                bi9Var.getClass();
                return (hvd) function1.invoke(bi9Var);
            case 14:
                long jLongValue = ((Long) obj).longValue();
                String str2 = (String) obj2;
                str2.getClass();
                function1.invoke(new e7y(jLongValue, str2));
                return Unit.a;
            case 15:
                b6z b6zVar = (b6z) obj;
                b6z b6zVar2 = (b6z) obj2;
                b6zVar.getClass();
                b6zVar2.getClass();
                function1.invoke(new usz(b6zVar, b6zVar2));
                return Unit.a;
            case 16:
                function1.invoke(new jrz(((v30) obj).a, ((Long) obj2).longValue()));
                return Unit.a;
            case 17:
                function1.invoke(new wqz(((Integer) obj).intValue(), (String) obj2));
                return Unit.a;
            case 18:
                function1.invoke(new pvz(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
                return Unit.a;
            case 19:
                function1.invoke(obj);
                return Unit.a;
            case 20:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    wra entries = wo10.getEntries();
                    boolean zH3 = wceVar4.h(function1);
                    Object objO2 = wceVar4.o0();
                    if (zH3 || objO2 == pk5Var) {
                        objO2 = new chy(function1, (byte) 16);
                        wceVar4.R0(objO2);
                    }
                    syi.n("Clear Subscription Caches", entries, (Function1) objO2, wceVar4, 6);
                    wra entries2 = vo10.getEntries();
                    boolean zH4 = wceVar4.h(function1);
                    Object objO3 = wceVar4.o0();
                    if (zH4 || objO3 == pk5Var) {
                        objO3 = new chy(function1, (byte) 17);
                        wceVar4.R0(objO3);
                    }
                    syi.n("Clear feature previews", entries2, (Function1) objO3, wceVar4, 6);
                    jy9 jy9Var = jy9.r;
                    apy apyVar = new apy("Reset Sub Management Feature Benefits banner dismissed");
                    boolean zH5 = wceVar4.h(function1);
                    Object objO4 = wceVar4.o0();
                    if (zH5 || objO4 == pk5Var) {
                        objO4 = new hv00(function1, (byte) 24);
                        wceVar4.R0(objO4);
                    }
                    jy9Var.E(apyVar, null, (Function0) objO4, null, null, false, false, null, null, 0, 0, wceVar4, 48, 4088);
                    apy apyVar2 = new apy("Clear Upsell Reminder");
                    boolean zH6 = wceVar4.h(function1);
                    Object objO5 = wceVar4.o0();
                    if (zH6 || objO5 == pk5Var) {
                        objO5 = new hv00(function1, (byte) 25);
                        wceVar4.R0(objO5);
                    }
                    jy9Var.E(apyVar2, null, (Function0) objO5, null, null, false, false, null, null, 0, 0, wceVar4, 48, 4088);
                    apy apyVar3 = new apy("Reset One-Time Auth Backup on Startup");
                    boolean zH7 = wceVar4.h(function1);
                    Object objO6 = wceVar4.o0();
                    if (zH7 || objO6 == pk5Var) {
                        objO6 = new hv00(function1, (byte) 26);
                        wceVar4.R0(objO6);
                    }
                    jy9Var.E(apyVar3, null, (Function0) objO6, null, null, false, false, null, null, 0, 0, wceVar4, 48, 4088);
                    apy apyVar4 = new apy("Reset explore premium upsell banner closed");
                    boolean zH8 = wceVar4.h(function1);
                    Object objO7 = wceVar4.o0();
                    if (zH8 || objO7 == pk5Var) {
                        objO7 = new hv00(function1, (byte) 27);
                        wceVar4.R0(objO7);
                    }
                    jy9Var.E(apyVar4, null, (Function0) objO7, null, null, false, false, null, null, 0, 0, wceVar4, 48, 4088);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                go10.a(function1, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                go10.c(function1, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                q2j.b(function1, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 24:
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    jy9 jy9Var2 = jy9.r;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    apy apyVar5 = new apy("Trigger Immediate Mocked Braze IAM");
                    boolean zH9 = wceVar5.h(function1);
                    Object objO8 = wceVar5.o0();
                    if (zH9 || objO8 == pk5Var) {
                        objO8 = new do10(function1, (byte) 1);
                        wceVar5.R0(objO8);
                    }
                    jy9Var2.y(apyVar5, null, (Function0) objO8, o7lVarE, null, false, false, null, null, 0, 0, wceVar5, 3120, 4080);
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    apy apyVar6 = new apy("Trigger Delayed Mocked Braze IAM");
                    boolean zH10 = wceVar5.h(function1);
                    Object objO9 = wceVar5.o0();
                    if (zH10 || objO9 == pk5Var) {
                        objO9 = new do10(function1, (byte) 2);
                        wceVar5.R0(objO9);
                    }
                    jy9Var2.y(apyVar6, null, (Function0) objO9, o7lVarE2, null, false, false, null, null, 0, 0, wceVar5, 3120, 4080);
                    o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                    apy apyVar7 = new apy("Trigger Braze Canvas - Cheer");
                    boolean zH11 = wceVar5.h(function1);
                    Object objO10 = wceVar5.o0();
                    if (zH11 || objO10 == pk5Var) {
                        objO10 = new do10(function1, (byte) 3);
                        wceVar5.R0(objO10);
                    }
                    jy9Var2.y(apyVar7, null, (Function0) objO10, o7lVarE3, null, false, false, null, null, 0, 0, wceVar5, 3120, 4080);
                    o7l o7lVarE4 = phw.e(l7lVar, 1.0f);
                    apy apyVar8 = new apy("Trigger Braze Canvas - Check-In");
                    boolean zH12 = wceVar5.h(function1);
                    Object objO11 = wceVar5.o0();
                    if (zH12 || objO11 == pk5Var) {
                        objO11 = new do10(function1, (byte) 4);
                        wceVar5.R0(objO11);
                    }
                    jy9Var2.y(apyVar8, null, (Function0) objO11, o7lVarE4, null, false, false, null, null, 0, 0, wceVar5, 3120, 4080);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    jy9 jy9Var3 = jy9.r;
                    o7l o7lVarE5 = phw.e(l7lVar, 1.0f);
                    apy apyVar9 = new apy("Trigger Love Dialog");
                    boolean zH13 = wceVar6.h(function1);
                    Object objO12 = wceVar6.o0();
                    if (zH13 || objO12 == pk5Var) {
                        objO12 = new do10(function1, (byte) 5);
                        wceVar6.R0(objO12);
                    }
                    jy9Var3.y(apyVar9, null, (Function0) objO12, o7lVarE5, null, false, false, null, null, 0, 0, wceVar6, 3120, 4080);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ s5p(Function1 function1, int i, byte b) {
        this.b = b;
        this.c = function1;
    }
}
