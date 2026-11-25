package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Pair;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.list.bottomsheet.SaveToListBottomSheetFragment;
import com.alltrails.alltrails.ui.recordingdetail.recordingsaveflow.RecordingSaveFlowFragment;
import com.alltrails.model.MapIdentifier;
import com.google.android.gms.ads.internal.client.zzm;
import com.mapbox.common.HttpHeaders;
import io.netty.handler.codec.http.HttpConstants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ftg implements p61, qd9, tgu {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public ftg(Context context, w7i w7iVar, g1s g1sVar, c6x c6xVar, ced cedVar) {
        this.b = (byte) 4;
        context.getClass();
        c6xVar.getClass();
        this.c = myh.b(new zs4(context, (byte) 2));
        byte b = HttpConstants.CR;
        k0 k0Var = new k0(c6xVar, b);
        t4x t4xVarA = i5w.a(2);
        Boolean bool = Boolean.FALSE;
        this.d = oo3.U(k0Var, w7iVar, t4xVarA, bool);
        g1s g1sVarU = oo3.U(new a9(cedVar, this, b), w7iVar, i5w.a(2), bool);
        this.e = g1sVarU;
        Continuation continuation = null;
        this.f = oo3.U(new qz(g1sVarU, (byte) 7), w7iVar, i5w.a(2), ((Boolean) g1sVarU.b.getValue()).booleanValue() ? Integer.valueOf(R.string.community_post_comments_max_characters_reached) : null);
        byte b2 = 5;
        g1s g1sVarU2 = oo3.U(ut3.f0(g1sVarU, new qz(g1sVar, b2), new qz(g1sVar, (byte) 6), cedVar, new k95(b2, continuation, 0 == true ? 1 : 0)), w7iVar, i5w.a(2), j95.Disabled);
        this.g = g1sVarU2;
        this.h = oo3.U(new qz(g1sVarU2, (byte) 8), w7iVar, i5w.a(2), Boolean.valueOf(((j95) g1sVarU2.b.getValue()) == j95.Enabled));
    }

    public static void h(File file) {
        try {
            ect ectVar = gct.c;
            file.delete();
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
    }

    public static void i(ftg ftgVar, MapIdentifier mapIdentifier, cm9 cm9Var, Context context, l8i l8iVar, olw olwVar, cx0 cx0Var, int i) {
        olw olwVar2 = (i & 16) != 0 ? null : olwVar;
        cx0 cx0Var2 = (i & 32) != 0 ? null : cx0Var;
        mapIdentifier.getClass();
        context.getClass();
        l8iVar.getClass();
        y50 y50VarA = ((jp8) ftgVar.e).a();
        m930 m930Var = (m930) ftgVar.c;
        new syj(mapIdentifier, context, (hm2) m930Var.b, new m45(l8iVar, ftgVar, y50VarA, olwVar2, cx0Var2, mapIdentifier, context, cm9Var), (sfk) m930Var.c, (ti00) m930Var.d, cm9Var, l8iVar, (io6) m930Var.e);
    }

    public static String l(ntk ntkVar, Resources resources) {
        double d = ntkVar.a;
        if (d > 1000.0d) {
            String string = resources.getString(R.string.size_in_gb, String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(ntkVar.b().a)}, 1)));
            string.getClass();
            return string;
        }
        String string2 = resources.getString(R.string.size_in_mb, String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)));
        string2.getClass();
        return string2;
    }

    public static String u(ftg ftgVar) {
        String str = (String) qb40.d.c.a(xa40.E9);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("objectId", (Long) ftgVar.f);
            jSONObject.put("eventCategory", (String) ftgVar.c);
            jSONObject.putOpt("event", (String) ftgVar.d);
            jSONObject.putOpt("errorCode", (Integer) ftgVar.g);
            jSONObject.putOpt("rewardType", (String) ftgVar.e);
            jSONObject.putOpt("rewardAmount", (Integer) ftgVar.h);
        } catch (JSONException unused) {
            zvz.W("Could not convert parameters to JSON.");
        }
        return fbu.j(str, "(\"h5adsEvent\",", jSONObject.toString(), ");");
    }

    public f860 A() throws GeneralSecurityException {
        if (((Integer) this.c) == null) {
            vf30.h("AES key size is not set");
            return null;
        }
        if (((Integer) this.d) == null) {
            vf30.h("HMAC key size is not set");
            return null;
        }
        if (((Integer) this.e) == null) {
            vf30.h("iv size is not set");
            return null;
        }
        Integer num = (Integer) this.f;
        if (num == null) {
            vf30.h("tag size is not set");
            return null;
        }
        if (((c860) this.g) == null) {
            vf30.h("hash type is not set");
            return null;
        }
        int iIntValue = num.intValue();
        c860 c860Var = (c860) this.g;
        if (c860Var == c860.d) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num));
            }
        } else if (c860Var == c860.e) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num));
            }
        } else if (c860Var == c860.f) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num));
            }
        } else if (c860Var == c860.g) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num));
            }
        } else {
            if (c860Var != c860.h) {
                vf30.h("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
                return null;
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num));
            }
        }
        return new f860(((Integer) this.c).intValue(), ((Integer) this.d).intValue(), ((Integer) this.e).intValue(), ((Integer) this.f).intValue(), (d860) this.h, (c860) this.g);
    }

    @Override // defpackage.qd9
    public String a() {
        return (String) this.c;
    }

    public cu b() {
        j18 j18Var = (j18) this.d;
        pk5 pk5Var = j18Var.b;
        p28 p28Var = (p28) this.c;
        return gzs.a(pk5Var, (hm2) p28Var.k3.get(), (mk1) j18Var.A.get(), (u8h) p28Var.p4.get());
    }

    @Override // defpackage.qd9
    public y c() {
        return (y) this.h;
    }

    public iu d() {
        j18 j18Var = (j18) this.d;
        pk5 pk5Var = j18Var.b;
        mk1 mk1Var = (mk1) j18Var.A.get();
        cu cuVarB = b();
        p28 p28Var = j18Var.e;
        w9t w9tVar = new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get()));
        w120 w120VarS = s();
        p28 p28Var2 = (p28) this.c;
        return gzs.b(pk5Var, mk1Var, cuVarB, w9tVar, w120VarS, (to6) p28Var2.L2.get(), (baw) p28Var2.S8.get());
    }

    @Override // defpackage.tgu
    public mxt e(qi6 qi6Var, String str, String str2, suw suwVar, ub2 ub2Var, List list) {
        tgu tguVar;
        qi6Var.getClass();
        suwVar.getClass();
        list.getClass();
        auw auwVarA = qi6Var.d().a();
        if (!auwVarA.isValid()) {
            tguVar = (evg) this.d;
        } else if (auwVarA.a() && auwVarA.c().a()) {
            tguVar = (tgu) this.e;
        } else if (!auwVarA.a() || auwVarA.c().a()) {
            tguVar = auwVarA.c().a() ? (tgu) this.g : (tgu) this.h;
        } else {
            tguVar = (tgu) this.f;
        }
        return tguVar.e(qi6Var, str, str2, suwVar, ub2Var, list);
    }

    public i3 f(etg etgVar) {
        String str;
        ltg ltgVar;
        List<nu2> listSingletonList;
        int i;
        st2 st2Var = new st2((String) this.c, (String) this.d, (String) this.e, (ltg) this.h, (mtg) this.g, new rq2());
        h1v h1vVar = (h1v) this.f;
        ArrayList arrayList = new ArrayList();
        Iterator it = h1vVar.c.entrySet().iterator();
        while (true) {
            int i2 = 0;
            if (!it.hasNext()) {
                return etgVar.b(st2Var, h1vVar, arrayList.size() == 1 ? (g1v) arrayList.get(0) : new g1v(arrayList));
            }
            Map.Entry entry = (Map.Entry) it.next();
            yps ypsVar = (yps) entry.getKey();
            tm20 tm20Var = ypsVar.b;
            Logger logger = tm20.d;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = tm20Var.b.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                str = st2Var.b;
                ltgVar = st2Var.e;
                if (!zHasNext) {
                    break;
                }
                nu2 nu2Var = (nu2) it2.next();
                tt2 tt2Var = nu2Var.a;
                ww wwVar = nu2Var.b.a;
                Iterator it3 = it;
                char cCharAt = "*".charAt(i2);
                Iterator it4 = it2;
                if (cCharAt == '*' || cCharAt == '?') {
                    StringBuilder sb = new StringBuilder();
                    char cCharAt2 = "*".charAt(0);
                    if (cCharAt2 == '*' || cCharAt2 == '?') {
                        if (cCharAt2 == '*') {
                            sb.append(".*");
                        } else {
                            sb.append(".");
                        }
                        i = -1;
                    } else {
                        i = 0;
                    }
                    if (i != -1) {
                        sb.append(Pattern.quote("*".substring(i)));
                    }
                    Pattern.compile(sb.toString());
                }
                if (((yw) wwVar).a(st2Var)) {
                    arrayList2.add(nu2Var);
                } else {
                    logger.log(Level.WARNING, "View aggregation " + xw.a(wwVar) + " is incompatible with instrument " + str + " of type " + ltgVar);
                }
                i2 = 0;
                it = it3;
                it2 = it4;
            }
            Iterator it5 = it;
            if (arrayList2.isEmpty()) {
                nu2 nu2Var2 = (nu2) tm20Var.a.get(ltgVar);
                Objects.requireNonNull(nu2Var2);
                ww wwVar2 = nu2Var2.b.a;
                if (!((yw) wwVar2).a(st2Var)) {
                    logger.log(Level.WARNING, "Instrument default aggregation " + xw.a(wwVar2) + " is incompatible with instrument " + str + " of type " + ltgVar);
                    nu2Var2 = tm20.c;
                }
                listSingletonList = Collections.singletonList(nu2Var2);
            } else {
                listSingletonList = Collections.unmodifiableList(arrayList2);
            }
            for (nu2 nu2Var3 : listSingletonList) {
                ww wwVar3 = nu2Var3.b.a;
                if (ot9.a != wwVar3) {
                    dr4 dr4Var = h1vVar.a.a;
                    new AtomicReference().set(nu2Var3.d);
                    throw null;
                }
            }
            it = it5;
        }
    }

    @Override // defpackage.qd9
    public l8i g() {
        return (Fragment) this.g;
    }

    @Override // defpackage.tgu
    public String getDescription() {
        return (String) this.c;
    }

    public File j() {
        return (File) ((v2y) this.h).getValue();
    }

    public ArrayList k() {
        ArrayList arrayList;
        synchronized (this.d) {
            arrayList = new ArrayList((LinkedHashSet) this.e);
        }
        return arrayList;
    }

    public ArrayList m() {
        ArrayList arrayList;
        ArrayList arrayList2;
        synchronized (this.d) {
            arrayList = new ArrayList();
            arrayList.addAll(k());
            synchronized (this.d) {
                arrayList2 = new ArrayList((LinkedHashSet) this.g);
            }
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    public dbx n() {
        dbx dbxVar;
        v2y v2yVar = (v2y) this.f;
        dbx dbxVar2 = null;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(j()), 8192);
            try {
                qu3 qu3Var = (qu3) r6a.b.b(jq6.h0(tos.b(qu3.class)), bufferedInputStream);
                bufferedInputStream.close();
                dbxVar = new dbx(qu3Var.c, qu3Var.b, qu3Var.a);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(bufferedInputStream, th);
                    throw th2;
                }
            }
        } catch (IllegalArgumentException unused) {
            h(j());
            dbxVar = null;
        } catch (Throwable unused2) {
            dbxVar = null;
        }
        if (dbxVar != null) {
            return dbxVar;
        }
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream((File) v2yVar.getValue()), 8192);
            try {
                mys mysVar = (mys) ((t7a) this.c).a(bufferedInputStream2, mys.Companion.serializer());
                bufferedInputStream2.close();
                dbxVar2 = new dbx(mysVar, o(), null);
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    vbh.o(bufferedInputStream2, th3);
                    throw th4;
                }
            }
        } catch (IllegalArgumentException unused3) {
            h((File) v2yVar.getValue());
        } catch (Throwable unused4) {
        }
        return dbxVar2;
    }

    public String o() {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            fctVar = zxc.c((File) ((v2y) this.g).getValue());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        String str = (String) fctVar;
        if (str == null || str.length() == 0) {
            return null;
        }
        return str;
    }

    public void p(gr5 gr5Var) {
        v2y v2yVar = (v2y) this.g;
        v2y v2yVar2 = (v2y) this.f;
        mys mysVar = gr5Var.a;
        try {
            ((File) this.d).mkdirs();
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream((File) v2yVar2.getValue()), 8192);
            try {
                t7a t7aVar = (t7a) this.c;
                String str = gr5Var.b;
                t7aVar.b(mysVar, jq6.h0(tos.a(mys.class)), bufferedOutputStream);
                Unit unit = Unit.a;
                bufferedOutputStream.close();
                if (str != null) {
                    zxc.d((File) v2yVar.getValue(), str);
                }
                try {
                    if (mysVar == null) {
                        h(j());
                        return;
                    }
                    qu3 qu3Var = new qu3(mysVar, (String) ((h2q) this.e).invoke(), str);
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(j()), 8192);
                    try {
                        r6a r6aVar = r6a.b;
                        egh eghVarH0 = jq6.h0(tos.b(qu3.class));
                        r6aVar.getClass();
                        DataOutputStream dataOutputStream = new DataOutputStream(bufferedOutputStream2);
                        dataOutputStream.writeLong(r6a.a(eghVarH0.getDescriptor()));
                        eghVarH0.serialize(new f88(dataOutputStream, r6aVar.a), qu3Var);
                        dataOutputStream.flush();
                        bufferedOutputStream2.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            vbh.o(bufferedOutputStream2, th);
                            throw th2;
                        }
                    }
                } catch (Exception unused) {
                    h(j());
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    vbh.o(bufferedOutputStream, th3);
                    throw th4;
                }
            }
        } catch (Exception unused2) {
            h((File) v2yVar2.getValue());
            h((File) v2yVar.getValue());
            h(j());
        }
    }

    public void q() {
        y yVar = (y) this.h;
        if (yVar.F((String) this.c) == null) {
            DialogFragment dialogFragment = (DialogFragment) ((Function0) this.e).invoke();
            ((Function1) this.f).invoke(dialogFragment);
            ((Function2) this.d).invoke(dialogFragment, yVar);
        }
    }

    public String r(String str) {
        StringBuilder sbV = d6e.v(str, "{descriptor=");
        sbV.append(new st2((String) this.c, (String) this.d, (String) this.e, (ltg) this.h, (mtg) this.g, new rq2()));
        sbV.append("}");
        return sbV.toString();
    }

    public w120 s() {
        pk5 pk5Var = ((j18) this.d).b;
        p28 p28Var = (p28) this.c;
        return gzs.h(pk5Var, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        switch (this.b) {
            case 5:
                RecordingSaveFlowFragment recordingSaveFlowFragment = (RecordingSaveFlowFragment) obj;
                w18 w18Var = (w18) this.e;
                recordingSaveFlowFragment.t = w18Var.e();
                recordingSaveFlowFragment.w = (z18) ((dor) this.f).get();
                recordingSaveFlowFragment.y = (t18) w18Var.W.get();
                recordingSaveFlowFragment.A = (u18) w18Var.X.get();
                recordingSaveFlowFragment.C = (a28) ((dor) this.g).get();
                recordingSaveFlowFragment.E = il9.a((dor) this.h);
                break;
            default:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA = xfg.a(16);
                j18 j18Var = (j18) this.d;
                pl1VarA.g(g5q.class, j18Var.k);
                pl1VarA.g(ihs.class, j18Var.n);
                pl1VarA.g(iet.class, j18Var.o);
                pl1VarA.g(mgt.class, j18Var.p);
                pl1VarA.g(art.class, j18Var.q);
                pl1VarA.g(net.class, j18Var.s);
                pl1VarA.g(xcp.class, j18Var.t);
                pl1VarA.g(b9y.class, j18Var.z);
                pl1VarA.g(htn.class, (z38) this.f);
                pl1VarA.g(ky1.class, j18Var.W);
                pl1VarA.g(emn.class, j18Var.Z);
                pl1VarA.g(wpn.class, j18Var.i1);
                pl1VarA.g(jrn.class, j18Var.y1);
                pl1VarA.g(geo.class, j18Var.z1);
                pl1VarA.g(cph.class, j18Var.A1);
                pl1VarA.g(bju.class, (z38) this.g);
                saveToListBottomSheetFragment.s = new el20(pl1VarA.d(true));
                p28 p28Var = (p28) this.c;
                p28Var.o2();
                saveToListBottomSheetFragment.v = d();
                saveToListBottomSheetFragment.w = (tfj) p28Var.D2.get();
                saveToListBottomSheetFragment.x = new xcj((hz0) p28Var.T2.get(), (byte) 0);
                saveToListBottomSheetFragment.y = (ys00) ((dor) this.h).get();
                break;
        }
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return r(ftg.class.getSimpleName());
            default:
                return super.toString();
        }
    }

    public void v(int i) {
        if (i != 16 && i != 24 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.c = Integer.valueOf(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean w(zzm zzmVar, String str, tj50 tj50Var, uj50 uj50Var) {
        hs50 hs50Var;
        xd50 xd50Var = (xd50) this.f;
        mj50 mj50Var = (mj50) xd50Var.d;
        av40 av40Var = (av40) this.d;
        m170 m170Var = g470.A.c;
        Context context = (Context) this.e;
        final byte b = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (m170.g(context) && zzmVar.t == null) {
            zvz.T("Failed to load the ad because app ID is missing.");
            av40Var.a().execute(new Runnable(this) { // from class: wj50
                public final /* synthetic */ ftg c;

                {
                    this.c = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    ftg ftgVar = this.c;
                    switch (b2) {
                        case 0:
                            ((sj50) ((xd50) ftgVar.f).e).b1(qq50.e(4, null, null));
                            break;
                        default:
                            ((sj50) ((xd50) ftgVar.f).e).b1(qq50.e(6, null, null));
                            break;
                    }
                }
            });
            return false;
        }
        final byte b2 = 1;
        if (str == null) {
            zvz.T("Ad unit ID should not be null for NativeAdLoader.");
            av40Var.a().execute(new Runnable(this) { // from class: wj50
                public final /* synthetic */ ftg c;

                {
                    this.c = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    ftg ftgVar = this.c;
                    switch (b3) {
                        case 0:
                            ((sj50) ((xd50) ftgVar.f).e).b1(qq50.e(4, null, null));
                            break;
                        default:
                            ((sj50) ((xd50) ftgVar.f).e).b1(qq50.e(6, null, null));
                            break;
                    }
                }
            });
            return false;
        }
        nq50.b(context, zzmVar.g);
        if (((Boolean) qb40.d.c.a(xa40.C8)).booleanValue() && zzmVar.g) {
            ((ec50) av40Var.v.g()).f(true);
        }
        int i = ((vj50) tj50Var).a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZza = fa50.PUBLIC_API_CALL.zza();
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        Bundle bundleA = ha50.a(new Pair(strZza, lValueOf), new Pair(fa50.DYNAMITE_ENTER.zza(), lValueOf));
        cq50 cq50Var = (cq50) this.c;
        cq50Var.a = zzmVar;
        cq50Var.t = bundleA;
        cq50Var.m = i;
        dq50 dq50VarA = cq50Var.a();
        ds50 ds50VarC = cs50.c(context, gs50.c(dq50VarA), 8, zzmVar);
        uw40 uw40Var = dq50VarA.n;
        if (uw40Var != null) {
            mj50Var.g(uw40Var);
        }
        av40 av40Var2 = av40Var.b;
        m050 m050Var = new m050();
        m050Var.a = context;
        m050Var.b = dq50VarA;
        m050 m050Var2 = new m050(m050Var);
        e18 e18Var = new e18();
        e18Var.h(mj50Var, av40Var.a());
        vu40 vu40Var = new vu40(av40Var2, new gfz((Object) null, (byte) 14), new i550(xd50Var.c, (Object) mj50Var.a(), (byte) (objArr3 == true ? 1 : 0)), new kdw((byte) 23), new b350(e18Var), m050Var2, new gfz((byte) 22), null, null);
        if (((Boolean) xb40.c.e()).booleanValue()) {
            hs50Var = (hs50) vu40Var.e.g();
            hs50Var.i(8);
            hs50Var.b(zzmVar.q);
            hs50Var.f(zzmVar.n);
        } else {
            hs50Var = null;
        }
        ((pq50) av40Var.J.g()).b(1);
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) av40Var.d.g();
        nz40 nz40Var = (nz40) vu40Var.B.g();
        qr50 qr50VarA = nz40Var.a(nz40Var.b());
        kz40 kz40Var = new kz40(pp40Var, scheduledExecutorService, qr50VarA);
        this.h = kz40Var;
        qr50VarA.k(new d660(qr50VarA, new f000(kz40Var, new f2w((byte) 19, (Object) this, uj50Var, (Object) hs50Var, (Object) ds50VarC, (Object) vu40Var, false), objArr2 == true ? 1 : 0, (byte) 15), objArr == true ? 1 : 0), pp40Var);
        return true;
    }

    public void x(int i) {
        if (i < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(i)));
        }
        this.d = Integer.valueOf(i);
    }

    public void y(int i) {
        if (i < 12 || i > 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", Integer.valueOf(i)));
        }
        this.e = Integer.valueOf(i);
    }

    public void z(int i) {
        if (i < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i)));
        }
        this.f = Integer.valueOf(i);
    }

    public ftg(String str, String str2, String str3, String str4, String str5, List list) {
        this.b = (byte) 19;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.h = str5;
        this.g = list;
    }

    public ftg(av40 av40Var, Context context, xd50 xd50Var, cq50 cq50Var) {
        this.b = (byte) 21;
        this.d = av40Var;
        this.e = context;
        this.f = xd50Var;
        this.c = cq50Var;
        this.g = av40Var.c();
        cq50Var.r = (mj50) xd50Var.d;
    }

    public ftg(byte b) {
        this.b = b;
        switch (b) {
            case 22:
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.h = d860.f;
                break;
            default:
                this.c = new mgl(0);
                this.d = new mgl(0);
                this.e = new mgl("");
                y9a y9aVar = y9a.b;
                this.f = new mgl(y9aVar);
                this.g = new mgl(y9aVar);
                this.h = new mgl("");
                break;
        }
    }

    public ftg(evg evgVar, tgu tguVar, tgu tguVar2, tgu tguVar3, tgu tguVar4) {
        this.b = HttpConstants.CR;
        this.d = evgVar;
        this.e = tguVar;
        this.f = tguVar2;
        this.g = tguVar3;
        this.h = tguVar4;
        String description = tguVar.getDescription();
        String description2 = tguVar2.getDescription();
        this.c = rr4.r(rr4.w("ParentBased{root:AlwaysOnSampler,remoteParentSampled:", description, ",remoteParentNotSampled:", description2, ",localParentSampled:"), tguVar3.getDescription(), ",localParentNotSampled:", tguVar4.getDescription(), "}");
    }

    public ftg(sg8 sg8Var, uy0 uy0Var, d03 d03Var, wz2 wz2Var, rmj rmjVar, zz2 zz2Var) {
        this.b = (byte) 7;
        sg8Var.getClass();
        uy0Var.getClass();
        d03Var.getClass();
        wz2Var.getClass();
        rmjVar.getClass();
        this.c = sg8Var;
        this.d = uy0Var;
        this.e = d03Var;
        this.f = wz2Var;
        this.g = rmjVar;
        this.h = zz2Var;
    }

    public ftg(hm2 hm2Var, sfk sfkVar, cgn cgnVar, v1k v1kVar, j1k j1kVar, xi50 xi50Var) {
        this.b = (byte) 11;
        hm2Var.getClass();
        sfkVar.getClass();
        cgnVar.getClass();
        v1kVar.getClass();
        j1kVar.getClass();
        this.c = hm2Var;
        this.d = sfkVar;
        this.e = cgnVar;
        this.f = v1kVar;
        this.g = j1kVar;
        this.h = xi50Var;
    }

    public ftg(t7a t7aVar, File file, h2q h2qVar) {
        this.b = (byte) 15;
        t7aVar.getClass();
        this.c = t7aVar;
        this.d = file;
        this.e = h2qVar;
        final byte b = 0;
        this.f = myh.b(new Function0(this) { // from class: hzs
            public final /* synthetic */ ftg c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                ftg ftgVar = this.c;
                switch (b2) {
                    case 0:
                        return new File((File) ftgVar.d, "most_recent_response");
                    case 1:
                        return new File((File) ftgVar.d, HttpHeaders.ETAG);
                    default:
                        return new File((File) ftgVar.d, "cached_config");
                }
            }
        });
        final byte b2 = 1;
        this.g = myh.b(new Function0(this) { // from class: hzs
            public final /* synthetic */ ftg c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                ftg ftgVar = this.c;
                switch (b3) {
                    case 0:
                        return new File((File) ftgVar.d, "most_recent_response");
                    case 1:
                        return new File((File) ftgVar.d, HttpHeaders.ETAG);
                    default:
                        return new File((File) ftgVar.d, "cached_config");
                }
            }
        });
        final byte b3 = 2;
        this.h = myh.b(new Function0(this) { // from class: hzs
            public final /* synthetic */ ftg c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                ftg ftgVar = this.c;
                switch (b4) {
                    case 0:
                        return new File((File) ftgVar.d, "most_recent_response");
                    case 1:
                        return new File((File) ftgVar.d, HttpHeaders.ETAG);
                    default:
                        return new File((File) ftgVar.d, "cached_config");
                }
            }
        });
    }

    public ftg(String str, Fragment fragment, Function2 function2, Function0 function0, Function1 function1) {
        this.b = (byte) 9;
        fragment.getClass();
        this.c = str;
        this.d = function2;
        this.e = function0;
        this.f = function1;
        this.g = fragment;
        y childFragmentManager = fragment.getChildFragmentManager();
        childFragmentManager.getClass();
        this.h = childFragmentManager;
        r2j.L(this, function1);
    }

    public ftg(fa faVar, ofy ofyVar, n92 n92Var, s7s s7sVar, io6 io6Var, to6 to6Var) {
        this.b = (byte) 1;
        faVar.getClass();
        ofyVar.getClass();
        n92Var.getClass();
        s7sVar.getClass();
        io6Var.getClass();
        to6Var.getClass();
        this.c = faVar;
        this.d = ofyVar;
        this.e = n92Var;
        this.f = s7sVar;
        this.g = io6Var;
        this.h = to6Var;
    }

    public /* synthetic */ ftg(String str) {
        this.b = (byte) 20;
        this.c = str;
    }

    public ftg(HashMap map, String str, byte[] bArr, HashMap map2, byte[] bArr2, String str2) {
        this.b = (byte) 10;
        this.e = map;
        this.c = str;
        this.f = bArr;
        this.g = map2;
        this.h = bArr2;
        this.d = str2;
    }

    public ftg(o220 o220Var, hqe hqeVar, wou wouVar, tnt tntVar, s9 s9Var, io6 io6Var) {
        this.b = (byte) 16;
        o220Var.getClass();
        wouVar.getClass();
        s9Var.getClass();
        io6Var.getClass();
        this.c = o220Var;
        this.d = hqeVar;
        this.e = wouVar;
        this.f = tntVar;
        this.g = s9Var;
        this.h = io6Var;
    }

    public ftg(m930 m930Var, v1k v1kVar, jp8 jp8Var, k3l k3lVar, k3l k3lVar2, mgm mgmVar) {
        this.b = (byte) 8;
        v1kVar.getClass();
        mgmVar.getClass();
        this.c = m930Var;
        this.d = v1kVar;
        this.e = jp8Var;
        this.f = k3lVar;
        this.g = k3lVar2;
        this.h = mgmVar;
    }

    public ftg(String str, ltg ltgVar, mtg mtgVar, h1v h1vVar) {
        this.b = (byte) 0;
        this.d = "";
        this.e = "";
        this.c = str;
        this.h = ltgVar;
        this.g = mtgVar;
        this.f = h1vVar;
    }

    public ftg(hz0 hz0Var, dpe dpeVar, ya30 ya30Var, jp8 jp8Var, to6 to6Var, io6 io6Var) {
        this.b = (byte) 18;
        hz0Var.getClass();
        dpeVar.getClass();
        ya30Var.getClass();
        to6Var.getClass();
        io6Var.getClass();
        this.c = hz0Var;
        this.d = dpeVar;
        this.e = ya30Var;
        this.f = jp8Var;
        this.g = to6Var;
        this.h = io6Var;
    }

    public ftg(dmv dmvVar) {
        this.b = (byte) 3;
        this.d = new Object();
        this.e = new LinkedHashSet();
        this.f = new LinkedHashSet();
        this.g = new LinkedHashSet();
        this.h = new r24(this);
        this.c = dmvVar;
    }

    public ftg(lre lreVar, s9 s9Var, o220 o220Var, om9 om9Var) {
        this.b = (byte) 12;
        lreVar.getClass();
        s9Var.getClass();
        o220Var.getClass();
        om9Var.getClass();
        this.c = lreVar;
        this.d = s9Var;
        this.e = o220Var;
        this.f = om9Var;
        this.g = cn1.b(0, 1, im3.DROP_OLDEST);
        this.h = new ConcurrentHashMap();
    }

    public ftg(el20 el20Var, q28 q28Var, baw bawVar, xpu xpuVar, ypu ypuVar, ofy ofyVar, v030 v030Var) {
        this.b = (byte) 17;
        q28Var.getClass();
        bawVar.getClass();
        ofyVar.getClass();
        v030Var.getClass();
        this.c = el20Var;
        this.d = q28Var;
        this.e = bawVar;
        this.f = xpuVar;
        this.g = ofyVar;
        this.h = v030Var;
    }

    public ftg(no6 no6Var, lfc lfcVar, mj6 mj6Var, in3 in3Var) {
        this.b = (byte) 2;
        this.c = no6Var;
        this.d = lfcVar;
        this.e = mj6Var;
        this.f = in3Var;
    }

    public ftg(p28 p28Var, w18 w18Var, pw5 pw5Var, RecordingSaveFlowFragment recordingSaveFlowFragment) {
        this.b = (byte) 5;
        this.d = p28Var;
        this.e = w18Var;
        this.c = recordingSaveFlowFragment;
        byte b = 21;
        this.f = gdw.a(new e08(p28Var, this, 0, b));
        this.g = gdw.a(new e08(p28Var, this, 1, b));
        this.h = il9.b(new e08(p28Var, this, 2, b));
    }

    public ftg(p28 p28Var, j18 j18Var) {
        this.b = (byte) 6;
        this.c = p28Var;
        this.d = j18Var;
        this.e = new z38(p28Var, j18Var, this, 1, (byte) 4);
        byte b = 4;
        this.f = new z38(p28Var, j18Var, this, 0, b);
        this.g = new z38(p28Var, j18Var, this, 2, b);
        this.h = gdw.a(new z38(p28Var, j18Var, this, 3, b));
    }
}
