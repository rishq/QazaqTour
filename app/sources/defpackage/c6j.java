package defpackage;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import android.widget.Magnifier;
import androidx.profileinstaller.ProfileInstallReceiver;
import coil.memory.MemoryCache$Key;
import coil.request.NullRequestDataException;
import com.alltrails.alltrails.ui.foryou.ForYouActivity;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.perf.metrics.Counter;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.PerfSession;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class c6j implements bzk, mzn, hdr, llh, dcd {
    public final /* synthetic */ byte b;
    public Object c;

    public c6j(View view) {
        this.b = (byte) 21;
        if (Build.VERSION.SDK_INT < 30) {
            this.c = new c6j((Object) view, (byte) 20);
            return;
        }
        vrw vrwVar = new vrw(view, (byte) 20);
        vrwVar.d = view;
        this.c = vrwVar;
    }

    public static eua e(rcg rcgVar, Throwable th) {
        Drawable drawableB;
        if (th instanceof NullRequestDataException) {
            rcgVar.getClass();
            gq8 gq8Var = rcgVar.D;
            drawableB = g.b(rcgVar, rcgVar.B, gq8Var.l);
            if (drawableB == null) {
                drawableB = g.b(rcgVar, rcgVar.A, gq8Var.k);
            }
        } else {
            drawableB = g.b(rcgVar, rcgVar.A, rcgVar.D.k);
        }
        return new eua(drawableB, rcgVar, th);
    }

    public static rox z(x1s x1sVar, rcg rcgVar, MemoryCache$Key memoryCache$Key, fyk fykVar) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(rcgVar.a.getResources(), fykVar.a);
        b98 b98Var = b98.MEMORY_CACHE;
        Map map = fykVar.b;
        Object obj = map.get("coil#disk_cache_key");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("coil#is_sampled");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean z = false;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Bitmap.Config[] configArr = i.a;
        if (x1sVar != null && x1sVar.g) {
            z = true;
        }
        return new rox(bitmapDrawable, rcgVar, b98Var, memoryCache$Key, str, zBooleanValue, z);
    }

    public dbo A(rcg rcgVar, dhw dhwVar) {
        Bitmap.Config config;
        List list = rcgVar.i;
        Bitmap.Config config2 = rcgVar.g;
        if ((!list.isEmpty() && !w52.t(config2, i.a)) || (config2 == (config = Bitmap.Config.HARDWARE) && config2 == config && !rcgVar.m)) {
            config2 = Bitmap.Config.ARGB_8888;
        }
        ut3 ut3Var = dhwVar.a;
        dg9 dg9Var = dg9.c;
        return new dbo(rcgVar.a, config2, null, dhwVar, (ut3Var.equals(dg9Var) || dhwVar.b.equals(dg9Var)) ? xtu.FIT : rcgVar.x, g.a(rcgVar), rcgVar.n && rcgVar.i.isEmpty() && config2 != Bitmap.Config.ALPHA_8, true, rcgVar.f, rcgVar.k, rcgVar.l, rcgVar.y, rcgVar.o, rcgVar.p, rcgVar.q);
    }

    @Override // defpackage.llh
    public void B(ckl cklVar, Object obj) {
        j0s j0sVar = (j0s) this.c;
        String strB = cklVar.b();
        if ("k".equals(strB)) {
            if (obj instanceof Integer) {
                j0sVar.h = blh.getById(((Integer) obj).intValue());
                return;
            }
            return;
        }
        if ("mv".equals(strB)) {
            if (obj instanceof int[]) {
                j0sVar.b = (int[]) obj;
            }
        } else {
            if ("xs".equals(strB)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    j0sVar.c = str;
                    return;
                }
                return;
            }
            if (!"xi".equals(strB)) {
                "pn".equals(strB);
            } else if (obj instanceof Integer) {
                j0sVar.d = ((Integer) obj).intValue();
            }
        }
    }

    public tuv C(JSONObject jSONObject) throws JSONException {
        jvv c56Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            c56Var = new ug5();
        } else {
            c56Var = new c56((byte) 28);
        }
        return c56Var.b((qyx) this.c, jSONObject);
    }

    public dyg D(s39 s39Var, a41 a41Var) {
        long j;
        boolean z;
        long jF;
        qjj qjjVar = (qjj) this.c;
        ArrayList arrayList = (ArrayList) s39Var.c;
        qjj qjjVar2 = new qjj(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            usq usqVar = (usq) arrayList.get(i);
            long j2 = usqVar.a;
            tsq tsqVar = (tsq) qjjVar.c(j2);
            if (tsqVar == null) {
                j = usqVar.b;
                jF = usqVar.d;
                z = false;
            } else {
                long j3 = tsqVar.a;
                j = j3;
                z = tsqVar.c;
                jF = a41Var.F(tsqVar.b);
            }
            long j4 = usqVar.a;
            int i2 = i;
            ArrayList arrayList2 = arrayList;
            int i3 = size;
            qjjVar2.g(j4, new ssq(j4, usqVar.b, usqVar.d, usqVar.e, usqVar.f, j, jF, z, usqVar.g, usqVar.i, usqVar.j, usqVar.k, usqVar.l, usqVar.m));
            boolean z2 = usqVar.e;
            if (z2) {
                qjjVar.g(j2, new tsq(usqVar.b, usqVar.c, z2));
            } else {
                qjjVar.h(j2);
            }
            i = i2 + 1;
            arrayList = arrayList2;
            size = i3;
        }
        return new dyg(qjjVar2, s39Var, (byte) 0);
    }

    @Override // defpackage.llh
    public mlh E(ckl cklVar) {
        String strB = cklVar.b();
        if ("d1".equals(strB)) {
            return new h0s(this, (byte) 0);
        }
        if ("d2".equals(strB)) {
            return new h0s(this, (byte) 1);
        }
        return null;
    }

    @Override // defpackage.llh
    public llh F(jn4 jn4Var, ckl cklVar) {
        return null;
    }

    public void G() {
        View viewFindViewById;
        View view = (View) this.c;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new ygg(viewFindViewById, (byte) 1));
    }

    public void H(float f, long j, long j2) {
        ((Magnifier) this.c).show(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    public dbo I(dbo dboVar) {
        boolean z;
        boolean z2;
        Bitmap.Config config = dboVar.b;
        eu3 eu3Var = dboVar.o;
        Bitmap.Config config2 = Bitmap.Config.HARDWARE;
        if (eu3Var.getReadEnabled()) {
            g3y g3yVar = (g3y) this.c;
            synchronized (g3yVar) {
                g3yVar.a();
                z2 = g3yVar.f;
            }
            if (z2) {
                z = false;
            } else {
                eu3Var = eu3.DISABLED;
                z = true;
            }
        } else {
            z = false;
        }
        return z ? new dbo(dboVar.a, config, dboVar.c, dboVar.d, dboVar.e, dboVar.f, dboVar.g, dboVar.h, dboVar.i, dboVar.j, dboVar.k, dboVar.l, dboVar.m, dboVar.n, eu3Var) : dboVar;
    }

    public jaz b() {
        List listUnmodifiableList;
        gaz gazVarM = jaz.M();
        gazVarM.s(((Trace) this.c).e);
        gazVarM.q(((Trace) this.c).l.b);
        Trace trace = (Trace) this.c;
        gazVarM.r(trace.l.b(trace.m));
        for (Counter counter : ((Trace) this.c).f.values()) {
            gazVarM.p(counter.c.get(), counter.b);
        }
        ArrayList arrayList = ((Trace) this.c).i;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                gazVarM.o(new c6j(it.next(), (byte) 26).b());
            }
        }
        Map<String, String> attributes = ((Trace) this.c).getAttributes();
        gazVarM.k();
        ((jaz) gazVarM.c).L().putAll(attributes);
        Trace trace2 = (Trace) this.c;
        synchronized (trace2.h) {
            try {
                ArrayList arrayList2 = new ArrayList();
                for (PerfSession perfSession : trace2.h) {
                    if (perfSession != null) {
                        arrayList2.add(perfSession);
                    }
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            } catch (Throwable th) {
                throw th;
            }
        }
        xup[] xupVarArrB = PerfSession.b(listUnmodifiableList);
        if (xupVarArrB != null) {
            List listAsList = Arrays.asList(xupVarArrB);
            gazVarM.k();
            ((jaz) gazVarM.c).w(listAsList);
        }
        return (jaz) gazVarM.i();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
        jj9.setOnce(((wjn) this.c).e, cj9Var);
    }

    public r1s d() {
        uh9 uh9VarC;
        oh9 oh9Var = (oh9) this.c;
        zh9 zh9Var = (zh9) oh9Var.d;
        synchronized (zh9Var) {
            oh9Var.d(true);
            uh9VarC = zh9Var.c(((sh9) oh9Var.c).a);
        }
        if (uh9VarC != null) {
            return new r1s(uh9VarC);
        }
        return null;
    }

    @Override // defpackage.dcd
    public float f(float f, float f2, long j) {
        return ((pbd) this.c).a(f2).a(j / 1000000) + f;
    }

    @Override // defpackage.mzn
    public void g(Object obj) {
        ((wjn) this.c).lazySet(obj);
    }

    @Override // defpackage.hdr
    public void h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.hdr
    public void i(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.c).setResultCode(i);
    }

    public wbd k(int i) {
        switch (this.b) {
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((hcd[]) this.c)[i];
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return (hcd) this.c;
            default:
                return (wbd) this.c;
        }
    }

    @Override // defpackage.bzk
    public boolean n(dzk dzkVar, MenuItem menuItem) {
        tpl tplVar = ((BottomNavigationView) this.c).g;
        if (tplVar != null) {
            v23 v23Var = (v23) tplVar;
            menuItem.getClass();
            v23Var.F.a(Integer.valueOf(menuItem.getItemId()));
            if (menuItem.getItemId() != v23Var.N()) {
                String strZ = s39.z("Bottom Navigation Item Selected");
                String strValueOf = String.valueOf(menuItem.getTitle());
                HashMap map = new HashMap();
                r01.d(fbu.k("menu", map, strValueOf, strZ), !map.isEmpty() ? new HashMap(map) : null);
                int itemId = menuItem.getItemId();
                if (itemId == com.alltrails.alltrails.R.id.navigation_explore) {
                    v23Var.J().b(new w((byte) 11));
                    gn.d(v23Var);
                    v23Var.overridePendingTransition(0, 0);
                    return true;
                }
                if (itemId == com.alltrails.alltrails.R.id.navigation_for_you) {
                    v2y v2yVar = gn.a;
                    int i = ForYouActivity.M;
                    Intent intentF = tb20.F(v23Var);
                    intentF.setFlags(196608);
                    v23Var.startActivity(intentF);
                    v23Var.overridePendingTransition(0, 0);
                    return true;
                }
                if (itemId == com.alltrails.alltrails.R.id.navigation_record) {
                    v23Var.J().b(new w((byte) 25));
                    gn.g(v23Var, mm0.BottomNav, null, null, 122);
                    v23Var.overridePendingTransition(com.alltrails.alltrails.R.anim.slide_up_in, com.alltrails.alltrails.R.anim.slide_up_out);
                    return true;
                }
                if (itemId == com.alltrails.alltrails.R.id.navigation_community) {
                    gn.c(v23Var, null);
                    v23Var.overridePendingTransition(0, 0);
                    return true;
                }
                if (itemId != com.alltrails.alltrails.R.id.navigation_saved) {
                    return true;
                }
                v23Var.J().b(new uln((byte) 26));
                gn.j(v23Var, null);
                v23Var.overridePendingTransition(0, 0);
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.dcd
    public float o() {
        return 0.0f;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void onError(Throwable th) {
        wjn wjnVar = (wjn) this.c;
        jj9.dispose(wjnVar.d);
        wjnVar.b.onError(th);
    }

    @Override // defpackage.dcd
    public long p(float f) {
        pbd pbdVar = (pbd) this.c;
        float[] fArr = z51.a;
        return ((long) (Math.exp(z51.a(f, pbdVar.a * pbdVar.b) / (((double) qbd.a) - 1.0d)) * 1000.0d)) * 1000000;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0047 A[PHI: r8
  0x0047: PHI (r8v4 boolean) = (r8v1 boolean), (r8v0 boolean), (r8v0 boolean) binds: [B:34:0x0083, B:29:0x006e, B:18:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0106 A[PHI: r16 r17 r18
  0x0106: PHI (r16v1 fyk) = (r16v0 fyk), (r16v0 fyk), (r16v2 fyk) binds: [B:66:0x0103, B:61:0x00f7, B:54:0x00e2] A[DONT_GENERATE, DONT_INLINE]
  0x0106: PHI (r17v2 fyk) = (r17v1 fyk), (r17v1 fyk), (r17v3 fyk) binds: [B:66:0x0103, B:61:0x00f7, B:54:0x00e2] A[DONT_GENERATE, DONT_INLINE]
  0x0106: PHI (r18v2 double) = (r18v1 double), (r18v1 double), (r18v3 double) binds: [B:66:0x0103, B:61:0x00f7, B:54:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    public fyk q(rcg rcgVar, MemoryCache$Key memoryCache$Key, dhw dhwVar, xtu xtuVar) {
        fyk fykVarE;
        fyk fykVar;
        double d;
        fyk fykVar2;
        if (rcgVar.o.getReadEnabled()) {
            y1s y1sVar = (y1s) ((u1s) this.c).c.getValue();
            if (y1sVar != null) {
                fykVarE = y1sVar.a.e(memoryCache$Key);
                if (fykVarE == null) {
                    fykVarE = y1sVar.b.e(memoryCache$Key);
                }
            } else {
                fykVarE = null;
            }
            if (fykVarE != null) {
                Bitmap bitmap = fykVarE.a;
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                boolean zEquals = false;
                if (config != Bitmap.Config.HARDWARE || rcgVar.m) {
                    Object obj = fykVarE.b.get("coil#is_sampled");
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    if (!Intrinsics.f(dhwVar, dhw.c)) {
                        String str = (String) memoryCache$Key.c.get("coil#transformation_size");
                        if (str != null) {
                            zEquals = str.equals(dhwVar.toString());
                            fykVar = fykVarE;
                            fykVar2 = null;
                        } else {
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            ut3 ut3Var = dhwVar.a;
                            int i = ut3Var instanceof cg9 ? ((cg9) ut3Var).c : Integer.MAX_VALUE;
                            ut3 ut3Var2 = dhwVar.b;
                            int i2 = ut3Var2 instanceof cg9 ? ((cg9) ut3Var2).c : Integer.MAX_VALUE;
                            double dV = p45.v(width, height, i, i2, xtuVar);
                            boolean zA = g.a(rcgVar);
                            if (zA) {
                                double d2 = dV > 1.0d ? 1.0d : dV;
                                fykVar = fykVarE;
                                fykVar2 = null;
                                d = 1.0d;
                                if (Math.abs(((double) i) - (((double) width) * d2)) > 1.0d && Math.abs(((double) i2) - (d2 * ((double) height))) > 1.0d) {
                                    if ((dV != d || zA) && (dV <= d || !zBooleanValue)) {
                                    }
                                }
                            } else {
                                fykVar = fykVarE;
                                d = 1.0d;
                                fykVar2 = null;
                                if ((i != Integer.MIN_VALUE && i != Integer.MAX_VALUE && Math.abs(i - width) > 1) || (i2 != Integer.MIN_VALUE && i2 != Integer.MAX_VALUE && Math.abs(i2 - height) > 1)) {
                                    if (dV != d) {
                                    }
                                }
                            }
                            zEquals = true;
                        }
                    } else if (zBooleanValue) {
                        fykVar = fykVarE;
                        fykVar2 = null;
                    } else {
                        fykVar = fykVarE;
                        fykVar2 = null;
                        zEquals = true;
                    }
                } else {
                    fykVar = fykVarE;
                    fykVar2 = null;
                }
                return zEquals ? fykVar : fykVar2;
            }
        }
        return null;
    }

    public Boolean r() {
        Bundle bundle = (Bundle) this.c;
        if (bundle.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(bundle.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    @Override // defpackage.dcd
    public float s(float f, float f2) {
        pbd pbdVar = (pbd) this.c;
        float[] fArr = z51.a;
        float f3 = pbdVar.a;
        float f4 = pbdVar.b;
        double dA = z51.a(f2, f3 * f4);
        double d = qbd.a;
        return (Math.signum(f2) * ((float) (Math.exp((d / (d - 1.0d)) * dA) * ((double) (f3 * f4))))) + f;
    }

    @Override // defpackage.dcd
    public float t(long j, float f) {
        return ((pbd) this.c).a(f).b(j / 1000000);
    }

    public long u() {
        Magnifier magnifier = (Magnifier) this.c;
        return (((long) magnifier.getWidth()) << 32) | (((long) magnifier.getHeight()) & 4294967295L);
    }

    public void v() {
        View view = (View) this.c;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public void x(String str, LinkedHashMap linkedHashMap) {
        c9j c9jVar = (c9j) this.c;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), ((tc0) entry.getValue()).toString()));
        }
        ln1.f0((to6) c9jVar.c, null, null, new ed1(c9jVar, str, sjk.l(arrayList), null, (byte) 12), 3);
    }

    public MemoryCache$Key y(rcg rcgVar, Object obj, dbo dboVar, lxa lxaVar) {
        String strA;
        Map map;
        MemoryCache$Key memoryCache$Key = rcgVar.e;
        List list = rcgVar.i;
        if (memoryCache$Key != null) {
            return memoryCache$Key;
        }
        List list2 = ((u1s) this.c).k.c;
        int size = list2.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                strA = null;
                break;
            }
            Pair pair = (Pair) list2.get(i);
            hih hihVar = (hih) pair.b;
            if (((Class) pair.c).isAssignableFrom(obj.getClass())) {
                hihVar.getClass();
                strA = hihVar.a(obj, dboVar);
                if (strA != null) {
                    break;
                }
            }
            i++;
        }
        if (strA == null) {
            return null;
        }
        Map map2 = rcgVar.y.b;
        if (map2.isEmpty()) {
            map = aaa.b;
            map.getClass();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                ((k3p) ((Map.Entry) it.next()).getValue()).getClass();
            }
            map = linkedHashMap;
        }
        if (list.isEmpty() && map.isEmpty()) {
            return new MemoryCache$Key(strA);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
        List list3 = list;
        if (!list3.isEmpty()) {
            int size2 = list3.size();
            for (int i2 = 0; i2 < size2; i2++) {
                linkedHashMap2.put(fbu.f(i2, "coil#transformation_"), ((qo00) list.get(i2)).b());
            }
            linkedHashMap2.put("coil#transformation_size", dboVar.d.toString());
        }
        return new MemoryCache$Key(strA, linkedHashMap2);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public void a() {
    }

    @Override // defpackage.llh
    public void l() {
    }

    @Override // defpackage.bzk
    public void j(dzk dzkVar) {
    }

    public c6j(bgn bgnVar) {
        this.b = (byte) 15;
        bgnVar.getClass();
        this.c = bgnVar;
    }

    public c6j(HomepageActivity homepageActivity) {
        this.b = (byte) 16;
        homepageActivity.getClass();
        this.c = homepageActivity;
    }

    public c6j(u1s u1sVar, g3y g3yVar) {
        this.b = (byte) 17;
        this.c = g3yVar;
    }

    public c6j(Context context) {
        this.b = (byte) 0;
        context.getClass();
        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        this.c = bundle == null ? Bundle.EMPTY : bundle;
    }

    public c6j(j39 j39Var) {
        this.b = (byte) 22;
        this.c = new pbd(hxw.a, j39Var);
    }

    public c6j(u1s u1sVar, c6j c6jVar) {
        this.b = (byte) 2;
        this.c = u1sVar;
    }

    public /* synthetic */ c6j(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.llh
    public void m(ckl cklVar, mn4 mn4Var) {
    }

    public c6j(WindowInsetsController windowInsetsController) {
        this.b = (byte) 21;
        vrw vrwVar = new vrw(null, (byte) 20);
        vrwVar.e = windowInsetsController;
        this.c = vrwVar;
    }

    public c6j(byte b) {
        this.b = b;
        switch (b) {
            case 19:
                break;
            default:
                this.c = new qjj((Object) null);
                break;
        }
    }

    public c6j(oa20 oa20Var) {
        this.b = (byte) 24;
        this.c = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), oa20Var);
    }

    public c6j(float f, float f2, af1 af1Var) {
        this.b = (byte) 27;
        int iB = af1Var.b();
        hcd[] hcdVarArr = new hcd[iB];
        for (int i = 0; i < iB; i++) {
            hcdVarArr[i] = new hcd(f, f2, af1Var.a(i));
        }
        this.c = hcdVarArr;
    }

    public c6j(float f, float f2) {
        this.b = (byte) 28;
        this.c = new hcd(f, f2, 0.01f);
    }

    @Override // defpackage.llh
    public void w(ckl cklVar, jn4 jn4Var, ckl cklVar2) {
    }
}
