package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.y;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.connections.integrations.suggestions.ConnectSuggestionsFragment;
import com.google.android.gms.internal.ads.zzduh;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dl implements p61 {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;
    public final Object i;
    public Object j;
    public Object k;

    public dl(fy5 fy5Var, Context context, g1s g1sVar, w7i w7iVar, jg2 jg2Var) {
        byte b = 1;
        this.b = (byte) 1;
        gjk gjkVar = gjk.e;
        fy5Var.getClass();
        context.getClass();
        this.c = fy5Var;
        this.d = context;
        byte b2 = 2;
        t4x t4xVarA = i5w.a(2);
        boolean z = false;
        z = false;
        cx5 cx5Var = new cx5(g1sVar, this, z ? (byte) 1 : (byte) 0);
        c6x c6xVar = g1sVar.b;
        this.e = oo3.U(cx5Var, w7iVar, t4xVarA, ((gy5) c6xVar.getValue()).b > 0 ? context.getString(R.string.connect_contacts_permission_granted_title) : context.getString(R.string.connect_contacts_empty_permission_granted_title));
        this.f = oo3.U(new cx5(g1sVar, this, b), w7iVar, i5w.a(2), ((gy5) c6xVar.getValue()).b > 0 ? context.getString(R.string.connect_contacts_permission_granted_description) : context.getString(R.string.connect_contacts_empty_permission_granted_description));
        t4x t4xVarA2 = i5w.a(2);
        qz qzVar = new qz(g1sVar, HttpConstants.CR);
        gy5 gy5Var = (gy5) c6xVar.getValue();
        px5 px5Var = gy5Var.d;
        gsv gsvVar = gsv.g;
        this.g = oo3.U(qzVar, w7iVar, t4xVarA2, Integer.valueOf(doy.c(px5Var.equals(gsvVar) && gy5Var.c == ux5.FINISHED)));
        t4x t4xVarA3 = i5w.a(2);
        qz qzVar2 = new qz(g1sVar, (byte) 14);
        gy5 gy5Var2 = (gy5) c6xVar.getValue();
        if (gy5Var2.c == ux5.LOADING && gy5Var2.d.equals(gsvVar)) {
            z = true;
        }
        this.h = oo3.U(qzVar2, w7iVar, t4xVarA3, Integer.valueOf(doy.c(z)));
        byte b3 = 15;
        this.i = oo3.U(new qz(g1sVar, b3), w7iVar, i5w.a(2), Integer.valueOf(doy.c(true ^ ((gy5) c6xVar.getValue()).d.equals(gsvVar))));
        t4x t4xVarA4 = i5w.a(2);
        cx5 cx5Var2 = new cx5(g1sVar, this, b2);
        px5 px5Var2 = ((gy5) c6xVar.getValue()).d;
        this.j = oo3.U(cx5Var2, w7iVar, t4xVarA4, px5Var2.equals(elv.e) ? m() : px5Var2.equals(gjkVar) ? o() : px5Var2.equals(fb20.e) ? n() : null);
        this.k = oo3.U(new a9(g1sVar, jg2Var, b3), w7iVar, i5w.a(2), new nen(((gy5) c6xVar.getValue()).d.equals(gjkVar) ? new zqi(jg2Var) : ss4.e));
    }

    public static su00 C(su00 su00Var, v30 v30Var) {
        x8k df00Var;
        tfg tfgVar = su00Var.a;
        ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
        for (gf00 gf00Var : tfgVar.b) {
            boolean z = false;
            if (v30Var != null && gf00Var.c() == v30Var.a) {
                z = true;
            }
            boolean z2 = z;
            if (gf00Var != null) {
                if (gf00Var instanceof ef00) {
                    ef00 ef00Var = (ef00) gf00Var;
                    long j = ef00Var.j;
                    vie vieVar = ef00Var.k;
                    double d = ef00Var.l;
                    ff00 ff00Var = ef00Var.n;
                    boolean z3 = ef00Var.o;
                    boolean z4 = ef00Var.p;
                    double d2 = ef00Var.q;
                    vieVar.getClass();
                    ff00Var.getClass();
                    df00Var = new ef00(j, vieVar, d, z2, ff00Var, z3, z4, d2);
                } else if (gf00Var instanceof cf00) {
                    cf00 cf00Var = (cf00) gf00Var;
                    long j2 = cf00Var.j;
                    vie vieVar2 = cf00Var.k;
                    double d3 = cf00Var.l;
                    ff00 ff00Var2 = cf00Var.n;
                    boolean z5 = cf00Var.o;
                    double d4 = cf00Var.p;
                    vieVar2.getClass();
                    ff00Var2.getClass();
                    df00Var = new cf00(j2, vieVar2, d3, z2, ff00Var2, z5, d4);
                } else if (gf00Var instanceof df00) {
                    df00 df00Var2 = (df00) gf00Var;
                    long j3 = df00Var2.j;
                    vie vieVar3 = df00Var2.k;
                    double d5 = df00Var2.l;
                    ff00 ff00Var3 = df00Var2.n;
                    boolean z6 = df00Var2.o;
                    List list = df00Var2.p;
                    List list2 = df00Var2.q;
                    vieVar3.getClass();
                    ff00Var3.getClass();
                    list.getClass();
                    df00Var = new df00(j3, vieVar3, d5, z2, ff00Var3, z6, list, list2);
                }
                arrayList.add(df00Var);
            }
            k530.a();
            return null;
        }
        return su00.a(su00Var, isg.c0(arrayList), v30Var, puq.e, 2);
    }

    public static String l(t60 t60Var) {
        s60 s60Var = t60Var.c;
        String str = s60Var.d;
        if (StringsKt.T(str)) {
            str = null;
        }
        return str == null ? s60Var.c : str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public Object A(long j, yk6 yk6Var) {
        otf otfVar;
        long j2;
        Context context = (Context) this.c;
        if (yk6Var instanceof otf) {
            otfVar = (otf) yk6Var;
            int i = otfVar.k;
            if ((i & Level.ALL_INT) != 0) {
                otfVar.k = i - Level.ALL_INT;
            } else {
                otfVar = new otf(this, yk6Var);
            }
        } else {
            otfVar = new otf(this, yk6Var);
        }
        Object objB = otfVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = otfVar.k;
        if (i2 == 0) {
            hzg.W(objB);
            ti00 ti00Var = (ti00) this.d;
            j2 = j;
            yh00 yh00Var = new yh00(j2, null, null, null, 30);
            otfVar.h = j2;
            otfVar.k = 1;
            objB = ti00Var.b(yh00Var, otfVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j3 = otfVar.h;
            hzg.W(objB);
            j2 = j3;
        }
        t60 t60VarO = aij.O((xkz) objB);
        if (t60VarO == null) {
            return gtf.a;
        }
        String strZ = z(j2, beg.c);
        ri1 ri1Var = ri1.a;
        ri1Var.getClass();
        yhz yhzVarA = yhz.a(x(t60VarO), oie.w(ri1.a(context), j2, false, null, false, 24), false, null, false, 32703);
        if (t60VarO.k.b <= 0) {
            ri1Var.getClass();
            strZ = oie.w(ri1.a(context), j2, true, null, false, 24);
        }
        long j4 = t60VarO.l.b.c;
        return new ftf(yhzVarA, strZ, wu9.l(j4) ? new wu9(j4) : null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object B(fcv fcvVar, int i, br7 br7Var, yk6 yk6Var) {
        kcv kcvVar;
        tfg tfgVar;
        at7 at7Var = (at7) this.c;
        if (yk6Var instanceof kcv) {
            kcvVar = (kcv) yk6Var;
            int i2 = kcvVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                kcvVar.k = i2 - Level.ALL_INT;
            } else {
                kcvVar = new kcv(this, yk6Var);
            }
        } else {
            kcvVar = new kcv(this, yk6Var);
        }
        Object obj = kcvVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = kcvVar.k;
        byte b = 1;
        if (i3 == 0) {
            hzg.W(obj);
            tfg tfgVar2 = ((bfl) at7Var.o.getValue()).a;
            kcvVar.h = tfgVar2;
            kcvVar.k = 1;
            Object objH = at7Var.h(fcvVar, i, br7Var, kcvVar);
            if (objH == vo6Var) {
                return vo6Var;
            }
            obj = objH;
            tfgVar = tfgVar2;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tfgVar = kcvVar.h;
            hzg.W(obj);
        }
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            ((sa10) this.d).a(new pl7(this, tfgVar, (Set) ((e6x) this.g).getValue(), b));
        }
        return bool;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:44:0x011a  */
    /* JADX WARN: Code duplicated, block: B:47:0x011f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0121, code lost:
    
        if (r0 == r4) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object D(long r17, java.util.List r19, defpackage.pmq r20, defpackage.yk6 r21) {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl.D(long, java.util.List, pmq, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:108:0x030f A[LOOP:1: B:106:0x0309->B:108:0x030f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x0336  */
    /* JADX WARN: Code duplicated, block: B:114:0x0352  */
    /* JADX WARN: Code duplicated, block: B:115:0x035b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0373  */
    /* JADX WARN: Code duplicated, block: B:119:0x0381  */
    /* JADX WARN: Code duplicated, block: B:122:0x0389  */
    /* JADX WARN: Code duplicated, block: B:123:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:126:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:127:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:136:0x03ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x02f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:? A[LOOP:0: B:97:0x02c2->B:140:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x03ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x026d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:? A[LOOP:3: B:80:0x0239->B:150:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x03ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x01e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:? A[LOOP:6: B:63:0x01b1->B:158:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0089  */
    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00de  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:50:0x012b  */
    /* JADX WARN: Code duplicated, block: B:51:0x012d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0139  */
    /* JADX WARN: Code duplicated, block: B:57:0x014b A[LOOP:9: B:55:0x0145->B:57:0x014b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x016e A[LOOP:10: B:59:0x0168->B:61:0x016e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:77:0x021d A[LOOP:8: B:75:0x0217->B:77:0x021d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x023f  */
    /* JADX WARN: Code duplicated, block: B:85:0x026b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0283  */
    /* JADX WARN: Code duplicated, block: B:94:0x02a5 A[LOOP:5: B:92:0x029f->B:94:0x02a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x02c8  */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x03ea, code lost:
    
        if (r1.b(r5, r2) == r3) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0131, code lost:
    
        if (r5 != r3) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012d, code lost:
    
        if (kotlin.Unit.a == r3) goto L131;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object E(java.util.List r36, defpackage.yk6 r37) {
        /*
            Method dump skipped, instruction units count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl.E(java.util.List, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object F(List list, yk6 yk6Var) {
        kmq kmqVar;
        Iterator it;
        if (yk6Var instanceof kmq) {
            kmqVar = (kmq) yk6Var;
            int i = kmqVar.k;
            if ((i & Level.ALL_INT) != 0) {
                kmqVar.k = i - Level.ALL_INT;
            } else {
                kmqVar = new kmq(this, yk6Var);
            }
        } else {
            kmqVar = new kmq(this, yk6Var);
        }
        Object obj = kmqVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = kmqVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                long jLongValue = ((Number) pair.b).longValue();
                List list2 = (List) pair.c;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(new n8h(jLongValue, ((ulq) it3.next()).a));
                }
                oz4.w(arrayList, arrayList2);
            }
            it = arrayList.iterator();
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = kmqVar.h;
            hzg.W(obj);
        }
        while (it.hasNext()) {
            n8h n8hVar = (n8h) it.next();
            dc8 dc8Var = (dc8) this.e;
            kmqVar.h = it;
            kmqVar.k = 1;
            Object objZ0 = khg.z0(dc8Var.a, false, true, new ob8(dc8Var, new n8h[]{n8hVar}, (byte) 16), kmqVar);
            if (objZ0 != vo6.COROUTINE_SUSPENDED) {
                objZ0 = Unit.a;
            }
            if (objZ0 == obj2) {
                return obj2;
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object G(List list, yk6 yk6Var) {
        lmq lmqVar;
        Iterator it;
        long j;
        if (yk6Var instanceof lmq) {
            lmqVar = (lmq) yk6Var;
            int i = lmqVar.l;
            if ((i & Level.ALL_INT) != 0) {
                lmqVar.l = i - Level.ALL_INT;
            } else {
                lmqVar = new lmq(this, yk6Var);
            }
        } else {
            lmqVar = new lmq(this, yk6Var);
        }
        Object obj = lmqVar.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = lmqVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            long epochSecond = Instant.now().getEpochSecond();
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(new nra(0L, ((Number) it2.next()).longValue(), epochSecond));
            }
            it = arrayList.iterator();
            j = epochSecond;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = lmqVar.i;
            it = lmqVar.h;
            hzg.W(obj);
        }
        while (it.hasNext()) {
            nra nraVar = (nra) it.next();
            dc8 dc8Var = (dc8) this.h;
            lmqVar.h = it;
            lmqVar.i = j;
            lmqVar.l = 1;
            Object objZ0 = khg.z0(dc8Var.a, false, true, new ob8(dc8Var, new nra[]{nraVar}, (byte) 3), lmqVar);
            if (objZ0 != vo6.COROUTINE_SUSPENDED) {
                objZ0 = Unit.a;
            }
            if (objZ0 == obj2) {
                return obj2;
            }
        }
        return Unit.a;
    }

    public LinkedHashMap H(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap);
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            String str3 = (String) linkedHashMap3.get(str);
            ya40 ya40Var = (ya40) ((HashMap) this.e).get(str);
            if (ya40Var == null) {
                ya40Var = ya40.b;
            }
            linkedHashMap3.put(str, ya40Var.a(str3, str2));
        }
        return linkedHashMap3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void I(fp50 fp50Var) {
        lpi lpiVarD;
        synchronized (this) {
            Iterator it = fp50Var.a.iterator();
            while (it.hasNext()) {
                ng50 ng50VarA = ((fz40) this.e).a(fp50Var.b, (String) it.next());
                if (ng50VarA != null && ng50VarA.b((zp50) this.k, fp50Var)) {
                    lpiVarD = ha50.i(ng50VarA.a((zp50) this.k, fp50Var), fp50Var.R, TimeUnit.MILLISECONDS, (ScheduledExecutorService) this.d);
                }
            }
            lpiVarD = ha50.d(new zzduh(3));
        }
        ((ci50) this.f).a((zp50) this.k, fp50Var, lpiVarD, (ht50) this.g);
        lpiVarD.k(new d660(lpiVarD, new f000(this, fp50Var, false, (byte) 22), 0 == true ? 1 : 0), (pp40) this.c);
    }

    public void J(LinkedHashMap linkedHashMap, wuc wucVar) throws Throwable {
        Uri.Builder builderBuildUpon = Uri.parse((String) this.f).buildUpon();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        if (wucVar != null) {
            String str = wucVar.b;
            String str2 = wucVar.a;
            StringBuilder sb = new StringBuilder(string);
            if (!TextUtils.isEmpty(str2)) {
                sb.append("&it=");
                sb.append(str2);
            }
            if (!TextUtils.isEmpty(str)) {
                sb.append("&blat=");
                sb.append(str);
            }
            string = sb.toString();
        }
        FileOutputStream fileOutputStream = null;
        if (!((AtomicBoolean) this.j).get()) {
            m170 m170Var = g470.A.c;
            new xn40((Context) this.g, (String) this.h, string, null).B1();
            return;
        }
        File file = (File) this.k;
        try {
            if (file == null) {
                zvz.W("CsiReporter: File doesn't exist. Cannot write CSI data to file.");
                return;
            }
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, true);
                try {
                    fileOutputStream2.write(string.getBytes());
                    fileOutputStream2.write(10);
                    try {
                        fileOutputStream2.close();
                        return;
                    } catch (IOException e) {
                        zvz.X("CsiReporter: Cannot close file: sdk_csi_data.txt.", e);
                        return;
                    }
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    zvz.X("CsiReporter: Cannot write to file: sdk_csi_data.txt.", e);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                            return;
                        } catch (IOException e3) {
                            zvz.X("CsiReporter: Cannot close file: sdk_csi_data.txt.", e3);
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                }
            } catch (IOException e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException e5) {
                zvz.X("CsiReporter: Cannot close file: sdk_csi_data.txt.", e5);
            }
        }
        throw th;
    }

    public String a(long j) {
        ri1 ri1Var = ri1.a;
        Context context = (Context) this.c;
        ri1Var.getClass();
        return new oeg(ri1.a(context), d6e.j(j, "v3/profile_photos/", "/image"), heg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p;
    }

    public void b() {
        Object value;
        y1x y1xVar = (y1x) this.j;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        e6x e6xVar = (e6x) this.h;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, C((su00) value, null)));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0216  */
    /* JADX WARN: Code duplicated, block: B:105:0x0221  */
    /* JADX WARN: Code duplicated, block: B:107:0x0237  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00de  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:50:0x011e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0134  */
    /* JADX WARN: Code duplicated, block: B:54:0x0137  */
    /* JADX WARN: Code duplicated, block: B:57:0x013e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0146  */
    /* JADX WARN: Code duplicated, block: B:61:0x014c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0163  */
    /* JADX WARN: Code duplicated, block: B:64:0x0165  */
    /* JADX WARN: Code duplicated, block: B:66:0x0169  */
    /* JADX WARN: Code duplicated, block: B:68:0x0174  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:84:0x01db  */
    /* JADX WARN: Code duplicated, block: B:86:0x01de  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:92:0x0203  */
    /* JADX WARN: Code duplicated, block: B:95:0x0208  */
    /* JADX WARN: Code duplicated, block: B:97:0x020f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0212  */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x0174, please report this as an issue */
    public Object c(long j, yk6 yk6Var) {
        jtf jtfVar;
        d40 d40Var;
        d40 d40Var2;
        String str;
        long j2;
        String str2;
        String str3;
        v40 v40Var;
        wu9 wu9Var;
        k40 k40Var;
        j40 j40Var;
        String strA;
        apy apyVar;
        c50 c50Var;
        int i;
        cpy cpyVar;
        r40 r40Var;
        apy apyVar2;
        t40 t40Var;
        apy apyVar3;
        char c;
        char c2;
        uoy uoyVarE;
        String str4;
        double d;
        lb10 n3lVar;
        Serializable serializableH;
        String str5;
        double d2;
        n3l n3lVar2;
        ws10 ws10Var;
        boolean z;
        cpy cpyVarE;
        String str6;
        long jLongValue;
        long jLongValue2;
        String str7;
        long jN;
        Long lP0;
        Long lP1;
        String str8;
        long j3 = j;
        Context context = (Context) this.c;
        if (yk6Var instanceof jtf) {
            jtfVar = (jtf) yk6Var;
            int i2 = jtfVar.m;
            if ((i2 & Level.ALL_INT) != 0) {
                jtfVar.m = i2 - Level.ALL_INT;
            } else {
                jtfVar = new jtf(this, yk6Var);
            }
        } else {
            jtfVar = new jtf(this, yk6Var);
        }
        Object objI = jtfVar.k;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i3 = jtfVar.m;
        if (i3 == 0) {
            hzg.W(objI);
            jtfVar.h = j3;
            jtfVar.m = 1;
            objI = i(j3, jtfVar);
            if (objI != obj) {
            }
            return obj;
        }
        if (i3 == 1) {
            j3 = jtfVar.h;
            hzg.W(objI);
        } else {
            if (i3 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3 = jtfVar.h;
            str = jtfVar.j;
            d40Var2 = jtfVar.i;
            hzg.W(objI);
        }
        str8 = (String) objI;
        j2 = j3;
        if (str8 == null) {
            d40Var = d40Var2;
            str2 = str;
            str3 = str2;
        } else {
            str2 = str8;
            d40Var = d40Var2;
            str3 = str;
        }
        a50 a50Var = d40Var.h;
        v40Var = a50Var.f;
        if (v40Var != null) {
            str6 = v40Var.a;
            jLongValue = 0;
            if (str6 != null || (lP1 = StringsKt.p0(10, str6)) == null) {
                jLongValue2 = 0;
            } else {
                jLongValue2 = lP1.longValue();
            }
            str7 = v40Var.b;
            if (str7 != null && (lP0 = StringsKt.p0(10, str7)) != null) {
                jLongValue = lP0.longValue();
            }
            vu9 vu9Var = wu9.c;
            jN = wu9.n(bb20.H0(jLongValue2, cv9.HOURS), bb20.H0(jLongValue, cv9.MINUTES));
            wu9Var = new wu9(jN);
            if (!wu9.l(jN)) {
                wu9Var = null;
            }
        } else {
            wu9Var = null;
        }
        long j4 = d40Var.b.b;
        r30 r30Var = new r30(j2);
        String str9 = d40Var.a.b;
        vu vuVar = (vu) this.f;
        k40Var = d40Var.c;
        if (k40Var != null) {
            j40Var = k40Var.a;
        } else {
            j40Var = null;
        }
        strA = vuVar.a(j40Var);
        if (strA != null) {
            apyVar = new apy(strA);
        } else {
            apyVar = null;
        }
        c50Var = d40Var.i;
        if (c50Var != null) {
            ws10Var = ((s9) this.e).a.k;
            ws10Var.getClass();
            i = 0;
            if (ws10Var.p() == c50Var.c) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                cpyVarE = new bpy(R.string.custom_route_details_created_by_you);
            } else {
                cpyVarE = dpy.e(R.string.custom_route_details_created_by, dpy.f(StringsKt.r0(c50Var.d + ServerSentEventKt.SPACE + c50Var.e).toString()));
            }
            cpyVar = cpyVarE;
        } else {
            i = 0;
            cpyVar = null;
        }
        r40Var = a50Var.b;
        if (r40Var != null) {
            d2 = r40Var.a;
            n3lVar2 = new n3l(d2);
            if (d2 <= 0.0d) {
                n3lVar2 = null;
            }
            if (n3lVar2 != null) {
                apyVar2 = new apy(j(n3lVar2.a));
            } else {
                apyVar2 = null;
            }
        } else {
            apyVar2 = null;
        }
        t40Var = a50Var.d;
        if (t40Var != null) {
            d = t40Var.a;
            n3lVar = new n3l(d);
            if (d <= 0.0d) {
                n3lVar = null;
            }
            if (n3lVar != null) {
                if (!((n030) this.i).k().isMetric()) {
                    n3lVar = new lqc(n3lVar.c());
                }
                serializableH = chj.H(n3lVar, context, i);
                ect ectVar = gct.c;
                if (serializableH instanceof fct) {
                    serializableH = null;
                }
                str5 = (String) serializableH;
                if (str5 == null) {
                    str5 = "";
                }
                apyVar3 = new apy(str5);
            } else {
                apyVar3 = null;
            }
        } else {
            apyVar3 = null;
        }
        if (v40Var != null) {
            str4 = v40Var.a;
            if (str4 == null) {
                str4 = "";
            }
            apy apyVar4 = new apy(str4);
            String str10 = v40Var.b;
            c2 = 2;
            c = 0;
            uoyVarE = dpy.e(R.string.time_hours_minutes_label, apyVar4, new apy(str10 != null ? str10 : ""));
        } else {
            c = 0;
            c2 = 2;
            uoyVarE = null;
        }
        cpy[] cpyVarArr = new cpy[3];
        cpyVarArr[c] = apyVar2;
        cpyVarArr[1] = apyVar3;
        cpyVarArr[c2] = uoyVarE;
        return new etf(j4, j2, new dsj(r30Var, str9, apyVar, cpyVar, str3, w52.v(cpyVarArr), false, (e6x) this.k, false), str2, wu9Var);
        d40Var = (d40) objI;
        if (d40Var == null) {
            return gtf.a;
        }
        String str11 = ((pn3) this.j).b(j3, d40Var.d).b;
        if (d40Var.a.c <= 0) {
            jtfVar.i = d40Var;
            jtfVar.j = str11;
            jtfVar.h = j3;
            jtfVar.m = 2;
            Object objV = v(d40Var, jtfVar);
            if (objV != obj) {
                d40Var2 = d40Var;
                objI = objV;
                str = str11;
                str8 = (String) objI;
                j2 = j3;
                if (str8 == null) {
                    d40Var = d40Var2;
                    str2 = str;
                    str3 = str2;
                } else {
                    str2 = str8;
                    d40Var = d40Var2;
                    str3 = str;
                }
            }
            return obj;
        }
        ri1.a.getClass();
        j2 = j3;
        str2 = new oeg(ri1.a(context), d6e.j(j3, "maps/", "/profile_photo"), beg.c, new sdg(2), null, false, null, false, false, null, null, null, null, null, new ydg(414, 200), 32752).p;
        str3 = str11;
        a50 a50Var2 = d40Var.h;
        v40Var = a50Var2.f;
        if (v40Var != null) {
            str6 = v40Var.a;
            jLongValue = 0;
            if (str6 != null) {
                jLongValue2 = 0;
            } else {
                jLongValue2 = 0;
            }
            str7 = v40Var.b;
            if (str7 != null) {
                jLongValue = lP0.longValue();
            }
            vu9 vu9Var2 = wu9.c;
            jN = wu9.n(bb20.H0(jLongValue2, cv9.HOURS), bb20.H0(jLongValue, cv9.MINUTES));
            wu9Var = new wu9(jN);
            if (!wu9.l(jN)) {
                wu9Var = null;
            }
        } else {
            wu9Var = null;
        }
        long j5 = d40Var.b.b;
        r30 r30Var2 = new r30(j2);
        String str12 = d40Var.a.b;
        vu vuVar2 = (vu) this.f;
        k40Var = d40Var.c;
        if (k40Var != null) {
            j40Var = k40Var.a;
        } else {
            j40Var = null;
        }
        strA = vuVar2.a(j40Var);
        if (strA != null) {
            apyVar = new apy(strA);
        } else {
            apyVar = null;
        }
        c50Var = d40Var.i;
        if (c50Var != null) {
            ws10Var = ((s9) this.e).a.k;
            ws10Var.getClass();
            i = 0;
            if (ws10Var.p() == c50Var.c) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                cpyVarE = new bpy(R.string.custom_route_details_created_by_you);
            } else {
                cpyVarE = dpy.e(R.string.custom_route_details_created_by, dpy.f(StringsKt.r0(c50Var.d + ServerSentEventKt.SPACE + c50Var.e).toString()));
            }
            cpyVar = cpyVarE;
        } else {
            i = 0;
            cpyVar = null;
        }
        r40Var = a50Var2.b;
        if (r40Var != null) {
            d2 = r40Var.a;
            n3lVar2 = new n3l(d2);
            if (d2 <= 0.0d) {
                n3lVar2 = null;
            }
            if (n3lVar2 != null) {
                apyVar2 = new apy(j(n3lVar2.a));
            } else {
                apyVar2 = null;
            }
        } else {
            apyVar2 = null;
        }
        t40Var = a50Var2.d;
        if (t40Var != null) {
            d = t40Var.a;
            n3lVar = new n3l(d);
            if (d <= 0.0d) {
                n3lVar = null;
            }
            if (n3lVar != null) {
                if (!((n030) this.i).k().isMetric()) {
                    n3lVar = new lqc(n3lVar.c());
                }
                serializableH = chj.H(n3lVar, context, i);
                ect ectVar2 = gct.c;
                if (serializableH instanceof fct) {
                    serializableH = null;
                }
                str5 = (String) serializableH;
                if (str5 == null) {
                    str5 = "";
                }
                apyVar3 = new apy(str5);
            } else {
                apyVar3 = null;
            }
        } else {
            apyVar3 = null;
        }
        if (v40Var != null) {
            str4 = v40Var.a;
            if (str4 == null) {
                str4 = "";
            }
            apy apyVar5 = new apy(str4);
            String str13 = v40Var.b;
            c2 = 2;
            c = 0;
            uoyVarE = dpy.e(R.string.time_hours_minutes_label, apyVar5, new apy(str13 != null ? str13 : ""));
        } else {
            c = 0;
            c2 = 2;
            uoyVarE = null;
        }
        cpy[] cpyVarArr2 = new cpy[3];
        cpyVarArr2[c] = apyVar2;
        cpyVarArr2[1] = apyVar3;
        cpyVarArr2[c2] = uoyVarE;
        return new etf(j5, j2, new dsj(r30Var2, str12, apyVar, cpyVar, str3, w52.v(cpyVarArr2), false, (e6x) this.k, false), str2, wu9Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Serializable d(long j, yk6 yk6Var) {
        ktf ktfVar;
        Object fctVar;
        if (yk6Var instanceof ktf) {
            ktfVar = (ktf) yk6Var;
            int i = ktfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ktfVar.j = i - Level.ALL_INT;
            } else {
                ktfVar = new ktf(this, yk6Var);
            }
        } else {
            ktfVar = new ktf(this, yk6Var);
        }
        Object objI = ktfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ktfVar.j;
        if (i2 == 0) {
            hzg.W(objI);
            ktfVar.j = 1;
            objI = i(j, ktfVar);
            if (objI == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objI);
        }
        d40 d40Var = (d40) objI;
        String str = d40Var != null ? d40Var.d.c : null;
        try {
            ect ectVar = gct.c;
            fctVar = ZoneId.of(str);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        ZoneId zoneId = (ZoneId) (fctVar instanceof fct ? null : fctVar);
        if (zoneId != null) {
            return zoneId;
        }
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        zoneIdSystemDefault.getClass();
        return zoneIdSystemDefault;
    }

    public tfg e(boolean z, boolean z2, boolean z3, vyv... vyvVarArr) {
        tfg tfgVarB = e89.b((e89) this.h, z, z2, z3, z3, 4);
        ArrayList arrayList = new ArrayList();
        for (vyv vyvVar : vyvVarArr) {
            if (tfgVarB.b.contains(vyvVar)) {
                arrayList.add(vyvVar);
            }
        }
        return isg.c0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public Object f(long j, br7 br7Var, yk6 yk6Var) {
        icv icvVar;
        tfg tfgVar;
        r0u r0uVar;
        Object value;
        e6x e6xVar = (e6x) this.g;
        at7 at7Var = (at7) this.c;
        if (yk6Var instanceof icv) {
            icvVar = (icv) yk6Var;
            int i = icvVar.l;
            if ((i & Level.ALL_INT) != 0) {
                icvVar.l = i - Level.ALL_INT;
            } else {
                icvVar = new icv(this, yk6Var);
            }
        } else {
            icvVar = new icv(this, yk6Var);
        }
        Object obj = icvVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = icvVar.l;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            tfg tfgVar2 = ((bfl) at7Var.o.getValue()).a;
            Iterator it = tfgVar2.b.iterator();
            boolean z = false;
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                }
                if (q0u.b(((r0u) it.next()).a, j)) {
                    break;
                }
                i3++;
            }
            if (i3 >= 0) {
                if (i3 < tfgVar2.size() - 1 && (r0uVar = (r0u) CollectionsKt.W(i3, tfgVar2)) != null) {
                    z = r0uVar.g;
                }
                if (z) {
                    fcv fcvVar = fcv.TO_NEXT;
                    icvVar.i = tfgVar2;
                    icvVar.h = j;
                    icvVar.l = 1;
                    Object objH = at7Var.h(fcvVar, i3, br7Var, icvVar);
                    if (objH == vo6Var) {
                        return vo6Var;
                    }
                    obj = objH;
                    tfgVar = tfgVar2;
                }
            }
            return Boolean.FALSE;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = icvVar.h;
        tfgVar = icvVar.i;
        hzg.W(obj);
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            Set set = (Set) e6xVar.getValue();
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, nuv.g(new q0u(j), (Set) value)));
            ((sa10) this.d).a(new pl7(this, tfgVar, set, b));
        }
        return bool;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object g(long j, ip7 ip7Var, yk6 yk6Var) {
        yg7 yg7Var;
        oil oilVar;
        ip7 ip7Var2;
        zks zksVar;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.g;
        if (yk6Var instanceof yg7) {
            yg7Var = (yg7) yk6Var;
            int i = yg7Var.n;
            if ((i & Level.ALL_INT) != 0) {
                yg7Var.n = i - Level.ALL_INT;
            } else {
                yg7Var = new yg7(this, yk6Var);
            }
        } else {
            yg7Var = new yg7(this, yk6Var);
        }
        Object obj = yg7Var.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yg7Var.n;
        if (i2 == 0) {
            hzg.W(obj);
            zks zksVar2 = new zks();
            oilVar = (oil) this.h;
            yg7Var.i = ip7Var;
            yg7Var.j = zksVar2;
            yg7Var.k = oilVar;
            yg7Var.h = j;
            yg7Var.n = 1;
            if (oilVar.a(yg7Var) == vo6Var) {
                return vo6Var;
            }
            ip7Var2 = ip7Var;
            zksVar = zksVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = yg7Var.h;
            oilVar = yg7Var.k;
            zksVar = yg7Var.j;
            ip7Var2 = yg7Var.i;
            hzg.W(obj);
        }
        try {
            if (!linkedHashSet.contains(new ulq(j))) {
                linkedHashSet.add(new ulq(j));
                zksVar.b = true;
            }
            Unit unit = Unit.a;
            oilVar.c(null);
            if (zksVar.b) {
                ip7Var2.invoke();
            }
            return Unit.a;
        } catch (Throwable th) {
            oilVar.c(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object h(long j, ip7 ip7Var, yk6 yk6Var) {
        zg7 zg7Var;
        oil oilVar;
        ip7 ip7Var2;
        zks zksVar;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.i;
        if (yk6Var instanceof zg7) {
            zg7Var = (zg7) yk6Var;
            int i = zg7Var.n;
            if ((i & Level.ALL_INT) != 0) {
                zg7Var.n = i - Level.ALL_INT;
            } else {
                zg7Var = new zg7(this, yk6Var);
            }
        } else {
            zg7Var = new zg7(this, yk6Var);
        }
        Object obj = zg7Var.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zg7Var.n;
        if (i2 == 0) {
            hzg.W(obj);
            zks zksVar2 = new zks();
            oilVar = (oil) this.j;
            zg7Var.i = ip7Var;
            zg7Var.j = zksVar2;
            zg7Var.k = oilVar;
            zg7Var.h = j;
            zg7Var.n = 1;
            if (oilVar.a(zg7Var) == vo6Var) {
                return vo6Var;
            }
            ip7Var2 = ip7Var;
            zksVar = zksVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = zg7Var.h;
            oilVar = zg7Var.k;
            zksVar = zg7Var.j;
            ip7Var2 = zg7Var.i;
            hzg.W(obj);
        }
        try {
            if (!linkedHashSet.contains(new ulq(j))) {
                linkedHashSet.add(new ulq(j));
                zksVar.b = true;
            }
            Unit unit = Unit.a;
            oilVar.c(null);
            if (zksVar.b) {
                ip7Var2.invoke();
            }
            return Unit.a;
        } catch (Throwable th) {
            oilVar.c(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object i(long j, yk6 yk6Var) {
        ltf ltfVar;
        Object fctVar;
        if (yk6Var instanceof ltf) {
            ltfVar = (ltf) yk6Var;
            int i = ltfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ltfVar.j = i - Level.ALL_INT;
            } else {
                ltfVar = new ltf(this, yk6Var);
            }
        } else {
            ltfVar = new ltf(this, yk6Var);
        }
        Object objO = ltfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ltfVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objO);
                ect ectVar = gct.c;
                dfw dfwVarL0 = ((sfk) this.g).l0(a.c(new Long(j)), false);
                ltfVar.j = 1;
                objO = p45.o(dfwVarL0, k6l.SINGLE, ltfVar);
                if (objO == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objO);
            }
            objO.getClass();
            fctVar = a5i.e((b40) objO);
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            return null;
        }
        return fctVar;
    }

    public String j(double d) {
        Serializable serializableH = chj.H(((n030) this.i).k().isMetric() ? new xih(new n3l(d).e()) : new w3l(new n3l(d).b()), (Context) this.c, 1);
        ect ectVar = gct.c;
        if (serializableH instanceof fct) {
            serializableH = null;
        }
        String str = (String) serializableH;
        return str == null ? "" : str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r15 == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
    
        if (r15 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object k(defpackage.ctf r14, defpackage.yk6 r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof defpackage.mtf
            if (r0 == 0) goto L13
            r0 = r15
            mtf r0 = (defpackage.mtf) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            mtf r0 = new mtf
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r15)
            goto L84
        L2b:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            return r5
        L31:
            defpackage.hzg.W(r15)
            goto L59
        L35:
            defpackage.hzg.W(r15)
            if (r14 == 0) goto L8c
            boolean r15 = r14 instanceof defpackage.btf
            if (r15 == 0) goto L73
            java.lang.Object r15 = r13.d
            ti00 r15 = (defpackage.ti00) r15
            yh00 r6 = new yh00
            btf r14 = (defpackage.btf) r14
            long r7 = r14.a
            r11 = 0
            r12 = 30
            r9 = 0
            r10 = 0
            r6.<init>(r7, r9, r10, r11, r12)
            r0.j = r4
            java.lang.Object r15 = r15.b(r6, r0)
            if (r15 != r1) goto L59
            goto L83
        L59:
            xkz r15 = (defpackage.xkz) r15
            t60 r14 = defpackage.aij.O(r15)
            if (r14 != 0) goto L62
            return r5
        L62:
            frf r15 = new frf
            yhz r13 = r13.x(r14)
            java.time.ZoneId r14 = java.time.ZoneId.systemDefault()
            r14.getClass()
            r15.<init>(r13, r14)
            return r15
        L73:
            boolean r15 = r14 instanceof defpackage.atf
            if (r15 == 0) goto L8c
            atf r14 = (defpackage.atf) r14
            long r14 = r14.a
            r0.j = r3
            java.io.Serializable r15 = r13.d(r14, r0)
            if (r15 != r1) goto L84
        L83:
            return r1
        L84:
            java.time.ZoneId r15 = (java.time.ZoneId) r15
            frf r13 = new frf
            r13.<init>(r5, r15)
            return r13
        L8c:
            defpackage.k530.a()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl.k(ctf, yk6):java.lang.Object");
    }

    public pen m() {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 1:
                Resources resources = ((Context) obj).getResources();
                resources.getClass();
                String string = resources.getString(R.string.theres_an_issue_on_our_end);
                string.getClass();
                String string2 = resources.getString(R.string.working_on_a_fix);
                string2.getClass();
                int i = SyslogConstants.LOG_CLOCK;
                return new pen(R.drawable.illustration_denali_tent, string, string2, (String) null, 0.0f, 0.0f, i);
            default:
                Resources resources2 = ((Context) obj).getResources();
                resources2.getClass();
                String string3 = resources2.getString(R.string.theres_an_issue_on_our_end);
                string3.getClass();
                String string4 = resources2.getString(R.string.working_on_a_fix);
                string4.getClass();
                int i2 = SyslogConstants.LOG_CLOCK;
                return new pen(R.drawable.illustration_denali_tent, string3, string4, (String) null, 0.0f, 0.0f, i2);
        }
    }

    public pen n() {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 1:
                Context context = (Context) obj;
                String string = context.getString(R.string.feed_no_service_null_state_title);
                int i = SyslogConstants.LOG_CLOCK;
                return new pen(R.drawable.illustration_denali_tent, string, sh5.p(context, R.string.feed_no_service_null_state_message, string), (String) null, 0.0f, 0.0f, i);
            default:
                Context context2 = (Context) obj;
                String string2 = context2.getString(R.string.feed_no_service_null_state_title);
                int i2 = SyslogConstants.LOG_CLOCK;
                return new pen(R.drawable.illustration_denali_tent, string2, sh5.p(context2, R.string.feed_no_service_null_state_message, string2), (String) null, 0.0f, 0.0f, i2);
        }
    }

    public pen o() {
        Context context = (Context) this.d;
        String string = context.getString(R.string.connect_contacts_still_syncing_title);
        String strP = sh5.p(context, R.string.connect_contacts_still_syncing_message, string);
        String string2 = context.getString(R.string.connect_contacts_return_to_connect);
        string2.getClass();
        int i = SyslogConstants.LOG_ALERT;
        return new pen(R.drawable.illustration_denali_tent, string, strP, string2, 0.0f, 0.0f, i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public Object p(long j, yk6 yk6Var) {
        ru00 ru00Var;
        long j2;
        List<bci> lineSegments;
        long j3 = j;
        ofy ofyVar = (ofy) this.e;
        if (yk6Var instanceof ru00) {
            ru00Var = (ru00) yk6Var;
            int i = ru00Var.l;
            if ((i & Level.ALL_INT) != 0) {
                ru00Var.l = i - Level.ALL_INT;
            } else {
                ru00Var = new ru00(this, yk6Var);
            }
        } else {
            ru00Var = new ru00(this, yk6Var);
        }
        Object objC = ru00Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ru00Var.l;
        cuq cuqVar = null;
        if (i2 == 0) {
            hzg.W(objC);
            r30 r30Var = (r30) ((Map) this.k).get(new v30(j3));
            if (r30Var == null) {
                tfj.h(ofyVar.a(), "TripAssistantMapView", d6e.j(j3, "No verified map for trail ", ", so no route to draw"), null, null, null, 28);
                return puq.e;
            }
            j2 = r30Var.a;
            zfk zfkVar = (zfk) this.d;
            ru00Var.h = j3;
            ru00Var.i = j2;
            ru00Var.l = 1;
            objC = zfkVar.c(j2, ru00Var);
            if (objC == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j4 = ru00Var.i;
            long j5 = ru00Var.h;
            hzg.W(objC);
            j2 = j4;
            j3 = j5;
        }
        akk akkVar = (akk) objC;
        if (akkVar instanceof zjk) {
            xwt xwtVar = (xwt) CollectionsKt.firstOrNull(((zjk) akkVar).a.getRoutes());
            if (xwtVar != null && (lineSegments = xwtVar.getLineSegments()) != null) {
                Iterator<T> it = lineSegments.iterator();
                while (it.hasNext()) {
                    vtq polyline = ((bci) it.next()).getPolyline();
                    cuq polylineData = polyline != null ? polyline.toPolylineData() : null;
                    if (polylineData != null) {
                        cuqVar = polylineData;
                        break;
                    }
                }
            }
        } else if (!Intrinsics.f(akkVar, yjk.a)) {
            k530.a();
            return null;
        }
        if (cuqVar == null) {
            tfj tfjVarA = ofyVar.a();
            StringBuilder sbP = fbu.p(j3, "No route to draw for trail ", " on map ");
            sbP.append(j2);
            tfj.h(tfjVarA, "TripAssistantMapView", sbP.toString(), null, null, null, 28);
        }
        return cuqVar != null ? new puq(isg.G(cuqVar), false, null, null, 14) : puq.e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public Object q(long j, br7 br7Var, yk6 yk6Var) {
        jcv jcvVar;
        tfg tfgVar;
        Object value;
        e6x e6xVar = (e6x) this.g;
        at7 at7Var = (at7) this.c;
        if (yk6Var instanceof jcv) {
            jcvVar = (jcv) yk6Var;
            int i = jcvVar.l;
            if ((i & Level.ALL_INT) != 0) {
                jcvVar.l = i - Level.ALL_INT;
            } else {
                jcvVar = new jcv(this, yk6Var);
            }
        } else {
            jcvVar = new jcv(this, yk6Var);
        }
        Object obj = jcvVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jcvVar.l;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            tfg tfgVar2 = ((bfl) at7Var.o.getValue()).a;
            Iterator it = tfgVar2.b.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                }
                if (q0u.b(((r0u) it.next()).a, j)) {
                    break;
                }
                i3++;
            }
            if (i3 < 0) {
                return Boolean.FALSE;
            }
            fcv fcvVar = fcv.TO_NEXT;
            jcvVar.i = tfgVar2;
            jcvVar.h = j;
            jcvVar.l = 1;
            Object objF = at7Var.f(fcvVar, i3, br7Var, jcvVar);
            if (objF == vo6Var) {
                return vo6Var;
            }
            obj = objF;
            tfgVar = tfgVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = jcvVar.h;
            tfgVar = jcvVar.i;
            hzg.W(obj);
        }
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            Set set = (Set) e6xVar.getValue();
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, nuv.e(new q0u(j), (Set) value)));
            ((sa10) this.d).a(new pl7(this, tfgVar, set, b));
        }
        return bool;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object r(long j, yk6 yk6Var) {
        tk00 tk00Var;
        if (yk6Var instanceof tk00) {
            tk00Var = (tk00) yk6Var;
            int i = tk00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                tk00Var.j = i - Level.ALL_INT;
            } else {
                tk00Var = new tk00(this, yk6Var);
            }
        } else {
            tk00Var = new tk00(this, yk6Var);
        }
        Object objF = tk00Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tk00Var.j;
        if (i2 == 0) {
            hzg.W(objF);
            ze00 ze00Var = (ze00) this.f;
            Integer num = new Integer(8);
            tk00Var.j = 1;
            objF = ze00Var.f(j, num, tk00Var);
            if (objF == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objF);
        }
        pyi pyiVar = (pyi) objF;
        return pyiVar instanceof oyi ? isg.c0(CollectionsKt.F0(8, ((qd00) ((oyi) pyiVar).a).a)) : isg.H(new q9q[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public Object s(long j, long j2, yk6 yk6Var) {
        uk00 uk00Var;
        long j3;
        Throwable th;
        long j4;
        Object fctVar;
        hz0 hz0Var = ((lbd) this.j).a;
        if (yk6Var instanceof uk00) {
            uk00Var = (uk00) yk6Var;
            int i = uk00Var.l;
            if ((i & Level.ALL_INT) != 0) {
                uk00Var.l = i - Level.ALL_INT;
            } else {
                uk00Var = new uk00(this, yk6Var);
            }
        } else {
            uk00Var = new uk00(this, yk6Var);
        }
        Object objN = uk00Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = uk00Var.l;
        if (i2 == 0) {
            hzg.W(objN);
            String str = ((n030) this.g).k() == vok.Metric ? "m" : IntegerTokenConverter.CONVERTER_KEY;
            try {
                ect ectVar = gct.c;
                p5w p5wVar = (p5w) this.d;
                p5wVar.getClass();
                j3 = j;
                try {
                    rew rewVar = new rew(new q8k(j3, j2, p5wVar, str), (byte) 0);
                    uk00Var.i = this;
                    j3 = j;
                    uk00Var.h = j3;
                    uk00Var.l = 1;
                    objN = p45.n(rewVar, uk00Var);
                    if (objN == vo6Var) {
                        return vo6Var;
                    }
                    j4 = j3;
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                    j4 = j3;
                }
            } catch (Throwable th3) {
                th = th3;
                j3 = j;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j4 = uk00Var.h;
            this = uk00Var.i;
            try {
                hzg.W(objN);
            } catch (Throwable th4) {
                th = th4;
                j3 = j4;
                ect ectVar3 = gct.c;
                fctVar = new fct(th);
                j4 = j3;
            }
        }
        objN.getClass();
        w3w w3wVar = (w3w) objN;
        this.getClass();
        String displayText = w3wVar.getDisplayText();
        displayText.getClass();
        String pageUrl = w3wVar.getPageUrl();
        pageUrl.getClass();
        String imageUrl = w3wVar.getImageUrl();
        if (StringsKt.T(imageUrl)) {
            imageUrl = null;
        }
        if (imageUrl == null) {
            imageUrl = null;
        }
        fctVar = new v3w(displayText, pageUrl, imageUrl);
        ect ectVar4 = gct.c;
        boolean z = fctVar instanceof fct;
        if (!z) {
            hz0Var.b(new czv(null, ys0.Trail, Long.valueOf(j4)));
        }
        if (gct.b(fctVar) != null) {
            hz0Var.b(new bzv(null, ys0.Trail, Long.valueOf(j4)));
        }
        if (z) {
            return null;
        }
        return fctVar;
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        byte b = this.b;
        Object obj2 = this.e;
        switch (b) {
            case 3:
                ConnectSuggestionsFragment connectSuggestionsFragment = (ConnectSuggestionsFragment) obj;
                connectSuggestionsFragment.b = new j16((y) ((dor) this.g).get());
                ((q18) obj2).c();
                connectSuggestionsFragment.c = new jw5((dor) this.h, (byte) 0);
                connectSuggestionsFragment.e = (aqu) ((dor) this.k).get();
                break;
            default:
                ConnectSuggestionsFragment connectSuggestionsFragment2 = (ConnectSuggestionsFragment) obj;
                connectSuggestionsFragment2.b = new j16((y) ((dor) this.g).get());
                ((qy7) obj2).c();
                connectSuggestionsFragment2.c = new jw5((dor) this.h, (byte) 0);
                connectSuggestionsFragment2.e = (aqu) ((dor) this.k).get();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object u(long j, yk6 yk6Var) {
        vk00 vk00Var;
        if (yk6Var instanceof vk00) {
            vk00Var = (vk00) yk6Var;
            int i = vk00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                vk00Var.j = i - Level.ALL_INT;
            } else {
                vk00Var = new vk00(this, yk6Var);
            }
        } else {
            vk00Var = new vk00(this, yk6Var);
        }
        Object objB = vk00Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vk00Var.j;
        if (i2 == 0) {
            hzg.W(objB);
            ti00 ti00Var = (ti00) this.e;
            yh00 yh00Var = new yh00(j, oxe.TrailSourceUseCase, null, ci00.c, 12);
            vk00Var.j = 1;
            objB = ti00Var.b(yh00Var, vk00Var);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        return aij.O((xkz) objB);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object v(d40 d40Var, yk6 yk6Var) {
        ntf ntfVar;
        cuq polylineData;
        if (yk6Var instanceof ntf) {
            ntfVar = (ntf) yk6Var;
            int i = ntfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ntfVar.j = i - Level.ALL_INT;
            } else {
                ntfVar = new ntf(this, yk6Var);
            }
        } else {
            ntfVar = new ntf(this, yk6Var);
        }
        Object objC = ntfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ntfVar.j;
        if (i2 == 0) {
            hzg.W(objC);
            List listB0 = CollectionsKt.B0(d40Var.g, new lff((byte) 3));
            ArrayList arrayList = new ArrayList();
            Iterator it = listB0.iterator();
            while (it.hasNext()) {
                oz4.w(arrayList, CollectionsKt.B0(((p40) it.next()).f, new lff((byte) 4)));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                vtq vtqVar = ((i40) it2.next()).c;
                if (vtqVar == null || (polylineData = vtqVar.toPolylineData()) == null || polylineData.a.length < 2) {
                    polylineData = null;
                }
                if (polylineData != null) {
                    arrayList2.add(polylineData);
                }
            }
            if (!arrayList2.isEmpty()) {
                ov7 ov7Var = (ov7) this.h;
                it7 it7Var = new it7(390, 293);
                jt7 jt7Var = jt7.RoutePreview;
                ntfVar.j = 1;
                objC = ov7Var.c(arrayList2, it7Var, jt7Var, ntfVar);
                if (objC == vo6Var) {
                    return vo6Var;
                }
            }
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objC);
        yue yueVar = objC instanceof yue ? (yue) objC : null;
        if (yueVar != null) {
            return yueVar.a;
        }
        return null;
    }

    public void w(pz00 pz00Var) {
        Collection collectionJ;
        y1x y1xVar = (y1x) this.j;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        List list = pz00Var != null ? pz00Var.e : null;
        if (list == null) {
            list = y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, ((nz00) it.next()).d);
        }
        HashSet hashSet = new HashSet();
        ArrayList<oz00> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add(new v30(((oz00) obj).a.b))) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((oz00) obj2).a.d > 0) {
                arrayList3.add(obj2);
            }
        }
        int iA = rjk.a(jz4.q(10, arrayList3));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            y60 y60Var = ((oz00) it2.next()).a;
            linkedHashMap.put(new v30(y60Var.b), new r30(y60Var.d));
        }
        this.k = linkedHashMap;
        ArrayList arrayList4 = new ArrayList();
        for (oz00 oz00Var : arrayList2) {
            vie vieVar = oz00Var.n;
            ef00 ef00Var = vieVar == null ? null : new ef00(oz00Var.a.b, vieVar, oz00Var.e, ff00.Default, false, oz00Var.h, 40);
            if (ef00Var != null) {
                arrayList4.add(ef00Var);
            }
        }
        e6x e6xVar = (e6x) this.h;
        tfg tfgVarC0 = isg.c0(arrayList4);
        ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((gf00) it3.next()).b());
        }
        if (arrayList5.isEmpty()) {
            collectionJ = y9a.b;
        } else {
            ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
            Iterator it4 = arrayList5.iterator();
            while (it4.hasNext()) {
                arrayList6.add(Double.valueOf(((vie) it4.next()).b));
            }
            ArrayList arrayList7 = new ArrayList(jz4.q(10, arrayList5));
            Iterator it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                arrayList7.add(Double.valueOf(((vie) it5.next()).c));
            }
            double dMax = Math.max((CollectionsKt.i0(arrayList6) - CollectionsKt.m0(arrayList6)) * 0.15d, 0.005d);
            double dMax2 = Math.max((CollectionsKt.i0(arrayList7) - CollectionsKt.m0(arrayList7)) * 0.15d, 0.005d);
            double dI0 = CollectionsKt.i0(arrayList6) + dMax;
            if (dI0 > 90.0d) {
                dI0 = 90.0d;
            }
            double dM0 = CollectionsKt.m0(arrayList7) - dMax2;
            if (dM0 < -180.0d) {
                dM0 = -180.0d;
            }
            vie vieVar2 = new vie(dI0, dM0, (n3l) null);
            double dM1 = CollectionsKt.m0(arrayList6) - dMax;
            double d = dM1 < -90.0d ? -90.0d : dM1;
            double dI1 = CollectionsKt.i0(arrayList7) + dMax2;
            collectionJ = iz4.j(vieVar2, new vie(d, dI1 > 180.0d ? 180.0d : dI1, (n3l) null));
        }
        e6xVar.m(null, new su00(tfgVarC0, isg.c0(collectionJ)));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    public yhz x(t60 t60Var) {
        int i;
        String strB;
        m80 m80Var = t60Var.l;
        sf9 sf9VarN = wv7.N(m80Var.a.c);
        y60 y60Var = t60Var.f;
        long j = y60Var.b;
        Double dValueOf = Double.valueOf(m80Var.a.e);
        String str = t60Var.c.c;
        apy apyVar = new apy(j(m80Var.b.a));
        int i2 = itf.a[sf9VarN.ordinal()];
        if (i2 == 1) {
            i = R.string.easy;
        } else if (i2 == 2) {
            i = R.string.moderate;
        } else if (i2 == 3) {
            i = R.string.hard;
        } else {
            if (i2 != 4) {
                k530.a();
                return null;
            }
            i = R.string.trail_difficulty_strenuous;
        }
        bpy bpyVar = new bpy(i);
        String strZ = z(y60Var.b, beg.c);
        long j2 = y60Var.d;
        e6x e6xVar = (e6x) this.k;
        k60 k60Var = t60Var.b;
        if (k60Var == null || (strB = k60Var.e) == null) {
            strB = ((vu) this.f).b(t60Var.g.a);
        } else {
            if (StringsKt.T(strB)) {
                strB = null;
            }
            if (strB == null) {
                strB = ((vu) this.f).b(t60Var.g.a);
            }
        }
        return new yhz(j, dValueOf, str, apyVar, bpyVar, sf9VarN, strZ, false, j2, e6xVar, false, false, strB, 16384);
    }

    public void y(boolean z) {
        Object value;
        foq eoqVar;
        e6x e6xVar = (e6x) this.e;
        do {
            value = e6xVar.getValue();
            eoqVar = (foq) value;
            if (eoqVar instanceof eoq) {
                tfg tfgVar = ((eoq) eoqVar).a;
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                for (Object objA : tfgVar.b) {
                    if (objA instanceof inq) {
                        objA = inq.a((inq) objA, z);
                    }
                    arrayList.add(objA);
                }
                eoqVar = new eoq(isg.c0(arrayList));
            }
        } while (!e6xVar.k(value, eoqVar));
    }

    public String z(long j, leg legVar) {
        ri1 ri1Var = ri1.a;
        Context context = (Context) this.c;
        ri1Var.getClass();
        String strA = ri1.a(context);
        legVar.getClass();
        return new oeg(strA, d6e.j(j, "trails/", "/profile_photo"), legVar, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
    }

    public dl() {
        this.b = (byte) 11;
        this.c = new ArrayBlockingQueue(100);
        this.d = new LinkedHashMap();
        this.e = new HashMap();
        this.i = new HashSet(Arrays.asList("noop", "activeViewPingSent", "viewabilityChanged", "visibilityChanged"));
    }

    public dl(pp40 pp40Var, ScheduledExecutorService scheduledExecutorService, fz40 fz40Var, ci50 ci50Var, ht50 ht50Var) {
        this.b = HttpConstants.CR;
        this.h = new n660();
        this.i = new AtomicBoolean();
        this.c = pp40Var;
        this.d = scheduledExecutorService;
        this.e = fz40Var;
        this.f = ci50Var;
        this.g = ht50Var;
    }

    public dl(g1s g1sVar, c1t c1tVar, w7i w7iVar, Context context) {
        String string;
        pen penVarN;
        this.b = (byte) 7;
        c1tVar.getClass();
        context.getClass();
        this.c = c1tVar;
        this.d = context;
        t4x t4xVarA = i5w.a(2);
        rwj rwjVar = new rwj(g1sVar, (byte) 24);
        c6x c6xVar = g1sVar.b;
        y0t y0tVar = ((d1t) c6xVar.getValue()).b;
        y0t y0tVar2 = y0t.None;
        byte b = 0;
        byte b2 = 1;
        this.e = oo3.U(rwjVar, w7iVar, t4xVarA, Integer.valueOf(doy.c(y0tVar != y0tVar2)));
        this.f = oo3.U(new rwj(g1sVar, (byte) 25), w7iVar, i5w.a(2), Integer.valueOf(doy.c(((d1t) c6xVar.getValue()).b == y0tVar2)));
        this.g = oo3.U(new rwj(g1sVar, (byte) 26), w7iVar, i5w.a(2), Integer.valueOf(doy.c(((d1t) c6xVar.getValue()).c)));
        t4x t4xVarA2 = i5w.a(2);
        t0t t0tVar = new t0t(g1sVar, this, b);
        if (((d1t) c6xVar.getValue()).c) {
            string = context.getString(R.string.contact_settings_remove_synced_contacts_description);
        } else {
            string = context.getString(R.string.contact_settings_nothing_to_remove);
        }
        this.h = oo3.U(t0tVar, w7iVar, t4xVarA2, string);
        this.i = oo3.U(new rwj(g1sVar, (byte) 27), w7iVar, i5w.a(2), Boolean.valueOf(((d1t) c6xVar.getValue()).d));
        t4x t4xVarA3 = i5w.a(2);
        t0t t0tVar2 = new t0t(g1sVar, this, b2);
        int i = j0t.a[((d1t) c6xVar.getValue()).b.ordinal()];
        if (i != 1) {
            penVarN = i != 2 ? null : m();
        } else {
            penVarN = n();
        }
        this.j = oo3.U(t0tVar2, w7iVar, t4xVarA3, penVarN);
        this.k = new bis(this, (byte) 3);
    }

    public dl(el20 el20Var, aqu aquVar, cgg cggVar, fx7 fx7Var, s0o s0oVar, hn hnVar, wvh wvhVar, wvh wvhVar2, wvh wvhVar3) {
        this.b = (byte) 0;
        aquVar.getClass();
        cggVar.getClass();
        fx7Var.getClass();
        s0oVar.getClass();
        hnVar.getClass();
        wvhVar.getClass();
        wvhVar2.getClass();
        wvhVar3.getClass();
        this.c = el20Var;
        this.d = aquVar;
        this.e = cggVar;
        this.f = fx7Var;
        this.g = s0oVar;
        this.h = hnVar;
        this.i = wvhVar;
        this.j = wvhVar2;
        this.k = wvhVar3;
    }

    public dl(zp50 zp50Var, fp50 fp50Var, m150 m150Var, p150 p150Var, sn50 sn50Var, r050 r050Var, m250 m250Var, r150 r150Var, g450 g450Var) {
        this.b = (byte) 12;
        this.c = zp50Var;
        this.d = fp50Var;
        this.e = m150Var;
        this.f = p150Var;
        this.g = sn50Var;
        this.h = r050Var;
        this.i = m250Var;
        this.j = r150Var;
        this.k = g450Var;
    }

    public dl(dc8 dc8Var, dc8 dc8Var2, dc8 dc8Var3, dc8 dc8Var4, dc8 dc8Var5, dc8 dc8Var6, dc8 dc8Var7, xgt xgtVar, xzs xzsVar) {
        this.b = (byte) 6;
        dc8Var.getClass();
        dc8Var2.getClass();
        dc8Var3.getClass();
        dc8Var4.getClass();
        dc8Var5.getClass();
        dc8Var6.getClass();
        dc8Var7.getClass();
        xgtVar.getClass();
        xzsVar.getClass();
        this.c = dc8Var;
        this.d = dc8Var2;
        this.e = dc8Var3;
        this.f = dc8Var4;
        this.g = dc8Var5;
        this.h = dc8Var6;
        this.i = dc8Var7;
        this.j = xgtVar;
        this.k = xzsVar;
    }

    public dl(x66 x66Var, zfk zfkVar, ofy ofyVar) {
        this.b = (byte) 10;
        ofyVar.getClass();
        this.c = x66Var;
        this.d = zfkVar;
        this.e = ofyVar;
        e6x e6xVarO = al6.O(Boolean.FALSE);
        this.f = e6xVarO;
        this.g = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(su00.e);
        this.h = e6xVarO2;
        this.i = oo3.s(e6xVarO2);
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.k = aaaVar;
    }

    public dl(wpq wpqVar, vi viVar) {
        this.b = (byte) 2;
        wpqVar.getClass();
        this.c = wpqVar;
        this.d = viVar;
        e6x e6xVarO = al6.O(doq.a);
        this.e = e6xVarO;
        this.f = e6xVarO;
        this.g = new LinkedHashSet();
        this.h = uq50.f();
        this.i = new LinkedHashSet();
        this.j = uq50.f();
        this.k = al6.O(null);
    }

    public dl(at7 at7Var, sa10 sa10Var, phm phmVar, zdk zdkVar) {
        this.b = (byte) 8;
        at7Var.getClass();
        sa10Var.getClass();
        this.c = at7Var;
        this.d = sa10Var;
        this.e = phmVar;
        this.f = zdkVar;
        this.g = al6.O(jaa.b);
        e6x e6xVarO = al6.O(tcv.b);
        this.h = e6xVarO;
        this.i = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(adv.d);
        this.j = e6xVarO2;
        this.k = oo3.s(e6xVarO2);
    }

    public dl(Context context, ti00 ti00Var, s9 s9Var, vu vuVar, sfk sfkVar, ov7 ov7Var, n030 n030Var, pn3 pn3Var) {
        this.b = (byte) 5;
        ti00Var.getClass();
        s9Var.getClass();
        sfkVar.getClass();
        ov7Var.getClass();
        this.c = context;
        this.d = ti00Var;
        this.e = s9Var;
        this.f = vuVar;
        this.g = sfkVar;
        this.h = ov7Var;
        this.i = n030Var;
        this.j = pn3Var;
        this.k = al6.O(pm9.c);
    }

    public dl(Context context, p5w p5wVar, ti00 ti00Var, ze00 ze00Var, n030 n030Var, vua vuaVar, e89 e89Var, qf4 qf4Var, lbd lbdVar, io6 io6Var) {
        this.b = (byte) 9;
        p5wVar.getClass();
        ti00Var.getClass();
        ze00Var.getClass();
        e89Var.getClass();
        io6Var.getClass();
        this.c = context;
        this.d = p5wVar;
        this.e = ti00Var;
        this.f = ze00Var;
        this.g = n030Var;
        this.h = e89Var;
        this.i = qf4Var;
        this.j = lbdVar;
        this.k = io6Var;
    }

    public dl(p28 p28Var, qy7 qy7Var, sx5 sx5Var, ConnectSuggestionsFragment connectSuggestionsFragment) {
        this.b = (byte) 4;
        this.d = p28Var;
        this.e = qy7Var;
        this.c = connectSuggestionsFragment;
        byte b = 25;
        this.f = il9.b(new k28(p28Var, this, 1, b));
        this.g = il9.b(new k28(p28Var, this, 0, b));
        this.h = il9.b(new k28(p28Var, this, 2, b));
        this.i = gdw.a(new k28(p28Var, this, 5, b));
        this.j = gdw.a(new k28(p28Var, this, 4, b));
        this.k = gdw.a(new k28(p28Var, this, 3, b));
    }

    public dl(p28 p28Var, q18 q18Var, sx5 sx5Var, ConnectSuggestionsFragment connectSuggestionsFragment) {
        this.b = (byte) 3;
        this.d = p28Var;
        this.e = q18Var;
        this.c = connectSuggestionsFragment;
        byte b = 24;
        this.f = il9.b(new k28(p28Var, this, 1, b));
        this.g = il9.b(new k28(p28Var, this, 0, b));
        this.h = il9.b(new k28(p28Var, this, 2, b));
        this.i = gdw.a(new k28(p28Var, this, 5, b));
        this.j = gdw.a(new k28(p28Var, this, 4, b));
        this.k = gdw.a(new k28(p28Var, this, 3, b));
    }
}
