package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.alltrails.alltrails.ui.user.editprofile.EditProfileFragment;
import com.alltrails.infra.db.database.content.DatabaseContent_Impl;
import com.alltrails.infra.db.database.logging.DatabaseLogging_Impl;
import com.alltrails.infra.db.database.usercontent.DatabaseUserContent_Impl;
import com.alltrails.infra.map.data.offline.DatabaseDownloadStatus_Impl;
import com.alltrails.shared.custom.route.gallery.ui.b;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p37 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p37(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object fctVar;
        Object fctVar2;
        Object fctVar3;
        byte b = this.b;
        byte b2 = 1;
        int i = 3;
        Object fctVar4 = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        Object obj = this.c;
        switch (b) {
            case 0:
                dl20 dl20Var = ((f47) obj).c;
                dl20Var.getClass();
                z37 z37Var = new z37("Failed to delete account.");
                qxa qxaVar = dl20Var.c;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(z37Var);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) z37Var, (Continuation) (z ? 1 : 0), (byte) 29), 3);
                return Unit.a;
            case 1:
                return (amg) ((wvh) obj).get();
            case 2:
                ((kv20) obj).invoke();
                return Unit.a;
            case 3:
                spu spuVar = ((yq7) obj).q;
                spuVar.getClass();
                zt9 zt9Var = spuVar.b;
                String str = (String) zt9Var.h("custom_route_editor_session_id");
                if (str != null) {
                    return str;
                }
                String string = (String) zt9Var.h("custom_route_editor_session_id_saved_state");
                if (string == null) {
                    string = UUID.randomUUID().toString();
                    spuVar.c(string, "custom_route_editor_session_id_saved_state");
                    string.getClass();
                }
                return string;
            case 4:
                b bVar = (b) obj;
                return new gv6(isg.G(new hbe(new bpy(R.string.gallery_segment_control_tour), bVar.B6().c, bVar.B6().d, bVar.B6().e, bVar.B6().f >= 3)), (byte) 2);
            case 5:
                return (w4x) ((gw7) obj).c;
            case 6:
                return new dc8((DatabaseContent_Impl) obj);
            case 7:
                return new lc8((DatabaseDownloadStatus_Impl) obj);
            case 8:
                return new id8((DatabaseLogging_Impl) obj);
            case 9:
                return new rd8((DatabaseUserContent_Impl) obj);
            case 10:
                uhl uhlVar = ((kf8) obj).a.a;
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case 11:
                ze8 ze8Var = (ze8) obj;
                ln1.f0(ze8Var.i, null, null, new or(ze8Var, z2 ? 1 : 0, (byte) 23), 3);
                return Unit.a;
            case 12:
                return Boolean.valueOf(((bp1) obj).a());
            case 13:
                ((qjy) obj).close();
                return Unit.a;
            case 14:
                ((jtn) obj).a.invoke();
                return Unit.a;
            case 15:
                el20 el20Var = ((EditProfileFragment) obj).f;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 16:
                w07 w07Var = (w07) obj;
                e6x e6xVar = w07Var.c;
                e6x e6xVar2 = (e6x) w07Var.f;
                byte b3 = 4;
                return p45.G(ued.c(j740.v(ut3.g0(e6xVar, e6xVar2, ((zt9) w07Var.h).u(), new m11(b3, z4 ? 1 : 0, b2))), new jz(z3 ? 1 : 0, w07Var, new nfd(e6xVar, e6xVar2, new fd(i, (Continuation) (z5 ? 1 : 0), (byte) 10)), b3)), (io6) w07Var.k);
            case 17:
                lcw lcwVar = ((t2a) obj).e;
                return new vie(lcwVar.getLatitude(), lcwVar.getLongitude(), (n3l) null);
            case 18:
                vmd.a((vmd) obj);
                return Boolean.TRUE;
            case 19:
                return ((qsa) ((psa) ((hlg) obj).b)).b();
            case 20:
                j7a j7aVar = (j7a) obj;
                v2y v2yVar = j7aVar.f;
                String str2 = ((nsa) v2yVar.getValue()).a;
                t4w t4wVar = (t4w) j7aVar.c;
                t4wVar.b(new uk(str2, (byte) 24));
                t4wVar.b(new uk(((nsa) v2yVar.getValue()).x, (byte) 25));
                return Unit.a;
            case 21:
                g8a g8aVar = (g8a) obj;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    ect ectVar = gct.c;
                    Class.forName("okhttp3.OkHttpClient", false, e3o.class.getClassLoader());
                    fctVar = Boolean.TRUE;
                    break;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                Boolean bool = Boolean.FALSE;
                boolean z6 = fctVar instanceof fct;
                Object obj2 = fctVar;
                if (z6) {
                    obj2 = bool;
                }
                linkedHashMap.put("emb.okhttp3", String.valueOf(((Boolean) obj2).booleanValue()));
                try {
                    Class<?> cls = Class.forName("okhttp3.OkHttp", false, e3o.class.getClassLoader());
                    Object obj3 = cls.getField("VERSION").get(cls);
                    if (obj3 != null) {
                        fctVar4 = obj3.toString();
                    }
                    break;
                } catch (Throwable th2) {
                    ect ectVar3 = gct.c;
                    fctVar4 = new fct(th2);
                }
                boolean z7 = fctVar4 instanceof fct;
                Object obj4 = fctVar4;
                if (z7) {
                    obj4 = "";
                }
                String str3 = (String) obj4;
                String str4 = str3 != null ? str3 : "";
                if (str4.length() > 0) {
                    linkedHashMap.put("emb.okhttp3_on_classpath", str4);
                }
                try {
                    fctVar2 = dnh.g.toString();
                    break;
                } catch (Throwable th3) {
                    ect ectVar4 = gct.c;
                    fctVar2 = new fct(th3);
                }
                boolean z8 = fctVar2 instanceof fct;
                String str5 = "unknown";
                Object obj5 = fctVar2;
                if (z8) {
                    obj5 = "unknown";
                }
                linkedHashMap.put("emb.kotlin_on_classpath", obj5);
                try {
                    fctVar3 = String.valueOf(ut3.z0(g8aVar.a));
                    break;
                } catch (Throwable th4) {
                    ect ectVar5 = gct.c;
                    fctVar3 = new fct(th4);
                }
                Object obj6 = str5;
                if (!(fctVar3 instanceof fct)) {
                    obj6 = fctVar3;
                }
                linkedHashMap.put("emb.is_emulator", obj6);
                return linkedHashMap;
            case 22:
                return ((j8a) obj).h();
            case 23:
                Map mapF = ((t4w) ((l8a) obj).a).f("io.embrace.session.properties");
                if (mapF == null) {
                    return new LinkedHashMap();
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(mapF.size()));
                for (Map.Entry entry : mapF.entrySet()) {
                    linkedHashMap2.put(entry.getKey(), new k8a((String) entry.getValue(), pkr.PERMANENT));
                }
                return new LinkedHashMap(linkedHashMap2);
            case 24:
                ((qhb) obj).h.invoke(MapOptionsArgs.InitialTab.Conditions);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((uab) obj).A1();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ws10 ws10Var = ((ekb) obj).j.a.k;
                ws10Var.getClass();
                return Long.valueOf(ws10Var.p());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                pub pubVar = (pub) obj;
                q3c q3cVar = pubVar.a;
                if (!((Boolean) q3cVar.B2.b.getValue()).booleanValue() && ((s5w) pubVar.b.n.b.getValue()).a.a == f7w.Hidden && !pubVar.c.D6()) {
                    pubVar.b(f7w.Collapsed, false);
                    q3cVar.V6();
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                xyb xybVar = (xyb) obj;
                return new ehb(xybVar.c, xybVar.d);
            default:
                return al6.J(f.d(ln1.f(), (CoroutineContext) ((v2y) ((zk60) obj).c).getValue()));
        }
    }
}
