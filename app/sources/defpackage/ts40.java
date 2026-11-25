package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.util.SparseBooleanArray;
import com.google.android.gms.internal.ads.zzaa;
import com.google.android.gms.internal.ads.zzba;
import com.mapbox.common.HttpHeaders;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ts40 implements qe60, ku60 {
    public static final AtomicInteger v = new AtomicInteger(0);
    public static final AtomicInteger w = new AtomicInteger(0);
    public final Context b;
    public final ps40 c;
    public final z570 d;
    public final lr40 e;
    public final WeakReference f;
    public final uc50 g;
    public bu60 h;
    public ByteBuffer i;
    public boolean j;
    public ir40 k;
    public int l;
    public int m;
    public long n;
    public final String o;
    public final int p;
    public Integer r;
    public final ArrayList s;
    public volatile qs40 t;
    public final Object q = new Object();
    public final HashSet u = new HashSet();

    /* JADX WARN: Code duplicated, block: B:25:0x0113  */
    /* JADX WARN: Code duplicated, block: B:26:0x0115  */
    /* JADX WARN: Code duplicated, block: B:29:0x011a  */
    public ts40(Context context, lr40 lr40Var, gt40 gt40Var, Integer num) {
        final boolean z;
        wx50 wx50Var;
        wx50 f000Var;
        this.b = context;
        this.e = lr40Var;
        this.r = num;
        this.f = new WeakReference(gt40Var);
        ps40 ps40Var = new ps40();
        this.c = ps40Var;
        z570 z570Var = new z570(context);
        this.d = z570Var;
        if (zvz.P()) {
            zvz.N("SimpleExoPlayerAdapter initialize ".concat(toString()));
        }
        v.incrementAndGet();
        vl40 vl40Var = new vl40(context, new vo30((Object) this, (byte) 9));
        final byte b = 1;
        i150.f(!vl40Var.b);
        vl40Var.f = new w030((Object) z570Var, (byte) 23);
        i150.f(!vl40Var.b);
        byte b2 = 29;
        vl40Var.g = new gfz(ps40Var, b2);
        i150.f(!vl40Var.b);
        vl40Var.b = true;
        bu60 bu60Var = new bu60(vl40Var);
        this.h = bu60Var;
        bu60Var.e.h();
        bu60Var.d.n2(this);
        final byte b3 = 0;
        this.l = 0;
        this.n = 0L;
        this.m = 0;
        this.s = new ArrayList();
        this.t = null;
        String strE = gt40Var != null ? gt40Var.E() : null;
        this.o = (String) (strE == null ? dz50.b : new vz50(strE)).b();
        this.p = gt40Var != null ? gt40Var.d() : 0;
        final String strX = g470.A.c.x(context, gt40Var.o().b);
        byte b4 = 16;
        if (!this.j || this.i.limit() <= 0) {
            qa40 qa40Var = xa40.X1;
            qb40 qb40Var = qb40.d;
            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                if (((Boolean) qb40Var.c.a(xa40.P1)).booleanValue()) {
                    z = true;
                } else if (lr40Var.i) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (lr40Var.i) {
                z = true;
            } else {
                z = false;
            }
            if (lr40Var.l) {
                wx50Var = new wx50(this) { // from class: ss40
                    public final /* synthetic */ ts40 c;

                    {
                        this.c = this;
                    }

                    @Override // defpackage.wx50
                    /* JADX INFO: renamed from: b */
                    public final uy50 mo406b() {
                        byte b5 = b3;
                        boolean z2 = z;
                        ts40 ts40Var = this.c;
                        switch (b5) {
                            case 0:
                                ts40 ts40Var2 = true != z2 ? null : ts40Var;
                                lr40 lr40Var2 = ts40Var.e;
                                return new at40(strX, ts40Var2, lr40Var2.d, lr40Var2.e, lr40Var2.m, lr40Var2.n);
                            case 1:
                                ts40 ts40Var3 = true != z2 ? null : ts40Var;
                                lr40 lr40Var3 = ts40Var.e;
                                os40 os40Var = new os40(strX, ts40Var3, lr40Var3.d, lr40Var3.e, lr40Var3.h);
                                ts40Var.u.add(new WeakReference(os40Var));
                                return os40Var;
                            default:
                                n4g n4gVar = new n4g((byte) 1);
                                ts40 ts40Var4 = true == z2 ? ts40Var : null;
                                lr40 lr40Var4 = ts40Var.e;
                                e860 e860Var = new e860(strX, lr40Var4.d, lr40Var4.e, true, n4gVar);
                                if (ts40Var4 != null) {
                                    e860Var.b(ts40Var4);
                                }
                                return e860Var;
                        }
                    }
                };
            } else if (lr40Var.h > 0) {
                wx50Var = new wx50(this) { // from class: ss40
                    public final /* synthetic */ ts40 c;

                    {
                        this.c = this;
                    }

                    @Override // defpackage.wx50
                    /* JADX INFO: renamed from: b */
                    public final uy50 mo406b() {
                        byte b5 = b;
                        boolean z2 = z;
                        ts40 ts40Var = this.c;
                        switch (b5) {
                            case 0:
                                ts40 ts40Var2 = true != z2 ? null : ts40Var;
                                lr40 lr40Var2 = ts40Var.e;
                                return new at40(strX, ts40Var2, lr40Var2.d, lr40Var2.e, lr40Var2.m, lr40Var2.n);
                            case 1:
                                ts40 ts40Var3 = true != z2 ? null : ts40Var;
                                lr40 lr40Var3 = ts40Var.e;
                                os40 os40Var = new os40(strX, ts40Var3, lr40Var3.d, lr40Var3.e, lr40Var3.h);
                                ts40Var.u.add(new WeakReference(os40Var));
                                return os40Var;
                            default:
                                n4g n4gVar = new n4g((byte) 1);
                                ts40 ts40Var4 = true == z2 ? ts40Var : null;
                                lr40 lr40Var4 = ts40Var.e;
                                e860 e860Var = new e860(strX, lr40Var4.d, lr40Var4.e, true, n4gVar);
                                if (ts40Var4 != null) {
                                    e860Var.b(ts40Var4);
                                }
                                return e860Var;
                        }
                    }
                };
            } else {
                final byte b5 = 2;
                wx50Var = new wx50(this) { // from class: ss40
                    public final /* synthetic */ ts40 c;

                    {
                        this.c = this;
                    }

                    @Override // defpackage.wx50
                    /* JADX INFO: renamed from: b */
                    public final uy50 mo406b() {
                        byte b6 = b5;
                        boolean z2 = z;
                        ts40 ts40Var = this.c;
                        switch (b6) {
                            case 0:
                                ts40 ts40Var2 = true != z2 ? null : ts40Var;
                                lr40 lr40Var2 = ts40Var.e;
                                return new at40(strX, ts40Var2, lr40Var2.d, lr40Var2.e, lr40Var2.m, lr40Var2.n);
                            case 1:
                                ts40 ts40Var3 = true != z2 ? null : ts40Var;
                                lr40 lr40Var3 = ts40Var.e;
                                os40 os40Var = new os40(strX, ts40Var3, lr40Var3.d, lr40Var3.e, lr40Var3.h);
                                ts40Var.u.add(new WeakReference(os40Var));
                                return os40Var;
                            default:
                                n4g n4gVar = new n4g((byte) 1);
                                ts40 ts40Var4 = true == z2 ? ts40Var : null;
                                lr40 lr40Var4 = ts40Var.e;
                                e860 e860Var = new e860(strX, lr40Var4.d, lr40Var4.e, true, n4gVar);
                                if (ts40Var4 != null) {
                                    e860Var.b(ts40Var4);
                                }
                                return e860Var;
                        }
                    }
                };
            }
            f000Var = lr40Var.i ? new f000(this, wx50Var, HttpConstants.CR) : wx50Var;
            ByteBuffer byteBuffer = this.i;
            if (byteBuffer != null && byteBuffer.limit() > 0) {
                byte[] bArr = new byte[this.i.limit()];
                this.i.get(bArr);
                f000Var = new m330(f000Var, bArr, (byte) 10);
            }
        } else {
            byte[] bArr2 = new byte[this.i.limit()];
            this.i.get(bArr2);
            f000Var = new qvy(bArr2, b4);
        }
        this.g = new uc50(f000Var, new w030(((Boolean) qb40.d.c.a(xa40.l)).booleanValue() ? new kdw(b4) : new ypu((byte) 17), b2));
    }

    public static gm60[] s(ts40 ts40Var, Handler handler, tp60 tp60Var, tp60 tp60Var2) {
        Context context = ts40Var.b;
        lp3 lp3Var = new lp3();
        lp3Var.c = context;
        lp3Var.d = yx60.c;
        i150.f(!lp3Var.b);
        lp3Var.b = true;
        char c = 0;
        if (((gv50) lp3Var.e) == null) {
            r070 r070Var = new r070();
            r070Var.m = 0;
            r070Var.o = 0;
            r070Var.p = 0;
            byte[] bArr = vi50.f;
            r070Var.n = bArr;
            r070Var.q = bArr;
            bw40 bw40Var = new bw40();
            bw40Var.c = 1.0f;
            bw40Var.d = 1.0f;
            jt40 jt40Var = jt40.e;
            bw40Var.e = jt40Var;
            bw40Var.f = jt40Var;
            bw40Var.g = jt40Var;
            bw40Var.h = jt40Var;
            ByteBuffer byteBuffer = ku40.a;
            bw40Var.k = byteBuffer;
            bw40Var.l = byteBuffer.asShortBuffer();
            bw40Var.m = byteBuffer;
            bw40Var.b = -1;
            gv50 gv50Var = new gv50();
            ku40[] ku40VarArr = {r070Var, bw40Var};
            gv50Var.b = ku40VarArr;
            System.arraycopy(new ku40[0], 0, ku40VarArr, 0, 0);
            gv50Var.c = r070Var;
            gv50Var.d = bw40Var;
            lp3Var.e = gv50Var;
        }
        if (((oz60) lp3Var.f) == null) {
            lp3Var.f = new oz60(context);
        }
        q070 q070Var = new q070(context, new i51(context, c), handler, tp60Var2, new o070(lp3Var));
        Context context2 = ts40Var.b;
        return new gm60[]{q070Var, new x670(context2, new i51(context2, c), handler, tp60Var)};
    }

    @Override // defpackage.ku60
    public final void V(int i) {
        this.m += i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qe60
    public final void a(qu50 qu50Var, s160 s160Var, boolean z) {
        if (qu50Var instanceof rb60) {
            synchronized (this.q) {
                this.s.add((rb60) qu50Var);
            }
        } else if (qu50Var instanceof qs40) {
            this.t = (qs40) qu50Var;
            gt40 gt40Var = (gt40) this.f.get();
            if (((Boolean) qb40.d.c.a(xa40.P1)).booleanValue() && gt40Var != null && this.t.o) {
                HashMap map = new HashMap();
                map.put("gcacheHit", String.valueOf(this.t.q));
                map.put("gcacheDownloaded", String.valueOf(this.t.r));
                m170.l.post(new a6e(gt40Var, map, (byte) 25));
            }
        }
    }

    @Override // defpackage.qe60
    public final void b(s160 s160Var, boolean z, int i) {
        this.l += i;
    }

    @Override // defpackage.ku60
    public final void c(IOException iOException) {
        ir40 ir40Var = this.k;
        if (ir40Var != null) {
            if (this.e.j) {
                ir40Var.c(iOException);
            } else {
                ir40Var.g("onLoadError", iOException);
            }
        }
    }

    @Override // defpackage.ku60
    public final void f(r670 r670Var) {
        gt40 gt40Var = (gt40) this.f.get();
        if (!((Boolean) qb40.d.c.a(xa40.P1)).booleanValue() || gt40Var == null) {
            return;
        }
        HashMap map = new HashMap();
        String str = r670Var.l;
        if (str != null) {
            map.put("audioMime", str);
        }
        String str2 = r670Var.m;
        if (str2 != null) {
            map.put("audioSampleMime", str2);
        }
        String str3 = r670Var.j;
        if (str3 != null) {
            map.put("audioCodec", str3);
        }
        gt40Var.c("onMetadataEvent", map);
    }

    public final void finalize() {
        v.decrementAndGet();
        if (zvz.P()) {
            zvz.N("SimpleExoPlayerAdapter finalize ".concat(toString()));
        }
    }

    @Override // defpackage.ku60
    public final void g(r670 r670Var) {
        gt40 gt40Var = (gt40) this.f.get();
        if (!((Boolean) qb40.d.c.a(xa40.P1)).booleanValue() || gt40Var == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("frameRate", String.valueOf(r670Var.v));
        map.put("bitRate", String.valueOf(r670Var.i));
        map.put("resolution", r670Var.t + "x" + r670Var.u);
        String str = r670Var.l;
        if (str != null) {
            map.put("videoMime", str);
        }
        String str2 = r670Var.m;
        if (str2 != null) {
            map.put("videoSampleMime", str2);
        }
        String str3 = r670Var.j;
        if (str3 != null) {
            map.put("videoCodec", str3);
        }
        gt40Var.c("onMetadataEvent", map);
    }

    @Override // defpackage.ku60
    public final void i() {
        ir40 ir40Var = this.k;
        if (ir40Var != null) {
            ir40Var.I();
        }
    }

    @Override // defpackage.ku60
    public final void k(gs40 gs40Var) {
        ir40 ir40Var = this.k;
        if (ir40Var != null) {
            ir40Var.d(gs40Var.a, gs40Var.b);
        }
    }

    @Override // defpackage.ku60
    public final void l(zzba zzbaVar) {
        ir40 ir40Var = this.k;
        if (ir40Var != null) {
            ir40Var.g("onPlayerError", zzbaVar);
        }
    }

    public final long o() {
        lpi lpiVarB;
        if (this.t != null && this.t.p) {
            qs40 qs40Var = this.t;
            if (qs40Var.n != null) {
                if (qs40Var.u.get() != -1) {
                    return qs40Var.u.get();
                }
                synchronized (qs40Var) {
                    try {
                        lpiVarB = qs40Var.t;
                        if (lpiVarB == null) {
                            lpiVarB = qp40.a.b(new mh9(qs40Var, (byte) 10));
                            qs40Var.t = lpiVarB;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (lpiVarB.isDone()) {
                    try {
                        qs40Var.u.compareAndSet(-1L, ((Long) qs40Var.t.get()).longValue());
                        return qs40Var.u.get();
                    } catch (InterruptedException | ExecutionException unused) {
                    }
                }
            }
            return -1L;
        }
        synchronized (this.q) {
            while (!this.s.isEmpty()) {
                long j = this.n;
                Map mapC = ((rb60) this.s.remove(0)).c();
                long j2 = 0;
                if (mapC != null) {
                    for (Map.Entry entry : mapC.entrySet()) {
                        if (entry != null) {
                            try {
                                if (entry.getKey() != null && gz50.e(HttpHeaders.CONTENT_LENGTH, (CharSequence) entry.getKey()) && entry.getValue() != null && ((List) entry.getValue()).get(0) != null) {
                                    j2 = Long.parseLong((String) ((List) entry.getValue()).get(0));
                                    break;
                                }
                            } catch (NumberFormatException unused2) {
                                continue;
                            }
                        }
                    }
                }
                this.n = j + j2;
            }
        }
        return this.n;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void p(Uri[] uriArr, ByteBuffer byteBuffer, boolean z) {
        Object r370Var;
        if (this.h != null) {
            this.i = byteBuffer;
            this.j = z;
            int length = uriArr.length;
            if (length == 1) {
                r370Var = r(uriArr[0]);
            } else {
                v170[] v170VarArr = new v170[length];
                for (int i = 0; i < uriArr.length; i++) {
                    v170VarArr[i] = r(uriArr[i]);
                }
                r370Var = new r370(new bz50((byte) 12), v170VarArr);
            }
            bu60 bu60Var = this.h;
            bu60Var.e.h();
            fq60 fq60Var = bu60Var.d;
            fq60Var.i2();
            List listSingletonList = Collections.singletonList(r370Var);
            fq60Var.i2();
            fq60Var.i2();
            fq60Var.X1(fq60Var.U);
            fq60Var.L1();
            fq60Var.C++;
            ArrayList arrayList = fq60Var.q;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                for (int i2 = size - 1; i2 >= 0; i2--) {
                    arrayList.remove(i2);
                }
                q470 q470Var = fq60Var.Y;
                int[] iArr = q470Var.b;
                int[] iArr2 = new int[iArr.length - size];
                int i3 = 0;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    int i5 = iArr[i4];
                    if (i5 < 0 || i5 >= size) {
                        int i6 = i4 - i3;
                        if (i5 >= 0) {
                            i5 -= size;
                        }
                        iArr2[i6] = i5;
                    } else {
                        i3++;
                    }
                }
                fq60Var.Y = new q470(iArr2, new Random(q470Var.a.nextLong()));
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i7 = 0; i7 < listSingletonList.size(); i7++) {
                ys60 ys60Var = new ys60((v170) listSingletonList.get(i7), fq60Var.r);
                arrayList2.add(ys60Var);
                arrayList.add(i7, new aq60(ys60Var.b, ys60Var.a));
            }
            fq60Var.Y = fq60Var.Y.a(arrayList2.size());
            ht60 ht60Var = new ht60(arrayList, fq60Var.Y);
            boolean zO = ht60Var.o();
            int i8 = ht60Var.d;
            if (!zO && i8 < 0) {
                throw new zzaa();
            }
            int iG = ht60Var.g(false);
            at60 at60VarC2 = fq60Var.c2(fq60Var.U, ht60Var, fq60Var.b2(ht60Var, iG, -9223372036854775807L));
            int i9 = at60VarC2.e;
            if (iG != -1 && i9 != 1) {
                i9 = (ht60Var.o() || iG >= i8) ? 4 : 2;
            }
            at60 at60VarE = at60VarC2.e(i9);
            gr60 gr60Var = fq60Var.m;
            long jT = vi50.t(-9223372036854775807L);
            q470 q470Var2 = fq60Var.Y;
            gr60Var.getClass();
            gr60Var.i.a(17, new pq60(arrayList2, q470Var2, iG, jT)).a();
            fq60Var.h2(at60VarE, 0, (fq60Var.U.b.a.equals(at60VarE.b.a) || fq60Var.U.a.o()) ? false : true, 4, fq60Var.Z1(at60VarE), -1);
            bu60 bu60Var2 = this.h;
            bu60Var2.e.h();
            fq60 fq60Var2 = bu60Var2.d;
            fq60Var2.i2();
            fq60Var2.A(fq60Var2.T1());
            at60 at60Var = fq60Var2.U;
            if (at60Var.e == 1) {
                at60 at60VarD = at60Var.d(null);
                at60 at60VarE2 = at60VarD.e(true != at60VarD.a.o() ? 2 : 4);
                fq60Var2.C++;
                Handler handler = fq60Var2.m.i.a;
                vf50 vf50VarE = ch50.e();
                vf50VarE.a = handler.obtainMessage(29);
                vf50VarE.a();
                fq60Var2.h2(at60VarE2, 1, false, 5, -9223372036854775807L, -1);
            }
            w.incrementAndGet();
        }
    }

    public final void q(boolean z) {
        t570 t570Var;
        boolean zEquals;
        if (this.h == null) {
            return;
        }
        int i = 0;
        while (true) {
            bu60 bu60Var = this.h;
            bu60Var.e.h();
            fq60 fq60Var = bu60Var.d;
            fq60Var.i2();
            int length = fq60Var.i.length;
            if (i >= 2) {
                return;
            }
            z570 z570Var = this.d;
            synchronized (z570Var.c) {
                t570Var = z570Var.f;
            }
            t570Var.getClass();
            s570 s570Var = new s570(t570Var);
            boolean z2 = !z;
            SparseBooleanArray sparseBooleanArray = s570Var.s;
            if (sparseBooleanArray.get(i) != z2) {
                if (z) {
                    sparseBooleanArray.delete(i);
                } else {
                    sparseBooleanArray.put(i, true);
                }
            }
            t570 t570Var2 = new t570(s570Var);
            synchronized (z570Var.c) {
                zEquals = z570Var.f.equals(t570Var2);
                z570Var.f = t570Var2;
            }
            if (!zEquals) {
                if (t570Var2.o && z570Var.d == null) {
                    uwm.T("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
                }
                gr60 gr60Var = z570Var.a;
                if (gr60Var != null) {
                    gr60Var.i.c(10);
                }
            }
            i++;
        }
    }

    public final l470 r(Uri uri) {
        m160 m160Var = o160.c;
        g260 g260Var = g260.f;
        List list = Collections.EMPTY_LIST;
        g260 g260Var2 = g260.f;
        ez30 ez30Var = ez30.a;
        o040 o040Var = new o040("", new av30(), uri != null ? new vx30(uri, g260Var2) : null, new ex30(), b340.B);
        int i = this.e.f;
        uc50 uc50Var = this.g;
        uc50Var.c = i;
        o040Var.b.getClass();
        return new l470(o040Var, (wx50) uc50Var.d, (w030) uc50Var.e, (l060) uc50Var.f, uc50Var.c);
    }

    public final long t() {
        if (this.t != null && this.t.p && this.t.q) {
            return Math.min(this.l, this.t.s);
        }
        return 0L;
    }

    @Override // defpackage.ku60
    public final void z(int i) {
        ir40 ir40Var = this.k;
        if (ir40Var != null) {
            ir40Var.e(i);
        }
    }

    @Override // defpackage.ku60
    public final /* synthetic */ void m(zh8 zh8Var) {
    }

    @Override // defpackage.ku60
    public final /* synthetic */ void n(int i) {
    }

    @Override // defpackage.ku60
    public final /* synthetic */ void d(gu60 gu60Var, w270 w270Var) {
    }

    @Override // defpackage.qe60
    public final void h(s160 s160Var, boolean z) {
    }

    @Override // defpackage.ku60
    public final /* synthetic */ void j(x0 x0Var, ne20 ne20Var) {
    }

    @Override // defpackage.ku60
    public final /* synthetic */ void e(gu60 gu60Var, int i, long j) {
    }
}
