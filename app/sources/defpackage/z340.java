package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Bundle;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import androidx.preference.Preference;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.apiclient.IQazaqTourAuthenticationService;
import com.qazaqtour.qazaqtour.ui.dialog.ErrorDialog;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsFragment;
import com.qazaqtour.qazaqtour.util.debugdrawer.loglevel.LogLevelPickerFragment;
import com.qazaqtour.tagcloud.TagCloud;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.CameraOptions;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class z340 implements bzq, cm9, ho00, zv3, cf30, vfy, ztw, yzg, thy, l7o, lo20 {
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final /* synthetic */ byte b;
    public Object c;

    public z340(byte b) {
        this.b = b;
        switch (b) {
            case 6:
                SharedPreferences sharedPreferences = y8c.a().getSharedPreferences("com.facebook.AuthenticationTokenManager.SharedPreferences", 0);
                sharedPreferences.getClass();
                sharedPreferences.getClass();
                this.c = sharedPreferences;
                return;
            case 17:
                this.c = new HashSet();
                return;
            case 19:
                this.c = (SmallDisplaySizeQuirk) lb9.a.d(SmallDisplaySizeQuirk.class);
                return;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                this.c = new c3e(5, 1.0f, false, (byte) 0);
                return;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                i5b.a.getClass();
                Object value = h5b.c.getValue();
                value.getClass();
                this.c = (i5b) value;
                return;
            default:
                if ("-_.~".matches(".*[0-9A-Za-z].*")) {
                    k530.l("Alphanumeric ASCII characters are always 'safe' and should not be escaped.");
                    throw null;
                }
                char[] charArray = "-_.~".toCharArray();
                int iMax = 122;
                for (char c : charArray) {
                    iMax = Math.max((int) c, iMax);
                }
                boolean[] zArr = new boolean[iMax + 1];
                for (int i = 48; i <= 57; i++) {
                    zArr[i] = true;
                }
                for (int i2 = 65; i2 <= 90; i2++) {
                    zArr[i2] = true;
                }
                for (int i3 = 97; i3 <= 122; i3++) {
                    zArr[i3] = true;
                }
                for (char c2 : charArray) {
                    zArr[c2] = true;
                }
                this.c = zArr;
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static z340 A(Context context) {
        if (context == null) {
            return null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        z340 z340Var = new z340((byte) 0, (boolean) (0 == true ? 1 : 0));
        if (connectivityManager != null) {
            try {
                connectivityManager.registerDefaultNetworkCallback(new vgw(z340Var, (byte) 1));
                return z340Var;
            } catch (RuntimeException unused) {
                synchronized (z340.class) {
                    z340Var.c = null;
                }
            }
        }
        return z340Var;
    }

    @Override // defpackage.thy
    public String G() {
        return thy.H(fbu.f(((mlb) this.c).a, "index_"));
    }

    @Override // defpackage.cm9
    public void L(String str, String str2) {
        str.getClass();
        str2.getClass();
        q06.a(((g23) this.c).h, "BaseActivityTrailCardClickController", str, str2);
    }

    @Override // defpackage.ztw
    public vtw b() {
        mt2 mt2VarA = (mt2) this.c;
        if (mt2VarA == null) {
            vtw vtwVar = (vtw) ri6.current().b(oo3.i);
            if (vtwVar == null) {
                vtwVar = yjr.b;
            }
            mt2VarA = vtwVar.a();
            this.c = mt2VarA;
        }
        return vtw.I(mt2VarA);
    }

    @Override // defpackage.ztw
    public ztw c() {
        this.c = mt2.g;
        return this;
    }

    @Override // defpackage.cf30
    public float d() {
        return 1.0f;
    }

    @Override // defpackage.ho00
    public n030 e() {
        float[] fArrH0 = x2j.h0(((sz4) this.c).a.j());
        n030 n030Var = new n030();
        n030Var.b = new float[16];
        n030Var.p(fArrH0);
        return n030Var;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00cd  */
    @Override // defpackage.vfy
    public void g(eaz eazVar, ruw ruwVar, ivw ivwVar) {
        zc8 zc8Var;
        switch (this.b) {
            case 16:
                ed8 ed8Var = (ed8) this.c;
                eazVar.getClass();
                ruwVar.getClass();
                if (ivwVar instanceof jvw) {
                    jvw jvwVar = (jvw) ivwVar;
                    String str = jvwVar.b;
                    bqj bqjVar = new bqj();
                    bqjVar.put("source.tag", str);
                    Map map = jvwVar.e;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map.size()));
                    for (Map.Entry entry : map.entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue().toString());
                    }
                    bqjVar.putAll(linkedHashMap);
                    Throwable th = jvwVar.d;
                    if (th != null) {
                        bqjVar.put("throwable_type", th.getClass().getSimpleName());
                        String message = th.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        bqjVar.put("throwable_message", message);
                    }
                    bqj bqjVarB = bqjVar.b();
                    Object obj = null;
                    bqj bqjVar2 = !bqjVarB.isEmpty() ? bqjVarB : null;
                    String strS = ed8.s(eazVar, ruwVar);
                    yc8 yc8Var = zc8.Companion;
                    qfj qfjVar = jvwVar.a;
                    yc8Var.getClass();
                    qfjVar.getClass();
                    for (Object obj2 : zc8.getEntries()) {
                        if (((zc8) obj2).getLogWriterLevel() == qfjVar) {
                            obj = obj2;
                            zc8Var = (zc8) obj;
                            if (zc8Var == null) {
                                zc8Var = zc8.d;
                            }
                            ed8Var.b(new pc8(strS, zc8Var, jvwVar.c, bqjVar2, ((Number) ed8Var.e.invoke()).longValue()));
                            break;
                        }
                    }
                    zc8Var = (zc8) obj;
                    if (zc8Var == null) {
                        zc8Var = zc8.d;
                    }
                    ed8Var.b(new pc8(strS, zc8Var, jvwVar.c, bqjVar2, ((Number) ed8Var.e.invoke()).longValue()));
                    break;
                }
                break;
            default:
                eazVar.getClass();
                ruwVar.getClass();
                ((mpd) ((f8a) ((i7a) this.c).c).i).g(eazVar, ruwVar, ivwVar);
                break;
        }
    }

    @Override // defpackage.thy
    public String getName() {
        return "TrailCard";
    }

    @Override // defpackage.cm9
    public void i(String str) {
        try {
            ErrorDialog errorDialog = new ErrorDialog();
            Bundle bundle = new Bundle();
            bundle.putString("ERROR_MESSAGE", str);
            errorDialog.setArguments(bundle);
            errorDialog.b0(((g23) this.c).d.getChildFragmentManager(), "ErrorDialog");
        } catch (IllegalStateException e) {
            y.i("BaseActivityTrailCardClickController", "Unable to display error: " + str, e);
        }
    }

    @Override // defpackage.zv3
    public Type j() {
        return (Type) this.c;
    }

    @Override // defpackage.cf30
    public float l() {
        Float f = (Float) ((g24) this.c).a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f != null && f.floatValue() >= 1.0f) {
            return f.floatValue();
        }
        return 1.0f;
    }

    @Override // defpackage.vfy
    public void n(eaz eazVar, ruw ruwVar, hvw hvwVar) {
        byte b = this.b;
        eazVar.getClass();
        ruwVar.getClass();
        switch (b) {
            case 16:
                ed8 ed8Var = (ed8) this.c;
                String strS = ed8.s(eazVar, ruwVar);
                ruw ruwVar2 = ruwVar.b;
                ed8Var.b(new qc8(((Number) ed8Var.e.invoke()).longValue(), strS, ruwVar2 != null ? ed8.s(eazVar, ruwVar2) : null, hvwVar.a));
                break;
            default:
                i7a i7aVar = (i7a) this.c;
                ((gw7) i7aVar.e).A(new gd8((Object) i7aVar, (Object) eazVar, (Object) hvwVar, (byte) 7));
                break;
        }
    }

    @Override // defpackage.lo20
    public Cancelable o(lng lngVar, do20 do20Var) {
        CameraOptions cameraOptions = (CameraOptions) lngVar.c;
        cameraOptions.getClass();
        return (Cancelable) ((w41) this.c).invoke(cameraOptions, do20Var);
    }

    @Override // defpackage.l7o
    public /* synthetic */ void onSuccess(Object obj) {
        ((z5) this.c).invoke(obj);
    }

    @Override // defpackage.cf30
    public Rect p() {
        Rect rect = (Rect) ((g24) this.c).a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        rect.getClass();
        return rect;
    }

    @Override // defpackage.zv3
    public Object q(s2o s2oVar) {
        je5 je5Var = new je5(s2oVar);
        s2oVar.n0(new xp30(je5Var));
        return je5Var;
    }

    @Override // defpackage.bzq
    public void r(Preference preference) {
        QazaqTourSettingsFragment qazaqtourSettingsFragment = (QazaqTourSettingsFragment) this.c;
        q qVarRequireActivity = qazaqtourSettingsFragment.requireActivity();
        qVarRequireActivity.getClass();
        y childFragmentManager = qazaqtourSettingsFragment.getChildFragmentManager();
        childFragmentManager.getClass();
        if (qVarRequireActivity.isFinishing() || qVarRequireActivity.isDestroyed() || childFragmentManager.F("LogLevelPickerFragment") != null) {
            return;
        }
        a aVar = new a(childFragmentManager);
        LogLevelPickerFragment.u.getClass();
        aVar.j(0, new LogLevelPickerFragment(), "LogLevelPickerFragment", 1);
        aVar.h(true, true);
    }

    @Override // defpackage.yzg
    public void s() {
        fz9 fz9Var = (fz9) this.c;
        TagCloud tagCloud = fz9Var.C;
        tagCloud.getClass();
        List<h6y> tags = tagCloud.getTags();
        i60 i60Var = fz9Var.y;
        if (i60Var != null) {
            ((mgl) i60Var.g).k(tags);
        }
    }

    @Override // defpackage.ztw
    public ztw t(ri6 ri6Var) {
        this.c = vtw.m(ri6Var).a();
        return this;
    }

    public boolean u() {
        return ((AtomicBoolean) this.c).get();
    }

    public ContentResolver v() {
        Context context = (Context) ((WeakReference) this.c).get();
        if (context != null) {
            return context.getContentResolver();
        }
        return null;
    }

    public vf3 w(ma maVar) {
        final en2 en2Var = (en2) this.c;
        final String str = maVar.a;
        final String str2 = maVar.b;
        final String str3 = maVar.c;
        final String str4 = maVar.d;
        final Double d2 = maVar.e;
        final Double d3 = maVar.f;
        final boolean z = maVar.g;
        final Boolean bool = maVar.h;
        final pg2 pg2Var = maVar.i;
        final String str5 = maVar.j;
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new vf3(new uin() { // from class: tm2
            @Override // defpackage.uin
            public final void f(ihn ihnVar) {
                hvp hvpVar = new hvp("AuthenticationWorker", "register");
                pg2 pg2Var2 = pg2Var;
                IQazaqTourAuthenticationService.RegisterRequest registerRequest = new IQazaqTourAuthenticationService.RegisterRequest(str, str2, str3, str4, d2, d3, z, bool, pg2Var2.a, str5, null, pg2Var2.b, 1024, null);
                en2 en2Var2 = en2Var;
                en2Var2.b.b();
                en2Var2.h.a(cn1.k0(ln1.l0(en2Var2.a.register(registerRequest)), new wm2(hvpVar, ihnVar, (byte) 1), null, new xm2(hvpVar, en2Var2, ihnVar, (byte) 1), 2));
            }
        }, (byte) 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object x(x3b x3bVar, yk6 yk6Var) {
        hwe hweVar;
        if (yk6Var instanceof hwe) {
            hweVar = (hwe) yk6Var;
            int i = hweVar.j;
            if ((i & Level.ALL_INT) != 0) {
                hweVar.j = i - Level.ALL_INT;
            } else {
                hweVar = new hwe(this, yk6Var);
            }
        } else {
            hweVar = new hwe(this, yk6Var);
        }
        Object objK0 = hweVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hweVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            pi9 pi9Var = pi9.a;
            yn8 yn8Var = yn8.b;
            x61 x61Var = new x61((Object) this, (Object) x3bVar, continuation, (byte) 6);
            hweVar.j = 1;
            objK0 = ln1.K0(yn8Var, x61Var, hweVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    @Override // defpackage.vfy
    public void y(eaz eazVar, ruw ruwVar, hvw hvwVar) {
        byte b = this.b;
        eazVar.getClass();
        ruwVar.getClass();
        switch (b) {
            case 16:
                ed8 ed8Var = (ed8) this.c;
                ed8Var.b(new oc8(ed8.s(eazVar, ruwVar), ((Number) ed8Var.e.invoke()).longValue()));
                return;
            default:
                i7a i7aVar = (i7a) this.c;
                gw7 gw7Var = (gw7) i7aVar.e;
                synchronized (gw7Var.c) {
                    h7a h7aVar = (h7a) gw7Var.f;
                    h7aVar.getClass();
                    i7aVar.s(h7aVar, new g7a(eazVar, hvwVar.getName()), false);
                    Unit unit = Unit.a;
                }
                return;
        }
    }

    public void z() {
        ((AtomicBoolean) this.c).set(true);
    }

    @Override // defpackage.cf30
    public void k() {
    }

    @Override // defpackage.cf30
    public void a(TotalCaptureResult totalCaptureResult) {
    }

    @Override // defpackage.cf30
    public void f(c04 c04Var) {
    }

    @Override // defpackage.ztw
    public ztw h(long j) {
        return this;
    }

    @Override // defpackage.ztw
    public ztw m(tuw tuwVar) {
        return this;
    }

    public /* synthetic */ z340(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public z340(cgn cgnVar) {
        this.b = (byte) 28;
        cgnVar.getClass();
        this.c = cgnVar;
    }

    public z340(Context context) {
        this.b = HttpConstants.CR;
        this.c = new WeakReference(context);
    }

    public z340(Function0 function0) {
        this.b = (byte) 9;
        function0.getClass();
        this.c = function0;
    }

    public z340(String str, Bundle bundle) {
        Uri uriK;
        this.b = (byte) 15;
        bundle = bundle == null ? new Bundle() : bundle;
        if (str.equals("context_choose")) {
            y8c y8cVar = y8c.a;
            uriK = bb20.k(String.format("%s", Arrays.copyOf(new Object[]{"fb.gg"}, 1)), Intrinsics.j(str, "/dialog/"), bundle);
        } else {
            uriK = bb20.k(e78.z(), y8c.d() + "/dialog/" + str, bundle);
        }
        this.c = uriK;
    }

    public z340(boolean z) {
        this.b = (byte) 5;
        this.c = new AtomicBoolean(z);
    }

    public /* synthetic */ z340(byte b, boolean z) {
        this.b = b;
    }

    public z340(jkh jkhVar) {
        this.b = (byte) 25;
        this.c = (CaptureSessionOnClosedNotCalledQuirk) jkhVar.d(CaptureSessionOnClosedNotCalledQuirk.class);
    }
}
