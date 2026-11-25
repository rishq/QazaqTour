package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import androidx.core.content.FileProvider;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.model.MapIdentifier;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zt9 implements i9e {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public zt9(wvh wvhVar) {
        this.b = (byte) 21;
        wvhVar.getClass();
        this.c = wvhVar;
        final byte b = 0;
        this.d = myh.b(new Function0(this) { // from class: y7s
            public final /* synthetic */ zt9 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                zt9 zt9Var = this.c;
                switch (b2) {
                    case 0:
                        return (ycd) ((wvh) zt9Var.c).get();
                    case 1:
                        Object obj = ((wvh) zt9Var.c).get();
                        obj.getClass();
                        return j740.v(new ycn((ycd) obj, (byte) 17));
                    case 2:
                        Object obj2 = ((wvh) zt9Var.c).get();
                        obj2.getClass();
                        return j740.v(new ycn((ycd) obj2, (byte) 14));
                    case 3:
                        Object obj3 = ((wvh) zt9Var.c).get();
                        obj3.getClass();
                        return j740.v(new ycn((ycd) obj3, (byte) 15));
                    default:
                        Object obj4 = ((wvh) zt9Var.c).get();
                        obj4.getClass();
                        return j740.v(new ycn((ycd) obj4, (byte) 16));
                }
            }
        });
        final byte b2 = 1;
        this.e = myh.b(new Function0(this) { // from class: y7s
            public final /* synthetic */ zt9 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                zt9 zt9Var = this.c;
                switch (b3) {
                    case 0:
                        return (ycd) ((wvh) zt9Var.c).get();
                    case 1:
                        Object obj = ((wvh) zt9Var.c).get();
                        obj.getClass();
                        return j740.v(new ycn((ycd) obj, (byte) 17));
                    case 2:
                        Object obj2 = ((wvh) zt9Var.c).get();
                        obj2.getClass();
                        return j740.v(new ycn((ycd) obj2, (byte) 14));
                    case 3:
                        Object obj3 = ((wvh) zt9Var.c).get();
                        obj3.getClass();
                        return j740.v(new ycn((ycd) obj3, (byte) 15));
                    default:
                        Object obj4 = ((wvh) zt9Var.c).get();
                        obj4.getClass();
                        return j740.v(new ycn((ycd) obj4, (byte) 16));
                }
            }
        });
        final byte b3 = 2;
        this.f = myh.b(new Function0(this) { // from class: y7s
            public final /* synthetic */ zt9 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                zt9 zt9Var = this.c;
                switch (b4) {
                    case 0:
                        return (ycd) ((wvh) zt9Var.c).get();
                    case 1:
                        Object obj = ((wvh) zt9Var.c).get();
                        obj.getClass();
                        return j740.v(new ycn((ycd) obj, (byte) 17));
                    case 2:
                        Object obj2 = ((wvh) zt9Var.c).get();
                        obj2.getClass();
                        return j740.v(new ycn((ycd) obj2, (byte) 14));
                    case 3:
                        Object obj3 = ((wvh) zt9Var.c).get();
                        obj3.getClass();
                        return j740.v(new ycn((ycd) obj3, (byte) 15));
                    default:
                        Object obj4 = ((wvh) zt9Var.c).get();
                        obj4.getClass();
                        return j740.v(new ycn((ycd) obj4, (byte) 16));
                }
            }
        });
        final byte b4 = 3;
        this.g = myh.b(new Function0(this) { // from class: y7s
            public final /* synthetic */ zt9 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                zt9 zt9Var = this.c;
                switch (b5) {
                    case 0:
                        return (ycd) ((wvh) zt9Var.c).get();
                    case 1:
                        Object obj = ((wvh) zt9Var.c).get();
                        obj.getClass();
                        return j740.v(new ycn((ycd) obj, (byte) 17));
                    case 2:
                        Object obj2 = ((wvh) zt9Var.c).get();
                        obj2.getClass();
                        return j740.v(new ycn((ycd) obj2, (byte) 14));
                    case 3:
                        Object obj3 = ((wvh) zt9Var.c).get();
                        obj3.getClass();
                        return j740.v(new ycn((ycd) obj3, (byte) 15));
                    default:
                        Object obj4 = ((wvh) zt9Var.c).get();
                        obj4.getClass();
                        return j740.v(new ycn((ycd) obj4, (byte) 16));
                }
            }
        });
        final byte b5 = 4;
        myh.b(new Function0(this) { // from class: y7s
            public final /* synthetic */ zt9 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b5;
                zt9 zt9Var = this.c;
                switch (b6) {
                    case 0:
                        return (ycd) ((wvh) zt9Var.c).get();
                    case 1:
                        Object obj = ((wvh) zt9Var.c).get();
                        obj.getClass();
                        return j740.v(new ycn((ycd) obj, (byte) 17));
                    case 2:
                        Object obj2 = ((wvh) zt9Var.c).get();
                        obj2.getClass();
                        return j740.v(new ycn((ycd) obj2, (byte) 14));
                    case 3:
                        Object obj3 = ((wvh) zt9Var.c).get();
                        obj3.getClass();
                        return j740.v(new ycn((ycd) obj3, (byte) 15));
                    default:
                        Object obj4 = ((wvh) zt9Var.c).get();
                        obj4.getClass();
                        return j740.v(new ycn((ycd) obj4, (byte) 16));
                }
            }
        });
    }

    public static Object N(zt9 zt9Var, Bitmap bitmap, et3 et3Var, lwx lwxVar) {
        return zt9Var.M(bitmap, et3Var, d6e.i(System.currentTimeMillis(), "qazaqtour_"), lwxVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (defpackage.ln1.K0(r11, r2, r0) == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object A(long r12, defpackage.yk6 r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof defpackage.jbp
            if (r0 == 0) goto L13
            r0 = r14
            jbp r0 = (defpackage.jbp) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            jbp r0 = new jbp
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            r9 = 0
            if (r2 == 0) goto L39
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r14)
            goto L6f
        L2b:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r11)
            r11 = 0
            return r11
        L32:
            long r12 = r0.h
            defpackage.hzg.W(r14)
            r6 = r11
            goto L55
        L39:
            defpackage.hzg.W(r14)
            java.lang.Object r14 = r11.f
            io6 r14 = (defpackage.io6) r14
            wc1 r5 = new wc1
            r10 = 10
            r6 = r11
            r7 = r12
            r5.<init>(r6, r7, r9, r10)
            r0.h = r7
            r0.k = r4
            java.lang.Object r14 = defpackage.ln1.K0(r14, r5, r0)
            if (r14 != r1) goto L54
            goto L6e
        L54:
            r12 = r7
        L55:
            php r14 = (defpackage.php) r14
            if (r14 == 0) goto L72
            java.lang.Object r11 = r6.g
            io6 r11 = (defpackage.io6) r11
            rhm r2 = new rhm
            r4 = 24
            r2.<init>(r6, r14, r9, r4)
            r0.h = r12
            r0.k = r3
            java.lang.Object r11 = defpackage.ln1.K0(r11, r2, r0)
            if (r11 != r1) goto L6f
        L6e:
            return r1
        L6f:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        L72:
            java.lang.Object r11 = r6.e
            ofy r11 = (defpackage.ofy) r11
            tfj r0 = r11.a()
            java.lang.String r11 = "Couldn't find a name for Park with ID "
            java.lang.String r14 = ", can't show remove alert"
            java.lang.String r2 = defpackage.d6e.j(r12, r11, r14)
            r5 = 0
            r6 = 28
            java.lang.String r1 = "ParkDownloadRemoveUseCase"
            r3 = 0
            r4 = 0
            defpackage.tfj.h(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt9.A(long, yk6):java.lang.Object");
    }

    public boolean B() {
        iqh iqhVar = (iqh) this.d;
        return w52.t((String) iqhVar.a.getValue(iqhVar, iqh.b[0]), (String[]) this.e);
    }

    public boolean C() {
        return ((AtomicLong) this.d).get() > 0;
    }

    public Object D(yk6 yk6Var) {
        Object obj = ((wvh) this.c).get();
        obj.getClass();
        return cn3.M((ycd) obj, yk6Var);
    }

    public void E(ch10 ch10Var) {
        y1x y1xVar = (y1x) this.e;
        y1x y1xVar2 = null;
        if (y1xVar != null) {
            cn3.x(y1xVar, "switching observers", null);
        }
        c6x c6xVar = ch10Var.i;
        this.e = c6xVar != null ? ln1.f0((mj6) this.g, null, null, new w8l((Object) c6xVar, (Object) this, (Continuation) y1xVar2, (byte) 5), 3) : null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Multi-variable type inference failed */
    public Object F(hfn hfnVar, String str, Function0 function0, Function0 function1, yk6 yk6Var) {
        bee beeVar;
        Object objZ;
        Function0 function2;
        Function0 function3;
        aa9 aa9Var = (aa9) this.g;
        if (yk6Var instanceof bee) {
            beeVar = (bee) yk6Var;
            int i = beeVar.l;
            if ((i & Level.ALL_INT) != 0) {
                beeVar.l = i - Level.ALL_INT;
            } else {
                beeVar = new bee(this, yk6Var);
            }
        } else {
            beeVar = new bee(this, yk6Var);
        }
        Object obj = beeVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = beeVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            if (hfnVar == null || str == null) {
                tfj.h((tfj) this.f, "GarminOAuthActions", "Garmin auth response missing requestToken or verifier", null, null, null, 28);
                aa9Var.c(iy5.Garmin, false);
                function1.invoke();
                return Unit.a;
            }
            zt9 zt9Var = (zt9) this.d;
            beeVar.h = (v4e) function0;
            beeVar.i = function1;
            beeVar.l = 1;
            objZ = zt9Var.z(hfnVar, str, beeVar);
            if (objZ == vo6Var) {
                return vo6Var;
            }
            function2 = function0;
            function3 = function1;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function3 = beeVar.i;
            Function0 function4 = (Function0) beeVar.h;
            hzg.W(obj);
            objZ = ((gct) obj).b;
            function2 = function4;
        }
        if (gct.b(objZ) == null) {
            aa9Var.b(iy5.Garmin, true, Boolean.FALSE);
            function2.invoke();
        } else {
            aa9Var.c(iy5.Garmin, false);
            function3.invoke();
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object G(yk6 yk6Var, Function0 function0, Function2 function2) {
        cee ceeVar;
        Object fctVar;
        if (yk6Var instanceof cee) {
            ceeVar = (cee) yk6Var;
            int i = ceeVar.l;
            if ((i & Level.ALL_INT) != 0) {
                ceeVar.l = i - Level.ALL_INT;
            } else {
                ceeVar = new cee(this, yk6Var);
            }
        } else {
            ceeVar = new cee(this, yk6Var);
        }
        Object objK0 = ceeVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ceeVar.l;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(objK0);
                ect ectVar = gct.c;
                io6 io6Var = (io6) this.e;
                q1d q1dVar = new q1d(this, continuation, (byte) 2);
                ceeVar.h = function2;
                ceeVar.i = function0;
                ceeVar.l = 1;
                objK0 = ln1.K0(io6Var, q1dVar, ceeVar);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                function0 = ceeVar.i;
                function2 = ceeVar.h;
                hzg.W(objK0);
            }
            fctVar = (Pair) objK0;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            Pair pair = (Pair) fctVar;
            hfn hfnVar = (hfn) pair.b;
            String str = (String) pair.c;
            str.getClass();
            hfnVar.getClass();
            function2.invoke(str, hfnVar);
        } else {
            tfj.k((tfj) this.f, "GarminOAuthActions", "Failed to initiate Garmin auth", thB, null, null, 24);
            function0.invoke();
        }
        return Unit.a;
    }

    public void H(nn3 nn3Var, igc igcVar) {
        nn3Var.getClass();
        igcVar.getClass();
        ((LinkedHashMap) this.g).put(nn3Var, igcVar);
    }

    public void I(f7i f7iVar, String str, boolean z, Map map) {
        String string;
        map.getClass();
        ufy ufyVar = (ufy) this.c;
        ufyVar.a("emb.clean_exit", "true");
        ufyVar.a("emb.terminated", "false");
        if (str != null) {
            ufyVar.a("emb.crash_id", str);
        }
        if (f7iVar != null && (string = f7iVar.toString()) != null) {
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = string.toLowerCase(locale);
            lowerCase.getClass();
            ufyVar.a("emb.session_end_type", lowerCase);
        }
        if (z) {
            Long l = (Long) ((q2e) this.d).invoke();
            if (l != null) {
                ufyVar.a("emb.startup_duration", String.valueOf(l.longValue()));
            }
            Integer num = (Integer) ((q2e) this.e).invoke();
            if (num != null) {
                ufyVar.a("emb.app.version_startup_counter", String.valueOf(num.intValue()));
            }
        }
        fej fejVar = (fej) this.f;
        kfj kfjVar = kfj.ERROR;
        fejVar.getClass();
        kfjVar.getClass();
        ufyVar.a("emb.error_log_count", String.valueOf(((zcj) sjk.c(kfjVar, fejVar.b)).b.get()));
        ai9 ai9Var = ((j7a) ((a3l) this.g)).h;
        if (ai9Var != null) {
            ufyVar.a("emb.disk_free_bytes", String.valueOf(ai9Var.b.longValue()));
        }
        fr4 fr4Var = ((j7a) ((a3l) this.g)).i;
        if (fr4Var != null) {
            Long l2 = fr4Var.a;
            if (l2 != null) {
                ufyVar.a("emb.clock_network_drift", String.valueOf(l2.longValue()));
            }
            Long l3 = fr4Var.b;
            if (l3 != null) {
                ufyVar.a("emb.clock_gnss_drift", String.valueOf(l3.longValue()));
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            ufyVar.a((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public void J(xsv xsvVar, f620 f620Var) {
        ufy ufyVar = (ufy) this.c;
        ufyVar.a("emb.cold_start", String.valueOf(xsvVar.e));
        String strName = xsvVar.d.name();
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = strName.toLowerCase(locale);
        lowerCase.getClass();
        ufyVar.a("emb.state", lowerCase);
        ufyVar.a("emb.clean_exit", "false");
        ufyVar.a("emb.terminated", "true");
        String lowerCase2 = xsvVar.f.toString().toLowerCase(locale);
        lowerCase2.getClass();
        ufyVar.a("emb.session_start_type", lowerCase2);
        ufyVar.a("emb.session_part_number", String.valueOf(xsvVar.h));
        if (f620Var == null) {
            ufyVar.a("emb.session_part_id", "");
            ufyVar.a("emb.user_session_id", "");
            return;
        }
        ufyVar.a("emb.session_part_id", xsvVar.a);
        ufyVar.a("emb.user_session_part_index", String.valueOf(xsvVar.g));
        for (Map.Entry entry : (cqj) f620Var.getAttributes().entrySet()) {
            ufyVar.a((String) entry.getKey(), entry.getValue().toString());
        }
    }

    public void K(mr4 mr4Var) {
        ln1.f0(mr4Var, null, null, new n0j(this, null, (byte) 25), 3);
    }

    public Object L(String str) {
        Object objRemove = ((LinkedHashMap) this.c).remove(str);
        ((LinkedHashMap) this.e).remove(str);
        ((LinkedHashMap) this.f).remove(str);
        return objRemove;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object M(Bitmap bitmap, et3 et3Var, String str, yk6 yk6Var) throws Throwable {
        ezv ezvVar;
        Object fctVar;
        Object objT;
        if (yk6Var instanceof ezv) {
            ezvVar = (ezv) yk6Var;
            int i = ezvVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ezvVar.j = i - Level.ALL_INT;
            } else {
                ezvVar = new ezv(this, yk6Var);
            }
        } else {
            ezvVar = new ezv(this, yk6Var);
        }
        Object obj = ezvVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ezvVar.j;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                ect ectVar = gct.c;
                xi50 xi50Var = (xi50) this.d;
                File fileA = ((ft3) this.c).a(et3Var.getDirectory());
                String extension = jwc.PNG.getExtension();
                str.getClass();
                extension.getClass();
                File file = new File(fileA, str + "." + extension);
                ezvVar.j = 1;
                objT = xi50Var.t(bitmap, file, ezvVar);
                if (objT == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                objT = ((gct) obj).b;
            }
            hzg.W(objT);
            fctVar = (Uri) objT;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null || !(thB instanceof CancellationException)) {
            return fctVar;
        }
        throw thB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0094, code lost:
    
        if (r8 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object O(android.graphics.Bitmap r9, defpackage.et3 r10, defpackage.yk6 r11) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.fzv
            if (r0 == 0) goto L13
            r0 = r11
            fzv r0 = (defpackage.fzv) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            fzv r0 = new fzv
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L43
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2f
            defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L9f
            gct r11 = (defpackage.gct) r11     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r8 = r11.b     // Catch: java.lang.Throwable -> L9f
            goto L97
        L2f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r5
        L35:
            java.lang.String r8 = r0.i
            zt9 r9 = r0.h
            defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L9f
            gct r11 = (defpackage.gct) r11     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r10 = r11.b     // Catch: java.lang.Throwable -> L9f
            r11 = r8
            r8 = r9
            goto L67
        L43:
            defpackage.hzg.W(r11)
            ect r11 = defpackage.gct.c     // Catch: java.lang.Throwable -> L9f
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L9f
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9f
            java.lang.String r2 = "qazaqtour_"
            r11.<init>(r2)     // Catch: java.lang.Throwable -> L9f
            r11.append(r6)     // Catch: java.lang.Throwable -> L9f
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L9f
            r0.h = r8     // Catch: java.lang.Throwable -> L9f
            r0.i = r11     // Catch: java.lang.Throwable -> L9f
            r0.l = r4     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r10 = r8.M(r9, r10, r11, r0)     // Catch: java.lang.Throwable -> L9f
            if (r10 != r1) goto L67
            goto L96
        L67:
            defpackage.hzg.W(r10)     // Catch: java.lang.Throwable -> L9f
            android.net.Uri r10 = (android.net.Uri) r10     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r8 = r8.e     // Catch: java.lang.Throwable -> L9f
            ko40 r8 = (defpackage.ko40) r8     // Catch: java.lang.Throwable -> L9f
            jwc r9 = defpackage.jwc.PNG     // Catch: java.lang.Throwable -> L9f
            java.lang.String r2 = r9.getExtension()     // Catch: java.lang.Throwable -> L9f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9f
            r4.<init>()     // Catch: java.lang.Throwable -> L9f
            r4.append(r11)     // Catch: java.lang.Throwable -> L9f
            java.lang.String r11 = "."
            r4.append(r11)     // Catch: java.lang.Throwable -> L9f
            r4.append(r2)     // Catch: java.lang.Throwable -> L9f
            java.lang.String r11 = r4.toString()     // Catch: java.lang.Throwable -> L9f
            r0.h = r5     // Catch: java.lang.Throwable -> L9f
            r0.i = r5     // Catch: java.lang.Throwable -> L9f
            r0.l = r3     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r8 = r8.k(r10, r11, r9, r0)     // Catch: java.lang.Throwable -> L9f
            if (r8 != r1) goto L97
        L96:
            return r1
        L97:
            defpackage.hzg.W(r8)     // Catch: java.lang.Throwable -> L9f
            kotlin.Unit r8 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L9f
            ect r9 = defpackage.gct.c     // Catch: java.lang.Throwable -> L9f
            goto La8
        L9f:
            r8 = move-exception
            ect r9 = defpackage.gct.c
            fct r9 = new fct
            r9.<init>(r8)
            r8 = r9
        La8:
            java.lang.Throwable r9 = defpackage.gct.b(r8)
            if (r9 == 0) goto Lb4
            boolean r10 = r9 instanceof java.util.concurrent.CancellationException
            if (r10 != 0) goto Lb3
            goto Lb4
        Lb3:
            throw r9
        Lb4:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt9.O(android.graphics.Bitmap, et3, yk6):java.lang.Object");
    }

    public void P(Object obj, String str) {
        str.getClass();
        ((LinkedHashMap) this.c).put(str, obj);
        vhl vhlVar = (vhl) ((LinkedHashMap) this.e).get(str);
        if (vhlVar != null) {
            ((e6x) vhlVar).l(obj);
        }
        vhl vhlVar2 = (vhl) ((LinkedHashMap) this.f).get(str);
        if (vhlVar2 != null) {
            ((e6x) vhlVar2).l(obj);
        }
    }

    public void Q(String str) {
        this.g = str;
    }

    public void R(String str) {
        Unit unit;
        str.getClass();
        synchronized (this.d) {
            try {
                ((t5x) this.c).b = str;
                xh xhVar = (xh) this.e;
                if (xhVar != null) {
                    xhVar.G(new lag(xhVar.x().a, str), qag.Updated);
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    this.g = new pag(str);
                }
                Unit unit2 = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void S(String str, upu upuVar) {
        str.getClass();
        ((LinkedHashMap) this.d).put(str, upuVar);
    }

    public void T(String str) {
        Unit unit;
        synchronized (this.d) {
            try {
                ((t5x) this.c).a = str;
                xh xhVar = (xh) this.e;
                if (xhVar != null) {
                    lag lagVarX = xhVar.x();
                    String str2 = lagVarX.a;
                    xhVar.G(new lag(str, lagVarX.b), qag.Updated);
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    this.f = new pag(str);
                }
                Unit unit2 = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    @Override // defpackage.i9e
    public Object a(boolean z, String str, String str2, yk6 yk6Var) {
        m1p m1pVar;
        String str3;
        String str4;
        w7e w7eVar;
        zae zaeVar = (zae) this.d;
        ofy ofyVar = (ofy) ((xme) this.e).d;
        if (yk6Var instanceof m1p) {
            m1pVar = (m1p) yk6Var;
            int i = m1pVar.k;
            if ((i & Level.ALL_INT) != 0) {
                m1pVar.k = i - Level.ALL_INT;
            } else {
                m1pVar = new m1p(this, yk6Var);
            }
        } else {
            m1pVar = new m1p(this, yk6Var);
        }
        m1p m1pVar2 = m1pVar;
        Object objD = m1pVar2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = m1pVar2.k;
        String str5 = null;
        if (i2 == 0) {
            hzg.W(objD);
            if (z) {
                str3 = null;
                str4 = null;
                str5 = (String) this.c;
            } else {
                str3 = str;
                str4 = str2;
            }
            String str6 = zaeVar.a;
            str6.getClass();
            w7e w7eVar2 = new w7e("gallery_section_" + str6 + "_fetch");
            ofyVar.f(w7eVar2);
            kae kaeVar = (kae) this.f;
            doj dojVar = (doj) this.g;
            Integer num = new Integer(20);
            m1pVar2.h = w7eVar2;
            m1pVar2.k = 1;
            objD = kaeVar.d(dojVar, str5, str3, str4, num, zaeVar, m1pVar2);
            if (objD == vo6Var) {
                return vo6Var;
            }
            w7eVar = w7eVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w7eVar = m1pVar2.h;
            hzg.W(objD);
        }
        ofyVar.c(w7eVar);
        return objD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a5, code lost:
    
        if (defpackage.p9q.L(r8, r2, r11, new defpackage.xb8((byte) 17), r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(long r9, defpackage.yk6 r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.mrm
            if (r0 == 0) goto L13
            r0 = r11
            mrm r0 = (defpackage.mrm) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            mrm r0 = new mrm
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
            java.io.Serializable r11 = r8.p(r4, r0)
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
            java.lang.String r4 = "navigator_recent_trails_viewed_map_key"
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt9.b(long, yk6):java.lang.Object");
    }

    public void c(xh xhVar) {
        synchronized (this.d) {
            try {
                this.e = xhVar;
                lag lagVarX = xhVar.x();
                pag pagVar = (pag) this.f;
                Object obj = lagVarX.a;
                if (pagVar != null) {
                    obj = pagVar.a;
                }
                String str = (String) obj;
                pag pagVar2 = (pag) this.g;
                Object obj2 = lagVarX.b;
                if (pagVar2 != null) {
                    obj2 = pagVar2.a;
                }
                String str2 = (String) obj2;
                ((t5x) this.c).a = str;
                ((t5x) this.c).b = str2;
                String str3 = xhVar.x().a;
                xhVar.G(new lag(str, str2), qag.Updated);
                this.f = null;
                this.g = null;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public jgc d() {
        return new jgc((LinkedHashMap) this.g);
    }

    public void e(k34 k34Var, k34 k34Var2, otx otxVar, otx otxVar2, Map.Entry entry) {
        otx otxVar3 = (otx) entry.getValue();
        chj.D("DualSurfaceProcessorNode", "     -> outputEdge = " + otxVar3);
        hv2 hv2Var = new hv2(otxVar.g.a, ((us2) entry.getKey()).a.d, otxVar.c ? k34Var : null, ((us2) entry.getKey()).a.f, ((us2) entry.getKey()).a.g);
        hv2 hv2Var2 = new hv2(otxVar2.g.a, ((us2) entry.getKey()).b.d, otxVar2.c ? k34Var2 : null, ((us2) entry.getKey()).b.f, ((us2) entry.getKey()).b.g);
        int i = ((us2) entry.getKey()).a.c;
        otxVar3.getClass();
        egj.R();
        otxVar3.a();
        oo3.D("Consumer can only be linked once.", !otxVar3.j);
        otxVar3.j = true;
        ntx ntxVar = otxVar3.l;
        ed4 ed4VarC0 = k4q.c0(ntxVar.c(), new mtx(otxVar3, ntxVar, i, hv2Var, hv2Var2), doj.D());
        ed4VarC0.k(new b6e(ed4VarC0, new tb60((Object) this, (Object) otxVar3, (byte) 28), (byte) 0), doj.D());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object f(String str, et3 et3Var, String str2, jwc jwcVar, yk6 yk6Var) {
        dzv dzvVar;
        Object objA;
        if (yk6Var instanceof dzv) {
            dzvVar = (dzv) yk6Var;
            int i = dzvVar.j;
            if ((i & Level.ALL_INT) != 0) {
                dzvVar.j = i - Level.ALL_INT;
            } else {
                dzvVar = new dzv(this, yk6Var);
            }
        } else {
            dzvVar = new dzv(this, yk6Var);
        }
        Object obj = dzvVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dzvVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            lbg lbgVar = (lbg) this.f;
            File fileA = ((ft3) this.c).a(et3Var.getDirectory());
            String extension = jwcVar.getExtension();
            str2.getClass();
            extension.getClass();
            File file = new File(fileA, d6e.B(str2, ".", extension));
            dzvVar.j = 1;
            objA = lbgVar.a(dzvVar, file, str);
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
        if (thB != null) {
            return new fct(thB);
        }
        return FileProvider.c((Context) this.g, "com.qazaqtour.qazaqtour.provider", (File) objA);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0122 A[Catch: all -> 0x01ef, TRY_LEAVE, TryCatch #6 {all -> 0x01ef, blocks: (B:31:0x011c, B:33:0x0122), top: B:78:0x011c }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0198  */
    /* JADX WARN: Code duplicated, block: B:46:0x01af A[Catch: all -> 0x01aa, TryCatch #2 {all -> 0x01aa, blocks: (B:40:0x019f, B:42:0x01a5, B:50:0x01db, B:46:0x01af, B:48:0x01b3, B:49:0x01ba), top: B:70:0x019f }] */
    /* JADX WARN: Code duplicated, block: B:48:0x01b3 A[Catch: all -> 0x01aa, TryCatch #2 {all -> 0x01aa, blocks: (B:40:0x019f, B:42:0x01a5, B:50:0x01db, B:46:0x01af, B:48:0x01b3, B:49:0x01ba), top: B:70:0x019f }] */
    /* JADX WARN: Code duplicated, block: B:49:0x01ba A[Catch: all -> 0x01aa, TryCatch #2 {all -> 0x01aa, blocks: (B:40:0x019f, B:42:0x01a5, B:50:0x01db, B:46:0x01af, B:48:0x01b3, B:49:0x01ba), top: B:70:0x019f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Path cross not found for [B:10:0x002d, B:24:0x0093], limit reached: 81 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0198 -> B:70:0x019f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object g(defpackage.laz r20, java.util.ArrayList r21, defpackage.kpc r22, defpackage.oxe r23, defpackage.yk6 r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt9.g(laz, java.util.ArrayList, kpc, oxe, yk6):java.lang.Object");
    }

    public Object h(String str) {
        Object value;
        try {
            vhl vhlVar = (vhl) ((LinkedHashMap) this.f).get(str);
            if (vhlVar != null && (value = ((e6x) vhlVar).getValue()) != null) {
                return value;
            }
            return ((LinkedHashMap) this.c).get(str);
        } catch (ClassCastException unused) {
            L(str);
            return null;
        }
    }

    public nn3 i() {
        return (nn3) this.c;
    }

    public nn3 j() {
        return (nn3) this.d;
    }

    public Long k() {
        Object value = ((g1s) this.g).b.getValue();
        pal palVar = value instanceof pal ? (pal) value : null;
        if (palVar != null) {
            return Long.valueOf(palVar.b);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x006d  */
    /* JADX WARN: Code duplicated, block: B:16:0x008b  */
    /* JADX WARN: Code duplicated, block: B:6:0x0030  */
    public t23 l(MapIdentifier mapIdentifier, a4e a4eVar) {
        ycd gv6Var;
        ycd gv6Var2;
        ycd gv6Var3;
        wn7 wn7Var = new wn7(p45.G(cn1.i(((jb6) this.c).b(mapIdentifier)), (io6) this.f), (byte) 28);
        Long trailRemoteId = mapIdentifier.getTrailRemoteId();
        byte b = 2;
        if (trailRemoteId != null) {
            gv6Var = ((ybp) this.d).h(trailRemoteId.longValue());
            if (gv6Var == null) {
                gv6Var = new gv6(j9p.a, b);
            }
        } else {
            gv6Var = new gv6(j9p.a, b);
        }
        Long trailRemoteId2 = mapIdentifier.getTrailRemoteId();
        byte b2 = 1;
        if (trailRemoteId2 != null) {
            long jLongValue = trailRemoteId2.longValue();
            vhi vhiVar = (vhi) this.e;
            lc8 lc8Var = (lc8) vhiVar.d;
            gv6Var2 = p45.G(new f22(mwr.F(lc8Var.a, true, new String[]{"table_join_area_download_request_trails", "table_area_download_request"}, new ic8(jLongValue, lc8Var, (byte) 0)), vhiVar, b2), (io6) vhiVar.f);
            if (gv6Var2 == null) {
                gv6Var2 = new gv6(y9a.b, b);
            }
        } else {
            gv6Var2 = new gv6(y9a.b, b);
        }
        Long trailRemoteId3 = mapIdentifier.getTrailRemoteId();
        if (trailRemoteId3 != null) {
            gv6Var3 = ((cmw) ((slw) this.g)).f(trailRemoteId3.longValue());
            if (gv6Var3 == null) {
                gv6Var3 = new gv6(Boolean.FALSE, b);
            }
        } else {
            gv6Var3 = new gv6(Boolean.FALSE, b);
        }
        return ut3.f0(wn7Var, gv6Var, gv6Var2, gv6Var3, new l6b(a4eVar, null, b2));
    }

    public LinkedHashMap m() {
        return (LinkedHashMap) this.f;
    }

    public vhl n(String str) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.f;
        Object objO = linkedHashMap2.get(str);
        if (objO == null) {
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, null);
            }
            objO = al6.O(linkedHashMap.get(str));
            linkedHashMap2.put(str, objO);
        }
        return (vhl) objO;
    }

    public nn3 o() {
        return (nn3) this.f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Serializable p(long j, yk6 yk6Var) {
        nrm nrmVar;
        Exception exc;
        Object obj;
        d0r d0rVar;
        if (yk6Var instanceof nrm) {
            nrmVar = (nrm) yk6Var;
            int i = nrmVar.m;
            if ((i & Level.ALL_INT) != 0) {
                nrmVar.m = i - Level.ALL_INT;
            } else {
                nrmVar = new nrm(this, yk6Var);
            }
        } else {
            nrmVar = new nrm(this, yk6Var);
        }
        Object objM = nrmVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nrmVar.m;
        Object objB = null;
        if (i2 == 0) {
            hzg.W(objM);
            k98 k98Var = (k98) this.d;
            d0r d0rVar2 = new d0r("navigator_recent_trails_viewed_map_key");
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            try {
                ycd data = k98Var.getData();
                nrmVar.i = d0rVar2;
                nrmVar.j = aaaVar;
                nrmVar.h = j;
                nrmVar.m = 1;
                objM = cn3.M(data, nrmVar);
                if (objM == vo6Var) {
                    return vo6Var;
                }
                d0rVar = d0rVar2;
                obj = aaaVar;
            } catch (Exception e) {
                exc = e;
                obj = aaaVar;
                tfj.k(((ofy) this.e).a(), "NavigatorTrailTrackingRepository", "Error reading recent trails viewed map from Datastore", exc, null, null, 24);
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = nrmVar.h;
            obj = nrmVar.j;
            d0rVar = nrmVar.i;
            try {
                hzg.W(objM);
            } catch (Exception e2) {
                exc = e2;
                tfj.k(((ofy) this.e).a(), "NavigatorTrailTrackingRepository", "Error reading recent trails viewed map from Datastore", exc, null, null, 24);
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

    public eol q() {
        return (eol) this.g;
    }

    public nn3 r() {
        return (nn3) this.e;
    }

    public g1s s(String str) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.e;
        Object objO = linkedHashMap2.get(str);
        if (objO == null) {
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, null);
            }
            objO = al6.O(linkedHashMap.get(str));
            linkedHashMap2.put(str, objO);
        }
        return oo3.s((vhl) objO);
    }

    public ycd t() {
        Object value = ((v2y) this.d).getValue();
        value.getClass();
        return (ycd) value;
    }

    public String toString() {
        switch (this.b) {
            case 11:
                StringBuilder sb = new StringBuilder("KmVersionRequirement(kind=");
                vkh vkhVar = (vkh) this.c;
                if (vkhVar == null) {
                    Intrinsics.l("kind");
                    throw null;
                }
                sb.append(vkhVar);
                sb.append(", level=");
                ukh ukhVar = (ukh) this.d;
                if (ukhVar == null) {
                    Intrinsics.l("level");
                    throw null;
                }
                sb.append(ukhVar);
                sb.append(", version=");
                tkh tkhVar = (tkh) this.g;
                if (tkhVar == null) {
                    Intrinsics.l("version");
                    throw null;
                }
                sb.append(tkhVar);
                sb.append(", errorCode=");
                sb.append((Integer) this.e);
                sb.append(", message=");
                return u.o(sb, (String) this.f, CoreConstants.RIGHT_PARENTHESIS_CHAR);
            default:
                return super.toString();
        }
    }

    public ycd u() {
        return (ycd) ((v2y) this.e).getValue();
    }

    public long v() {
        return ((Number) ((v2y) this.f).getValue()).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        if (r0.b(true, r1) == r2) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object w(defpackage.mx0 r8, defpackage.yk6 r9) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.c
            dg10 r0 = (defpackage.dg10) r0
            boolean r1 = r9 instanceof defpackage.w7t
            if (r1 == 0) goto L17
            r1 = r9
            w7t r1 = (defpackage.w7t) r1
            int r2 = r1.k
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.k = r2
            goto L1c
        L17:
            w7t r1 = new w7t
            r1.<init>(r7, r9)
        L1c:
            java.lang.Object r9 = r1.i
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            int r3 = r1.k
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L3d
            if (r3 == r6) goto L37
            if (r3 != r5) goto L31
            mx0 r8 = r1.h
            defpackage.hzg.W(r9)
            goto L67
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r4
        L37:
            mx0 r8 = r1.h
            defpackage.hzg.W(r9)
            goto L4e
        L3d:
            defpackage.hzg.W(r9)
            r1.h = r8
            r1.k = r6
            r7.v()
            java.lang.Object r9 = r0.a(r1)
            if (r9 != r2) goto L4e
            goto L66
        L4e:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L59
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L59:
            r7.v()
            r1.h = r8
            r1.k = r5
            java.lang.Object r9 = r0.b(r6, r1)
            if (r9 != r2) goto L67
        L66:
            return r2
        L67:
            java.lang.Object r9 = r7.e
            aqr r9 = (defpackage.aqr) r9
            r9.a(r8)
            java.lang.Object r7 = r7.g
            e6x r7 = (defpackage.e6x) r7
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.getClass()
            r7.m(r4, r8)
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt9.w(mx0, yk6):java.lang.Object");
    }

    public Object x(yk6 yk6Var) {
        return ln1.K0((io6) this.f, new h2f(this, null, (byte) 16), yk6Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        if (r0.b(true, r1) == r2) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object y(defpackage.w5a r8, defpackage.yk6 r9) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.c
            dg10 r0 = (defpackage.dg10) r0
            boolean r1 = r9 instanceof defpackage.x7t
            if (r1 == 0) goto L17
            r1 = r9
            x7t r1 = (defpackage.x7t) r1
            int r2 = r1.k
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.k = r2
            goto L1c
        L17:
            x7t r1 = new x7t
            r1.<init>(r7, r9)
        L1c:
            java.lang.Object r9 = r1.i
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            int r3 = r1.k
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L3d
            if (r3 == r6) goto L37
            if (r3 != r5) goto L31
            w5a r8 = r1.h
            defpackage.hzg.W(r9)
            goto L67
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r4
        L37:
            w5a r8 = r1.h
            defpackage.hzg.W(r9)
            goto L4e
        L3d:
            defpackage.hzg.W(r9)
            r1.h = r8
            r1.k = r6
            r7.v()
            java.lang.Object r9 = r0.a(r1)
            if (r9 != r2) goto L4e
            goto L66
        L4e:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L59
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L59:
            r7.v()
            r1.h = r8
            r1.k = r5
            java.lang.Object r9 = r0.b(r6, r1)
            if (r9 != r2) goto L67
        L66:
            return r2
        L67:
            java.lang.Object r9 = r7.e
            aqr r9 = (defpackage.aqr) r9
            r9.getClass()
            r8.getClass()
            hz0 r0 = r9.a
            qh0 r8 = r8.getAnalyticsEnum()
            ype r9 = r9.b
            android.content.Context r9 = r9.a
            boolean r9 = defpackage.nh60.p(r9)
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat
            java.lang.String r2 = "yyyy-MM-dd'T'HH:mm:ss'Z'"
            java.util.Locale r3 = java.util.Locale.US
            r1.<init>(r2, r3)
            java.lang.String r2 = "UTC"
            java.util.TimeZone r2 = java.util.TimeZone.getTimeZone(r2)
            r1.setTimeZone(r2)
            java.util.Date r2 = new java.util.Date
            r2.<init>()
            java.lang.String r1 = r1.format(r2)
            r1.getClass()
            e5a r2 = new e5a
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            r2.<init>(r9, r8, r1)
            r0.b(r2)
            java.lang.Object r7 = r7.g
            e6x r7 = (defpackage.e6x) r7
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.getClass()
            r7.m(r4, r8)
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt9.y(w5a, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object z(hfn hfnVar, String str, yk6 yk6Var) {
        wtv wtvVar;
        if (yk6Var instanceof wtv) {
            wtvVar = (wtv) yk6Var;
            int i = wtvVar.j;
            if ((i & Level.ALL_INT) != 0) {
                wtvVar.j = i - Level.ALL_INT;
            } else {
                wtvVar = new wtv(this, yk6Var);
            }
        } else {
            wtvVar = new wtv(this, yk6Var);
        }
        Object objK0 = wtvVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wtvVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            io6 io6Var = (io6) this.d;
            yz0 yz0Var = new yz0(this, hfnVar, str, null, (byte) 28);
            wtvVar.j = 1;
            objK0 = ln1.K0(io6Var, yz0Var, wtvVar);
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

    public zt9(zdk zdkVar, urd urdVar, g4y g4yVar) {
        this.b = (byte) 17;
        g4yVar.getClass();
        this.c = zdkVar;
        this.d = urdVar;
        this.e = g4yVar;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.f = aaaVar;
    }

    public zt9(hm2 hm2Var, ov9 ov9Var, tab tabVar, vs5 vs5Var, p9b p9bVar) {
        this.b = HttpConstants.CR;
        hm2Var.getClass();
        this.c = hm2Var;
        this.d = ov9Var;
        this.e = tabVar;
        this.f = vs5Var;
        this.g = p9bVar;
    }

    public zt9(ft3 ft3Var, xi50 xi50Var, ko40 ko40Var, lbg lbgVar, Context context) {
        this.b = (byte) 29;
        ft3Var.getClass();
        lbgVar.getClass();
        context.getClass();
        this.c = ft3Var;
        this.d = xi50Var;
        this.e = ko40Var;
        this.f = lbgVar;
        this.g = context;
    }

    public zt9(gvi gviVar, s0o s0oVar, ysi ysiVar, to6 to6Var, ofy ofyVar) {
        this.b = (byte) 12;
        gviVar.getClass();
        s0oVar.getClass();
        ysiVar.getClass();
        to6Var.getClass();
        ofyVar.getClass();
        this.c = gviVar;
        this.d = s0oVar;
        this.e = ysiVar;
        this.f = to6Var;
        this.g = ofyVar;
    }

    public zt9(dg10 dg10Var, s9 s9Var, aqr aqrVar) {
        this.b = (byte) 23;
        s9Var.getClass();
        aqrVar.getClass();
        this.c = dg10Var;
        this.d = s9Var;
        this.e = aqrVar;
        this.f = myh.b(new w8r(this, (byte) 17));
        this.g = al6.O(Boolean.FALSE);
    }

    public zt9(ede edeVar, io6 io6Var, wde wdeVar, dfn dfnVar, ofy ofyVar) {
        this.b = (byte) 28;
        edeVar.getClass();
        io6Var.getClass();
        wdeVar.getClass();
        ofyVar.getClass();
        this.c = edeVar;
        this.d = io6Var;
        this.e = wdeVar;
        this.f = dfnVar;
        this.g = ofyVar;
    }

    public zt9(ybp ybpVar, ws00 ws00Var, ofy ofyVar, io6 io6Var, io6 io6Var2) {
        this.b = (byte) 19;
        ybpVar.getClass();
        ws00Var.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        io6Var2.getClass();
        this.c = ybpVar;
        this.d = ws00Var;
        this.e = ofyVar;
        this.f = io6Var;
        this.g = io6Var2;
    }

    public zt9(ufy ufyVar, q2e q2eVar, q2e q2eVar2, fej fejVar, a3l a3lVar) {
        this.b = (byte) 27;
        ufyVar.getClass();
        fejVar.getClass();
        a3lVar.getClass();
        this.c = ufyVar;
        this.d = q2eVar;
        this.e = q2eVar2;
        this.f = fejVar;
        this.g = a3lVar;
    }

    public zt9(n6g n6gVar, iqh iqhVar, String[] strArr, io6 io6Var, ofy ofyVar) {
        this.b = (byte) 10;
        n6gVar.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        this.c = n6gVar;
        this.d = iqhVar;
        this.e = strArr;
        this.f = io6Var;
        this.g = ofyVar;
    }

    public zt9(dfn dfnVar, zt9 zt9Var, io6 io6Var, tfj tfjVar, aa9 aa9Var) {
        this.b = (byte) 6;
        io6Var.getClass();
        tfjVar.getClass();
        this.c = dfnVar;
        this.d = zt9Var;
        this.e = io6Var;
        this.f = tfjVar;
        this.g = aa9Var;
    }

    public zt9(Context context, g8a g8aVar, a5x a5xVar) {
        this.b = (byte) 2;
        context.getClass();
        g8aVar.getClass();
        this.c = context;
        this.d = g8aVar;
        this.e = a5xVar;
        this.f = myh.b(new c8a(this, (byte) 0));
        this.g = myh.b(new c8a(this, (byte) 1));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zt9(byte b) {
        this.b = b;
        switch (b) {
            case 11:
                break;
            case 24:
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                this(aaaVar);
                break;
            default:
                this.c = nn3.QA;
                this.d = nn3.QAProd;
                this.e = nn3.Staging;
                this.f = nn3.Prod;
                this.g = new LinkedHashMap();
                break;
        }
    }

    public zt9(yza yzaVar, spv spvVar, n030 n030Var, f2w f2wVar, qf4 qf4Var) {
        this.b = (byte) 7;
        yzaVar.getClass();
        spvVar.getClass();
        this.c = yzaVar;
        this.d = spvVar;
        this.e = n030Var;
        this.f = f2wVar;
        this.g = qf4Var;
    }

    public /* synthetic */ zt9(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
    }

    public zt9(t5x t5xVar) {
        this.b = (byte) 8;
        this.c = t5xVar;
        this.d = new Object();
    }

    public zt9(jb6 jb6Var, ybp ybpVar, vhi vhiVar, io6 io6Var, slw slwVar) {
        this.b = (byte) 4;
        ybpVar.getClass();
        io6Var.getClass();
        slwVar.getClass();
        this.c = jb6Var;
        this.d = ybpVar;
        this.e = vhiVar;
        this.f = io6Var;
        this.g = slwVar;
    }

    public zt9(g4y g4yVar, k98 k98Var, ofy ofyVar, io6 io6Var, kvf kvfVar) {
        this.b = (byte) 16;
        g4yVar.getClass();
        k98Var.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.c = g4yVar;
        this.d = k98Var;
        this.e = ofyVar;
        this.f = io6Var;
        this.g = kvfVar;
    }

    public zt9(Map map) {
        this.b = (byte) 24;
        map.getClass();
        this.c = new LinkedHashMap(map);
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.f = new LinkedHashMap();
        this.g = new eol(this, (byte) 2);
    }

    public zt9(wvh wvhVar, wvh wvhVar2, wvh wvhVar3, to6 to6Var, io6 io6Var) {
        this.b = (byte) 9;
        wvhVar.getClass();
        wvhVar2.getClass();
        wvhVar3.getClass();
        to6Var.getClass();
        io6Var.getClass();
        this.c = wvhVar;
        this.d = wvhVar2;
        this.e = wvhVar3;
        this.f = to6Var;
        this.g = io6Var;
    }

    public zt9(Drawable.Callback callback) {
        this.b = (byte) 5;
        this.c = new anc((byte) 28);
        this.d = new HashMap();
        this.e = new HashMap();
        this.g = ".ttf";
        if (!(callback instanceof View)) {
            ygj.b("LottieDrawable must be inside of a view for images to work.");
            this.f = null;
        } else {
            this.f = ((View) callback).getContext().getAssets();
        }
    }

    public zt9(n640 n640Var, qd4 qd4Var) {
        this.b = (byte) 22;
        this.c = n640Var;
        this.d = qd4Var;
        e6x e6xVarO = al6.O(rh.a);
        this.f = e6xVarO;
        this.g = e6xVarO;
    }

    public zt9(ch10 ch10Var) {
        xh10 xh10Var;
        this.b = (byte) 15;
        this.c = ch10Var;
        this.g = al6.N();
        c6x c6xVar = ((ch10) this.c).i;
        if (c6xVar == null || (xh10Var = (xh10) c6xVar.getValue()) == null) {
            return;
        }
        this.f = xh10Var;
    }

    public zt9(anc ancVar, ofy ofyVar, hz0 hz0Var) {
        this.b = (byte) 14;
        ofyVar.getClass();
        hz0Var.getClass();
        this.c = ancVar;
        this.d = ofyVar;
        this.e = hz0Var;
        e6x e6xVarO = al6.O(qal.a);
        this.f = e6xVarO;
        this.g = oo3.s(e6xVarO);
    }

    public zt9(k34 k34Var, k34 k34Var2, utx utxVar) {
        this.b = (byte) 1;
        this.d = k34Var;
        this.e = k34Var2;
        this.c = utxVar;
    }

    public zt9(cr4 cr4Var) {
        this.b = (byte) 25;
        this.c = cr4Var;
        this.d = new AtomicLong(0L);
        this.e = new AtomicBoolean(true);
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        setNewSetFromMap.getClass();
        this.f = setNewSetFromMap;
        this.g = new AtomicInteger(0);
    }

    public zt9(cr4 cr4Var, fru fruVar, vy2 vy2Var) {
        this.b = (byte) 26;
        this.c = cr4Var;
        this.d = fruVar;
        this.e = vy2Var;
    }

    public zt9(lgl lglVar, lgl lglVar2, w5x w5xVar, w5x w5xVar2, uhl uhlVar) {
        this.b = (byte) 20;
        lglVar.getClass();
        lglVar2.getClass();
        w5xVar.getClass();
        w5xVar2.getClass();
        this.c = lglVar;
        this.d = lglVar2;
        this.e = w5xVar;
        this.f = w5xVar2;
        this.g = uhlVar;
    }
}
