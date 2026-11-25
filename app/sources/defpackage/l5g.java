package defpackage;

import android.graphics.Bitmap;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import android.webkit.MimeTypeMap;
import ch.qos.logback.classic.Level;
import coil.network.HttpException;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.IOException;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l5g implements cvc {
    public static final at3 f = new at3(true, true, -1, -1, false, false, false, -1, -1, false, false, false, null);
    public static final at3 g = new at3(true, false, -1, -1, false, false, false, -1, -1, true, false, false, null);
    public final String a;
    public final dbo b;
    public final xvh c;
    public final xvh d;
    public final boolean e;

    public l5g(String str, dbo dboVar, xvh xvhVar, xvh xvhVar2, boolean z) {
        this.a = str;
        this.b = dboVar;
        this.c = xvhVar;
        this.d = xvhVar2;
        this.e = z;
    }

    public static String d(String str, usk uskVar) {
        String strB;
        String str2 = uskVar != null ? uskVar.a : null;
        if ((str2 == null || c.t(str2, HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE, false)) && (strB = i.b(MimeTypeMap.getSingleton(), str)) != null) {
            return strB;
        }
        if (str2 != null) {
            return StringsKt.m0(';', str2, str2);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c6 A[Catch: Exception -> 0x01f4, TryCatch #4 {Exception -> 0x01f4, blocks: (B:88:0x01c0, B:90:0x01c6, B:92:0x01eb, B:94:0x01f0, B:93:0x01ee, B:98:0x01f9, B:99:0x01fe), top: B:118:0x01c0 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01eb A[Catch: Exception -> 0x01f4, TryCatch #4 {Exception -> 0x01f4, blocks: (B:88:0x01c0, B:90:0x01c6, B:92:0x01eb, B:94:0x01f0, B:93:0x01ee, B:98:0x01f9, B:99:0x01fe), top: B:118:0x01c0 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01ee A[Catch: Exception -> 0x01f4, TryCatch #4 {Exception -> 0x01f4, blocks: (B:88:0x01c0, B:90:0x01c6, B:92:0x01eb, B:94:0x01f0, B:93:0x01ee, B:98:0x01f9, B:99:0x01fe), top: B:118:0x01c0 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01f9 A[Catch: Exception -> 0x01f4, TryCatch #4 {Exception -> 0x01f4, blocks: (B:88:0x01c0, B:90:0x01c6, B:92:0x01eb, B:94:0x01f0, B:93:0x01ee, B:98:0x01f9, B:99:0x01fe), top: B:118:0x01c0 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v14 */
    @Override // defpackage.cvc
    public final Object a(Continuation continuation) throws Exception {
        k5g k5gVar;
        r1s r1sVarA;
        ju3 ju3VarA;
        Object objB;
        s1s s1sVar;
        r1s r1sVar;
        kbt kbtVar;
        l5g l5gVar;
        kbt kbtVar2;
        pbt pbtVar;
        b98 b98Var;
        if (continuation instanceof k5g) {
            k5gVar = (k5g) continuation;
            int i = k5gVar.m;
            if ((i & Level.ALL_INT) != 0) {
                k5gVar.m = i - Level.ALL_INT;
            } else {
                k5gVar = new k5g(this, (yk6) continuation);
            }
        } else {
            k5gVar = new k5g(this, (yk6) continuation);
        }
        Object obj = k5gVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        ?? r2 = k5gVar.m;
        byte b = 2;
        try {
            if (r2 == 0) {
                hzg.W(obj);
                dbo dboVar = this.b;
                boolean readEnabled = dboVar.n.getReadEnabled();
                String str = this.a;
                if (!readEnabled || (s1sVar = (s1s) this.d.getValue()) == null) {
                    r1sVarA = null;
                } else {
                    String str2 = dboVar.i;
                    if (str2 == null) {
                        str2 = str;
                    }
                    r1sVarA = s1sVar.a(str2);
                }
                if (r1sVarA != null) {
                    mxc mxcVarC = c();
                    uh9 uh9Var = r1sVarA.b;
                    if (uh9Var.c) {
                        throw new IllegalStateException("snapshot is closed");
                    }
                    Long l = (Long) mxcVarC.j((oqp) uh9Var.b.c.get(0)).e;
                    if (l != null && l.longValue() == 0) {
                        return new htw(g(r1sVarA), d(str, null), b98.DISK);
                    }
                    if (!this.e) {
                        nwc nwcVarG = g(r1sVarA);
                        hu3 hu3VarF = f(r1sVarA);
                        return new htw(nwcVarG, d(str, hu3VarF != null ? (usk) hu3VarF.b.getValue() : null), b98.DISK);
                    }
                    ju3VarA = new iu3(e(), f(r1sVarA)).a();
                    hu3 hu3Var = ju3VarA.b;
                    if (ju3VarA.a == null && hu3Var != null) {
                        return new htw(g(r1sVarA), d(str, (usk) hu3Var.b.getValue()), b98.DISK);
                    }
                } else {
                    ju3VarA = new iu3(e(), null).a();
                }
                n6t n6tVar = ju3VarA.a;
                n6tVar.getClass();
                k5gVar.h = this;
                k5gVar.i = r1sVarA;
                k5gVar.j = ju3VarA;
                k5gVar.m = 1;
                objB = b(n6tVar, k5gVar);
                if (objB == vo6Var) {
                }
                return vo6Var;
            }
            if (r2 != 1) {
                if (r2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kbtVar = (kbt) k5gVar.j;
                r1sVar = k5gVar.i;
                l5gVar = k5gVar.h;
                try {
                    hzg.W(obj);
                    kbtVar2 = (kbt) obj;
                    try {
                        Bitmap.Config[] configArr = i.a;
                        pbtVar = kbtVar2.h;
                        if (pbtVar != null) {
                            throw new IllegalStateException("response body == null");
                        }
                        l5gVar.getClass();
                        atw atwVar = new atw(pbtVar.source(), new da8(l5gVar.b.a, b), null);
                        String strD = d(l5gVar.a, pbtVar.contentType());
                        if (kbtVar2.i != null) {
                            b98Var = b98.NETWORK;
                        } else {
                            b98Var = b98.DISK;
                        }
                        return new htw(atwVar, strD, b98Var);
                    } catch (Exception e) {
                        e = e;
                        kbtVar = kbtVar2;
                        try {
                            i.a(kbtVar);
                            throw e;
                        } catch (Exception e2) {
                            e = e2;
                            r2 = r1sVar;
                            if (r2 != 0) {
                                i.a(r2);
                            }
                            throw e;
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    i.a(kbtVar);
                    throw e;
                }
            }
            ju3 ju3Var = (ju3) k5gVar.j;
            r1sVarA = k5gVar.i;
            l5g l5gVar2 = k5gVar.h;
            hzg.W(obj);
            ju3VarA = ju3Var;
            this = l5gVar2;
            objB = obj;
            kbt kbtVar3 = (kbt) objB;
            Bitmap.Config[] configArr2 = i.a;
            pbt pbtVar2 = kbtVar3.h;
            if (pbtVar2 == null) {
                throw new IllegalStateException("response body == null");
            }
            try {
                r1s r1sVarH = this.h(r1sVarA, ju3VarA.a, kbtVar3, ju3VarA.b);
                String str3 = this.a;
                try {
                    if (r1sVarH != null) {
                        nwc nwcVarG2 = this.g(r1sVarH);
                        hu3 hu3VarF2 = this.f(r1sVarH);
                        return new htw(nwcVarG2, d(str3, hu3VarF2 != null ? (usk) hu3VarF2.b.getValue() : null), b98.NETWORK);
                    }
                    if (pbtVar2.source().request(1L)) {
                        return new htw(new atw(pbtVar2.source(), new da8(this.b.a, b), null), d(str3, pbtVar2.contentType()), kbtVar3.i != null ? b98.NETWORK : b98.DISK);
                    }
                    i.a(kbtVar3);
                    n6t n6tVarE = this.e();
                    k5gVar.h = this;
                    k5gVar.i = r1sVarH;
                    k5gVar.j = kbtVar3;
                    k5gVar.m = 2;
                    Object objB2 = this.b(n6tVarE, k5gVar);
                    if (objB2 != vo6Var) {
                        r1sVar = r1sVarH;
                        obj = objB2;
                        l5gVar = this;
                        kbtVar = kbtVar3;
                        kbtVar2 = (kbt) obj;
                        Bitmap.Config[] configArr3 = i.a;
                        pbtVar = kbtVar2.h;
                        if (pbtVar != null) {
                            throw new IllegalStateException("response body == null");
                        }
                        l5gVar.getClass();
                        atw atwVar2 = new atw(pbtVar.source(), new da8(l5gVar.b.a, b), null);
                        String strD2 = d(l5gVar.a, pbtVar.contentType());
                        if (kbtVar2.i != null) {
                            b98Var = b98.NETWORK;
                        } else {
                            b98Var = b98.DISK;
                        }
                        return new htw(atwVar2, strD2, b98Var);
                    }
                    return vo6Var;
                } catch (Exception e4) {
                    r1sVar = r1sVarH;
                    e = e4;
                    kbtVar = kbtVar3;
                    i.a(kbtVar);
                    throw e;
                }
            } catch (Exception e5) {
                e = e5;
                r1sVar = r1sVarA;
            }
        } catch (Exception e6) {
            e = e6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(n6t n6tVar, yk6 yk6Var) throws IOException {
        j5g j5gVar;
        kbt kbtVarExecute;
        if (yk6Var instanceof j5g) {
            j5gVar = (j5g) yk6Var;
            int i = j5gVar.j;
            if ((i & Level.ALL_INT) != 0) {
                j5gVar.j = i - Level.ALL_INT;
            } else {
                j5gVar = new j5g(this, yk6Var);
            }
        } else {
            j5gVar = new j5g(this, yk6Var);
        }
        Object objO = j5gVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = j5gVar.j;
        if (i2 == 0) {
            hzg.W(objO);
            Bitmap.Config[] configArr = i.a;
            boolean zF = Intrinsics.f(Looper.myLooper(), Looper.getMainLooper());
            xvh xvhVar = this.c;
            if (!zF) {
                xv3 xv3VarNewCall = ((OkHttpClient) xvhVar.getValue()).newCall(n6tVar);
                j5gVar.j = 1;
                d74 d74Var = new d74(1, ozg.b(j5gVar));
                d74Var.q();
                xk6 xk6Var = new xk6(xv3VarNewCall, d74Var, (byte) 0);
                FirebasePerfOkHttpClient.enqueue(xv3VarNewCall, xk6Var);
                d74Var.i(xk6Var);
                objO = d74Var.o();
                if (objO == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (this.b.o.getReadEnabled()) {
                    throw new NetworkOnMainThreadException();
                }
                kbtVarExecute = FirebasePerfOkHttpClient.execute(((OkHttpClient) xvhVar.getValue()).newCall(n6tVar));
            }
            if (!kbtVarExecute.b() || kbtVarExecute.e == 304) {
                return kbtVarExecute;
            }
            pbt pbtVar = kbtVarExecute.h;
            if (pbtVar != null) {
                i.a(pbtVar);
            }
            throw new HttpException(kbtVarExecute);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objO);
        kbtVarExecute = (kbt) objO;
        if (kbtVarExecute.b()) {
        }
        return kbtVarExecute;
    }

    public final mxc c() {
        Object value = this.d.getValue();
        value.getClass();
        return ((s1s) value).a;
    }

    public final n6t e() {
        m6t m6tVar = new m6t();
        m6tVar.h(this.a);
        dbo dboVar = this.b;
        vkf vkfVar = dboVar.j;
        eu3 eu3Var = dboVar.n;
        vkfVar.getClass();
        m6tVar.c = vkfVar.l();
        for (Map.Entry entry : dboVar.k.a.entrySet()) {
            Object key = entry.getKey();
            key.getClass();
            m6tVar.g((Class) key, entry.getValue());
        }
        boolean readEnabled = eu3Var.getReadEnabled();
        boolean readEnabled2 = dboVar.o.getReadEnabled();
        if (!readEnabled2 && readEnabled) {
            m6tVar.c(at3.o);
        } else if (!readEnabled2 || readEnabled) {
            if (!readEnabled2 && !readEnabled) {
                m6tVar.c(g);
            }
        } else if (eu3Var.getWriteEnabled()) {
            m6tVar.c(at3.n);
        } else {
            m6tVar.c(f);
        }
        return m6tVar.b();
    }

    public final hu3 f(r1s r1sVar) throws Throwable {
        Throwable th;
        hu3 hu3Var;
        try {
            mxc mxcVarC = c();
            uh9 uh9Var = r1sVar.b;
            if (uh9Var.c) {
                throw new IllegalStateException("snapshot is closed");
            }
            j1s j1sVarJ = vbh.j(mxcVarC.w((oqp) uh9Var.b.c.get(0)));
            try {
                hu3Var = new hu3(j1sVarJ);
                try {
                    j1sVarJ.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    j1sVarJ.close();
                } catch (Throwable th4) {
                    lza.a(th3, th4);
                }
                th = th3;
                hu3Var = null;
            }
            if (th == null) {
                return hu3Var;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }

    public final nwc g(r1s r1sVar) {
        uh9 uh9Var = r1sVar.b;
        if (uh9Var.c) {
            k530.f("snapshot is closed");
            return null;
        }
        oqp oqpVar = (oqp) uh9Var.b.c.get(1);
        mxc mxcVarC = c();
        String str = this.b.i;
        if (str == null) {
            str = this.a;
        }
        return new nwc(oqpVar, mxcVarC, str, r1sVar);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    public final r1s h(r1s r1sVar, n6t n6tVar, kbt kbtVar, hu3 hu3Var) {
        c6j c6jVar;
        Throwable th;
        oh9 oh9VarB;
        Throwable th2 = null;
        if (this.b.n.getWriteEnabled() && (!this.e || (!n6tVar.a().b && !kbtVar.a().b && !Intrinsics.f(kbtVar.g.f("Vary"), "*")))) {
            byte b = HttpConstants.CR;
            if (r1sVar != null) {
                uh9 uh9Var = r1sVar.b;
                zh9 zh9Var = uh9Var.d;
                synchronized (zh9Var) {
                    uh9Var.close();
                    oh9VarB = zh9Var.b(uh9Var.b.a);
                }
                if (oh9VarB != null) {
                    c6jVar = new c6j(oh9VarB, b);
                } else {
                    c6jVar = null;
                }
            } else {
                s1s s1sVar = (s1s) this.d.getValue();
                if (s1sVar == null) {
                    c6jVar = null;
                } else {
                    String str = this.b.i;
                    if (str == null) {
                        str = this.a;
                    }
                    zh9 zh9Var2 = s1sVar.b;
                    cs3 cs3Var = cs3.e;
                    oh9 oh9VarB2 = zh9Var2.b(hct.s(str).c("SHA-256").e());
                    if (oh9VarB2 != null) {
                        c6jVar = new c6j(oh9VarB2, b);
                    } else {
                        c6jVar = null;
                    }
                }
            }
            if (c6jVar != null) {
                try {
                    try {
                        if (kbtVar.e != 304 || hu3Var == null) {
                            i1s i1sVarI = vbh.i(c().r(((oh9) c6jVar.c).f(0)));
                            try {
                                new hu3(kbtVar).a(i1sVarI);
                                Unit unit = Unit.a;
                                try {
                                    i1sVarI.close();
                                    th = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Throwable th4) {
                                try {
                                    i1sVarI.close();
                                } catch (Throwable th5) {
                                    lza.a(th4, th5);
                                }
                                th = th4;
                            }
                            if (th != null) {
                                throw th;
                            }
                            i1s i1sVarI2 = vbh.i(c().r(((oh9) c6jVar.c).f(1)));
                            try {
                                pbt pbtVar = kbtVar.h;
                                pbtVar.getClass();
                                pbtVar.source().D0(i1sVarI2);
                                try {
                                    i1sVarI2.close();
                                } catch (Throwable th6) {
                                    th2 = th6;
                                }
                            } catch (Throwable th7) {
                                th2 = th7;
                                try {
                                    i1sVarI2.close();
                                } catch (Throwable th8) {
                                    lza.a(th2, th8);
                                }
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                        } else {
                            jbt jbtVarC = kbtVar.c();
                            jbtVarC.f = szr.o(hu3Var.f, kbtVar.g).l();
                            kbt kbtVarA = jbtVarC.a();
                            i1s i1sVarI3 = vbh.i(c().r(((oh9) c6jVar.c).f(0)));
                            try {
                                new hu3(kbtVarA).a(i1sVarI3);
                                Unit unit2 = Unit.a;
                                try {
                                    i1sVarI3.close();
                                } catch (Throwable th9) {
                                    th2 = th9;
                                }
                            } catch (Throwable th10) {
                                th2 = th10;
                                try {
                                    i1sVarI3.close();
                                } catch (Throwable th11) {
                                    lza.a(th2, th11);
                                }
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        r1s r1sVarD = c6jVar.d();
                        i.a(kbtVar);
                        return r1sVarD;
                    } catch (Exception e) {
                        Bitmap.Config[] configArr = i.a;
                        try {
                            ((oh9) c6jVar.c).d(false);
                        } catch (Exception unused) {
                        }
                        throw e;
                    }
                } catch (Throwable th12) {
                    i.a(kbtVar);
                    throw th12;
                }
            }
        } else if (r1sVar != null) {
            i.a(r1sVar);
        }
        return null;
    }
}
