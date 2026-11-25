package defpackage;

import ch.qos.logback.classic.Level;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dpr {
    public static final zor j;
    public final npv a;
    public final yza b;
    public final ofy c;
    public final String d;
    public final sor e;
    public final hpk f = new hpk((byte) 7);
    public final t9h g = al6.L(u8h.d, new exq(24));
    public zor h;
    public zor i;

    static {
        y9a y9aVar = y9a.b;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        aaaVar.getClass();
        j = new zor("/wmts/overlay/publicLands/{z}/{x}/{y}", "public-lands-overlay", "publicLands", y9aVar, aaaVar, aaaVar);
    }

    public dpr(npv npvVar, yza yzaVar, ofy ofyVar, String str, sor sorVar) {
        this.a = npvVar;
        this.b = yzaVar;
        this.c = ofyVar;
        this.d = str;
        this.e = sorVar;
    }

    public final zor a() {
        Object fctVar;
        String str;
        zor zorVar;
        zor zorVar2 = this.i;
        if (zorVar2 != null) {
            return zorVar2;
        }
        sor sorVar = this.e;
        try {
            ect ectVar = gct.c;
            InputStream inputStreamOpen = sorVar.a.getAssets().open("overlayStyles/public-lands-fallback-style.json");
            inputStreamOpen.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
            try {
                fctVar = doy.a(bufferedReader);
                bufferedReader.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th3);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            str = (String) fctVar;
        } else {
            tfj.k(sorVar.b, "PublicLandsFallbackStyleProviderImpl", "Error while try load public lands fallback style json", thB, null, null, 24);
            str = null;
        }
        bpr bprVarH = str != null ? this.f.H(str, this.d) : null;
        if (bprVarH != null) {
            String str2 = bprVarH.a;
            String str3 = bprVarH.c;
            String str4 = bprVarH.b;
            ArrayList<apr> arrayList = bprVarH.d;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            for (apr aprVar : arrayList) {
                arrayList2.add(new vor(aprVar.a, aprVar.b, aprVar.c));
            }
            zorVar = new zor(str2, str3, str4, arrayList2, bprVarH.e, bprVarH.f);
        } else {
            tfj.h(this.c.a(), "PublicLandsStyleRepository", "Failed to parse bundled style JSON, using hardcoded fallback", null, null, null, 28);
            zorVar = j;
        }
        this.i = zorVar;
        return zorVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        cpr cprVar;
        Object objA;
        if (yk6Var instanceof cpr) {
            cprVar = (cpr) yk6Var;
            int i = cprVar.j;
            if ((i & Level.ALL_INT) != 0) {
                cprVar.j = i - Level.ALL_INT;
            } else {
                cprVar = new cpr(this, yk6Var);
            }
        } else {
            cprVar = new cpr(this, yk6Var);
        }
        Object obj = cprVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cprVar.j;
        zor zorVar = null;
        boolean z = false;
        boolean z2 = false;
        if (i2 == 0) {
            hzg.W(obj);
            zor zorVar2 = this.h;
            if (zorVar2 != null) {
                return new oyi(zorVar2);
            }
            hp2 hp2Var = new hp2((Object) this, (Continuation) (z2 ? 1 : 0), (byte) 14);
            cbq cbqVar = new cbq((Object) this, (Continuation) (z ? 1 : 0), (byte) 9);
            cprVar.j = 1;
            objA = this.b.a(hp2Var, cbqVar, cprVar);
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
        ofy ofyVar = this.c;
        if (thB != null) {
            tfj.h(ofyVar.a(), "PublicLandsStyleRepository", "Failed to fetch public lands style, using fallback", thB, null, null, 24);
            return new oyi(a());
        }
        bpr bprVarH = this.f.H((String) objA, this.d);
        if (bprVarH != null) {
            zor zorVarA = a();
            String str = bprVarH.a;
            String str2 = bprVarH.c;
            String str3 = bprVarH.b;
            ArrayList<apr> arrayList = bprVarH.d;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            for (apr aprVar : arrayList) {
                arrayList2.add(new vor(aprVar.a, aprVar.b, aprVar.c));
            }
            boolean zIsEmpty = arrayList2.isEmpty();
            List list = arrayList2;
            if (zIsEmpty) {
                list = zorVarA.d;
            }
            List list2 = list;
            Map map = bprVarH.e;
            if (map.isEmpty()) {
                map = zorVarA.e;
            }
            Map map2 = map;
            Map map3 = bprVarH.f;
            if (map3.isEmpty()) {
                map3 = zorVarA.f;
            }
            zorVar = new zor(str, str2, str3, list2, map2, map3);
        }
        if (zorVar != null) {
            this.h = zorVar;
            return new oyi(zorVar);
        }
        tfj.h(ofyVar.a(), "PublicLandsStyleRepository", "Style response parsed but no valid tile URL found, using fallback", null, null, null, 28);
        return new oyi(a());
    }
}
