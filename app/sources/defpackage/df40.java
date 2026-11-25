package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.util.Base64;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbky;
import com.google.android.gms.internal.ads.zzbmu;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzcec;
import com.google.android.gms.internal.ads.zzdwr;
import com.google.android.gms.internal.ads.zzfcj;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class df40 implements g560 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public /* synthetic */ df40(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.g560
    public final lpi a(Object obj) throws zzcec, JSONException, zzbmu {
        lpi lpiVarB;
        br50 br50Var;
        byte b = 9;
        byte b2 = 6;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                f2w f2wVar = (f2w) this.c;
                zzbud zzbudVar = (zzbud) obj;
                String str = zzbudVar.e;
                m170 m170Var = g470.A.c;
                if (m170.d(str)) {
                    lpiVarB = ha50.d(new zzdwr(1));
                } else {
                    lpiVarB = ((Boolean) qb40.d.c.a(xa40.e7)).booleanValue() ? ((pp40) f2wVar.e).b(new y240(f2wVar, zzbudVar, (byte) 8)) : ((ed50) f2wVar.f).c(zzbudVar);
                }
                return ha50.h(ha50.c((a660) ha50.i(a660.r(lpiVarB), ((Integer) qb40.d.c.a(xa40.n5)).intValue(), TimeUnit.SECONDS, (ScheduledExecutorService) f2wVar.c), Throwable.class, new sc50(f2wVar, zzbudVar, Binder.getCallingUid(), (byte) 1), (pp40) f2wVar.d), new pe40(zzbudVar, (byte) 0), (pp40) this.b);
            case 1:
                xh40 xh40Var = (xh40) obj;
                xh40Var.k((String) this.b, (jf40) this.c);
                return ha50.e(xh40Var);
            case 2:
                yw40 yw40Var = (yw40) this.b;
                Uri.Builder builder = (Uri.Builder) this.c;
                yw40Var.e.a(new b6e(yw40Var, (Throwable) obj, (byte) 27));
                builder.appendQueryParameter((String) qb40.d.c.a(xa40.Q9), "9");
                return ha50.e(builder.toString());
            case 3:
                nz40 nz40Var = (nz40) this.b;
                zzbud zzbudVar2 = (zzbud) obj;
                zzbudVar2.j = (zzfcj) this.c;
                xd50 xd50Var = nz40Var.h;
                return xd50Var.p(zzbudVar2, new vo30(xd50Var.d, (byte) 15), new ug10(xd50Var, (byte) 14), new pe40(zzbudVar2, (byte) 3));
            case 4:
                ey7 ey7Var = (ey7) this.b;
                String str2 = (String) this.c;
                u4u u4uVar = g470.A.d;
                gt40 gt40VarF = u4u.f((Context) ey7Var.n, new cu40(0, 0, 0), "native-omid", false, false, (x340) ey7Var.c, null, (VersionInfoParcel) ey7Var.p, null, (g620) ey7Var.q, (i840) ey7Var.r, null, null, (cg50) ey7Var.l, (eq50) ey7Var.m);
                e840 e840Var = new e840(gt40VarF);
                gt40VarF.W().h = new w030((Object) e840Var, (byte) 12);
                gt40VarF.loadData(Base64.encodeToString(str2.getBytes(), 1), "text/html", HttpHeaders.Values.BASE64);
                return e840Var;
            case 5:
                a850 a850Var = (a850) this.b;
                JSONObject jSONObject = (JSONObject) this.c;
                gt40 gt40Var = (gt40) obj;
                zzbky zzbkyVar = a850Var.a.b;
                e840 e840Var2 = new e840(gt40Var);
                if (zzbkyVar != null) {
                    gt40Var.u0(new cu40(5, 0, 0));
                } else {
                    gt40Var.u0(new cu40(4, 0, 0));
                }
                gt40Var.W().h = new hys(a850Var, gt40Var, e840Var2, (byte) 29);
                gt40Var.n("google.afma.nativeAds.renderVideo", jSONObject);
                return e840Var2;
            case 6:
                return ((pd50) ((wl60) this.b).g()).a((zzbud) this.c);
            case 7:
                gi40 gi40Var = (gi40) this.b;
                Bundle bundle = (Bundle) obj;
                av40 av40Var = (av40) gi40Var.d;
                Context context = av40Var.a.b;
                av50.b(context);
                kz2 kz2Var = (kz2) gi40Var.c;
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                av50.b(pp40Var);
                zzbud zzbudVar3 = (zzbud) kz2Var.d;
                av50.b(zzbudVar3.e);
                en50 en50Var = new en50();
                rl60 rl60Var = av40Var.d;
                xl50 xl50Var = new xl50(en50Var, 0L, (ScheduledExecutorService) rl60Var.g());
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) rl60Var.g();
                Context context2 = av40Var.a.b;
                av50.b(context2);
                xl50 xl50Var2 = new xl50(new xj50(scheduledExecutorService, (byte) 6), ((Long) qb40.d.c.a(xa40.c4)).longValue(), (ScheduledExecutorService) rl60Var.g());
                onu onuVar = new onu((byte) 16);
                av50.b(context2);
                xl50 xl50Var3 = new xl50(new zm50(onuVar, context2, (ScheduledExecutorService) rl60Var.g(), pp40Var, kz2Var.c, zzbudVar3.m, zzbudVar3.l), 0L, (ScheduledExecutorService) rl60Var.g());
                xl50 xl50Var4 = new xl50(new el50(pp40Var, (byte) 5), 0L, (ScheduledExecutorService) rl60Var.g());
                av50.b(context2);
                el50 el50Var = new el50(pp40Var, (byte) 4);
                av50.b(pp40Var);
                List list = ((zzbud) kz2Var.d).f;
                av50.b(list);
                ck50 ck50Var = new ck50(pp40Var, list, (byte) 7);
                kz2 kz2Var2 = (kz2) gi40Var.c;
                pp40 pp40Var2 = qp40.a;
                av50.b(pp40Var2);
                zzbud zzbudVar4 = (zzbud) kz2Var2.d;
                String string = zzbudVar4.b.getString("ms");
                if (string == null) {
                    string = "";
                }
                PackageInfo packageInfo = zzbudVar4.g;
                ck50 ck50Var2 = new ck50(pp40Var2, string, (byte) 6);
                om50 om50Var = (om50) av40Var.K0.g();
                av50.b(zzbudVar3.e);
                om50[] om50VarArr = {ck50Var2, om50Var, new hk50((lp40) av40Var.O.g(), (ScheduledExecutorService) rl60Var.g(), pp40Var)};
                int i = t160.d;
                Object[] objArr = new Object[9];
                objArr[0] = xl50Var;
                objArr[1] = xl50Var2;
                objArr[2] = xl50Var3;
                objArr[3] = xl50Var4;
                objArr[4] = el50Var;
                objArr[5] = ck50Var;
                System.arraycopy(om50VarArr, 0, objArr, 6, 3);
                return new ngu(context, pp40Var, t160.u(9, objArr), (hs50) ((rl60) gi40Var.e).g(), (pa50) av40Var.x.g()).f(ua40.f.a.h(bundle), ((zzbud) this.c).n, false);
            case 8:
                return ((ngu) this.b).f(ua40.f.a.h((Bundle) obj), ((zzbud) this.c).n, false);
            case 9:
                ph50 ph50Var = (ph50) this.b;
                t850 t850Var = (t850) this.c;
                JSONObject jSONObject2 = (JSONObject) obj;
                pq50 pq50Var = ph50Var.d;
                f660 f660VarE = ha50.e(t850Var);
                synchronized (pq50Var) {
                    pq50Var.a.addFirst(f660VarE);
                }
                if (jSONObject2.optBoolean("success")) {
                    return ha50.e(jSONObject2.getJSONObject("json").getJSONArray("ads"));
                }
                throw new zzbmu("process json failed");
            case 10:
                ph50 ph50Var2 = (ph50) this.b;
                fp50 fp50Var = (fp50) this.c;
                t850 t850Var2 = (t850) obj;
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("isNonagon", true);
                if (((Boolean) qb40.d.c.a(xa40.p8)).booleanValue() && szr.B()) {
                    jSONObject3.put("skipDeepLinkValidation", true);
                }
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("response", fp50Var.s.c);
                jSONObject4.put("sdk_params", jSONObject3);
                return ha50.h(t850Var2.a("google.afma.nativeAds.preProcessJson", jSONObject4), new df40(ph50Var2, t850Var2, b), ph50Var2.b);
            case 11:
                zp50 zp50Var = (zp50) obj;
                ((br50) this.b).b = zp50Var;
                Iterator it = ((List) zp50Var.b.c).iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((fp50) it.next()).a.iterator();
                    while (it2.hasNext()) {
                        if (!((String) it2.next()).contains("FirstPartyRenderer")) {
                            return f660.c;
                        }
                        b3 = 1;
                    }
                }
                if (b3 != 0) {
                    return ((nz40) this.c).a(ha50.e(zp50Var));
                }
                return f660.c;
            default:
                tnt tntVar = (tnt) this.b;
                l050 l050Var = (l050) this.c;
                ho50 ho50Var = (ho50) obj;
                xq50 xq50Var = (xq50) tntVar.b;
                cr50 cr50Var = ho50Var.b;
                zzbud zzbudVar5 = ho50Var.a;
                synchronized (xq50Var) {
                    try {
                        wq50 wq50Var = (wq50) ((ConcurrentHashMap) xq50Var.c).get(cr50Var);
                        br50Var = null;
                        if (wq50Var != null) {
                            mr50 mr50Var = wq50Var.d;
                            g470.A.getClass();
                            mr50Var.c = System.currentTimeMillis();
                            mr50Var.d++;
                            wq50Var.a();
                            LinkedList linkedList = wq50Var.a;
                            if (!linkedList.isEmpty() && (br50Var = (br50) linkedList.remove()) != null) {
                                mr50Var.e++;
                                mr50Var.b.b = true;
                            }
                            if (br50Var == null) {
                                ((xq20) xq50Var.e).d++;
                            }
                            jr50 jr50Var = wq50Var.d.b;
                            jr50 jr50VarClone = jr50Var.clone();
                            jr50Var.b = false;
                            jr50Var.c = 0;
                            if (br50Var != null) {
                                k940 k940VarA = q940.A();
                                i940 i940VarC = j940.C();
                                l940 l940Var = l940.IN_MEMORY;
                                i940VarC.d();
                                ((j940) i940VarC.c).z(l940Var);
                                m940 m940VarB = n940.B();
                                boolean z = jr50VarClone.b;
                                m940VarB.d();
                                ((n940) m940VarB.c).z(z);
                                int i2 = jr50VarClone.c;
                                m940VarB.d();
                                ((n940) m940VarB.c).A(i2);
                                i940VarC.d();
                                ((j940) i940VarC.c).A((n940) m940VarB.c());
                                k940VarA.d();
                                ((q940) k940VarA.c).z((j940) i940VarC.c());
                                br50Var.a.g().f.M0((q940) k940VarA.c());
                            }
                            xq50Var.g();
                        } else {
                            ((xq20) xq50Var.e).c++;
                            xq50Var.g();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (br50Var != null && zzbudVar5 != null) {
                    nz40 nz40VarG = l050Var.g();
                    xd50 xd50Var2 = nz40VarG.h;
                    qr50 qr50VarC = nz40VarG.c.a(xd50Var2.p(zzbudVar5, new qvy((Object) xd50Var2, (byte) 23), new gfz((Object) xd50Var2, (byte) 20), new ry30(b2)), ur50.NOTIFY_CACHE_HIT).C();
                    qr50VarC.k(new d660(qr50VarC, new yg20(nz40VarG, (byte) 11), b3), nz40VarG.j);
                    qr50VarC.k(new d660(qr50VarC, (iyu) tntVar.d, b3), (Executor) tntVar.c);
                }
                return ha50.e(new do50(cr50Var, zzbudVar5, br50Var));
        }
    }
}
