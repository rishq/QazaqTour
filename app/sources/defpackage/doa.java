package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.memory.MemoryCache$Key;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class doa extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public Object n;
    public Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public doa(hoa hoaVar, rcg rcgVar, Object obj, dbo dboVar, lxa lxaVar, MemoryCache$Key memoryCache$Key, x1s x1sVar, Continuation continuation) {
        super(2, continuation);
        this.j = hoaVar;
        this.k = rcgVar;
        this.l = obj;
        this.n = dboVar;
        this.m = lxaVar;
        this.o = memoryCache$Key;
        this.p = x1sVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        Object obj3 = this.k;
        Object obj4 = this.p;
        switch (b) {
            case 0:
                return new doa((hoa) this.j, (els) this.n, (els) this.o, (rcg) obj3, this.l, (els) obj4, (lxa) obj2, continuation);
            case 1:
                return new doa((hoa) this.j, (rcg) obj3, this.l, (dbo) this.n, (lxa) obj2, (MemoryCache$Key) this.o, (x1s) obj4, continuation);
            default:
                return new doa((m7i) obj4, (k7i) obj3, (to6) this.l, (Function2) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((doa) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:108:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0091  */
    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:59:0x012f  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        doa doaVar;
        y1s y1sVar;
        Bitmap bitmap;
        boolean z;
        els elsVar;
        Throwable th;
        els elsVar2;
        m7h m7hVar;
        f8i f8iVar;
        m7h m7hVar2;
        f8i f8iVar2;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                hoa hoaVar = (hoa) this.j;
                htw htwVar = (htw) ((els) this.n).b;
                yg5 yg5Var = (yg5) ((els) this.o).b;
                rcg rcgVar = (rcg) this.k;
                Object obj2 = this.l;
                dbo dboVar = (dbo) ((els) this.p).b;
                lxa lxaVar = (lxa) this.m;
                this.i = true;
                Object objB = hoaVar.b(htwVar, yg5Var, rcgVar, obj2, dboVar, lxaVar, this);
                return objB == vo6Var ? vo6Var : objB;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    hoa hoaVar2 = (hoa) this.j;
                    rcg rcgVar2 = (rcg) this.k;
                    Object obj3 = this.l;
                    dbo dboVar2 = (dbo) this.n;
                    lxa lxaVar2 = (lxa) this.m;
                    this.i = true;
                    doaVar = this;
                    obj = hoaVar2.c(rcgVar2, obj3, dboVar2, lxaVar2, doaVar);
                    if (obj == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    doaVar = this;
                }
                aoa aoaVar = (aoa) obj;
                g3y g3yVar = ((hoa) doaVar.j).b;
                synchronized (g3yVar) {
                    try {
                        u1s u1sVar = (u1s) g3yVar.b.get();
                        if (u1sVar == null) {
                            g3yVar.b();
                        } else if (g3yVar.c == null) {
                            Context context = u1sVar.a;
                            g3yVar.c = context;
                            context.registerComponentCallbacks(g3yVar);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                c6j c6jVar = ((hoa) doaVar.j).d;
                MemoryCache$Key memoryCache$Key = (MemoryCache$Key) doaVar.o;
                if (!((rcg) doaVar.k).o.getWriteEnabled() || (y1sVar = (y1s) ((u1s) c6jVar.c).c.getValue()) == null || memoryCache$Key == null) {
                    z = false;
                } else {
                    Drawable drawable = aoaVar.a;
                    BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
                    if (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) {
                        z = false;
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("coil#is_sampled", Boolean.valueOf(aoaVar.b));
                        String str = aoaVar.d;
                        if (str != null) {
                            linkedHashMap.put("coil#disk_cache_key", str);
                        }
                        y1sVar.a.h(new MemoryCache$Key(memoryCache$Key.b, cn3.v0(memoryCache$Key.c)), bitmap, cn3.v0(linkedHashMap));
                        z = true;
                    }
                }
                Drawable drawable2 = aoaVar.a;
                rcg rcgVar3 = (rcg) doaVar.k;
                doa doaVar2 = doaVar;
                b98 b98Var = aoaVar.c;
                MemoryCache$Key memoryCache$Key2 = z ? (MemoryCache$Key) doaVar2.o : null;
                String str2 = aoaVar.d;
                boolean z4 = aoaVar.b;
                x1s x1sVar = (x1s) doaVar2.p;
                Bitmap.Config[] configArr = i.a;
                return new rox(drawable2, rcgVar3, b98Var, memoryCache$Key2, str2, z4, x1sVar != null && x1sVar.g);
            default:
                m7i m7iVar = (m7i) this.p;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (z5) {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    elsVar = (els) this.o;
                    elsVar2 = (els) this.n;
                    try {
                        hzg.W(obj);
                        m7hVar2 = (m7h) elsVar2.b;
                        if (m7hVar2 != null) {
                            m7hVar2.a(null);
                        }
                        f8iVar2 = (f8i) elsVar.b;
                        if (f8iVar2 != null) {
                            m7iVar.c(f8iVar2);
                        }
                        return Unit.a;
                    } catch (Throwable th3) {
                        th = th3;
                        m7hVar = (m7h) elsVar2.b;
                        if (m7hVar != null) {
                            m7hVar.a(null);
                        }
                        f8iVar = (f8i) elsVar.b;
                        if (f8iVar != null) {
                            throw th;
                        }
                        m7iVar.c(f8iVar);
                        throw th;
                    }
                }
                hzg.W(obj);
                if (m7iVar.b() == k7i.DESTROYED) {
                    return Unit.a;
                }
                els elsVar3 = new els();
                els elsVar4 = new els();
                try {
                    k7i k7iVar = (k7i) this.k;
                    to6 to6Var = (to6) this.l;
                    Function2 function2 = (Function2) this.m;
                    this.n = elsVar3;
                    this.o = elsVar4;
                    this.j = to6Var;
                    this.i = true;
                    d74 d74Var = new d74(1, ozg.b(this));
                    d74Var.q();
                    j7i.Companion.getClass();
                    z2t z2tVar = new z2t(h7i.c(k7iVar), elsVar3, to6Var, h7i.a(k7iVar), d74Var, uq50.f(), function2);
                    elsVar4.b = z2tVar;
                    m7iVar.a(z2tVar);
                    if (d74Var.o() == vo6Var3) {
                        return vo6Var3;
                    }
                    elsVar = elsVar4;
                    elsVar2 = elsVar3;
                    m7hVar2 = (m7h) elsVar2.b;
                    if (m7hVar2 != null) {
                        m7hVar2.a(null);
                    }
                    f8iVar2 = (f8i) elsVar.b;
                    if (f8iVar2 != null) {
                        m7iVar.c(f8iVar2);
                    }
                    return Unit.a;
                } catch (Throwable th4) {
                    elsVar = elsVar4;
                    th = th4;
                    elsVar2 = elsVar3;
                    m7hVar = (m7h) elsVar2.b;
                    if (m7hVar != null) {
                        m7hVar.a(null);
                    }
                    f8iVar = (f8i) elsVar.b;
                    if (f8iVar != null) {
                        throw th;
                    }
                    m7iVar.c(f8iVar);
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public doa(hoa hoaVar, els elsVar, els elsVar2, rcg rcgVar, Object obj, els elsVar3, lxa lxaVar, Continuation continuation) {
        super(2, continuation);
        this.j = hoaVar;
        this.n = elsVar;
        this.o = elsVar2;
        this.k = rcgVar;
        this.l = obj;
        this.p = elsVar3;
        this.m = lxaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public doa(m7i m7iVar, k7i k7iVar, to6 to6Var, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.p = m7iVar;
        this.k = k7iVar;
        this.l = to6Var;
        this.m = function2;
    }
}
