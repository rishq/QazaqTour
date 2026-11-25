package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import ch.qos.logback.classic.Level;
import com.google.android.gms.ads.internal.overlay.zzc;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class igu implements f9c, m3w, gw6, vs30, uh60, tp40, fbw, b260, z47, a350, c660 {
    public static String c;
    public static String d;
    public final /* synthetic */ byte b;

    public /* synthetic */ igu(byte b) {
        this.b = b;
    }

    public static final boolean n(Context context, Intent intent, vr30 vr30Var, uq30 uq30Var, boolean z, pa50 pa50Var, String str) {
        int iC;
        if (z) {
            Uri data = intent.getData();
            try {
                m170 m170Var = g470.A.c;
                iC = m170.C(context, data);
                if (vr30Var != null) {
                    vr30Var.f();
                }
            } catch (ActivityNotFoundException e) {
                zvz.W(e.getMessage());
                iC = 6;
            }
            if (uq30Var != null) {
                uq30Var.w(iC);
            }
            return iC == 5;
        }
        try {
            zvz.N("Launching an intent: " + intent.toURI());
            if (((Boolean) qb40.d.c.a(xa40.Gc)).booleanValue()) {
                m170 m170Var2 = g470.A.c;
                m170.r(context, intent, pa50Var, str);
            } else {
                m170 m170Var3 = g470.A.c;
                m170.p(context, intent);
            }
            if (vr30Var != null) {
                vr30Var.f();
            }
            if (uq30Var != null) {
                uq30Var.x(true);
            }
            return true;
        } catch (ActivityNotFoundException e2) {
            zvz.W(e2.getMessage());
            if (uq30Var != null) {
                uq30Var.x(false);
            }
            return false;
        }
    }

    public static final boolean o(Context context, zzc zzcVar, vr30 vr30Var, uq30 uq30Var, pa50 pa50Var, String str) {
        int i = 0;
        if (zzcVar == null) {
            zvz.W("No intent data for launcher overlay.");
            return false;
        }
        String str2 = zzcVar.e;
        String str3 = zzcVar.d;
        String str4 = zzcVar.c;
        String str5 = zzcVar.f;
        xa40.a(context);
        Intent intent = zzcVar.i;
        if (intent != null) {
            return n(context, intent, vr30Var, uq30Var, zzcVar.k, pa50Var, str);
        }
        Intent intent2 = new Intent();
        if (TextUtils.isEmpty(str4)) {
            zvz.W("Open GMSG did not contain a URL.");
            return false;
        }
        if (TextUtils.isEmpty(str3)) {
            intent2.setData(Uri.parse(str4));
        } else {
            intent2.setDataAndType(Uri.parse(str4), str3);
        }
        intent2.setAction("android.intent.action.VIEW");
        if (!TextUtils.isEmpty(str2)) {
            intent2.setPackage(str2);
        }
        if (!TextUtils.isEmpty(str5)) {
            String[] strArrSplit = str5.split("/", 2);
            if (strArrSplit.length < 2) {
                zvz.W("Could not parse component name from open GMSG: ".concat(str5));
                return false;
            }
            intent2.setClassName(strArrSplit[0], strArrSplit[1]);
        }
        String str6 = zzcVar.g;
        if (!TextUtils.isEmpty(str6)) {
            try {
                i = Integer.parseInt(str6);
            } catch (NumberFormatException unused) {
                zvz.W("Could not parse intent flags.");
            }
            intent2.addFlags(i);
        }
        qa40 qa40Var = xa40.s4;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            intent2.addFlags(268435456);
            intent2.putExtra("android.support.customtabs.extra.user_opt_out", true);
        } else {
            if (((Boolean) qb40Var.c.a(xa40.r4)).booleanValue()) {
                m170 m170Var = g470.A.c;
                m170.E(context, intent2);
            }
        }
        return n(context, intent2, vr30Var, uq30Var, zzcVar.k, pa50Var, str);
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        switch (this.b) {
            case 20:
                ((y050) obj).d();
                break;
            default:
                zf50 zf50VarI = ((z850) obj).a.i();
                kg50 kg50VarE = null;
                if (zf50VarI != null) {
                    try {
                        kg50VarE = zf50VarI.e();
                        break;
                    } catch (RemoteException unused) {
                    }
                }
                if (kg50VarE != null) {
                    try {
                        kg50VarE.f();
                    } catch (RemoteException e) {
                        zvz.X("Unable to call onVideoEnd()", e);
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.b260
    public Object b() {
        switch (this.b) {
            case 16:
                tz60.c.get();
                Boolean bool = (Boolean) wz60.a.a();
                bool.getClass();
                return bool;
            case 17:
            case 20:
            case 23:
            case 24:
            default:
                uz60.c.get();
                Boolean bool2 = (Boolean) xz60.d.a();
                bool2.getClass();
                return bool2;
            case 18:
                pw60.c.get();
                Boolean bool3 = (Boolean) uw60.b.a();
                bool3.getClass();
                return bool3;
            case 19:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.S.a()).longValue());
            case 21:
                cw60.c.get();
                Long l = (Long) fw60.d0.a();
                l.getClass();
                return l;
            case 22:
                cw60.c.get();
                Long l2 = (Long) fw60.B.a();
                l2.getClass();
                return l2;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                hz60.c.get();
                return (String) kz60.f.a();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                cw60.c.get();
                Long l3 = (Long) fw60.L.a();
                l3.getClass();
                return l3;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                cw60.c.get();
                Long l4 = (Long) fw60.i.a();
                l4.getClass();
                return l4;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                jz60.c.get();
                Boolean bool4 = (Boolean) mz60.a.a();
                bool4.getClass();
                return bool4;
        }
    }

    @Override // defpackage.c660
    public /* synthetic */ void c(Object obj) {
        ((gt40) obj).destroy();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x010c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0115  */
    /* JADX WARN: Code duplicated, block: B:32:0x0128  */
    /* JADX WARN: Code duplicated, block: B:34:0x012e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object d(long j, String str, long j2, String str2, long j3, ch10 ch10Var, yk6 yk6Var) throws JSONException {
        kh10 kh10Var;
        SimpleDateFormat simpleDateFormat;
        dls dlsVar;
        long j4;
        String str3;
        long j5;
        String str4;
        dls dlsVar2;
        JSONObject jSONObject;
        String str5;
        String str6;
        ch10 ch10Var2 = ch10Var;
        if (yk6Var instanceof kh10) {
            kh10Var = (kh10) yk6Var;
            int i = kh10Var.r;
            if ((i & Level.ALL_INT) != 0) {
                kh10Var.r = i - Level.ALL_INT;
            } else {
                kh10Var = new kh10(this, yk6Var);
            }
        } else {
            kh10Var = new kh10(this, yk6Var);
        }
        Object objK0 = kh10Var.p;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = kh10Var.r;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.getDefault());
            dlsVar = new dls();
            dlsVar.b = j3;
            if (j3 <= 0) {
                pi9 pi9Var = pi9.a;
                yn8 yn8Var = yn8.b;
                sno snoVar = new sno(ch10Var2, continuation, (byte) 28);
                str3 = str;
                kh10Var.j = str3;
                str4 = str2;
                kh10Var.k = str4;
                kh10Var.l = ch10Var2;
                kh10Var.m = simpleDateFormat;
                kh10Var.n = dlsVar;
                kh10Var.o = dlsVar;
                j4 = j;
                kh10Var.h = j4;
                j5 = j2;
                kh10Var.i = j5;
                kh10Var.r = 1;
                objK0 = ln1.K0(yn8Var, snoVar, kh10Var);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
                dlsVar2 = dlsVar;
            } else {
                j4 = j;
                str3 = str;
                j5 = j2;
                str4 = str2;
            }
            jSONObject = new JSONObject();
            jSONObject.put(str3, simpleDateFormat.format(new Long(j4)));
            jSONObject.put(str4, simpleDateFormat.format(new Long(j5)));
            jSONObject.put("input_size", ch10Var2.c.length());
            jSONObject.put("input_duration", dlsVar.b / 1000);
            jSONObject.put("upload_url", ch10Var2.b.toString());
            jSONObject.put("sdk_version", "1.0.4");
            jSONObject.put("platform_name", "Android");
            jSONObject.put("platform_version", Build.VERSION.RELEASE);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_version", Build.VERSION.SDK_INT);
            str5 = c;
            if (str5 != null) {
                Intrinsics.l("appName");
                throw null;
            }
            jSONObject.put("app_name", str5);
            str6 = d;
            if (str6 != null) {
                Intrinsics.l("appVersion");
                throw null;
            }
            jSONObject.put("app_version", str6);
            jSONObject.put("region_code", Locale.getDefault().getCountry());
            return jSONObject;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j6 = kh10Var.i;
        long j7 = kh10Var.h;
        dlsVar = kh10Var.o;
        dlsVar2 = kh10Var.n;
        simpleDateFormat = kh10Var.m;
        ch10 ch10Var3 = kh10Var.l;
        String str7 = kh10Var.k;
        String str8 = kh10Var.j;
        hzg.W(objK0);
        ch10Var2 = ch10Var3;
        str4 = str7;
        j4 = j7;
        j5 = j6;
        str3 = str8;
        Integer num = (Integer) objK0;
        dlsVar.b = num != null ? num.intValue() : -1L;
        dlsVar = dlsVar2;
        jSONObject = new JSONObject();
        jSONObject.put(str3, simpleDateFormat.format(new Long(j4)));
        jSONObject.put(str4, simpleDateFormat.format(new Long(j5)));
        jSONObject.put("input_size", ch10Var2.c.length());
        jSONObject.put("input_duration", dlsVar.b / 1000);
        jSONObject.put("upload_url", ch10Var2.b.toString());
        jSONObject.put("sdk_version", "1.0.4");
        jSONObject.put("platform_name", "Android");
        jSONObject.put("platform_version", Build.VERSION.RELEASE);
        jSONObject.put("device_model", Build.MODEL);
        jSONObject.put("device_version", Build.VERSION.SDK_INT);
        str5 = c;
        if (str5 != null) {
            Intrinsics.l("appName");
            throw null;
        }
        jSONObject.put("app_name", str5);
        str6 = d;
        if (str6 != null) {
            Intrinsics.l("appVersion");
            throw null;
        }
        jSONObject.put("app_version", str6);
        jSONObject.put("region_code", Locale.getDefault().getCountry());
        return jSONObject;
    }

    @Override // defpackage.f9c
    public Object e() {
        try {
            return new jgu(MessageDigest.getInstance("SHA-256"));
        } catch (NoSuchAlgorithmException e) {
            i1f.q(e);
            return null;
        }
    }

    @Override // defpackage.m3w
    public void f(Uri uri, hi6 hi6Var, Context context, String str) {
        uri.getClass();
        hi6Var.getClass();
        context.getClass();
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(hi6Var.getMimeType());
        intent.putExtra("android.intent.extra.STREAM", uri);
        if (str != null) {
            intent.putExtra("android.intent.extra.TEXT", str);
        }
        intent.setPackage("com.zhiliaoapp.musically");
        context.startActivity(Intent.createChooser(intent, null));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0097  */
    /* JADX WARN: Code duplicated, block: B:26:0x009d  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00df  */
    /* JADX WARN: Code duplicated, block: B:35:0x0106  */
    /* JADX WARN: Code duplicated, block: B:36:0x010d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00d4 -> B:30:0x00d8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00df -> B:31:0x00dd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object g(defpackage.yk6 r24) {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.igu.g(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c4, code lost:
    
        if (r2.l(r0, r10) == r11) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(long r17, long r19, long r21, java.lang.String r23, org.json.JSONArray r24, java.lang.String r25, java.lang.String r26, defpackage.ch10 r27, defpackage.yk6 r28) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.igu.h(long, long, long, java.lang.String, org.json.JSONArray, java.lang.String, java.lang.String, ch10, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00af, code lost:
    
        if (r2.l(r0, r10) == r11) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object i(long r17, long r19, long r21, org.json.JSONArray r23, java.lang.String r24, java.lang.String r25, defpackage.ch10 r26, defpackage.yk6 r27) {
        /*
            r16 = this;
            r0 = r16
            r1 = r27
            boolean r2 = r1 instanceof defpackage.mh10
            if (r2 == 0) goto L18
            r2 = r1
            mh10 r2 = (defpackage.mh10) r2
            int r3 = r2.n
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.n = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            mh10 r2 = new mh10
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.l
            vo6 r11 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r10.n
            r12 = 2
            r13 = 1
            r14 = 0
            if (r2 == 0) goto L44
            if (r2 == r13) goto L38
            if (r2 != r12) goto L32
            defpackage.hzg.W(r1)     // Catch: java.lang.Throwable -> Lb7
            goto Lb2
        L32:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r14
        L38:
            org.json.JSONObject r0 = r10.k
            igu r2 = r10.j
            java.lang.String r3 = r10.i
            org.json.JSONArray r4 = r10.h
            defpackage.hzg.W(r1)     // Catch: java.lang.Throwable -> Lb7
            goto L8b
        L44:
            defpackage.hzg.W(r1)
            ect r1 = defpackage.gct.c     // Catch: java.lang.Throwable -> Lb7
            org.json.JSONObject r15 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb7
            r15.<init>()     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r1 = "type"
            java.lang.String r2 = "upload_input_standardization_succeeded"
            r15.put(r1, r2)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r1 = "session_id"
            r2 = r25
            r15.put(r1, r2)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r1 = "version"
            java.lang.String r2 = "1"
            r15.put(r1, r2)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r3 = "standardization_start_time"
            java.lang.String r6 = "standardization_end_time"
            r1 = r23
            r10.h = r1     // Catch: java.lang.Throwable -> Lb7
            r2 = r24
            r10.i = r2     // Catch: java.lang.Throwable -> Lb7
            r10.j = r0     // Catch: java.lang.Throwable -> Lb7
            r10.k = r15     // Catch: java.lang.Throwable -> Lb7
            r10.n = r13     // Catch: java.lang.Throwable -> Lb7
            r1 = r17
            r4 = r19
            r7 = r21
            r9 = r26
            java.lang.Object r1 = r0.d(r1, r3, r4, r6, r7, r9, r10)     // Catch: java.lang.Throwable -> Lb7
            if (r1 != r11) goto L84
            goto Lb1
        L84:
            r2 = r16
            r4 = r23
            r3 = r24
            r0 = r15
        L8b:
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r5 = "maximum_resolution"
            r1.put(r5, r3)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r3 = "non_standard_input_reasons"
            r1.put(r3, r4)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r3 = "input_standardization_requested"
            r1.put(r3, r13)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r3 = "data"
            r0.put(r3, r1)     // Catch: java.lang.Throwable -> Lb7
            r10.h = r14     // Catch: java.lang.Throwable -> Lb7
            r10.i = r14     // Catch: java.lang.Throwable -> Lb7
            r10.j = r14     // Catch: java.lang.Throwable -> Lb7
            r10.k = r14     // Catch: java.lang.Throwable -> Lb7
            r10.n = r12     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r0 = r2.l(r0, r10)     // Catch: java.lang.Throwable -> Lb7
            if (r0 != r11) goto Lb2
        Lb1:
            return r11
        Lb2:
            kotlin.Unit r0 = kotlin.Unit.a     // Catch: java.lang.Throwable -> Lb7
            ect r1 = defpackage.gct.c     // Catch: java.lang.Throwable -> Lb7
            return r0
        Lb7:
            r0 = move-exception
            ect r1 = defpackage.gct.c
            fct r1 = new fct
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.igu.i(long, long, long, org.json.JSONArray, java.lang.String, java.lang.String, ch10, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ad, code lost:
    
        if (r2.l(r0, r10) == r11) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object j(long r17, long r19, java.lang.String r21, java.lang.String r22, defpackage.ch10 r23, defpackage.yk6 r24) {
        /*
            r16 = this;
            r0 = r16
            r1 = r24
            boolean r2 = r1 instanceof defpackage.nh10
            if (r2 == 0) goto L18
            r2 = r1
            nh10 r2 = (defpackage.nh10) r2
            int r3 = r2.n
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.n = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            nh10 r2 = new nh10
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.l
            vo6 r11 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r10.n
            r12 = 2
            r13 = 1
            r14 = 0
            if (r2 == 0) goto L44
            if (r2 == r13) goto L38
            if (r2 != r12) goto L32
            defpackage.hzg.W(r1)     // Catch: java.lang.Throwable -> Lb5
            goto Lb0
        L32:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r14
        L38:
            org.json.JSONObject r0 = r10.k
            igu r2 = r10.j
            ch10 r3 = r10.i
            java.lang.String r4 = r10.h
            defpackage.hzg.W(r1)     // Catch: java.lang.Throwable -> Lb5
            goto L89
        L44:
            defpackage.hzg.W(r1)
            ect r1 = defpackage.gct.c     // Catch: java.lang.Throwable -> Lb5
            org.json.JSONObject r15 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb5
            r15.<init>()     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r1 = "type"
            java.lang.String r2 = "uploadfailed"
            r15.put(r1, r2)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r1 = "session_id"
            r2 = r22
            r15.put(r1, r2)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r1 = "version"
            java.lang.String r2 = "1"
            r15.put(r1, r2)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r3 = "upload_start_time"
            java.lang.String r6 = "upload_end_time"
            r1 = r21
            r10.h = r1     // Catch: java.lang.Throwable -> Lb5
            r9 = r23
            r10.i = r9     // Catch: java.lang.Throwable -> Lb5
            r10.j = r0     // Catch: java.lang.Throwable -> Lb5
            r10.k = r15     // Catch: java.lang.Throwable -> Lb5
            r10.n = r13     // Catch: java.lang.Throwable -> Lb5
            r7 = 0
            r1 = r17
            r4 = r19
            java.lang.Object r1 = r0.d(r1, r3, r4, r6, r7, r9, r10)     // Catch: java.lang.Throwable -> Lb5
            if (r1 != r11) goto L82
            goto Laf
        L82:
            r2 = r16
            r4 = r21
            r3 = r23
            r0 = r15
        L89:
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r5 = "input_standardization_requested"
            sng r3 = r3.a     // Catch: java.lang.Throwable -> Lb5
            r3.getClass()     // Catch: java.lang.Throwable -> Lb5
            r1.put(r5, r13)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r3 = "error_description"
            r1.put(r3, r4)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r3 = "data"
            r0.put(r3, r1)     // Catch: java.lang.Throwable -> Lb5
            r10.h = r14     // Catch: java.lang.Throwable -> Lb5
            r10.i = r14     // Catch: java.lang.Throwable -> Lb5
            r10.j = r14     // Catch: java.lang.Throwable -> Lb5
            r10.k = r14     // Catch: java.lang.Throwable -> Lb5
            r10.n = r12     // Catch: java.lang.Throwable -> Lb5
            java.lang.Object r0 = r2.l(r0, r10)     // Catch: java.lang.Throwable -> Lb5
            if (r0 != r11) goto Lb0
        Laf:
            return r11
        Lb0:
            kotlin.Unit r0 = kotlin.Unit.a     // Catch: java.lang.Throwable -> Lb5
            ect r1 = defpackage.gct.c     // Catch: java.lang.Throwable -> Lb5
            return r0
        Lb5:
            r0 = move-exception
            ect r1 = defpackage.gct.c
            fct r1 = new fct
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.igu.j(long, long, java.lang.String, java.lang.String, ch10, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009e, code lost:
    
        if (r2.l(r0, r10) == r11) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object k(long r17, long r19, java.lang.String r21, defpackage.ch10 r22, defpackage.yk6 r23) {
        /*
            r16 = this;
            r0 = r16
            r1 = r23
            boolean r2 = r1 instanceof defpackage.oh10
            if (r2 == 0) goto L18
            r2 = r1
            oh10 r2 = (defpackage.oh10) r2
            int r3 = r2.m
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.m = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            oh10 r2 = new oh10
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.k
            vo6 r11 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r10.m
            r12 = 2
            r13 = 1
            r14 = 0
            if (r2 == 0) goto L42
            if (r2 == r13) goto L38
            if (r2 != r12) goto L32
            defpackage.hzg.W(r1)     // Catch: java.lang.Throwable -> La6
            goto La1
        L32:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r14
        L38:
            org.json.JSONObject r0 = r10.j
            igu r2 = r10.i
            ch10 r3 = r10.h
            defpackage.hzg.W(r1)     // Catch: java.lang.Throwable -> La6
            goto L81
        L42:
            defpackage.hzg.W(r1)
            ect r1 = defpackage.gct.c     // Catch: java.lang.Throwable -> La6
            org.json.JSONObject r15 = new org.json.JSONObject     // Catch: java.lang.Throwable -> La6
            r15.<init>()     // Catch: java.lang.Throwable -> La6
            java.lang.String r1 = "type"
            java.lang.String r2 = "upload_succeeded"
            r15.put(r1, r2)     // Catch: java.lang.Throwable -> La6
            java.lang.String r1 = "session_id"
            r2 = r21
            r15.put(r1, r2)     // Catch: java.lang.Throwable -> La6
            java.lang.String r1 = "version"
            java.lang.String r2 = "1"
            r15.put(r1, r2)     // Catch: java.lang.Throwable -> La6
            java.lang.String r3 = "upload_start_time"
            java.lang.String r6 = "upload_end_time"
            r9 = r22
            r10.h = r9     // Catch: java.lang.Throwable -> La6
            r10.i = r0     // Catch: java.lang.Throwable -> La6
            r10.j = r15     // Catch: java.lang.Throwable -> La6
            r10.m = r13     // Catch: java.lang.Throwable -> La6
            r7 = 0
            r1 = r17
            r4 = r19
            java.lang.Object r1 = r0.d(r1, r3, r4, r6, r7, r9, r10)     // Catch: java.lang.Throwable -> La6
            if (r1 != r11) goto L7c
            goto La0
        L7c:
            r2 = r16
            r3 = r22
            r0 = r15
        L81:
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Throwable -> La6
            java.lang.String r4 = "input_standardization_requested"
            sng r3 = r3.a     // Catch: java.lang.Throwable -> La6
            r3.getClass()     // Catch: java.lang.Throwable -> La6
            r1.put(r4, r13)     // Catch: java.lang.Throwable -> La6
            java.lang.String r3 = "data"
            r0.put(r3, r1)     // Catch: java.lang.Throwable -> La6
            r10.h = r14     // Catch: java.lang.Throwable -> La6
            r10.i = r14     // Catch: java.lang.Throwable -> La6
            r10.j = r14     // Catch: java.lang.Throwable -> La6
            r10.m = r12     // Catch: java.lang.Throwable -> La6
            java.lang.Object r0 = r2.l(r0, r10)     // Catch: java.lang.Throwable -> La6
            if (r0 != r11) goto La1
        La0:
            return r11
        La1:
            kotlin.Unit r0 = kotlin.Unit.a     // Catch: java.lang.Throwable -> La6
            ect r1 = defpackage.gct.c     // Catch: java.lang.Throwable -> La6
            return r0
        La6:
            r0 = move-exception
            ect r1 = defpackage.gct.c
            fct r1 = new fct
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.igu.k(long, long, java.lang.String, ch10, yk6):java.lang.Object");
    }

    public Object l(JSONObject jSONObject, yk6 yk6Var) {
        t2o t2oVarNewBuilder = vil.b.newBuilder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        t2oVarNewBuilder.c(0L, timeUnit);
        t2oVarNewBuilder.A = ua20.c(RtspHeaders.Values.TIMEOUT, 10L, timeUnit);
        t2oVarNewBuilder.c.add(new jh10());
        OkHttpClient okHttpClientB = t2oVarNewBuilder.b();
        m6t m6tVar = new m6t();
        m6tVar.h("https://mobile.muxanalytics.com/api/upload-sdk-native");
        s6t s6tVar = t6t.Companion;
        String string = jSONObject.toString();
        string.getClass();
        Pattern pattern = usk.e;
        usk uskVarS = eo1.s(HttpHeaders.Values.APPLICATION_JSON);
        s6tVar.getClass();
        m6tVar.f("POST", s6t.b(string, uskVarS));
        n6t n6tVarB = m6tVar.b();
        pi9 pi9Var = pi9.a;
        Object objK0 = ln1.K0(yn8.b, new tl4(okHttpClientB, n6tVarB, null, (byte) 1), yk6Var);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    @Override // defpackage.m3w
    public String m() {
        return "com.zhiliaoapp.musically";
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
    }

    @Override // defpackage.tp40, defpackage.pr50
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void mo425b() {
    }
}
