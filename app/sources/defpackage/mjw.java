package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mjw extends act implements Function2 {
    public ssq h;
    public ar9 i;
    public bls j;
    public zks k;
    public int l;
    public byte m;
    public /* synthetic */ Object n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ float p;
    public final /* synthetic */ zt9 q;
    public final /* synthetic */ w5x r;
    public final /* synthetic */ to6 s;
    public final /* synthetic */ uhl t;
    public final /* synthetic */ w5x u;
    public final /* synthetic */ uhl v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mjw(boolean z, float f, zt9 zt9Var, w5x w5xVar, to6 to6Var, uhl uhlVar, w5x w5xVar2, uhl uhlVar2, Continuation continuation) {
        super(2, continuation);
        this.o = z;
        this.p = f;
        this.q = zt9Var;
        this.r = w5xVar;
        this.s = to6Var;
        this.t = uhlVar;
        this.u = w5xVar2;
        this.v = uhlVar2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        mjw mjwVar = new mjw(this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, continuation);
        mjwVar.n = obj;
        return mjwVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((mjw) create((swx) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:36:0x0107  */
    /* JADX WARN: Code duplicated, block: B:38:0x0117  */
    /* JADX WARN: Code duplicated, block: B:39:0x011f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0180  */
    /* JADX WARN: Code duplicated, block: B:57:0x019c  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ee A[Catch: CancellationException -> 0x01fb, TryCatch #0 {CancellationException -> 0x01fb, blocks: (B:65:0x01e6, B:67:0x01ee, B:68:0x01f4), top: B:76:0x01e6 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01f4 A[Catch: CancellationException -> 0x01fb, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x01fb, blocks: (B:65:0x01e6, B:67:0x01ee, B:68:0x01f4), top: B:76:0x01e6 }] */
    /* JADX WARN: Type inference failed for: r16v0, types: [kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext, yo6] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        char c;
        Object objB;
        ssq ssqVar;
        float fIntBitsToFloat;
        Object objI;
        ar9 ar9Var;
        zks zksVar;
        bls blsVar;
        int i;
        Pair pair;
        ar9 ar9Var2;
        boolean z;
        Object value;
        ar9 ar9Var3;
        Continuation continuation;
        zt9 zt9Var;
        zks zksVar2;
        Object objK;
        zj20 zj20VarF;
        int i2;
        float fG;
        Object zq9Var;
        zt9 zt9Var2 = this.q;
        w5x w5xVar = (w5x) zt9Var2.f;
        w5x w5xVar2 = (w5x) zt9Var2.e;
        swx swxVar = (swx) this.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.m;
        to6 to6Var = this.s;
        w5x w5xVar3 = this.r;
        boolean z2 = this.o;
        boolean z3 = true;
        if (b == 0) {
            c = ' ';
            hzg.W(obj);
            this.n = swxVar;
            this.m = (byte) 1;
            objB = sdy.b(swxVar, this, 2);
            if (objB != vo6Var) {
            }
            return vo6Var;
        }
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zksVar2 = this.k;
                ar9 ar9Var4 = this.i;
                try {
                    hzg.W(obj);
                    ar9Var3 = ar9Var4;
                    continuation = null;
                    zt9Var = zt9Var2;
                    objK = obj;
                    try {
                        if (((Boolean) objK).booleanValue()) {
                            zq9Var = new br9(ar9Var3);
                        } else {
                            zq9Var = new zq9(ar9Var3);
                        }
                    } catch (CancellationException unused) {
                        zq9Var = new zq9(ar9Var3);
                    }
                } catch (CancellationException unused2) {
                    ar9Var3 = ar9Var4;
                    continuation = null;
                    zt9Var = zt9Var2;
                    zq9Var = new zq9(ar9Var3);
                    ((Function1) this.t.getValue()).invoke(Boolean.valueOf(zksVar2.b));
                    ?? r16 = continuation;
                    ln1.f0(to6Var, r16, r16, new k3v(zt9Var, zksVar2, zq9Var, r16, (byte) 14), 3);
                    return Unit.a;
                }
                ((Function1) this.t.getValue()).invoke(Boolean.valueOf(zksVar2.b));
                ?? r17 = continuation;
                ln1.f0(to6Var, r17, r17, new k3v(zt9Var, zksVar2, zq9Var, r17, (byte) 14), 3);
                return Unit.a;
            }
            int i3 = this.l;
            zks zksVar3 = this.k;
            c = ' ';
            bls blsVar2 = this.j;
            ar9 ar9Var5 = this.i;
            ssqVar = this.h;
            hzg.W(obj);
            ar9Var = ar9Var5;
            objI = obj;
            zksVar = zksVar3;
            blsVar = blsVar2;
            i = i3;
            pair = (Pair) objI;
            if (pair != null) {
                zj20VarF = swxVar.f();
                i2 = ssqVar.i;
                float f = qlk.a;
                zj20VarF.getClass();
                ar9Var2 = ar9Var;
                if (i2 == 2) {
                    fG = zj20VarF.g() * qlk.a;
                } else {
                    fG = zj20VarF.g();
                }
                if (Math.abs(((Number) this.u.getValue()).floatValue() - blsVar.b) < fG && Math.abs(((Number) w5xVar3.getValue()).floatValue() - blsVar.b) < fG) {
                    float fFloatValue = ((Number) pair.c).floatValue();
                    zksVar.b = z2 ? fFloatValue < 0.0f : fFloatValue >= 0.0f;
                    blsVar.b = Float.intBitsToFloat((int) (a930.N((ssq) pair.b, false) >> c)) + blsVar.b;
                }
            } else {
                ar9Var2 = ar9Var;
            }
            z = zksVar.b;
            float f2 = blsVar.b;
            ar9Var2.getClass();
            to6Var.getClass();
            Function2 function2 = (Function2) ((uhl) zt9Var2.g).getValue();
            Boolean boolValueOf = Boolean.valueOf(z);
            if (z) {
                value = w5xVar2.getValue();
            } else {
                value = w5xVar.getValue();
            }
            function2.invoke(boolValueOf, Float.valueOf(f2 - ((Number) value).floatValue()));
            ar9Var3 = ar9Var2;
            continuation = null;
            q93 q93Var = new q93((Object) zt9Var2, z, (Object) ar9Var3, continuation, (byte) 18);
            zt9Var = zt9Var2;
            ln1.f0(to6Var, null, null, q93Var, 3);
            try {
                long j = ssqVar.a;
                e43 e43Var = new e43((Object) this.v, (Object) zksVar, z2, (byte) 8);
                this.n = null;
                this.h = null;
                this.i = ar9Var3;
                this.j = null;
                this.k = zksVar;
                this.l = i;
                this.m = (byte) 3;
                objK = tq9.k(swxVar, j, e43Var, this);
                if (objK != vo6Var) {
                    zksVar2 = zksVar;
                    if (((Boolean) objK).booleanValue()) {
                        zq9Var = new br9(ar9Var3);
                    } else {
                        zq9Var = new zq9(ar9Var3);
                    }
                    ((Function1) this.t.getValue()).invoke(Boolean.valueOf(zksVar2.b));
                    ?? r18 = continuation;
                    ln1.f0(to6Var, r18, r18, new k3v(zt9Var, zksVar2, zq9Var, r18, (byte) 14), 3);
                    return Unit.a;
                }
                return vo6Var;
            } catch (CancellationException unused3) {
                zksVar2 = zksVar;
                zq9Var = new zq9(ar9Var3);
                ((Function1) this.t.getValue()).invoke(Boolean.valueOf(zksVar2.b));
                ?? r19 = continuation;
                ln1.f0(to6Var, r19, r19, new k3v(zt9Var, zksVar2, zq9Var, r19, (byte) 14), 3);
                return Unit.a;
            }
        }
        c = ' ';
        hzg.W(obj);
        objB = obj;
        ssqVar = (ssq) objB;
        ar9 ar9Var6 = new ar9();
        bls blsVar3 = new bls();
        if (z2) {
            fIntBitsToFloat = this.p - Float.intBitsToFloat((int) (ssqVar.c >> c));
        } else {
            fIntBitsToFloat = Float.intBitsToFloat((int) (ssqVar.c >> c));
        }
        blsVar3.b = fIntBitsToFloat;
        int iCompare = Float.compare(Math.abs(((Number) w5xVar2.getValue()).floatValue() - fIntBitsToFloat), Math.abs(((Number) w5xVar.getValue()).floatValue() - fIntBitsToFloat));
        zks zksVar4 = new zks();
        if (iCompare != 0) {
            if (iCompare >= 0) {
                z3 = false;
            }
        } else if (((Number) w5xVar3.getValue()).floatValue() > blsVar3.b) {
            z3 = true;
        } else {
            z3 = false;
        }
        zksVar4.b = z3;
        long j2 = ssqVar.a;
        int i4 = ssqVar.i;
        this.n = swxVar;
        this.h = ssqVar;
        this.i = ar9Var6;
        this.j = blsVar3;
        this.k = zksVar4;
        this.l = iCompare;
        this.m = (byte) 2;
        objI = rjw.i(swxVar, j2, i4, this);
        if (objI != vo6Var) {
            ar9Var = ar9Var6;
            zksVar = zksVar4;
            blsVar = blsVar3;
            i = iCompare;
            pair = (Pair) objI;
            if (pair != null) {
                zj20VarF = swxVar.f();
                i2 = ssqVar.i;
                float f3 = qlk.a;
                zj20VarF.getClass();
                ar9Var2 = ar9Var;
                if (i2 == 2) {
                    fG = zj20VarF.g() * qlk.a;
                } else {
                    fG = zj20VarF.g();
                }
                if (Math.abs(((Number) this.u.getValue()).floatValue() - blsVar.b) < fG) {
                    float fFloatValue2 = ((Number) pair.c).floatValue();
                    zksVar.b = z2 ? fFloatValue2 < 0.0f : fFloatValue2 >= 0.0f;
                    blsVar.b = Float.intBitsToFloat((int) (a930.N((ssq) pair.b, false) >> c)) + blsVar.b;
                }
            } else {
                ar9Var2 = ar9Var;
            }
            z = zksVar.b;
            float f4 = blsVar.b;
            ar9Var2.getClass();
            to6Var.getClass();
            Function2 function3 = (Function2) ((uhl) zt9Var2.g).getValue();
            Boolean boolValueOf2 = Boolean.valueOf(z);
            if (z) {
                value = w5xVar2.getValue();
            } else {
                value = w5xVar.getValue();
            }
            function3.invoke(boolValueOf2, Float.valueOf(f4 - ((Number) value).floatValue()));
            ar9Var3 = ar9Var2;
            continuation = null;
            q93 q93Var2 = new q93((Object) zt9Var2, z, (Object) ar9Var3, continuation, (byte) 18);
            zt9Var = zt9Var2;
            ln1.f0(to6Var, null, null, q93Var2, 3);
            long j3 = ssqVar.a;
            e43 e43Var2 = new e43((Object) this.v, (Object) zksVar, z2, (byte) 8);
            this.n = null;
            this.h = null;
            this.i = ar9Var3;
            this.j = null;
            this.k = zksVar;
            this.l = i;
            this.m = (byte) 3;
            objK = tq9.k(swxVar, j3, e43Var2, this);
            if (objK != vo6Var) {
                zksVar2 = zksVar;
                if (((Boolean) objK).booleanValue()) {
                    zq9Var = new br9(ar9Var3);
                } else {
                    zq9Var = new zq9(ar9Var3);
                }
                ((Function1) this.t.getValue()).invoke(Boolean.valueOf(zksVar2.b));
                ?? r110 = continuation;
                ln1.f0(to6Var, r110, r110, new k3v(zt9Var, zksVar2, zq9Var, r110, (byte) 14), 3);
                return Unit.a;
            }
        }
        return vo6Var;
    }
}
