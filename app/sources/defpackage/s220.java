package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s220 extends lwx implements Function2 {
    public p320 h;
    public Serializable i;
    public Serializable j;
    public int k;
    public long l;
    public byte m;
    public /* synthetic */ Object n;
    public final /* synthetic */ p320 o;
    public final /* synthetic */ String p;
    public final /* synthetic */ String q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s220(p320 p320Var, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.o = p320Var;
        this.p = str;
        this.q = str2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        s220 s220Var = new s220(this.o, this.p, this.q, continuation);
        s220Var.n = obj;
        return s220Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((s220) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0109  */
    /* JADX WARN: Code duplicated, block: B:36:0x010a A[Catch: all -> 0x002c, PHI: r2 r5 r6 r9 r10
  0x010a: PHI (r2v10 fy10) = (r2v9 fy10), (r2v16 fy10) binds: [B:34:0x0107, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r5v2 java.lang.Object) = (r5v1 java.lang.Object), (r5v7 java.lang.Object) binds: [B:34:0x0107, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r6v4 long) = (r6v3 long), (r6v6 long) binds: [B:34:0x0107, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r9v4 p320) = (r9v3 p320), (r9v15 p320) binds: [B:34:0x0107, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r10v9 int) = (r10v8 int), (r10v13 int) binds: [B:34:0x0107, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x002c, blocks: (B:9:0x0027, B:40:0x0133, B:16:0x0043, B:36:0x010a, B:19:0x005b, B:33:0x00ef, B:22:0x006d, B:29:0x009e, B:25:0x007b), top: B:48:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0132  */
    /* JADX WARN: Code duplicated, block: B:45:0x014a  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        String str;
        String str2;
        Object objN;
        p320 p320Var;
        int iIntValue;
        Object objO;
        p320 p320Var2;
        long j;
        fy10 fy10Var;
        Object objF;
        de5 de5VarJ;
        fy10 fy10Var2;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.m;
        p320 p320Var3 = this.o;
        try {
            if (b == 0) {
                hzg.W(obj);
                str = this.p;
                str2 = this.q;
                ect ectVar = gct.c;
                rew rewVar = new rew(new api(p320Var3.a, (byte) 5), (byte) 0);
                this.n = null;
                this.h = p320Var3;
                this.i = str;
                this.j = str2;
                this.m = (byte) 1;
                objN = p45.n(rewVar, this);
                if (objN != vo6Var) {
                    p320Var = p320Var3;
                }
                return vo6Var;
            }
            if (b == 1) {
                str2 = (String) this.j;
                str = (String) this.i;
                p320 p320Var4 = this.h;
                hzg.W(obj);
                p320Var = p320Var4;
                objN = obj;
            } else {
                if (b == 2) {
                    j = this.l;
                    int i = this.k;
                    p320Var2 = this.h;
                    hzg.W(obj);
                    iIntValue = i;
                    objO = obj;
                    fy10Var = (fy10) objO;
                    k8r k8rVar = p320Var2.j;
                    PrivacyPreferenceType.ListsDefault listsDefault = PrivacyPreferenceType.ListsDefault.INSTANCE;
                    this.n = null;
                    this.h = p320Var2;
                    this.i = null;
                    this.j = fy10Var;
                    this.k = iIntValue;
                    this.l = j;
                    this.m = (byte) 3;
                    objF = k8rVar.f(listsDefault, this);
                    if (objF == vo6Var) {
                        de5VarJ = p320Var2.j.j(new PrivacyPreferenceType.List(fy10Var.getLocalId()), ((s7r) objF).a);
                        this.n = null;
                        this.h = null;
                        this.i = fy10Var;
                        this.j = null;
                        this.k = iIntValue;
                        this.l = j;
                        this.m = (byte) 4;
                        if (p45.m(de5VarJ, this) != vo6Var) {
                            fy10Var2 = fy10Var;
                        }
                    }
                    return vo6Var;
                }
                if (b == 3) {
                    long j2 = this.l;
                    int i2 = this.k;
                    fy10 fy10Var3 = (fy10) this.j;
                    p320Var2 = this.h;
                    hzg.W(obj);
                    iIntValue = i2;
                    fy10Var = fy10Var3;
                    j = j2;
                    objF = obj;
                    de5VarJ = p320Var2.j.j(new PrivacyPreferenceType.List(fy10Var.getLocalId()), ((s7r) objF).a);
                    this.n = null;
                    this.h = null;
                    this.i = fy10Var;
                    this.j = null;
                    this.k = iIntValue;
                    this.l = j;
                    this.m = (byte) 4;
                    if (p45.m(de5VarJ, this) != vo6Var) {
                        fy10Var2 = fy10Var;
                    }
                    return vo6Var;
                }
                if (b != 4) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy10Var2 = (fy10) this.i;
                hzg.W(obj);
            }
            fy10Var2.getClass();
            fctVar = i220.c(fy10Var2);
            ect ectVar2 = gct.c;
            if (!(fctVar instanceof fct)) {
                p320Var3.k.c(p2y.ListCreated);
            }
            return new gct(fctVar);
            iIntValue = ((Number) objN).intValue() + 1;
            long jP = p320Var.i.a.k.p();
            fy10 fy10Var4 = new fy10();
            fy10Var4.setType(fy10.b.USER_CUSTOM);
            fy10Var4.setName(str);
            fy10Var4.setDescription(str2);
            fy10Var4.setMarkedForSync(true);
            fy10Var4.setOrder(new Integer(iIntValue));
            fy10Var4.setUserId(jP);
            fy10Var4.setOwnerId(jP);
            qhn qhnVarO0 = p320Var.a.o0(fy10Var4);
            this.n = null;
            this.h = p320Var;
            this.i = null;
            this.j = null;
            this.k = iIntValue;
            this.l = jP;
            this.m = (byte) 2;
            objO = p45.o(qhnVarO0, k6l.FIRST, this);
            if (objO != vo6Var) {
                p320Var2 = p320Var;
                j = jP;
                fy10Var = (fy10) objO;
                k8r k8rVar2 = p320Var2.j;
                PrivacyPreferenceType.ListsDefault listsDefault2 = PrivacyPreferenceType.ListsDefault.INSTANCE;
                this.n = null;
                this.h = p320Var2;
                this.i = null;
                this.j = fy10Var;
                this.k = iIntValue;
                this.l = j;
                this.m = (byte) 3;
                objF = k8rVar2.f(listsDefault2, this);
                if (objF == vo6Var) {
                    de5VarJ = p320Var2.j.j(new PrivacyPreferenceType.List(fy10Var.getLocalId()), ((s7r) objF).a);
                    this.n = null;
                    this.h = null;
                    this.i = fy10Var;
                    this.j = null;
                    this.k = iIntValue;
                    this.l = j;
                    this.m = (byte) 4;
                    if (p45.m(de5VarJ, this) != vo6Var) {
                        fy10Var2 = fy10Var;
                        fy10Var2.getClass();
                        fctVar = i220.c(fy10Var2);
                        ect ectVar3 = gct.c;
                        if (!(fctVar instanceof fct)) {
                            p320Var3.k.c(p2y.ListCreated);
                        }
                        return new gct(fctVar);
                    }
                }
            }
            return vo6Var;
        } catch (Throwable th) {
            ect ectVar4 = gct.c;
            fctVar = new fct(th);
        }
    }
}
