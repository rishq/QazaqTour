package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class byh extends luk {
    public static final /* synthetic */ dgh[] m = {new lkr(byh.class, "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;", 0), new lkr(byh.class, "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;", 0), new lkr(byh.class, "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;", 0)};
    public final opv b;
    public final byh c;
    public final wbj d;
    public final bcj e;
    public final ybj f;
    public final ccj g;
    public final ybj h;
    public final bcj i;
    public final bcj j;
    public final bcj k;
    public final ybj l;

    public byh(opv opvVar, oxh oxhVar) {
        opvVar.getClass();
        this.b = opvVar;
        this.c = oxhVar;
        b00 b00Var = (b00) opvVar.b;
        fcj fcjVar = (fcj) b00Var.a;
        byte b = 0;
        xxh xxhVar = new xxh(this, b);
        y9a y9aVar = y9a.b;
        if (y9aVar == null) {
            fcj.a(27);
            throw null;
        }
        this.d = new wbj(fcjVar, xxhVar, y9aVar);
        byte b2 = 1;
        this.e = new bcj(fcjVar, new xxh(this, b2));
        this.f = fcjVar.b(new yxh(this, b));
        this.g = ((fcj) b00Var.a).c(new yxh(this, b2));
        byte b3 = 2;
        this.h = ((fcj) b00Var.a).b(new yxh(this, b3));
        fcj fcjVar2 = (fcj) b00Var.a;
        this.i = new bcj(fcjVar2, new xxh(this, b3));
        byte b4 = 3;
        this.j = new bcj(fcjVar2, new xxh(this, b4));
        this.k = new bcj(fcjVar2, new xxh(this, (byte) 4));
        this.l = fcjVar2.b(new yxh(this, b4));
    }

    public static vmh l(uns unsVar, opv opvVar) {
        unsVar.getClass();
        return ((rt60) opvVar.e).N(unsVar.k(), oie.I(q410.COMMON, unsVar.b().i(), null, 6));
    }

    public static ayh u(opv opvVar, s4e s4eVar, List list) {
        Pair pair;
        ckl cklVarB;
        list.getClass();
        u52 u52VarT0 = CollectionsKt.T0(list);
        ArrayList arrayList = new ArrayList(jz4.q(10, u52VarT0));
        Iterator it = u52VarT0.iterator();
        boolean z = false;
        while (true) {
            s3 s3Var = (s3) it;
            if (!((Iterator) s3Var.d).hasNext()) {
                return new ayh(CollectionsKt.M0(arrayList), z);
            }
            IndexedValue indexedValue = (IndexedValue) s3Var.next();
            int i = indexedValue.a;
            aos aosVar = (aos) indexedValue.b;
            hxh hxhVarR = o41.R(opvVar, aosVar);
            rt60 rt60Var = (rt60) opvVar.e;
            aal aalVar = (aal) ((b00) opvVar.b).h;
            z6h z6hVarI = oie.I(q410.COMMON, false, null, 7);
            if (aosVar.d()) {
                yns ynsVarC = aosVar.c();
                ens ensVar = ynsVarC instanceof ens ? (ens) ynsVarC : null;
                if (ensVar == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + aosVar);
                }
                od10 od10VarM = rt60Var.M(ensVar, z6hVarI, true);
                pair = new Pair(od10VarM, aalVar.f.f(od10VarM));
            } else {
                pair = new Pair(rt60Var.N(aosVar.c(), z6hVarI), null);
            }
            vmh vmhVar = (vmh) pair.b;
            vmh vmhVar2 = (vmh) pair.c;
            if (Intrinsics.f(s4eVar.getName().b(), "equals") && list.size() == 1 && aalVar.f.p().equals(vmhVar)) {
                cklVarB = ckl.e("other");
            } else {
                cklVarB = aosVar.b();
                if (cklVarB == null) {
                    z = true;
                }
                if (cklVarB == null) {
                    cklVarB = ckl.e("p" + i);
                }
            }
            arrayList.add(new lc20(s4eVar, null, i, hxhVarR, cklVarB, vmhVar, false, false, false, vmhVar2, jy9.J(aosVar)));
        }
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Set a() {
        return (Set) bb20.V(this.i, m[0]);
    }

    @Override // defpackage.luk, defpackage.kuk
    public Collection b(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return !a().contains(cklVar) ? y9a.b : (Collection) this.h.invoke(cklVar);
    }

    @Override // defpackage.luk, defpackage.kuk
    public Collection d(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return !g().contains(cklVar) ? y9a.b : (Collection) this.l.invoke(cklVar);
    }

    @Override // defpackage.luk, defpackage.kuk
    public Collection e(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        return (Collection) this.d.invoke();
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Set f() {
        return (Set) bb20.V(this.k, m[2]);
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Set g() {
        return (Set) bb20.V(this.j, m[1]);
    }

    public Set h(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        return jaa.b;
    }

    public Set i(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        return jaa.b;
    }

    public lh8 k() {
        return kh8.a;
    }

    public Set o(g69 g69Var) {
        g69Var.getClass();
        return jaa.b;
    }

    public e3s p() {
        return null;
    }

    public abstract eh8 q();

    public boolean r(n6h n6hVar) {
        return true;
    }

    public zxh s(uns unsVar, ArrayList arrayList, vmh vmhVar, List list) {
        unsVar.getClass();
        vmhVar.getClass();
        list.getClass();
        return new zxh(vmhVar, list, arrayList, y9a.b);
    }

    public final n6h t(uns unsVar) {
        i6l i6lVar;
        unsVar.getClass();
        opv opvVar = this.b;
        n6h n6hVarF0 = n6h.F0(q(), o41.R(opvVar, unsVar), unsVar.d(), jy9.J(unsVar), ((lh8) this.e.invoke()).e(unsVar.d()) != null && ((ArrayList) unsVar.l()).isEmpty());
        opvVar.getClass();
        opv opvVar2 = new opv((b00) opvVar.b, new zez(opvVar, n6hVarF0, unsVar, 0), (xvh) opvVar.d);
        ArrayList typeParameters = unsVar.getTypeParameters();
        ArrayList arrayList = new ArrayList(jz4.q(10, typeParameters));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            t310 t310VarO = ((z310) opvVar2.c).o((zns) it.next());
            t310VarO.getClass();
            arrayList.add(t310VarO);
        }
        ayh ayhVarU = u(opvVar2, n6hVarF0, unsVar.l());
        zxh zxhVarS = s(unsVar, arrayList, l(unsVar, opvVar2), ayhVarU.b());
        e3s e3sVarP = p();
        y9a y9aVar = y9a.b;
        List listC = zxhVarS.c();
        List listD = zxhVarS.d();
        vmh vmhVarB = zxhVarS.b();
        g6l g6lVar = i6l.Companion;
        boolean zG = unsVar.g();
        boolean zH = unsVar.h();
        g6lVar.getClass();
        if (zG) {
            i6lVar = i6l.ABSTRACT;
        } else {
            i6lVar = !zH ? i6l.OPEN : i6l.FINAL;
        }
        i6l i6lVar2 = i6lVar;
        zt8 zt8VarY = qri.Y(unsVar.f());
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        n6hVarF0.E0(null, e3sVarP, y9aVar, listC, listD, vmhVarB, i6lVar2, zt8VarY, aaaVar);
        n6hVarF0.q = unsVar.m();
        n6hVarF0.G0(false, ayhVarU.c());
        if (zxhVarS.a().isEmpty()) {
            return n6hVarF0;
        }
        if (zxhVarS.a() != null) {
            k530.o("Should not be called");
            return null;
        }
        vbh.a(6);
        throw null;
    }

    public String toString() {
        return "Lazy scope for " + q();
    }

    public void j(ckl cklVar, ArrayList arrayList) {
    }

    public void m(LinkedHashSet linkedHashSet, ckl cklVar) {
    }

    public void n(ckl cklVar, ArrayList arrayList) {
    }
}
