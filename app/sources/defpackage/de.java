package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.view.MotionEvent;
import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.mapbox.geojson.Point;
import com.mapbox.maps.ClickInteraction;
import com.mapbox.maps.InteractionContext;
import com.mapbox.maps.MapView;
import com.mapbox.maps.interactions.FeaturesetFeature;
import io.ktor.server.application.Application;
import io.ktor.server.engine.EmbeddedServer;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class de implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ de(Function1 function1, byte b) {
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
        u330 u330Var = null;
        str = null;
        String str = null;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        byte b2 = 1;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                MapView mapView = (MapView) obj2;
                ((gj9) obj).getClass();
                mapView.getClass();
                return new je(mapView.getMapboxMapDeprecated().addInteraction(ClickInteraction.Companion.layer$default(ClickInteraction.INSTANCE, "overlay.wildfireBoundaries.fill", null, null, new de(function1, b2), 6, null)), (byte) 0);
            case 1:
                FeaturesetFeature featuresetFeature = (FeaturesetFeature) obj;
                featuresetFeature.getClass();
                ((InteractionContext) obj2).getClass();
                String strOptString = featuresetFeature.getProperties().optString("alertId");
                strOptString.getClass();
                if (StringsKt.T(strOptString) || strOptString.equals("null")) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    boolean zOptBoolean = featuresetFeature.getProperties().optBoolean("isActive");
                    String strOptString2 = featuresetFeature.getProperties().optString("filterName");
                    strOptString2.getClass();
                    if (!StringsKt.T(strOptString2) && !strOptString2.equals("null")) {
                        str = strOptString2;
                    }
                    u330Var = new u330(str, strOptString, zOptBoolean);
                }
                if (u330Var != null) {
                    function1.invoke(u330Var);
                }
                return Boolean.TRUE;
            case 2:
                Uri uri = (Uri) obj;
                uri.getClass();
                ((String) obj2).getClass();
                function1.invoke(uri);
                return Unit.a;
            case 3:
                Bitmap bitmap = (Bitmap) obj;
                oph ophVar = (oph) obj2;
                bitmap.getClass();
                ophVar.getClass();
                function1.invoke(new st1(bitmap, ophVar));
                return Unit.a;
            case 4:
                ((MotionEvent) obj).getClass();
                function1.invoke(it1.a);
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                ml6.c(function1, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                sao.s(function1, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                sao.r(function1, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                return EmbeddedServer.wrapWithDynamicModule$lambda$31(function1, (Application) obj, (ClassLoader) obj2);
            case 9:
                ((Integer) obj2).getClass();
                cvt.o(function1, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                str2.getClass();
                str3.getClass();
                function1.invoke(new kaf(null, str2, str3, 7));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                nn1.l(function1, (rk5) obj, p45.i0(7));
                return Unit.a;
            case 12:
                Uri uri2 = (Uri) obj;
                uri2.getClass();
                ((String) obj2).getClass();
                function1.invoke(uri2);
                return Unit.a;
            case 13:
                function1.invoke(new ys1(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
                return Unit.a;
            case 14:
                ((Integer) obj2).getClass();
                return (d5f) function1.invoke((twh) obj);
            case 15:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarJ0 = ut3.J0(l7l.b, 24.0f, 0.0f, 0.0f, 0.0f, 14);
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new y5i((byte) 29);
                        wceVar.R0(objO0);
                    }
                    o7l o7lVarZ = ln1.Z(o7lVarJ0, (Function1) objO0);
                    String strD0 = uq50.d0(wceVar, R.string.button_back_on_click_label);
                    boolean zH = wceVar.h(function1);
                    Object objO1 = wceVar.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new fsf(function1, (byte) 11);
                        wceVar.R0(objO1);
                    }
                    oo3.h(cn3.o0(R.drawable.ic_denali_arrow_sq, wceVar, 0), uq50.d0(wceVar, R.string.button_back_content_description), u2j.C(b.c(o7lVarZ, false, strD0, null, (Function0) objO1, 13), "live_share_settings_back_button", wceVar), jy9.f, null, 0.0f, null, wceVar, 3080, SyslogConstants.LOG_ALERT);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 16:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    egj.r(function1, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                egj.r(function1, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 18:
                Point point = (Point) obj;
                ((Boolean) obj2).getClass();
                point.getClass();
                function1.invoke(tsi.Q(point));
                return Unit.a;
            case 19:
                Point point2 = (Point) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                point2.getClass();
                if (!zBooleanValue) {
                    function1.invoke(point2);
                }
                return Unit.a;
            case 20:
                Point point3 = (Point) obj;
                ((Boolean) obj2).getClass();
                point3.getClass();
                function1.invoke(tsi.Q(point3));
                return Unit.a;
            case 21:
                Point point4 = (Point) obj;
                ((Boolean) obj2).getClass();
                point4.getClass();
                function1.invoke(tsi.Q(point4));
                return Unit.a;
            case 22:
                uhs uhsVar = (uhs) obj;
                ((Boolean) obj2).booleanValue();
                uhsVar.getClass();
                function1.invoke(uhsVar);
                return Unit.a;
            case 23:
                n03 n03Var = (n03) obj;
                n03 n03Var2 = (n03) obj2;
                n03Var.getClass();
                n03Var2.getClass();
                function1.invoke(new x010(n03Var, n03Var2));
                return Unit.a;
            case 24:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    jy9 jy9Var = jy9.r;
                    bpy bpyVar = new bpy(R.string.navigator_offline_remind_me_dialog_maybe_later_cta);
                    boolean zH2 = wceVar3.h(function1);
                    Object objO2 = wceVar3.o0();
                    if (zH2 || objO2 == pk5Var) {
                        objO2 = new qhm(function1, (byte) 4);
                        wceVar3.R0(objO2);
                    }
                    jy9Var.B(bpyVar, null, (Function0) objO2, phw.x(l7lVar, 3), null, false, false, null, 0, 0, wceVar3, 3120, 4080);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    p2j.c(new apy("Clear Live Share Push Notification Popup"), pui.c, phw.e(l7lVar, 1.0f), wceVar4, 384);
                    jy9 jy9Var2 = jy9.r;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    apy apyVar = new apy("Set live share link expired to 10 days in the past");
                    boolean zH3 = wceVar4.h(function1);
                    Object objO3 = wceVar4.o0();
                    if (zH3 || objO3 == pk5Var) {
                        objO3 = new qhm(function1, (byte) 12);
                        wceVar4.R0(objO3);
                    }
                    jy9Var2.y(apyVar, null, (Function0) objO3, o7lVarE, null, false, false, null, null, 0, 0, wceVar4, 3120, 4080);
                    p2j.c(new apy("Clear live share link expired"), pui.e, phw.e(l7lVar, 1.0f), wceVar4, 384);
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    apy apyVar2 = new apy("Clear Live Share Ending Soon Notification");
                    boolean zH4 = wceVar4.h(function1);
                    Object objO4 = wceVar4.o0();
                    if (zH4 || objO4 == pk5Var) {
                        objO4 = new qhm(function1, HttpConstants.CR);
                        wceVar4.R0(objO4);
                    }
                    jy9Var2.y(apyVar2, null, (Function0) objO4, o7lVarE2, null, false, false, null, null, 0, 0, wceVar4, 3120, 4080);
                    o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                    apy apyVar3 = new apy("Simulate Kill");
                    boolean zH5 = wceVar4.h(function1);
                    Object objO5 = wceVar4.o0();
                    if (zH5 || objO5 == pk5Var) {
                        objO5 = new qhm(function1, (byte) 14);
                        wceVar4.R0(objO5);
                    }
                    jy9Var2.y(apyVar3, null, (Function0) objO5, o7lVarE3, null, false, false, null, null, 0, 0, wceVar4, 3120, 4080);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    vlf.u.I(new apy("If you have dismissed the Navigator blue dot detected bottom sheet, it will never show again. Clearing this preference will allow it to show."), null, null, null, null, 0, 0, null, null, null, wceVar5, 0, 0, 1022);
                    jy9 jy9Var3 = jy9.r;
                    o7l o7lVarE4 = phw.e(l7lVar, 1.0f);
                    apy apyVar4 = new apy("Clear Blue Dot Detection");
                    boolean zH6 = wceVar5.h(function1);
                    Object objO6 = wceVar5.o0();
                    if (zH6 || objO6 == pk5Var) {
                        objO6 = new qhm(function1, (byte) 15);
                        wceVar5.R0(objO6);
                    }
                    jy9Var3.y(apyVar4, null, (Function0) objO6, o7lVarE4, null, false, false, null, null, 0, 0, wceVar5, 3120, 4080);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    jy9 jy9Var4 = jy9.r;
                    o7l o7lVarE5 = phw.e(l7lVar, 1.0f);
                    apy apyVar5 = new apy("Clear directions cache");
                    boolean zH7 = wceVar6.h(function1);
                    Object objO7 = wceVar6.o0();
                    if (zH7 || objO7 == pk5Var) {
                        objO7 = new qhm(function1, (byte) 16);
                        wceVar6.R0(objO7);
                    }
                    jy9Var4.y(apyVar5, null, (Function0) objO7, o7lVarE5, null, false, false, null, null, 0, 0, wceVar6, 3120, 4080);
                    o7l o7lVarE6 = phw.e(l7lVar, 1.0f);
                    apy apyVar6 = new apy("Reset turn by turn free preview");
                    boolean zH8 = wceVar6.h(function1);
                    Object objO8 = wceVar6.o0();
                    if (zH8 || objO8 == pk5Var) {
                        objO8 = new qhm(function1, (byte) 17);
                        wceVar6.R0(objO8);
                    }
                    jy9Var4.y(apyVar6, null, (Function0) objO8, o7lVarE6, null, false, false, null, null, 0, 0, wceVar6, 3120, 4080);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Uri uri3 = (Uri) obj;
                uri3.getClass();
                ((String) obj2).getClass();
                function1.invoke(uri3);
                return Unit.a;
            default:
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    r2j.a(function1, wceVar7, 0);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ de(Function1 function1, int i, byte b) {
        this.b = b;
        this.c = function1;
    }
}
