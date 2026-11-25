package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.hardware.SensorManager;
import android.location.Location;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.common.a;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xme implements jcg, rgn, g53, s9v, s5e, qcg {
    public Object b;
    public Object c;
    public Object d;

    public xme(byte b) {
        switch (b) {
            case 11:
                this.b = new mgl();
                this.c = new HashMap();
                break;
            case 12:
                v93 v93VarR = v93.r(new k9j());
                this.b = v93VarR;
                this.c = new vf3(v93VarR, (byte) 5);
                this.d = iz4.j(l9j.c, i9j.a, l9j.b);
                break;
            case 17:
                this.b = new rm6();
                e6x e6xVarO = al6.O(null);
                this.c = e6xVarO;
                this.d = oo3.s(e6xVarO);
                break;
            default:
                bxr bxrVar = cxr.b;
                bxrVar.getClass();
                this.b = bxrVar;
                this.c = new byte[16];
                this.d = new byte[8];
                break;
        }
    }

    public static Long E(ctf ctfVar) {
        btf btfVar = ctfVar instanceof btf ? (btf) ctfVar : null;
        if (btfVar != null) {
            return Long.valueOf(btfVar.a);
        }
        return null;
    }

    public static Long i(ctf ctfVar) {
        atf atfVar = ctfVar instanceof atf ? (atf) ctfVar : null;
        if (atfVar != null) {
            return Long.valueOf(atfVar.a);
        }
        return null;
    }

    public void A(sy0 sy0Var) {
        ln1.f0((mj6) this.d, (io6) this.c, null, new hkd(this, sy0Var, null, (byte) 29), 2);
    }

    public void B(dew dewVar) {
        hnc hncVar;
        Continuation continuation = null;
        cew cewVar = dewVar instanceof cew ? (cew) dewVar : null;
        List list = (cewVar == null || (hncVar = cewVar.b) == null) ? null : hncVar.d;
        if (list == null) {
            list = y9a.b;
        }
        if (list.isEmpty()) {
            return;
        }
        ln1.f0((to6) this.b, null, null, new v3k((Object) this, (Object) list, continuation, (byte) 24), 3);
    }

    public double[] C(Uri uri) {
        Object fctVar;
        ucr ucrVar = (ucr) this.b;
        Uri uri2 = (Uri) ((yyq) this.c).invoke(uri);
        if (uri2 == null) {
            return (double[]) ucrVar.invoke(uri);
        }
        try {
            ect ectVar = gct.c;
            fctVar = (double[]) ucrVar.invoke(uri2);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            tfj.h(((ofy) this.d).a(), "ReadExifLocationUseCase", "Unable to read original EXIF location, using plain uri", thB, null, null, 24);
        }
        if (gct.b(fctVar) != null) {
            fctVar = (double[]) ucrVar.invoke(uri);
        }
        return (double[]) fctVar;
    }

    public void D(e1j e1jVar, e1j e1jVar2) {
        Object value;
        j15 j15VarT;
        e6x e6xVar = (e6x) this.c;
        do {
            value = e6xVar.getValue();
            j15 j15Var = (j15) value;
            j15VarT = iaj.T(j15Var, e1jVar, e1jVar2);
            if (Intrinsics.f(j15Var, j15VarT)) {
                return;
            }
        } while (!e6xVar.k(value, j15VarT));
        Iterator it = ((rm6) this.b).iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(j15VarT);
        }
    }

    @Override // defpackage.s9v
    public void a(lop lopVar) {
        long jD;
        long j;
        ((pvy) this.c).getClass();
        String str = va20.a;
        pvy pvyVar = (pvy) this.c;
        synchronized (pvyVar) {
            try {
                long j2 = pvyVar.c;
                jD = j2 != -9223372036854775807L ? j2 + pvyVar.b : pvyVar.d();
            } catch (Throwable th) {
                throw th;
            }
        }
        pvy pvyVar2 = (pvy) this.c;
        synchronized (pvyVar2) {
            j = pvyVar2.b;
        }
        if (jD == -9223372036854775807L || j == -9223372036854775807L) {
            return;
        }
        a aVar = (a) this.b;
        if (j != aVar.u) {
            nud nudVarA = aVar.a();
            nudVarA.t = j;
            a aVar2 = new a(nudVarA);
            this.b = aVar2;
            ((jbz) this.d).d(aVar2);
        }
        int iA = lopVar.a();
        ((jbz) this.d).g(iA, lopVar);
        ((jbz) this.d).a(jD, 1, iA, 0, null);
    }

    @Override // defpackage.s9v
    public void b(pvy pvyVar, e7c e7cVar, a010 a010Var) {
        this.c = pvyVar;
        a010Var.a();
        a010Var.b();
        jbz jbzVarI = e7cVar.I(a010Var.d, 5);
        this.d = jbzVarI;
        jbzVarI.d((a) this.b);
    }

    @Override // defpackage.g53
    public Object c(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        SensorManager.remapCoordinateSystem(fArr, 1, 3, fArr3);
        SensorManager.getOrientation(fArr3, fArr2);
        return new mbo(Arrays.copyOf(fArr2, fArr2.length));
    }

    @Override // defpackage.rgn
    public void d(pgn pgnVar) {
        synchronized (((HashMap) this.c)) {
            ((HashMap) this.c).remove(pgnVar);
            if (((HashMap) this.c).isEmpty()) {
                ((dif) doj.D()).execute(new cri(this, (byte) 0));
            }
        }
    }

    @Override // defpackage.jcg
    public Bitmap e(BitmapFactory.Options options) {
        ijs ijsVar = (ijs) ((mpd) this.b).c;
        ijsVar.reset();
        return BitmapFactory.decodeStream(ijsVar, null, options);
    }

    @Override // defpackage.rgn
    public void f(Executor executor, pgn pgnVar) {
        synchronized (((HashMap) this.c)) {
            boolean zIsEmpty = ((HashMap) this.c).isEmpty();
            ((HashMap) this.c).put(pgnVar, executor);
            byte b = 1;
            if (zIsEmpty) {
                ((dif) doj.D()).execute(new cri(this, b));
            } else {
                executor.execute(new c9i(this, (n4r) pgnVar, b));
            }
        }
    }

    @Override // defpackage.jcg
    public void g() {
        ijs ijsVar = (ijs) ((mpd) this.b).c;
        synchronized (ijsVar) {
            ijsVar.d = ijsVar.b.length;
        }
    }

    public String h(ogs ogsVar) {
        ArrayList arrayList = ogsVar.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : arrayList) {
            Integer num = ((pgs) obj).e;
            Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 0);
            Object arrayList2 = linkedHashMap.get(numValueOf);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        Collection collectionValues = new TreeMap(linkedHashMap).values();
        collectionValues.getClass();
        String strB0 = CollectionsKt.b0(collectionValues, "\n", null, null, new jtr(this), 30);
        return ndx.d("\n            |<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n            |<gpx version=\"1.1\" creator=\"QazaqTour.com\" xmlns=\"http://www.topografix.com/GPX/1/1\">\n            |  <trk>\n            |    <name>" + ogsVar.a + "</name>\n            |" + strB0 + "\n            |  </trk>\n            |</gpx>\n        ");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object j(long j, yk6 yk6Var) {
        kgf kgfVar;
        Object objA;
        if (yk6Var instanceof kgf) {
            kgfVar = (kgf) yk6Var;
            int i = kgfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                kgfVar.j = i - Level.ALL_INT;
            } else {
                kgfVar = new kgf(this, yk6Var);
            }
        } else {
            kgfVar = new kgf(this, yk6Var);
        }
        Object obj = kgfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = kgfVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.c;
            Continuation continuation = null;
            ii1 ii1Var = new ii1(this, j, continuation, (byte) 14);
            nm9 nm9Var = new nm9(2, continuation, (byte) 11);
            kgfVar.j = 1;
            objA = yzaVar.a(ii1Var, nm9Var, kgfVar);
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
            return new kbf((iaf) objA);
        }
        return thB instanceof NetworkDisconnectedException ? jbf.a : new ibf(thB);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object k(String str, yk6 yk6Var) {
        lgf lgfVar;
        Object fctVar;
        if (yk6Var instanceof lgf) {
            lgfVar = (lgf) yk6Var;
            int i = lgfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                lgfVar.j = i - Level.ALL_INT;
            } else {
                lgfVar = new lgf(this, yk6Var);
            }
        } else {
            lgfVar = new lgf(this, yk6Var);
        }
        Object objA = lgfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lgfVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objA);
                ect ectVar = gct.c;
                pdf pdfVar = (pdf) this.d;
                lgfVar.j = 1;
                objA = pdfVar.a(str, lgfVar);
                if (objA == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objA);
            }
            fctVar = (u9f) objA;
            if (fctVar == null) {
                throw new IllegalStateException("Guide Id is required");
            }
            ect ectVar2 = gct.c;
            Throwable thB = gct.b(fctVar);
            return thB == null ? new ngf(((u9f) fctVar).a) : new mgf(thB);
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    public Object l(ytr ytrVar, yk6 yk6Var) {
        xtr xtrVar;
        Object objB;
        ?? arrayList;
        Integer num;
        if (yk6Var instanceof xtr) {
            xtrVar = (xtr) yk6Var;
            int i = xtrVar.j;
            if ((i & Level.ALL_INT) != 0) {
                xtrVar.j = i - Level.ALL_INT;
            } else {
                xtrVar = new xtr(this, yk6Var);
            }
        } else {
            xtrVar = new xtr(this, yk6Var);
        }
        Object obj = xtrVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xtrVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.c;
            f4k f4kVar = new f4k((Object) this, (Object) ytrVar, continuation, (byte) 12);
            xtrVar.j = 1;
            objB = yzaVar.b(f4kVar, xtrVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        Throwable thB = gct.b(objB);
        if (thB != null) {
            boolean z = thB instanceof NetworkDisconnectedException;
            if (!z) {
                tfj.h((tfj) this.d, "QuerySuggestionsRepository", "Failed to fetch query suggestions", thB, null, null, 24);
            }
            return z ? utr.a : new ttr(thB);
        }
        oia oiaVar = (oia) objB;
        oiaVar.getClass();
        List list = oiaVar.a;
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = ((ria) it.next()).a;
                qtr qtrVar = str != null ? new qtr(str) : null;
                if (qtrVar != null) {
                    arrayList.add(qtrVar);
                }
            }
        } else {
            arrayList = y9a.b;
        }
        lia liaVar = oiaVar.b;
        return new vtr(new rtr((liaVar == null || (num = liaVar.a) == null) ? 0 : num.intValue(), arrayList));
    }

    @Override // defpackage.qcg
    public void m(rcg rcgVar, eua euaVar) {
        ((dep) this.c).invoke(euaVar);
    }

    @Override // defpackage.jcg
    public int n() {
        ArrayList arrayList = (ArrayList) this.d;
        ijs ijsVar = (ijs) ((mpd) this.b).c;
        ijsVar.reset();
        return cd2.y(arrayList, ijsVar, (lwh) this.c);
    }

    @Override // defpackage.qcg
    public void o(rcg rcgVar, rox roxVar) {
        ((dep) this.d).invoke(roxVar);
    }

    @Override // defpackage.qcg
    public void onCancel() {
        ((dep) this.b).invoke(null);
    }

    @Override // defpackage.s5e
    public void onFailure(Throwable th) {
        ((View) this.b).setVisibility(8);
    }

    @Override // defpackage.s5e
    public void onSuccess(Object obj) {
        View view = (View) obj;
        ViewGroup viewGroup = (ViewGroup) this.c;
        View view2 = (View) this.b;
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams == null) {
            k530.f("The media route button placeholder missing layout params.");
            return;
        }
        view.setId(R.id.exo_media_route_button_placeholder);
        view.setLayoutParams(layoutParams);
        int iIndexOfChild = viewGroup.indexOfChild(view2);
        viewGroup.removeView(view2);
        viewGroup.addView(view, iIndexOfChild);
        view.setVisibility(0);
        ((kiq) this.d).b.h(view, true);
    }

    public ArrayList p() {
        return (ArrayList) this.b;
    }

    public List q() {
        return (List) this.d;
    }

    public ArrayList r() {
        return (ArrayList) this.c;
    }

    @Override // defpackage.jcg
    public ImageHeaderParser$ImageType s() {
        ArrayList arrayList = (ArrayList) this.d;
        ijs ijsVar = (ijs) ((mpd) this.b).c;
        ijsVar.reset();
        return cd2.z(arrayList, ijsVar, (lwh) this.c);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public Object t(List list, pau pauVar, List list2, kbu kbuVar, yk6 yk6Var) {
        pue pueVar;
        if (yk6Var instanceof pue) {
            pueVar = (pue) yk6Var;
            int i = pueVar.j;
            if ((i & Level.ALL_INT) != 0) {
                pueVar.j = i - Level.ALL_INT;
            } else {
                pueVar = new pue(this, yk6Var);
            }
        } else {
            pueVar = new pue(this, yk6Var);
        }
        pue pueVar2 = pueVar;
        Object objK0 = pueVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pueVar2.j;
        if (i2 == 0) {
            hzg.W(objK0);
            io6 io6Var = (io6) this.c;
            a01 a01Var = new a01((Object) this, (Object) list, (Object) pauVar, (Object) list2, (Object) kbuVar, (Continuation) null, (byte) 17);
            pueVar2.j = 1;
            objK0 = ln1.K0(io6Var, a01Var, pueVar2);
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
        uue uueVar = (uue) objK0;
        if (uueVar != null) {
            if (uueVar instanceof tue) {
                return (tyt) ((tue) uueVar).a;
            }
            if (uueVar instanceof sue) {
                k530.f("advanced routing: error fetching polyline data");
                return null;
            }
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object u(yk6 yk6Var, pau pauVar, ArrayList arrayList) {
        que queVar;
        if (yk6Var instanceof que) {
            queVar = (que) yk6Var;
            int i = queVar.j;
            if ((i & Level.ALL_INT) != 0) {
                queVar.j = i - Level.ALL_INT;
            } else {
                queVar = new que(this, yk6Var);
            }
        } else {
            queVar = new que(this, yk6Var);
        }
        Object objK0 = queVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = queVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            io6 io6Var = (io6) this.c;
            z1c z1cVar = new z1c(this, arrayList, pauVar, (Continuation) null, HttpConstants.CR);
            queVar.j = 1;
            objK0 = ln1.K0(io6Var, z1cVar, queVar);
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
        uue uueVar = (uue) objK0;
        if (uueVar != null) {
            if (uueVar instanceof tue) {
                return (t1u) ((tue) uueVar).a;
            }
            if (uueVar instanceof sue) {
                k530.f("advanced routing: error fetching route metadata");
                return null;
            }
        }
        k530.a();
        return null;
    }

    public Location v(Uri uri) {
        Object fctVar;
        uri.getClass();
        try {
            ect ectVar = gct.c;
            fctVar = C(uri);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            tfj.h(((ofy) this.d).a(), "ReadExifLocationUseCase", "Unable to read EXIF location", thB, null, null, 24);
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        double[] dArr = (double[]) fctVar;
        if (dArr == null) {
            return null;
        }
        double d = dArr[0];
        double d2 = dArr[1];
        Location location = new Location("");
        location.setLatitude(d);
        location.setLongitude(d2);
        return location;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object w(yk6 yk6Var) {
        wme wmeVar;
        z6s z6sVar;
        boolean z;
        if (yk6Var instanceof wme) {
            wmeVar = (wme) yk6Var;
            int i = wmeVar.l;
            if ((i & Level.ALL_INT) != 0) {
                wmeVar.l = i - Level.ALL_INT;
            } else {
                wmeVar = new wme(this, yk6Var);
            }
        } else {
            wmeVar = new wme(this, yk6Var);
        }
        Object obj = wmeVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wmeVar.l;
        boolean z2 = true;
        if (i2 == 0) {
            hzg.W(obj);
            z6s z6sVarN = ((r7s) ((a7s) this.d)).n();
            boolean zIsConnected = ((s0o) this.b).isConnected();
            ycd ycdVarU = ((zt9) this.c).u();
            wmeVar.h = z6sVarN;
            wmeVar.i = zIsConnected;
            wmeVar.l = 1;
            Object objM = cn3.M(ycdVarU, wmeVar);
            if (objM == vo6Var) {
                return vo6Var;
            }
            z6sVar = z6sVarN;
            z = zIsConnected;
            obj = objM;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z3 = wmeVar.i;
            z6sVar = wmeVar.h;
            hzg.W(obj);
            z = z3;
        }
        boolean zIsRecording = ((eez) obj).isRecording();
        if (!z6sVar.b && z6sVar.c == null) {
            z2 = false;
        }
        boolean z4 = z2;
        Long l = z6sVar.c;
        Long lP0 = StringsKt.p0(10, z6sVar.a);
        return new po5(z, zIsRecording, z4, l, (lP0 == null || lP0.longValue() <= 0) ? null : lP0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object x(yk6 yk6Var) {
        f8t f8tVar;
        Object objC;
        ofy ofyVar = (ofy) this.d;
        if (yk6Var instanceof f8t) {
            f8tVar = (f8t) yk6Var;
            int i = f8tVar.j;
            if ((i & Level.ALL_INT) != 0) {
                f8tVar.j = i - Level.ALL_INT;
            } else {
                f8tVar = new f8t(this, yk6Var);
            }
        } else {
            f8tVar = new f8t(this, yk6Var);
        }
        Object obj = f8tVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = f8tVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = (yza) this.b;
            hp2 hp2Var = new hp2((Object) this, continuation, (byte) 15);
            f8tVar.j = 1;
            objC = yzaVar.c(hp2Var, f8tVar);
            if (objC == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objC = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        if (!(objC instanceof fct)) {
            tfj.i(ofyVar.a(), "ResetForYouDismissalsDebug", "For You dismissals reset", null, 12);
        }
        Throwable thB = gct.b(objC);
        if (thB != null) {
            tfj.k(ofyVar.a(), "ResetForYouDismissalsDebug", "Failed to reset For You dismissals", thB, null, null, 24);
        }
        return objC;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:? A[LOOP:0: B:38:0x00c6->B:57:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public Object y(long j, yk6 yk6Var) {
        hye hyeVar;
        long j2;
        long j3;
        akk akkVar;
        xwt xwtVar;
        List<bci> lineSegments;
        Iterator<T> it;
        cuq polylineData;
        vtq polyline;
        ofy ofyVar = (ofy) this.d;
        if (yk6Var instanceof hye) {
            hyeVar = (hye) yk6Var;
            int i = hyeVar.k;
            if ((i & Level.ALL_INT) != 0) {
                hyeVar.k = i - Level.ALL_INT;
            } else {
                hyeVar = new hye(this, yk6Var);
            }
        } else {
            hyeVar = new hye(this, yk6Var);
        }
        Object objB = hyeVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hyeVar.k;
        if (i2 == 0) {
            hzg.W(objB);
            ti00 ti00Var = (ti00) this.b;
            yh00 yh00Var = new yh00(j, null, null, null, 30);
            hyeVar.h = j;
            hyeVar.k = 1;
            objB = ti00Var.b(yh00Var, hyeVar);
            if (objB != vo6Var) {
                j2 = j;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            j2 = hyeVar.h;
            hzg.W(objB);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3 = hyeVar.h;
            hzg.W(objB);
        }
        akkVar = (akk) objB;
        if (akkVar instanceof zjk) {
            tfj.h(ofyVar.a(), "GetTrailPolylineUseCase", "Failed to fetch polyline for trail: ".concat(v30.d(j3)), null, null, null, 28);
            return null;
        }
        xwtVar = (xwt) CollectionsKt.firstOrNull(((zjk) akkVar).a.getRoutes());
        if (xwtVar != null && (lineSegments = xwtVar.getLineSegments()) != null) {
            it = lineSegments.iterator();
            while (it.hasNext()) {
                polyline = ((bci) it.next()).getPolyline();
                if (polyline != null) {
                    polylineData = polyline.toPolylineData();
                } else {
                    polylineData = null;
                }
                if (polylineData != null) {
                    if (polylineData != null) {
                        return new nuq(j3, polylineData);
                    }
                }
            }
            polylineData = null;
            if (polylineData != null) {
                return new nuq(j3, polylineData);
            }
        }
        return null;
        t60 t60VarO = aij.O((xkz) objB);
        Long l = t60VarO != null ? new Long(t60VarO.f.d) : null;
        if (l == null) {
            tfj.h(ofyVar.a(), "GetTrailPolylineUseCase", "Failed to fetch trail on pin selection: ".concat(v30.d(j2)), null, null, null, 28);
            return null;
        }
        zfk zfkVar = (zfk) this.c;
        long jLongValue = l.longValue();
        hyeVar.h = j2;
        hyeVar.k = 2;
        objB = zfkVar.c(jLongValue, hyeVar);
        if (objB != vo6Var) {
            j3 = j2;
            akkVar = (akk) objB;
            if (akkVar instanceof zjk) {
                tfj.h(ofyVar.a(), "GetTrailPolylineUseCase", "Failed to fetch polyline for trail: ".concat(v30.d(j3)), null, null, null, 28);
                return null;
            }
            xwtVar = (xwt) CollectionsKt.firstOrNull(((zjk) akkVar).a.getRoutes());
            if (xwtVar != null) {
                it = lineSegments.iterator();
                while (it.hasNext()) {
                    polyline = ((bci) it.next()).getPolyline();
                    if (polyline != null) {
                        polylineData = polyline.toPolylineData();
                    } else {
                        polylineData = null;
                    }
                    if (polylineData != null) {
                        if (polylineData != null) {
                            return new nuq(j3, polylineData);
                        }
                    }
                }
                polylineData = null;
                if (polylineData != null) {
                    return new nuq(j3, polylineData);
                }
            }
            return null;
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0083 A[Catch: all -> 0x009b, LOOP:0: B:30:0x007d->B:32:0x0083, LOOP_END, TryCatch #0 {all -> 0x009b, blocks: (B:14:0x002d, B:29:0x0068, B:30:0x007d, B:32:0x0083, B:33:0x008f, B:19:0x003b, B:25:0x0051, B:22:0x0042), top: B:38:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object z(List list, pau pauVar, List list2, kbu kbuVar, yk6 yk6Var) {
        rue rueVar;
        xme xmeVar;
        tyt tytVar;
        ArrayList arrayList;
        Iterator it;
        if (yk6Var instanceof rue) {
            rueVar = (rue) yk6Var;
            int i = rueVar.m;
            if ((i & Level.ALL_INT) != 0) {
                rueVar.m = i - Level.ALL_INT;
            } else {
                rueVar = new rue(this, yk6Var);
            }
        } else {
            rueVar = new rue(this, yk6Var);
        }
        rue rueVar2 = rueVar;
        Object objT = rueVar2.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rueVar2.m;
        try {
            if (i2 == 0) {
                hzg.W(objT);
                ect ectVar = gct.c;
                rueVar2.h = pauVar;
                rueVar2.i = this;
                rueVar2.m = 1;
                objT = t(list, pauVar, list2, kbuVar, rueVar2);
                if (objT == vo6Var) {
                }
                return vo6Var;
            }
            if (i2 == 1) {
                this = rueVar2.i;
                pauVar = rueVar2.h;
                hzg.W(objT);
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tytVar = rueVar2.j;
                xmeVar = rueVar2.i;
                hzg.W(objT);
            }
            t1u t1uVar = (t1u) objT;
            Object obj = xmeVar.d;
            ArrayList arrayList2 = tytVar.a;
            arrayList = new ArrayList(jz4.q(10, arrayList2));
            it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((cci) it.next()).a);
            }
            xv xvVar = new xv(us5.g(arrayList), tytVar, t1uVar);
            ect ectVar2 = gct.c;
            return xvVar;
            tyt tytVar2 = (tyt) objT;
            ArrayList arrayList3 = tytVar2.a;
            rueVar2.h = null;
            rueVar2.i = this;
            rueVar2.j = tytVar2;
            rueVar2.m = 2;
            objT = this.u(rueVar2, pauVar, arrayList3);
            if (objT != vo6Var) {
                xmeVar = this;
                tytVar = tytVar2;
                t1u t1uVar2 = (t1u) objT;
                Object obj2 = xmeVar.d;
                ArrayList arrayList4 = tytVar.a;
                arrayList = new ArrayList(jz4.q(10, arrayList4));
                it = arrayList4.iterator();
                while (it.hasNext()) {
                    arrayList.add(((cci) it.next()).a);
                }
                xv xvVar2 = new xv(us5.g(arrayList), tytVar, t1uVar2);
                ect ectVar3 = gct.c;
                return xvVar2;
            }
            return vo6Var;
        } catch (Throwable th) {
            ect ectVar4 = gct.c;
            return new fct(th);
        }
    }

    public /* synthetic */ xme(Object obj, Object obj2, Object obj3) {
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public xme(List list) {
        this.d = list;
        this.b = new ArrayList(list.size());
        this.c = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            ((ArrayList) this.b).add(new bxv((List) ((rkk) list.get(i)).b.c));
            ((ArrayList) this.c).add(((rkk) list.get(i)).c.a0());
        }
    }

    public xme(l9e l9eVar, z9v z9vVar, ofy ofyVar) {
        l9eVar.getClass();
        z9vVar.getClass();
        ofyVar.getClass();
        this.b = l9eVar;
        this.c = z9vVar;
        this.d = ofyVar;
    }

    public xme(hz0 hz0Var, io6 io6Var) {
        hz0Var.getClass();
        io6Var.getClass();
        this.b = hz0Var;
        this.c = io6Var;
        this.d = al6.J(ln1.f());
    }

    public xme(String str) {
        nud nudVar = new nud();
        nudVar.n = b4l.n("video/mp2t");
        nudVar.o = b4l.n(str);
        this.b = new a(nudVar);
    }
}
