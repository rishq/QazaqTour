package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.track.util.NoRouteLoaded;
import com.qazaqtour.qazaqtour.track.util.RouteLoaded;
import com.qazaqtour.qazaqtour.track.util.SimpleRecorderContent;
import com.qazaqtour.qazaqtour.track.util.SimpleRecorderContentUseCase;
import com.google.android.gms.wearable.internal.zzhg;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class odz {
    public final Context a;
    public final to6 b;
    public final io6 c;
    public final zt9 d;
    public final SimpleRecorderContentUseCase e;
    public final sb10 f;
    public final i60 g;
    public final skd h;
    public final Resources i;
    public final s9 j;
    public final j3h k;
    public final unm l;
    public final xzn m;
    public final v2y n;
    public final v2y o;
    public final v2y p;
    public final AtomicBoolean q;
    public final AtomicReference r;
    public final AtomicBoolean s;
    public final AtomicBoolean t;
    public final AtomicReference u;

    public odz(Context context, to6 to6Var, io6 io6Var, zt9 zt9Var, hm2 hm2Var, SimpleRecorderContentUseCase simpleRecorderContentUseCase, sb10 sb10Var, i60 i60Var, skd skdVar, Resources resources, s9 s9Var, j3h j3hVar, unm unmVar, xzn xznVar) {
        to6Var.getClass();
        io6Var.getClass();
        hm2Var.getClass();
        sb10Var.getClass();
        resources.getClass();
        s9Var.getClass();
        xznVar.getClass();
        this.a = context;
        this.b = to6Var;
        this.c = io6Var;
        this.d = zt9Var;
        this.e = simpleRecorderContentUseCase;
        this.f = sb10Var;
        this.g = i60Var;
        this.h = skdVar;
        this.i = resources;
        this.j = s9Var;
        this.k = j3hVar;
        this.l = unmVar;
        this.m = xznVar;
        final byte b = 0;
        this.n = myh.b(new Function0(this) { // from class: wcz
            public final /* synthetic */ odz c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                odz odzVar = this.c;
                switch (b2) {
                    case 0:
                        return new g650(odzVar.a, j1f.c);
                    case 1:
                        return new w140(odzVar.a, j1f.c);
                    default:
                        return new rc60(odzVar.a, null, j740.m, tx20.b, j1f.c);
                }
            }
        });
        final byte b2 = 1;
        this.o = myh.b(new Function0(this) { // from class: wcz
            public final /* synthetic */ odz c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                odz odzVar = this.c;
                switch (b3) {
                    case 0:
                        return new g650(odzVar.a, j1f.c);
                    case 1:
                        return new w140(odzVar.a, j1f.c);
                    default:
                        return new rc60(odzVar.a, null, j740.m, tx20.b, j1f.c);
                }
            }
        });
        final byte b3 = 2;
        this.p = myh.b(new Function0(this) { // from class: wcz
            public final /* synthetic */ odz c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                odz odzVar = this.c;
                switch (b4) {
                    case 0:
                        return new g650(odzVar.a, j1f.c);
                    case 1:
                        return new w140(odzVar.a, j1f.c);
                    default:
                        return new rc60(odzVar.a, null, j740.m, tx20.b, j1f.c);
                }
            }
        });
        this.q = new AtomicBoolean(false);
        Continuation continuation = null;
        this.r = new AtomicReference(null);
        this.s = new AtomicBoolean(false);
        this.t = new AtomicBoolean(false);
        this.u = new AtomicReference(y9a.b);
        ln1.f0(to6Var, io6Var, null, new xcz(this, continuation, b), 2);
        ln1.f0(to6Var, io6Var, null, new xcz(this, continuation, b2), 2);
        ln1.f0(to6Var, io6Var, null, new xcz(this, continuation, b3), 2);
        ln1.f0(to6Var, io6Var, null, new xcz(this, continuation, (byte) 3), 2);
        ln1.f0(to6Var, io6Var, null, new xcz(this, continuation, (byte) 4), 2);
        ln1.f0(to6Var, io6Var, null, new xcz(this, continuation, (byte) 5), 2);
        uq50.O(new ced(j740.v((e1s) hm2Var.c.d), new gdz(this, continuation, b2), b3), to6Var);
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        h(ws10Var.u());
    }

    public final void a() {
        if (this.q.getAndSet(true)) {
            return;
        }
        y.a("TrackRecorderClient", "Initializing wearable connection");
        b().d().addOnCompleteListener(new s3x(this, (byte) 20));
        final byte b = 0;
        b().c(new r74(this) { // from class: vcz
            public final /* synthetic */ odz c;

            {
                this.c = this;
            }

            @Override // defpackage.q74
            public final void b(t74 t74Var) {
                byte b2 = b;
                odz odzVar = this.c;
                switch (b2) {
                    case 0:
                        t74Var.getClass();
                        AtomicBoolean atomicBoolean = odzVar.s;
                        Set setG = t74Var.G();
                        setG.getClass();
                        atomicBoolean.set(!setG.isEmpty());
                        AtomicReference atomicReference = odzVar.u;
                        Set setG2 = t74Var.G();
                        setG2.getClass();
                        Set set = setG2;
                        ArrayList arrayList = new ArrayList(jz4.q(10, set));
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((zzhg) it.next()).b);
                        }
                        atomicReference.set(arrayList);
                        break;
                    default:
                        t74Var.getClass();
                        AtomicBoolean atomicBoolean2 = odzVar.t;
                        Set setG3 = t74Var.G();
                        setG3.getClass();
                        atomicBoolean2.set(!setG3.isEmpty());
                        break;
                }
            }
        }, "wear");
        final byte b2 = 1;
        b().c(new r74(this) { // from class: vcz
            public final /* synthetic */ odz c;

            {
                this.c = this;
            }

            @Override // defpackage.q74
            public final void b(t74 t74Var) {
                byte b3 = b2;
                odz odzVar = this.c;
                switch (b3) {
                    case 0:
                        t74Var.getClass();
                        AtomicBoolean atomicBoolean = odzVar.s;
                        Set setG = t74Var.G();
                        setG.getClass();
                        atomicBoolean.set(!setG.isEmpty());
                        AtomicReference atomicReference = odzVar.u;
                        Set setG2 = t74Var.G();
                        setG2.getClass();
                        Set set = setG2;
                        ArrayList arrayList = new ArrayList(jz4.q(10, set));
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((zzhg) it.next()).b);
                        }
                        atomicReference.set(arrayList);
                        break;
                    default:
                        t74Var.getClass();
                        AtomicBoolean atomicBoolean2 = odzVar.t;
                        Set setG3 = t74Var.G();
                        setG3.getClass();
                        atomicBoolean2.set(!setG3.isEmpty());
                        break;
                }
            }
        }, "message_client");
    }

    public final s74 b() {
        return (s74) this.o.getValue();
    }

    public final g650 c() {
        return (g650) this.n.getValue();
    }

    public final Object d(Continuation continuation) {
        i43.Companion.getClass();
        Object objCollect = p45.G(cn1.i(this.g.c(i43.c, null)), this.c).collect(new zcz(this, (byte) 4), continuation);
        return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
    }

    public final ArrayList e(List list) {
        odz odzVar = this;
        ri1.a.getClass();
        String strA = ri1.a(odzVar.a);
        ws10 ws10Var = odzVar.j.a.k;
        ws10Var.getClass();
        boolean zU = ws10Var.u();
        List<isb> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (isb isbVar : list2) {
            String strValueOf = String.valueOf(isbVar.a);
            String str = isbVar.c;
            cc10 cc10Var = ggg.a;
            q3l q3lVar = q3l.a;
            cc10 cc10Var2 = zU ? q3lVar : cc10Var;
            double d = isbVar.n;
            Resources resources = odzVar.i;
            String strJ = cc10Var2.j(resources, d);
            if (zU) {
                cc10Var = q3lVar;
            }
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new ucw(strValueOf, str, strJ, cc10Var.g(resources, isbVar.o, bc10.WHOLE_NUMBER), new oeg(strA, d6e.j(isbVar.a, "trails/", "/profile_photo"), heg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p));
            arrayList = arrayList2;
            odzVar = this;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(boolean z, Long l, yk6 yk6Var) {
        hdz hdzVar;
        Long l2;
        odz odzVar;
        if (yk6Var instanceof hdz) {
            hdzVar = (hdz) yk6Var;
            int i = hdzVar.m;
            if ((i & Level.ALL_INT) != 0) {
                hdzVar.m = i - Level.ALL_INT;
            } else {
                hdzVar = new hdz(this, yk6Var);
            }
        } else {
            hdzVar = new hdz(this, yk6Var);
        }
        Object objB = hdzVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hdzVar.m;
        if (i2 == 0) {
            hzg.W(objB);
            k1f[] k1fVarArr = {c(), b()};
            hdzVar.i = l;
            hdzVar.j = this;
            hdzVar.h = z;
            hdzVar.m = 1;
            objB = syi.B(k1fVarArr, hdzVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
            l2 = l;
            odzVar = this;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = hdzVar.h;
            odzVar = hdzVar.j;
            l2 = hdzVar.i;
            hzg.W(objB);
        }
        if (((Boolean) objB).booleanValue()) {
            y.a("TrackRecorderClient", "Wearable APIs ready");
            odzVar.a();
            zxm zxmVarN = zxm.n(zv20.Auth.getRoute());
            HashMap map = ((w78) zxmVarN.d).a;
            map.put("auth_data", ((t9h) this.k.c).c(sw20.Companion.serializer(), new sw20(new pbw(z).isAuthenticated())));
            if (l2 != null) {
                map.put("user_id_data", Long.valueOf(l2.longValue()));
            }
            c().d(zxmVarN.f());
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(SimpleRecorderContent simpleRecorderContent, yk6 yk6Var) {
        idz idzVar;
        SimpleRecorderContent simpleRecorderContent2;
        odz odzVar;
        Object pw20Var;
        if (yk6Var instanceof idz) {
            idzVar = (idz) yk6Var;
            int i = idzVar.l;
            if ((i & Level.ALL_INT) != 0) {
                idzVar.l = i - Level.ALL_INT;
            } else {
                idzVar = new idz(this, yk6Var);
            }
        } else {
            idzVar = new idz(this, yk6Var);
        }
        Object objB = idzVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = idzVar.l;
        if (i2 == 0) {
            hzg.W(objB);
            k1f[] k1fVarArr = {c(), b()};
            idzVar.h = simpleRecorderContent;
            idzVar.i = this;
            idzVar.l = 1;
            objB = syi.B(k1fVarArr, idzVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
            simpleRecorderContent2 = simpleRecorderContent;
            odzVar = this;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            odzVar = idzVar.i;
            simpleRecorderContent2 = idzVar.h;
            hzg.W(objB);
        }
        if (((Boolean) objB).booleanValue()) {
            y.a("TrackRecorderClient", "Wearable APIs ready");
            odzVar.a();
            zxm zxmVarN = zxm.n(zv20.HasVerifiedMap.getRoute());
            simpleRecorderContent2.getClass();
            if (simpleRecorderContent2 instanceof NoRouteLoaded) {
                pw20Var = mw20.INSTANCE;
            } else {
                if (!(simpleRecorderContent2 instanceof RouteLoaded)) {
                    k530.a();
                    return null;
                }
                RouteLoaded routeLoaded = (RouteLoaded) simpleRecorderContent2;
                double routeLength = routeLoaded.getRouteLength();
                List<String> verifiedRoutePolylines = routeLoaded.getVerifiedRoutePolylines();
                if (verifiedRoutePolylines == null) {
                    verifiedRoutePolylines = y9a.b;
                }
                pw20Var = new pw20(routeLength, verifiedRoutePolylines);
            }
            ((w78) zxmVarN.d).a.put("has_map", ((t9h) this.k.c).c(uw20.Companion.serializer(), pw20Var));
            c().d(zxmVarN.f());
        }
        return Unit.a;
    }

    public final void h(boolean z) {
        zxm zxmVarN = zxm.n(zv20.IsMetric.getRoute());
        ((w78) zxmVarN.d).a.put("is_metric", Boolean.valueOf(z));
        c().d(zxmVarN.f());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(ArrayList arrayList, yk6 yk6Var) {
        jdz jdzVar;
        ArrayList arrayList2;
        odz odzVar;
        if (yk6Var instanceof jdz) {
            jdzVar = (jdz) yk6Var;
            int i = jdzVar.l;
            if ((i & Level.ALL_INT) != 0) {
                jdzVar.l = i - Level.ALL_INT;
            } else {
                jdzVar = new jdz(this, yk6Var);
            }
        } else {
            jdzVar = new jdz(this, yk6Var);
        }
        Object objB = jdzVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jdzVar.l;
        if (i2 == 0) {
            hzg.W(objB);
            k1f[] k1fVarArr = {c(), b()};
            jdzVar.h = arrayList;
            jdzVar.i = this;
            jdzVar.l = 1;
            objB = syi.B(k1fVarArr, jdzVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
            arrayList2 = arrayList;
            odzVar = this;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            odzVar = jdzVar.i;
            arrayList2 = jdzVar.h;
            hzg.W(objB);
        }
        if (((Boolean) objB).booleanValue()) {
            y.a("TrackRecorderClient", "Wearable APIs ready");
            odzVar.a();
            c().c(Uri.parse(zv20.NearbyTrails.getWildcardUri())).addOnCompleteListener(new phm(this, arrayList2, (byte) 29));
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(String str, Continuation continuation) {
        ldz ldzVar;
        String str2;
        odz odzVar;
        if (continuation instanceof ldz) {
            ldzVar = (ldz) continuation;
            int i = ldzVar.l;
            if ((i & Level.ALL_INT) != 0) {
                ldzVar.l = i - Level.ALL_INT;
            } else {
                ldzVar = new ldz(this, continuation);
            }
        } else {
            ldzVar = new ldz(this, continuation);
        }
        Object objB = ldzVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ldzVar.l;
        if (i2 == 0) {
            hzg.W(objB);
            k1f[] k1fVarArr = {c(), b()};
            ldzVar.h = str;
            ldzVar.i = this;
            ldzVar.l = 1;
            objB = syi.B(k1fVarArr, ldzVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
            str2 = str;
            odzVar = this;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            odzVar = ldzVar.i;
            str2 = ldzVar.h;
            hzg.W(objB);
        }
        if (((Boolean) objB).booleanValue()) {
            y.a("TrackRecorderClient", "Wearable APIs ready");
            odzVar.a();
            c().c(Uri.parse(zv20.MapStyle.getWildcardUri())).addOnCompleteListener(new dgn((Object) this, (Object) str2, (byte) 25));
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(nx20 nx20Var, yk6 yk6Var) {
        mdz mdzVar;
        nx20 nx20Var2;
        String str;
        if (yk6Var instanceof mdz) {
            mdzVar = (mdz) yk6Var;
            int i = mdzVar.l;
            if ((i & Level.ALL_INT) != 0) {
                mdzVar.l = i - Level.ALL_INT;
            } else {
                mdzVar = new mdz(this, yk6Var);
            }
        } else {
            mdzVar = new mdz(this, yk6Var);
        }
        Object obj = mdzVar.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = mdzVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            String strC = ((t9h) this.k.c).c(nx20.Companion.serializer(), nx20Var);
            mdzVar.h = nx20Var;
            mdzVar.i = strC;
            mdzVar.l = 1;
            Object objL = l(mdzVar);
            if (objL == obj2) {
                return obj2;
            }
            nx20Var2 = nx20Var;
            str = strC;
            obj = objL;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = mdzVar.i;
            nx20Var2 = mdzVar.h;
            hzg.W(obj);
        }
        List<String> list = (List) obj;
        int size = list.size();
        int length = str.length();
        boolean z = nx20Var2.a;
        qx20 qx20Var = nx20Var2.b;
        sx20 sx20Var = qx20Var != null ? qx20Var.a : null;
        StringBuilder sbS = d6e.s(size, length, "updateTurnByTurn - nodes=", " bytes=", " enabled=");
        sbS.append(z);
        sbS.append(" banner=");
        sbS.append(sx20Var);
        y.a("TrackRecorderClient", sbS.toString());
        if (list.isEmpty()) {
            y.h("TrackRecorderClient", "updateTurnByTurn - no reachable wear node, dropping");
        } else {
            for (String str2 : list) {
                iyi.H((rc60) this.p.getValue(), str2, zv20.TurnByTurn, str, new agy(str2, (byte) 5));
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(yk6 yk6Var) {
        ndz ndzVar;
        Collection collection;
        Object fctVar;
        if (yk6Var instanceof ndz) {
            ndzVar = (ndz) yk6Var;
            int i = ndzVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ndzVar.j = i - Level.ALL_INT;
            } else {
                ndzVar = new ndz(this, yk6Var);
            }
        } else {
            ndzVar = new ndz(this, yk6Var);
        }
        Object objK = ndzVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ndzVar.j;
        AtomicReference atomicReference = this.u;
        try {
            if (i2 == 0) {
                hzg.W(objK);
                collection = (Collection) atomicReference.get();
                if (collection.isEmpty()) {
                    ect ectVar = gct.c;
                    w140 w140Var = (w140) b();
                    w140Var.getClass();
                    n1f n1fVarAsGoogleApiClient = w140Var.asGoogleApiClient();
                    w470 w470VarR0 = jq6.r0(((jn30) n1fVarAsGoogleApiClient).b.doRead(new sq30(n1fVarAsGoogleApiClient, (byte) 2)), a0t.u);
                    w470VarR0.getClass();
                    ndzVar.j = 1;
                    objK = yg8.k(w470VarR0, ndzVar);
                    if (objK == vo6Var) {
                        return vo6Var;
                    }
                }
                collection.getClass();
                return collection;
            }
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK);
            Set setG = ((t74) objK).G();
            setG.getClass();
            Set set = setG;
            ArrayList arrayList = new ArrayList(jz4.q(10, set));
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((zzhg) it.next()).b);
            }
            ect ectVar2 = gct.c;
            fctVar = arrayList;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        Object obj = fctVar;
        if (thB != null) {
            y.b("TrackRecorderClient", "wear node lookup failed", thB);
            obj = y9a.b;
        }
        collection = (List) obj;
        if (!collection.isEmpty()) {
            atomicReference.set(collection);
        }
        collection.getClass();
        return collection;
    }
}
