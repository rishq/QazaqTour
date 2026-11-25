package defpackage;

import android.net.Uri;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzdwr;
import com.google.android.gms.internal.ads.zzwe;
import java.io.EOFException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xd50 implements or50, c660, lg60 {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;
    public Object e;

    public xd50(h650 h650Var, pa50 pa50Var) {
        this.b = (byte) 2;
        this.c = h650Var;
        mj50 mj50Var = new mj50(pa50Var);
        this.d = mj50Var;
        this.e = new sj50(mj50Var, h650Var.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final xd50 f(d760 d760Var) {
        int i;
        int i2;
        wgw wgwVar = new wgw((byte) 18);
        ArrayList arrayList = (ArrayList) wgwVar.d;
        z660 z660Var = new z660(d760Var);
        e3o e3oVar = e3o.x;
        z660Var.c = e3oVar;
        char c = 1;
        z660Var.a = true;
        Iterator it = arrayList.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            ((z660) it.next()).a = false;
        }
        arrayList.add(z660Var);
        xd50 xd50Var = null;
        if (wgwVar.c) {
            vf30.h("KeysetHandle.Builder#build must only be called once");
            return null;
        }
        wgwVar.c = true;
        ye60 ye60VarB = bf60.B();
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int i3 = 0;
        while (i3 < arrayList.size() - 1) {
            int i4 = i3 + 1;
            if (((z660) arrayList.get(i3)).c == e3oVar && ((z660) arrayList.get(i4)).c != e3oVar) {
                vf30.h("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                return null;
            }
            i3 = i4;
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = arrayList.iterator();
        Integer num = null;
        while (true) {
            int i5 = 4;
            if (!it2.hasNext()) {
                xd50 xd50Var2 = xd50Var;
                if (num == null) {
                    vf30.h("No primary was set");
                    return xd50Var2;
                }
                int iIntValue = num.intValue();
                ye60VarB.d();
                ((bf60) ye60VarB.c).zzc = iIntValue;
                bf60 bf60Var = (bf60) ye60VarB.c();
                if (bf60Var.z() > 0) {
                    return new xd50(bf60Var, arrayList2, (wa60) wgwVar.e, (byte) 4);
                }
                vf30.h("empty keyset");
                return xd50Var2;
            }
            z660 z660Var2 = (z660) it2.next();
            z660Var2.getClass();
            d760 d760Var2 = z660Var2.b;
            e3o e3oVar2 = z660Var2.c;
            if (e3oVar2 == null) {
                xd50 xd50Var3 = xd50Var;
                vf30.h("No ID was set (with withFixedId or withRandomId)");
                return xd50Var3;
            }
            if (e3oVar2 == e3oVar) {
                i2 = i;
                while (true) {
                    if (i2 != 0 && !hashSet.contains(Integer.valueOf(i2))) {
                        break;
                    }
                    int i6 = zb60.a;
                    SecureRandom secureRandom = new SecureRandom();
                    byte[] bArr = new byte[i5];
                    int i7 = i;
                    while (i7 == 0) {
                        secureRandom.nextBytes(bArr);
                        i7 = ((bArr[c] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                        xd50Var = xd50Var;
                        i = 0;
                        i5 = 4;
                    }
                    i2 = i7;
                }
            } else {
                i2 = 0;
            }
            xd50 xd50Var4 = xd50Var;
            Integer numValueOf = Integer.valueOf(i2);
            if (hashSet.contains(numValueOf)) {
                throw new GeneralSecurityException(d6e.h(i2, "Id ", " is used twice in the keyset"));
            }
            hashSet.add(numValueOf);
            ze50 ze50VarB = ya60.b.b(d760Var2, c != d760Var2.a() ? xd50Var4 : numValueOf);
            a760 a760Var = new a760(ze50VarB);
            sb60 sb60Var = (sb60) fb60.b.c(ze50VarB);
            Integer num2 = (Integer) sb60Var.h;
            if (num2 != null && num2.intValue() != i2) {
                vf30.h("Wrong ID set for key with ID requirement");
                return xd50Var4;
            }
            ze60 ze60VarB = af60.B();
            se60 se60VarZ = ue60.z();
            String str = (String) sb60Var.c;
            se60VarZ.d();
            ue60.F((ue60) se60VarZ.c, str);
            bh60 bh60Var = (bh60) sb60Var.e;
            se60VarZ.d();
            ue60.G((ue60) se60VarZ.c, bh60Var);
            te60 te60Var = (te60) sb60Var.f;
            se60VarZ.d();
            ((ue60) se60VarZ.c).zze = te60Var.zza();
            ze60VarB.d();
            af60.D((af60) ze60VarB.c, (ue60) se60VarZ.c());
            ze60VarB.d();
            af60.I((af60) ze60VarB.c);
            ze60VarB.d();
            ((af60) ze60VarB.c).zzf = i2;
            qf60 qf60Var = (qf60) sb60Var.g;
            ze60VarB.d();
            ((af60) ze60VarB.c).zzg = qf60Var.zza();
            af60 af60Var = (af60) ze60VarB.c();
            ye60VarB.d();
            bf60.F((bf60) ye60VarB.c, af60Var);
            if (z660Var2.a) {
                if (num != null) {
                    vf30.h("Two primaries were set");
                    return xd50Var4;
                }
                num = numValueOf;
            }
            arrayList2.add(a760Var);
            c = 1;
            i = 0;
            xd50Var = xd50Var4;
        }
    }

    @Override // defpackage.or50
    public Object a(Object obj) {
        cf50 cf50Var = (cf50) this.c;
        g370 g370Var = (g370) this.d;
        String str = (String) this.e;
        cf50Var.getClass();
        cf50Var.c.execute(new c86(obj, (Object) str, (Object) g370Var, (byte) 17));
        return null;
    }

    public void b(int i) throws InvalidAlgorithmParameterException {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i * 8)));
        }
        this.c = Integer.valueOf(i);
    }

    @Override // defpackage.c660
    public /* bridge */ /* synthetic */ void c(Object obj) {
        ds50 ds50Var = (ds50) this.c;
        ds50Var.d(((a270) obj) == a270.zza);
        hs50 hs50Var = (hs50) this.d;
        if (hs50Var == null) {
            ((it50) this.e).f.b(ds50Var.o());
        } else {
            hs50Var.a(ds50Var);
            hs50Var.h();
        }
    }

    public void d(String str) {
        this.c = str;
    }

    public long e() {
        tr30 tr30Var = (tr30) this.e;
        if (tr30Var != null) {
            return tr30Var.e;
        }
        return -1L;
    }

    public void g(int i) throws GeneralSecurityException {
        if (i < 10 || i > 16) {
            throw new GeneralSecurityException(fbu.f(i, "Invalid tag size for AesCmacParameters: "));
        }
        this.d = Integer.valueOf(i);
    }

    public void h(boolean z) {
        this.d = Boolean.valueOf(z);
    }

    @Override // defpackage.lg60
    public void i(String str, int i, Throwable th, byte[] bArr, Map map) {
        ((ax60) this.e).r((String) this.c, i, th, bArr, (n35) this.d);
    }

    public void j() {
        this.e = Boolean.TRUE;
    }

    public Object k(ug10 ug10Var) throws GeneralSecurityException {
        gc60 gc60Var;
        if (ug10Var == null) {
            vf30.h("Currently only subclasses of InternalConfiguration are accepted");
            return null;
        }
        ob60 ob60Var = (ob60) ug10Var.c;
        HashMap map = ob60Var.b;
        if (!map.containsKey(s660.class)) {
            throw new GeneralSecurityException(d6e.B("No input primitive class for ", s660.class.toString(), " available"));
        }
        Class clsA = ((x760) map.get(s660.class)).a();
        List list = (List) this.d;
        int i = i760.a;
        bf60 bf60Var = (bf60) this.c;
        int iA = bf60Var.A();
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        for (af60 af60Var : bf60Var.E()) {
            if (af60Var.H() == 3) {
                if (!af60Var.G()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(af60Var.z())));
                }
                if (af60Var.C() == qf60.UNKNOWN_PREFIX) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(af60Var.z())));
                }
                if (af60Var.H() == 2) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(af60Var.z())));
                }
                if (af60Var.z() == iA) {
                    if (z2) {
                        vf30.h("keyset contains multiple primary keys");
                        return null;
                    }
                    z2 = true;
                }
                z &= af60Var.A().A() == te60.ASYMMETRIC_PUBLIC;
                i2++;
            }
        }
        if (i2 == 0) {
            vf30.h("keyset must contain at least one ENABLED key");
            return null;
        }
        if (!z2 && !z) {
            vf30.h("keyset doesn't contain a valid primary key");
            return null;
        }
        f2w f2wVar = new f2w(clsA);
        wa60 wa60Var = (wa60) this.e;
        if (((HashMap) f2wVar.d) == null) {
            k530.f("setAnnotations cannot be called after build");
            return null;
        }
        f2wVar.g = wa60Var;
        for (int i3 = 0; i3 < list.size(); i3++) {
            af60 af60VarC = bf60Var.C(i3);
            if (af60VarC.H() == 3) {
                a760 a760Var = (a760) list.get(i3);
                if (a760Var == null) {
                    throw new GeneralSecurityException("Key parsing of key with index " + i3 + " and type_url " + af60VarC.A().D() + " failed, unable to get primitive");
                }
                try {
                    Object objA = ob60Var.a(a760Var.a, clsA);
                    if (af60VarC.z() == bf60Var.A()) {
                        f2wVar.M(objA, af60VarC, true);
                    } else {
                        f2wVar.M(objA, af60VarC, false);
                    }
                } catch (GeneralSecurityException e) {
                    throw new GeneralSecurityException(u.k("Unable to get primitive ", clsA.toString(), " for key of type ", af60VarC.A().D(), ", see https://developers.google.com/tink/faq/registration_errors"), e);
                }
            }
        }
        HashMap map2 = (HashMap) f2wVar.d;
        if (map2 == null) {
            k530.f("build cannot be called twice");
            return null;
        }
        pb60 pb60Var = (pb60) f2wVar.f;
        wa60 wa60Var2 = (wa60) f2wVar.g;
        Class cls = (Class) f2wVar.c;
        gv50 gv50Var = new gv50();
        gv50Var.b = map2;
        gv50Var.c = pb60Var;
        gv50Var.d = wa60Var2;
        f2wVar.d = null;
        if (!map.containsKey(s660.class)) {
            throw new GeneralSecurityException("No wrapper found for ".concat(s660.class.toString()));
        }
        x760 x760Var = (x760) map.get(s660.class);
        if (!cls.equals(x760Var.a()) || !x760Var.a().equals(cls)) {
            vf30.h("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
            return null;
        }
        switch (x760Var.a) {
            case 0:
                return new w760(gv50Var);
            case 1:
                if (((pb60) gv50Var.c) != null) {
                    Iterator it = ((Map) gv50Var.b).values().iterator();
                    while (it.hasNext()) {
                        Iterator it2 = ((List) it.next()).iterator();
                        while (it2.hasNext()) {
                        }
                    }
                    gc60Var = new gc60();
                } else {
                    vf30.h("no primary in primitive set");
                    gc60Var = null;
                }
                return gc60Var;
            default:
                oc60 oc60Var = new oc60();
                if (((wa60) gv50Var.d).a.isEmpty()) {
                    return oc60Var;
                }
                ab60 ab60Var = (ab60) bb60.b.a.get();
                if (ab60Var == null) {
                    ab60Var = bb60.c;
                }
                jl50.b(gv50Var);
                ab60Var.getClass();
                return oc60Var;
        }
    }

    public kl40 l() {
        Boolean bool = (Boolean) this.d;
        if (bool == null) {
            k530.f("allowTestKeys must be set");
            return null;
        }
        if (((Boolean) this.e) != null) {
            return new kl40((String) this.c, bool.booleanValue(), ((Boolean) this.e).booleanValue());
        }
        k530.f("isGoogleOrPlatformOnly must be set");
        return null;
    }

    public o860 m() throws GeneralSecurityException {
        sk40 sk40Var;
        qg60 qg60VarB;
        u860 u860Var = (u860) this.c;
        if (u860Var == null || (sk40Var = (sk40) this.d) == null) {
            vf30.h("Cannot build without parameters and/or key material");
            return null;
        }
        if (u860Var.a != ((qg60) sk40Var.b).a.length) {
            vf30.h("Key size mismatch");
            return null;
        }
        if (u860Var.a() && ((Integer) this.e) == null) {
            vf30.h("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((u860) this.c).a() && ((Integer) this.e) != null) {
            vf30.h("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        t860 t860Var = ((u860) this.c).b;
        if (t860Var == t860.f) {
            qg60VarB = gb60.a;
        } else if (t860Var == t860.e) {
            qg60VarB = gb60.a(((Integer) this.e).intValue());
        } else {
            if (t860Var != t860.d) {
                k530.f("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(t860Var)));
                return null;
            }
            qg60VarB = gb60.b(((Integer) this.e).intValue());
        }
        return new o860((u860) this.c, (sk40) this.d, qg60VarB, (Integer) this.e);
    }

    public cc60 n() throws GeneralSecurityException {
        Integer num = (Integer) this.c;
        if (num == null) {
            vf30.h("key size not set");
            return null;
        }
        if (((Integer) this.d) != null) {
            return new cc60(num.intValue(), ((Integer) this.d).intValue(), (i860) this.e);
        }
        vf30.h("tag size not set");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    public void o(uy50 uy50Var, Uri uri, Map map, long j, long j2, j470 j470Var) throws zzwe {
        cs30 cs30Var;
        tr30 tr30Var = new tr30(uy50Var, j, j2);
        this.e = tr30Var;
        if (((cs30) this.d) != null) {
            return;
        }
        cs30[] cs30VarArrE = ((fs30) this.c).e(uri, map);
        int length = cs30VarArrE.length;
        m160 m160Var = o160.c;
        v060.a(length, "expectedSize");
        l160 l160Var = new l160(length);
        boolean z = true;
        if (length == 1) {
            cs30Var = cs30VarArrE[0];
            this.d = cs30Var;
        } else {
            for (cs30 cs30Var2 : cs30VarArrE) {
                try {
                    if (cs30Var2.n(tr30Var)) {
                        this.d = cs30Var2;
                        tr30Var.g = 0;
                        break;
                    }
                    l160Var.c(cs30Var2.k());
                    boolean z2 = ((cs30) this.d) != null || tr30Var.e == j;
                    i150.f(z2);
                    tr30Var.g = 0;
                } catch (EOFException unused) {
                    if (((cs30) this.d) != null || tr30Var.e == j) {
                    }
                } catch (Throwable th) {
                    if (((cs30) this.d) == null && tr30Var.e != j) {
                        z = false;
                    }
                    i150.f(z);
                    tr30Var.g = 0;
                    throw th;
                }
                i150.f(z2);
                tr30Var.g = 0;
            }
            cs30 cs30Var3 = (cs30) this.d;
            if (cs30Var3 == null) {
                Iterator it = ym40.c(o160.u(cs30VarArrE), new ew30((byte) 22)).iterator();
                StringBuilder sb = new StringBuilder();
                lz50.c(sb, it, ", ");
                String strB = d6e.B("None of the available extractors (", sb.toString(), ") could read the stream.");
                g260 g260VarF = l160Var.f();
                zzwe zzweVar = new zzwe(strB, null, false, 1);
                o160.t(g260VarF);
                throw zzweVar;
            }
            cs30Var = cs30Var3;
        }
        cs30Var.o(j470Var);
    }

    public a660 p(zzbud zzbudVar, wd50 wd50Var, wd50 wd50Var2, g560 g560Var) {
        pp40 pp40Var = (pp40) this.c;
        String str = zzbudVar.e;
        m170 m170Var = g470.A.c;
        return ha50.c(ha50.h(ha50.h(a660.r(m170.d(str) ? ha50.d(new zzdwr(1)) : ha50.c(wd50Var.l(zzbudVar), ExecutionException.class, new ry30((byte) 8), pp40Var)), new ry30((byte) 7), pp40Var), g560Var, pp40Var), zzdwr.class, new ii40((Object) this, (Object) wd50Var2, (Object) zzbudVar, (Object) g560Var, (byte) 3), pp40Var);
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        ds50 ds50Var = (ds50) this.c;
        ds50Var.d(false);
        hs50 hs50Var = (hs50) this.d;
        if (hs50Var == null) {
            ((it50) this.e).f.b(ds50Var.o());
        } else {
            hs50Var.a(ds50Var);
            hs50Var.h();
        }
    }

    public String toString() {
        switch (this.b) {
            case 4:
                int i = i760.a;
                cf60 cf60VarZ = ff60.z();
                bf60 bf60Var = (bf60) this.c;
                int iA = bf60Var.A();
                cf60VarZ.d();
                ((ff60) cf60VarZ.c).zzc = iA;
                for (af60 af60Var : bf60Var.E()) {
                    df60 df60VarZ = ef60.z();
                    String strD = af60Var.A().D();
                    df60VarZ.d();
                    ef60.C((ef60) df60VarZ.c, strD);
                    int iH = af60Var.H();
                    df60VarZ.d();
                    ef60.D((ef60) df60VarZ.c, iH);
                    qf60 qf60VarC = af60Var.C();
                    df60VarZ.d();
                    ((ef60) df60VarZ.c).zzf = qf60VarC.zza();
                    int iZ = af60Var.z();
                    df60VarZ.d();
                    ((ef60) df60VarZ.c).zze = iZ;
                    ef60 ef60Var = (ef60) df60VarZ.c();
                    cf60VarZ.d();
                    ff60.A((ff60) cf60VarZ.c, ef60Var);
                }
                return ((ff60) cf60VarZ.c()).toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ xd50(byte b) {
        this.b = b;
        this.c = null;
        this.d = null;
        this.e = null;
    }

    public /* synthetic */ xd50(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ xd50(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.b = b;
        this.c = obj2;
        this.d = obj3;
        this.e = obj;
    }

    public xd50(fs30 fs30Var) {
        this.b = (byte) 9;
        this.c = fs30Var;
    }

    public /* synthetic */ xd50() {
        this.b = (byte) 6;
        this.c = null;
        this.d = null;
        this.e = i860.i;
    }

    public xd50(bf60 bf60Var, List list) {
        this.b = (byte) 4;
        this.c = bf60Var;
        this.d = list;
        this.e = wa60.b;
    }
}
