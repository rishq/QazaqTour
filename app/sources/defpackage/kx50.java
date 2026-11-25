package defpackage;

import android.content.Context;
import android.media.Image;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.view.View;
import androidx.health.platform.client.proto.a;
import com.qazaqtour.invalid.localmunity.feed.review.AddOrEditReviewBottomSheet;
import com.qazaqtour.cmty.collab.lists.ui.decisiondrawer.CollabListDecisionDrawerFragment;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kx50 implements rht, vfy, p61, t5e, cm9, yzg, f9c, hu5, h4e, uw3, swe {
    public static kx50 d;
    public static final s760 e = new s760(6);
    public final /* synthetic */ byte b;
    public Object c;

    public kx50(byte b) {
        this.b = b;
        switch (b) {
            case 4:
                this.c = new AtomicInteger(0);
                break;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                this.c = new lop(10);
                break;
            default:
                si60 si60Var = si60.c;
                vo30 vo30Var = new vo30((Object) new ji60[]{egc.C, e}, (byte) 23);
                Charset charset = ai60.a;
                this.c = vo30Var;
                break;
        }
    }

    public static final kx50 O(Context context) {
        kx50 kx50Var;
        synchronized (kx50.class) {
            try {
                kx50Var = d;
                if (kx50Var == null) {
                    kx50Var = new kx50(context);
                    d = kx50Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return kx50Var;
    }

    @Override // defpackage.rht
    public void A(View view) {
        view.getClass();
        ((AddOrEditReviewBottomSheet) this.c).T();
    }

    public void B(int i, long j) {
        ls4 ls4Var = (ls4) this.c;
        ls4Var.r(i, 1);
        ls4Var.o(j);
    }

    public void C(int i, float f) {
        ls4 ls4Var = (ls4) this.c;
        int iFloatToRawIntBits = Float.floatToRawIntBits(f);
        ls4Var.r(i, 5);
        ls4Var.n(iFloatToRawIntBits);
    }

    public void D(int i, Object obj, iwu iwuVar) {
        ls4 ls4Var = (ls4) this.c;
        ls4Var.r(i, 3);
        iwuVar.e((a) obj, ls4Var.a);
        ls4Var.r(i, 4);
    }

    public void E(int i, int i2) {
        ls4 ls4Var = (ls4) this.c;
        ls4Var.r(i, 0);
        ls4Var.p(i2);
    }

    public void F(int i, long j) {
        ls4 ls4Var = (ls4) this.c;
        ls4Var.r(i, 0);
        ls4Var.t(j);
    }

    public void G(int i, Object obj, iwu iwuVar) {
        ls4 ls4Var = (ls4) this.c;
        a aVar = (a) obj;
        ls4Var.r(i, 2);
        ls4Var.s(aVar.a(iwuVar));
        iwuVar.e(aVar, ls4Var.a);
    }

    public void H(int i, int i2) {
        ls4 ls4Var = (ls4) this.c;
        ls4Var.r(i, 5);
        ls4Var.n(i2);
    }

    public void I(int i, long j) {
        ls4 ls4Var = (ls4) this.c;
        ls4Var.r(i, 1);
        ls4Var.o(j);
    }

    public void J(int i, int i2) {
        ls4 ls4Var = (ls4) this.c;
        ls4Var.r(i, 0);
        ls4Var.s((i2 >> 31) ^ (i2 << 1));
    }

    public void K(int i, long j) {
        ls4 ls4Var = (ls4) this.c;
        ls4Var.r(i, 0);
        ls4Var.t((j >> 63) ^ (j << 1));
    }

    @Override // defpackage.cm9
    public void L(String str, String str2) {
        str.getClass();
        str2.getClass();
        tfj.c(((ofy) ((o38) this.c).g).a(), "DownloadListUseCase", "Connectivity error downloading list item", null, 12);
    }

    public void M(int i, int i2) {
        ls4 ls4Var = (ls4) this.c;
        ls4Var.r(i, 0);
        ls4Var.s(i2);
    }

    public void N(int i, long j) {
        ls4 ls4Var = (ls4) this.c;
        ls4Var.r(i, 0);
        ls4Var.t(j);
    }

    public void P(boolean z) {
        synchronized (kx50.class) {
            try {
                ((f000) this.c).J(Boolean.valueOf(z), "paidv2_publisher_option");
                if (!z) {
                    ((f000) this.c).L("paidv2_creation_time");
                    ((f000) this.c).L("paidv2_id");
                    ((f000) this.c).L("vendor_scoped_gpid_v2_id");
                    ((f000) this.c).L("vendor_scoped_gpid_v2_creation_time");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.hu5
    public void Q() {
        ((gw5) this.c).invoke();
    }

    public bt2 a() {
        return new bt2((Integer) this.c);
    }

    @Override // defpackage.h4e
    public Object apply(Object obj) {
        return (fk) this.c;
    }

    public muo b(bj10 bj10Var) {
        String str = bj10Var.a;
        if (str == null || StringsKt.T(str)) {
            str = null;
        }
        np4 np4VarO = ((xp30) this.c).o(bj10Var.c);
        if (str == null || np4VarO == null) {
            return null;
        }
        String str2 = bj10Var.b;
        x8v x8vVar = bj10Var.d;
        return new muo(str, str2, np4VarO, x8vVar != null ? iym.P(x8vVar) : null);
    }

    public int c() {
        return ((AtomicInteger) this.c).decrementAndGet();
    }

    public String d(String str) {
        t43 t43Var = (t43) this.c;
        str.getClass();
        if (Intrinsics.f(str, i43.QazaqTour.getLayerUid())) {
            return t43Var.a;
        }
        if (Intrinsics.f(str, i43.Satellite.getLayerUid())) {
            return t43Var.b;
        }
        swe.q0.getClass();
        return (String) rwe.b.get(str);
    }

    @Override // defpackage.f9c
    public Object e() {
        ov9 ov9Var = (ov9) this.c;
        return new koa((i0f) ov9Var.b, (i0f) ov9Var.c, (i0f) ov9Var.d, (i0f) ov9Var.f, (zna) ov9Var.g, (zna) ov9Var.h, (ko40) ov9Var.e);
    }

    public int f() {
        return ((AtomicInteger) this.c).get();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x008f  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v13 java.lang.Object, still in use, count: 2, list:
          (r10v13 java.lang.Object) from 0x0044: PHI (r10 I:??) = (r10v5 java.lang.Object), (r10v13 java.lang.Object) binds: [B:18:0x0043, B:28:0x0044] A[DONT_GENERATE, DONT_INLINE]
          (r10v13 java.lang.Object) from 0x0038: CHECK_CAST (r7a) (r10v13 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // defpackage.vfy
    public void g(defpackage.eaz r9, defpackage.ruw r10, defpackage.ivw r11) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kx50.g(eaz, ruw, ivw):void");
    }

    public ByteBuffer h() {
        return ((Image.Plane) this.c).getBuffer();
    }

    @Override // defpackage.cm9
    public void i(String str) {
        tfj.c(((ofy) ((o38) this.c).g).a(), "DownloadListUseCase", rr4.l("Error downloading list item: ", str), null, 12);
    }

    public int j() {
        return ((Image.Plane) this.c).getPixelStride();
    }

    public int k() {
        return ((Image.Plane) this.c).getRowStride();
    }

    public p2d l() {
        return new p2d(((v9) this.c).a(), (byte) 5);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    public sre m() {
        qn0 qn0Var;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.c;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return new sre(qn0.Offline, null);
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            qn0Var = qn0.Unknown;
        } else {
            if (networkCapabilities.hasTransport(1)) {
                qn0Var = qn0.Wifi;
            } else if (networkCapabilities.hasTransport(0)) {
                qn0Var = qn0.Cellular;
            } else {
                int i = Build.VERSION.SDK_INT;
                if (i < 34 || !networkCapabilities.hasTransport(10)) {
                    qn0Var = (i < 34 || networkCapabilities.hasCapability(37)) ? qn0.Unknown : qn0.Constrained;
                } else {
                    qn0Var = qn0.Satellite;
                }
            }
            if (qn0Var == null) {
                qn0Var = qn0.Unknown;
            }
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return new sre(qn0Var, activeNetworkInfo != null ? activeNetworkInfo.getSubtypeName() : null);
    }

    @Override // defpackage.vfy
    public void n(eaz eazVar, ruw ruwVar, hvw hvwVar) {
        byte b = this.b;
        eazVar.getClass();
        ruwVar.getClass();
        switch (b) {
            case 12:
                sl5.g(((sl5) this.c).d, eazVar, new rl5(eazVar, ruwVar, hvwVar, (byte) 0));
                break;
            default:
                i7a i7aVar = (i7a) this.c;
                String id = eazVar.getId();
                id.getClass();
                ne20 ne20Var = (ne20) i7aVar.c;
                v7a v7aVarM = ne20Var.m(id);
                if (v7aVarM != null) {
                    String str = hvwVar.a;
                    str.getClass();
                    String strK = ne20Var.k(eazVar, str);
                    ne20Var.p(strK, v7aVarM);
                    tfj.i((z) i7aVar.d, "EmbraceQueuedPerformanceLogger", u.j("(", eazVar.getId(), ") Mark Start: ", strK), null, 12);
                }
                break;
        }
    }

    public void o(db3 db3Var) {
        ge5 ge5Var = (ge5) this.c;
        db3Var.getClass();
        ge5Var.S(db3Var);
    }

    @Override // defpackage.t5e
    public void onFailure(Throwable th) {
        boolean z = th instanceof TimeoutException;
        tw3 tw3Var = (tw3) this.c;
        if (z) {
            tw3Var.b(th);
        } else {
            tw3Var.a(Collections.EMPTY_LIST);
        }
    }

    @Override // defpackage.t5e
    public void onSuccess(Object obj) {
        List list = (List) obj;
        list.getClass();
        ((tw3) this.c).a(new ArrayList(list));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:1: B:4:0x0009->B:51:?, LOOP_END, SYNTHETIC] */
    public f2l p(d7c d7cVar, o9g o9gVar, int i) {
        int i2;
        lop lopVar = (lop) this.c;
        int i3 = 0;
        f2l f2lVarA0 = null;
        while (true) {
            int i4 = 0;
            while (true) {
                i2 = i4 % 10;
                int i5 = i2 + 10;
                if (i2 == 0 && i4 != 0) {
                    byte[] bArr = lopVar.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i6 = i4 == 0 ? 10 : 1;
                try {
                    d7cVar.J(lopVar.a, i5 - i6, i6);
                    lopVar.M(i2);
                    lopVar.L(i5);
                    if (lopVar.a() < 3) {
                        s4f.c(lopVar.b, lopVar.c, ", limit=", "position=");
                        return null;
                    }
                    int iC = lopVar.C();
                    lopVar.b -= 3;
                    if (iC == 4801587) {
                        lopVar.N(3);
                        int iZ = lopVar.z();
                        if (iZ < 2 || iZ > 4) {
                            if (i4 == 0) {
                                lopVar.c(20);
                            }
                            i4++;
                            if (i4 > i) {
                            }
                        }
                    } else if (cb60.B(lopVar.i()) == -1) {
                        if (i4 == 0) {
                            lopVar.c(20);
                        }
                        i4++;
                        if (i4 > i) {
                        }
                    }
                    d7cVar.l();
                    d7cVar.r(i3);
                    return f2lVarA0;
                } catch (EOFException unused) {
                }
            }
            lopVar.M(i2);
            int i7 = lopVar.b;
            lopVar.N(6);
            int iY = lopVar.y();
            int i8 = iY + 10;
            if (d7cVar.getLength() != -1 && d7cVar.q() + ((long) iY) > d7cVar.getLength()) {
                StringBuilder sbO = fbu.o(i8, "Skipping ID3 tag with tagLength=", " greater than input length=");
                sbO.append(d7cVar.getLength());
                sm30.I("Id3Peeker", sbO.toString());
                d7cVar.l();
                d7cVar.r(i3);
                return f2lVarA0;
            }
            if (f2lVarA0 == null) {
                byte[] bArr2 = new byte[i8];
                System.arraycopy(lopVar.a, i7, bArr2, 0, 10);
                d7cVar.J(bArr2, 10, iY);
                f2lVarA0 = new q9g(o9gVar).a0(i8, bArr2);
            } else {
                d7cVar.r(iY);
            }
            i3 += i8;
        }
    }

    public void q(Integer num) {
        this.c = num;
    }

    public void r(int i, boolean z) {
        ls4 ls4Var = (ls4) this.c;
        ls4Var.r(i, 0);
        ls4Var.k(z ? (byte) 1 : (byte) 0);
    }

    @Override // defpackage.yzg
    public void s() {
        fz9 fz9Var = (fz9) this.c;
        String strR = x9j.R(fz9Var.t);
        i60 i60Var = fz9Var.y;
        if (i60Var != null) {
            ((mgl) i60Var.b).k(strR);
        }
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        pl1 pl1VarA = xfg.a(11);
        z28 z28Var = (z28) this.c;
        pl1VarA.g(g5q.class, z28Var.C);
        pl1VarA.g(ihs.class, z28Var.F);
        pl1VarA.g(iet.class, z28Var.G);
        pl1VarA.g(mgt.class, z28Var.H);
        pl1VarA.g(art.class, z28Var.I);
        pl1VarA.g(net.class, z28Var.K);
        pl1VarA.g(xcp.class, z28Var.L);
        pl1VarA.g(b9y.class, z28Var.R);
        pl1VarA.g(gw4.class, z28Var.T);
        pl1VarA.g(b020.class, z28Var.Z);
        pl1VarA.g(bw4.class, z28Var.G1);
        ((CollabListDecisionDrawerFragment) obj).r = new el20(pl1VarA.d(true));
    }

    @Override // defpackage.uw3
    public Object u(tw3 tw3Var) {
        u5e u5eVar = (u5e) this.c;
        oo3.D("The result can only set once!", u5eVar.c == null);
        u5eVar.c = tw3Var;
        return "FutureChain[" + u5eVar + "]";
    }

    public void v(int i, wr3 wr3Var) {
        ls4 ls4Var = (ls4) this.c;
        ls4Var.r(i, 2);
        ls4Var.m(wr3Var);
    }

    public void w(double d2, int i) {
        ls4 ls4Var = (ls4) this.c;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d2);
        ls4Var.r(i, 1);
        ls4Var.o(jDoubleToRawLongBits);
    }

    public void x(int i, int i2) {
        ls4 ls4Var = (ls4) this.c;
        ls4Var.r(i, 0);
        ls4Var.p(i2);
    }

    @Override // defpackage.vfy
    public void y(eaz eazVar, ruw ruwVar, hvw hvwVar) {
        byte b = this.b;
        eazVar.getClass();
        ruwVar.getClass();
        switch (b) {
            case 12:
                sl5.g(((sl5) this.c).d, eazVar, new rl5(eazVar, ruwVar, hvwVar, (byte) 1));
                break;
            default:
                i7a i7aVar = (i7a) this.c;
                z zVar = (z) i7aVar.d;
                String str = hvwVar.a;
                str.getClass();
                ne20 ne20Var = (ne20) i7aVar.c;
                String strK = ne20Var.k(eazVar, str);
                v7a v7aVarM = ne20Var.m(strK);
                if (v7aVarM == null) {
                    tfj.k(zVar, "EmbraceQueuedPerformanceLogger", u.k("(", eazVar.getId(), ") Mark End  : ", strK, " - Span not found"), null, null, null, 28);
                } else {
                    j740.V(v7aVarM, null, null, 3);
                    tfj.i(zVar, "EmbraceQueuedPerformanceLogger", u.j("(", eazVar.getId(), ") Mark End  : ", strK), null, 12);
                }
                break;
        }
    }

    public void z(int i, int i2) {
        ls4 ls4Var = (ls4) this.c;
        ls4Var.r(i, 5);
        ls4Var.n(i2);
    }

    @Override // defpackage.hu5
    public void e0() {
    }

    @Override // defpackage.hu5
    public void p0() {
    }

    public /* synthetic */ kx50(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public /* synthetic */ kx50(byte b, boolean z) {
        this.b = b;
    }

    public kx50(Context context) {
        this.b = (byte) 0;
        f000 f000Var = f000.e;
        if (f000Var == null) {
            f000Var = new f000(context, (byte) 24);
            f000.e = f000Var;
        }
        this.c = f000Var;
    }

    public kx50(t43 t43Var) {
        this.b = (byte) 28;
        t43Var.getClass();
        this.c = t43Var;
    }

    public kx50(ConnectivityManager connectivityManager) {
        this.b = (byte) 27;
        connectivityManager.getClass();
        this.c = connectivityManager;
    }

    public kx50(hm2 hm2Var) {
        this.b = (byte) 11;
        hm2Var.getClass();
        this.c = hm2Var;
    }

    public kx50(ofy ofyVar) {
        this.b = (byte) 20;
        ofyVar.getClass();
        this.c = ofyVar;
    }

    public kx50(ls4 ls4Var) {
        this.b = (byte) 10;
        Charset charset = cwg.a;
        this.c = ls4Var;
        ls4Var.a = this;
    }
}
