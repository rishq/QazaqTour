package defpackage;

import android.content.Context;
import android.location.Location;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.Log;
import android.view.View;
import androidx.compose.runtime.b;
import androidx.work.impl.WorkDatabase_Impl;
import ch.qos.logback.classic.Level;
import com.amplitude.core.platform.DestinationPlugin;
import com.amplitude.core.platform.EventPlugin;
import com.amplitude.core.platform.Plugin;
import com.amplitude.core.platform.plugins.AmplitudeDestination;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.common.a;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.tasks.Task;
import com.google.firebase.encoders.EncodingException;
import io.reactivex.exceptions.CompositeException;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class k930 implements c9a, d0x, hfw, iys, AppSetIdClient {
    public static final iao e = new iao();
    public static final hao f = new hao();
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;

    public k930(byte b) {
        this.b = b;
        switch (b) {
            case 3:
                this.c = new Location("CalculateGeodeticBearingAndroid-from");
                this.d = new Location("CalculateGeodeticBearingAndroid-to");
                break;
            case 12:
                this.c = new ConcurrentHashMap();
                this.d = new ConcurrentHashMap();
                break;
            case 13:
                break;
            case 18:
                this.c = new LinkedHashMap();
                this.d = new LinkedHashMap();
                break;
            case 22:
                this.c = sjk.e(new Pair(njq.Before, new ktk()), new Pair(njq.Enrichment, new ktk()), new Pair(njq.Destination, new ktk()), new Pair(njq.Utility, new ktk()), new Pair(njq.Observe, new ktk()));
                new ConcurrentHashMap();
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                this.c = new cil(new Reference[16]);
                this.d = new ReferenceQueue();
                break;
            default:
                this.c = new mgl();
                this.d = new puv();
                w(f);
                break;
        }
    }

    public void A(int i, ps4 ps4Var) throws IOException {
        Iterator it = (Iterator) this.c;
        while (true) {
            Map.Entry entry = (Map.Entry) this.d;
            if (entry == null || ((the) entry.getKey()).b >= i) {
                return;
            }
            the theVar = (the) ((Map.Entry) this.d).getKey();
            Object value = ((Map.Entry) this.d).getValue();
            ovc ovcVar = ovc.c;
            c730 c730Var = theVar.c;
            short s = theVar.b;
            if (theVar.d) {
                for (Object obj : (List) value) {
                    if (c730Var == c730.GROUP) {
                        ps4Var.z(s, 3);
                        ((s4) obj).f(ps4Var);
                        ps4Var.z(s, 4);
                    } else {
                        ps4Var.z(s, c730Var.getWireType());
                        ovc.k(ps4Var, c730Var, obj);
                    }
                }
            } else if (c730Var == c730.GROUP) {
                ps4Var.z(s, 3);
                ((s4) value).f(ps4Var);
                ps4Var.z(s, 4);
            } else {
                ps4Var.z(s, c730Var.getWireType());
                ovc.k(ps4Var, c730Var, value);
            }
            if (it.hasNext()) {
                this.d = (Map.Entry) it.next();
            } else {
                this.d = null;
            }
        }
    }

    @Override // defpackage.c9a
    public Object a() {
        return (sc10) this.c;
    }

    @Override // defpackage.c9a
    public boolean b(CharSequence charSequence, int i, int i2, h510 h510Var) {
        if ((h510Var.c & 4) > 0) {
            return true;
        }
        if (((sc10) this.c) == null) {
            this.c = new sc10(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((c66) this.d).getClass();
        ((sc10) this.c).setSpan(new i510(h510Var), i, i2, 33);
        return true;
    }

    @Override // defpackage.hfw
    public void c(cj9 cj9Var) {
        switch (this.b) {
            case 20:
                ((hfw) this.c).c(cj9Var);
                break;
            default:
                ((hfw) this.c).c(cj9Var);
                break;
        }
    }

    public void d(Plugin plugin) {
        plugin.a(k());
        njq type = plugin.getD();
        if (type == null) {
            type = njq.Enrichment;
        }
        ktk ktkVar = (ktk) ((Map) this.c).get(type);
        if (ktkVar != null) {
            ktkVar.a.add(plugin);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e1, code lost:
    
        if (r9.e(r10, (defpackage.lbt) r12, r0) == r1) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [y9a] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(java.util.Set r10, defpackage.lbt r11, defpackage.yk6 r12) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k930.e(java.util.Set, lbt, yk6):java.lang.Object");
    }

    public void f(Function1 function1) {
        Iterator it = ((Map) this.c).entrySet().iterator();
        while (it.hasNext()) {
            ktk ktkVar = (ktk) ((Map.Entry) it.next()).getValue();
            ht3 ht3Var = new ht3(function1, (byte) 4);
            ktkVar.getClass();
            for (Plugin plugin : ktkVar.a) {
                plugin.getClass();
                ht3Var.invoke(plugin);
            }
        }
    }

    public d33 g(njq njqVar, d33 d33Var) {
        njqVar.getClass();
        ktk ktkVar = (ktk) ((Map) this.c).get(njqVar);
        if (d33Var == null) {
            return d33Var;
        }
        if (ktkVar == null) {
            return null;
        }
        for (Plugin plugin : ktkVar.a) {
            if (d33Var != null) {
                if (plugin instanceof DestinationPlugin) {
                    try {
                        DestinationPlugin destinationPlugin = (DestinationPlugin) plugin;
                        k930 k930Var = destinationPlugin.c;
                        if (destinationPlugin.e) {
                            d33 d33VarG = k930Var.g(njq.Enrichment, k930Var.g(njq.Before, d33Var));
                            if (d33VarG != null) {
                                if (d33VarG instanceof z9g) {
                                    ((AmplitudeDestination) destinationPlugin).h((z9g) d33VarG);
                                } else {
                                    ((AmplitudeDestination) destinationPlugin).h(d33VarG);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } else {
                    if (!(plugin instanceof EventPlugin)) {
                        if (plugin != null) {
                            d33Var = plugin.c(d33Var);
                        } else {
                            plugin.getClass();
                            if (plugin.c(d33Var) == null) {
                            }
                        }
                    }
                    d33Var = null;
                }
            }
        }
        return d33Var;
    }

    @Override // com.google.android.gms.appset.AppSetIdClient
    public Task getAppSetIdInfo() {
        return ((cz60) this.c).getAppSetIdInfo().continueWithTask(new fe20(this, (byte) 12));
    }

    public void h() {
        String str = (String) this.c;
        try {
            new File((File) ((lxc) this.d).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    public void i(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap map = (HashMap) this.c;
        xnr xnrVar = new xnr(byteArrayOutputStream, map, (HashMap) this.d);
        fgn fgnVar = (fgn) map.get(obj.getClass());
        if (fgnVar != null) {
            fgnVar.a(obj, xnrVar);
            return;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }

    public View j(int i, int i2, int i3, int i4) {
        View viewF;
        ej20 ej20Var = (ej20) this.d;
        tjs tjsVar = (tjs) this.c;
        int iD = tjsVar.d();
        int iC = tjsVar.c();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            switch (tjsVar.a) {
                case 0:
                    viewF = tjsVar.b.F(i);
                    break;
                default:
                    viewF = tjsVar.b.F(i);
                    break;
            }
            int iB = tjsVar.b(viewF);
            int iA = tjsVar.a(viewF);
            ej20Var.b = iD;
            ej20Var.c = iC;
            ej20Var.d = iB;
            ej20Var.e = iA;
            if (i3 != 0) {
                ej20Var.a = i3;
                if (ej20Var.a()) {
                    return viewF;
                }
            }
            if (i4 != 0) {
                ej20Var.a = i4;
                if (ej20Var.a()) {
                    view = viewF;
                }
            }
            i += i5;
        }
        return view;
    }

    public va0 k() {
        va0 va0Var = (va0) this.d;
        if (va0Var != null) {
            return va0Var;
        }
        Intrinsics.l("amplitude");
        throw null;
    }

    public File l() {
        File file;
        File file2 = (File) this.c;
        if (file2 != null) {
            return file2;
        }
        synchronized (this) {
            try {
                file = (File) this.c;
                if (file == null) {
                    a3d a3dVar = (a3d) this.d;
                    a3dVar.a();
                    file = new File(a3dVar.a.getFilesDir(), "PersistedInstallation." + ((a3d) this.d).d() + ".json");
                    this.c = file;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object m(long j, yk6 yk6Var) {
        tx5 tx5Var;
        if (yk6Var instanceof tx5) {
            tx5Var = (tx5) yk6Var;
            int i = tx5Var.j;
            if ((i & Level.ALL_INT) != 0) {
                tx5Var.j = i - Level.ALL_INT;
            } else {
                tx5Var = new tx5(this, yk6Var);
            }
        } else {
            tx5Var = new tx5(this, yk6Var);
        }
        Object obj = tx5Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tx5Var.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        yza yzaVar = (yza) this.d;
        ii1 ii1Var = new ii1(this, j, null, (byte) 5);
        tr1 tr1Var = new tr1((byte) 11);
        tx5Var.j = 1;
        Object objA = yzaVar.a(ii1Var, tr1Var, tx5Var);
        return objA == vo6Var ? vo6Var : objA;
    }

    @Override // defpackage.iys
    public /* synthetic */ void n(mh1 mh1Var, hey heyVar) {
        ((zg50) mh1Var).e((CurrentLocationRequest) this.c, (h74) this.d, heyVar);
    }

    public mok o() {
        return (mok) ((nqw) ((uhl) this.d)).getValue();
    }

    @Override // defpackage.hfw
    public void onError(Throwable th) {
        Object objApply;
        switch (this.b) {
            case 20:
                try {
                    ((tew) this.d).d.accept(th);
                } catch (Throwable th2) {
                    hvo.K(th2);
                    th = new CompositeException(th, th2);
                }
                ((hfw) this.c).onError(th);
                break;
            default:
                hfw hfwVar = (hfw) this.c;
                xe5 xe5Var = (xe5) this.d;
                x3e x3eVar = (x3e) xe5Var.e;
                if (x3eVar != null) {
                    try {
                        objApply = x3eVar.apply(th);
                    } catch (Throwable th3) {
                        hvo.K(th3);
                        hfwVar.onError(new CompositeException(th, th3));
                        return;
                    }
                } else {
                    objApply = xe5Var.c;
                }
                if (objApply != null) {
                    hfwVar.onSuccess(objApply);
                } else {
                    NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
                    nullPointerException.initCause(th);
                    hfwVar.onError(nullPointerException);
                }
                break;
        }
    }

    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        switch (this.b) {
            case 20:
                ((hfw) this.c).onSuccess(obj);
                break;
            default:
                ((hfw) this.c).onSuccess(obj);
                break;
        }
    }

    public void p(ju2 ju2Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", ju2Var.a);
            jSONObject.put("Status", ju2Var.b.ordinal());
            jSONObject.put("AuthToken", ju2Var.c);
            jSONObject.put("RefreshToken", ju2Var.d);
            jSONObject.put("TokenCreationEpochInSecs", ju2Var.f);
            jSONObject.put("ExpiresInSecs", ju2Var.e);
            jSONObject.put("FisError", ju2Var.g);
            a3d a3dVar = (a3d) this.d;
            a3dVar.a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", a3dVar.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(l())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public gfw q(List list) {
        list.getClass();
        sfk sfkVar = (sfk) this.c;
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((s0k) it.next()).i()));
        }
        Set setQ0 = CollectionsKt.Q0(arrayList);
        sfkVar.getClass();
        setQ0.getClass();
        return new bfw(new rew(new qbc(setQ0, sfkVar, true), (byte) 0), new e42(new j0b((byte) 5), (byte) 11), 1 == true ? 1 : 0).l((q0b) this.d);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object r(yk6 yk6Var) {
        vi1 vi1Var;
        if (yk6Var instanceof vi1) {
            vi1Var = (vi1) yk6Var;
            int i = vi1Var.j;
            if ((i & Level.ALL_INT) != 0) {
                vi1Var.j = i - Level.ALL_INT;
            } else {
                vi1Var = new vi1(this, yk6Var);
            }
        } else {
            vi1Var = new vi1(this, yk6Var);
        }
        Object objK0 = vi1Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vi1Var.j;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(objK0);
                ect ectVar = gct.c;
                io6 io6Var = (io6) this.c;
                wi1 wi1Var = new wi1(this, continuation, (byte) 0);
                vi1Var.j = 1;
                objK0 = ln1.K0(io6Var, wi1Var, vi1Var);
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
            Set set = (Set) objK0;
            ect ectVar2 = gct.c;
            return set;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            return new fct(th);
        }
    }

    public double s(vie vieVar, vie vieVar2) {
        Location location = (Location) this.c;
        location.setLatitude(vieVar.b);
        location.setLongitude(vieVar.c);
        Location location2 = (Location) this.d;
        location2.setLatitude(vieVar2.b);
        location2.setLongitude(vieVar2.c);
        return location.bearingTo(location2);
    }

    public boolean t(View view) {
        ej20 ej20Var = (ej20) this.d;
        tjs tjsVar = (tjs) this.c;
        int iD = tjsVar.d();
        int iC = tjsVar.c();
        int iB = tjsVar.b(view);
        int iA = tjsVar.a(view);
        ej20Var.b = iD;
        ej20Var.c = iC;
        ej20Var.d = iB;
        ej20Var.e = iA;
        ej20Var.a = 24579;
        return ej20Var.a();
    }

    public lag u() {
        c9j c9jVar = (c9j) this.d;
        c9jVar.getClass();
        Properties properties = (Properties) c9jVar.d;
        return new lag(properties.getProperty("user_id", null), properties.getProperty("device_id", null));
    }

    @Override // defpackage.d0x
    public StackTraceElement[] v(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        d0x[] d0xVarArr = (d0x[]) this.c;
        StackTraceElement[] stackTraceElementArrV = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            d0x d0xVar = d0xVarArr[i];
            if (stackTraceElementArrV.length <= 1024) {
                break;
            }
            stackTraceElementArrV = d0xVar.v(stackTraceElementArr);
        }
        return stackTraceElementArrV.length > 1024 ? ((pk5) this.d).v(stackTraceElementArrV) : stackTraceElementArrV;
    }

    public void w(a930 a930Var) {
        puv puvVar = (puv) this.d;
        ((mgl) this.c).i(a930Var);
        if (a930Var instanceof iao) {
            puvVar.h((iao) a930Var);
        } else if (a930Var instanceof gao) {
            puvVar.i(((gao) a930Var).j);
        }
    }

    public ju2 x() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(l());
            while (true) {
                try {
                    int i = fileInputStream.read(bArr, 0, 16384);
                    if (i < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        k2q k2qVar = k2q.ATTEMPT_MIGRATION;
        int iOptInt = jSONObject.optInt("Status", k2qVar.ordinal());
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i2 = ju2.h;
        lxc lxcVar = new lxc();
        lxcVar.f = 0L;
        lxcVar.u(k2qVar);
        lxcVar.e = 0L;
        lxcVar.a = strOptString;
        lxcVar.u(k2q.values()[iOptInt]);
        lxcVar.c = strOptString2;
        lxcVar.d = strOptString3;
        lxcVar.f = Long.valueOf(jOptLong);
        lxcVar.e = Long.valueOf(jOptLong2);
        lxcVar.g = strOptString4;
        return lxcVar.i();
    }

    public void y(apv apvVar) {
        tfj tfjVar = (tfj) this.d;
        tfj.i(tfjVar, "OauthTokenHandlerImpl", "writing identity auth token: " + apvVar, null, 12);
        fhz.p((m930) this.c, new egn((Object) apvVar, (byte) 1));
        tfj.i(tfjVar, "OauthTokenHandlerImpl", "writing identity auth token: " + apvVar, null, 12);
    }

    public void z(String str) {
        str.getClass();
        tfj tfjVar = (tfj) this.d;
        tfj.i(tfjVar, "OauthTokenHandlerImpl", "writing identity refresh token: ".concat(dpv.a(str)), null, 12);
        m930 m930Var = (m930) this.c;
        try {
            ct10 ct10VarI = m930Var.i();
            if (ct10VarI != null) {
                bt10 bt10Var = (bt10) ct10VarI.u();
                bt10Var.k();
                ((ct10) bt10Var.c).P0(str);
                m930Var.n((ct10) bt10Var.i());
            }
        } catch (Exception e2) {
            y.b("UserDataManagerProto", "cannot performUpdateUserData", e2);
        }
        tfj.i(tfjVar, "OauthTokenHandlerImpl", "writing identity refresh token: written", null, 12);
    }

    public /* synthetic */ k930(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public k930(Context context) {
        rt60 rt60Var;
        this.b = (byte) 27;
        this.c = new cz60(context, a.getInstance());
        synchronized (rt60.class) {
            rt60Var = rt60.e;
            if (rt60Var == null) {
                Context applicationContext = context.getApplicationContext();
                rt60Var = new rt60();
                ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
                rt60Var.c = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                rt60Var.d = Executors.newSingleThreadExecutor();
                rt60Var.b = applicationContext;
                scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new v31(rt60Var, (byte) 18), 0L, 86400L, TimeUnit.SECONDS);
                rt60.e = rt60Var;
            }
        }
        this.d = rt60Var;
    }

    public k930(nag nagVar) throws IOException {
        this.b = (byte) 8;
        this.c = nagVar;
        File file = nagVar.d;
        hzg.o(file);
        c9j c9jVar = new c9j(file, nagVar.e, nagVar.f);
        this.d = c9jVar;
        File file2 = (File) c9jVar.e;
        if (file2.exists()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    ((Properties) c9jVar.d).load(fileInputStream);
                    Unit unit = Unit.a;
                    fileInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(fileInputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                file2.delete();
                zgj zgjVar = (zgj) c9jVar.c;
                if (zgjVar != null) {
                    zgjVar.error("Failed to load property file with path " + file2.getAbsolutePath() + ", error stacktrace: " + lza.b(th3));
                }
                file2.getParentFile().mkdirs();
                file2.createNewFile();
            }
        } else {
            file2.getParentFile().mkdirs();
            file2.createNewFile();
        }
        c9j c9jVar2 = (c9j) this.d;
        String str = ((nag) this.c).b;
        String property = ((Properties) c9jVar2.d).getProperty("api_key", null);
        if (!(property == null ? true : property.equals(str))) {
            List listJ = iz4.j("user_id", "device_id", "api_key", "experiment_api_key");
            c9jVar2.getClass();
            listJ.getClass();
            Iterator it = listJ.iterator();
            while (it.hasNext()) {
                ((Properties) c9jVar2.d).remove((String) it.next());
            }
            c9jVar2.v();
        }
        c9jVar2.t("api_key", str);
    }

    public k930(p56 p56Var, yza yzaVar) {
        this.b = (byte) 4;
        p56Var.getClass();
        yzaVar.getClass();
        this.c = p56Var;
        this.d = yzaVar;
    }

    public k930(sfk sfkVar, q0b q0bVar) {
        this.b = (byte) 10;
        sfkVar.getClass();
        this.c = sfkVar;
        this.d = q0bVar;
    }

    public k930(m930 m930Var, tfj tfjVar) {
        this.b = (byte) 15;
        tfjVar.getClass();
        this.c = m930Var;
        this.d = tfjVar;
    }

    public k930(io6 io6Var, p56 p56Var) {
        this.b = (byte) 2;
        io6Var.getClass();
        p56Var.getClass();
        this.c = io6Var;
        this.d = p56Var;
    }

    public k930(WorkDatabase_Impl workDatabase_Impl) {
        this.b = (byte) 0;
        this.c = workDatabase_Impl;
        this.d = new r39(workDatabase_Impl, false, (byte) 3);
    }

    public k930(d0x[] d0xVarArr) {
        this.b = (byte) 14;
        this.c = d0xVarArr;
        this.d = new pk5((byte) 17);
    }

    public k930(bvh bvhVar, mok mokVar) {
        this.b = (byte) 11;
        this.c = bvhVar;
        this.d = b.d(mokVar, vlf.t);
    }

    public /* synthetic */ k930(ddw ddwVar, hfw hfwVar, byte b) {
        this.b = b;
        this.d = ddwVar;
        this.c = hfwVar;
    }

    public k930(a3d a3dVar) {
        this.b = (byte) 16;
        this.d = a3dVar;
    }

    public k930(z930 z930Var) {
        this.b = (byte) 6;
        Context context = (Context) z930Var.c;
        int iO = p45.O(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (iO != 0) {
            this.c = "Unity";
            String string = context.getResources().getString(iO);
            this.d = string;
            String strL = rr4.l("Unity Editor version is: ", string);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", strL, null);
                return;
            }
            return;
        }
        if (context.getAssets() != null) {
            try {
                InputStream inputStreamOpen = context.getAssets().open("flutter_assets/NOTICES.Z");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                this.c = "Flutter";
                this.d = null;
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Development platform is: Flutter", null);
                    return;
                }
                return;
            } catch (IOException unused) {
            }
        }
        this.c = null;
        this.d = null;
    }

    public k930(tjs tjsVar) {
        this.b = (byte) 24;
        this.c = tjsVar;
        ej20 ej20Var = new ej20();
        ej20Var.a = 0;
        this.d = ej20Var;
    }

    public k930(she sheVar) {
        this.b = (byte) 9;
        ovc ovcVar = sheVar.b;
        ovcVar.getClass();
        Iterator it = ((c52) ovcVar.a.entrySet()).iterator();
        this.c = it;
        if (it.hasNext()) {
            this.d = (Map.Entry) it.next();
        }
    }
}
