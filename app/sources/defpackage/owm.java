package defpackage;

import android.content.Context;
import android.util.Rational;
import android.util.Size;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.app.QazaqTourApplication;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import com.google.android.material.appbar.AppBarLayout;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class owm implements x3o, z0s, yx4, yzg, rn8, sp00, d5n, p4e, qwp, lq10, two {
    public static final is40 d = new is40(1);
    public final /* synthetic */ byte b;
    public Object c;

    public owm(zgl zglVar) {
        this.b = (byte) 28;
        this.c = zglVar;
        er2 er2Var = bey.U0;
        Class cls = (Class) zglVar.b(er2Var, null);
        if (cls != null && !cls.equals(dbg.class)) {
            ea20.i("Invalid target class configuration for ", this, ": ", cls);
            throw null;
        }
        zglVar.n(mq10.g1, oq10.IMAGE_CAPTURE);
        zglVar.n(er2Var, dbg.class);
        er2 er2Var2 = bey.T0;
        if (zglVar.b(er2Var2, null) == null) {
            zglVar.n(er2Var2, dbg.class.getCanonicalName() + "-" + UUID.randomUUID());
        }
    }

    public static String a0(String str, iwc iwcVar, boolean z) {
        String strTempExtension = z ? iwcVar.tempExtension() : iwcVar.extension;
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - strTempExtension.length();
        if (strReplaceAll.length() > length) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(strReplaceAll.getBytes());
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(String.format("%02x", Byte.valueOf(b)));
                }
                strReplaceAll = sb.toString();
            } catch (NoSuchAlgorithmException unused) {
                strReplaceAll = strReplaceAll.substring(0, length);
            }
        }
        return d6e.B("lottie_cache_", strReplaceAll, strTempExtension);
    }

    public static jxo b0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof jxo) {
                arrayList2.add(obj);
            }
        }
        return (jxo) CollectionsKt.firstOrNull(arrayList2);
    }

    @Override // defpackage.rn8
    public int F(int i, byte[] bArr) throws DefaultImageHeaderParser$Reader$EndOfFileException {
        int i2 = 0;
        int i3 = 0;
        while (i2 < i && (i3 = ((InputStream) this.c).read(bArr, i2, i - i2)) != -1) {
            i2 += i3;
        }
        if (i2 == 0 && i3 == -1) {
            throw new DefaultImageHeaderParser$Reader$EndOfFileException();
        }
        return i2;
    }

    @Override // defpackage.p4e
    public p4e J(ew3 ew3Var) {
        ew3Var.getClass();
        return this;
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        AppBarLayout appBarLayout = (AppBarLayout) this.c;
        WeakHashMap weakHashMap = tj20.a;
        i530 i530Var2 = appBarLayout.getFitsSystemWindows() ? i530Var : null;
        if (!Objects.equals(appBarLayout.h, i530Var2)) {
            appBarLayout.h = i530Var2;
            appBarLayout.setWillNotDraw(!(appBarLayout.s != null && appBarLayout.getTopInset() > 0));
            appBarLayout.requestLayout();
        }
        return i530Var;
    }

    @Override // defpackage.sp00
    public np00 L(c98 c98Var) {
        if (c98Var == c98.MEMORY_CACHE) {
            return j4n.b;
        }
        vs5 vs5Var = (vs5) this.c;
        if (vs5Var != null) {
            return vs5Var;
        }
        vs5 vs5Var2 = new vs5();
        this.c = vs5Var2;
        return vs5Var2;
    }

    @Override // defpackage.lq10
    public mq10 N() {
        return new ebg(ebo.i((zgl) this.c));
    }

    @Override // defpackage.p4e
    public p4e R(y9a y9aVar) {
        y9aVar.getClass();
        return this;
    }

    @Override // defpackage.rn8
    public short T() throws IOException {
        int i = ((InputStream) this.c).read();
        if (i != -1) {
            return (short) i;
        }
        throw new DefaultImageHeaderParser$Reader$EndOfFileException();
    }

    @Override // defpackage.p4e
    public p4e U(vmh vmhVar) {
        vmhVar.getClass();
        return this;
    }

    public void W(int i, int i2, rk5 rk5Var, o7l o7lVar) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1565484218);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        }
        int i5 = i3 | (wceVar.h(this) ? 32 : 16);
        if (wceVar.t0(i5 & 1, (i5 & 19) != 18)) {
            if (i4 != 0) {
                o7lVar = l7l.b;
            }
            o7l o7lVar2 = o7lVar;
            y8x.a.a(new bpy(((oz2) this.c).getText()), u8x.a, o7lVar2, j8x.Mid, m8x.Sm, null, false, wceVar, ((i5 << 6) & 896) | 27696, 224);
            o7lVar = o7lVar2;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy(this, o7lVar, i, i2);
        }
    }

    public void X(int i, int i2, rk5 rk5Var, o7l o7lVar) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1726764938);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i3 | (wceVar.h(this) ? 32 : 16);
        if (wceVar.t0(i5 & 1, (i5 & 19) != 18)) {
            if (i4 != 0) {
                o7lVar = l7l.b;
            }
            o7l o7lVar2 = o7lVar;
            y8x y8xVar = y8x.a;
            bpy bpyVar = new bpy(((oz2) this.c).getText());
            mx8 mx8Var = zfx.a;
            y8xVar.a(bpyVar, new q8x(iz8.d, b29.d), o7lVar2, null, m8x.Sm, null, false, wceVar, ((i5 << 6) & 896) | 24576, 232);
            o7lVar = o7lVar2;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ce1(this, o7lVar, i, i2);
        }
    }

    public dbg Y() {
        zgl zglVar = (zgl) this.c;
        Integer num = (Integer) zglVar.b(ebg.f, null);
        if (num != null) {
            zglVar.n(tbg.y0, num);
        } else {
            abg abgVar = dbg.B;
            er2 er2Var = ebg.g;
            if (Objects.equals(zglVar.b(er2Var, null), 2)) {
                zglVar.n(tbg.y0, 32);
            } else if (Objects.equals(zglVar.b(er2Var, null), 3)) {
                zglVar.n(tbg.y0, 32);
                zglVar.n(tbg.z0, 256);
            } else if (Objects.equals(zglVar.b(er2Var, null), 1)) {
                zglVar.n(tbg.y0, 4101);
                zglVar.n(tbg.A0, cx9.c);
            } else {
                zglVar.n(tbg.y0, 256);
            }
        }
        ebg ebgVar = new ebg(ebo.i(zglVar));
        dcg.H(ebgVar);
        dbg dbgVar = new dbg(ebgVar);
        Size size = (Size) zglVar.b(dcg.F0, null);
        if (size != null) {
            dbgVar.u = new Rational(size.getWidth(), size.getHeight());
        }
        oo3.C((Executor) zglVar.b(a1h.L0, b1h.a()), "The IO executor can't be null");
        er2 er2Var2 = ebg.d;
        if (zglVar.b.containsKey(er2Var2)) {
            Integer num2 = (Integer) zglVar.g(er2Var2);
            if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                i1f.i(num2, "The flash mode is not allowed to set: ");
                return null;
            }
            if (num2.intValue() == 3 && zglVar.b(ebg.l, null) == null) {
                k530.l("A ScreenFlash instance is required for FLASH_MODE_SCREEN but was not found. If value from PreviewView.getScreenFlash() is set to ImageCapture.setScreenFlash(), ensure PreviewView.setScreenFlashWindow() is invoked first.");
                return null;
            }
        }
        return dbgVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public Object Z(String str, String str2, z67 z67Var, yk6 yk6Var) {
        v99 v99Var;
        if (yk6Var instanceof v99) {
            v99Var = (v99) yk6Var;
            int i = v99Var.l;
            if ((i & Level.ALL_INT) != 0) {
                v99Var.l = i - Level.ALL_INT;
            } else {
                v99Var = new v99(this, yk6Var);
            }
        } else {
            v99Var = new v99(this, yk6Var);
        }
        Object objK0 = v99Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = v99Var.l;
        Object[] objArr = 0;
        if (i2 == 0) {
            hzg.W(objK0);
            ya7 ya7Var = (ya7) this.c;
            v99Var.h = str2;
            v99Var.i = z67Var;
            v99Var.l = 1;
            va7 va7Var = ya7Var.a;
            objK0 = ln1.K0(va7Var.c, new qx5(va7Var, str, objArr == true ? 1 : 0, (byte) 17), v99Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z67Var = v99Var.i;
            str2 = v99Var.h;
            hzg.W(objK0);
        }
        ua7 ua7Var = (ua7) objK0;
        if (ua7Var != null) {
            ua7 ua7Var2 = Intrinsics.f(ua7Var.a, str2) ? ua7Var : null;
            if (ua7Var2 != null) {
                return new r99(ua7Var2);
            }
        }
        return z67Var == null ? s99.a : new t99(z67Var);
    }

    @Override // defpackage.p4e
    public q4e build() {
        return (qta) this.c;
    }

    public oog c0(lvw lvwVar, ch6 ch6Var) {
        fh6 fh6Var;
        ch6Var.getClass();
        v12 v12Var = (v12) this.c;
        List list = ch6Var.b;
        ih6 ih6Var = ch6Var.a;
        ArrayList arrayListA = v12Var.a(lvwVar, list);
        jxo jxoVarB0 = b0(arrayListA);
        String str = jxoVarB0 != null ? jxoVarB0.a : null;
        String str2 = jxoVarB0 != null ? jxoVarB0.b : null;
        String str3 = jxoVarB0 != null ? jxoVarB0.c : null;
        ArrayList arrayListL0 = l0(lvwVar, arrayListA);
        List list2 = ih6Var != null ? ih6Var.b : null;
        if (list2 == null) {
            list2 = y9a.b;
        }
        List list3 = list2;
        ArrayList arrayList = new ArrayList(jz4.q(10, list3));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(new b120(((Number) it.next()).longValue()));
        }
        return new oog(str, str2, str3, arrayListL0, arrayList, null, ih6Var != null ? ih6Var.c : null, (ih6Var == null || (fh6Var = ih6Var.d) == null) ? null : new zog(fh6Var.b, fh6Var.a), ih6Var != null ? ih6Var.a : null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p28 d0() {
        rp1 rp1Var = new rp1((QazaqTourApplication) this.c);
        gsv gsvVar = new gsv((byte) 22);
        jy9 jy9Var = new jy9((byte) 23);
        byte b = 24;
        w2l w2lVar = new w2l(b);
        vlf vlfVar = new vlf(b);
        ofj ofjVar = new ofj(b);
        byte b2 = 26;
        byte b3 = 29;
        byte b4 = 5;
        byte b5 = 9;
        byte b6 = 15;
        byte b7 = 19;
        byte b8 = 26;
        return new p28(gsvVar, jy9Var, w2lVar, rp1Var, vlfVar, ofjVar, new jy9(b2), new e3o(b2), new ofj(b3), new hct(b3), new c66((byte) 0), new c56((byte) 1), new c66((byte) 2), new us5(b4, 0 == true ? 1 : 0), new ir5(), new c56(b4), new c66(b4), new pk5((byte) 7), new pk5(b5), new c56(b5), new vo5(), new ug5(), new ga6(), new mr5(), new cv5(), new c66((byte) 12), new ug5(), new us5((byte) 17, false), new pk5(HttpConstants.CR), new c56((byte) 14), new pk5(b6), new c66(b6), new ug5(), new ug5(), new pk5((byte) 16), new sxm(), new egc(), new us5((byte) 3, false), new nv5(), new c66((byte) 18), new c56(b7), new c66(b7), new hw5(), new ug5(), new vs5(), new cv5(), new sx5(), new mr5(), new pw5(), new sx5(), new fv5(), new c66((byte) 6), new nv5(), new i7t(), new c56(b8), new c66(b8), new c56((byte) 27), new s2l(), new cv5(), new gsv((byte) 28), new gjk((byte) 25), new c56((byte) 0), new fv5(), new cv5(), new c56((byte) 16), new pv5(), new vo5(), new ir5(), new ug5(), new c56((byte) 24), new ug5(), new c66((byte) 27), new s7x(), new zgx((byte) 6), new kmu((byte) 0), new gjk((byte) 26), new onu((byte) 1), new ir5(), new mr5(), new ga6(), new hw5(), new ss4((byte) 25), new ir5(), new sx5(), new ir5(), new vo5(), new vo5(), new ss4((byte) 26), new sju((byte) 7), new sju((byte) 3), new fv5(), new cv5(), new fv5(), new hw5(), new mr5(), new us5((byte) 24, false), new fb20((byte) 27), new dwx(), new xpu((byte) 2), new qyx((byte) 0), new xpu((byte) 4), new s7x(), new hw5(), new pv5(), new dwx(), new qyx((byte) 3), new s7x(), new dwx(), new iyu((byte) 8), new u4u((byte) 9), new s7x(), new usu((byte) 3), new dwx());
    }

    public File e0(String str) {
        File file = new File(j0(), a0(str, iwc.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(j0(), a0(str, iwc.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(j0(), a0(str, iwc.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    public sf0 f0() {
        switch (a06.a[((x16) this.c).ordinal()]) {
            case 1:
                return sf0.SuggestedMembersConnectList;
            case 2:
                return sf0.SuggestedMembersOverflow;
            case 3:
                return sf0.SyncedContactsConnectList;
            case 4:
                return sf0.SyncedContactsViewAll;
            case 5:
                return sf0.NewFollowersConnectList;
            case 6:
                return sf0.NewFollowersViewAll;
            case 7:
                return sf0.FollowRequestsConnectList;
            case 8:
                return sf0.FollowRequestsViewAll;
            case 9:
                return sf0.FirstPartyProfileFollowers;
            case 10:
                return sf0.FirstPartyProfileFollowing;
            case 11:
                return sf0.ThirdPartyProfileFollowers;
            case 12:
                return sf0.ThirdPartyProfileFollowing;
            case 13:
                return sf0.ThirdPartyProfileFollowing;
            case 14:
                return sf0.Reactions;
            case 15:
                return sf0.Unknown;
            case 16:
                return sf0.ManageBlockedMembers;
            default:
                k530.a();
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public Object g0(yk6 yk6Var) {
        yi yiVar;
        vsd vsdVar;
        switch (this.b) {
            case 2:
                if (yk6Var instanceof yi) {
                    yiVar = (yi) yk6Var;
                    int i = yiVar.j;
                    if ((i & Level.ALL_INT) != 0) {
                        yiVar.j = i - Level.ALL_INT;
                    } else {
                        yiVar = new yi(this, yk6Var);
                    }
                } else {
                    yiVar = new yi(this, yk6Var);
                }
                Object objF = yiVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = yiVar.j;
                if (i2 == 0) {
                    hzg.W(objF);
                    j6b j6bVar = (j6b) this.c;
                    ri riVar = ri.h;
                    yiVar.j = 1;
                    objF = j6bVar.f(riVar, yiVar);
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
                return Boolean.valueOf(objF == qi.TREATMENT);
            default:
                if (yk6Var instanceof vsd) {
                    vsdVar = (vsd) yk6Var;
                    int i3 = vsdVar.k;
                    if ((i3 & Level.ALL_INT) != 0) {
                        vsdVar.k = i3 - Level.ALL_INT;
                    } else {
                        vsdVar = new vsd(this, yk6Var);
                    }
                } else {
                    vsdVar = new vsd(this, yk6Var);
                }
                Object objP = vsdVar.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = vsdVar.k;
                if (i4 == 0) {
                    hzg.W(objP);
                    p9b p9bVar = (p9b) this.c;
                    vsdVar.h = this;
                    vsdVar.k = 1;
                    objP = ((dte) p9bVar.c).c() instanceof b3r ? p9bVar.p(vsdVar) : Boolean.FALSE;
                    if (objP == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = vsdVar.h;
                    hzg.W(objP);
                }
                boolean zBooleanValue = ((Boolean) objP).booleanValue();
                this.getClass();
                return zBooleanValue ? yvk.INSTANCE : ksd.INSTANCE;
        }
    }

    @Override // defpackage.z0s
    public lq5 getConfig() {
        return (lq5) this.c;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public Object h0(yk6 yk6Var, pau pauVar, List list) {
        eve eveVar;
        List list2;
        dve dveVar;
        w0u w0uVar;
        w0u w0uVar2;
        if (yk6Var instanceof eve) {
            eveVar = (eve) yk6Var;
            int i = eveVar.k;
            if ((i & Level.ALL_INT) != 0) {
                eveVar.k = i - Level.ALL_INT;
            } else {
                eveVar = new eve(this, yk6Var);
            }
        } else {
            eveVar = new eve(this, yk6Var);
        }
        eve eveVar2 = eveVar;
        Object objN = eveVar2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = eveVar2.k;
        if (i2 == 0) {
            hzg.W(objN);
            i550 i550Var = (i550) this.c;
            fve fveVar = fve.b;
            eveVar2.h = list;
            eveVar2.k = 1;
            objN = i550Var.n(list, pauVar, false, fveVar, eveVar2);
            if (objN == vo6Var) {
                return vo6Var;
            }
            list2 = list;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list2 = eveVar2.h;
            hzg.W(objN);
        }
        un3 un3Var = (un3) objN;
        if (un3Var != null) {
            if (un3Var instanceof sn3) {
                dveVar = dve.c;
            } else if (un3Var instanceof tn3) {
                tn3 tn3Var = (tn3) un3Var;
                List list3 = tn3Var.a;
                ArrayList arrayList = new ArrayList(jz4.q(10, list3));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList.add(new z6u((vr7) it.next()));
                }
                dveVar = new dve(arrayList, tn3Var.b);
            }
            if (dveVar.a.isEmpty()) {
                return n7u.c;
            }
            vei veiVarB = a.b();
            b1u b1uVarB = ((vr7) CollectionsKt.U(list2)).b();
            uos uosVar = tos.a;
            ceh cehVarB = uosVar.b(w0u.class);
            if (cehVarB.equals(uosVar.b(w0u.class))) {
                w0uVar = new w0u(b1uVarB.c());
            } else if (cehVarB.equals(uosVar.b(x0u.class))) {
                w0uVar = (w0u) new x0u(b1uVarB.c());
            } else if (cehVarB.equals(uosVar.b(a1u.class))) {
                w0uVar = (w0u) new a1u(b1uVarB.c());
            } else if (cehVarB.equals(uosVar.b(y0u.class))) {
                w0uVar = (w0u) new y0u(b1uVarB.c());
            } else {
                if (!cehVarB.equals(uosVar.b(z0u.class))) {
                    k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(w0u.class).A()));
                    return null;
                }
                w0uVar = (w0u) new z0u(b1uVarB.c());
            }
            f7u f7uVar = new f7u(w0uVar);
            int size = list2.size() - 1;
            b1u b1uVarB2 = ((vr7) CollectionsKt.d0(list2)).b();
            ceh cehVarB2 = uosVar.b(w0u.class);
            if (cehVarB2.equals(uosVar.b(w0u.class))) {
                w0uVar2 = new w0u(b1uVarB2.c());
            } else if (cehVarB2.equals(uosVar.b(x0u.class))) {
                w0uVar2 = (w0u) new x0u(b1uVarB2.c());
            } else if (cehVarB2.equals(uosVar.b(a1u.class))) {
                w0uVar2 = (w0u) new a1u(b1uVarB2.c());
            } else if (cehVarB2.equals(uosVar.b(y0u.class))) {
                w0uVar2 = (w0u) new y0u(b1uVarB2.c());
            } else {
                if (!cehVarB2.equals(uosVar.b(z0u.class))) {
                    k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(w0u.class).A()));
                    return null;
                }
                w0uVar2 = (w0u) new z0u(b1uVarB2.c());
            }
            veiVarB.addAll(iz4.j(f7uVar, new c7u(size, w0uVar2)));
            veiVarB.addAll(dveVar.a);
            return new n7u(a.a(veiVarB), dveVar.b);
        }
        k530.a();
        return null;
    }

    @Override // defpackage.d5n
    public void i(m4n m4nVar, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (m4nVar instanceof ony) {
            ony onyVar = (ony) m4nVar;
            String strY = onyVar.y();
            if (d0a.G(onyVar.b) || (onyVar instanceof is3)) {
                sb.append(strY);
                return;
            } else {
                hdx.a(strY, sb, ony.B(sb));
                return;
            }
        }
        if (m4nVar instanceof d0a) {
            d0a d0aVar = (d0a) m4nVar;
            if (sb.length() > 0) {
                c6y c6yVar = d0aVar.e;
                if ((c6yVar.d || c6yVar.c.equals("br")) && !ony.B(sb)) {
                    sb.append(' ');
                }
            }
        }
    }

    public void i0(View view) {
        if (view.getParent() != null) {
            view.setVisibility(8);
        }
        ((m73) this.c).c(0);
    }

    @Override // defpackage.p4e
    public p4e j(List list) {
        list.getClass();
        return this;
    }

    public File j0() {
        File file = new File(((Context) ((mqe) this.c).c).getCacheDir(), "lottie_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Override // defpackage.qwp
    public void k() {
        nbb nbbVar = ((ExploreFragment) this.c).k;
        if (nbbVar != null) {
            nbbVar.s = null;
            nbbVar.v++;
            nbbVar.B3();
        }
    }

    public synchronized void k0(wze wzeVar) {
        wzeVar.b = null;
        wzeVar.c = null;
        ((ArrayDeque) this.c).offer(wzeVar);
    }

    @Override // defpackage.p4e
    public p4e l(zt8 zt8Var) {
        zt8Var.getClass();
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3  */
    public ArrayList l0(lvw lvwVar, ArrayList arrayList) {
        Object bqgVar;
        Object ypgVar;
        zpg zpgVar;
        Object wpgVar;
        vpg vpgVar;
        kiy kiyVar;
        la6 la6Var;
        lyw lywVar;
        ArrayList<rxo> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!(((rxo) obj) instanceof jxo)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (rxo rxoVar : arrayList2) {
            rxoVar.getClass();
            Object obj2 = null;
            if (rxoVar instanceof axo) {
                ypgVar = upg.a;
            } else if (rxoVar instanceof gxo) {
                gxo gxoVar = (gxo) rxoVar;
                String str = gxoVar.b;
                if (str == null) {
                    str = gxoVar.a;
                    if (str != null || StringsKt.T(str)) {
                        str = null;
                    }
                    if (str == null) {
                        ypgVar = null;
                    }
                } else {
                    if (StringsKt.T(str)) {
                        str = null;
                    }
                    if (str == null) {
                        str = gxoVar.a;
                        if (str != null) {
                            str = null;
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            ypgVar = null;
                        }
                    }
                }
                String str2 = gxoVar.c;
                azw azwVar = gxoVar.d;
                if (azwVar == null) {
                    lywVar = null;
                } else {
                    String str3 = azwVar.b;
                    if (str3 == null || StringsKt.T(str3)) {
                        str3 = null;
                    }
                    String str4 = azwVar.c;
                    if (str4 == null || StringsKt.T(str4)) {
                        str4 = null;
                    }
                    String str5 = azwVar.d;
                    if (str5 == null || StringsKt.T(str5)) {
                        str5 = null;
                    }
                    syw sywVar = azwVar.a;
                    pyw pywVar = sywVar != null ? new pyw(sywVar.a, sywVar.b) : null;
                    lywVar = new lyw(str3, str4, str5, pywVar);
                    if (str3 == null && str4 == null && str5 == null && pywVar == null) {
                        lywVar = null;
                    }
                }
                ypgVar = new xpg(str, str2, lywVar);
            } else if (rxoVar instanceof jxo) {
                ypgVar = null;
            } else if (rxoVar instanceof xwo) {
                xwo xwoVar = (xwo) rxoVar;
                String str6 = xwoVar.a;
                String str7 = xwoVar.b;
                i2p i2pVar = xwoVar.c;
                int i = i2pVar == null ? -1 : fsg.b[i2pVar.ordinal()];
                if (i == -1) {
                    kiyVar = kiy.Primary;
                } else if (i != 1) {
                    if (i != 2) {
                        k530.a();
                        return null;
                    }
                    kiyVar = kiy.Primary;
                } else {
                    kiyVar = kiy.Secondary;
                }
                eq3 eq3Var = xwoVar.d;
                if (eq3Var != null) {
                    String str8 = eq3Var.a;
                    if (str8 == null) {
                        str8 = "";
                    }
                    String str9 = eq3Var.b;
                    la6Var = new la6(str8, str9 != null ? str9 : "");
                } else {
                    la6Var = null;
                }
                ypgVar = new tpg(str6, str7, kiyVar, la6Var);
            } else if (rxoVar instanceof mxo) {
                mxo mxoVar = (mxo) rxoVar;
                ypgVar = new ypg(mxoVar.a, mxoVar.b);
            } else if (rxoVar instanceof bb00) {
                bb00 bb00Var = (bb00) rxoVar;
                List list = bb00Var.c;
                if (list == null) {
                    list = y9a.b;
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    sxo sxoVarC = us5.c((ya00) it.next());
                    if (sxoVarC != null) {
                        arrayList5.add(sxoVarC);
                    }
                }
                two.B(lvwVar, list.size() - arrayList5.size(), list.size());
                if (arrayList5.isEmpty()) {
                    arrayList5 = null;
                }
                if (arrayList5 != null) {
                    Boolean bool = bb00Var.a;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    Boolean bool2 = bb00Var.b;
                    wpgVar = new cqg(arrayList5, zBooleanValue, bool2 != null ? bool2.booleanValue() : false);
                    ypgVar = wpgVar;
                } else {
                    ypgVar = null;
                }
            } else {
                if (rxoVar instanceof d8f) {
                    d8f d8fVar = (d8f) rxoVar;
                    List<rxo> list2 = d8fVar.b;
                    if (list2 == null) {
                        list2 = y9a.b;
                    }
                    ArrayList arrayList6 = new ArrayList();
                    for (rxo rxoVar2 : list2) {
                        if (rxoVar2 instanceof b6y) {
                            b6y b6yVar = (b6y) rxoVar2;
                            vpgVar = new vpg(b6yVar.a, b6yVar.b, b6yVar.c);
                        } else {
                            vpgVar = null;
                        }
                        if (vpgVar != null) {
                            arrayList6.add(vpgVar);
                        }
                    }
                    int size = list2.size() - arrayList6.size();
                    int size2 = list2.size();
                    if (size != 0) {
                        lvwVar.g(Integer.valueOf(size), "page_ui_dropped_group_items");
                        tfj.h(lvwVar.d, "PageUi", fbu.e(size, size2, "Dropped ", " of ", " group item(s)"), null, null, null, 28);
                    }
                    if (arrayList6.isEmpty()) {
                        arrayList6 = null;
                    }
                    if (arrayList6 != null) {
                        wpgVar = new wpg(d8fVar.a, arrayList6);
                        ypgVar = wpgVar;
                    }
                } else if (rxoVar instanceof dir) {
                    dir dirVar = (dir) rxoVar;
                    gir girVar = dirVar.a;
                    if (girVar != null) {
                        int i2 = fsg.a[girVar.ordinal()];
                        if (i2 == 1) {
                            zpgVar = zpg.InProgress;
                        } else {
                            if (i2 != 2) {
                                k530.a();
                                return null;
                            }
                            zpgVar = zpg.Completed;
                        }
                        zpg zpgVar2 = zpgVar;
                        if (zpgVar2 != null) {
                            Integer num = dirVar.b;
                            Integer num2 = dirVar.c;
                            Float f = dirVar.f;
                            if (num != null && num2 != null && f != null) {
                                float fFloatValue = f.floatValue();
                                int iIntValue = num2.intValue();
                                int iIntValue2 = num.intValue();
                                String str10 = dirVar.d;
                                String str11 = dirVar.e;
                                if (str10 != null && str11 != null) {
                                    bqgVar = new aqg(zpgVar2, iIntValue2, iIntValue, str10, str11, fFloatValue);
                                    ypgVar = bqgVar;
                                }
                            }
                        }
                    }
                } else if (rxoVar instanceof nrw) {
                    nrw nrwVar = (nrw) rxoVar;
                    List list3 = nrwVar.a;
                    if (list3 == null || list3.isEmpty()) {
                        list3 = null;
                    }
                    String str12 = nrwVar.b;
                    if (str12 == null || StringsKt.T(str12)) {
                        str12 = null;
                    }
                    if (list3 != null && str12 != null) {
                        bqgVar = new bqg(list3, str12);
                        ypgVar = bqgVar;
                    }
                }
                ypgVar = null;
            }
            if (ypgVar == null) {
                arrayList3.add(rxoVar);
            } else {
                obj2 = ypgVar;
            }
            if (obj2 != null) {
                arrayList4.add(obj2);
            }
        }
        two.G(lvwVar, arrayList3);
        return arrayList4;
    }

    public File m0(String str, InputStream inputStream, iwc iwcVar) throws IOException {
        File file = new File(j0(), a0(str, iwcVar, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }

    @Override // defpackage.rn8
    public int o() {
        return T() | (T() << 8);
    }

    @Override // defpackage.yx4
    public c6x p() {
        return ((bw4) this.c).x;
    }

    @Override // defpackage.c5c
    public zgl r() {
        return (zgl) this.c;
    }

    @Override // defpackage.yzg
    public void s() {
        mgl mglVar;
        mgl mglVar2;
        mgl mglVar3;
        switch (this.b) {
            case 14:
                qt6 qt6Var = (qt6) this.c;
                String strR = x9j.R(qt6Var.w);
                ws6 ws6Var = qt6Var.D;
                if (ws6Var != null && (mglVar = ws6Var.h) != null) {
                    mglVar.k(strR);
                    break;
                }
                break;
            case 23:
                gyd gydVar = (gyd) this.c;
                String strR2 = x9j.R(gydVar.s);
                ihs ihsVar = gydVar.v;
                if (ihsVar != null && (mglVar2 = ihsVar.g) != null) {
                    mglVar2.k(strR2);
                    break;
                }
                break;
            default:
                u8e u8eVar = (u8e) this.c;
                ViewPager2 viewPager2 = u8eVar.s;
                viewPager2.getClass();
                int currentItem = viewPager2.getCurrentItem();
                z8e z8eVar = u8eVar.u;
                if (z8eVar != null && (mglVar3 = z8eVar.e) != null) {
                    mglVar3.k(Integer.valueOf(currentItem));
                    break;
                }
                break;
        }
    }

    @Override // defpackage.rn8
    public long skip(long j) throws IOException {
        InputStream inputStream = (InputStream) this.c;
        if (j < 0) {
            return 0L;
        }
        long j2 = j;
        while (j2 > 0) {
            long jSkip = inputStream.skip(j2);
            if (jSkip <= 0) {
                if (inputStream.read() == -1) {
                    break;
                }
                jSkip = 1;
            }
            j2 -= jSkip;
        }
        return j - j2;
    }

    @Override // defpackage.d5n
    public void u(m4n m4nVar, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if ((m4nVar instanceof d0a) && ((d0a) m4nVar).e.d && (m4nVar.n() instanceof ony) && !ony.B(sb)) {
            sb.append(' ');
        }
    }

    @Override // defpackage.p4e
    public p4e w(zg1 zg1Var) {
        zg1Var.getClass();
        return this;
    }

    @Override // defpackage.p4e
    public p4e D() {
        return this;
    }

    @Override // defpackage.p4e
    public p4e M() {
        return this;
    }

    @Override // defpackage.p4e
    public p4e P() {
        return this;
    }

    @Override // defpackage.p4e
    public p4e V() {
        return this;
    }

    @Override // defpackage.qwp
    public void n() {
    }

    @Override // defpackage.p4e
    public p4e v() {
        return this;
    }

    @Override // defpackage.p4e
    public p4e y() {
        return this;
    }

    @Override // defpackage.p4e
    public p4e A(i6l i6lVar) {
        return this;
    }

    @Override // defpackage.p4e
    public p4e E(eh8 eh8Var) {
        return this;
    }

    @Override // defpackage.p4e
    public p4e I(ckl cklVar) {
        return this;
    }

    @Override // defpackage.p4e
    public p4e q(e3s e3sVar) {
        return this;
    }

    public /* synthetic */ owm(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public owm(byte b) {
        j850 j850Var;
        this.b = b;
        switch (b) {
            case 9:
                this.c = new ArrayDeque(0);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                this(zgl.j());
                break;
            default:
                try {
                    j850Var = (j850) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    j850Var = d;
                }
                a550 a550Var = new a550(is40.b, j850Var);
                Charset charset = ly40.a;
                this.c = a550Var;
                break;
        }
    }

    public owm(mys mysVar) {
        this.b = (byte) 15;
        this.c = mysVar;
        new ConcurrentHashMap();
    }

    public owm(b06 b06Var, x16 x16Var) {
        this.b = HttpConstants.CR;
        this.c = x16Var;
    }

    public owm(j6b j6bVar) {
        this.b = (byte) 2;
        j6bVar.getClass();
        this.c = j6bVar;
    }

    public owm(ya7 ya7Var) {
        this.b = (byte) 17;
        ya7Var.getClass();
        this.c = ya7Var;
    }

    public owm(v12 v12Var, cv5 cv5Var) {
        this.b = (byte) 29;
        this.c = v12Var;
    }

    public owm(bw4 bw4Var) {
        this.b = (byte) 12;
        bw4Var.getClass();
        this.c = bw4Var;
    }

    public /* synthetic */ owm(byte b, boolean z) {
        this.b = b;
    }
}
