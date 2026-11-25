package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yut {
    public final ceh a;
    public final Context b;
    public final String c;
    public final ArrayList d;
    public final ArrayList e;
    public Executor f;
    public Executor g;
    public o6s h;
    public boolean i;
    public avt j;
    public final pnj k;
    public final LinkedHashSet l;
    public final LinkedHashSet m;
    public final ArrayList n;
    public boolean o;
    public boolean p;

    public yut(Context context, Class cls, String str) {
        context.getClass();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.j = avt.AUTOMATIC;
        this.k = new pnj((byte) 2);
        this.l = new LinkedHashSet();
        this.m = new LinkedHashSet();
        this.n = new ArrayList();
        this.o = true;
        this.a = tos.a.b(cls);
        this.b = context;
        this.c = str;
    }

    public final void a(r3l... r3lVarArr) {
        for (r3l r3lVar : r3lVarArr) {
            Integer numValueOf = Integer.valueOf(r3lVar.a);
            LinkedHashSet linkedHashSet = this.m;
            linkedHashSet.add(numValueOf);
            linkedHashSet.add(Integer.valueOf(r3lVar.b));
        }
        for (r3l r3lVar2 : (r3l[]) Arrays.copyOf(r3lVarArr, r3lVarArr.length)) {
            this.k.a(r3lVar2);
        }
    }

    public final bvt b() {
        mkg mkgVarG;
        Executor executor = this.f;
        if (executor == null && this.g == null) {
            lz1 lz1Var = mz1.h;
            this.g = lz1Var;
            this.f = lz1Var;
        } else if (executor != null && this.g == null) {
            this.g = executor;
        } else if (executor == null) {
            this.f = this.g;
        }
        LinkedHashSet linkedHashSet = this.m;
        LinkedHashSet linkedHashSet2 = this.l;
        l3j.R(linkedHashSet, linkedHashSet2);
        ksx pk5Var = this.h;
        if (pk5Var == null) {
            pk5Var = new pk5((byte) 8);
        }
        ksx ksxVar = pk5Var;
        boolean z = this.i;
        avt avtVar = this.j;
        Context context = this.b;
        avt avtVarResolve$room_runtime = avtVar.resolve$room_runtime(context);
        Executor executor2 = this.f;
        lsx lsxVar = null;
        if (executor2 == null) {
            k530.l("Required value was null.");
            return null;
        }
        Executor executor3 = this.g;
        if (executor3 == null) {
            k530.l("Required value was null.");
            return null;
        }
        ia8 ia8Var = new ia8(context, this.c, ksxVar, this.k, this.d, z, avtVarResolve$room_runtime, executor2, executor3, null, this.o, this.p, linkedHashSet2, null, null, null, this.e, this.n, false, null, null);
        bvt bvtVar = (bvt) nat.I(vbh.E(this.a));
        bvtVar.getClass();
        bvtVar.k = true;
        try {
            mkgVarG = bvtVar.g();
            mkgVarG.getClass();
        } catch (v6n unused) {
            mkgVarG = null;
        }
        bvtVar.e = mkgVarG == null ? new xut(ia8Var, new ucr(bvtVar, (byte) 27), new mth(bvtVar, (byte) 24)) : new xut(ia8Var, mkgVarG, new mth(bvtVar, (byte) 25));
        bvtVar.f = bvtVar.f();
        l3j.Q(bvtVar, ia8Var);
        l3j.S(bvtVar, ia8Var);
        bvtVar.c = ia8Var.h;
        bvtVar.d = new imv(ia8Var.i, (byte) 1);
        Executor executor4 = bvtVar.c;
        if (executor4 == null) {
            Intrinsics.l("internalQueryExecutor");
            throw null;
        }
        mj6 mj6VarJ = al6.J(oo3.J(executor4).plus(ln1.f()));
        bvtVar.a = mj6VarJ;
        CoroutineContext coroutineContext = mj6VarJ.b;
        imv imvVar = bvtVar.d;
        if (imvVar == null) {
            Intrinsics.l("internalTransactionExecutor");
            throw null;
        }
        bvtVar.b = coroutineContext.plus(oo3.J(imvVar));
        bvtVar.h = ia8Var.f;
        xut xutVar = bvtVar.e;
        if (xutVar == null) {
            Intrinsics.l("connectionManager");
            throw null;
        }
        lsx lsxVarC = xutVar.c();
        if (lsxVarC != null) {
            while (!(lsxVarC instanceof hxq)) {
                if (!(lsxVarC instanceof eu8)) {
                    lsxVarC = null;
                    break;
                }
                lsxVarC = ((eu8) lsxVarC).getDelegate();
            }
        } else {
            lsxVarC = null;
            break;
        }
        xut xutVar2 = bvtVar.e;
        if (xutVar2 == null) {
            Intrinsics.l("connectionManager");
            throw null;
        }
        lsx lsxVarC2 = xutVar2.c();
        if (lsxVarC2 != null) {
            while (!(lsxVarC2 instanceof ao2)) {
                if (lsxVarC2 instanceof eu8) {
                    lsxVarC2 = ((eu8) lsxVarC2).getDelegate();
                }
            }
            lsxVar = lsxVarC2;
        }
        return bvtVar;
    }
}
