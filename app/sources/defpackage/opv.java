package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.ViewGroup;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.qazaqtour.model.MapIdentifier;
import com.google.android.gms.ads.internal.overlay.zzc;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class opv implements bn4, c660 {
    public static opv f;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public opv(Typeface typeface, v2l v2lVar) {
        int i;
        int i2;
        int i3;
        int i4;
        this.e = typeface;
        this.b = v2lVar;
        this.d = new y2l(1024);
        int iA = v2lVar.a(6);
        if (iA != 0) {
            int i5 = iA + v2lVar.b;
            i = ((ByteBuffer) v2lVar.e).getInt(((ByteBuffer) v2lVar.e).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.c = new char[i * 2];
        int iA2 = v2lVar.a(6);
        if (iA2 != 0) {
            int i6 = iA2 + v2lVar.b;
            i2 = ((ByteBuffer) v2lVar.e).getInt(((ByteBuffer) v2lVar.e).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            h510 h510Var = new h510(this, i7);
            u2l u2lVarB = h510Var.b();
            int iA3 = u2lVarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) u2lVarB.e).getInt(iA3 + u2lVarB.b) : 0, (char[]) this.c, i7 * 2);
            u2l u2lVarB2 = h510Var.b();
            int iA4 = u2lVarB2.a(16);
            if (iA4 != 0) {
                int i8 = iA4 + u2lVarB2.b;
                i3 = ((ByteBuffer) u2lVarB2.e).getInt(((ByteBuffer) u2lVarB2.e).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            oo3.w("invalid metadata codepoint length", i3 > 0);
            y2l y2lVar = (y2l) this.d;
            u2l u2lVarB3 = h510Var.b();
            int iA5 = u2lVarB3.a(16);
            if (iA5 != 0) {
                int i9 = iA5 + u2lVarB3.b;
                i4 = ((ByteBuffer) u2lVarB3.e).getInt(((ByteBuffer) u2lVarB3.e).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            y2lVar.a(h510Var, 0, i4 - 1);
        }
    }

    public static synchronized opv d() {
        opv opvVar;
        opvVar = f;
        if (opvVar == null) {
            opvVar = new opv((byte) 0);
            f = opvVar;
        }
        return opvVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a8, code lost:
    
        if (r0 == r3) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(defpackage.yk6 r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.c
            r1 = r0
            rt60 r1 = (defpackage.rt60) r1
            java.lang.Object r0 = r13.b
            r2 = r0
            android.app.Application r2 = (android.app.Application) r2
            boolean r0 = r14 instanceof defpackage.cb0
            if (r0 == 0) goto L1e
            r0 = r14
            cb0 r0 = (defpackage.cb0) r0
            int r3 = r0.l
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1e
            int r3 = r3 - r4
            r0.l = r3
        L1c:
            r14 = r0
            goto L24
        L1e:
            cb0 r0 = new cb0
            r0.<init>(r13, r14)
            goto L1c
        L24:
            java.lang.Object r0 = r14.j
            vo6 r3 = defpackage.vo6.COROUTINE_SUSPENDED
            int r4 = r14.l
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L4c
            if (r4 == r6) goto L42
            if (r4 != r5) goto L3b
            android.app.Application r2 = r14.i
            java.lang.String r13 = r14.h
            defpackage.hzg.W(r0)
            goto Lab
        L3b:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            r13 = 0
            return r13
        L42:
            android.app.Application r4 = r14.i
            java.lang.String r6 = r14.h
            defpackage.hzg.W(r0)     // Catch: java.lang.Throwable -> L4a
            goto L6c
        L4a:
            r0 = move-exception
            goto L75
        L4c:
            defpackage.hzg.W(r0)
            java.lang.Object r0 = r13.d
            wvh r0 = (defpackage.wvh) r0
            r0.get()
            ect r0 = defpackage.gct.c     // Catch: java.lang.Throwable -> L4a
            java.lang.String r0 = defpackage.a3j.A()     // Catch: java.lang.Throwable -> L4a
            r14.h = r0     // Catch: java.lang.Throwable -> L4a
            r14.i = r2     // Catch: java.lang.Throwable -> L4a
            r14.l = r6     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r4 = r1.r(r6, r14)     // Catch: java.lang.Throwable -> L4a
            if (r4 != r3) goto L69
            goto Laa
        L69:
            r6 = r0
            r0 = r4
            r4 = r2
        L6c:
            a4b r0 = (defpackage.a4b) r0     // Catch: java.lang.Throwable -> L4a
            xm8 r0 = defpackage.w3b.a(r4, r6, r0)     // Catch: java.lang.Throwable -> L4a
            ect r4 = defpackage.gct.c     // Catch: java.lang.Throwable -> L4a
            goto L7d
        L75:
            ect r4 = defpackage.gct.c
            fct r4 = new fct
            r4.<init>(r0)
            r0 = r4
        L7d:
            java.lang.Throwable r9 = defpackage.gct.b(r0)
            if (r9 != 0) goto L86
            xm8 r0 = (defpackage.xm8) r0
            goto Lb1
        L86:
            java.lang.Object r13 = r13.e
            ofy r13 = (defpackage.ofy) r13
            tfj r6 = r13.a()
            r11 = 0
            r12 = 24
            java.lang.String r7 = "AmplitudeExperimentClientFactory"
            java.lang.String r8 = "Problem initializing Amplitude Experiment SDK"
            r10 = 0
            defpackage.tfj.k(r6, r7, r8, r9, r10, r11, r12)
            java.lang.String r13 = defpackage.a3j.A()
            r14.h = r13
            r14.i = r2
            r14.l = r5
            r0 = 0
            java.lang.Object r0 = r1.r(r0, r14)
            if (r0 != r3) goto Lab
        Laa:
            return r3
        Lab:
            a4b r0 = (defpackage.a4b) r0
            xm8 r0 = defpackage.w3b.a(r2, r13, r0)
        Lb1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.opv.a(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public Object b(double d, double d2, n3l n3lVar, yk6 yk6Var) {
        j9b j9bVar;
        Object objA;
        if (yk6Var instanceof j9b) {
            j9bVar = (j9b) yk6Var;
            int i = j9bVar.j;
            if ((i & Level.ALL_INT) != 0) {
                j9bVar.j = i - Level.ALL_INT;
            } else {
                j9bVar = new j9b(this, yk6Var);
            }
        } else {
            j9bVar = new j9b(this, yk6Var);
        }
        j9b j9bVar2 = j9bVar;
        Object obj = j9bVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = j9bVar2.j;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.c;
            k9b k9bVar = new k9b(this, d, d2, n3lVar, null);
            l9b l9bVar = new l9b(this, d, d2, n3lVar, null);
            j9bVar2.j = 1;
            objA = yzaVar.a(k9bVar, l9bVar, j9bVar2);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            Pair pair = (Pair) objA;
            return new n9b(new rje((String) pair.b, (List) pair.c));
        }
        tfj.k(((ofy) this.e).a(), "ExploreDistanceAwayGeoIsochroneRepository", "Error fetching distance away isochrone", thB, null, null, 24);
        return m9b.a;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0304  */
    @Override // defpackage.c660
    public void c(Object obj) {
        boolean zB;
        boolean z;
        String string;
        Map map = (Map) this.c;
        String str = (String) obj;
        if (((Boolean) qb40.a().a(xa40.I9)).booleanValue()) {
            map.put("u", str);
        }
        vf40 vf40Var = (vf40) this.e;
        pq30 pq30Var = (pq30) this.d;
        String str2 = (String) this.b;
        cf50 cf50Var = vf40Var.f;
        gt40 gt40Var = (gt40) pq30Var;
        fp50 fp50VarV = gt40Var.V();
        hp50 hp50VarN0 = gt40Var.n0();
        boolean zA = false;
        String str3 = "";
        if (fp50VarV == null || hp50VarN0 == null) {
            zB = false;
        } else {
            str3 = hp50VarN0.b;
            zB = fp50VarV.b();
        }
        boolean z2 = (((Boolean) qb40.a().a(xa40.qa)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals("0")) ? false : true;
        boolean z3 = ((Boolean) qb40.a().a(xa40.pc)).booleanValue() && map.containsKey("ig_cl") && ((String) map.get("ig_cl")).equals("true");
        if ("expand".equalsIgnoreCase(str2)) {
            if (gt40Var.J()) {
                zvz.W("Cannot expand WebView that is already expanded.");
                return;
            } else {
                vf40Var.g(false);
                gt40Var.w(vf40.a(map), "1".equals(map.get("custom_close")), z2);
                return;
            }
        }
        if ("webapp".equalsIgnoreCase(str2)) {
            vf40Var.g(false);
            if (((Boolean) qb40.a().a(xa40.Ab)).booleanValue() && Objects.equals(map.get("is_allowed_for_lock_screen"), "1")) {
                zA = true;
            }
            if (str != 0) {
                gt40Var.H0("1".equals(map.get("custom_close")), vf40.a(map), str, z2, zA);
                return;
            } else {
                gt40Var.B((String) map.get("html"), (String) map.get("baseurl"), "1".equals(map.get("custom_close")), vf40.a(map), z2);
                return;
            }
        }
        if ("chrome_custom_tab".equalsIgnoreCase(str2)) {
            Context context = gt40Var.getContext();
            if (((Boolean) qb40.a().a(xa40.A4)).booleanValue()) {
                zvz.N("User opt out chrome custom tab.");
                vf40Var.i(10);
            } else {
                if (!((Boolean) qb40.a().a(xa40.v4)).booleanValue()) {
                    zA = hb40.a(context);
                } else if (ew7.b(context) != null) {
                    zA = true;
                }
                if (zA) {
                    boolean z4 = zB;
                    String str4 = str3;
                    boolean z5 = z2;
                    vf40Var.g(true);
                    if (TextUtils.isEmpty(str)) {
                        zvz.W("Cannot open browser with null or empty url");
                        vf40Var.i(7);
                        return;
                    }
                    Uri uriC = vf40.c(vf40.b(gt40Var.getContext(), gt40Var.U(), Uri.parse(str), gt40Var.K(), gt40Var.e(), gt40Var.Q0()));
                    if (z4 && cf50Var != null && vf40Var.h(pq30Var, gt40Var.getContext(), uriC.toString(), str4)) {
                        return;
                    }
                    vf40Var.h = new of40(vf40Var);
                    gt40Var.W0(new zzc(null, uriC.toString(), null, null, null, null, null, null, new ngn(vf40Var.h), true), z5, z3, str4);
                    return;
                }
                vf40Var.i(4);
            }
            map.put("use_first_package", "true");
            map.put("use_running_process", "true");
            vf40Var.e(pq30Var, map, zB, str3, z2, z3);
            return;
        }
        boolean z6 = zB;
        String str5 = str3;
        boolean z7 = z2;
        if ("app".equalsIgnoreCase(str2) && "true".equalsIgnoreCase((String) map.get("system_browser"))) {
            vf40Var.e(pq30Var, map, z6, str5, z7, z3);
            return;
        }
        if ("open_app".equalsIgnoreCase(str2)) {
            if (((Boolean) qb40.a().a(xa40.S7)).booleanValue()) {
                vf40Var.g(true);
                String str6 = (String) map.get("p");
                if (str6 == null) {
                    zvz.W("Package name missing from open app action.");
                    return;
                }
                if (z6 && cf50Var != null && vf40Var.h(pq30Var, gt40Var.getContext(), str6, str5)) {
                    return;
                }
                PackageManager packageManager = gt40Var.getContext().getPackageManager();
                if (packageManager == null) {
                    zvz.W("Cannot get package manager from open app action.");
                    return;
                }
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str6);
                if (launchIntentForPackage != null) {
                    gt40Var.W0(new zzc(launchIntentForPackage, vf40Var.h), z7, z3, str5);
                    return;
                }
                return;
            }
            return;
        }
        vf40Var.g(true);
        String str7 = (String) map.get("intent_url");
        Intent uri = null;
        if (!TextUtils.isEmpty(str7)) {
            try {
                uri = Intent.parseUri(str7, 0);
            } catch (URISyntaxException e) {
                zvz.U("Error parsing the url: ".concat(String.valueOf(str7)), e);
            }
        }
        Intent intent = uri;
        if (intent != null && intent.getData() != null) {
            Uri data = intent.getData();
            if (!Uri.EMPTY.equals(data)) {
                Uri uriC2 = vf40.c(vf40.b(gt40Var.getContext(), gt40Var.U(), data, gt40Var.K(), gt40Var.e(), gt40Var.Q0()));
                if (TextUtils.isEmpty(intent.getType())) {
                    intent.setData(uriC2);
                } else {
                    if (((Boolean) qb40.a().a(xa40.T7)).booleanValue()) {
                        intent.setDataAndType(uriC2, intent.getType());
                    } else {
                        intent.setData(uriC2);
                    }
                }
            }
        }
        boolean z8 = ((Boolean) qb40.a().a(xa40.o8)).booleanValue() && "intent_async".equalsIgnoreCase(str2) && map.containsKey("event_id");
        HashMap map2 = new HashMap();
        if (z8) {
            vf40Var.h = new pf40(z7, pq30Var, map2, map);
            z = false;
        } else {
            z = z7;
        }
        if (intent != null) {
            if (!z6 || cf50Var == null || !vf40Var.h(pq30Var, gt40Var.getContext(), intent.getData().toString(), str5)) {
                gt40Var.W0(new zzc(intent, vf40Var.h), z, z3, str5);
                return;
            } else {
                if (z8) {
                    map2.put((String) map.get("event_id"), Boolean.TRUE);
                    ((ch40) pq30Var).c("openIntentAsync", map2);
                    return;
                }
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            string = str;
        } else {
            string = vf40.c(vf40.b(gt40Var.getContext(), gt40Var.U(), Uri.parse(str), gt40Var.K(), gt40Var.e(), gt40Var.Q0())).toString();
        }
        if (!z6 || cf50Var == null || !vf40Var.h(pq30Var, gt40Var.getContext(), string, str5)) {
            gt40Var.W0(new zzc((String) map.get(IntegerTokenConverter.CONVERTER_KEY), string, (String) map.get("m"), (String) map.get("p"), (String) map.get("c"), (String) map.get("f"), (String) map.get("e"), vf40Var.h), z, z3, str5);
        } else if (z8) {
            map2.put((String) map.get("event_id"), Boolean.TRUE);
            ((ch40) pq30Var).c("openIntentAsync", map2);
        }
    }

    public fi3 e(p45 p45Var) {
        Object er20Var;
        HashMap map = (HashMap) this.e;
        Object obj = map.get(p45Var);
        if (obj == null) {
            l8i l8iVar = (l8i) this.d;
            ViewGroup viewGroup = (ViewGroup) this.b;
            mi3 mi3VarC = uf30.C((List) this.c, p45Var);
            int iW = jg3.w(p45Var);
            if (iW == 0) {
                er20Var = new er20(mi3VarC, viewGroup, l8iVar);
            } else {
                if (iW == 1) {
                    new qi3();
                    mi3VarC.getClass();
                    rbc.f();
                    return null;
                }
                if (iW == 2) {
                    mi3VarC.getClass();
                    yjx.r(mi3VarC);
                    throw null;
                }
                if (iW == 3) {
                    er20Var = new u8k(mi3VarC, viewGroup, l8iVar, (byte) 0);
                } else {
                    if (iW != 4) {
                        k530.a();
                        return null;
                    }
                    er20Var = new u8k(mi3VarC, viewGroup, l8iVar, (byte) 1);
                }
            }
            obj = er20Var;
            map.put(p45Var, obj);
        }
        return (fi3) obj;
    }

    public boolean f(Context context) {
        if (((Boolean) this.d) == null) {
            this.d = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.c).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.d).booleanValue();
    }

    public boolean g(Context context) {
        Boolean boolValueOf = (Boolean) this.c;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
            this.c = boolValueOf;
        }
        if (!boolValueOf.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0212 A[LOOP:1: B:96:0x0203->B:100:0x0212, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:103:0x0218  */
    /* JADX WARN: Code duplicated, block: B:105:0x0224  */
    /* JADX WARN: Code duplicated, block: B:107:0x022e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:? A[LOOP:0: B:81:0x01ae->B:112:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0216 A[EDGE_INSN: B:114:0x0216->B:102:0x0216 BREAK  A[LOOP:1: B:96:0x0203->B:100:0x0212], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0116  */
    /* JADX WARN: Code duplicated, block: B:56:0x012b A[LOOP:2: B:54:0x0125->B:56:0x012b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x013b  */
    /* JADX WARN: Code duplicated, block: B:59:0x013e  */
    /* JADX WARN: Code duplicated, block: B:62:0x014a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:95:0x0201  */
    /* JADX WARN: Code duplicated, block: B:97:0x0205  */
    /* JADX WARN: Multi-variable type inference failed */
    public Enum h(yk6 yk6Var) {
        vpe vpeVar;
        i43 i43Var;
        nsy nsyVar;
        Long mapLocalId;
        i43 i43Var2;
        nsy nsyVar2;
        List list;
        Object objW;
        List list2;
        MapIdentifier mapIdentifier;
        MapIdentifier mapIdentifier2;
        Long trailRemoteId;
        List list3;
        i43 i43Var3;
        List list4;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayListS0;
        i43 legacyEquivalent;
        ArrayList arrayList2;
        i43[] i43VarArrValues;
        int length;
        int i;
        i43 i43Var4;
        Iterator it2;
        if (yk6Var instanceof vpe) {
            vpeVar = (vpe) yk6Var;
            int i2 = vpeVar.m;
            if ((i2 & Level.ALL_INT) != 0) {
                vpeVar.m = i2 - Level.ALL_INT;
            } else {
                vpeVar = new vpe(this, yk6Var);
            }
        } else {
            vpeVar = new vpe(this, yk6Var);
        }
        Object objA = vpeVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = vpeVar.m;
        i43 i43Var5 = null;
        Object[] objArr = 0;
        if (i3 == 0) {
            hzg.W(objA);
            xse xseVar = (xse) this.c;
            vpeVar.m = 1;
            objA = xseVar.a(vpeVar);
            if (objA != vo6Var) {
            }
            return vo6Var;
        }
        if (i3 == 1) {
            hzg.W(objA);
        } else {
            if (i3 == 2) {
                i43Var = vpeVar.h;
                hzg.W(objA);
                nsyVar = (nsy) objA;
                if (nsyVar != null || (mapIdentifier = nsyVar.a) == null) {
                    mapLocalId = null;
                } else {
                    mapLocalId = mapIdentifier.getMapLocalId();
                }
                y.a("GetInitialStyle", "contentDownloads: " + nsyVar);
                if (nsyVar != null || (list2 = nsyVar.b) == null || !(!list2.isEmpty())) {
                    if (mapLocalId != null) {
                        y.a("GetInitialStyle", "fall back, checking database downloads");
                        gfw gfwVarF = ((qty) ((ya30) this.d)).f(mapLocalId.longValue());
                        vpeVar.h = i43Var;
                        vpeVar.i = nsyVar;
                        vpeVar.m = 3;
                        objW = al6.W(gfwVarF, vpeVar);
                        if (objW != vo6Var) {
                            i43 i43Var6 = i43Var;
                            nsyVar2 = nsyVar;
                            objA = objW;
                            i43Var2 = i43Var6;
                            list4 = (List) objA;
                            if (list4 != null) {
                                List list5 = list4;
                                arrayList = new ArrayList(jz4.q(10, list5));
                                it = list5.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((s0k) it.next()).g());
                                }
                                list = arrayList;
                            } else {
                                list = y9a.b;
                            }
                        }
                    } else {
                        i43Var2 = i43Var;
                        nsyVar2 = nsyVar;
                        list = y9a.b;
                    }
                    return vo6Var;
                }
                List list6 = list2;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list6));
                Iterator it3 = list6.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((s0k) it3.next()).g());
                }
                i43 i43Var7 = i43Var;
                nsyVar2 = nsyVar;
                list = arrayList3;
                i43Var2 = i43Var7;
                y.a("GetInitialStyle", "Checking area downloads");
                if (nsyVar2 == null) {
                }
                List list7 = list;
                List listC = y9a.b;
                list3 = list7;
                i43Var3 = i43Var2;
                arrayListS0 = CollectionsKt.s0(list3, listC);
                y.a("GetInitialStyle", "downloadsLayerUids: " + arrayListS0);
                legacyEquivalent = i43Var3.toLegacyEquivalent();
                if (!arrayListS0.isEmpty()) {
                    it2 = arrayListS0.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.f((String) it2.next(), legacyEquivalent.getLayerUid())) {
                            d6e.C("Preferred map layer is downloaded, using: ", legacyEquivalent.getLayerUid(), "GetInitialStyle");
                            return legacyEquivalent;
                        }
                    }
                }
                if (arrayListS0.isEmpty()) {
                    arrayList2 = null;
                } else {
                    arrayList2 = arrayListS0;
                }
                if (arrayList2 != null) {
                    i43VarArrValues = i43.values();
                    y.a("GetInitialStyle", "layerTypes: ".concat(w52.H(i43VarArrValues, null, null, null, new m1e((byte) 17), 31)));
                    if (!arrayListS0.contains(i43Var3.getLayerUid())) {
                        length = i43VarArrValues.length;
                        i = 0;
                        while (true) {
                            if (i >= length) {
                                i43Var4 = null;
                                break;
                            }
                            i43Var4 = i43VarArrValues[i];
                            if (arrayListS0.contains(i43Var4.getLayerUid())) {
                                break;
                                break;
                            }
                            i++;
                        }
                        if (i43Var4 != null) {
                            d6e.C("First downloaded layer found, using: ", i43Var4.getLayerUid(), "GetInitialStyle");
                            i43Var5 = i43Var4;
                        }
                        if (i43Var5 != null) {
                            return i43Var5;
                        }
                        d6e.C("No downloaded layer found, using default: ", i43Var3.getLayerUid(), "GetInitialStyle");
                        return i43Var3;
                    }
                }
                return i43Var3;
            }
            if (i3 == 3) {
                nsyVar2 = vpeVar.i;
                i43Var2 = vpeVar.h;
                hzg.W(objA);
                list4 = (List) objA;
                if (list4 != null) {
                    List list8 = list4;
                    arrayList = new ArrayList(jz4.q(10, list8));
                    it = list8.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((s0k) it.next()).g());
                    }
                    list = arrayList;
                } else {
                    list = y9a.b;
                }
                y.a("GetInitialStyle", "Checking area downloads");
                if (nsyVar2 == null && (mapIdentifier2 = nsyVar2.a) != null && (trailRemoteId = mapIdentifier2.getTrailRemoteId()) != null) {
                    long jLongValue = trailRemoteId.longValue();
                    xi50 xi50Var = (xi50) this.e;
                    vpeVar.h = i43Var2;
                    vpeVar.i = null;
                    vpeVar.j = list;
                    vpeVar.m = 4;
                    Enum enumW = xi50Var.w(jLongValue, vpeVar);
                    if (enumW != vo6Var) {
                        List list9 = list;
                        objA = enumW;
                        list3 = list9;
                        i43Var3 = i43Var2;
                    }
                    return vo6Var;
                }
                List list10 = list;
                List listC2 = y9a.b;
                list3 = list10;
                i43Var3 = i43Var2;
                arrayListS0 = CollectionsKt.s0(list3, listC2);
                y.a("GetInitialStyle", "downloadsLayerUids: " + arrayListS0);
                legacyEquivalent = i43Var3.toLegacyEquivalent();
                if (!arrayListS0.isEmpty()) {
                    it2 = arrayListS0.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.f((String) it2.next(), legacyEquivalent.getLayerUid())) {
                            d6e.C("Preferred map layer is downloaded, using: ", legacyEquivalent.getLayerUid(), "GetInitialStyle");
                            return legacyEquivalent;
                        }
                    }
                }
                if (arrayListS0.isEmpty()) {
                    arrayList2 = arrayListS0;
                } else {
                    arrayList2 = null;
                }
                if (arrayList2 != null) {
                    i43VarArrValues = i43.values();
                    y.a("GetInitialStyle", "layerTypes: ".concat(w52.H(i43VarArrValues, null, null, null, new m1e((byte) 17), 31)));
                    if (!arrayListS0.contains(i43Var3.getLayerUid())) {
                        length = i43VarArrValues.length;
                        i = 0;
                        while (true) {
                            if (i >= length) {
                                i43Var4 = null;
                                break;
                            }
                            i43Var4 = i43VarArrValues[i];
                            if (arrayListS0.contains(i43Var4.getLayerUid())) {
                                break;
                            }
                            i++;
                        }
                        if (i43Var4 != null) {
                            d6e.C("First downloaded layer found, using: ", i43Var4.getLayerUid(), "GetInitialStyle");
                            i43Var5 = i43Var4;
                        }
                        if (i43Var5 != null) {
                            return i43Var5;
                        }
                        d6e.C("No downloaded layer found, using default: ", i43Var3.getLayerUid(), "GetInitialStyle");
                        return i43Var3;
                    }
                }
                return i43Var3;
            }
            if (i3 != 4) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list3 = (List) vpeVar.j;
            i43Var3 = vpeVar.h;
            hzg.W(objA);
        }
        y50 y50Var = (y50) objA;
        if (y50Var == null || (listC2 = a.c(y50Var.getLayerUid())) == null) {
            list = list3;
            i43Var2 = i43Var3;
            List list11 = list;
            List listC3 = y9a.b;
            list3 = list11;
            i43Var3 = i43Var2;
        }
        arrayListS0 = CollectionsKt.s0(list3, listC3);
        y.a("GetInitialStyle", "downloadsLayerUids: " + arrayListS0);
        legacyEquivalent = i43Var3.toLegacyEquivalent();
        if (!arrayListS0.isEmpty()) {
            it2 = arrayListS0.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.f((String) it2.next(), legacyEquivalent.getLayerUid())) {
                    d6e.C("Preferred map layer is downloaded, using: ", legacyEquivalent.getLayerUid(), "GetInitialStyle");
                    return legacyEquivalent;
                }
            }
        }
        if (arrayListS0.isEmpty()) {
            arrayList2 = arrayListS0;
        } else {
            arrayList2 = null;
        }
        if (arrayList2 != null) {
            i43VarArrValues = i43.values();
            y.a("GetInitialStyle", "layerTypes: ".concat(w52.H(i43VarArrValues, null, null, null, new m1e((byte) 17), 31)));
            if (!arrayListS0.contains(i43Var3.getLayerUid())) {
                length = i43VarArrValues.length;
                i = 0;
                while (true) {
                    if (i >= length) {
                        i43Var4 = null;
                        break;
                    }
                    i43Var4 = i43VarArrValues[i];
                    if (arrayListS0.contains(i43Var4.getLayerUid())) {
                        break;
                        break;
                    }
                    i++;
                }
                if (i43Var4 != null) {
                    d6e.C("First downloaded layer found, using: ", i43Var4.getLayerUid(), "GetInitialStyle");
                    i43Var5 = i43Var4;
                }
                if (i43Var5 != null) {
                    return i43Var5;
                }
                d6e.C("No downloaded layer found, using default: ", i43Var3.getLayerUid(), "GetInitialStyle");
                return i43Var3;
            }
        }
        return i43Var3;
        i43 i43Var8 = (i43) objA;
        itj itjVar = (itj) this.b;
        if (itjVar == null) {
            return i43Var8;
        }
        jtj jtjVar = (jtj) itjVar;
        vf3 vf3VarJ = cn1.j(ued.c(jtjVar.b.a(), new k1g((Continuation) (objArr == true ? 1 : 0), (Object) jtjVar, (byte) 5)), h.b);
        vpeVar.h = i43Var8;
        vpeVar.m = 2;
        Object objV = al6.V(vf3VarJ, vpeVar);
        if (objV != vo6Var) {
            i43Var = i43Var8;
            objA = objV;
            nsyVar = (nsy) objA;
            if (nsyVar != null) {
                mapLocalId = null;
            } else {
                mapLocalId = null;
            }
            y.a("GetInitialStyle", "contentDownloads: " + nsyVar);
            if (nsyVar != null) {
                if (mapLocalId != null) {
                    i43Var2 = i43Var;
                    nsyVar2 = nsyVar;
                    list = y9a.b;
                    y.a("GetInitialStyle", "Checking area downloads");
                    if (nsyVar2 == null) {
                    }
                    List list12 = list;
                    List listC4 = y9a.b;
                    list3 = list12;
                    i43Var3 = i43Var2;
                    arrayListS0 = CollectionsKt.s0(list3, listC4);
                    y.a("GetInitialStyle", "downloadsLayerUids: " + arrayListS0);
                    legacyEquivalent = i43Var3.toLegacyEquivalent();
                    if (!arrayListS0.isEmpty()) {
                        it2 = arrayListS0.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.f((String) it2.next(), legacyEquivalent.getLayerUid())) {
                                d6e.C("Preferred map layer is downloaded, using: ", legacyEquivalent.getLayerUid(), "GetInitialStyle");
                                return legacyEquivalent;
                            }
                        }
                    }
                    if (arrayListS0.isEmpty()) {
                        arrayList2 = arrayListS0;
                    } else {
                        arrayList2 = null;
                    }
                    if (arrayList2 != null) {
                        i43VarArrValues = i43.values();
                        y.a("GetInitialStyle", "layerTypes: ".concat(w52.H(i43VarArrValues, null, null, null, new m1e((byte) 17), 31)));
                        if (!arrayListS0.contains(i43Var3.getLayerUid())) {
                            length = i43VarArrValues.length;
                            i = 0;
                            while (true) {
                                if (i >= length) {
                                    i43Var4 = null;
                                    break;
                                }
                                i43Var4 = i43VarArrValues[i];
                                if (arrayListS0.contains(i43Var4.getLayerUid())) {
                                    break;
                                    break;
                                }
                                i++;
                            }
                            if (i43Var4 != null) {
                                d6e.C("First downloaded layer found, using: ", i43Var4.getLayerUid(), "GetInitialStyle");
                                i43Var5 = i43Var4;
                            }
                            if (i43Var5 != null) {
                                return i43Var5;
                            }
                            d6e.C("No downloaded layer found, using default: ", i43Var3.getLayerUid(), "GetInitialStyle");
                            return i43Var3;
                        }
                    }
                    return i43Var3;
                }
                y.a("GetInitialStyle", "fall back, checking database downloads");
                gfw gfwVarF2 = ((qty) ((ya30) this.d)).f(mapLocalId.longValue());
                vpeVar.h = i43Var;
                vpeVar.i = nsyVar;
                vpeVar.m = 3;
                objW = al6.W(gfwVarF2, vpeVar);
                if (objW != vo6Var) {
                    i43 i43Var9 = i43Var;
                    nsyVar2 = nsyVar;
                    objA = objW;
                    i43Var2 = i43Var9;
                    list4 = (List) objA;
                    if (list4 != null) {
                        List list13 = list4;
                        arrayList = new ArrayList(jz4.q(10, list13));
                        it = list13.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((s0k) it.next()).g());
                        }
                        list = arrayList;
                    } else {
                        list = y9a.b;
                    }
                    y.a("GetInitialStyle", "Checking area downloads");
                    if (nsyVar2 == null) {
                    }
                    List list14 = list;
                    List listC5 = y9a.b;
                    list3 = list14;
                    i43Var3 = i43Var2;
                    arrayListS0 = CollectionsKt.s0(list3, listC5);
                    y.a("GetInitialStyle", "downloadsLayerUids: " + arrayListS0);
                    legacyEquivalent = i43Var3.toLegacyEquivalent();
                    if (!arrayListS0.isEmpty()) {
                        it2 = arrayListS0.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.f((String) it2.next(), legacyEquivalent.getLayerUid())) {
                                d6e.C("Preferred map layer is downloaded, using: ", legacyEquivalent.getLayerUid(), "GetInitialStyle");
                                return legacyEquivalent;
                            }
                        }
                    }
                    if (arrayListS0.isEmpty()) {
                        arrayList2 = arrayListS0;
                    } else {
                        arrayList2 = null;
                    }
                    if (arrayList2 != null) {
                        i43VarArrValues = i43.values();
                        y.a("GetInitialStyle", "layerTypes: ".concat(w52.H(i43VarArrValues, null, null, null, new m1e((byte) 17), 31)));
                        if (!arrayListS0.contains(i43Var3.getLayerUid())) {
                            length = i43VarArrValues.length;
                            i = 0;
                            while (true) {
                                if (i >= length) {
                                    i43Var4 = null;
                                    break;
                                }
                                i43Var4 = i43VarArrValues[i];
                                if (arrayListS0.contains(i43Var4.getLayerUid())) {
                                    break;
                                    break;
                                }
                                i++;
                            }
                            if (i43Var4 != null) {
                                d6e.C("First downloaded layer found, using: ", i43Var4.getLayerUid(), "GetInitialStyle");
                                i43Var5 = i43Var4;
                            }
                            if (i43Var5 != null) {
                                return i43Var5;
                            }
                            d6e.C("No downloaded layer found, using default: ", i43Var3.getLayerUid(), "GetInitialStyle");
                            return i43Var3;
                        }
                    }
                    return i43Var3;
                }
            } else {
                if (mapLocalId != null) {
                    i43Var2 = i43Var;
                    nsyVar2 = nsyVar;
                    list = y9a.b;
                    y.a("GetInitialStyle", "Checking area downloads");
                    if (nsyVar2 == null) {
                    }
                    List list15 = list;
                    List listC6 = y9a.b;
                    list3 = list15;
                    i43Var3 = i43Var2;
                    arrayListS0 = CollectionsKt.s0(list3, listC6);
                    y.a("GetInitialStyle", "downloadsLayerUids: " + arrayListS0);
                    legacyEquivalent = i43Var3.toLegacyEquivalent();
                    if (!arrayListS0.isEmpty()) {
                        it2 = arrayListS0.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.f((String) it2.next(), legacyEquivalent.getLayerUid())) {
                                d6e.C("Preferred map layer is downloaded, using: ", legacyEquivalent.getLayerUid(), "GetInitialStyle");
                                return legacyEquivalent;
                            }
                        }
                    }
                    if (arrayListS0.isEmpty()) {
                        arrayList2 = arrayListS0;
                    } else {
                        arrayList2 = null;
                    }
                    if (arrayList2 != null) {
                        i43VarArrValues = i43.values();
                        y.a("GetInitialStyle", "layerTypes: ".concat(w52.H(i43VarArrValues, null, null, null, new m1e((byte) 17), 31)));
                        if (!arrayListS0.contains(i43Var3.getLayerUid())) {
                            length = i43VarArrValues.length;
                            i = 0;
                            while (true) {
                                if (i >= length) {
                                    i43Var4 = null;
                                    break;
                                }
                                i43Var4 = i43VarArrValues[i];
                                if (arrayListS0.contains(i43Var4.getLayerUid())) {
                                    break;
                                    break;
                                }
                                i++;
                            }
                            if (i43Var4 != null) {
                                d6e.C("First downloaded layer found, using: ", i43Var4.getLayerUid(), "GetInitialStyle");
                                i43Var5 = i43Var4;
                            }
                            if (i43Var5 != null) {
                                return i43Var5;
                            }
                            d6e.C("No downloaded layer found, using default: ", i43Var3.getLayerUid(), "GetInitialStyle");
                            return i43Var3;
                        }
                    }
                    return i43Var3;
                }
                y.a("GetInitialStyle", "fall back, checking database downloads");
                gfw gfwVarF3 = ((qty) ((ya30) this.d)).f(mapLocalId.longValue());
                vpeVar.h = i43Var;
                vpeVar.i = nsyVar;
                vpeVar.m = 3;
                objW = al6.W(gfwVarF3, vpeVar);
                if (objW != vo6Var) {
                    i43 i43Var10 = i43Var;
                    nsyVar2 = nsyVar;
                    objA = objW;
                    i43Var2 = i43Var10;
                    list4 = (List) objA;
                    if (list4 != null) {
                        List list16 = list4;
                        arrayList = new ArrayList(jz4.q(10, list16));
                        it = list16.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((s0k) it.next()).g());
                        }
                        list = arrayList;
                    } else {
                        list = y9a.b;
                    }
                    y.a("GetInitialStyle", "Checking area downloads");
                    if (nsyVar2 == null) {
                    }
                    List list17 = list;
                    List listC7 = y9a.b;
                    list3 = list17;
                    i43Var3 = i43Var2;
                    arrayListS0 = CollectionsKt.s0(list3, listC7);
                    y.a("GetInitialStyle", "downloadsLayerUids: " + arrayListS0);
                    legacyEquivalent = i43Var3.toLegacyEquivalent();
                    if (!arrayListS0.isEmpty()) {
                        it2 = arrayListS0.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.f((String) it2.next(), legacyEquivalent.getLayerUid())) {
                                d6e.C("Preferred map layer is downloaded, using: ", legacyEquivalent.getLayerUid(), "GetInitialStyle");
                                return legacyEquivalent;
                            }
                        }
                    }
                    if (arrayListS0.isEmpty()) {
                        arrayList2 = arrayListS0;
                    } else {
                        arrayList2 = null;
                    }
                    if (arrayList2 != null) {
                        i43VarArrValues = i43.values();
                        y.a("GetInitialStyle", "layerTypes: ".concat(w52.H(i43VarArrValues, null, null, null, new m1e((byte) 17), 31)));
                        if (!arrayListS0.contains(i43Var3.getLayerUid())) {
                            length = i43VarArrValues.length;
                            i = 0;
                            while (true) {
                                if (i >= length) {
                                    i43Var4 = null;
                                    break;
                                }
                                i43Var4 = i43VarArrValues[i];
                                if (arrayListS0.contains(i43Var4.getLayerUid())) {
                                    break;
                                    break;
                                }
                                i++;
                            }
                            if (i43Var4 != null) {
                                d6e.C("First downloaded layer found, using: ", i43Var4.getLayerUid(), "GetInitialStyle");
                                i43Var5 = i43Var4;
                            }
                            if (i43Var5 != null) {
                                return i43Var5;
                            }
                            d6e.C("No downloaded layer found, using default: ", i43Var3.getLayerUid(), "GetInitialStyle");
                            return i43Var3;
                        }
                    }
                    return i43Var3;
                }
            }
        }
        return vo6Var;
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        g470.c().h("OpenGmsgHandler.attributionReportingManager", th);
    }

    @Override // defpackage.bn4
    public an4 t(jn4 jn4Var) {
        jn4Var.getClass();
        flr flrVar = (flr) ((LinkedHashMap) this.e).get(jn4Var);
        if (flrVar == null) {
            return null;
        }
        return new an4((fkl) this.b, flrVar, (mb3) this.c, (ysw) ((x79) this.d).invoke(jn4Var));
    }

    public opv(itj itjVar, xse xseVar, ya30 ya30Var, xi50 xi50Var) {
        xseVar.getClass();
        ya30Var.getClass();
        this.b = itjVar;
        this.c = xseVar;
        this.d = ya30Var;
        this.e = xi50Var;
    }

    public /* synthetic */ opv(Object obj, Object obj2, Object obj3, Object obj4) {
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public opv(b00 b00Var, z310 z310Var, xvh xvhVar) {
        z310Var.getClass();
        this.b = b00Var;
        this.c = z310Var;
        this.d = xvhVar;
        z310Var.getClass();
        rt60 rt60Var = new rt60();
        rt60Var.b = this;
        rt60Var.c = z310Var;
        rt60Var.d = new s39(new pk5((byte) 24));
        this.e = rt60Var;
    }

    public opv(byte b) {
        switch (b) {
            case 13:
                this.b = new j52(0);
                this.c = new SparseArray();
                this.d = new qjj((Object) null);
                this.e = new j52(0);
                break;
            default:
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = new ArrayDeque();
                break;
        }
    }
}
