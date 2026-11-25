package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z7q extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ a8q j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z7q(a8q a8qVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = a8qVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        a8q a8qVar = this.j;
        switch (b) {
            case 0:
                return new z7q(a8qVar, continuation, (byte) 0);
            case 1:
                return new z7q(a8qVar, continuation, (byte) 1);
            case 2:
                return new z7q(a8qVar, continuation, (byte) 2);
            case 3:
                return new z7q(a8qVar, continuation, (byte) 3);
            case 4:
                return new z7q(a8qVar, continuation, (byte) 4);
            case 5:
                return new z7q(a8qVar, continuation, (byte) 5);
            case 6:
                return new z7q(a8qVar, continuation, (byte) 6);
            case 7:
                return new z7q(a8qVar, continuation, (byte) 7);
            case 8:
                return new z7q(a8qVar, continuation, (byte) 8);
            default:
                return new z7q(a8qVar, continuation, (byte) 9);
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
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
        }
        return ((z7q) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:126:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    /* JADX WARN: Code duplicated, block: B:52:0x012e  */
    /* JADX WARN: Code duplicated, block: B:57:0x014d  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        HashSet hashSet;
        ArrayList arrayList;
        Set set;
        b6x b6xVar;
        e6x e6xVar;
        Object value;
        Set setQ0;
        wbq wbqVarU4;
        Object value2;
        wbq wbqVarU5;
        byte b = this.h;
        t7q t7qVar = t7q.a;
        a8q a8qVar = this.j;
        b40 b40Var = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    cl20 cl20Var = a8qVar.s;
                    q7q q7qVar = new q7q(new wwp((byte) 5));
                    this.i = true;
                    if (cl20Var.c.send(q7qVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    cl20 cl20Var2 = a8qVar.s;
                    r7q r7qVar = new r7q(true);
                    this.i = true;
                    if (cl20Var2.c.send(r7qVar, this) == vo6Var2) {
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
                if (!z3) {
                    hzg.W(obj);
                    cl20 cl20Var3 = a8qVar.s;
                    this.i = true;
                    if (cl20Var3.c.send(t7qVar, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    cl20 cl20Var4 = a8qVar.s;
                    r7q r7qVar2 = new r7q(false);
                    this.i = true;
                    if (cl20Var4.c.send(r7qVar2, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    cl20 cl20Var5 = a8qVar.s;
                    this.i = true;
                    if (cl20Var5.c.send(t7qVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    cl20 cl20Var6 = a8qVar.s;
                    this.i = true;
                    if (cl20Var6.c.send(v7q.a, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    Long l = a8qVar.r.b;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        rle rleVar = a8qVar.d;
                        this.i = true;
                        obj = ((sfk) rleVar).d0(jLongValue, this);
                        if (obj == vo6Var7) {
                            return vo6Var7;
                        }
                    }
                    if (b40Var != null) {
                        Set setA = a8qVar.e.a(b40Var.getMapPhotos(), b40Var.getProfilePhotoId());
                        hashSet = new HashSet();
                        arrayList = new ArrayList();
                        for (Object obj2 : setA) {
                            if (hashSet.add(((qt) obj2).a)) {
                                arrayList.add(obj2);
                            }
                        }
                        set = setA;
                        if (arrayList.size() != set.size()) {
                            tfj.h(a8qVar.h, "PhotoGalleryViewModel", fbu.e(set.size(), arrayList.size(), "MapPhotos have duplicates - ", " map photos with duplicates, ", " without"), null, null, null, 28);
                        }
                        b6xVar = a8qVar.c;
                        b6xVar.getClass();
                        e6xVar = b6xVar.c;
                        do {
                            value = e6xVar.getValue();
                            us5 us5Var = a8qVar.j;
                            setQ0 = CollectionsKt.Q0(arrayList);
                            wbqVarU4 = a8qVar.U4();
                            us5Var.getClass();
                        } while (!e6xVar.k(value, us5.o(setQ0, wbqVarU4)));
                    }
                    return Unit.a;
                }
                if (!z7) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                b40Var = (b40) obj;
                if (b40Var != null) {
                    Set setA2 = a8qVar.e.a(b40Var.getMapPhotos(), b40Var.getProfilePhotoId());
                    hashSet = new HashSet();
                    arrayList = new ArrayList();
                    while (r15.hasNext()) {
                        if (hashSet.add(((qt) obj2).a)) {
                            arrayList.add(obj2);
                        }
                    }
                    set = setA2;
                    if (arrayList.size() != set.size()) {
                        tfj.h(a8qVar.h, "PhotoGalleryViewModel", fbu.e(set.size(), arrayList.size(), "MapPhotos have duplicates - ", " map photos with duplicates, ", " without"), null, null, null, 28);
                    }
                    b6xVar = a8qVar.c;
                    b6xVar.getClass();
                    e6xVar = b6xVar.c;
                    do {
                        value = e6xVar.getValue();
                        us5 us5Var2 = a8qVar.j;
                        setQ0 = CollectionsKt.Q0(arrayList);
                        wbqVarU4 = a8qVar.U4();
                        us5Var2.getClass();
                    } while (!e6xVar.k(value, us5.o(setQ0, wbqVarU4)));
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    x66 x66Var = a8qVar.p;
                    this.i = true;
                    obj = x66Var.a.b(ggc.ReviewSheetIncludeVideos, this);
                    if (obj == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                tfj.i(a8qVar.h, "PhotoGalleryViewModel", d6e.p("loadIncludeVideosFlag: ReviewSheetIncludeVideos=", zBooleanValue), null, 12);
                b6x b6xVar2 = a8qVar.c;
                b6xVar2.getClass();
                e6x e6xVar2 = b6xVar2.c;
                do {
                    value2 = e6xVar2.getValue();
                    us5 us5Var3 = a8qVar.j;
                    wbqVarU5 = a8qVar.U4();
                    us5Var3.getClass();
                    wbqVarU5.getClass();
                } while (!e6xVar2.k(value2, wbq.c(wbqVarU5, null, false, 0L, null, zBooleanValue, 63)));
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    cl20 cl20Var7 = a8qVar.s;
                    q7q q7qVar2 = new q7q(new wwp((byte) 6));
                    this.i = true;
                    if (cl20Var7.c.send(q7qVar2, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    cl20 cl20Var8 = a8qVar.s;
                    q7q q7qVar3 = new q7q(new wwp((byte) 7));
                    this.i = true;
                    if (cl20Var8.c.send(q7qVar3, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
