package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbxr;
import com.google.android.gms.internal.ads.zzfmw;
import com.google.android.gms.internal.ads.zzfmy;
import com.google.android.gms.internal.ads.zzgwz;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.security.GeneralSecurityException;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f2w implements taz, wnx, ix30, c660, n560, i33, j33 {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public f2w(le40 le40Var) {
        hd40 gd40Var;
        this.b = (byte) 15;
        this.d = new ArrayList();
        this.f = new xg20();
        this.g = new ArrayList();
        this.c = le40Var;
        id40 id40Var = null;
        try {
            List listF0 = le40Var.f0();
            if (listF0 != null) {
                for (Object obj : listF0) {
                    if (obj instanceof IBinder) {
                        IBinder iBinder = (IBinder) obj;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                        gd40Var = iInterfaceQueryLocalInterface instanceof hd40 ? (hd40) iInterfaceQueryLocalInterface : new gd40(iBinder);
                    } else {
                        gd40Var = null;
                    }
                    if (gd40Var != null) {
                        ((ArrayList) this.d).add(new id40(gd40Var));
                    }
                }
            }
        } catch (RemoteException e) {
            zvz.U("", e);
        }
        try {
            List listI = ((le40) this.c).I();
            if (listI != null) {
                for (Object obj2 : listI) {
                    s550 s550VarB4 = obj2 instanceof IBinder ? yn50.b4((IBinder) obj2) : null;
                    if (s550VarB4 != null) {
                        ((ArrayList) this.g).add(new x860(s550VarB4));
                    }
                }
            }
        } catch (RemoteException e2) {
            zvz.U("", e2);
        }
        try {
            hd40 hd40VarA = ((le40) this.c).a();
            if (hd40VarA != null) {
                id40Var = new id40(hd40VarA);
            }
        } catch (RemoteException e3) {
            zvz.U("", e3);
        }
        this.e = id40Var;
        try {
            if (((le40) this.c).e() != null) {
                new yaa(((le40) this.c).e());
            }
        } catch (RemoteException e4) {
            zvz.U("", e4);
        }
    }

    public static double D(n1d n1dVar, n6e n6eVar) {
        double dB = n6eVar.c - n1dVar.b();
        if (dB == 0.0d) {
            return 0.0d;
        }
        return n1dVar.a().a(n6eVar.b) / dB;
    }

    public static m240 I() {
        z140 z140VarZ = m240.Z();
        z140VarZ.d();
        m240.H((m240) z140VarZ.c, 32768L);
        return (m240) z140VarZ.c();
    }

    public static JSONObject J(Context context, VersionInfoParcel versionInfoParcel) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (((Boolean) cc40.b.e()).booleanValue()) {
                jSONObject.put("package_name", context.getPackageName());
            }
            jSONObject.put("js", versionInfoParcel.b);
            jSONObject.put("mf", cc40.c.e());
            jSONObject.put("cl", "726272644");
            jSONObject.put("rapid_rc", "dev");
            jSONObject.put("rapid_rollup", "HEAD");
            jSONObject.put("admob_module_version", 12451000);
            jSONObject.put("dynamite_local_version", ModuleDescriptor.MODULE_VERSION);
            jSONObject.put("dynamite_version", nx9.d(context, ModuleDescriptor.MODULE_ID, false));
            jSONObject.put("container_version", 12451000);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void L(f2w f2wVar, String str) {
        au50 au50Var = au50.DEFINED_BY_JAVASCRIPT;
        du50 du50Var = du50.DEFINED_BY_JAVASCRIPT;
        eu50 eu50Var = eu50.JAVASCRIPT;
        xt50 xt50Var = new xt50(lp3.B(au50Var, du50Var, eu50Var, eu50Var, false), new eg50((wuc) f2wVar.c, (WebView) f2wVar.d, null, null, wt50.HTML), str);
        ((HashMap) f2wVar.f).put(str, xt50Var);
        xv20 xv20Var = (xv20) f2wVar.e;
        xt50Var.b(xv20Var == null ? null : (View) xv20Var.get());
        for (lu50 lu50Var : ((mu50) f2wVar.g).a) {
            View view = (View) lu50Var.a.get();
            cu50 cu50Var = lu50Var.c;
            if (!xt50Var.f) {
                xt50Var.b.a(view, cu50Var);
            }
        }
        xt50Var.c();
    }

    public static void y(on20 on20Var) {
        g5w sharedValues = ConstraintLayout.getSharedValues();
        int i = on20Var.u;
        sju sjuVar = new sju((byte) 9);
        HashMap map = sharedValues.a;
        HashSet hashSet = (HashSet) map.get(Integer.valueOf(i));
        if (hashSet == null) {
            hashSet = new HashSet();
            map.put(Integer.valueOf(i), hashSet);
        }
        hashSet.add(new WeakReference(sjuVar));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object A(lvw lvwVar, long j, yk6 yk6Var) throws Throwable {
        ni00 ni00Var;
        lvw lvwVar2;
        String str;
        Throwable th;
        lvw lvwVar3;
        if (yk6Var instanceof ni00) {
            ni00Var = (ni00) yk6Var;
            int i = ni00Var.m;
            if ((i & Level.ALL_INT) != 0) {
                ni00Var.m = i - Level.ALL_INT;
            } else {
                ni00Var = new ni00(this, yk6Var);
            }
        } else {
            ni00Var = new ni00(this, yk6Var);
        }
        Object obj = ni00Var.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ni00Var.m;
        Unit unit = null;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lvwVar3 = ni00Var.j;
            String str2 = ni00Var.i;
            lvw lvwVar4 = ni00Var.h;
            try {
                hzg.W(obj);
                str = str2;
                lvwVar = lvwVar4;
                try {
                    unit = Unit.a;
                    lvwVar2 = lvwVar3;
                    phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
                    return unit;
                } catch (Throwable th2) {
                    th = th2;
                    phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar3.c);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                str = str2;
                lvwVar = lvwVar4;
                phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar3.c);
                throw th;
            }
        }
        hzg.W(obj);
        ofy ofyVar = lvwVar.a;
        eaz eazVar = lvwVar.b;
        str = "migrateLegacyTrail";
        ruw ruwVar = new ruw("migrateLegacyTrail", lvwVar.c);
        lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("migrateLegacyTrail", lvwVar.a.o(), eazVar, ruwVar);
        try {
            nfz nfzVarX = ((v78) ((f6i) this.c)).x(j);
            if (nfzVarX != null) {
                i6i i6iVar = (i6i) this.e;
                try {
                    ni00Var.h = lvwVar;
                    ni00Var.i = "migrateLegacyTrail";
                    ni00Var.j = lvwVar2;
                    ni00Var.m = 1;
                    if (i6iVar.R(nfzVarX, ni00Var) == vo6Var) {
                        return vo6Var;
                    }
                    lvwVar3 = lvwVar2;
                    unit = Unit.a;
                    lvwVar2 = lvwVar3;
                } catch (Throwable th4) {
                    th = th4;
                    lvwVar3 = lvwVar2;
                    phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar3.c);
                    throw th;
                }
            }
            phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
            return unit;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006b, code lost:
    
        if (r3.collect(r8, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object B(defpackage.yk6 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.kqx
            if (r0 == 0) goto L13
            r0 = r8
            kqx r0 = (defpackage.kqx) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            kqx r0 = new kqx
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L35
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r8)
            goto L6e
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r3
        L31:
            defpackage.hzg.W(r8)
            goto L45
        L35:
            defpackage.hzg.W(r8)
            java.lang.Object r8 = r7.c
            ov9 r8 = (defpackage.ov9) r8
            r0.j = r5
            ycd r8 = r8.Y()
            if (r8 != r1) goto L45
            goto L6d
        L45:
            ycd r8 = (defpackage.ycd) r8
            nrv r2 = new nrv
            r6 = 8
            r2.<init>(r8, r7, r6)
            ycd r8 = defpackage.j740.v(r2)
            e6m r2 = new e6m
            r6 = 21
            r2.<init>(r7, r3, r6)
            xdd r3 = new xdd
            r3.<init>(r8, r2, r5)
            vkm r8 = new vkm
            r2 = 24
            r8.<init>(r7, r2)
            r0.j = r4
            java.lang.Object r7 = r3.collect(r8, r0)
            if (r7 != r1) goto L6e
        L6d:
            return r1
        L6e:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2w.B(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009a A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:32:0x0095, B:34:0x009a, B:41:0x00a7, B:43:0x00ad, B:46:0x00b3, B:48:0x00b8, B:53:0x00c6, B:50:0x00bd, B:51:0x00c0, B:37:0x00a0), top: B:67:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0 A[Catch: all -> 0x00a3, LOOP:0: B:33:0x0098->B:37:0x00a0, LOOP_END, TryCatch #1 {all -> 0x00a3, blocks: (B:32:0x0095, B:34:0x009a, B:41:0x00a7, B:43:0x00ad, B:46:0x00b3, B:48:0x00b8, B:53:0x00c6, B:50:0x00bd, B:51:0x00c0, B:37:0x00a0), top: B:67:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:32:0x0095, B:34:0x009a, B:41:0x00a7, B:43:0x00ad, B:46:0x00b3, B:48:0x00b8, B:53:0x00c6, B:50:0x00bd, B:51:0x00c0, B:37:0x00a0), top: B:67:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b3 A[Catch: all -> 0x00a3, LOOP:1: B:42:0x00ab->B:46:0x00b3, LOOP_END, TryCatch #1 {all -> 0x00a3, blocks: (B:32:0x0095, B:34:0x009a, B:41:0x00a7, B:43:0x00ad, B:46:0x00b3, B:48:0x00b8, B:53:0x00c6, B:50:0x00bd, B:51:0x00c0, B:37:0x00a0), top: B:67:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b8 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:32:0x0095, B:34:0x009a, B:41:0x00a7, B:43:0x00ad, B:46:0x00b3, B:48:0x00b8, B:53:0x00c6, B:50:0x00bd, B:51:0x00c0, B:37:0x00a0), top: B:67:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00bd A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:32:0x0095, B:34:0x009a, B:41:0x00a7, B:43:0x00ad, B:46:0x00b3, B:48:0x00b8, B:53:0x00c6, B:50:0x00bd, B:51:0x00c0, B:37:0x00a0), top: B:67:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c0 A[Catch: all -> 0x00a3, TRY_LEAVE, TryCatch #1 {all -> 0x00a3, blocks: (B:32:0x0095, B:34:0x009a, B:41:0x00a7, B:43:0x00ad, B:46:0x00b3, B:48:0x00b8, B:53:0x00c6, B:50:0x00bd, B:51:0x00c0, B:37:0x00a0), top: B:67:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public Object C(int i, Object obj, yk6 yk6Var) throws Throwable {
        ha10 ha10Var;
        Object obj2;
        oil oilVar;
        mil milVar;
        int length;
        int i2;
        boolean z;
        int length2;
        int i3;
        d15 d15Var;
        b11 b11Var;
        Object obj3;
        Object obj4;
        Object obj5 = u8o.s;
        ge5 ge5Var = (ge5) this.d;
        Object[] objArr = (fe5[]) this.f;
        Object[] objArr2 = (Object[]) this.g;
        if (yk6Var instanceof ha10) {
            ha10Var = (ha10) yk6Var;
            int i4 = ha10Var.m;
            if ((i4 & Level.ALL_INT) != 0) {
                ha10Var.m = i4 - Level.ALL_INT;
            } else {
                ha10Var = new ha10(this, yk6Var);
            }
        } else {
            ha10Var = new ha10(this, yk6Var);
        }
        Object obj6 = ha10Var.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i5 = ha10Var.m;
        if (i5 == 0) {
            hzg.W(obj6);
            if (((u7h) objArr[i]).isCompleted()) {
                ha10Var.i = obj;
                ha10Var.h = i;
                ha10Var.m = 1;
                if (ge5Var.s(ha10Var) != vo6Var) {
                }
                return vo6Var;
            }
            ((ge5) objArr[i]).S(Unit.a);
        } else if (i5 == 1) {
            i = ha10Var.h;
            obj = ha10Var.i;
            hzg.W(obj6);
        } else {
            if (i5 != 2) {
                if (i5 != 3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                milVar = (mil) ha10Var.i;
                try {
                    hzg.W(obj6);
                    ge5Var.S(Unit.a);
                    Unit unit = Unit.a;
                    milVar.c(null);
                    return Unit.a;
                } catch (Throwable th) {
                    th = th;
                    milVar.c(null);
                    throw th;
                }
            }
            i = ha10Var.h;
            oilVar = ha10Var.j;
            obj2 = ha10Var.i;
            hzg.W(obj6);
            try {
                length = objArr2.length;
                i2 = 0;
                while (true) {
                    if (i2 < length) {
                        z = false;
                        break;
                    }
                    if (objArr2[i2] == obj5) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                objArr2[i] = obj2;
                length2 = objArr2.length;
                i3 = 0;
                while (true) {
                    if (i3 < length2) {
                        if (z) {
                            d15Var = d15.INITIAL;
                        } else if (i == 0) {
                            d15Var = d15.RECEIVER;
                        } else {
                            d15Var = d15.OTHER;
                        }
                        try {
                            b11Var = (b11) this.c;
                            obj3 = objArr2[0];
                            obj4 = objArr2[1];
                            ha10Var.i = oilVar;
                            ha10Var.j = null;
                            ha10Var.m = 3;
                            if (b11Var.invoke(obj3, obj4, d15Var, ha10Var) != vo6Var) {
                                milVar = oilVar;
                                ge5Var.S(Unit.a);
                                break;
                            }
                            return vo6Var;
                        } catch (Throwable th2) {
                            th = th2;
                            milVar = oilVar;
                            milVar.c(null);
                            throw th;
                        }
                    }
                    if (objArr2[i3] == obj5) {
                        milVar = oilVar;
                        break;
                    }
                    i3++;
                }
                Unit unit2 = Unit.a;
                milVar.c(null);
                return Unit.a;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        oil oilVar2 = (oil) this.e;
        ha10Var.i = obj;
        ha10Var.j = oilVar2;
        ha10Var.h = i;
        ha10Var.m = 2;
        if (oilVar2.a(ha10Var) != vo6Var) {
            obj2 = obj;
            oilVar = oilVar2;
            length = objArr2.length;
            i2 = 0;
            while (true) {
                if (i2 < length) {
                    z = false;
                    break;
                }
                if (objArr2[i2] == obj5) {
                    z = true;
                    break;
                }
                i2++;
            }
            objArr2[i] = obj2;
            length2 = objArr2.length;
            i3 = 0;
            while (true) {
                if (i3 < length2) {
                    if (z) {
                        d15Var = d15.INITIAL;
                    } else if (i == 0) {
                        d15Var = d15.RECEIVER;
                    } else {
                        d15Var = d15.OTHER;
                    }
                    b11Var = (b11) this.c;
                    obj3 = objArr2[0];
                    obj4 = objArr2[1];
                    ha10Var.i = oilVar;
                    ha10Var.j = null;
                    ha10Var.m = 3;
                    if (b11Var.invoke(obj3, obj4, d15Var, ha10Var) != vo6Var) {
                        milVar = oilVar;
                        ge5Var.S(Unit.a);
                        break;
                    }
                } else {
                    if (objArr2[i3] == obj5) {
                        milVar = oilVar;
                        break;
                    }
                    i3++;
                }
            }
            Unit unit3 = Unit.a;
            milVar.c(null);
            return Unit.a;
        }
        return vo6Var;
    }

    public ArrayList E(vie vieVar) {
        rie rieVarD = ((vs5) this.g).d(vieVar, 100000.0d);
        loe loeVar = (loe) this.d;
        vie vieVar2 = rieVarD.a;
        ofy ofyVar = loeVar.a;
        double d = vieVar2.c;
        if (d > 180.0d) {
            d = 180.0d;
        }
        double d2 = vieVar2.b;
        if (d2 > 90.0d) {
            d2 = 90.0d;
        }
        vie vieVar3 = rieVarD.d;
        double d3 = vieVar3.b;
        double d4 = d3 <= 90.0d ? d3 : 90.0d;
        double d5 = vieVar3.c;
        if (d5 > 180.0d) {
            d5 = 180.0d;
        }
        int i = 0;
        int i2 = 2;
        double d6 = 180.0d;
        List<List> listJ = d > d5 ? iz4.j(iz4.j(Double.valueOf(-180.0d), Double.valueOf(d4), Double.valueOf(d5), Double.valueOf(d2)), iz4.j(Double.valueOf(d), Double.valueOf(d4), Double.valueOf(180.0d), Double.valueOf(d2))) : a.c(iz4.j(Double.valueOf(d), Double.valueOf(d4), Double.valueOf(d5), Double.valueOf(d2)));
        ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
        for (List list : listJ) {
            double dDoubleValue = ((Number) list.get(i)).doubleValue();
            double dDoubleValue2 = ((Number) list.get(1)).doubleValue();
            double dDoubleValue3 = ((Number) list.get(i2)).doubleValue();
            double dDoubleValue4 = ((Number) list.get(3)).doubleValue();
            double dMax = Math.max(-180.0d, dDoubleValue);
            double dMax2 = Math.max(-85.051129d, dDoubleValue2);
            double dMin = Math.min(d6, dDoubleValue3);
            nhy nhyVarA = loe.a(dMax, Math.min(85.051129d, dDoubleValue4));
            nhy nhyVarA2 = loe.a(dMin - 1.0E-11d, dMax2 + 1.0E-11d);
            tfj.c(ofyVar.a(), "ARFinder-DEM--GetDemTileCoordinatesForBoundingBoxUseCase", "geoBounds: " + rieVarD + ", UL tile: " + nhyVarA + ", LR tile: " + nhyVarA2, null, 12);
            ArrayList arrayList2 = new ArrayList();
            int i3 = nhyVarA2.a + 1;
            for (int i4 = nhyVarA.a; i4 < i3; i4++) {
                int i5 = nhyVarA2.b + 1;
                for (int i6 = nhyVarA.b; i6 < i5; i6++) {
                    arrayList2.add(new nhy(i4, i6));
                }
            }
            arrayList.add(arrayList2);
            d6 = 180.0d;
            i = 0;
            i2 = 2;
        }
        ArrayList arrayListR = jz4.r(arrayList);
        tfj.c(ofyVar.a(), "ARFinder-DEM--GetDemTileCoordinatesForBoundingBoxUseCase", "tiles: " + arrayListR, null, 12);
        return arrayListR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (m(r7, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object F(long r7, defpackage.yk6 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.ed00
            if (r0 == 0) goto L13
            r0 = r9
            ed00 r0 = (defpackage.ed00) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            ed00 r0 = new ed00
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2d
            defpackage.hzg.W(r9)
            goto L64
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L34:
            long r7 = r0.h
            defpackage.hzg.W(r9)
            goto L59
        L3a:
            long r7 = r0.h
            defpackage.hzg.W(r9)
            goto L4e
        L40:
            defpackage.hzg.W(r9)
            r0.h = r7
            r0.k = r5
            java.lang.Object r9 = r6.n(r0)
            if (r9 != r1) goto L4e
            goto L63
        L4e:
            r0.h = r7
            r0.k = r4
            java.lang.Object r9 = r6.l(r7, r0)
            if (r9 != r1) goto L59
            goto L63
        L59:
            r0.h = r7
            r0.k = r3
            java.lang.Object r6 = r6.m(r7, r0)
            if (r6 != r1) goto L64
        L63:
            return r1
        L64:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2w.F(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    /* JADX WARN: Code duplicated, block: B:20:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:? A[LOOP:0: B:18:0x0079->B:29:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0053 -> B:18:0x0079). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:27:0x009a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object G(defpackage.lvw r10, java.util.Set r11, defpackage.yk6 r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.oi00
            if (r0 == 0) goto L13
            r0 = r12
            oi00 r0 = (defpackage.oi00) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            oi00 r0 = new oi00
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.m
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.o
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 != r4) goto L3a
            java.util.Iterator r9 = r0.l
            ki00 r10 = r0.k
            java.util.Iterator r11 = r0.j
            java.util.Set r2 = r0.i
            java.util.Set r2 = (java.util.Set) r2
            lvw r5 = r0.h
            defpackage.hzg.W(r12)
            r12 = r2
            r2 = r0
            r0 = r12
            r12 = r10
            r10 = r11
            r11 = r5
            goto L79
        L3a:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r3
        L40:
            defpackage.hzg.W(r12)
            java.lang.Object r9 = r9.g
            java.util.Set r9 = (java.util.Set) r9
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L4d:
            boolean r12 = r9.hasNext()
            if (r12 == 0) goto La0
            java.lang.Object r12 = r9.next()
            ki00 r12 = (defpackage.ki00) r12
            kvw r2 = r10.d
            java.lang.String r5 = r12.getName()
            java.lang.String r6 = "Writing Trail Component - "
            java.lang.String r5 = r6.concat(r5)
            r6 = 12
            java.lang.String r7 = "TrailRepositoryDataSourceLocal"
            defpackage.tfj.i(r2, r7, r5, r3, r6)
            r2 = r11
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            r8 = r10
            r10 = r9
            r9 = r2
            r2 = r0
            r0 = r11
            r11 = r8
        L79:
            boolean r5 = r9.hasNext()
            if (r5 == 0) goto L9b
            java.lang.Object r5 = r9.next()
            b80 r5 = (defpackage.b80) r5
            r2.h = r11
            r6 = r0
            java.util.Set r6 = (java.util.Set) r6
            r2.i = r6
            r2.j = r10
            r2.k = r12
            r2.l = r9
            r2.o = r4
            java.lang.Object r5 = r12.a(r5, r2)
            if (r5 != r1) goto L79
            return r1
        L9b:
            r9 = r10
            r10 = r11
            r11 = r0
            r0 = r2
            goto L4d
        La0:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2w.G(lvw, java.util.Set, yk6):java.lang.Object");
    }

    public lpi H() {
        SharedPreferences sharedPreferences;
        synchronized (this.c) {
            try {
                sharedPreferences = (SharedPreferences) this.e;
                if (sharedPreferences == null) {
                    sharedPreferences = ((Context) this.d).getSharedPreferences("google_ads_flags_meta", 0);
                    this.e = sharedPreferences;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        long j = sharedPreferences != null ? sharedPreferences.getLong("js_last_update", 0L) : 0L;
        g470.A.getClass();
        if (System.currentTimeMillis() - j < ((Long) cc40.d.e()).longValue()) {
            return f660.c;
        }
        return ha50.g(((ii40) this.f).b(J((Context) this.d, (VersionInfoParcel) this.g)), new dx30((Object) this, (byte) 1), qp40.g);
    }

    public void M(Object obj, af60 af60Var, boolean z) throws GeneralSecurityException {
        byte[] bArrB;
        if (((HashMap) this.d) == null) {
            k530.f("addEntry cannot be called after build");
            return;
        }
        if (af60Var.H() != 3) {
            vf30.h("only ENABLED key is allowed");
            return;
        }
        int iOrdinal = af60Var.C().ordinal();
        if (iOrdinal == 1) {
            bArrB = gb60.b(af60Var.z()).b();
        } else if (iOrdinal == 2) {
            bArrB = gb60.a(af60Var.z()).b();
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                vf30.h("unknown output prefix type");
                return;
            }
            bArrB = gb60.a(af60Var.z()).b();
        } else {
            bArrB = j62.l;
        }
        qg60 qg60VarA = qg60.a(bArrB);
        pb60 pb60Var = new pb60(obj, qg60VarA, af60Var.H(), af60Var.C(), af60Var.z(), af60Var.A().D());
        HashMap map = (HashMap) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(pb60Var);
        List list = (List) map.put(qg60VarA, Collections.unmodifiableList(arrayList2));
        if (list != null) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(list);
            arrayList3.add(pb60Var);
            map.put(qg60VarA, Collections.unmodifiableList(arrayList3));
        }
        arrayList.add(pb60Var);
        if (z) {
            if (((pb60) this.f) == null) {
                this.f = pb60Var;
            } else {
                k530.f("you cannot set two primary primitives");
            }
        }
    }

    public byte[] N() throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArrD = (byte[]) this.g;
        FileInputStream fileInputStream2 = null;
        if (bArrD == null) {
            try {
                fileInputStream = new FileInputStream((File) this.f);
                try {
                    xg60 xg60Var = bh60.c;
                    ArrayList arrayList = new ArrayList();
                    int iMin = 256;
                    while (true) {
                        byte[] bArr = new byte[iMin];
                        int i = 0;
                        while (i < iMin) {
                            int i2 = fileInputStream.read(bArr, i, iMin - i);
                            if (i2 == -1) {
                                break;
                            }
                            i += i2;
                        }
                        xg60 xg60VarA = i == 0 ? null : bh60.A(bArr, 0, i);
                        if (xg60VarA == null) {
                            break;
                        }
                        arrayList.add(xg60VarA);
                        iMin = Math.min(iMin + iMin, 8192);
                    }
                    bArrD = bh60.z(arrayList).d();
                    kf60.w(fileInputStream);
                } catch (IOException unused) {
                    kf60.w(fileInputStream);
                    bArrD = null;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    kf60.w(fileInputStream2);
                    throw th;
                }
            } catch (IOException unused2) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
            }
            this.g = bArrD;
        }
        if (bArrD == null) {
            return null;
        }
        return Arrays.copyOf(bArrD, bArrD.length);
    }

    @Override // defpackage.wnx
    public int a(long j) {
        long[] jArr = (long[]) this.d;
        int iB = va20.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // defpackage.ix30
    public int b() {
        return ((long[]) this.d).length;
    }

    @Override // defpackage.c660
    public void c(Object obj) {
        boolean zBooleanValue;
        hs50 hs50Var;
        hs50 hs50Var2;
        hs50 hs50Var3;
        hs50 hs50Var4;
        final byte b = 0;
        final byte b2 = 1;
        switch (this.b) {
            case 14:
                wo40 wo40Var = (wo40) this.e;
                ds50 ds50Var = (ds50) this.f;
                bg40 bg40Var = (bg40) obj;
                hs50 hs50VarK4 = r340.k4((lpi) this.c, (zzbxr) this.d);
                r340 r340Var = (r340) this.g;
                String str = r340Var.s;
                String str2 = r340Var.t;
                r340Var.D.set(true);
                if (!((Boolean) qb40.d.c.a(xa40.o7)).booleanValue()) {
                    if (wo40Var != null) {
                        try {
                            wo40Var.z("QueryInfo generation has been disabled.");
                        } catch (RemoteException e) {
                            zvz.T("QueryInfo generation has been disabled.".concat(e.toString()));
                        }
                        break;
                    }
                    if (!((Boolean) xb40.e.e()).booleanValue() || hs50VarK4 == null) {
                        return;
                    }
                    ds50Var.t("QueryInfo generation has been disabled.");
                    ds50Var.d(false);
                    hs50VarK4.a(ds50Var);
                    hs50VarK4.h();
                    return;
                }
                try {
                    if (bg40Var == null) {
                        if (wo40Var != null) {
                            wo40Var.M0(null, null, null);
                        }
                        ds50Var.d(true);
                        if (!((Boolean) xb40.e.e()).booleanValue() || hs50VarK4 == null) {
                            return;
                        }
                    } else {
                        try {
                            String str3 = bg40Var.a;
                            if (TextUtils.isEmpty((!TextUtils.isEmpty(bg40Var.c) ? new JSONObject(bg40Var.c) : new JSONObject(bg40Var.b)).optString("request_id", ""))) {
                                zvz.W("The request ID is empty in request JSON.");
                                if (wo40Var != null) {
                                    wo40Var.z("Internal error: request ID is empty in request JSON.");
                                }
                                ds50Var.t("Request ID empty");
                                ds50Var.d(false);
                                if (!((Boolean) xb40.e.e()).booleanValue() || hs50VarK4 == null) {
                                    return;
                                }
                            } else {
                                Bundle bundle = bg40Var.f;
                                if (r340Var.r && bundle != null && bundle.getInt(str2, -1) == -1) {
                                    bundle.putInt(str2, r340Var.u.get());
                                }
                                if (r340Var.q && bundle != null && TextUtils.isEmpty(bundle.getString(str))) {
                                    if (TextUtils.isEmpty(r340Var.w)) {
                                        r340Var.w = g470.A.c.x(r340Var.d, r340Var.v.b);
                                    }
                                    bundle.putString(str, r340Var.w);
                                }
                                if (wo40Var != null) {
                                    if (TextUtils.isEmpty(bg40Var.c)) {
                                        wo40Var.M0(str3, bg40Var.b, bundle);
                                    } else {
                                        wo40Var.M0(str3, bg40Var.c, bundle);
                                    }
                                }
                                ds50Var.d(true);
                                if (!((Boolean) xb40.e.e()).booleanValue() || hs50VarK4 == null) {
                                    return;
                                }
                            }
                        } catch (JSONException e2) {
                            zvz.W("Failed to create JSON object from the request string.");
                            if (wo40Var != null) {
                                wo40Var.z("Internal error for request JSON: " + e2.toString());
                            }
                            ds50Var.g(e2);
                            ds50Var.d(false);
                            g470.A.g.h("SignalGeneratorImpl.generateSignals.onSuccess", e2);
                            if (!((Boolean) xb40.e.e()).booleanValue() || hs50VarK4 == null) {
                                return;
                            }
                        }
                    }
                } catch (RemoteException e3) {
                    ds50Var.g(e3);
                    ds50Var.d(false);
                    zvz.U("", e3);
                    g470.A.g.h("SignalGeneratorImpl.generateSignals.onSuccess", e3);
                    if (!zBooleanValue || hs50VarK4 == null) {
                        return;
                    }
                } finally {
                    if (((Boolean) xb40.e.e()).booleanValue() && hs50VarK4 != null) {
                        hs50VarK4.a(ds50Var);
                        hs50VarK4.h();
                    }
                }
                return;
            case 19:
                cz40 cz40Var = (cz40) obj;
                synchronized (((ftg) this.g)) {
                    try {
                        ((m250) cz40Var.g.b.c).c = (mj50) ((xd50) ((ftg) this.g).f).d;
                        ((vo30) this.c).k(cz40Var);
                        ((av40) ((ftg) this.g).d).a().execute(new hz40(this, b2));
                        if (!((Boolean) xb40.c.e()).booleanValue() || (hs50Var = (hs50) this.d) == null) {
                            is50 is50Var = (is50) ((ftg) this.g).g;
                            ds50 ds50Var2 = (ds50) this.e;
                            ds50Var2.b(cz40Var.a.b);
                            ds50Var2.G(cz40Var.f.b);
                            ds50Var2.d(true);
                            is50Var.b(ds50Var2.o());
                        } else {
                            hs50Var.g(cz40Var.a.b);
                            hs50Var.e(cz40Var.f.b);
                            ds50 ds50Var3 = (ds50) this.e;
                            ds50Var3.d(true);
                            hs50Var.a(ds50Var3);
                            hs50Var.h();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 20:
                cz40 cz40Var2 = (cz40) obj;
                synchronized (((tn50) this.g)) {
                    try {
                        ((tn50) this.g).j = null;
                        if (((Boolean) qb40.d.c.a(xa40.P7)).booleanValue()) {
                            ((m250) cz40Var2.g.b.c).e = ((tn50) this.g).d;
                        }
                        ((uj50) this.c).k(cz40Var2);
                        if (!((Boolean) xb40.c.e()).booleanValue() || (hs50Var2 = (hs50) this.d) == null) {
                            is50 is50Var2 = ((tn50) this.g).h;
                            ds50 ds50Var4 = (ds50) this.e;
                            ds50Var4.b(cz40Var2.a.b);
                            ds50Var4.G(cz40Var2.f.b);
                            ds50Var4.d(true);
                            is50Var2.b(ds50Var4.o());
                        } else {
                            hs50Var2.g(cz40Var2.a.b);
                            hs50Var2.e(cz40Var2.f.b);
                            ds50 ds50Var5 = (ds50) this.e;
                            ds50Var5.d(true);
                            hs50Var2.a(ds50Var5);
                            hs50Var2.h();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 21:
                w450 w450Var = (w450) obj;
                synchronized (((qo50) this.g)) {
                    try {
                        ((qo50) this.g).i = null;
                        qa40 qa40Var = xa40.Q7;
                        qb40 qb40Var = qb40.d;
                        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                            qvy qvyVar = w450Var.g.b;
                            qo50 qo50Var = (qo50) this.g;
                            mj50 mj50Var = qo50Var.d;
                            m250 m250Var = (m250) qvyVar.c;
                            m250Var.c = mj50Var;
                            m250Var.f = qo50Var.e;
                        }
                        ((uj50) this.c).k(w450Var);
                        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                            ((qo50) this.g).b.execute(new Runnable(this) { // from class: po50
                                public final /* synthetic */ f2w c;

                                {
                                    this.c = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b;
                                    f2w f2wVar = this.c;
                                    switch (b3) {
                                        case 0:
                                            ((qo50) f2wVar.g).d.D0();
                                            break;
                                        default:
                                            ((qo50) f2wVar.g).e.D0();
                                            break;
                                    }
                                }
                            });
                            ((qo50) this.g).b.execute(new Runnable(this) { // from class: po50
                                public final /* synthetic */ f2w c;

                                {
                                    this.c = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    f2w f2wVar = this.c;
                                    switch (b3) {
                                        case 0:
                                            ((qo50) f2wVar.g).d.D0();
                                            break;
                                        default:
                                            ((qo50) f2wVar.g).e.D0();
                                            break;
                                    }
                                }
                            });
                        }
                        if (!((Boolean) xb40.c.e()).booleanValue() || (hs50Var3 = (hs50) this.d) == null) {
                            is50 is50Var3 = ((qo50) this.g).g;
                            ds50 ds50Var6 = (ds50) this.e;
                            ds50Var6.b(w450Var.a.b);
                            ds50Var6.G(w450Var.f.b);
                            ds50Var6.d(true);
                            is50Var3.b(ds50Var6.o());
                        } else {
                            hs50Var3.g(w450Var.a.b);
                            hs50Var3.e(w450Var.f.b);
                            ds50 ds50Var7 = (ds50) this.e;
                            ds50Var7.d(true);
                            hs50Var3.a(ds50Var7);
                            hs50Var3.h();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
            default:
                b950 b950Var = (b950) obj;
                synchronized (((ap50) this.g)) {
                    try {
                        ((m250) b950Var.g.b.c).f = ((ap50) this.g).d;
                        ((uj50) this.c).k(b950Var);
                        ap50 ap50Var = (ap50) this.g;
                        Executor executor = ap50Var.b;
                        vo50 vo50Var = ap50Var.d;
                        Objects.requireNonNull(vo50Var);
                        executor.execute(new kd50((Object) vo50Var, (byte) 10));
                        ((ap50) this.g).d.g();
                        if (!((Boolean) xb40.c.e()).booleanValue() || (hs50Var4 = (hs50) this.d) == null) {
                            is50 is50Var4 = ((ap50) this.g).g;
                            ds50 ds50Var8 = (ds50) this.e;
                            ds50Var8.b(b950Var.a.b);
                            ds50Var8.G(b950Var.f.b);
                            ds50Var8.d(true);
                            is50Var4.b(ds50Var8.o());
                        } else {
                            hs50Var4.g(b950Var.a.b);
                            hs50Var4.e(b950Var.f.b);
                            ds50 ds50Var9 = (ds50) this.e;
                            ds50Var9.d(true);
                            hs50Var4.a(ds50Var9);
                            hs50Var4.h();
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return;
        }
    }

    @Override // defpackage.wnx
    public List d(long j) {
        c010 c010Var = (c010) this.c;
        Map map = (Map) this.e;
        HashMap map2 = (HashMap) this.f;
        HashMap map3 = (HashMap) this.g;
        ArrayList<Pair> arrayList = new ArrayList();
        c010Var.g(j, c010Var.h, arrayList);
        TreeMap treeMap = new TreeMap();
        c010Var.i(j, false, c010Var.h, treeMap);
        c010Var.h(j, map, map2, c010Var.h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                e010 e010Var = (e010) map2.get(pair.first);
                e010Var.getClass();
                arrayList2.add(new yz6(null, null, null, bitmapDecodeByteArray, e010Var.c, 0, e010Var.e, e010Var.b, 0, Level.ALL_INT, -3.4028235E38f, e010Var.f, e010Var.g, false, -16777216, e010Var.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            e010 e010Var2 = (e010) map2.get(entry.getKey());
            e010Var2.getClass();
            wz6 wz6Var = (wz6) entry.getValue();
            CharSequence charSequence = wz6Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (sv8 sv8Var : (sv8[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), sv8.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(sv8Var), spannableStringBuilder.getSpanEnd(sv8Var), (CharSequence) "");
            }
            for (int i = 0; i < spannableStringBuilder.length(); i++) {
                if (spannableStringBuilder.charAt(i) == ' ') {
                    int i2 = i + 1;
                    int i3 = i2;
                    while (i3 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i3) == ' ') {
                        i3++;
                    }
                    int i4 = i3 - i2;
                    if (i4 > 0) {
                        spannableStringBuilder.delete(i, i4 + i);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i5 = 0; i5 < spannableStringBuilder.length() - 1; i5++) {
                if (spannableStringBuilder.charAt(i5) == '\n') {
                    int i6 = i5 + 1;
                    if (spannableStringBuilder.charAt(i6) == ' ') {
                        spannableStringBuilder.delete(i6, i5 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
                if (spannableStringBuilder.charAt(i7) == ' ') {
                    int i8 = i7 + 1;
                    if (spannableStringBuilder.charAt(i8) == '\n') {
                        spannableStringBuilder.delete(i7, i8);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f = e010Var2.c;
            int i9 = e010Var2.d;
            wz6Var.e = f;
            wz6Var.f = i9;
            wz6Var.g = e010Var2.e;
            wz6Var.h = e010Var2.b;
            wz6Var.l = e010Var2.f;
            float f2 = e010Var2.i;
            int i10 = e010Var2.h;
            wz6Var.k = f2;
            wz6Var.j = i10;
            wz6Var.p = e010Var2.j;
            arrayList2.add(wz6Var.a());
        }
        return arrayList2;
    }

    @Override // defpackage.ix30
    public ArrayList e(long j) {
        Map map = (Map) this.e;
        HashMap map2 = (HashMap) this.f;
        HashMap map3 = (HashMap) this.g;
        dy30 dy30Var = (dy30) this.c;
        ArrayList arrayList = new ArrayList();
        dy30Var.h(j, dy30Var.h, arrayList);
        TreeMap treeMap = new TreeMap();
        dy30Var.j(j, false, dy30Var.h, treeMap);
        dy30Var.i(j, map, map2, dy30Var.h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Pair pair = (Pair) arrayList.get(i);
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                fy30 fy30Var = (fy30) map2.get(pair.first);
                fy30Var.getClass();
                arrayList2.add(new yx40(null, null, null, bitmapDecodeByteArray, fy30Var.c, 0, fy30Var.e, fy30Var.b, 0, Level.ALL_INT, -3.4028235E38f, fy30Var.f, fy30Var.g, fy30Var.j, 0.0f));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            fy30 fy30Var2 = (fy30) map2.get(entry.getKey());
            fy30Var2.getClass();
            vw40 vw40Var = (vw40) entry.getValue();
            CharSequence charSequence = vw40Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (by30 by30Var : (by30[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), by30.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(by30Var), spannableStringBuilder.getSpanEnd(by30Var), (CharSequence) "");
            }
            int i2 = 0;
            while (i2 < spannableStringBuilder.length()) {
                int i3 = i2 + 1;
                if (spannableStringBuilder.charAt(i2) == ' ') {
                    int i4 = i3;
                    while (i4 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i4) == ' ') {
                        i4++;
                    }
                    int i5 = i4 - i3;
                    if (i5 > 0) {
                        spannableStringBuilder.delete(i2, i5 + i2);
                    }
                }
                i2 = i3;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            int i6 = 0;
            while (i6 < spannableStringBuilder.length() - 1) {
                int i7 = i6 + 1;
                if (spannableStringBuilder.charAt(i6) == '\n' && spannableStringBuilder.charAt(i7) == ' ') {
                    spannableStringBuilder.delete(i7, i6 + 2);
                }
                i6 = i7;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            int i8 = 0;
            while (i8 < spannableStringBuilder.length() - 1) {
                int i9 = i8 + 1;
                if (spannableStringBuilder.charAt(i8) == ' ' && spannableStringBuilder.charAt(i9) == '\n') {
                    spannableStringBuilder.delete(i8, i9);
                }
                i8 = i9;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f = fy30Var2.c;
            int i10 = fy30Var2.d;
            vw40Var.e = f;
            vw40Var.f = i10;
            vw40Var.g = fy30Var2.e;
            vw40Var.h = fy30Var2.b;
            vw40Var.l = fy30Var2.f;
            float f2 = fy30Var2.i;
            int i11 = fy30Var2.h;
            vw40Var.k = f2;
            vw40Var.j = i11;
            vw40Var.n = fy30Var2.j;
            arrayList2.add(vw40Var.a());
        }
        return arrayList2;
    }

    @Override // defpackage.n560
    public void f(View view) {
        zi50 zi50Var = (zi50) this.f;
        w030 w030Var = (w030) ((si50) this.g).e;
        zp50 zp50Var = (zp50) this.d;
        fp50 fp50Var = (fp50) this.e;
        c950 c950Var = new c950(new ypu((byte) 26), null, (byte) 1);
        hv40 hv40VarA = ((iv40) w030Var.c).a(new tnt(zp50Var, fp50Var, (String) null), c950Var);
        sk40 sk40Var = new sk40(hv40VarA);
        synchronized (zi50Var) {
            zi50Var.b = sk40Var;
        }
        ((sp40) this.c).a(hv40VarA.h());
    }

    @Override // defpackage.i33
    public void g0(int i) {
        try {
            ((LinkedBlockingQueue) this.f).put(I());
        } catch (InterruptedException unused) {
        }
    }

    @Override // defpackage.taz
    public paz h(String str, String str2, String str3) {
        fj1 fj1Var = (fj1) this.g;
        str.getClass();
        if (str.length() == 0) {
            Log.d("OpenTelemetry", "Tracer requested without instrumentation scope name");
        }
        fj1Var.getClass();
        return (paz) fj1Var.b(fj1.a(str, str2, str3));
    }

    @Override // defpackage.i33
    public void h0(Bundle bundle) {
        iw50 iw50Var;
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) this.f;
        HandlerThread handlerThread = (HandlerThread) this.g;
        try {
            iw50Var = (iw50) ((bw50) this.c).getService();
        } catch (DeadObjectException | IllegalStateException unused) {
            iw50Var = null;
        }
        if (iw50Var != null) {
            try {
                try {
                    zzfmw zzfmwVar = new zzfmw(1, (String) this.d, (String) this.e);
                    Parcel parcelL0 = iw50Var.l0();
                    m540.c(parcelL0, zzfmwVar);
                    Parcel parcelI1 = iw50Var.i1(1, parcelL0);
                    zzfmy zzfmyVar = (zzfmy) m540.a(parcelI1, zzfmy.CREATOR);
                    parcelI1.recycle();
                    if (zzfmyVar.c == null) {
                        try {
                            byte[] bArr = zzfmyVar.d;
                            jh60 jh60Var = jh60.b;
                            si60 si60Var = si60.c;
                            zzfmyVar.c = m240.p0(bArr, jh60.c);
                            zzfmyVar.d = null;
                        } catch (zzgwz | NullPointerException e) {
                            throw new IllegalStateException(e);
                        }
                    }
                    zzfmyVar.Z();
                    linkedBlockingQueue.put(zzfmyVar.c);
                } catch (Throwable unused2) {
                    linkedBlockingQueue.put(I());
                }
            } catch (InterruptedException unused3) {
            } finally {
                i();
                handlerThread.quit();
            }
        }
    }

    @Override // defpackage.n560
    public void i() {
        switch (this.b) {
            case 18:
                break;
            default:
                bw50 bw50Var = (bw50) this.c;
                if (bw50Var != null) {
                    if (bw50Var.isConnected() || bw50Var.isConnecting()) {
                        bw50Var.disconnect();
                    }
                }
                break;
        }
    }

    @Override // defpackage.wnx
    public long j(int i) {
        return ((long[]) this.d)[i];
    }

    @Override // defpackage.wnx
    public int k() {
        return ((long[]) this.d).length;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a5, code lost:
    
        if (defpackage.p9q.L(r8, r2, r11, new defpackage.xb8((byte) 17), r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object l(long r9, defpackage.yk6 r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.yc00
            if (r0 == 0) goto L13
            r0 = r11
            yc00 r0 = (defpackage.yc00) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            yc00 r0 = new yc00
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r11)
            goto La8
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            r8 = 0
            return r8
        L32:
            long r9 = r0.h
            defpackage.hzg.W(r11)
            goto L4f
        L38:
            defpackage.hzg.W(r11)
            r0.h = r9
            r0.k = r4
            vu9 r11 = defpackage.wu9.c
            r11 = 7
            cv9 r2 = defpackage.cv9.DAYS
            long r4 = defpackage.bb20.G0(r11, r2)
            java.io.Serializable r11 = r8.r(r4, r0)
            if (r11 != r1) goto L4f
            goto La7
        L4f:
            java.util.Map r11 = (java.util.Map) r11
            java.util.LinkedHashMap r11 = defpackage.sjk.n(r11)
            java.lang.Object r2 = r8.c
            g4y r2 = (defpackage.g4y) r2
            duy r2 = (defpackage.duy) r2
            long r4 = r2.a()
            v30 r2 = new v30
            r2.<init>(r9)
            long r4 = defpackage.wu9.f(r4)
            ovy r6 = new ovy
            r6.<init>(r4)
            r11.put(r2, r6)
            java.lang.Object r2 = r8.g
            kvf r2 = (defpackage.kvf) r2
            java.util.LinkedHashMap r11 = r2.x(r11)
            java.lang.Object r8 = r8.d
            k98 r8 = (defpackage.k98) r8
            d0r r2 = new d0r
            java.lang.String r4 = "recent_trails_viewed_map_key"
            r2.<init>(r4)
            t8h r4 = defpackage.u8h.d
            r4.getClass()
            ydi r5 = new ydi
            u30 r6 = defpackage.v30.Companion
            egh r6 = r6.serializer()
            kvy r7 = defpackage.ovy.Companion
            egh r7 = r7.serializer()
            r5.<init>(r6, r7)
            java.lang.String r11 = r4.c(r5, r11)
            r0.h = r9
            r0.k = r3
            java.lang.Object r8 = defpackage.p9q.M(r8, r2, r11, r0)
            if (r8 != r1) goto La8
        La7:
            return r1
        La8:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2w.l(long, yk6):java.lang.Object");
    }

    @Override // defpackage.j33
    public void l0(ConnectionResult connectionResult) {
        try {
            ((LinkedBlockingQueue) this.f).put(I());
        } catch (InterruptedException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0173, code lost:
    
        if (defpackage.p9q.L(r4, r5, r1, r10, r2) == r3) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m(long r19, defpackage.yk6 r21) {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2w.m(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        if (r7.a(r1) == r2) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object n(defpackage.yk6 r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.d
            k98 r0 = (defpackage.k98) r0
            boolean r1 = r7 instanceof defpackage.ad00
            if (r1 == 0) goto L17
            r1 = r7
            ad00 r1 = (defpackage.ad00) r1
            int r2 = r1.j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.j = r2
            goto L1c
        L17:
            ad00 r1 = new ad00
            r1.<init>(r6, r7)
        L1c:
            java.lang.Object r7 = r1.h
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            int r3 = r1.j
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L39
            if (r3 == r5) goto L35
            if (r3 != r4) goto L2e
            defpackage.hzg.W(r7)
            goto L68
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L35:
            defpackage.hzg.W(r7)
            goto L4e
        L39:
            defpackage.hzg.W(r7)
            d0r r7 = new d0r
            java.lang.String r3 = "behavior_tracking_legacy_migrations_key"
            r7.<init>(r3)
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r1.j = r5
            java.lang.Object r7 = defpackage.p9q.K(r0, r7, r3, r1)
            if (r7 != r2) goto L4e
            goto L67
        L4e:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L6b
            xc00 r7 = new xc00
            java.lang.Object r6 = r6.f
            k98 r6 = (defpackage.k98) r6
            r7.<init>(r0, r6)
            r1.j = r4
            java.lang.Object r6 = r7.a(r1)
            if (r6 != r2) goto L68
        L67:
            return r2
        L68:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L6b:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2w.n(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0094  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0072, code lost:
    
        if (r10 == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object o(defpackage.yk6 r10) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r10 instanceof defpackage.hqx
            if (r0 == 0) goto L13
            r0 = r10
            hqx r0 = (defpackage.hqx) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            hqx r0 = new hqx
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2e
            defpackage.hzg.W(r10)     // Catch: java.lang.Throwable -> L2b
            goto L75
        L2b:
            r0 = move-exception
            r10 = r0
            goto L7a
        L2e:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r5
        L34:
            f2w r2 = r0.h
            defpackage.hzg.W(r10)     // Catch: java.lang.Throwable -> L2b
            goto L4f
        L3a:
            defpackage.hzg.W(r10)
            ect r10 = defpackage.gct.c     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r10 = r9.c     // Catch: java.lang.Throwable -> L2b
            ov9 r10 = (defpackage.ov9) r10     // Catch: java.lang.Throwable -> L2b
            r0.h = r9     // Catch: java.lang.Throwable -> L2b
            r0.k = r4     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r10 = r10.D(r0)     // Catch: java.lang.Throwable -> L2b
            if (r10 != r1) goto L4e
            goto L74
        L4e:
            r2 = r9
        L4f:
            l0x r4 = defpackage.l0x.a     // Catch: java.lang.Throwable -> L2b
            boolean r10 = kotlin.jvm.internal.Intrinsics.f(r10, r4)     // Catch: java.lang.Throwable -> L2b
            if (r10 == 0) goto L75
            java.lang.Object r10 = r2.c     // Catch: java.lang.Throwable -> L2b
            ov9 r10 = (defpackage.ov9) r10     // Catch: java.lang.Throwable -> L2b
            r0.h = r5     // Catch: java.lang.Throwable -> L2b
            r0.k = r3     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r2 = r10.e     // Catch: java.lang.Throwable -> L2b
            io6 r2 = (defpackage.io6) r2     // Catch: java.lang.Throwable -> L2b
            bio r3 = new bio     // Catch: java.lang.Throwable -> L2b
            r4 = 4
            r3.<init>(r10, r5, r4)     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r10 = defpackage.ln1.K0(r2, r3, r0)     // Catch: java.lang.Throwable -> L2b
            if (r10 != r1) goto L70
            goto L72
        L70:
            kotlin.Unit r10 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L2b
        L72:
            if (r10 != r1) goto L75
        L74:
            return r1
        L75:
            kotlin.Unit r10 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L2b
            ect r0 = defpackage.gct.c     // Catch: java.lang.Throwable -> L2b
            goto L82
        L7a:
            ect r0 = defpackage.gct.c
            fct r0 = new fct
            r0.<init>(r10)
            r10 = r0
        L82:
            java.lang.Throwable r0 = defpackage.gct.b(r10)
            if (r0 == 0) goto L8e
            boolean r1 = r0 instanceof java.util.concurrent.CancellationException
            if (r1 != 0) goto L8d
            goto L8e
        L8d:
            throw r0
        L8e:
            java.lang.Throwable r5 = defpackage.gct.b(r10)
            if (r5 == 0) goto La7
            java.lang.Object r9 = r9.d
            ofy r9 = (defpackage.ofy) r9
            tfj r2 = r9.a()
            r7 = 0
            r8 = 24
            java.lang.String r3 = "SummaryStampBookDelegate"
            java.lang.String r4 = "Failed to fetch the stamp book"
            r6 = 0
            defpackage.tfj.k(r2, r3, r4, r5, r6, r7, r8)
        La7:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2w.o(yk6):java.lang.Object");
    }

    public void p(mr4 mr4Var) {
        ln1.f0(mr4Var, null, null, new zz0((Object) this, (Continuation) null, (byte) 24), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object q(lvw lvwVar, yh00 yh00Var, yk6 yk6Var) throws Throwable {
        li00 li00Var;
        lvw lvwVar2;
        String str;
        String str2;
        Object objT;
        lvw lvwVar3 = lvwVar;
        if (yk6Var instanceof li00) {
            li00Var = (li00) yk6Var;
            int i = li00Var.m;
            if ((i & Level.ALL_INT) != 0) {
                li00Var.m = i - Level.ALL_INT;
            } else {
                li00Var = new li00(this, yk6Var);
            }
        } else {
            li00Var = new li00(this, yk6Var);
        }
        Object obj = li00Var.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = li00Var.m;
        t60 t60Var = null;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lvw lvwVar4 = li00Var.j;
            str2 = li00Var.i;
            lvw lvwVar5 = li00Var.h;
            try {
                hzg.W(obj);
                objT = obj;
                lvwVar2 = lvwVar4;
                lvwVar3 = lvwVar5;
                try {
                    t60Var = (t60) objT;
                    str = str2;
                    phd.l(str, str, lvwVar3.a.o(), lvwVar3.b, lvwVar2.c);
                    return t60Var;
                } catch (Throwable th) {
                    th = th;
                    phd.l(str2, str2, lvwVar3.a.o(), lvwVar3.b, lvwVar2.c);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                lvwVar2 = lvwVar4;
                lvwVar3 = lvwVar5;
                phd.l(str2, str2, lvwVar3.a.o(), lvwVar3.b, lvwVar2.c);
                throw th;
            }
        }
        hzg.W(obj);
        ofy ofyVar = lvwVar3.a;
        eaz eazVar = lvwVar3.b;
        str = "getCoreTrail-id";
        ruw ruwVar = new ruw("getCoreTrail-id", lvwVar3.c);
        lvwVar2 = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("getCoreTrail-id", lvwVar3.a.o(), eazVar, ruwVar);
        try {
            dc8 dc8Var = (dc8) this.d;
            long j = yh00Var.d;
            List listL = dc8Var.L(j);
            if (listL.size() > 1) {
                tfj.h(lvwVar2.d, "TrailRepositoryDataSourceLocal", "Received more than one result for Trail with id: " + j, null, null, null, 28);
            }
            i8h i8hVar = (i8h) CollectionsKt.firstOrNull(listL);
            if (i8hVar != null) {
                t60 t60VarU = zfj.U(i8hVar, lvwVar3);
                Set set = (Set) this.f;
                li00Var.h = lvwVar3;
                li00Var.i = "getCoreTrail-id";
                li00Var.j = lvwVar2;
                li00Var.m = 1;
                objT = aij.T(t60VarU, set, j, li00Var);
                if (objT == vo6Var) {
                    return vo6Var;
                }
                str2 = "getCoreTrail-id";
                t60Var = (t60) objT;
                str = str2;
            }
            phd.l(str, str, lvwVar3.a.o(), lvwVar3.b, lvwVar2.c);
            return t60Var;
        } catch (Throwable th3) {
            th = th3;
            str2 = "getCoreTrail-id";
            phd.l(str2, str2, lvwVar3.a.o(), lvwVar3.b, lvwVar2.c);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Serializable r(long j, yk6 yk6Var) {
        bd00 bd00Var;
        Exception exc;
        Object obj;
        d0r d0rVar;
        if (yk6Var instanceof bd00) {
            bd00Var = (bd00) yk6Var;
            int i = bd00Var.m;
            if ((i & Level.ALL_INT) != 0) {
                bd00Var.m = i - Level.ALL_INT;
            } else {
                bd00Var = new bd00(this, yk6Var);
            }
        } else {
            bd00Var = new bd00(this, yk6Var);
        }
        Object objM = bd00Var.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bd00Var.m;
        Object objB = null;
        if (i2 == 0) {
            hzg.W(objM);
            k98 k98Var = (k98) this.d;
            d0r d0rVar2 = new d0r("recent_trails_viewed_map_key");
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            try {
                ycd data = k98Var.getData();
                bd00Var.i = d0rVar2;
                bd00Var.j = aaaVar;
                bd00Var.h = j;
                bd00Var.m = 1;
                objM = cn3.M(data, bd00Var);
                if (objM == vo6Var) {
                    return vo6Var;
                }
                d0rVar = d0rVar2;
                obj = aaaVar;
            } catch (Exception e) {
                exc = e;
                obj = aaaVar;
                tfj.k(((ofy) this.e).a(), "TrailPageTrackingRepository", "Error reading recent trails viewed map from Datastore", exc, null, null, 24);
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = bd00Var.h;
            obj = bd00Var.j;
            d0rVar = bd00Var.i;
            try {
                hzg.W(objM);
            } catch (Exception e2) {
                exc = e2;
                tfj.k(((ofy) this.e).a(), "TrailPageTrackingRepository", "Error reading recent trails viewed map from Datastore", exc, null, null, 24);
            }
        }
        String str = (String) ((ghl) objM).c(d0rVar);
        if (str != null) {
            t8h t8hVar = u8h.d;
            t8hVar.getClass();
            objB = t8hVar.b(new ydi(v30.Companion.serializer(), ovy.Companion.serializer()), str);
        }
        if (objB != null) {
            obj = objB;
        }
        return ((kvf) this.g).o((Map) obj, j);
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        hs50 hs50Var;
        hs50 hs50Var2;
        hs50 hs50Var3;
        hs50 hs50Var4;
        byte b = 7;
        switch (this.b) {
            case 14:
                wo40 wo40Var = (wo40) this.e;
                String message = th.getMessage();
                if (((Boolean) qb40.d.c.a(xa40.t7)).booleanValue()) {
                    g470.A.g.g("SignalGeneratorImpl.generateSignals", th);
                } else {
                    g470.A.g.h("SignalGeneratorImpl.generateSignals", th);
                }
                hs50 hs50VarK4 = r340.k4((lpi) this.c, (zzbxr) this.d);
                if (((Boolean) xb40.e.e()).booleanValue() && hs50VarK4 != null) {
                    ds50 ds50Var = (ds50) this.f;
                    ds50Var.g(th);
                    ds50Var.d(false);
                    hs50VarK4.a(ds50Var);
                    hs50VarK4.h();
                }
                if (wo40Var == null) {
                    return;
                }
                try {
                    if (!"Unknown format is no longer supported.".equals(message)) {
                        message = "Internal error. " + message;
                    }
                    wo40Var.z(message);
                    return;
                } catch (RemoteException e) {
                    zvz.U("", e);
                    return;
                }
            case 19:
                ds50 ds50Var2 = (ds50) this.e;
                ftg ftgVar = (ftg) this.g;
                vu40 vu40Var = (vu40) this.f;
                if (((Boolean) qb40.d.c.a(xa40.v5)).booleanValue()) {
                    zvz.O("Native ad failed to load", th);
                }
                zze zzeVarC = qq50.c(th, ((nz40) vu40Var.B.g()).l);
                ((z050) vu40Var.x.g()).b1(zzeVarC);
                ((av40) ftgVar.d).a().execute(new z250(this, zzeVarC, b));
                nq50.d(zzeVarC.b, "NativeAdLoader.onFailure", th);
                ((vo30) this.c).mo425b();
                if (!((Boolean) xb40.c.e()).booleanValue() || (hs50Var = (hs50) this.d) == null) {
                    is50 is50Var = (is50) ftgVar.g;
                    ds50Var2.s(zzeVarC);
                    ds50Var2.g(th);
                    ds50Var2.d(false);
                    is50Var.b(ds50Var2.o());
                    return;
                }
                hs50Var.c(zzeVarC);
                ds50Var2.g(th);
                ds50Var2.d(false);
                hs50Var.a(ds50Var2);
                hs50Var.h();
                return;
            case 20:
                qa40 qa40Var = xa40.v5;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    zvz.O("App open ad failed to load", th);
                }
                dv40 dv40Var = (dv40) ((tn50) this.g).e.k();
                zze zzeVarC2 = dv40Var == null ? qq50.c(th, null) : qq50.c(th, dv40Var.g().l);
                synchronized (((tn50) this.g)) {
                    try {
                        tn50 tn50Var = (tn50) this.g;
                        tn50Var.j = null;
                        if (dv40Var != null) {
                            ((z050) dv40Var.y.g()).b1(zzeVarC2);
                            if (((Boolean) qb40Var.c.a(xa40.P7)).booleanValue()) {
                                ((tn50) this.g).b.execute(new l650(this, zzeVarC2, (byte) 6));
                            }
                        } else {
                            tn50Var.d.b1(zzeVarC2);
                            ((tn50) this.g).b((rn50) this.f).a().g().f.h();
                        }
                        nq50.d(zzeVarC2.b, "AppOpenAdLoader.onFailure", th);
                        ((uj50) this.c).mo424b();
                        if (!((Boolean) xb40.c.e()).booleanValue() || (hs50Var2 = (hs50) this.d) == null) {
                            is50 is50Var2 = ((tn50) this.g).h;
                            ds50 ds50Var3 = (ds50) this.e;
                            ds50Var3.s(zzeVarC2);
                            ds50Var3.g(th);
                            ds50Var3.d(false);
                            is50Var2.b(ds50Var3.o());
                        } else {
                            hs50Var2.c(zzeVarC2);
                            ds50 ds50Var4 = (ds50) this.e;
                            ds50Var4.g(th);
                            ds50Var4.d(false);
                            hs50Var2.a(ds50Var4);
                            hs50Var2.h();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 21:
                qa40 qa40Var2 = xa40.v5;
                qb40 qb40Var2 = qb40.d;
                if (((Boolean) qb40Var2.c.a(qa40Var2)).booleanValue()) {
                    zvz.O("Interstitial ad failed to load", th);
                }
                zze zzeVarC3 = qq50.c(th, ((nz40) ((iv40) this.f).F.g()).l);
                synchronized (((qo50) this.g)) {
                    try {
                        ((qo50) this.g).i = null;
                        ((z050) ((iv40) this.f).B.g()).b1(zzeVarC3);
                        if (((Boolean) qb40Var2.c.a(xa40.Q7)).booleanValue()) {
                            ((qo50) this.g).b.execute(new z250(this, zzeVarC3, (byte) 8));
                            ((qo50) this.g).b.execute(new l650(this, zzeVarC3, b));
                        }
                        nq50.d(zzeVarC3.b, "InterstitialAdLoader.onFailure", th);
                        ((uj50) this.c).mo424b();
                        if (!((Boolean) xb40.c.e()).booleanValue() || (hs50Var3 = (hs50) this.d) == null) {
                            is50 is50Var3 = ((qo50) this.g).g;
                            ds50 ds50Var5 = (ds50) this.e;
                            ds50Var5.s(zzeVarC3);
                            ds50Var5.g(th);
                            ds50Var5.d(false);
                            is50Var3.b(ds50Var5.o());
                        } else {
                            hs50Var3.c(zzeVarC3);
                            ds50 ds50Var6 = (ds50) this.e;
                            ds50Var6.g(th);
                            ds50Var6.d(false);
                            hs50Var3.a(ds50Var6);
                            hs50Var3.h();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
            default:
                if (((Boolean) qb40.d.c.a(xa40.v5)).booleanValue()) {
                    zvz.O("Rewarded ad failed to load", th);
                }
                mv40 mv40Var = (mv40) ((ap50) this.g).e.k();
                zze zzeVarC4 = mv40Var == null ? qq50.c(th, null) : qq50.c(th, mv40Var.g().l);
                synchronized (((ap50) this.g)) {
                    try {
                        if (mv40Var != null) {
                            ((z050) mv40Var.z.g()).b1(zzeVarC4);
                            ((ap50) this.g).b.execute(new m650(this, zzeVarC4, b));
                        } else {
                            ((ap50) this.g).d.b1(zzeVarC4);
                            ((ap50) this.g).b((zo50) this.f).b().g().f.h();
                        }
                        nq50.d(zzeVarC4.b, "RewardedAdLoader.onFailure", th);
                        ((uj50) this.c).mo424b();
                        if (!((Boolean) xb40.c.e()).booleanValue() || (hs50Var4 = (hs50) this.d) == null) {
                            is50 is50Var4 = ((ap50) this.g).g;
                            ds50 ds50Var7 = (ds50) this.e;
                            ds50Var7.s(zzeVarC4);
                            ds50Var7.g(th);
                            ds50Var7.d(false);
                            is50Var4.b(ds50Var7.o());
                        } else {
                            hs50Var4.c(zzeVarC4);
                            ds50 ds50Var8 = (ds50) this.e;
                            ds50Var8.g(th);
                            ds50Var8.d(false);
                            hs50Var4.a(ds50Var8);
                            hs50Var4.h();
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return;
        }
    }

    public m3w t(d2w d2wVar) {
        d2wVar.getClass();
        int i = e2w.a[d2wVar.ordinal()];
        if (i == 1) {
            return (nv5) this.c;
        }
        if (i == 2) {
            return (fv5) this.d;
        }
        if (i == 3) {
            return (sx5) this.e;
        }
        if (i == 4) {
            return (hw5) this.f;
        }
        if (i == 5) {
            return (igu) this.g;
        }
        k530.a();
        return null;
    }

    public String toString() {
        String str;
        switch (this.b) {
            case 10:
                String str2 = (String) this.g;
                StringBuilder sb = new StringBuilder("since ");
                sb.append((nf20) this.c);
                sb.append(' ');
                sb.append((b49) this.e);
                Integer num = (Integer) this.f;
                if (num != null) {
                    str = " error " + num.intValue();
                } else {
                    str = "";
                }
                sb.append(str);
                sb.append(str2 != null ? ": ".concat(str2) : "");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
    
        if (r13 == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object u(defpackage.lvw r11, defpackage.yh00 r12, defpackage.yk6 r13) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r13 instanceof defpackage.mi00
            if (r0 == 0) goto L13
            r0 = r13
            mi00 r0 = (defpackage.mi00) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            mi00 r0 = new mi00
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.k
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L46
            if (r2 == r5) goto L3e
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2e
            defpackage.hzg.W(r13)
            goto L7d
        L2e:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r6
        L34:
            f2w r10 = r0.j
            yh00 r11 = r0.i
            lvw r12 = r0.h
            defpackage.hzg.W(r13)
            goto L6e
        L3e:
            yh00 r12 = r0.i
            lvw r11 = r0.h
            defpackage.hzg.W(r13)
            goto L56
        L46:
            defpackage.hzg.W(r13)
            r0.h = r11
            r0.i = r12
            r0.m = r5
            java.lang.Object r13 = r10.q(r11, r12, r0)
            if (r13 != r1) goto L56
            goto L7c
        L56:
            t60 r13 = (defpackage.t60) r13
            if (r13 != 0) goto L7f
            long r7 = r12.d
            r0.h = r11
            r0.i = r12
            r0.j = r10
            r0.m = r4
            java.lang.Object r13 = r10.A(r11, r7, r0)
            if (r13 != r1) goto L6b
            goto L7c
        L6b:
            r9 = r12
            r12 = r11
            r11 = r9
        L6e:
            r0.h = r6
            r0.i = r6
            r0.j = r6
            r0.m = r3
            java.lang.Object r13 = r10.q(r12, r11, r0)
            if (r13 != r1) goto L7d
        L7c:
            return r1
        L7d:
            t60 r13 = (defpackage.t60) r13
        L7f:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2w.u(lvw, yh00, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Serializable v(long j, long j2, yk6 yk6Var) {
        cd00 cd00Var;
        if (yk6Var instanceof cd00) {
            cd00Var = (cd00) yk6Var;
            int i = cd00Var.l;
            if ((i & Level.ALL_INT) != 0) {
                cd00Var.l = i - Level.ALL_INT;
            } else {
                cd00Var = new cd00(this, yk6Var);
            }
        } else {
            cd00Var = new cd00(this, yk6Var);
        }
        Object objX = cd00Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cd00Var.l;
        if (i2 == 0) {
            hzg.W(objX);
            cd00Var.h = j;
            cd00Var.i = j2;
            cd00Var.l = 1;
            objX = x(cd00Var);
            if (objX == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = cd00Var.i;
            j = cd00Var.h;
            hzg.W(objX);
        }
        List list = (List) ((Map) objX).get(new v30(j));
        long jA = ((duy) ((g4y) this.c)).a();
        int i3 = xty.b;
        long jM = wu9.m(jA, j2);
        if (list == null) {
            return y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ovy) obj).b > wu9.f(jM)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // defpackage.ix30
    public long w(int i) {
        return ((long[]) this.d)[i];
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object x(yk6 yk6Var) {
        dd00 dd00Var;
        Exception exc;
        Object obj;
        d0r d0rVar;
        if (yk6Var instanceof dd00) {
            dd00Var = (dd00) yk6Var;
            int i = dd00Var.l;
            if ((i & Level.ALL_INT) != 0) {
                dd00Var.l = i - Level.ALL_INT;
            } else {
                dd00Var = new dd00(this, yk6Var);
            }
        } else {
            dd00Var = new dd00(this, yk6Var);
        }
        Object objM = dd00Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dd00Var.l;
        Object objB = null;
        if (i2 == 0) {
            hzg.W(objM);
            k98 k98Var = (k98) this.d;
            d0r d0rVar2 = new d0r("trail_view_count_map_key");
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            try {
                ycd data = k98Var.getData();
                dd00Var.h = d0rVar2;
                dd00Var.i = aaaVar;
                dd00Var.l = 1;
                objM = cn3.M(data, dd00Var);
                if (objM == vo6Var) {
                    return vo6Var;
                }
                d0rVar = d0rVar2;
                obj = aaaVar;
            } catch (Exception e) {
                exc = e;
                obj = aaaVar;
                tfj.k(((ofy) this.e).a(), "TrailPageTrackingRepository", "Error reading trail view count map from Datastore", exc, null, null, 24);
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = dd00Var.i;
            d0rVar = dd00Var.h;
            try {
                hzg.W(objM);
            } catch (Exception e2) {
                exc = e2;
                tfj.k(((ofy) this.e).a(), "TrailPageTrackingRepository", "Error reading trail view count map from Datastore", exc, null, null, 24);
            }
        }
        String str = (String) ((ghl) objM).c(d0rVar);
        if (str != null) {
            t8h t8hVar = u8h.d;
            t8hVar.getClass();
            objB = t8hVar.b(new ydi(v30.Companion.serializer(), new a52(ovy.Companion.serializer(), (byte) 0)), str);
        }
        if (objB != null) {
            obj = objB;
        }
        return (Map) obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object z(yk6 yk6Var) {
        tqx tqxVar;
        Object objH;
        qqx qqxVar;
        qqx qqxVar2;
        if (yk6Var instanceof tqx) {
            tqxVar = (tqx) yk6Var;
            int i = tqxVar.j;
            if ((i & Level.ALL_INT) != 0) {
                tqxVar.j = i - Level.ALL_INT;
            } else {
                tqxVar = new tqx(this, yk6Var);
            }
        } else {
            tqxVar = new tqx(this, yk6Var);
        }
        Object obj = tqxVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tqxVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            ov9 ov9Var = (ov9) this.c;
            tqxVar.j = 1;
            objH = ov9Var.H(tqxVar);
            if (objH == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objH = ((gct) obj).b;
        }
        hzg.W(objH);
        ArrayList arrayList = ((c720) objH).a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList2, ((a720) it.next()).e);
        }
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((n720) it2.next()).f);
        }
        vok vokVarK = ((n030) this.d).k();
        Locale locale = Locale.getDefault();
        Iterator it3 = arrayList3.iterator();
        double d = 0.0d;
        double d2 = 0.0d;
        while (it3.hasNext()) {
            d2 += ((m720) it3.next()).b;
        }
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            d += ((m720) it4.next()).d;
        }
        Iterator it5 = arrayList3.iterator();
        long j = 0;
        while (it5.hasNext()) {
            j += (long) ((m720) it5.next()).h;
        }
        uoy uoyVarE = dpy.e(R.string.user_stats_year_title, dpy.f(String.valueOf(ZonedDateTime.now().getYear())));
        locale.getClass();
        BigDecimal bigDecimal = sqx.a;
        vokVarK.getClass();
        int[] iArr = rqx.a;
        int i3 = iArr[vokVarK.ordinal()];
        if (i3 == 1) {
            qqxVar = new qqx(sqx.a(n3l.j(d2), locale), new bpy(R.string.distance_miles_unit_only_ultra_short));
        } else {
            if (i3 != 2) {
                k530.a();
                return null;
            }
            qqxVar = new qqx(sqx.a(n3l.i(d2), locale), new bpy(R.string.distance_kilometers_unit_only_ultra_short));
        }
        pqx pqxVar = new pqx(qqxVar.b, new bpy(R.string.stats_distance), qqxVar.a);
        int i4 = iArr[vokVarK.ordinal()];
        if (i4 == 1) {
            qqxVar2 = new qqx(sqx.a(n3l.h(d), locale), new bpy(R.string.elevation_feet_unit_only_ultra_short));
        } else {
            if (i4 != 2) {
                k530.a();
                return null;
            }
            qqxVar2 = new qqx(sqx.a(d, locale), new bpy(R.string.elevation_meters_unit_only_ultra_short));
        }
        pqx pqxVar2 = new pqx(qqxVar2.b, new bpy(R.string.stats_elevation_gain_label), qqxVar2.a);
        vu9 vu9Var = wu9.c;
        long jH0 = bb20.H0(j, cv9.SECONDS);
        cv9 cv9Var = cv9.MINUTES;
        long jC = gmk.c(wu9.p(jH0, cv9Var));
        qqx qqxVar3 = (1 > jC || jC >= wu9.q(bb20.G0(1, cv9.HOURS), cv9Var)) ? new qqx(sqx.a(wu9.p(jH0, cv9.HOURS), locale), new bpy(R.string.activity_summary_stat_hours_unit)) : new qqx(dpy.f(String.valueOf(jC)), new bpy(R.string.minutes_label_short));
        return new vqx(uoyVarE, iz4.j(pqxVar, pqxVar2, new pqx(qqxVar3.b, new bpy(R.string.activity_summary_stats_time_outside), qqxVar3.a)));
    }

    private final void K() {
    }

    @Override // defpackage.n560
    public void g() {
    }

    public /* synthetic */ f2w(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.b = b;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj;
    }

    public f2w(Context context, ii40 ii40Var, VersionInfoParcel versionInfoParcel) {
        this.b = (byte) 16;
        this.c = new Object();
        this.d = context.getApplicationContext();
        this.g = versionInfoParcel;
        this.f = ii40Var;
    }

    public /* synthetic */ f2w(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
    }

    public f2w(k540 k540Var, File file, File file2, File file3) {
        this.b = (byte) 25;
        this.c = k540Var;
        this.d = file;
        this.e = file3;
        this.f = file2;
    }

    public /* synthetic */ f2w() {
        this.b = (byte) 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f2w(wuc wucVar, WebView webView) {
        this.b = (byte) 23;
        HashMap map = new HashMap();
        this.f = map;
        this.g = new mu50();
        if (nn1.k.c) {
            this.c = wucVar;
            this.d = webView;
            xv20 xv20Var = (xv20) this.e;
            if ((xv20Var == null ? null : (View) xv20Var.get()) != webView) {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    ((xt50) it.next()).b(webView);
                }
                this.e = new xv20(webView);
            }
            if (k130.b("WEB_MESSAGE_LISTENER")) {
                WebView webView2 = (WebView) this.d;
                boolean z = h130.a;
                oi1 oi1Var = k130.f;
                if (oi1Var.b()) {
                    h130.a(webView2).a.removeWebMessageListener("omidJsSessionService");
                    sk40 sk40Var = new sk40(this);
                    WebView webView3 = (WebView) this.d;
                    HashSet hashSet = new HashSet(Arrays.asList("*"));
                    if (oi1Var.b()) {
                        h130.a(webView3).a.addWebMessageListener("omidJsSessionService", (String[]) hashSet.toArray(new String[0]), new yi3(new n030(sk40Var)));
                        return;
                    }
                    throw k130.a();
                }
                throw k130.a();
            }
            k530.o("The JavaScriptSessionService cannot be supported in this WebView version.");
            throw null;
        }
        k530.f("Method called before OM SDK activation");
        throw null;
    }

    public f2w(Context context, String str, String str2) {
        this.b = (byte) 24;
        this.d = str;
        this.e = str2;
        HandlerThread handlerThread = new HandlerThread("GassClient");
        this.g = handlerThread;
        handlerThread.start();
        bw50 bw50Var = new bw50(9200000, this, this, context, handlerThread.getLooper());
        this.c = bw50Var;
        this.f = new LinkedBlockingQueue();
        bw50Var.checkAvailabilityAndConnect();
    }

    public /* synthetic */ f2w(Class cls) {
        this.b = (byte) 26;
        this.d = new HashMap();
        this.e = new ArrayList();
        this.c = cls;
        this.g = wa60.b;
    }

    public f2w(dy30 dy30Var, HashMap map, HashMap map2, HashMap map3) {
        this.b = HttpConstants.CR;
        this.c = dy30Var;
        this.f = map2;
        this.g = map3;
        this.e = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        dy30Var.g(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.d = jArr;
    }

    public f2w(f6i f6iVar, dc8 dc8Var, i6i i6iVar, Set set, Set set2) {
        this.b = (byte) 7;
        f6iVar.getClass();
        dc8Var.getClass();
        this.c = f6iVar;
        this.d = dc8Var;
        this.e = i6iVar;
        this.f = set;
        this.g = set2;
    }

    public f2w(fd30 fd30Var, nc30 nc30Var, qf4 qf4Var, io6 io6Var) {
        this.b = (byte) 12;
        fd30Var.getClass();
        nc30Var.getClass();
        io6Var.getClass();
        this.c = fd30Var;
        this.d = nc30Var;
        this.e = qf4Var;
        this.f = io6Var;
        this.g = al6.O(jc30.a);
    }

    public f2w(iw8 iw8Var, loe loeVar, io6 io6Var, ofy ofyVar) {
        this.b = (byte) 4;
        iw8Var.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        this.c = iw8Var;
        this.d = loeVar;
        this.e = io6Var;
        this.f = ofyVar;
        this.g = new vs5(new qyx((byte) 2));
    }

    public f2w(xp30 xp30Var, euw euwVar, pl40 pl40Var, euw euwVar2, ymg ymgVar, quw quwVar, xme xmeVar) {
        Object objC;
        this.b = (byte) 5;
        xp30Var.getClass();
        this.c = xp30Var;
        this.d = xmeVar;
        this.e = new fv5();
        evw evwVar = (evw) euwVar.c;
        ((evwVar == null || (objC = a.c(evwVar)) == null) ? y9a.b : objC).getClass();
        w5n.a.getClass();
        this.f = (tgu) ((fmy) euwVar.f).invoke(quwVar);
        this.g = new fj1(new gk(euwVar, this, pl40Var, euwVar2, ymgVar, (byte) 19));
    }

    public f2w(ov9 ov9Var, n030 n030Var, ofy ofyVar) {
        this.b = (byte) 3;
        ofyVar.getClass();
        this.c = ov9Var;
        this.d = n030Var;
        this.e = ofyVar;
        e6x e6xVarO = al6.O(uqx.a);
        this.f = e6xVarO;
        this.g = oo3.s(e6xVarO);
    }

    public f2w(ov9 ov9Var, ofy ofyVar) {
        this.b = (byte) 2;
        ofyVar.getClass();
        this.c = ov9Var;
        this.d = ofyVar;
        e6x e6xVarO = al6.O(mqx.a);
        this.e = e6xVarO;
        this.f = oo3.s(e6xVarO);
    }

    public f2w(nf20 nf20Var, anr anrVar, b49 b49Var, Integer num, String str) {
        this.b = (byte) 10;
        anrVar.getClass();
        b49Var.getClass();
        this.c = nf20Var;
        this.d = anrVar;
        this.e = b49Var;
        this.f = num;
        this.g = str;
    }

    public f2w(g4y g4yVar, k98 k98Var, ofy ofyVar, k98 k98Var2, kvf kvfVar) {
        this.b = (byte) 6;
        g4yVar.getClass();
        k98Var.getClass();
        ofyVar.getClass();
        k98Var2.getClass();
        this.c = g4yVar;
        this.d = k98Var;
        this.e = ofyVar;
        this.f = k98Var2;
        this.g = kvfVar;
    }

    public f2w(c010 c010Var, HashMap map, HashMap map2, HashMap map3) {
        this.b = (byte) 8;
        this.c = c010Var;
        this.f = map2;
        this.g = map3;
        this.e = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        c010Var.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.d = jArr;
    }

    public f2w(MotionLayout motionLayout) {
        this.b = (byte) 11;
        this.d = new ArrayList();
        this.g = new ArrayList();
        this.c = motionLayout;
    }

    public f2w(b11 b11Var) {
        this.b = (byte) 9;
        this.c = b11Var;
        this.d = cn3.d();
        this.e = uq50.f();
        fe5[] fe5VarArr = new fe5[2];
        for (int i = 0; i < 2; i++) {
            fe5VarArr[i] = cn3.d();
        }
        this.f = fe5VarArr;
        Object[] objArr = new Object[2];
        for (int i2 = 0; i2 < 2; i2++) {
            objArr[i2] = u8o.s;
        }
        this.g = objArr;
    }
}
