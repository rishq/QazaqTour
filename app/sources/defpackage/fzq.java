package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.database.Cursor;
import android.location.Location;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import androidx.work.impl.WorkDatabase;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import com.alltrails.alltrails.R;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.android.gms.cloudmessaging.zzd;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.a;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fzq implements oe5, pox, ten, ctu, nsx, hfw, x3o {
    public static final pk5 e = new pk5(14);
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;

    public fzq(byte b) {
        this.b = b;
        switch (b) {
            case 13:
                this.c = new Object();
                break;
            case 16:
                this.c = new cil(new bvh[16]);
                break;
            case 23:
                this.c = new s7x();
                this.d = new onj(16);
                break;
            default:
                d7i d7iVar = d7i.ERROR;
                d7iVar.getClass();
                this.c = d7iVar;
                this.d = "Experiment";
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x006f, TryCatch #0 {IOException -> 0x006f, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:25:0x005b), top: B:30:0x0000 }] */
    public static fzq O(String... strArr) {
        String str;
        try {
            cs3[] cs3VarArr = new cs3[strArr.length];
            fm3 fm3Var = new fm3();
            for (int i = 0; i < strArr.length; i++) {
                String str2 = strArr[i];
                String[] strArr2 = mah.f;
                fm3Var.H(34);
                int length = str2.length();
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = str2.charAt(i3);
                    if (cCharAt < 128) {
                        str = strArr2[cCharAt];
                        if (str != null) {
                            if (i2 < i3) {
                                fm3Var.X(i2, i3, str2);
                            }
                            fm3Var.Y(str);
                            i2 = i3 + 1;
                        }
                    } else {
                        if (cCharAt == 8232) {
                            str = "\\u2028";
                        } else if (cCharAt == 8233) {
                            str = "\\u2029";
                        }
                        if (i2 < i3) {
                            fm3Var.X(i2, i3, str2);
                        }
                        fm3Var.Y(str);
                        i2 = i3 + 1;
                    }
                }
                if (i2 < length) {
                    fm3Var.X(i2, length, str2);
                }
                fm3Var.H(34);
                fm3Var.readByte();
                cs3VarArr[i] = fm3Var.o0(fm3Var.c);
            }
            String[] strArr3 = (String[]) strArr.clone();
            int i4 = cbo.e;
            return new fzq(strArr3, j740.O(cs3VarArr), (byte) 12);
        } catch (IOException e2) {
            k530.h(e2);
            return null;
        }
    }

    public static long e(JSONObject jSONObject) throws JSONException {
        long j = jSONObject.getLong("$rowId");
        jSONObject.put("event_id", j);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("library");
        if (jSONObjectOptJSONObject != null) {
            jSONObject.put("library", jSONObjectOptJSONObject.getString("name") + '/' + jSONObjectOptJSONObject.getString("version"));
        }
        Object objOpt = jSONObject.opt("timestamp");
        if (objOpt != null) {
            jSONObject.put(RtspHeaders.Values.TIME, objOpt);
        }
        Object objOpt2 = jSONObject.opt("uuid");
        if (objOpt2 != null) {
            jSONObject.put("insert_id", objOpt2);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("api_properties");
        if (jSONObjectOptJSONObject2 != null) {
            Object objOpt3 = jSONObjectOptJSONObject2.opt("androidADID");
            if (objOpt3 != null) {
                jSONObject.put("adid", objOpt3);
            }
            Object objOpt4 = jSONObjectOptJSONObject2.opt("android_app_set_id");
            if (objOpt4 != null) {
                jSONObject.put("android_app_set_id", objOpt4);
            }
            Object objOpt5 = jSONObjectOptJSONObject2.opt("productId");
            if (objOpt5 != null) {
                jSONObject.put("productId", objOpt5);
            }
            Object objOpt6 = jSONObjectOptJSONObject2.opt("quantity");
            if (objOpt6 != null) {
                jSONObject.put("quantity", objOpt6);
            }
            Object objOpt7 = jSONObjectOptJSONObject2.opt("price");
            if (objOpt7 != null) {
                jSONObject.put("price", objOpt7);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("location");
            if (jSONObjectOptJSONObject3 != null) {
                Object objOpt8 = jSONObjectOptJSONObject3.opt("lat");
                if (objOpt8 != null) {
                    jSONObject.put("location_lat", objOpt8);
                }
                Object objOpt9 = jSONObjectOptJSONObject3.opt("lng");
                if (objOpt9 != null) {
                    jSONObject.put("location_lng", objOpt9);
                }
            }
        }
        Object objOpt10 = jSONObject.opt("$productId");
        if (objOpt10 != null) {
            jSONObject.put("productId", objOpt10);
        }
        Object objOpt11 = jSONObject.opt("$quantity");
        if (objOpt11 != null) {
            jSONObject.put("quantity", objOpt11);
        }
        Object objOpt12 = jSONObject.opt("$price");
        if (objOpt12 != null) {
            jSONObject.put("price", objOpt12);
        }
        Object objOpt13 = jSONObject.opt("$revenueType");
        if (objOpt13 != null) {
            jSONObject.put("revenueType", objOpt13);
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [n7l] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [n7l] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [cil] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [cil] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static void i(bvh bvhVar) {
        if (bvhVar.Q > 0) {
            if (bvhVar.H.d == xuh.Idle && !bvhVar.q() && !bvhVar.r() && !bvhVar.R && bvhVar.J()) {
                n7l n7lVar = (n7l) bvhVar.G.g;
                if ((n7lVar.e & 256) != 0) {
                    while (n7lVar != null) {
                        if ((n7lVar.d & 256) != 0) {
                            ?? T0 = n7lVar;
                            ?? cilVar = 0;
                            while (T0 != 0) {
                                if (T0 instanceof w0f) {
                                    w0f w0fVar = (w0f) T0;
                                    w0fVar.J(ln1.w0(w0fVar, 256));
                                } else if ((T0.d & 256) != 0 && (T0 instanceof du8)) {
                                    n7l n7lVar2 = ((du8) T0).q;
                                    int i = 0;
                                    T0 = T0;
                                    cilVar = cilVar;
                                    while (n7lVar2 != null) {
                                        if ((n7lVar2.d & 256) != 0) {
                                            i++;
                                            cilVar = cilVar;
                                            if (i == 1) {
                                                T0 = n7lVar2;
                                            } else {
                                                if (cilVar == 0) {
                                                    cilVar = new cil(new n7l[16]);
                                                }
                                                if (T0 != 0) {
                                                    cilVar.c(T0);
                                                    T0 = 0;
                                                }
                                                cilVar.c(n7lVar2);
                                            }
                                        }
                                        n7lVar2 = n7lVar2.g;
                                        T0 = T0;
                                        cilVar = cilVar;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                T0 = ln1.t0(cilVar);
                            }
                        }
                        if ((n7lVar.e & 256) == 0) {
                            break;
                        } else {
                            n7lVar = n7lVar.g;
                        }
                    }
                }
            }
            bvhVar.P = false;
            cil cilVarA = bvhVar.A();
            Object[] objArr = cilVarA.b;
            int i2 = cilVarA.d;
            for (int i3 = 0; i3 < i2; i3++) {
                i((bvh) objArr[i3]);
            }
        }
    }

    public boolean A(z66 z66Var, vmh vmhVar, zkr zkrVar) {
        z9l z9lVar = (z9l) this.c;
        ykr ykrVar = zkrVar.d;
        int i = ykrVar == null ? -1 : jg1.a[ykrVar.ordinal()];
        if (i != 10) {
            if (i != 13) {
                return Intrinsics.f(z66Var.a(z9lVar), vmhVar);
            }
            if (z66Var instanceof p52) {
                p52 p52Var = (p52) z66Var;
                if (((List) p52Var.b()).size() == zkrVar.l.size()) {
                    vmh vmhVarG = z9lVar.d().g(vmhVar);
                    if (vmhVarG != null) {
                        Iterable iterableH = iz4.h((Collection) p52Var.b());
                        if ((iterableH instanceof Collection) && ((Collection) iterableH).isEmpty()) {
                            return true;
                        }
                        Iterator it = iterableH.iterator();
                        while (((oug) it).d) {
                            int iNextInt = ((hug) it).nextInt();
                            z66 z66Var2 = (z66) ((List) p52Var.b()).get(iNextInt);
                            zkr zkrVar2 = (zkr) zkrVar.l.get(iNextInt);
                            zkrVar2.getClass();
                            if (!A(z66Var2, vmhVarG, zkrVar2)) {
                            }
                        }
                        return true;
                    }
                }
            }
            bwm.m(z66Var, "Deserialized ArrayValue should have the same number of elements as the original array value: ");
            return false;
        }
        do4 do4VarC = vmhVar.c0().C();
        x9l x9lVar = do4VarC instanceof x9l ? (x9l) do4VarC : null;
        if (x9lVar == null) {
            return true;
        }
        ckl cklVar = zkh.e;
        if (zkh.b(x9lVar, j2x.Q)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:68:0x0104  */
    /* JADX WARN: Code duplicated, block: B:71:0x0114  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0121, code lost:
    
        if (((defpackage.l91) r9).g(r1) == r2) goto L73;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object B(defpackage.yk6 r10) {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fzq.B(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    public CctBackendFactory C(String str) {
        Bundle bundle;
        Object obj;
        Map map = (Map) this.d;
        if (map == null) {
            Context context = (Context) this.c;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                } else {
                    ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                    if (serviceInfo == null) {
                        Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                    } else {
                        bundle = serviceInfo.metaData;
                    }
                    if (bundle == null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap map2 = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            obj = bundle.get(str2);
                            if (!(obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String strTrim = str3.trim();
                                    if (!strTrim.isEmpty()) {
                                        map2.put(strTrim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = map2;
                    }
                    this.d = map;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            bundle = null;
            if (bundle == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                map = Collections.EMPTY_MAP;
            } else {
                HashMap map3 = new HashMap();
                while (r6.hasNext()) {
                    obj = bundle.get(str2);
                    if (!(obj instanceof String)) {
                    }
                }
                map = map3;
            }
            this.d = map;
        }
        String str4 = (String) map.get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e2) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e2);
            return null;
        } catch (IllegalAccessException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (InstantiationException e4) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e4);
            return null;
        } catch (NoSuchMethodException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        } catch (InvocationTargetException e6) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e6);
            return null;
        }
    }

    public Long D(String str) {
        bvt bvtVar = (bvt) this.c;
        ivt ivtVarA = ivt.a(1, "SELECT long_value FROM Preference where `key`=?");
        ivtVarA.r0(1, str);
        bvtVar.b();
        Cursor cursorA0 = khg.A0(bvtVar, ivtVarA, false);
        try {
            Long lValueOf = null;
            if (cursorA0.moveToFirst() && !cursorA0.isNull(0)) {
                lValueOf = Long.valueOf(cursorA0.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorA0.close();
            ivtVarA.b();
        }
    }

    public String E(String str) {
        String str2 = (String) this.d;
        Resources resources = (Resources) this.c;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public void F(ezq ezqVar) {
        bvt bvtVar = (bvt) this.c;
        bvtVar.b();
        bvtVar.c();
        try {
            ((r39) this.d).t(ezqVar);
            bvtVar.x();
        } finally {
            bvtVar.t();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object G(yk6 yk6Var) {
        iqe iqeVar;
        if (yk6Var instanceof iqe) {
            iqeVar = (iqe) yk6Var;
            int i = iqeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                iqeVar.j = i - Level.ALL_INT;
            } else {
                iqeVar = new iqe(this, yk6Var);
            }
        } else {
            iqeVar = new iqe(this, yk6Var);
        }
        Object objC = iqeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = iqeVar.j;
        if (i2 == 0) {
            hzg.W(objC);
            rt60 rt60Var = (rt60) this.c;
            iqeVar.j = 1;
            objC = rt60Var.C(iqeVar);
            if (objC == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objC);
        }
        k1h k1hVar = (k1h) objC;
        int iW = phd.w(k1hVar);
        if (iW == 0) {
            g1h g1hVarA = ((j1h) k1hVar).a();
            Location location = new Location("IP_LOCATION");
            location.setLatitude(g1hVarA.a());
            location.setLongitude(g1hVarA.b());
            return location;
        }
        if (iW != 1) {
            k530.a();
            return null;
        }
        tfj.h(((ofy) this.d).a(), "GetLocationByIpUseCase", "Location look up by IP failed", ((i1h) k1hVar).a(), null, luv.b(pfj.a), 8);
        Location location2 = daj.n;
        return baj.U();
    }

    public void H() {
        jp8 jp8Var = (jp8) this.c;
        y50 y50VarA = jp8Var.a();
        k50 k50Var = y50.Companion;
        k50Var.getClass();
        if (k50.a().contains(y50VarA)) {
            return;
        }
        d6e.C("Unsupported Default Map Type Found. Migrating From: ", y50VarA.name(), "MapboxUpdateV11");
        ((hz0) this.d).b(new kp8(y50VarA.getLayerUid()));
        y50 y50Var = y50.h;
        y50Var.getClass();
        if (!y50Var.isDownloadable()) {
            y50Var = null;
        }
        if (y50Var == null) {
            k50Var.getClass();
            y50Var = y50.h;
        }
        String layerUid = y50Var.getLayerUid();
        v0s v0sVar = jp8Var.c;
        dgh[] dghVarArr = jp8.e;
        v0sVar.setValue(jp8Var, dghVarArr[0], layerUid);
        jp8Var.d.setValue(jp8Var, dghVarArr[1], Boolean.TRUE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public Object I(JSONObject jSONObject, dax daxVar, Function1 function1, yk6 yk6Var) {
        cys cysVar;
        Object fctVar;
        long j;
        Function1 function2;
        if (yk6Var instanceof cys) {
            cysVar = (cys) yk6Var;
            int i = cysVar.l;
            if ((i & Level.ALL_INT) != 0) {
                cysVar.l = i - Level.ALL_INT;
            } else {
                cysVar = new cys(this, yk6Var);
            }
        } else {
            cysVar = new cys(this, yk6Var);
        }
        Object obj = cysVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cysVar.l;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                ect ectVar = gct.c;
                long jE = e(jSONObject);
                d33 d33VarM0 = cn1.m0(jSONObject);
                cysVar.h = (v4e) function1;
                cysVar.i = jE;
                cysVar.l = 1;
                if (((l91) daxVar).j(d33VarM0, cysVar) == vo6Var) {
                    return vo6Var;
                }
                j = jE;
                function2 = function1;
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = cysVar.i;
                Function1 function3 = (Function1) cysVar.h;
                hzg.W(obj);
                function2 = function3;
            }
            function2.invoke(new Long(j));
            fctVar = Unit.a;
            ect ectVar2 = gct.c;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            jgj.b.error("event migration failed: " + thB.getMessage());
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object J(yk6 yk6Var) {
        dys dysVar;
        Object fctVar;
        AbstractList abstractListG;
        fzq fzqVar;
        Iterator it;
        if (yk6Var instanceof dys) {
            dysVar = (dys) yk6Var;
            int i = dysVar.l;
            if ((i & Level.ALL_INT) != 0) {
                dysVar.l = i - Level.ALL_INT;
            } else {
                dysVar = new dys(this, yk6Var);
            }
        } else {
            dysVar = new dys(this, yk6Var);
        }
        Object obj = dysVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dysVar.l;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                ect ectVar = gct.c;
                ld8 ld8Var = (ld8) this.d;
                synchronized (ld8Var) {
                    abstractListG = ld8Var.g("events");
                }
                fzqVar = this;
                it = abstractListG.iterator();
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = dysVar.i;
                fzq fzqVar2 = dysVar.h;
                hzg.W(obj);
                fzqVar = fzqVar2;
            }
            while (it.hasNext()) {
                JSONObject jSONObject = (JSONObject) it.next();
                dax daxVarG = ((va0) fzqVar.c).g();
                sfs sfsVar = new sfs((ld8) fzqVar.d, (byte) 10);
                dysVar.h = fzqVar;
                dysVar.i = it;
                dysVar.l = 1;
                if (fzqVar.I(jSONObject, daxVarG, sfsVar, dysVar) == vo6Var) {
                    return vo6Var;
                }
            }
            fctVar = Unit.a;
            ect ectVar2 = gct.c;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            jgj.b.error("events migration failed: " + thB.getMessage());
        }
        return Unit.a;
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        rn20 rn20Var = (rn20) this.c;
        sn20 sn20Var = (sn20) this.d;
        sn20 sn20Var2 = new sn20();
        sn20Var2.a = sn20Var.a;
        sn20Var2.b = sn20Var.b;
        sn20Var2.c = sn20Var.c;
        sn20Var2.d = sn20Var.d;
        return rn20Var.h(view, i530Var, sn20Var2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object L(yk6 yk6Var) {
        eys eysVar;
        Object fctVar;
        AbstractList abstractListG;
        fzq fzqVar;
        Iterator it;
        if (yk6Var instanceof eys) {
            eysVar = (eys) yk6Var;
            int i = eysVar.l;
            if ((i & Level.ALL_INT) != 0) {
                eysVar.l = i - Level.ALL_INT;
            } else {
                eysVar = new eys(this, yk6Var);
            }
        } else {
            eysVar = new eys(this, yk6Var);
        }
        Object obj = eysVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = eysVar.l;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                ect ectVar = gct.c;
                ld8 ld8Var = (ld8) this.d;
                synchronized (ld8Var) {
                    abstractListG = ld8Var.g("identifys");
                }
                fzqVar = this;
                it = abstractListG.iterator();
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = eysVar.i;
                fzq fzqVar2 = eysVar.h;
                hzg.W(obj);
                fzqVar = fzqVar2;
            }
            while (it.hasNext()) {
                JSONObject jSONObject = (JSONObject) it.next();
                dax daxVarG = ((va0) fzqVar.c).g();
                sfs sfsVar = new sfs((ld8) fzqVar.d, (byte) 11);
                eysVar.h = fzqVar;
                eysVar.i = it;
                eysVar.l = 1;
                if (fzqVar.I(jSONObject, daxVarG, sfsVar, eysVar) == vo6Var) {
                    return vo6Var;
                }
            }
            fctVar = Unit.a;
            ect ectVar2 = gct.c;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            jgj.b.error("identifies migration failed: " + thB.getMessage());
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object M(yk6 yk6Var) {
        fys fysVar;
        Object fctVar;
        fzq fzqVar;
        Iterator it;
        if (yk6Var instanceof fys) {
            fysVar = (fys) yk6Var;
            int i = fysVar.l;
            if ((i & Level.ALL_INT) != 0) {
                fysVar.l = i - Level.ALL_INT;
            } else {
                fysVar = new fys(this, yk6Var);
            }
        } else {
            fysVar = new fys(this, yk6Var);
        }
        Object obj = fysVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = fysVar.l;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                ect ectVar = gct.c;
                fzqVar = this;
                it = ((ld8) this.d).h().iterator();
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = fysVar.i;
                fzq fzqVar2 = fysVar.h;
                hzg.W(obj);
                fzqVar = fzqVar2;
            }
            while (it.hasNext()) {
                JSONObject jSONObject = (JSONObject) it.next();
                dax daxVarD = ((va0) fzqVar.c).d();
                sfs sfsVar = new sfs((ld8) fzqVar.d, (byte) 12);
                fysVar.h = fzqVar;
                fysVar.i = it;
                fysVar.l = 1;
                if (fzqVar.I(jSONObject, daxVarD, sfsVar, fysVar) == vo6Var) {
                    return vo6Var;
                }
            }
            fctVar = Unit.a;
            ect ectVar2 = gct.c;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            jgj.b.error("intercepted identifies migration failed: " + thB.getMessage());
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x011e A[DONT_INVERT, PHI: r0 r2 r3
  0x011e: PHI (r0v12 fzq) = (r0v9 fzq), (r0v9 fzq), (r0v14 fzq) binds: [B:46:0x00e3, B:47:0x00e5, B:52:0x0111] A[DONT_GENERATE, DONT_INLINE]
  0x011e: PHI (r2v7 java.lang.Long) = (r2v4 java.lang.Long), (r2v4 java.lang.Long), (r2v10 java.lang.Long) binds: [B:46:0x00e3, B:47:0x00e5, B:52:0x0111] A[DONT_GENERATE, DONT_INLINE]
  0x011e: PHI (r3v9 java.lang.Long) = (r3v6 java.lang.Long), (r3v6 java.lang.Long), (r3v12 java.lang.Long) binds: [B:46:0x00e3, B:47:0x00e5, B:52:0x0111] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x0120 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0161  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0143, code lost:
    
        if (((defpackage.l91) r1).i(r3, r2) == r5) goto L57;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x0161, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object N(defpackage.yk6 r18) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fzq.N(yk6):java.lang.Object");
    }

    public z66 P(vmh vmhVar, zkr zkrVar, dkl dklVar) {
        vmhVar.getClass();
        zkrVar.getClass();
        dklVar.getClass();
        boolean zBooleanValue = m6d.U.d(zkrVar.n).booleanValue();
        ykr ykrVar = zkrVar.d;
        switch (ykrVar == null ? -1 : jg1.a[ykrVar.ordinal()]) {
            case 1:
                byte b = (byte) zkrVar.e;
                return zBooleanValue ? new a610(b) : new ds3(b);
            case 2:
                return new ui4((char) zkrVar.e);
            case 3:
                short s = (short) zkrVar.e;
                return zBooleanValue ? new a610(s) : new c8w(s);
            case 4:
                int i = (int) zkrVar.e;
                return zBooleanValue ? new a610(i) : new wug(i);
            case 5:
                long j = zkrVar.e;
                return zBooleanValue ? new a610(j) : new tjj(j);
            case 6:
                return new kg3(zkrVar.f);
            case 7:
                return new kg3(zkrVar.g);
            case 8:
                return new kg3(zkrVar.e != 0);
            case 9:
                return new idx(dklVar.getString(zkrVar.h));
            case 10:
                return new oeh(szr.u(dklVar, zkrVar.i), zkrVar.m);
            case 11:
                return new fsa(szr.u(dklVar, zkrVar.i), ckl.d(dklVar.getString(zkrVar.j)));
            case 12:
                clr clrVar = zkrVar.k;
                clrVar.getClass();
                return new xg1(g(clrVar, dklVar));
            case 13:
                List list = zkrVar.l;
                list.getClass();
                List<zkr> list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (zkr zkrVar2 : list2) {
                    vcw vcwVarE = ((z9l) this.c).d().e();
                    zkrVar2.getClass();
                    arrayList.add(P(vcwVarE, zkrVar2, dklVar));
                }
                return e3o.q(vmhVar, arrayList);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + zkrVar.d + " (expected " + vmhVar + CoreConstants.RIGHT_PARENTHESIS_CHAR).toString());
        }
    }

    public void Q(Function0 function0) {
        if (((d7i) this.c).compareTo(d7i.VERBOSE) <= 0) {
            System.out.println((Object) ("VERBOSE [" + ((String) this.d) + "] " + ((String) function0.invoke())));
        }
    }

    public int R(Context context, qh1 qh1Var) {
        int i;
        cn1.x(context);
        cn1.x(qh1Var);
        int iIsGooglePlayServicesAvailable = 0;
        if (!qh1Var.requiresGooglePlayServices()) {
            return 0;
        }
        int minApkVersion = qh1Var.getMinApkVersion();
        SparseIntArray sparseIntArray = (SparseIntArray) this.c;
        synchronized (sparseIntArray) {
            i = sparseIntArray.get(minApkVersion, -1);
        }
        if (i != -1) {
            return i;
        }
        SparseIntArray sparseIntArray2 = (SparseIntArray) this.c;
        synchronized (sparseIntArray2) {
            int i2 = 0;
            while (true) {
                try {
                    if (i2 >= sparseIntArray2.size()) {
                        iIsGooglePlayServicesAvailable = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray2.keyAt(i2);
                    if (iKeyAt > minApkVersion && sparseIntArray2.get(iKeyAt) == 0) {
                        break;
                    }
                    i2++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (iIsGooglePlayServicesAvailable == -1) {
                iIsGooglePlayServicesAvailable = ((a) this.d).isGooglePlayServicesAvailable(context, minApkVersion);
            }
            sparseIntArray2.put(minApkVersion, iIsGooglePlayServicesAvailable);
        }
        return iIsGooglePlayServicesAvailable;
    }

    @Override // defpackage.oe5, defpackage.hnk
    public void a() {
        Object objCall;
        hfw hfwVar = (hfw) this.c;
        xe5 xe5Var = (xe5) this.d;
        Callable callable = (Callable) xe5Var.e;
        if (callable != null) {
            try {
                objCall = callable.call();
            } catch (Throwable th) {
                hvo.K(th);
                hfwVar.onError(th);
                return;
            }
        } else {
            objCall = xe5Var.c;
        }
        if (objCall == null) {
            hfwVar.onError(new NullPointerException("The value supplied is null"));
        } else {
            hfwVar.onSuccess(objCall);
        }
    }

    @Override // defpackage.ctu
    public Object b(dju djuVar, Object obj) {
        return ((Function2) this.c).invoke(djuVar, obj);
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
        switch (this.b) {
            case 4:
                ((hfw) this.c).c(cj9Var);
                break;
            default:
                ((hfw) this.c).c(cj9Var);
                break;
        }
    }

    @Override // defpackage.ctu
    public Object d(Object obj) {
        return ((Function1) this.d).invoke(obj);
    }

    public void f(Function0 function0) {
        if (((d7i) this.c).compareTo(d7i.DEBUG) <= 0) {
            System.out.println((Object) ("DEBUG [" + ((String) this.d) + "] " + ((String) function0.invoke())));
        }
    }

    public ig1 g(clr clrVar, dkl dklVar) {
        clrVar.getClass();
        dklVar.getClass();
        x9l x9lVarV = vbh.v((z9l) this.c, szr.u(dklVar, clrVar.d), (q3y) this.d);
        Map mapL = aaa.b;
        mapL.getClass();
        if (clrVar.e.size() != 0 && !oua.f(x9lVarV)) {
            int i = w69.a;
            if (w69.m(x9lVarV, ln4.ANNOTATION_CLASS)) {
                Collection collectionL = x9lVarV.l();
                collectionL.getClass();
                zm4 zm4Var = (zm4) CollectionsKt.y0(collectionL);
                if (zm4Var != null) {
                    List listX = zm4Var.x();
                    listX.getClass();
                    List list = listX;
                    int iA = rjk.a(jz4.q(10, list));
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                    for (Object obj : list) {
                        linkedHashMap.put(((lc20) obj).getName(), obj);
                    }
                    List<alr> list2 = clrVar.e;
                    list2.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (alr alrVar : list2) {
                        alrVar.getClass();
                        lc20 lc20Var = (lc20) linkedHashMap.get(ckl.d(dklVar.getString(alrVar.d)));
                        Object pair = null;
                        if (lc20Var != null) {
                            ckl cklVarD = ckl.d(dklVar.getString(alrVar.d));
                            vmh type = lc20Var.getType();
                            type.getClass();
                            zkr zkrVar = alrVar.e;
                            zkrVar.getClass();
                            z66 z66VarP = P(type, zkrVar, dklVar);
                            pair = A(z66VarP, type, zkrVar) ? z66VarP : null;
                            if (pair == null) {
                                pair = yqk.r("Unexpected argument value: actual type " + zkrVar.d + " != expected type " + type);
                            }
                            pair = new Pair(cklVarD, pair);
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                    mapL = sjk.l(arrayList);
                }
            }
        }
        return new ig1(x9lVarV.H(), mapL, ysw.P0);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    public void h() {
        Object[] objArr;
        cil cilVar = (cil) this.c;
        Arrays.sort(cilVar.b, 0, cilVar.d, f6o.c);
        int i = cilVar.d;
        bvh[] bvhVarArr = (bvh[]) this.d;
        if (bvhVarArr != null) {
            int length = bvhVarArr.length;
            objArr = bvhVarArr;
            if (length < i) {
                objArr = new bvh[Math.max(16, i)];
            }
        } else {
            objArr = new bvh[Math.max(16, i)];
        }
        this.d = null;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = cilVar.b[i2];
        }
        cilVar.i();
        while (true) {
            i--;
            if (-1 >= i) {
                this.d = objArr;
                return;
            }
            bvh bvhVar = objArr[i];
            bvhVar.getClass();
            if (bvhVar.P) {
                i(bvhVar);
            }
            objArr[i] = 0;
        }
    }

    public void j(Fragment fragment, boolean z) {
        Fragment fragment2 = ((y) this.c).z;
        if (fragment2 != null) {
            y parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.p.j(fragment, true);
        }
        for (kwd kwdVar : (CopyOnWriteArrayList) this.d) {
            if (!z || kwdVar.b) {
                swd swdVar = kwdVar.a;
            }
        }
    }

    @Override // defpackage.pox
    public Task k(Object obj) {
        Boolean bool = (Boolean) obj;
        xp6 xp6Var = (xp6) this.d;
        if (bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
            }
            boolean zBooleanValue = bool.booleanValue();
            c78 c78Var = xp6Var.b;
            if (zBooleanValue) {
                ((hey) c78Var.h).d(null);
                return ((Task) this.c).onSuccessTask((jr6) xp6Var.e.c, new s0f((Object) this, (byte) 28));
            }
            k530.f("An invalid data collection token was used.");
            return null;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        Iterator it = lxc.s(((File) xp6Var.g.c).listFiles(xp6.s)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        lxc lxcVar = ((hr6) xp6Var.m.b).b;
        hr6.a(lxc.s(((File) lxcVar.e).listFiles()));
        hr6.a(lxc.s(((File) lxcVar.f).listFiles()));
        hr6.a(lxc.s(((File) lxcVar.g).listFiles()));
        xp6Var.q.d(null);
        return Tasks.d(null);
    }

    public void l(Fragment fragment, boolean z) {
        y yVar = (y) this.c;
        Context context = yVar.x.c;
        Fragment fragment2 = yVar.z;
        if (fragment2 != null) {
            y parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.p.l(fragment, true);
        }
        for (kwd kwdVar : (CopyOnWriteArrayList) this.d) {
            if (!z || kwdVar.b) {
                swd swdVar = kwdVar.a;
            }
        }
    }

    @Override // defpackage.nsx
    public String m() {
        return (String) this.c;
    }

    public void n(Fragment fragment, boolean z) {
        Fragment fragment2 = ((y) this.c).z;
        if (fragment2 != null) {
            y parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.p.n(fragment, true);
        }
        for (kwd kwdVar : (CopyOnWriteArrayList) this.d) {
            if (!z || kwdVar.b) {
                swd swdVar = kwdVar.a;
            }
        }
    }

    public void o(Fragment fragment, boolean z) {
        Fragment fragment2 = ((y) this.c).z;
        if (fragment2 != null) {
            y parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.p.o(fragment, true);
        }
        for (kwd kwdVar : (CopyOnWriteArrayList) this.d) {
            if (!z || kwdVar.b) {
                swd swdVar = kwdVar.a;
            }
        }
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void onError(Throwable th) {
        switch (this.b) {
            case 4:
                ((hfw) this.c).onError(th);
                break;
            default:
                ((hfw) this.c).onError(th);
                break;
        }
    }

    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        try {
            Object objApply = ((x3e) this.d).apply(obj);
            cn1.d0(objApply, "The mapper function returned a null value.");
            ((hfw) this.c).onSuccess(objApply);
        } catch (Throwable th) {
            hvo.K(th);
            onError(th);
        }
    }

    public void p(Fragment fragment, boolean z) {
        Fragment fragment2 = ((y) this.c).z;
        if (fragment2 != null) {
            y parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.p.p(fragment, true);
        }
        for (kwd kwdVar : (CopyOnWriteArrayList) this.d) {
            if (!z || kwdVar.b) {
                swd swdVar = kwdVar.a;
            }
        }
    }

    @Override // defpackage.nsx
    public void q(msx msxVar) {
        uq50.l(msxVar, (Object[]) this.d);
    }

    public void r(Fragment fragment, boolean z) {
        y yVar = (y) this.c;
        Fragment fragment2 = yVar.z;
        if (fragment2 != null) {
            y parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.p.r(fragment, true);
        }
        for (kwd kwdVar : (CopyOnWriteArrayList) this.d) {
            if (!z || kwdVar.b) {
                kwdVar.a.a(yVar, fragment);
            }
        }
    }

    public void s(Fragment fragment, boolean z) {
        y yVar = (y) this.c;
        Context context = yVar.x.c;
        Fragment fragment2 = yVar.z;
        if (fragment2 != null) {
            y parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.p.s(fragment, true);
        }
        for (kwd kwdVar : (CopyOnWriteArrayList) this.d) {
            if (!z || kwdVar.b) {
                swd swdVar = kwdVar.a;
            }
        }
    }

    public void t(Fragment fragment, boolean z) {
        Fragment fragment2 = ((y) this.c).z;
        if (fragment2 != null) {
            y parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.p.t(fragment, true);
        }
        for (kwd kwdVar : (CopyOnWriteArrayList) this.d) {
            if (!z || kwdVar.b) {
                swd swdVar = kwdVar.a;
            }
        }
    }

    public String toString() {
        switch (this.b) {
            case 17:
                String strG = "[ ";
                if (((zrw) this.c) != null) {
                    for (int i = 0; i < 9; i++) {
                        strG = cy3.g(((zrw) this.c).i[i], ServerSentEventKt.SPACE, new StringBuilder(strG));
                    }
                }
                StringBuilder sbV = d6e.v(strG, "] ");
                sbV.append((zrw) this.c);
                return sbV.toString();
            default:
                return super.toString();
        }
    }

    public void u(Fragment fragment, boolean z) {
        y yVar = (y) this.c;
        Fragment fragment2 = yVar.z;
        if (fragment2 != null) {
            y parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.p.u(fragment, true);
        }
        for (kwd kwdVar : (CopyOnWriteArrayList) this.d) {
            if (!z || kwdVar.b) {
                kwdVar.a.b(yVar, fragment);
            }
        }
    }

    public void v(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = ((y) this.c).z;
        if (fragment2 != null) {
            y parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.p.v(fragment, bundle, true);
        }
        for (kwd kwdVar : (CopyOnWriteArrayList) this.d) {
            if (!z || kwdVar.b) {
                swd swdVar = kwdVar.a;
            }
        }
    }

    public void w(Fragment fragment, boolean z) {
        Fragment fragment2 = ((y) this.c).z;
        if (fragment2 != null) {
            y parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.p.w(fragment, true);
        }
        for (kwd kwdVar : (CopyOnWriteArrayList) this.d) {
            if (!z || kwdVar.b) {
                swd swdVar = kwdVar.a;
            }
        }
    }

    public void x(Fragment fragment, boolean z) {
        Fragment fragment2 = ((y) this.c).z;
        if (fragment2 != null) {
            y parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.p.x(fragment, true);
        }
        for (kwd kwdVar : (CopyOnWriteArrayList) this.d) {
            if (!z || kwdVar.b) {
                swd swdVar = kwdVar.a;
            }
        }
    }

    public void y(Fragment fragment, View view, Bundle bundle, boolean z) {
        view.getClass();
        y yVar = (y) this.c;
        Fragment fragment2 = yVar.z;
        if (fragment2 != null) {
            y parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.p.y(fragment, view, bundle, true);
        }
        for (kwd kwdVar : (CopyOnWriteArrayList) this.d) {
            if (!z || kwdVar.b) {
                kwdVar.a.c(yVar, fragment, view);
            }
        }
    }

    public void z(Fragment fragment, boolean z) {
        Fragment fragment2 = ((y) this.c).z;
        if (fragment2 != null) {
            y parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.p.z(fragment, true);
        }
        for (kwd kwdVar : (CopyOnWriteArrayList) this.d) {
            if (!z || kwdVar.b) {
                swd swdVar = kwdVar.a;
            }
        }
    }

    public /* synthetic */ fzq(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ fzq(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }

    public fzq(Context context) {
        this.b = (byte) 22;
        cn1.x(context);
        Resources resources = context.getResources();
        this.c = resources;
        this.d = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public fzq(IBinder iBinder) throws RemoteException {
        this.b = (byte) 27;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.c = new Messenger(iBinder);
            this.d = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.d = new zzd(iBinder);
            this.c = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            k530.k();
            throw null;
        }
    }

    public fzq(GoogleApiAvailability googleApiAvailability) {
        this.b = (byte) 26;
        this.c = new SparseIntArray();
        cn1.x(googleApiAvailability);
        this.d = googleApiAvailability;
    }

    public fzq(jp8 jp8Var, hz0 hz0Var) {
        this.b = (byte) 24;
        hz0Var.getClass();
        this.c = jp8Var;
        this.d = hz0Var;
    }

    public fzq(v5b v5bVar, String str, tc20 tc20Var, bd20 bd20Var) {
        this.b = (byte) 8;
        str.getClass();
        tc20Var.getClass();
        bd20Var.getClass();
        Pair pair = new Pair(Action.KEY_ATTRIBUTE, str);
        String str2 = tc20Var.d;
        this.c = sjk.e(pair, new Pair("variant", str2), new Pair("source", bd20Var.toString()));
        this.d = d6e.w("[Experiment] ".concat(str), str2);
    }

    public fzq(rt60 rt60Var, ofy ofyVar) {
        this.b = (byte) 10;
        ofyVar.getClass();
        this.c = rt60Var;
        this.d = ofyVar;
    }

    public fzq(y yVar) {
        this.b = (byte) 9;
        this.c = yVar;
        this.d = new CopyOnWriteArrayList();
    }

    public fzq(WorkDatabase workDatabase) {
        this.b = (byte) 0;
        this.c = workDatabase;
        this.d = new r39(workDatabase);
    }

    public /* synthetic */ fzq(Object obj, byte b) {
        this.b = b;
        this.d = null;
        this.c = obj;
    }

    public fzq(lxc lxcVar) {
        this.b = (byte) 1;
        this.c = lxcVar;
        this.d = e;
    }

    public fzq(z9l z9lVar, q3y q3yVar) {
        this.b = (byte) 2;
        z9lVar.getClass();
        q3yVar.getClass();
        this.c = z9lVar;
        this.d = q3yVar;
    }

    public fzq(p5r p5rVar) {
        this.b = (byte) 17;
        this.d = p5rVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public fzq(lxc lxcVar, String str) {
        this(lxcVar);
        this.b = (byte) 1;
        pk5 pk5Var = e;
        pk5Var.a();
        this.d = pk5Var;
        if (str == null) {
            return;
        }
        this.d = new gur(lxcVar.n(str, "userlog"));
    }

    public fzq(Map map) {
        this.b = (byte) 15;
        this.c = map;
        this.d = new fcj("Java nullability annotation states").c(new c1(this, (byte) 24));
    }

    public fzq(EditText editText) {
        this.b = (byte) 7;
        this.c = editText;
        j9a j9aVar = new j9a(editText);
        this.d = j9aVar;
        editText.addTextChangedListener(j9aVar);
        if (w8a.b == null) {
            synchronized (w8a.a) {
                try {
                    if (w8a.b == null) {
                        w8a w8aVar = new w8a();
                        try {
                            w8a.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, w8a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        w8a.b = w8aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(w8a.b);
    }
}
