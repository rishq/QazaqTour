package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q5l {
    public static final d0r b = new d0r("mocked_entitlements_key");
    public final k98 a;

    public q5l(k98 k98Var) {
        k98Var.getClass();
        this.a = k98Var;
    }

    public static List a(ghl ghlVar) {
        List listSplit$default;
        String str = (String) ghlVar.c(b);
        if (str == null || (listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null)) == null) {
            return y9a.b;
        }
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (!StringsKt.T((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str2 : arrayList) {
            bge.Companion.getClass();
            bge bgeVarA = see.a(str2);
            if (bgeVarA != null) {
                arrayList2.add(bgeVarA);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable b(yk6 yk6Var) {
        k5l k5lVar;
        if (yk6Var instanceof k5l) {
            k5lVar = (k5l) yk6Var;
            int i = k5lVar.k;
            if ((i & Level.ALL_INT) != 0) {
                k5lVar.k = i - Level.ALL_INT;
            } else {
                k5lVar = new k5l(this, yk6Var);
            }
        } else {
            k5lVar = new k5l(this, yk6Var);
        }
        Object objM = k5lVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = k5lVar.k;
        if (i2 == 0) {
            hzg.W(objM);
            ycd data = this.a.getData();
            k5lVar.h = this;
            k5lVar.k = 1;
            objM = cn3.M(data, k5lVar);
            if (objM == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = k5lVar.h;
            hzg.W(objM);
        }
        this.getClass();
        return (Serializable) a((ghl) objM);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ArrayList arrayList, yk6 yk6Var) {
        n5l n5lVar;
        if (yk6Var instanceof n5l) {
            n5lVar = (n5l) yk6Var;
            int i = n5lVar.j;
            if ((i & Level.ALL_INT) != 0) {
                n5lVar.j = i - Level.ALL_INT;
            } else {
                n5lVar = new n5l(this, yk6Var);
            }
        } else {
            n5lVar = new n5l(this, yk6Var);
        }
        Object obj = n5lVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = n5lVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            o5l o5lVar = new o5l(arrayList, continuation, (byte) 0);
            n5lVar.j = 1;
            if (jq6.x(this.a, o5lVar, n5lVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        if (c(r9, r0) == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.bge r7, boolean r8, defpackage.yk6 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.p5l
            if (r0 == 0) goto L13
            r0 = r9
            p5l r0 = (defpackage.p5l) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            p5l r0 = new p5l
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L39
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r9)
            goto L73
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            boolean r8 = r0.i
            bge r7 = r0.h
            defpackage.hzg.W(r9)
            goto L49
        L39:
            defpackage.hzg.W(r9)
            r0.h = r7
            r0.i = r8
            r0.l = r5
            java.io.Serializable r9 = r6.b(r0)
            if (r9 != r1) goto L49
            goto L72
        L49:
            java.util.Collection r9 = (java.util.Collection) r9
            java.util.ArrayList r9 = kotlin.collections.CollectionsKt.O0(r9)
            if (r8 == 0) goto L5b
            boolean r2 = r9.contains(r7)
            if (r2 != 0) goto L5b
            r9.add(r7)
            goto L66
        L5b:
            if (r8 != 0) goto L66
            boolean r2 = r9.contains(r7)
            if (r2 == 0) goto L66
            r9.remove(r7)
        L66:
            r0.h = r3
            r0.i = r8
            r0.l = r4
            java.lang.Object r6 = r6.c(r9, r0)
            if (r6 != r1) goto L73
        L72:
            return r1
        L73:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q5l.d(bge, boolean, yk6):java.lang.Object");
    }
}
