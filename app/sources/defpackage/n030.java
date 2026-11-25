package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.Window;
import android.webkit.WebView;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.areas.AreaTrailListActivity;
import com.alltrails.alltrails.ui.dialog.ErrorDialog;
import com.alltrails.model.filter.Filter;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n030 implements WebMessageListenerBoundaryInterface, e0l, cm9, a74, zv3, x3e, yzg, vr9 {
    public static final float[] c = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    public Object b;

    public n030(byte b) {
        switch (b) {
            case 7:
                this.b = new CopyOnWriteArrayList();
                break;
            case 10:
                this.b = g94.c;
                break;
            case 16:
                this.b = al6.O(ga10.b);
                break;
            case 18:
                this.b = new ArrayDeque();
                break;
            default:
                this.b = new float[16];
                p(c);
                break;
        }
    }

    @Override // defpackage.cm9
    public void L(String str, String str2) {
        str.getClass();
        str2.getClass();
        AreaTrailListActivity areaTrailListActivity = (AreaTrailListActivity) this.b;
        int i = AreaTrailListActivity.A;
        q06.a((q06) areaTrailListActivity.z.getValue(), "AreaTrailListActivity", str, str2);
    }

    @Override // defpackage.vr9
    public void a(Activity activity, Function0 function0, Function0 function1) {
        activity.getClass();
        function0.invoke();
        Handler handler = (Handler) ((ox50) this.b).c;
        Message messageObtain = Message.obtain(handler, new k31(function1, (byte) 6));
        messageObtain.setAsynchronous(true);
        handler.sendMessageAtFrontOfQueue(messageObtain);
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        return ((lgd) this.b).d.apply(new Object[]{obj});
    }

    @Override // defpackage.vr9
    public void b(Activity activity) {
        activity.getClass();
    }

    public void c(rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1227986524);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(l7l.b) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(this) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            p510.p((h94) this.b, wceVar, (i2 << 6) & 896);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(this, i);
        }
    }

    public File d() {
        File filesDir;
        Context context = (Context) ((WeakReference) this.b).get();
        if (context == null || (filesDir = context.getFilesDir()) == null) {
            return null;
        }
        File file = new File(filesDir.getPath(), "gpx_exports");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public s5x e() {
        return (s5x) ((e6x) this.b).getValue();
    }

    @Override // defpackage.e0l
    public void f(dzk dzkVar, boolean z) {
        hl1 hl1Var;
        il1 il1Var = (il1) this.b;
        dzk dzkVarM = dzkVar.m();
        int i = 0;
        boolean z2 = dzkVarM != dzkVar;
        if (z2) {
            dzkVar = dzkVarM;
        }
        hl1[] hl1VarArr = il1Var.M;
        int length = hl1VarArr != null ? hl1VarArr.length : 0;
        while (true) {
            if (i < length) {
                hl1Var = hl1VarArr[i];
                if (hl1Var != null && hl1Var.h == dzkVar) {
                    break;
                } else {
                    i++;
                }
            } else {
                hl1Var = null;
                break;
            }
        }
        if (hl1Var != null) {
            if (!z2) {
                il1Var.t(hl1Var, z);
            } else {
                il1Var.r(hl1Var.a, hl1Var, dzkVarM);
                il1Var.t(hl1Var, true);
            }
        }
    }

    @Override // defpackage.a74
    public void g(Typeface typeface) {
        az4 az4Var = (az4) this.b;
        if (az4Var.p(typeface)) {
            az4Var.j(false);
        }
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    public Object h() {
        return this.b;
    }

    @Override // defpackage.cm9
    public void i(String str) {
        try {
            ErrorDialog errorDialog = new ErrorDialog();
            Bundle bundle = new Bundle();
            bundle.putString("ERROR_MESSAGE", str);
            errorDialog.setArguments(bundle);
            errorDialog.b0(((AreaTrailListActivity) this.b).getSupportFragmentManager(), "ErrorDialog");
        } catch (IllegalStateException e) {
            y.i("MapLayerMenuSheetFragment", "Unable to display error: " + str, e);
        }
    }

    @Override // defpackage.zv3
    public Type j() {
        return (Type) this.b;
    }

    public vok k() {
        hm2 hm2Var = ((s9) this.b).a;
        ws10 ws10Var = hm2Var.k;
        ws10Var.getClass();
        if (!ws10Var.t()) {
            Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
            locale.getClass();
            return Intrinsics.f(locale.getCountry(), Locale.US.getCountry()) ? vok.Imperial : vok.Metric;
        }
        ws10 ws10Var2 = hm2Var.k;
        ws10Var2.getClass();
        boolean zU = ws10Var2.u();
        if (zU) {
            return vok.Metric;
        }
        if (!zU) {
            return vok.Imperial;
        }
        k530.a();
        return null;
    }

    @Override // defpackage.e0l
    public boolean l(dzk dzkVar) {
        Window.Callback callback;
        il1 il1Var = (il1) this.b;
        if (dzkVar != dzkVar.m() || !il1Var.G || (callback = il1Var.m.getCallback()) == null || il1Var.R) {
            return true;
        }
        callback.onMenuOpened(108, dzkVar);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object m(yk6 yk6Var, pau pauVar, List list) {
        vve vveVar;
        if (yk6Var instanceof vve) {
            vveVar = (vve) yk6Var;
            int i = vveVar.j;
            if ((i & Level.ALL_INT) != 0) {
                vveVar.j = i - Level.ALL_INT;
            } else {
                vveVar = new vve(this, yk6Var);
            }
        } else {
            vveVar = new vve(this, yk6Var);
        }
        vve vveVar2 = vveVar;
        Object objN = vveVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vveVar2.j;
        if (i2 == 0) {
            hzg.W(objN);
            i550 i550Var = (i550) this.b;
            wve wveVar = wve.b;
            vveVar2.j = 1;
            objN = i550Var.n(list, pauVar, true, wveVar, vveVar2);
            if (objN == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objN);
        }
        un3 un3Var = (un3) objN;
        if (un3Var != null) {
            if (un3Var instanceof sn3) {
                return n7u.c;
            }
            if (un3Var instanceof tn3) {
                vei veiVarB = a.b();
                tn3 tn3Var = (tn3) un3Var;
                List list2 = tn3Var.a;
                if (!list2.isEmpty()) {
                    veiVarB.add(new l7u(list2));
                }
                return new n7u(a.a(veiVarB), tn3Var.b);
            }
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object n(Filter filter, String str, yk6 yk6Var) {
        oo4 oo4Var;
        Object next;
        if (yk6Var instanceof oo4) {
            oo4Var = (oo4) yk6Var;
            int i = oo4Var.l;
            if ((i & Level.ALL_INT) != 0) {
                oo4Var.l = i - Level.ALL_INT;
            } else {
                oo4Var = new oo4(this, yk6Var);
            }
        } else {
            oo4Var = new oo4(this, yk6Var);
        }
        Object objB = oo4Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = oo4Var.l;
        if (i2 == 0) {
            hzg.W(objB);
            k1d k1dVar = (k1d) this.b;
            oo4Var.h = filter;
            oo4Var.i = str;
            oo4Var.l = 1;
            objB = k1dVar.b(filter, oo4Var);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = oo4Var.i;
            filter = oo4Var.h;
            hzg.W(objB);
        }
        Iterator it = ((Iterable) objB).iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            List list = ((kw2) next).d;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.f(((vzc) it2.next()).b(), str)) {
                        break loop0;
                    }
                }
            }
        }
        kw2 kw2Var = (kw2) next;
        if (kw2Var == null) {
            return filter;
        }
        if (kw2Var.h() != qzc.MULTI_SELECT) {
            return kw2Var.b(filter);
        }
        for (vzc vzcVar : kw2Var.d) {
            if (Intrinsics.f(vzcVar.b(), str)) {
                return kw2Var.a(filter, vzcVar);
            }
        }
        wg3.r("Collection contains no element matching the predicate.");
        return null;
    }

    public void o(qrv qrvVar) {
        ((tq00) ((sq00) ((Cfor) this.b).get())).a("FIREBASE_APPQUALITY_SESSION", new zaa("json"), new dx9(this)).r(new ws2(qrvVar, n5r.DEFAULT, null), new qfu((byte) 23));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    /* JADX WARN: Code duplicated, block: B:19:0x008f  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b0 A[Catch: JSONException -> 0x00cc, TryCatch #0 {JSONException -> 0x00cc, blocks: (B:20:0x0091, B:22:0x00b0, B:25:0x00b9, B:27:0x00c1, B:29:0x00c8), top: B:43:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00c8 A[Catch: JSONException -> 0x00cc, TRY_LEAVE, TryCatch #0 {JSONException -> 0x00cc, blocks: (B:20:0x0091, B:22:0x00b0, B:25:0x00b9, B:27:0x00c1, B:29:0x00c8), top: B:43:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f2 A[ORIG_RETURN, RETURN] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        evt evtVar;
        evt evtVar2;
        f2w f2wVar;
        HashMap map;
        boolean z2;
        String str;
        String string;
        String string2;
        xt50 xt50Var;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) zi3.n(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        hpk[] hpkVarArr = new hpk[ports.length];
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            hpk hpkVar = new hpk((byte) 23);
            hpkVar.c = (WebMessagePortBoundaryInterface) zi3.n(WebMessagePortBoundaryInterface.class, invocationHandler3);
            hpkVarArr[i] = hpkVar;
        }
        if (k130.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) zi3.n(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type != 0) {
                if (type != 1) {
                    evtVar2 = null;
                } else {
                    evtVar = new evt(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
                }
                if (evtVar2 != null) {
                    JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) zi3.n(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                    f2wVar = (f2w) ((sk40) this.b).b;
                    map = (HashMap) f2wVar.f;
                    z2 = evtVar2.b;
                    if (!z2) {
                        StringBuilder sb = new StringBuilder("Wrong data accessor type detected. ");
                        if (z2) {
                            str = "String";
                        } else if (!z2) {
                            str = "Unknown";
                        } else {
                            str = "ArrayBuffer";
                        }
                        throw new IllegalStateException(u.p(sb, str, " expected, but got String"));
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(evtVar2.c);
                        string = jSONObject.getString("method");
                        string2 = jSONObject.getJSONObject("data").getString("adSessionId");
                        if (!string.equals("startSession")) {
                            f2w.L(f2wVar, string2);
                        } else {
                            if (string.equals("finishSession") || (xt50Var = (xt50) map.get(string2)) == null) {
                                return;
                            }
                            xt50Var.a();
                            map.remove(string2);
                        }
                    } catch (JSONException e) {
                        zu50.a("Error parsing JS message in JavaScriptSessionService.", e);
                        return;
                    }
                }
            }
            evtVar = new evt(webMessagePayloadBoundaryInterface.getAsString());
        } else {
            evtVar = new evt(webMessageBoundaryInterface.getData());
        }
        evtVar2 = evtVar;
        if (evtVar2 != null) {
            JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface2 = (JsReplyProxyBoundaryInterface) zi3.n(JsReplyProxyBoundaryInterface.class, invocationHandler2);
            f2wVar = (f2w) ((sk40) this.b).b;
            map = (HashMap) f2wVar.f;
            z2 = evtVar2.b;
            if (!z2) {
                StringBuilder sb2 = new StringBuilder("Wrong data accessor type detected. ");
                if (z2) {
                    str = "String";
                } else if (!z2) {
                    str = "Unknown";
                } else {
                    str = "ArrayBuffer";
                }
                throw new IllegalStateException(u.p(sb2, str, " expected, but got String"));
            }
            JSONObject jSONObject2 = new JSONObject(evtVar2.c);
            string = jSONObject2.getString("method");
            string2 = jSONObject2.getJSONObject("data").getString("adSessionId");
            if (!string.equals("startSession")) {
                f2w.L(f2wVar, string2);
            } else {
                if (string.equals("finishSession")) {
                    return;
                }
                xt50Var.a();
                map.remove(string2);
            }
        }
    }

    public void p(float[] fArr) {
        if (fArr.length != 16) {
            Log.w("n030", "Cannot set Matrix, invalid data.");
            return;
        }
        for (int i = 0; i < fArr.length; i++) {
            ((float[]) this.b)[i] = fArr[i];
        }
    }

    @Override // defpackage.zv3
    public Object q(s2o s2oVar) {
        je5 je5Var = new je5(s2oVar);
        s2oVar.n0(new pxm(je5Var));
        return je5Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003c  */
    public void r(s5x s5xVar) {
        Object value;
        s5x s5xVar2;
        s5xVar.getClass();
        e6x e6xVar = (e6x) this.b;
        do {
            value = e6xVar.getValue();
            s5xVar2 = (s5x) value;
            if ((s5xVar2 instanceof g0s) || Intrinsics.f(s5xVar2, ga10.b)) {
                s5xVar2 = s5xVar;
            } else if (s5xVar2 instanceof a68) {
                if (s5xVar.a > ((a68) s5xVar2).a) {
                    s5xVar2 = s5xVar;
                }
            } else if (!(s5xVar2 instanceof r1d)) {
                if (s5xVar2 instanceof k4n) {
                    k530.f("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    return;
                } else {
                    k530.a();
                    return;
                }
            }
        } while (!e6xVar.k(value, s5xVar2));
    }

    @Override // defpackage.yzg
    public void s() {
        mgl mglVar;
        kzd kzdVar = (kzd) this.b;
        String strR = x9j.R(kzdVar.v);
        kgt kgtVar = kzdVar.B;
        if (kgtVar == null || (mglVar = kgtVar.g) == null) {
            return;
        }
        mglVar.k(strR);
    }

    public n030(yn10 yn10Var) {
        yn10Var.getClass();
        this.b = yn10Var;
    }

    public n030(Context context) {
        this.b = new WeakReference(context);
    }

    public /* synthetic */ n030(Object obj) {
        this.b = obj;
    }

    public n030(Cfor cfor) {
        cfor.getClass();
        this.b = cfor;
    }
}
