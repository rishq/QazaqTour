package defpackage;

import com.qazaqtour.model.MapIdentifier;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ww5 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww5(g4k g4kVar, t1d t1dVar, MapIdentifier mapIdentifier, String str, Continuation continuation) {
        super(1, continuation);
        this.h = (byte) 4;
        this.j = g4kVar;
        this.l = t1dVar;
        this.m = mapIdentifier;
        this.k = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.m;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                return new ww5((zk60) this.j, (String) this.k, (String) obj2, (String) obj, continuation, (byte) 0);
            case 1:
                return new ww5((c26) this.j, (a46) this.k, (k46) obj2, (nj5) obj, continuation, (byte) 1);
            case 2:
                return new ww5((jv7) this.j, (List) this.k, (pau) obj2, (r30) obj, continuation, (byte) 2);
            case 3:
                return new ww5((xxc) obj2, obj, continuation, (byte) 3);
            case 4:
                return new ww5((g4k) this.j, (t1d) obj2, (MapIdentifier) obj, (String) this.k, continuation);
            default:
                return new ww5((szs) obj2, (zks) obj, continuation, (byte) 5);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((ww5) create(continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Exception {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        FileOutputStream fileOutputStream3;
        Throwable th;
        Long mapRemoteId;
        Object objE;
        szs szsVar;
        zks zksVar;
        boolean zBooleanValue = true;
        char c = 1;
        Object[] objArr = 0;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (z) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                qca qcaVar = (qca) ((zk60) this.j).c;
                pca pcaVar = new pca((String) this.k, (String) this.l, (String) this.m);
                this.i = true;
                Object objA = qcaVar.a(pcaVar, this);
                return objA == vo6Var ? vo6Var : objA;
            case 1:
                c26 c26Var = (c26) this.j;
                a46 a46Var = (a46) this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    c26Var.c.b(c26.c(a46Var), kf0.NoContent, gf0.ConnectWithFriends);
                    long j = a46Var.b;
                    k46 k46Var = (k46) this.l;
                    nj5 nj5Var = (nj5) this.m;
                    this.i = true;
                    if (c26Var.b(j, k46Var, nj5Var, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (z3) {
                    if (z3) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                bov bovVar = ((jv7) this.j).b;
                List list = (List) this.k;
                pau pauVar = (pau) this.l;
                r30 r30Var = (r30) this.m;
                tov tovVarV = chj.V(pauVar);
                List<vie> list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (vie vieVar : list2) {
                    arrayList.add(new rcu(vieVar.b, vieVar.c));
                }
                scu scuVar = new scu(tovVarV, arrayList, r30Var != null ? Long.valueOf(r30Var.a) : null, chj.Q(pauVar));
                this.i = true;
                Object objI = bovVar.i(scuVar, this);
                return objI == vo6Var3 ? vo6Var3 : objI;
            case 3:
                File file = ((xxc) this.l).a;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                try {
                    if (!z4) {
                        hzg.W(obj);
                        fileOutputStream = new FileOutputStream(file);
                        Object obj2 = this.m;
                        try {
                            e0t e0tVar = e0t.p;
                            h1s h1sVar = new h1s(fileOutputStream);
                            this.j = fileOutputStream;
                            this.k = fileOutputStream;
                            this.i = true;
                            if (e0tVar.P(obj2, h1sVar, this) == vo6Var4) {
                                return vo6Var4;
                            }
                            fileOutputStream2 = fileOutputStream;
                            fileOutputStream3 = fileOutputStream2;
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            throw th;
                        }
                    } else {
                        if (!z4) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fileOutputStream2 = (FileOutputStream) this.k;
                        fileOutputStream3 = (FileOutputStream) this.j;
                        try {
                            hzg.W(obj);
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = fileOutputStream3;
                            th = th;
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                vbh.o(fileOutputStream, th);
                                throw th4;
                            }
                        }
                    }
                    fileOutputStream2.getFD().sync();
                    Unit unit = Unit.a;
                    vbh.o(fileOutputStream3, null);
                    return Unit.a;
                } catch (Exception e) {
                    if (e instanceof FileNotFoundException) {
                        throw kf60.V(file.getParent(), (FileNotFoundException) e);
                    }
                    throw e;
                }
            case 4:
                MapIdentifier mapIdentifier = (MapIdentifier) this.m;
                g4k g4kVar = (g4k) this.j;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    ln1.f0(a930.G(g4kVar), null, null, new u3k(g4kVar, objArr == true ? 1 : 0, (String) this.k, c == true ? 1 : 0), 3);
                    if (!((t1d) this.l).d && (mapRemoteId = mapIdentifier.getMapRemoteId()) != null) {
                        long jLongValue = mapRemoteId.longValue();
                        k3l k3lVar = g4kVar.v;
                        Long trailRemoteId = mapIdentifier.getTrailRemoteId();
                        this.i = true;
                        k3lVar.getClass();
                        if (al6.a0(new fn((Object) k3lVar, jLongValue, (Object) trailRemoteId, (Continuation) null, (byte) 1), this) == vo6Var5) {
                            return vo6Var5;
                        }
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                szs szsVar2 = (szs) this.l;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    x1p x1pVar = (x1p) szsVar2.c.B(new ais((byte) 16));
                    if (x1pVar != null) {
                        zks zksVar2 = (zks) this.m;
                        swf swfVar = szsVar2.b;
                        h1j h1jVar = h1j.REFRESH;
                        this.j = szsVar2;
                        this.k = zksVar2;
                        this.i = true;
                        objE = swfVar.E(h1jVar, x1pVar, this);
                        if (objE == vo6Var6) {
                            return vo6Var6;
                        }
                        szsVar = szsVar2;
                        zksVar = zksVar2;
                    }
                    return Unit.a;
                }
                if (!z6) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zksVar = (zks) this.k;
                szsVar = (szs) this.j;
                hzg.W(obj);
                objE = obj;
                pzs pzsVar = (pzs) objE;
                if (pzsVar instanceof ozs) {
                    zBooleanValue = ((Boolean) szsVar.c.B(new ucr((ozs) pzsVar, (byte) 18))).booleanValue();
                } else {
                    if (!(pzsVar instanceof nzs)) {
                        k530.a();
                        return null;
                    }
                    pl40 pl40Var = szsVar.c;
                    nzs nzsVar = (nzs) pzsVar;
                    synchronized (((iyu) pl40Var.c)) {
                        h9 h9Var = (h9) pl40Var.e;
                        h1j h1jVar2 = h1j.REFRESH;
                        h9Var.a(h1jVar2);
                        h9Var.f(h1jVar2, new z0j(nzsVar.a));
                        if (h9Var.d() == null) {
                            zBooleanValue = false;
                        }
                        ((e6x) pl40Var.d).m(null, ((h9) pl40Var.e).b());
                    }
                }
                zksVar.b = zBooleanValue;
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ww5(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ww5(Object obj, Object obj2, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.l = obj;
        this.m = obj2;
    }
}
