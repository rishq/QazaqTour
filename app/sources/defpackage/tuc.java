package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.apiclient.IQazaqTourService;
import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
import com.qazaqtour.infra.db.database.content.DatabaseContent;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.facebook.FacebookException;
import com.facebook.login.GetTokenLoginMethodHandler;
import com.facebook.login.LoginClient;
import com.facebook.login.d;
import com.google.gson.Gson;
import io.ktor.http.ContentType;
import io.netty.handler.codec.http.HttpConstants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tuc implements ab20, uw3, jcg, khj, h46, u7w, dr1 {
    public final Object b;
    public Object c;
    public Object d;

    public tuc(hpk hpkVar) {
        this.b = hpkVar.z("gcm.n.title");
        hpkVar.v("gcm.n.title");
        Object[] objArrU = hpkVar.u("gcm.n.title");
        if (objArrU != null) {
            String[] strArr = new String[objArrU.length];
            for (int i = 0; i < objArrU.length; i++) {
                strArr[i] = String.valueOf(objArrU[i]);
            }
        }
        this.c = hpkVar.z("gcm.n.body");
        hpkVar.v("gcm.n.body");
        Object[] objArrU2 = hpkVar.u("gcm.n.body");
        if (objArrU2 != null) {
            String[] strArr2 = new String[objArrU2.length];
            for (int i2 = 0; i2 < objArrU2.length; i2++) {
                strArr2[i2] = String.valueOf(objArrU2[i2]);
            }
        }
        hpkVar.z("gcm.n.icon");
        if (TextUtils.isEmpty(hpkVar.z("gcm.n.sound2"))) {
            hpkVar.z("gcm.n.sound");
        }
        hpkVar.z("gcm.n.tag");
        hpkVar.z("gcm.n.color");
        hpkVar.z("gcm.n.click_action");
        hpkVar.z("gcm.n.android_channel_id");
        String strZ = hpkVar.z("gcm.n.link_android");
        strZ = TextUtils.isEmpty(strZ) ? hpkVar.z("gcm.n.link") : strZ;
        if (!TextUtils.isEmpty(strZ)) {
            Uri.parse(strZ);
        }
        hpkVar.z("gcm.n.image");
        hpkVar.z("gcm.n.ticker");
        this.d = hpkVar.q("gcm.n.notification_priority");
        hpkVar.q("gcm.n.visibility");
        hpkVar.q("gcm.n.notification_count");
        hpkVar.n("gcm.n.sticky");
        hpkVar.n("gcm.n.local_only");
        hpkVar.n("gcm.n.default_sound");
        hpkVar.n("gcm.n.default_vibrate_timings");
        hpkVar.n("gcm.n.default_light_settings");
        hpkVar.w();
        hpkVar.t();
        hpkVar.A();
    }

    public dbj A(pbj pbjVar, boolean z, qbj qbjVar) {
        dbj zajVar;
        pbjVar.getClass();
        qbjVar.getClass();
        int i = jqe.a[pbjVar.ordinal()];
        if (i == 1) {
            k530.f("LocationTrackingServiceStatus.OFF should never generate a LocationRequest.");
            return null;
        }
        if (i == 2) {
            zajVar = z ? bbj.a : cbj.a;
        } else if (i == 3) {
            ozq ozqVar = (ozq) this.c;
            m8j m8jVar = m8j.HighAccuracyDeferredBatchingEnabled;
            Boolean bool = Boolean.TRUE;
            kzq kzqVar = kzq.Apply;
            boolean zBooleanValue = ((Boolean) ozqVar.a(m8jVar, bool, kzqVar)).booleanValue();
            boolean zBooleanValue2 = ((Boolean) ((ozq) this.c).a(m8j.HighAccuracyDeferredWindowOverrideEnabled, Boolean.FALSE, kzqVar)).booleanValue();
            if (!zBooleanValue) {
                zajVar = abj.a;
            } else if (zBooleanValue2) {
                vu9 vu9Var = wu9.c;
                zajVar = new zaj(wu9.f(bb20.G0(((Number) ((ozq) this.c).a(m8j.HighAccuracyDeferredWindowOverrideSeconds, 60, kzqVar)).intValue(), cv9.SECONDS)));
            } else {
                zajVar = new zaj(((u8j) this.d).c);
            }
        } else {
            if (i != 4) {
                k530.a();
                return null;
            }
            zajVar = abj.a;
        }
        tfj.b(((ofy) this.b).a(), "GetLocationRequestUseCaseImpl", "Created location request: " + zajVar, null, 12);
        return zajVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bb, code lost:
    
        if (((defpackage.p320) r2).a(r0, r7, 0, r9, r12) == r3) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object B(long r17, defpackage.yk6 r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r19
            java.lang.Object r2 = r0.b
            o220 r2 = (defpackage.o220) r2
            boolean r3 = r1 instanceof defpackage.mkk
            if (r3 == 0) goto L1c
            r3 = r1
            mkk r3 = (defpackage.mkk) r3
            int r4 = r3.l
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L1c
            int r4 = r4 - r5
            r3.l = r4
        L1a:
            r9 = r3
            goto L22
        L1c:
            mkk r3 = new mkk
            r3.<init>(r0, r1)
            goto L1a
        L22:
            java.lang.Object r1 = r9.j
            vo6 r3 = defpackage.vo6.COROUTINE_SUSPENDED
            int r4 = r9.l
            r10 = 0
            r11 = 2
            r5 = 1
            if (r4 == 0) goto L4d
            if (r4 == r5) goto L40
            if (r4 != r11) goto L3a
            defpackage.hzg.W(r1)
            gct r1 = (defpackage.gct) r1
            java.lang.Object r0 = r1.b
            goto Lbe
        L3a:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r10
        L40:
            long r4 = r9.i
            long r6 = r9.h
            defpackage.hzg.W(r1)
            gct r1 = (defpackage.gct) r1
            java.lang.Object r1 = r1.b
            r7 = r6
            goto L75
        L4d:
            defpackage.hzg.W(r1)
            java.lang.Object r1 = r0.c
            s9 r1 = (defpackage.s9) r1
            hm2 r1 = r1.a
            ws10 r1 = r1.k
            r1.getClass()
            long r7 = r1.p()
            r12 = r17
            r9.h = r12
            r9.i = r7
            r9.l = r5
            r4 = r2
            p320 r4 = (defpackage.p320) r4
            r5 = 1001(0x3e9, double:4.946E-321)
            java.lang.Object r1 = r4.i(r5, r7, r9)
            if (r1 != r3) goto L73
            goto Lbd
        L73:
            r4 = r7
            r7 = r12
        L75:
            ect r6 = defpackage.gct.c
            boolean r6 = r1 instanceof defpackage.fct
            if (r6 == 0) goto L7c
            goto L7d
        L7c:
            r10 = r1
        L7d:
            j020 r10 = (defpackage.j020) r10
            if (r10 != 0) goto La4
            java.lang.Object r0 = r0.d
            ofy r0 = (defpackage.ofy) r0
            tfj r9 = r0.a()
            java.lang.String r0 = "No completed list for user "
            java.lang.String r1 = "; cannot mark trail "
            java.lang.StringBuilder r0 = defpackage.fbu.p(r4, r0, r1)
            java.lang.String r1 = " complete"
            java.lang.String r11 = defpackage.d6e.r(r0, r1, r7)
            r14 = 0
            r15 = 28
            java.lang.String r10 = "MarkTrailAsCompletedUseCase"
            r12 = 0
            r13 = 0
            defpackage.tfj.h(r9, r10, r11, r12, r13, r14, r15)
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        La4:
            long r0 = r10.e()
            x120 r12 = defpackage.x120.Trail
            r9.h = r7
            r9.i = r4
            r9.l = r11
            r4 = r2
            p320 r4 = (defpackage.p320) r4
            r11 = r9
            r9 = 0
            r5 = r0
            java.lang.Object r0 = r4.a(r5, r7, r9, r11, r12)
            if (r0 != r3) goto Lbe
        Lbd:
            return r3
        Lbe:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tuc.B(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object C(Pair pair, yk6 yk6Var) {
        wjr wjrVar;
        s0k s0kVar;
        s0k s0kVar2;
        if (yk6Var instanceof wjr) {
            wjrVar = (wjr) yk6Var;
            int i = wjrVar.k;
            if ((i & Level.ALL_INT) != 0) {
                wjrVar.k = i - Level.ALL_INT;
            } else {
                wjrVar = new wjr(this, yk6Var);
            }
        } else {
            wjrVar = new wjr(this, yk6Var);
        }
        Object objY = wjrVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wjrVar.k;
        if (i2 == 0) {
            hzg.W(objY);
            if (pair != null && (s0kVar = (s0k) pair.b) != null) {
                int i3 = s0kVar.d;
                if (i3 == 0) {
                    return new qjr(s0kVar.b, s0kVar.c);
                }
                if (i3 == 1 || i3 == 2) {
                    tab tabVar = (tab) this.b;
                    wjrVar.h = s0kVar;
                    wjrVar.k = 1;
                    objY = tabVar.y(s0kVar, wjrVar);
                    if (objY == vo6Var) {
                        return vo6Var;
                    }
                    s0kVar2 = s0kVar;
                }
            }
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        s0kVar2 = wjrVar.h;
        hzg.W(objY);
        Long l = (Long) objY;
        return new rjr(s0kVar2.b, l != null ? l.longValue() : 0L, s0kVar2.c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object D(long j, yk6 yk6Var) {
        qfp qfpVar;
        if (yk6Var instanceof qfp) {
            qfpVar = (qfp) yk6Var;
            int i = qfpVar.j;
            if ((i & Level.ALL_INT) != 0) {
                qfpVar.j = i - Level.ALL_INT;
            } else {
                qfpVar = new qfp(this, yk6Var);
            }
        } else {
            qfpVar = new qfp(this, yk6Var);
        }
        Object objK0 = qfpVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qfpVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            io6 io6Var = (io6) this.c;
            rfp rfpVar = new rfp(null, this, j, (byte) 0);
            qfpVar.j = 1;
            objK0 = ln1.K0(io6Var, rfpVar, qfpVar);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object E(long j, yk6 yk6Var) {
        sfp sfpVar;
        if (yk6Var instanceof sfp) {
            sfpVar = (sfp) yk6Var;
            int i = sfpVar.j;
            if ((i & Level.ALL_INT) != 0) {
                sfpVar.j = i - Level.ALL_INT;
            } else {
                sfpVar = new sfp(this, yk6Var);
            }
        } else {
            sfpVar = new sfp(this, yk6Var);
        }
        Object objK0 = sfpVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = sfpVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            io6 io6Var = (io6) this.c;
            rfp rfpVar = new rfp(null, this, j, (byte) 1);
            sfpVar.j = 1;
            objK0 = ln1.K0(io6Var, rfpVar, sfpVar);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object F(long j, yk6 yk6Var) {
        tfp tfpVar;
        if (yk6Var instanceof tfp) {
            tfpVar = (tfp) yk6Var;
            int i = tfpVar.j;
            if ((i & Level.ALL_INT) != 0) {
                tfpVar.j = i - Level.ALL_INT;
            } else {
                tfpVar = new tfp(this, yk6Var);
            }
        } else {
            tfpVar = new tfp(this, yk6Var);
        }
        Object objK0 = tfpVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tfpVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            io6 io6Var = (io6) this.c;
            rfp rfpVar = new rfp(null, this, j, (byte) 2);
            tfpVar.j = 1;
            objK0 = ln1.K0(io6Var, rfpVar, tfpVar);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object G(long j, yk6 yk6Var) {
        ufp ufpVar;
        if (yk6Var instanceof ufp) {
            ufpVar = (ufp) yk6Var;
            int i = ufpVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ufpVar.j = i - Level.ALL_INT;
            } else {
                ufpVar = new ufp(this, yk6Var);
            }
        } else {
            ufpVar = new ufp(this, yk6Var);
        }
        Object objK0 = ufpVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ufpVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            io6 io6Var = (io6) this.c;
            rfp rfpVar = new rfp(null, this, j, (byte) 3);
            ufpVar.j = 1;
            objK0 = ln1.K0(io6Var, rfpVar, ufpVar);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object H(long j, bra braVar, yk6 yk6Var) {
        vfp vfpVar;
        if (yk6Var instanceof vfp) {
            vfpVar = (vfp) yk6Var;
            int i = vfpVar.j;
            if ((i & Level.ALL_INT) != 0) {
                vfpVar.j = i - Level.ALL_INT;
            } else {
                vfpVar = new vfp(this, yk6Var);
            }
        } else {
            vfpVar = new vfp(this, yk6Var);
        }
        Object objK0 = vfpVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vfpVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            io6 io6Var = (io6) this.c;
            fn fnVar = new fn((Continuation) null, this, j, braVar);
            vfpVar.j = 1;
            objK0 = ln1.K0(io6Var, fnVar, vfpVar);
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

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    public Long I(long j) {
        long jLongValue;
        dc8 dc8Var = (dc8) this.d;
        Long l = (Long) khg.x0(dc8Var.a, true, false, new ub8(j, HttpConstants.CR));
        if (l == null) {
            jLongValue = 0;
        } else {
            na8 na8VarH = dc8Var.H(l.longValue());
            Long l2 = na8VarH != null ? na8VarH.c : null;
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 0;
            }
        }
        return Long.valueOf(jLongValue);
    }

    public ycd J(long j) {
        boolean zR = ((hm2) this.b).k.r(j);
        ba20 ba20Var = (ba20) this.d;
        return zR ? new ucb(cn1.i(ba20Var.c0(ba20Var.u.k.p())), (vge) this.c, (byte) 29) : new p2d(p45.G(cn1.i(ba20Var.g0(j).m()), ba20Var.D), (byte) 21);
    }

    public gfw K() {
        return new rew(new ve(this, (byte) 3), (byte) 1).l((q0b) this.c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
    
        if (r7 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object L(defpackage.yk6 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.suc
            if (r0 == 0) goto L13
            r0 = r7
            suc r0 = (defpackage.suc) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            suc r0 = new suc
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L35
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r7)
            goto L5f
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            defpackage.hzg.W(r7)
            goto L50
        L35:
            defpackage.hzg.W(r7)
            java.lang.Object r7 = r6.d
            aa r7 = (defpackage.aa) r7
            boolean r7 = r7.a()
            if (r7 != 0) goto L43
            goto L91
        L43:
            java.lang.Object r7 = r6.c
            anc r7 = (defpackage.anc) r7
            r0.j = r5
            java.lang.Object r7 = r7.t(r0)
            if (r7 != r1) goto L50
            goto L5e
        L50:
            vie r7 = (defpackage.vie) r7
            java.lang.Object r6 = r6.b
            tnt r6 = (defpackage.tnt) r6
            r0.j = r4
            java.lang.Object r7 = r6.i(r7, r0)
            if (r7 != r1) goto L5f
        L5e:
            return r1
        L5f:
            oh00 r7 = (defpackage.oh00) r7
            boolean r6 = r7 instanceof defpackage.mh00
            if (r6 == 0) goto L75
            mh00 r7 = (defpackage.mh00) r7
            wh00 r6 = r7.a
            quc r7 = new quc
            java.lang.String r0 = r6.a
            isb r1 = r6.b
            xh00 r6 = r6.c
            r7.<init>(r0, r1, r6)
            return r7
        L75:
            nh00 r6 = defpackage.nh00.a
            boolean r6 = kotlin.jvm.internal.Intrinsics.f(r7, r6)
            if (r6 == 0) goto L80
            ouc r6 = defpackage.ouc.a
            return r6
        L80:
            boolean r6 = r7 instanceof defpackage.kh00
            if (r6 != 0) goto L91
            lh00 r6 = defpackage.lh00.a
            boolean r6 = kotlin.jvm.internal.Intrinsics.f(r7, r6)
            if (r6 == 0) goto L8d
            goto L91
        L8d:
            defpackage.k530.a()
            return r3
        L91:
            puc r6 = defpackage.puc.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tuc.L(yk6):java.lang.Object");
    }

    public void M(Uri uri, kbq kbqVar) {
        uri.getClass();
        kbqVar.getClass();
        ((ofy) this.d).a().l("PhotoPickedLogger", "Photo Picked", sjk.e(new Pair("has_location", Boolean.valueOf(((xme) this.b).v(uri) != null)), new Pair("photo_type", kbqVar.name()), new Pair("media_location_permission_level", (((Boolean) ((zs4) this.c).invoke()).booleanValue() ? o9q.Granted : o9q.Denied).name())), luv.b(pfj.a));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object N(yk6 yk6Var) {
        oef oefVar;
        Object objA;
        if (yk6Var instanceof oef) {
            oefVar = (oef) yk6Var;
            int i = oefVar.j;
            if ((i & Level.ALL_INT) != 0) {
                oefVar.j = i - Level.ALL_INT;
            } else {
                oefVar = new oef(this, yk6Var);
            }
        } else {
            oefVar = new oef(this, yk6Var);
        }
        Object obj = oefVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = oefVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.c;
            rud rudVar = new rud(1, (cff) this.b, cff.class, "getGuidesLandingPage", "getGuidesLandingPage(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 28);
            nm9 nm9Var = new nm9(2, continuation, (byte) 10);
            oefVar.j = 1;
            objA = yzaVar.a(rudVar, nm9Var, oefVar);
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
            return new qef((def) objA);
        }
        if (!(thB instanceof NetworkDisconnectedException)) {
            tfj.k(((ofy) this.d).a(), "GuidesLandingPageRepository", "Error parsing guides landing page", thB, null, null, 24);
        }
        return pef.a;
    }

    public void O(sqr sqrVar, String str, r20 r20Var, UpsellTrigger upsellTrigger) {
        gu0 gu0Var;
        y8l y8lVar = (y8l) this.d;
        upsellTrigger.getClass();
        hz0 hz0Var = ((q8l) this.b).b;
        s9 s9Var = (s9) this.c;
        hm2 hm2Var = s9Var.a;
        hm2 hm2Var2 = s9Var.a;
        ws10 ws10Var = hm2Var.k;
        ws10Var.getClass();
        long jP = ws10Var.p();
        if (str == null) {
            str = "";
        }
        hz0Var.b(s9j.P(sqrVar, jP, str, oq0.UpsellScreen, r20Var != null ? s9j.B(r20Var) : null));
        if (!(sqrVar instanceof fqr)) {
            if (!(sqrVar instanceof eqr)) {
                ws10 ws10Var2 = hm2Var2.k;
                ws10Var2.getClass();
                y8lVar.a(upsellTrigger, ws10Var2.i().a);
                return;
            } else {
                hz0Var.b(new n8y((byte) 3));
                ws10 ws10Var3 = hm2Var2.k;
                ws10Var3.getClass();
                y8lVar.a(upsellTrigger, ws10Var3.i().a);
                return;
            }
        }
        smx smxVar = ((fqr) sqrVar).b;
        int i = smxVar == null ? -1 : zpr.b[smxVar.ordinal()];
        if (i == 1) {
            gu0Var = gu0.Apple;
        } else if (i != 2) {
            gu0Var = i != 3 ? gu0.Unknown : gu0.Recurly;
        } else {
            gu0Var = gu0.Google;
        }
        hz0Var.b(new zqr(gu0Var));
        ws10 ws10Var4 = hm2Var2.k;
        ws10Var4.getClass();
        onx onxVar = ws10Var4.i().a;
        y8lVar.getClass();
        onxVar.getClass();
        tfj.j(y8lVar.a.a(), qfj.ERROR, "ModularUpsellPerformanceLogger", "upsell_platform_redirect_error", null, sjk.e(new Pair("upsell_trigger", upsellTrigger.toString()), new Pair("user_tier", onxVar.toString())), luv.b(pfj.a), 8);
    }

    public void P() {
        ((igl) this.b).b(9);
    }

    public void Q(b1 b1Var, i60 i60Var) {
        Exception exc;
        Exception exc2;
        int i;
        igl iglVar = (igl) this.b;
        int i2 = iglVar.b;
        ygl yglVar = (ygl) this.c;
        ygl yglVar2 = new ygl();
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i3 + 1;
            try {
                try {
                    switch (iglVar.e(i3)) {
                        case 0:
                            b1Var.q();
                            i3 = i5;
                            break;
                        case 1:
                            int i6 = i4 + 1;
                            b1Var.l(yglVar.g(i4));
                            i4 = i6;
                            i3 = i5;
                            break;
                        case 2:
                            int i7 = i3 + 2;
                            i3 += 3;
                            b1Var.c(iglVar.e(i5), iglVar.e(i7));
                            break;
                        case 3:
                            int i8 = i3 + 2;
                            try {
                                int i9 = i3 + 3;
                                try {
                                    i3 += 4;
                                    b1Var.a(iglVar.e(i5), iglVar.e(i8), iglVar.e(i9));
                                } catch (Exception e) {
                                    exc = e;
                                    i3 = i9;
                                    throw new uj5(yglVar, yglVar2, iglVar, i3 - 1, exc);
                                }
                            } catch (Exception e2) {
                                exc = e2;
                                i3 = i8;
                            }
                            break;
                        case 4:
                            b1Var.g();
                            i3 = i5;
                            break;
                        case 5:
                            i3 += 2;
                            i = i4 + 1;
                            b1Var.k(iglVar.e(i5), yglVar.g(i4));
                            i4 = i;
                            break;
                        case 6:
                            i3 += 2;
                            try {
                                i = i4 + 1;
                                b1Var.f(iglVar.e(i5), yglVar.g(i4));
                                i4 = i;
                            } catch (Exception e3) {
                                exc2 = e3;
                                exc = exc2;
                                throw new uj5(yglVar, yglVar2, iglVar, i3 - 1, exc);
                            }
                            break;
                        case 7:
                            int i10 = i4 + 1;
                            Object objG = yglVar.g(i4);
                            objG.getClass();
                            p310.e(2, objG);
                            i4 += 2;
                            b1Var.d(yglVar.g(i10), (Function2) objG);
                            i3 = i5;
                            break;
                        case 8:
                            Object obj = b1Var.d;
                            if (obj instanceof sj5) {
                                sj5 sj5Var = (sj5) obj;
                                if (((cil) i60Var.h).l(sj5Var)) {
                                    sj5Var.a();
                                }
                            }
                            yglVar2.a(obj);
                            b1Var.m();
                            i3 = i5;
                            break;
                        default:
                            i3 = i5;
                            break;
                    }
                } catch (Exception e4) {
                    exc2 = e4;
                    i3 = i5;
                    exc = exc2;
                    throw new uj5(yglVar, yglVar2, iglVar, i3 - 1, exc);
                }
            } catch (Throwable th) {
                b1Var.h();
                throw th;
            }
        }
        if (i4 != yglVar.b) {
            wk5.a("Applier operation size mismatch");
        }
        yglVar.d();
        iglVar.b = 0;
        b1Var.h();
    }

    public void R(usk uskVar) {
        uskVar.getClass();
        if (Intrinsics.f(uskVar.b, ContentType.MultiPart.TYPE)) {
            this.c = uskVar;
        } else {
            bwm.s(uskVar, "multipart != ");
        }
    }

    @Override // defpackage.dr1
    public void a(int i, int i2, int i3) {
        igl iglVar = (igl) this.b;
        iglVar.b(3);
        iglVar.b(i);
        iglVar.b(i2);
        iglVar.b(i3);
    }

    @Override // defpackage.u7w
    public ArrayList b() {
        return y(1000L);
    }

    @Override // defpackage.dr1
    public void c(int i, int i2) {
        igl iglVar = (igl) this.b;
        iglVar.b(2);
        iglVar.b(i);
        iglVar.b(i2);
    }

    @Override // defpackage.dr1
    public void d(Object obj, Function2 function2) {
        ((igl) this.b).b(7);
        ygl yglVar = (ygl) this.c;
        yglVar.a(function2);
        yglVar.a(obj);
    }

    @Override // defpackage.jcg
    public Bitmap e(BitmapFactory.Options options) {
        return BitmapFactory.decodeStream(new gr3(hr3.c((ByteBuffer) this.b)), null, options);
    }

    @Override // defpackage.dr1
    public void f(int i, Object obj) {
        igl iglVar = (igl) this.b;
        iglVar.b(6);
        iglVar.b(i);
        ((ygl) this.c).a(obj);
    }

    @Override // defpackage.ab20
    public void i(JSONObject jSONObject) {
        String string;
        Bundle bundle = (Bundle) this.b;
        GetTokenLoginMethodHandler getTokenLoginMethodHandler = (GetTokenLoginMethodHandler) this.c;
        if (jSONObject == null) {
            string = null;
        } else {
            try {
                string = jSONObject.getString("id");
            } catch (JSONException e) {
                LoginClient loginClientE = getTokenLoginMethodHandler.e();
                Parcelable.Creator<LoginClient.Result> creator = LoginClient.Result.CREATOR;
                loginClientE.c(d.a(getTokenLoginMethodHandler.e().h, "Caught exception", e.getMessage(), null));
                return;
            }
        }
        bundle.putString("com.facebook.platform.extra.USER_ID", string);
        getTokenLoginMethodHandler.n((LoginClient.Request) this.d, bundle);
    }

    @Override // defpackage.dr1
    public Object j() {
        return this.d;
    }

    @Override // defpackage.dr1
    public void k(int i, Object obj) {
        igl iglVar = (igl) this.b;
        iglVar.b(5);
        iglVar.b(i);
        ((ygl) this.c).a(obj);
    }

    @Override // defpackage.dr1
    public void l(Object obj) {
        ((igl) this.b).b(1);
        ((ygl) this.c).a(obj);
    }

    @Override // defpackage.dr1
    public void m() {
        ((igl) this.b).b(8);
    }

    @Override // defpackage.jcg
    public int n() {
        ArrayList arrayList = (ArrayList) this.c;
        ByteBuffer byteBufferC = hr3.c((ByteBuffer) this.b);
        lwh lwhVar = (lwh) this.d;
        if (byteBufferC != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                try {
                    int iD = ((qbg) arrayList.get(i)).d(byteBufferC, lwhVar);
                    if (iD != -1) {
                        return iD;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return -1;
    }

    @Override // defpackage.u7w
    public ArrayList o() {
        t7f cg20Var;
        cdn cdnVar = (cdn) this.b;
        ArrayList arrayList = new ArrayList(10);
        int i = 0;
        while (i < 10) {
            if (i == 0) {
                cg20Var = new cg20((Context) this.d, R.dimen.space_8);
            } else if (i != 1) {
                cg20Var = i != 2 ? (u7f) cdnVar.invoke(Long.valueOf(i)) : (u7f) ((cdn) this.c).invoke(Long.valueOf(i));
            } else {
                cg20Var = (u7f) cdnVar.invoke(Long.valueOf(i));
            }
            arrayList.add(cg20Var);
            i++;
        }
        return arrayList;
    }

    @Override // defpackage.u7w
    public ArrayList p() {
        return y(2000L);
    }

    @Override // defpackage.dr1
    public void q() {
        ((igl) this.b).b(0);
    }

    @Override // defpackage.ab20
    public void r(FacebookException facebookException) {
        GetTokenLoginMethodHandler getTokenLoginMethodHandler = (GetTokenLoginMethodHandler) this.c;
        LoginClient loginClientE = getTokenLoginMethodHandler.e();
        Parcelable.Creator<LoginClient.Result> creator = LoginClient.Result.CREATOR;
        loginClientE.c(d.a(getTokenLoginMethodHandler.e().h, "Caught exception", facebookException == null ? null : facebookException.getMessage(), null));
    }

    @Override // defpackage.jcg
    public ImageHeaderParser$ImageType s() {
        return cd2.A((ArrayList) this.c, hr3.c((ByteBuffer) this.b));
    }

    public void t(String str, String str2) {
        str2.getClass();
        t6t.Companion.getClass();
        ((ArrayList) this.d).add(x9j.z(str, null, s6t.b(str2, null)));
    }

    @Override // defpackage.uw3
    public Object u(tw3 tw3Var) {
        vd vdVar = new vd(this, (byte) 12);
        pg9 pg9VarB = pg9.b();
        k8t k8tVar = tw3Var.c;
        if (k8tVar != null) {
            k8tVar.k(vdVar, pg9VarB);
        }
        ((cif) this.d).b.set(tw3Var);
        return "HandlerScheduledFuture-" + ((Callable) this.c).toString();
    }

    public void v(vkf vkfVar, t6t t6tVar) {
        t6tVar.getClass();
        if (vkfVar.f("Content-Type") != null) {
            k530.l("Unexpected header: Content-Type");
        } else if (vkfVar.f("Content-Length") != null) {
            k530.l("Unexpected header: Content-Length");
        } else {
            ((ArrayList) this.d).add(new yfl(vkfVar, t6tVar));
        }
    }

    public zfl w() {
        ArrayList arrayList = (ArrayList) this.d;
        if (!arrayList.isEmpty()) {
            return new zfl((cs3) this.b, (usk) this.c, ua20.x(arrayList));
        }
        k530.f("Multipart body must have at least one part.");
        return null;
    }

    @Override // defpackage.khj
    public vgj w0(String str, String str2) {
        v2y v2yVar = (v2y) this.d;
        str.getClass();
        if (str.length() == 0) {
            Log.d("OpenTelemetry", "Logger requested without instrumentation scope name");
        }
        ((fj1) v2yVar.getValue()).getClass();
        return (vgj) ((fj1) v2yVar.getValue()).b(fj1.a(str, str2, null));
    }

    @Override // defpackage.h46
    public ddw x(String str) {
        str.getClass();
        cdo cdoVar = (cdo) this.d;
        cdoVar.getClass();
        return cdoVar.a.getMutualConnectionsByCursor(str).l(cdoVar.f);
    }

    public ArrayList y(long j) {
        ArrayList arrayList = new ArrayList(10);
        for (int i = 0; i < 10; i++) {
            arrayList.add((u7f) ((cdn) this.b).invoke(Long.valueOf(((long) i) + j)));
        }
        return arrayList;
    }

    @Override // defpackage.h46
    public ddw z(boolean z) {
        return ((pil) this.c).a(((e46) this.b).b, z);
    }

    @Override // defpackage.jcg
    public void g() {
    }

    public /* synthetic */ tuc(Object obj, Object obj2, Object obj3) {
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public tuc(cff cffVar, yza yzaVar, ofy ofyVar) {
        cffVar.getClass();
        this.b = cffVar;
        this.c = yzaVar;
        this.d = ofyVar;
    }

    public tuc(l8i l8iVar, jv1 jv1Var, q36 q36Var) {
        l8iVar.getClass();
        this.b = l8iVar;
        this.c = jv1Var;
        this.d = q36Var;
    }

    public tuc(cdn cdnVar, cdn cdnVar2, Context context) {
        context.getClass();
        this.b = cdnVar;
        this.c = cdnVar2;
        this.d = context;
    }

    public tuc(s9 s9Var, g2h g2hVar, io6 io6Var) {
        s9Var.getClass();
        g2hVar.getClass();
        io6Var.getClass();
        this.b = s9Var;
        this.c = g2hVar;
        this.d = io6Var;
    }

    public tuc(hm2 hm2Var, vge vgeVar, ba20 ba20Var) {
        hm2Var.getClass();
        ba20Var.getClass();
        this.b = hm2Var;
        this.c = vgeVar;
        this.d = ba20Var;
    }

    public tuc(s9 s9Var, ba20 ba20Var, q0b q0bVar) {
        s9Var.getClass();
        ba20Var.getClass();
        this.b = s9Var;
        this.c = ba20Var;
        this.d = q0bVar;
    }

    public tuc(Context context, q0b q0bVar) {
        this.b = context;
        this.c = q0bVar;
    }

    public tuc(IQazaqTourService iQazaqTourService, yct yctVar, q0b q0bVar) {
        iQazaqTourService.getClass();
        yctVar.getClass();
        this.b = iQazaqTourService;
        this.c = yctVar;
        this.d = q0bVar;
    }

    public tuc(jp8 jp8Var, io6 io6Var, hz0 hz0Var) {
        io6Var.getClass();
        hz0Var.getClass();
        this.b = jp8Var;
        this.c = io6Var;
        this.d = hz0Var;
    }

    public tuc(cdo cdoVar, zz5 zz5Var, i710 i710Var) {
        cdoVar.getClass();
        zz5Var.getClass();
        i710Var.getClass();
        this.b = cdoVar;
        this.c = zz5Var;
        this.d = i710Var;
    }

    public tuc(tab tabVar, io6 io6Var, ofy ofyVar) {
        io6Var.getClass();
        ofyVar.getClass();
        this.b = tabVar;
        this.c = io6Var;
        this.d = ofyVar;
    }

    public tuc(q8l q8lVar, s9 s9Var, y8l y8lVar) {
        s9Var.getClass();
        y8lVar.getClass();
        this.b = q8lVar;
        this.c = s9Var;
        this.d = y8lVar;
    }

    public tuc(dsn dsnVar, kpe kpeVar, g830 g830Var) {
        dsnVar.getClass();
        kpeVar.getClass();
        g830Var.getClass();
        this.b = dsnVar;
        this.c = kpeVar;
        this.d = g830Var;
    }

    public tuc(o220 o220Var, s9 s9Var, ofy ofyVar) {
        o220Var.getClass();
        s9Var.getClass();
        ofyVar.getClass();
        this.b = o220Var;
        this.c = s9Var;
        this.d = ofyVar;
    }

    public tuc(Gson gson, io6 io6Var, DatabaseContent databaseContent) {
        gson.getClass();
        io6Var.getClass();
        databaseContent.getClass();
        this.b = gson;
        this.c = io6Var;
        this.d = databaseContent.z();
    }

    public tuc(Context context, b9n b9nVar, u8h u8hVar) {
        b9nVar.getClass();
        u8hVar.getClass();
        this.b = context;
        this.c = b9nVar;
        this.d = u8hVar;
    }

    public tuc(xp30 xp30Var, skd skdVar, pl40 pl40Var, euw euwVar) {
        Object objC;
        xp30Var.getClass();
        this.b = xp30Var;
        this.c = new fv5();
        afj afjVar = (afj) skdVar.b;
        ((afjVar == null || (objC = a.c(afjVar)) == null) ? y9a.b : objC).getClass();
        w5n.a.getClass();
        this.d = myh.b(new f32(skdVar, this, pl40Var, euwVar, (byte) 15));
    }

    public tuc(l9e l9eVar, sqf sqfVar, ofy ofyVar) {
        l9eVar.getClass();
        sqfVar.getClass();
        ofyVar.getClass();
        this.b = l9eVar;
        this.c = sqfVar;
        this.d = ofyVar;
    }

    public tuc(i710 i710Var, hm2 hm2Var, to6 to6Var) {
        i710Var.getClass();
        hm2Var.getClass();
        to6Var.getClass();
        this.b = i710Var;
        this.c = hm2Var;
        this.d = to6Var;
    }

    public tuc(ofy ofyVar, ozq ozqVar, u8j u8jVar) {
        ofyVar.getClass();
        ozqVar.getClass();
        u8jVar.getClass();
        this.b = ofyVar;
        this.c = ozqVar;
        this.d = u8jVar;
    }

    public tuc(Context context, xme xmeVar, ofy ofyVar) {
        ofyVar.getClass();
        zs4 zs4Var = new zs4(context, (byte) 10);
        this.b = xmeVar;
        this.c = zs4Var;
        this.d = ofyVar;
    }

    public tuc(e46 e46Var, pil pilVar, cdo cdoVar) {
        pilVar.getClass();
        cdoVar.getClass();
        this.b = e46Var;
        this.c = pilVar;
        this.d = cdoVar;
    }

    public tuc(cif cifVar, Handler handler, Callable callable) {
        this.d = cifVar;
        this.b = handler;
        this.c = callable;
    }

    public tuc(int i) {
        String strF = rr4.f();
        cs3 cs3Var = cs3.e;
        this.b = hct.s(strF);
        this.c = zfl.e;
        this.d = new ArrayList();
    }

    public tuc(Object obj) {
        this.b = new igl();
        this.c = new ygl();
        this.d = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public tuc(byte b) {
        this(0);
        switch (b) {
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                long[] jArr = juu.a;
                this.b = new nhl();
                break;
            default:
                break;
        }
    }
}
