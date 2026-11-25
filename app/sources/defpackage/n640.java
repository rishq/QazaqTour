package defpackage;

import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.SparseArray;
import androidx.media3.database.DatabaseIOException;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.joran.action.Action;
import com.alltrails.alltrails.util.network.NetworkDisconnectedException;
import com.alltrails.infra.map.area.download.AreaDownloadWorker;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.lang.ref.ReferenceQueue;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.TemporalAmount;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n640 implements tu3, nlh, llh, mlh, gc6 {
    public static final String[] g = {"id", Action.KEY_ATTRIBUTE, "metadata"};
    public final /* synthetic */ byte b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;

    public n640(Set set, kvg kvgVar, zys zysVar, zgj zgjVar, fc9 fc9Var) {
        this.b = (byte) 12;
        set.getClass();
        kvgVar.getClass();
        zgjVar.getClass();
        this.c = zgjVar;
        this.d = fc9Var;
        vei veiVarB = a.b();
        if (set.contains(wv2.ELEMENT_INTERACTIONS)) {
            veiVarB.add(hvg.a);
        }
        if (set.contains(wv2.FRUSTRATION_INTERACTIONS)) {
            veiVarB.add(ivg.a);
            veiVarB.add(gvg.a);
        }
        e6x e6xVarO = al6.O(new xv2(set.contains(wv2.SESSIONS), set.contains(wv2.APP_LIFECYCLES), set.contains(wv2.SCREEN_VIEWS), set.contains(wv2.DEEP_LINKS), a.a(veiVarB)));
        this.e = e6xVarO;
        this.f = oo3.s(e6xVarO);
        xv2 xv2Var = (xv2) e6xVarO.getValue();
        if (fc9Var != null) {
            fc9Var.h("autocapture.enabled", xv2Var.toString());
        }
        if (zysVar != null) {
            zys.g(zysVar, nys.b, new uv2(this, (byte) 0));
        }
    }

    public static void T(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("action", "no_ads_fallback");
        bundle.putString("flow", str);
        ua40 ua40Var = ua40.f;
        sp50 sp50Var = ua40Var.a;
        String str2 = ua40Var.d.b;
        sp50Var.getClass();
        sp50.m(context, str2, bundle, new dbu(sp50Var, (byte) 17));
    }

    public boolean A() {
        return ((AtomicBoolean) this.f).get();
    }

    @Override // defpackage.llh
    public void B(ckl cklVar, Object obj) {
        ((ov9) this.c).B(cklVar, obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object C(tfg tfgVar, it7 it7Var, yk6 yk6Var) {
        bu7 bu7Var;
        Object value;
        Object value2;
        e6x e6xVar = (e6x) this.e;
        if (yk6Var instanceof bu7) {
            bu7Var = (bu7) yk6Var;
            int i = bu7Var.j;
            if ((i & Level.ALL_INT) != 0) {
                bu7Var.j = i - Level.ALL_INT;
            } else {
                bu7Var = new bu7(this, yk6Var);
            }
        } else {
            bu7Var = new bu7(this, yk6Var);
        }
        Object obj = bu7Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bu7Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, ii7.b));
            List list = tfgVar.b;
            List list2 = tfgVar.b;
            if (!list.isEmpty()) {
                if (!list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((cuq) it.next()).a.length < 2) {
                            }
                        }
                    }
                }
                io6 io6Var = (io6) this.d;
                zx5 zx5Var = new zx5((Object) this, (Object) tfgVar, (Object) it7Var, (Continuation) null, (byte) 5);
                bu7Var.j = 1;
                if (ln1.K0(io6Var, zx5Var, bu7Var) == vo6Var) {
                    return vo6Var;
                }
            }
            do {
                value2 = e6xVar.getValue();
            } while (!e6xVar.k(value2, ga6.a()));
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        return Unit.a;
    }

    @Override // defpackage.mlh
    public void D(jn4 jn4Var, ckl cklVar) {
        ((ArrayList) this.c).add(new fsa(jn4Var, cklVar));
    }

    @Override // defpackage.llh
    public mlh E(ckl cklVar) {
        return ((ov9) this.c).E(cklVar);
    }

    @Override // defpackage.llh
    public llh F(jn4 jn4Var, ckl cklVar) {
        return ((ov9) this.c).F(jn4Var, cklVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Multi-variable type inference failed */
    public Object G(String str, String str2, String str3, Function0 function0, Function0 function1, yk6 yk6Var) {
        co6 co6Var;
        Function0 function2;
        Object obj;
        Function0 function3;
        aa9 aa9Var = (aa9) this.f;
        if (yk6Var instanceof co6) {
            co6Var = (co6) yk6Var;
            int i = co6Var.l;
            if ((i & Level.ALL_INT) != 0) {
                co6Var.l = i - Level.ALL_INT;
            } else {
                co6Var = new co6(this, yk6Var);
            }
        } else {
            co6Var = new co6(this, yk6Var);
        }
        Object obj2 = co6Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = co6Var.l;
        if (i2 == 0) {
            hzg.W(obj2);
            boolean zEquals = false;
            if (str3 != null) {
                if ((str2 == null ? false : str3.equals(str2)) && str != null) {
                    ao6 ao6Var = (ao6) this.d;
                    co6Var.h = function0;
                    co6Var.i = (v4e) function1;
                    co6Var.l = 1;
                    Object objB = ao6Var.b(str, co6Var);
                    if (objB == vo6Var) {
                        return vo6Var;
                    }
                    function2 = function0;
                    obj = objB;
                    function3 = function1;
                }
                return Unit.a;
            }
            if (str3 == null) {
                if (str2 == null) {
                    zEquals = true;
                }
            } else if (str2 != null) {
                zEquals = str3.equals(str2);
            }
            tfj tfjVar = (tfj) this.e;
            if (zEquals) {
                tfj.h(tfjVar, "CorosOAuthActions", "error processing oAuth2 response", null, null, null, 28);
                aa9Var.c(iy5.Coros, true);
                function1.invoke();
            } else {
                tfj.h(tfjVar, "CorosOAuthActions", "oAuth2 client unique does not match response", null, null, null, 28);
                aa9Var.c(iy5.Coros, true);
                function1.invoke();
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Function0 function4 = (Function0) co6Var.i;
        function2 = co6Var.h;
        hzg.W(obj2);
        obj = ((gct) obj2).b;
        function3 = function4;
        if (gct.b(obj) == null) {
            aa9Var.b(iy5.Coros, true, Boolean.TRUE);
            function2.invoke();
        } else {
            aa9Var.c(iy5.Coros, true);
            function3.invoke();
        }
        return Unit.a;
    }

    public void H(Function2 function2) {
        bo6 bo6Var = (bo6) this.c;
        String strJ = f6j.J(bo6Var);
        Uri uri = Uri.parse(bo6Var.b);
        uri.getClass();
        Uri uriBuild = uri.buildUpon().appendQueryParameter("client_id", bo6Var.c).appendQueryParameter("redirect_uri", "https://www.alltrails.com/users/auth/coros/callback").appendQueryParameter("state", strJ).appendQueryParameter("response_type", bo6Var.d.getValue()).build();
        uriBuild.getClass();
        String string = uriBuild.toString();
        string.getClass();
        function2.invoke(string, new pfn(strJ));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object I(long j, String str, String str2, yk6 yk6Var) {
        z77 z77Var;
        Object fctVar;
        if (yk6Var instanceof z77) {
            z77Var = (z77) yk6Var;
            int i = z77Var.j;
            if ((i & Level.ALL_INT) != 0) {
                z77Var.j = i - Level.ALL_INT;
            } else {
                z77Var = new z77(this, yk6Var);
            }
        } else {
            z77Var = new z77(this, yk6Var);
        }
        z77 z77Var2 = z77Var;
        Object obj = z77Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = z77Var2.j;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                ect ectVar = gct.c;
                qvy qvyVar = (qvy) this.e;
                z77Var2.j = 1;
                if (qvyVar.n(j, str, str2, z77Var2) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            fctVar = Unit.a;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            return new m1t(thB);
        }
        return n1t.a;
    }

    public void J(q0e q0eVar, String str) {
        List<ifu> list = (List) this.e;
        String str2 = (String) this.c;
        q0eVar.getClass();
        try {
            for (ifu ifuVar : list) {
                ifuVar.getClass();
                q0eVar.g("ALTER TABLE " + str2 + " ADD COLUMN " + ifuVar.a + ServerSentEventKt.SPACE + ifuVar.b.getSqliteString() + CollectionsKt.b0(ifuVar.c, ServerSentEventKt.SPACE, ServerSentEventKt.SPACE, null, new fmt((byte) 15), 28));
            }
        } catch (Exception e) {
            tfj.k(((ofy) this.f).a(), str, "Problem adding column to table ".concat(str2), e, null, null, 24);
            q0eVar.g("DROP TABLE IF EXISTS " + str2 + ";");
            q0eVar.g(d6e.B("CREATE TABLE ", str2, " (") + CollectionsKt.b0(CollectionsKt.s0((List) this.d, list), ", ", null, null, vfu.b, 30) + ");");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object K(rie rieVar, yk6 yk6Var) {
        qh7 qh7Var;
        if (yk6Var instanceof qh7) {
            qh7Var = (qh7) yk6Var;
            int i = qh7Var.k;
            if ((i & Level.ALL_INT) != 0) {
                qh7Var.k = i - Level.ALL_INT;
            } else {
                qh7Var = new qh7(this, yk6Var);
            }
        } else {
            qh7Var = new qh7(this, yk6Var);
        }
        Object objT = qh7Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qh7Var.k;
        if (i2 == 0) {
            hzg.W(objT);
            qh7Var.h = rieVar;
            qh7Var.k = 1;
            objT = ((anc) this.c).t(qh7Var);
            if (objT == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rieVar = qh7Var.h;
            hzg.W(objT);
        }
        vie vieVar = (vie) objT;
        return (vieVar == null || rieVar.b(vieVar)) ? sh7.a : uh7.a;
    }

    @Override // defpackage.mlh
    public llh L(jn4 jn4Var) {
        ArrayList arrayList = new ArrayList();
        return new n640(((xh) this.d).B(jn4Var, ysw.P0, arrayList), this, arrayList);
    }

    public void M(ho00 ho00Var, n640 n640Var) {
        gfj.X(ho00Var, "Parameter \"transformProvider\" was null.");
        gfj.X(n640Var, "Parameter \"result\" was null.");
        n030 n030Var = (n030) n640Var.f;
        if (n640Var == this) {
            k530.l("Box cannot transform itself.");
            return;
        }
        n030 n030VarE = ho00Var.e();
        hd20 hd20Var = (hd20) n640Var.d;
        hd20 hd20Var2 = (hd20) this.d;
        float[] fArr = (float[]) n030VarE.b;
        gfj.X(hd20Var2, "Parameter \"vector\" was null.");
        hd20 hd20Var3 = new hd20();
        float f = hd20Var2.a;
        float f2 = hd20Var2.b;
        float f3 = hd20Var2.c;
        float f4 = fArr[0] * f;
        hd20Var3.a = f4;
        float f5 = (fArr[4] * f2) + f4;
        hd20Var3.a = f5;
        float f6 = (fArr[8] * f3) + f5;
        hd20Var3.a = f6;
        hd20Var3.a = f6 + fArr[12];
        float f7 = fArr[1] * f;
        hd20Var3.b = f7;
        float f8 = (fArr[5] * f2) + f7;
        hd20Var3.b = f8;
        float f9 = (fArr[9] * f3) + f8;
        hd20Var3.b = f9;
        hd20Var3.b = f9 + fArr[13];
        float f10 = f * fArr[2];
        hd20Var3.c = f10;
        float f11 = (fArr[6] * f2) + f10;
        hd20Var3.c = f11;
        float f12 = (fArr[10] * f3) + f11;
        hd20Var3.c = f12;
        hd20Var3.c = f12 + fArr[14];
        hd20Var.b(hd20Var3);
        float f13 = fArr[0];
        float f14 = fArr[1];
        float f15 = fArr[2];
        float fSqrt = (float) Math.sqrt((f15 * f15) + (f14 * f14) + (f13 * f13));
        float f16 = fArr[4];
        float f17 = fArr[5];
        float f18 = fArr[6];
        float fSqrt2 = (float) Math.sqrt((f18 * f18) + (f17 * f17) + (f16 * f16));
        float f19 = fArr[8];
        float f20 = fArr[9];
        float f21 = fArr[10];
        float fSqrt3 = (float) Math.sqrt((f21 * f21) + (f20 * f20) + (f19 * f19));
        hd20 hd20Var4 = (hd20) n640Var.e;
        hd20 hd20Var5 = (hd20) this.e;
        hd20Var4.a = hd20Var5.a * fSqrt;
        hd20Var4.b = hd20Var5.b * fSqrt2;
        hd20Var4.c = hd20Var5.c * fSqrt3;
        float f22 = 0.0f;
        if (fSqrt != 0.0f) {
            int i = 0;
            while (i < 3) {
                ((float[]) n030Var.b)[i] = fArr[i] / fSqrt;
                i++;
                f22 = f22;
            }
        }
        float f23 = f22;
        float[] fArr2 = (float[]) n030Var.b;
        float[] fArr3 = (float[]) n030Var.b;
        fArr2[3] = f23;
        if (fSqrt2 != f23) {
            for (int i2 = 4; i2 < 7; i2++) {
                fArr2[i2] = fArr[i2] / fSqrt2;
            }
        }
        fArr2[7] = f23;
        char c = 11;
        if (fSqrt3 != f23) {
            for (int i3 = 8; i3 < 11; i3++) {
                fArr2[i3] = fArr[i3] / fSqrt3;
            }
        }
        fArr2[11] = f23;
        fArr2[12] = f23;
        fArr2[13] = f23;
        fArr2[14] = f23;
        fArr2[15] = 1.0f;
        n030 n030Var2 = (n030) this.f;
        gfj.X(n030Var2, "Parameter \"lhs\" was null.");
        float f24 = f23;
        float f25 = f24;
        float f26 = f25;
        float f27 = f26;
        float f28 = f27;
        float f29 = f28;
        float f30 = f29;
        float f31 = f30;
        float f32 = f31;
        float f33 = f32;
        float f34 = f33;
        float f35 = f34;
        float f36 = f35;
        float f37 = f36;
        float f38 = f37;
        float f39 = f38;
        int i4 = 0;
        while (i4 < 4) {
            char c2 = c;
            float[] fArr4 = (float[]) n030Var2.b;
            int i5 = i4 * 4;
            float f40 = fArr4[i5];
            float f41 = fArr4[i5 + 1];
            float f42 = fArr4[i5 + 2];
            float f43 = fArr4[i5 + 3];
            float f44 = fArr3[i4];
            float f45 = fArr3[i4 + 4];
            float f46 = fArr3[i4 + 8];
            float f47 = fArr3[i4 + 12];
            f24 = (f40 * f44) + f24;
            f25 = (f41 * f44) + f25;
            f26 = (f42 * f44) + f26;
            f27 = (f44 * f43) + f27;
            f28 = (f40 * f45) + f28;
            f29 = (f41 * f45) + f29;
            f30 = (f42 * f45) + f30;
            f31 = (f45 * f43) + f31;
            f32 = (f40 * f46) + f32;
            f33 = (f41 * f46) + f33;
            f34 = (f42 * f46) + f34;
            f35 = (f46 * f43) + f35;
            f36 = (f40 * f47) + f36;
            f37 = (f41 * f47) + f37;
            f38 = (f42 * f47) + f38;
            f39 = (f43 * f47) + f39;
            i4++;
            c = c2;
        }
        fArr3[0] = f24;
        fArr3[1] = f25;
        fArr3[2] = f26;
        fArr3[3] = f27;
        fArr3[4] = f28;
        fArr3[5] = f29;
        fArr3[6] = f30;
        fArr3[7] = f31;
        fArr3[8] = f32;
        fArr3[9] = f33;
        fArr3[10] = f34;
        fArr3[c] = f35;
        fArr3[12] = f36;
        fArr3[13] = f37;
        fArr3[14] = f38;
        fArr3[15] = f39;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
    
        if (r7.invoke(r8, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object N(defpackage.ln7 r7, defpackage.yk6 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.rh7
            if (r0 == 0) goto L13
            r0 = r8
            rh7 r0 = (defpackage.rh7) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            rh7 r0 = new rh7
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r8)
            goto L58
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            ln7 r7 = r0.h
            defpackage.hzg.W(r8)
            goto L49
        L37:
            defpackage.hzg.W(r8)
            r0.h = r7
            r0.k = r5
            java.lang.Object r6 = r6.c
            anc r6 = (defpackage.anc) r6
            java.lang.Object r8 = r6.t(r0)
            if (r8 != r1) goto L49
            goto L57
        L49:
            vie r8 = (defpackage.vie) r8
            if (r8 == 0) goto L58
            r0.h = r3
            r0.k = r4
            java.lang.Object r6 = r7.invoke(r8, r0)
            if (r6 != r1) goto L58
        L57:
            return r1
        L58:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n640.N(ln7, yk6):java.lang.Object");
    }

    public void O() {
        synchronized (this) {
            ((AtomicInteger) this.d).decrementAndGet();
            if (((AtomicInteger) this.d).get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
            Unit unit = Unit.a;
        }
    }

    public ov9 P(int i, jn4 jn4Var, xms xmsVar) {
        dvk dvkVar = new dvk(((dvk) this.c).a + '@' + i);
        i550 i550Var = (i550) this.f;
        HashMap map = (HashMap) i550Var.d;
        List arrayList = (List) map.get(dvkVar);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(dvkVar, arrayList);
        }
        return ((xh) i550Var.c).C(jn4Var, xmsVar, arrayList);
    }

    public void Q(long j, String str, String str2) {
        str.getClass();
        str2.getClass();
        k930 k930Var = (k930) this.c;
        Instant instantFrom = Instant.from(Instant.now().plus((TemporalAmount) Duration.ofSeconds(j)));
        instantFrom.getClass();
        k930Var.y(new apv(str, instantFrom));
        k930Var.z(str2);
    }

    @Override // defpackage.mlh
    public void R(Object obj) {
        ArrayList arrayList = (ArrayList) this.c;
        xh xhVar = (xh) this.d;
        ckl cklVar = (ckl) this.e;
        Object objR = e3o.r(obj, (aal) xhVar.e);
        if (objR == null) {
            objR = yqk.r("Unsupported annotation argument: " + cklVar);
        }
        arrayList.add(objR);
    }

    public i64 S(fr10 fr10Var, boolean z) {
        fr10Var.getClass();
        Q((fr10Var.d - Instant.now().toEpochMilli()) / 1000, fr10Var.c, fr10Var.e);
        long j = fr10Var.f;
        k930 k930Var = (k930) this.f;
        tfj tfjVar = (tfj) k930Var.d;
        tfj.i(tfjVar, "OauthTokenHandlerImpl", d6e.i(j, "writing user remote id: "), null, 12);
        m930 m930Var = (m930) k930Var.c;
        try {
            ct10 ct10VarI = m930Var.i();
            if (ct10VarI != null) {
                bt10 bt10Var = (bt10) ct10VarI.u();
                bt10Var.k();
                ((ct10) bt10Var.c).k1(j);
                m930Var.n((ct10) bt10Var.i());
            }
        } catch (Exception e) {
            y.b("UserDataManagerProto", "cannot performUpdateUserData", e);
        }
        tfj.i(tfjVar, "OauthTokenHandlerImpl", "writing user remote id: written", null, 12);
        String str = fr10Var.a;
        if (str != null) {
            m930 m930Var2 = (m930) ((k930) this.d).c;
            try {
                ct10 ct10VarI2 = m930Var2.i();
                if (ct10VarI2 != null) {
                    bt10 bt10Var2 = (bt10) ct10VarI2.u();
                    bt10Var2.k();
                    ((ct10) bt10Var2.c).z0(str);
                    m930Var2.n((ct10) bt10Var2.i());
                }
            } catch (Exception e2) {
                y.b("UserDataManagerProto", "cannot performUpdateUserData", e2);
            }
        }
        if (z) {
            k930 k930Var2 = (k930) this.e;
            tfj tfjVar2 = (tfj) k930Var2.d;
            nm2 nm2Var = fr10Var.b;
            String value = nm2Var != null ? nm2Var.getValue() : "UNKNOWN";
            tfj.i(tfjVar2, "OauthTokenHandlerImpl", "writing auth type: ".concat(value), null, 12);
            m930 m930Var3 = (m930) k930Var2.c;
            try {
                ct10 ct10VarI3 = m930Var3.i();
                if (ct10VarI3 != null) {
                    bt10 bt10Var3 = (bt10) ct10VarI3.u();
                    bt10Var3.k();
                    ((ct10) bt10Var3.c).A0(value);
                    m930Var3.n((ct10) bt10Var3.i());
                }
            } catch (Exception e3) {
                y.b("UserDataManagerProto", "cannot performUpdateUserData", e3);
            }
            tfj.i(tfjVar2, "OauthTokenHandlerImpl", "writing auth type: written", null, 12);
        }
        i64 i64Var = i64.WroteTokensSuccessfully;
        return i64Var == null ? i64.MissingRequiredTokens : i64Var;
    }

    @Override // defpackage.nlh
    public llh a(jn4 jn4Var, xms xmsVar) {
        return ((xh) ((i550) this.e).c).C(jn4Var, xmsVar, (ArrayList) this.d);
    }

    @Override // defpackage.tu3
    public void b(su3 su3Var) {
        ((SparseArray) this.d).put(su3Var.a, su3Var);
    }

    @Override // defpackage.tu3
    public boolean c() throws DatabaseIOException {
        try {
            SQLiteDatabase readableDatabase = ((z1x) this.c).getReadableDatabase();
            String str = (String) this.e;
            str.getClass();
            return pf20.a(readableDatabase, 1, str) != -1;
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // defpackage.mlh
    public void c0(mn4 mn4Var) {
        ((ArrayList) this.c).add(new oeh(new meh(mn4Var)));
    }

    @Override // defpackage.tu3
    public void d(HashMap map) throws DatabaseIOException {
        SparseArray sparseArray = (SparseArray) this.d;
        if (sparseArray.size() == 0) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = ((z1x) this.c).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            for (int i = 0; i < sparseArray.size(); i++) {
                try {
                    su3 su3Var = (su3) sparseArray.valueAt(i);
                    if (su3Var == null) {
                        int iKeyAt = sparseArray.keyAt(i);
                        String str = (String) this.f;
                        str.getClass();
                        writableDatabase.delete(str, "id = ?", new String[]{Integer.toString(iKeyAt)});
                    } else {
                        n(writableDatabase, su3Var);
                    }
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            writableDatabase.setTransactionSuccessful();
            sparseArray.clear();
            writableDatabase.endTransaction();
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // defpackage.tu3
    public void delete() throws DatabaseIOException {
        z1x z1xVar = (z1x) this.c;
        String str = (String) this.e;
        str.getClass();
        try {
            String strConcat = "ExoPlayerCacheIndex".concat(str);
            SQLiteDatabase writableDatabase = z1xVar.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                int i = pf20.a;
                try {
                    String str2 = va20.a;
                    if (DatabaseUtils.queryNumEntries(writableDatabase, "sqlite_master", "tbl_name = ?", new String[]{"ExoPlayerVersions"}) > 0) {
                        writableDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", new String[]{Integer.toString(1), str});
                    }
                    writableDatabase.execSQL("DROP TABLE IF EXISTS ".concat(strConcat));
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (SQLException e) {
                    throw new DatabaseIOException(e);
                }
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e2) {
            throw new DatabaseIOException(e2);
        }
    }

    @Override // defpackage.tu3
    public void e(long j) {
        String hexString = Long.toHexString(j);
        this.e = hexString;
        this.f = rr4.l("ExoPlayerCacheIndex", hexString);
    }

    @Override // defpackage.tu3
    public void f(HashMap map) throws DatabaseIOException {
        try {
            SQLiteDatabase writableDatabase = ((z1x) this.c).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                z(writableDatabase);
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    n(writableDatabase, (su3) it.next());
                }
                writableDatabase.setTransactionSuccessful();
                ((SparseArray) this.d).clear();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // defpackage.tu3
    public void g(su3 su3Var, boolean z) {
        SparseArray sparseArray = (SparseArray) this.d;
        int i = su3Var.a;
        if (z) {
            sparseArray.delete(i);
        } else {
            sparseArray.put(i, null);
        }
    }

    @Override // defpackage.tu3
    public void h(HashMap map, SparseArray sparseArray) throws DatabaseIOException {
        z1x z1xVar = (z1x) this.c;
        ln1.F(((SparseArray) this.d).size() == 0);
        try {
            SQLiteDatabase readableDatabase = z1xVar.getReadableDatabase();
            String str = (String) this.e;
            str.getClass();
            if (pf20.a(readableDatabase, 1, str) != 1) {
                SQLiteDatabase writableDatabase = z1xVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    z(writableDatabase);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            SQLiteDatabase readableDatabase2 = z1xVar.getReadableDatabase();
            String str2 = (String) this.f;
            str2.getClass();
            Cursor cursorQuery = readableDatabase2.query(str2, g, null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    int i = cursorQuery.getInt(0);
                    String string = cursorQuery.getString(1);
                    string.getClass();
                    map.put(string, new su3(i, string, k3l.C(new DataInputStream(new ByteArrayInputStream(cursorQuery.getBlob(2))))));
                    sparseArray.put(i, string);
                } catch (Throwable th2) {
                    if (cursorQuery == null) {
                        throw th2;
                    }
                    try {
                        cursorQuery.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            cursorQuery.close();
        } catch (SQLiteException e) {
            map.clear();
            sparseArray.clear();
            throw new DatabaseIOException(e);
        }
    }

    @Override // defpackage.gc6
    public prj i(zz9 zz9Var) {
        zz9Var.getClass();
        return new ye6((qzi) this.d, (e23) this.f, (qj2) this.e, zz9Var);
    }

    @Override // defpackage.gc6
    public ygz j() {
        return (ef6) this.c;
    }

    public synchronized void k(wgh wghVar, moa moaVar) {
        wd wdVar = (wd) ((HashMap) this.d).put(wghVar, new wd(wghVar, moaVar, (ReferenceQueue) this.e));
        if (wdVar != null) {
            wdVar.c = null;
            wdVar.clear();
        }
    }

    @Override // defpackage.llh
    public void l() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 3:
                ArrayList arrayList = (ArrayList) this.d;
                if (!arrayList.isEmpty()) {
                    ((HashMap) ((i550) this.e).d).put((dvk) obj, arrayList);
                }
                break;
            case 13:
                ((ov9) this.d).l();
                ((ArrayList) ((n640) this.e).c).add(new xg1((hg1) CollectionsKt.x0((ArrayList) this.f)));
                break;
            default:
                ov9 ov9Var = (ov9) this.f;
                ckl cklVar = (ckl) this.e;
                ArrayList arrayList2 = (ArrayList) obj;
                lc20 lc20VarM = psg.M(cklVar, (x9l) ov9Var.f);
                if (lc20VarM != null) {
                    HashMap map = (HashMap) ov9Var.c;
                    List listW = a930.w(arrayList2);
                    vmh type = lc20VarM.getType();
                    type.getClass();
                    listW.getClass();
                    map.put(cklVar, new x410(listW, type));
                    break;
                } else if (((xh) ov9Var.d).A((jn4) ov9Var.g) && Intrinsics.f(cklVar.b(), "value")) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        if (obj2 instanceof xg1) {
                            arrayList3.add(obj2);
                        }
                    }
                    List list = (List) ov9Var.h;
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        list.add((hg1) ((xg1) it.next()).a);
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.llh
    public void m(ckl cklVar, mn4 mn4Var) {
        ((ov9) this.c).m(cklVar, mn4Var);
    }

    public void n(SQLiteDatabase sQLiteDatabase, su3 su3Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        k3l.O(su3Var.e, new DataOutputStream(byteArrayOutputStream));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(su3Var.a));
        contentValues.put(Action.KEY_ATTRIBUTE, su3Var.b);
        contentValues.put("metadata", byteArray);
        String str = (String) this.f;
        str.getClass();
        sQLiteDatabase.replaceOrThrow(str, null, contentValues);
    }

    public boolean o() {
        synchronized (this) {
            if (((AtomicBoolean) this.e).get()) {
                return false;
            }
            ((AtomicInteger) this.d).incrementAndGet();
            return true;
        }
    }

    public void p(wd wdVar) {
        iat iatVar;
        synchronized (this) {
            ((HashMap) this.d).remove(wdVar.a);
            if (wdVar.b && (iatVar = wdVar.c) != null) {
                ((zna) this.f).e(wdVar.a, new moa(iatVar, true, false, wdVar.a, (zna) this.f));
            }
        }
    }

    public void q() {
        synchronized (this) {
            if (((AtomicBoolean) this.e).compareAndSet(false, true)) {
                Unit unit = Unit.a;
                while (((AtomicInteger) this.d).get() != 0) {
                }
                ((pbs) this.c).invoke();
                ((AtomicBoolean) this.f).compareAndSet(false, true);
            }
        }
    }

    public void r() {
        Object value;
        e6x e6xVar = (e6x) this.c;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, vf7.a));
    }

    public Context s() {
        return (Context) this.c;
    }

    public Object t(h40 h40Var, boolean z, yk6 yk6Var) {
        if (z || !h40Var.f) {
            return h40Var.g ? u(h40Var.a, yk6Var) : new qne(nne.a, null);
        }
        return v(h40Var, yk6Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object u(long j, yk6 yk6Var) {
        x77 x77Var;
        Object fctVar;
        if (yk6Var instanceof x77) {
            x77Var = (x77) yk6Var;
            int i = x77Var.j;
            if ((i & Level.ALL_INT) != 0) {
                x77Var.j = i - Level.ALL_INT;
            } else {
                x77Var = new x77(this, yk6Var);
            }
        } else {
            x77Var = new x77(this, yk6Var);
        }
        Object objG = x77Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = x77Var.j;
        try {
            if (i2 == 0) {
                hzg.W(objG);
                ect ectVar = gct.c;
                if (!((s0o) this.f).isConnected()) {
                    throw NetworkDisconnectedException.b;
                }
                ox50 ox50Var = (ox50) this.c;
                x77Var.j = 1;
                objG = ox50Var.g(j, x77Var);
                if (objG == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objG);
            }
            fctVar = (b40) objG;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            return new rne(a5i.e((b40) fctVar));
        }
        return new qne(thB.equals(NetworkDisconnectedException.b) ? mne.a : lne.a, thB);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0096  */
    /* JADX WARN: Code duplicated, block: B:44:0x0099  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007d, code lost:
    
        if (r10 == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object v(defpackage.h40 r9, defpackage.yk6 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.y77
            if (r0 == 0) goto L13
            r0 = r10
            y77 r0 = (defpackage.y77) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            y77 r0 = new y77
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L39
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r10)     // Catch: java.lang.Throwable -> L87
            goto L80
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r5
        L31:
            h40 r9 = r0.h
            defpackage.hzg.W(r10)     // Catch: java.lang.Throwable -> L37
            goto L53
        L37:
            r10 = move-exception
            goto L58
        L39:
            defpackage.hzg.W(r10)
            ect r10 = defpackage.gct.c     // Catch: java.lang.Throwable -> L37
            java.lang.Object r10 = r8.c     // Catch: java.lang.Throwable -> L37
            ox50 r10 = (defpackage.ox50) r10     // Catch: java.lang.Throwable -> L37
            long r6 = r9.b     // Catch: java.lang.Throwable -> L37
            r0.h = r9     // Catch: java.lang.Throwable -> L37
            r0.k = r4     // Catch: java.lang.Throwable -> L37
            java.lang.Object r10 = r10.c     // Catch: java.lang.Throwable -> L37
            sfk r10 = (defpackage.sfk) r10     // Catch: java.lang.Throwable -> L37
            java.lang.Object r10 = r10.e0(r6, r0)     // Catch: java.lang.Throwable -> L37
            if (r10 != r1) goto L53
            goto L7f
        L53:
            b40 r10 = (defpackage.b40) r10     // Catch: java.lang.Throwable -> L37
            ect r2 = defpackage.gct.c     // Catch: java.lang.Throwable -> L37
            goto L60
        L58:
            ect r2 = defpackage.gct.c
            fct r2 = new fct
            r2.<init>(r10)
            r10 = r2
        L60:
            boolean r2 = r10 instanceof defpackage.fct
            if (r2 != 0) goto L90
            b40 r10 = (defpackage.b40) r10     // Catch: java.lang.Throwable -> L87
            if (r10 == 0) goto L73
            rne r8 = new rne     // Catch: java.lang.Throwable -> L87
            d40 r9 = defpackage.a5i.e(r10)     // Catch: java.lang.Throwable -> L87
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L87
            goto L83
        L73:
            long r9 = r9.a     // Catch: java.lang.Throwable -> L87
            r0.h = r5     // Catch: java.lang.Throwable -> L87
            r0.k = r3     // Catch: java.lang.Throwable -> L87
            java.lang.Object r10 = r8.u(r9, r0)     // Catch: java.lang.Throwable -> L87
            if (r10 != r1) goto L80
        L7f:
            return r1
        L80:
            r8 = r10
            sne r8 = (defpackage.sne) r8     // Catch: java.lang.Throwable -> L87
        L83:
            ect r9 = defpackage.gct.c     // Catch: java.lang.Throwable -> L87
            r10 = r8
            goto L90
        L87:
            r8 = move-exception
            ect r9 = defpackage.gct.c
            fct r9 = new fct
            r9.<init>(r8)
            r10 = r9
        L90:
            java.lang.Throwable r8 = defpackage.gct.b(r10)
            if (r8 != 0) goto L99
            sne r10 = (defpackage.sne) r10
            goto La0
        L99:
            qne r10 = new qne
            lne r9 = defpackage.lne.a
            r10.<init>(r9, r8)
        La0:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n640.v(h40, yk6):java.lang.Object");
    }

    @Override // defpackage.llh
    public void w(ckl cklVar, jn4 jn4Var, ckl cklVar2) {
        ((ov9) this.c).w(cklVar, jn4Var, cklVar2);
    }

    public g1s x() {
        return (g1s) this.f;
    }

    public aih y() {
        return (aih) ((xvh) this.d).getValue();
    }

    public void z(SQLiteDatabase sQLiteDatabase) {
        String str = (String) this.e;
        str.getClass();
        pf20.b(sQLiteDatabase, 1, str);
        String str2 = (String) this.f;
        str2.getClass();
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ".concat(str2));
        sQLiteDatabase.execSQL("CREATE TABLE " + ((String) this.f) + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
    }

    public n640(no6 no6Var, re6 re6Var) {
        this.b = (byte) 21;
        re6Var.getClass();
        this.c = new yqi(new bc6(re6Var, (byte) 0));
        this.d = l3j.J(no6Var, new r36((byte) 10));
        this.e = l3j.J(no6Var, new r36((byte) 11));
        this.f = l3j.J(no6Var, new r36((byte) 12));
    }

    public n640(ftg ftgVar, dbx dbxVar, v2y v2yVar, vy2 vy2Var) {
        this.b = (byte) 20;
        ftgVar.getClass();
        this.c = ftgVar;
        this.d = dbxVar;
        this.e = vy2Var;
        this.f = v2yVar;
    }

    public n640(String str, List list, List list2, ofy ofyVar) {
        this.b = (byte) 6;
        list.getClass();
        list2.getClass();
        ofyVar.getClass();
        this.c = str;
        this.d = list;
        this.e = list2;
        this.f = ofyVar;
    }

    public n640(Context context, zkg zkgVar, v2y v2yVar) {
        this.b = (byte) 24;
        context.getClass();
        zkgVar.getClass();
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
            context.getClass();
        }
        this.c = context;
        this.d = v2yVar;
        byte b = 0;
        this.e = myh.b(new ym6(this, b));
        this.f = myh.b(new zm6(this, zkgVar, b));
    }

    public n640(mgm mgmVar, io6 io6Var, AreaDownloadWorker areaDownloadWorker, sm3 sm3Var) {
        this.b = (byte) 8;
        mgmVar.getClass();
        this.c = mgmVar;
        this.d = io6Var;
        this.e = areaDownloadWorker;
        this.f = sm3Var;
    }

    public n640(bo6 bo6Var, ao6 ao6Var, tfj tfjVar, aa9 aa9Var) {
        this.b = (byte) 25;
        ao6Var.getClass();
        tfjVar.getClass();
        this.c = bo6Var;
        this.d = ao6Var;
        this.e = tfjVar;
        this.f = aa9Var;
    }

    public n640(vf4 vf4Var, yza yzaVar, ofy ofyVar, io6 io6Var) {
        this.b = (byte) 18;
        yzaVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.c = vf4Var;
        this.d = yzaVar;
        this.e = ofyVar;
        this.f = io6Var;
    }

    public n640(ox50 ox50Var, tab tabVar, qvy qvyVar, s0o s0oVar) {
        this.b = (byte) 26;
        s0oVar.getClass();
        this.c = ox50Var;
        this.d = tabVar;
        this.e = qvyVar;
        this.f = s0oVar;
    }

    public /* synthetic */ n640(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public n640(ga6 ga6Var, ov7 ov7Var, io6 io6Var) {
        this.b = (byte) 28;
        ov7Var.getClass();
        io6Var.getClass();
        this.c = ov7Var;
        this.d = io6Var;
        e6x e6xVarO = al6.O(ga6.a());
        this.e = e6xVarO;
        this.f = oo3.s(e6xVarO);
    }

    public n640(anc ancVar) {
        this.b = (byte) 27;
        this.c = ancVar;
        e6x e6xVarO = al6.O(sh7.a);
        this.d = e6xVarO;
        this.e = oo3.s(e6xVarO);
        this.f = al6.O(null);
    }

    public n640(fp fpVar, bp bpVar, yza yzaVar, ofy ofyVar) {
        this.b = (byte) 5;
        fpVar.getClass();
        bpVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.c = fpVar;
        this.d = bpVar;
        this.e = yzaVar;
        this.f = ofyVar;
    }

    public n640(int i) {
        this.b = (byte) 15;
        ad2 ad2Var = new ad2((byte) 2);
        this.c = ad2Var;
        ad2Var.c = 1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n640(byte b) {
        this(0);
        this.b = b;
        byte b2 = 0;
        switch (b) {
            case 15:
                this.d = new hd20();
                hd20 hd20Var = new hd20();
                hd20Var.a = 1.0f;
                hd20Var.b = 1.0f;
                hd20Var.c = 1.0f;
                this.e = hd20Var;
                this.f = new n030((byte) 1);
                break;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                e6x e6xVarO = al6.O(vf7.a);
                this.c = e6xVarO;
                this.d = oo3.s(e6xVarO);
                m4w m4wVarC = cn1.c(0, 0, null, 7);
                this.e = m4wVarC;
                this.f = m4wVarC;
                break;
            default:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ud(b2));
                this.d = new HashMap();
                this.e = new ReferenceQueue();
                this.c = executorServiceNewSingleThreadExecutor;
                executorServiceNewSingleThreadExecutor.execute(new vd(this, b2));
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n640(hd20 hd20Var, hd20 hd20Var2) {
        this(0);
        this.b = (byte) 15;
        hd20 hd20Var3 = new hd20();
        this.d = hd20Var3;
        hd20 hd20Var4 = new hd20();
        hd20Var4.a = 1.0f;
        hd20Var4.b = 1.0f;
        hd20Var4.c = 1.0f;
        this.e = hd20Var4;
        this.f = new n030((byte) 1);
        hd20Var3.b(hd20Var2);
        ad2 ad2Var = (ad2) this.c;
        int i = ad2Var.c;
        int i2 = i + 1;
        ad2Var.c = i2;
        if (i2 == 0) {
            ad2Var.c = i + 2;
        }
        hd20Var4.b(hd20Var);
        ad2 ad2Var2 = (ad2) this.c;
        int i3 = ad2Var2.c;
        int i4 = i3 + 1;
        ad2Var2.c = i4;
        if (i4 == 0) {
            ad2Var2.c = i3 + 2;
        }
    }

    public n640(pbs pbsVar) {
        this.b = (byte) 19;
        this.c = pbsVar;
        this.d = new AtomicInteger(0);
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
    }

    public n640(o38 o38Var, baw bawVar, ki8 ki8Var, u8h u8hVar) {
        this.b = (byte) 23;
        bawVar.getClass();
        u8hVar.getClass();
        this.c = o38Var;
        this.d = bawVar;
        this.e = ki8Var;
        this.f = u8hVar;
    }

    public n640(ArrayList arrayList, gsy gsyVar, lwh lwhVar, ContentResolver contentResolver) {
        this.b = (byte) 2;
        this.c = gsyVar;
        this.d = lwhVar;
        this.e = contentResolver;
        this.f = arrayList;
    }

    public n640(p44 p44Var, ly3 ly3Var, h04 h04Var, zxm zxmVar) {
        this.b = (byte) 16;
        p44Var.getClass();
        ly3Var.getClass();
        h04Var.getClass();
        zxmVar.getClass();
        this.c = p44Var;
        this.d = ly3Var;
        this.e = h04Var;
        this.f = zxmVar;
    }

    public n640(Context context) {
        this.b = (byte) 11;
        this.c = context != null ? context.getApplicationContext() : null;
        this.e = a0t.f;
        if (context == null) {
            this.f = tc2.f;
        }
    }

    public n640(i550 i550Var, dvk dvkVar) {
        this.b = (byte) 3;
        this.f = i550Var;
        this.b = (byte) 3;
        this.e = i550Var;
        this.c = dvkVar;
        this.d = new ArrayList();
    }

    public n640(xh xhVar, ckl cklVar, ov9 ov9Var) {
        this.b = (byte) 14;
        this.d = xhVar;
        this.e = cklVar;
        this.f = ov9Var;
        this.c = new ArrayList();
    }

    public n640(ov9 ov9Var, n640 n640Var, ArrayList arrayList) {
        this.b = HttpConstants.CR;
        this.d = ov9Var;
        this.e = n640Var;
        this.f = arrayList;
        this.c = ov9Var;
    }

    public n640(qzi qziVar, g23 g23Var, qj2 qj2Var, e23 e23Var) {
        this.b = (byte) 22;
        this.d = qziVar;
        this.e = qj2Var;
        this.f = e23Var;
        this.c = new ef6(qziVar, g23Var, qj2Var);
    }

    public n640(androidx.media3.common.a aVar) {
        this.b = (byte) 9;
        this.c = aVar;
        this.d = null;
        this.e = avy.a;
        this.f = null;
    }

    public n640(AudioTrack audioTrack, pxm pxmVar) {
        this.b = (byte) 10;
        this.c = audioTrack;
        this.d = pxmVar;
        Handler handlerQ = va20.q(null);
        this.e = handlerQ;
        AudioRouting.OnRoutingChangedListener onRoutingChangedListener = new AudioRouting.OnRoutingChangedListener() { // from class: be2
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                n640 n640Var = this.a;
                if (((be2) n640Var.f) == null) {
                    return;
                }
                oy2.F().execute(new s41(n640Var, audioRouting, (byte) 12));
            }
        };
        this.f = onRoutingChangedListener;
        audioTrack.addOnRoutingChangedListener(onRoutingChangedListener, handlerQ);
    }

    public n640(z1x z1xVar) {
        this.b = (byte) 1;
        this.c = z1xVar;
        this.d = new SparseArray();
    }
}
