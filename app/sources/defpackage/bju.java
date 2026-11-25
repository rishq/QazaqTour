package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.cmty.saving.ui.SaveToListItem;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bju extends bl20 implements hxa, giu {
    public final /* synthetic */ dl20 c;
    public final hm2 d;
    public final io6 e;
    public final io6 f;
    public final to6 g;
    public final tfj h;
    public final hz0 i;
    public final ky10 j;
    public final w120 k;
    public final pyx l;
    public final e6x m;
    public final g1s n;
    public f120 o;
    public final e6x p;

    public bju(hm2 hm2Var, io6 io6Var, io6 io6Var2, to6 to6Var, tfj tfjVar, hz0 hz0Var, ky10 ky10Var, w120 w120Var, pyx pyxVar) {
        hm2Var.getClass();
        io6Var.getClass();
        io6Var2.getClass();
        to6Var.getClass();
        tfjVar.getClass();
        hz0Var.getClass();
        ky10Var.getClass();
        pyxVar.getClass();
        this.c = new dl20(null, 3);
        this.d = hm2Var;
        this.e = io6Var;
        this.f = io6Var2;
        this.g = to6Var;
        this.h = tfjVar;
        this.i = hz0Var;
        this.j = ky10Var;
        this.k = w120Var;
        this.l = pyxVar;
        e6x e6xVarO = al6.O(jnh.a);
        this.m = e6xVarO;
        this.n = oo3.s(e6xVarO);
        this.p = al6.O(new LinkedHashMap());
    }

    public static LinkedHashMap H6(Map map, x120 x120Var, boolean z) {
        LinkedHashMap linkedHashMapN = sjk.n(map);
        Integer num = (Integer) linkedHashMapN.get(x120Var);
        int iIntValue = num != null ? num.intValue() : 0;
        int iMax = Math.max(z ? iIntValue + 1 : iIntValue - 1, 0);
        if (iMax == 0) {
            linkedHashMapN.remove(x120Var);
            return linkedHashMapN;
        }
        linkedHashMapN.put(x120Var, Integer.valueOf(iMax));
        return linkedHashMapN;
    }

    public final i4w B6() {
        return this.c.e;
    }

    public final h020 C6(long j) {
        j020 j020Var;
        Object next;
        hiu hiuVar;
        Object value = this.m.getValue();
        knh knhVar = value instanceof knh ? (knh) value : null;
        tfg tfgVar = (knhVar == null || (hiuVar = (hiu) knhVar.a) == null) ? null : hiuVar.b;
        if (tfgVar != null) {
            Iterator it = tfgVar.b.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!j220.b(((j020) next).e(), j));
            j020Var = (j020) next;
        } else {
            j020Var = null;
        }
        if (j020Var instanceof h020) {
            return (h020) j020Var;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D6(yk6 yk6Var) {
        xiu xiuVar;
        e6x e6xVar;
        long j;
        if (yk6Var instanceof xiu) {
            xiuVar = (xiu) yk6Var;
            int i = xiuVar.l;
            if ((i & Level.ALL_INT) != 0) {
                xiuVar.l = i - Level.ALL_INT;
            } else {
                xiuVar = new xiu(this, yk6Var);
            }
        } else {
            xiuVar = new xiu(this, yk6Var);
        }
        Object obj = xiuVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xiuVar.l;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            long jP = this.d.k.p();
            e6x e6xVar2 = this.m;
            xiuVar.h = e6xVar2;
            xiuVar.i = jP;
            xiuVar.l = 1;
            Object objK0 = ln1.K0(this.e, new viu(this, continuation, (byte) 0), xiuVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
            obj = objK0;
            e6xVar = e6xVar2;
            j = jP;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = xiuVar.i;
            e6xVar = xiuVar.h;
            hzg.W(obj);
        }
        knh knhVar = new knh(new hiu(j, (tfg) obj, true));
        e6xVar.getClass();
        e6xVar.m(null, knhVar);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0068 -> B:23:0x006c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object E6(defpackage.jit r7, defpackage.yk6 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.ziu
            if (r0 == 0) goto L13
            r0 = r8
            ziu r0 = (defpackage.ziu) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            ziu r0 = new ziu
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.m
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.o
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L32
            knh r6 = r0.l
            java.lang.Object r7 = r0.k
            e6x r2 = r0.j
            knh r3 = r0.i
            kotlin.jvm.functions.Function2 r5 = r0.h
            defpackage.hzg.W(r8)
            goto L6c
        L32:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L38:
            defpackage.hzg.W(r8)
            e6x r6 = r6.m
            java.lang.Object r8 = r6.getValue()
            boolean r2 = r8 instanceof defpackage.knh
            if (r2 == 0) goto L48
            r3 = r8
            knh r3 = (defpackage.knh) r3
        L48:
            if (r3 == 0) goto L7d
            r2 = r6
        L4b:
            r6 = r3
            java.lang.Object r8 = r2.getValue()
            r3 = r8
            lnh r3 = (defpackage.lnh) r3
            java.lang.Object r3 = r6.a
            r0.h = r7
            r0.i = r6
            r0.j = r2
            r0.k = r8
            r0.l = r6
            r0.o = r4
            java.lang.Object r3 = r7.invoke(r3, r0)
            if (r3 != r1) goto L68
            return r1
        L68:
            r5 = r7
            r7 = r8
            r8 = r3
            r3 = r6
        L6c:
            r6.getClass()
            knh r6 = new knh
            r6.<init>(r8)
            boolean r6 = r2.k(r7, r6)
            if (r6 == 0) goto L7b
            goto L7d
        L7b:
            r7 = r5
            goto L4b
        L7d:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bju.E6(jit, yk6):java.lang.Object");
    }

    public final void F6(h020 h020Var) {
        diu biuVar;
        e6x e6xVar;
        Object value;
        LinkedHashMap linkedHashMapN;
        Continuation continuation = null;
        byte b = 12;
        tfj.c(this.h, "SaveToListViewModel", "Updating list: " + h020Var, null, 12);
        boolean z = h020Var.k;
        long j = h020Var.b;
        f120 f120Var = this.o;
        if (z) {
            if (f120Var == null) {
                Intrinsics.l("saveToListItem");
                throw null;
            }
            biuVar = new ciu(f120Var.a, j);
        } else {
            if (f120Var == null) {
                Intrinsics.l("saveToListItem");
                throw null;
            }
            biuVar = new biu(f120Var.a, j);
        }
        do {
            e6xVar = this.p;
            value = e6xVar.getValue();
            linkedHashMapN = sjk.n((LinkedHashMap) value);
            if (linkedHashMapN.containsKey(new j220(j))) {
                linkedHashMapN.remove(new j220(j));
            } else {
                linkedHashMapN.put(new j220(j), biuVar);
            }
        } while (!e6xVar.k(value, linkedHashMapN));
        ln1.f0(a930.G(this), null, null, new moq(this, h020Var, continuation, b), 3);
    }

    public final void G6(SaveToListItem saveToListItem) {
        String strB = b120.b(saveToListItem.b);
        String strB2 = j120.b(saveToListItem.d);
        x120 x120Var = saveToListItem.c;
        StringBuilder sbW = rr4.w("List item remote ID: ", strB, ", list item local ID: ", strB2, ", list item type: ");
        sbW.append(x120Var);
        tfj.c(this.h, "SaveToListViewModel", sbW.toString(), null, 12);
        this.p.m(null, new LinkedHashMap());
        ln1.f0(a930.G(this), null, null, new moq(this, saveToListItem, null, HttpConstants.CR), 3);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    /* JADX WARN: Code duplicated, block: B:25:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x008a A[PHI: r2 r13
  0x008a: PHI (r2v5 java.util.Iterator) = (r2v2 java.util.Iterator), (r2v6 java.util.Iterator) binds: [B:20:0x0067, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE]
  0x008a: PHI (r13v10 'this' bju) = (r13v1 'this' bju), (r13v0 'this' bju A[IMMUTABLE_TYPE, THIS]) binds: [B:20:0x0067, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0067 -> B:27:0x008a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object I6(defpackage.yk6 r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof defpackage.aju
            if (r0 == 0) goto L13
            r0 = r14
            aju r0 = (defpackage.aju) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            aju r0 = new aju
            r0.<init>(r13, r14)
        L18:
            java.lang.Object r14 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            e6x r3 = r13.p
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3a
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2d
            defpackage.hzg.W(r14)
            goto Lad
        L2d:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            r13 = 0
            return r13
        L34:
            java.util.Iterator r2 = r0.h
            defpackage.hzg.W(r14)
            goto L8a
        L3a:
            defpackage.hzg.W(r14)
            java.lang.Object r14 = r3.getValue()
            java.util.Map r14 = (java.util.Map) r14
            java.util.Set r14 = r14.entrySet()
            java.util.Iterator r14 = r14.iterator()
            r2 = r14
        L4c:
            boolean r14 = r2.hasNext()
            io6 r6 = r13.e
            r11 = 0
            if (r14 == 0) goto L8d
            java.lang.Object r14 = r2.next()
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            java.lang.Object r7 = r14.getKey()
            j220 r7 = (defpackage.j220) r7
            long r7 = r7.a
            h020 r10 = r13.C6(r7)
            if (r10 == 0) goto L8a
            java.lang.Object r14 = r14.getValue()
            r8 = r14
            diu r8 = (defpackage.diu) r8
            r0.h = r2
            r0.k = r5
            tqg r7 = new tqg
            r12 = 28
            r9 = r13
            r7.<init>(r8, r9, r10, r11, r12)
            java.lang.Object r13 = defpackage.ln1.K0(r6, r7, r0)
            vo6 r14 = defpackage.vo6.COROUTINE_SUSPENDED
            if (r13 != r14) goto L85
            goto L87
        L85:
            kotlin.Unit r13 = kotlin.Unit.a
        L87:
            if (r13 != r1) goto L8b
            goto Lac
        L8a:
            r9 = r13
        L8b:
            r13 = r9
            goto L4c
        L8d:
            r9 = r13
            java.lang.Object r13 = r3.getValue()
            java.util.Map r13 = (java.util.Map) r13
            r0.h = r11
            r0.k = r4
            g5t r14 = new g5t
            r2 = 15
            r14.<init>(r13, r9, r11, r2)
            java.lang.Object r13 = defpackage.ln1.K0(r6, r14, r0)
            vo6 r14 = defpackage.vo6.COROUTINE_SUSPENDED
            if (r13 != r14) goto La8
            goto Laa
        La8:
            kotlin.Unit r13 = kotlin.Unit.a
        Laa:
            if (r13 != r1) goto Lad
        Lac:
            return r1
        Lad:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bju.I6(yk6):java.lang.Object");
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.c.K2(function0);
    }

    @Override // defpackage.giu
    public final void K5() {
        this.i.b(new pu6(ck0.SavedItemFlow));
        dl20 dl20Var = this.c;
        qxa qxaVar = dl20Var.c;
        qiu qiuVar = qiu.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(qiuVar);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) qiuVar, (Continuation) null, (byte) 29), 3);
    }

    @Override // defpackage.giu
    public final void p(long j, long j2, boolean z) {
        ln1.f0(a930.G(this), null, null, new wiu(this, j2, z, j, null), 3);
    }

    @Override // defpackage.giu
    public final void z() {
        ln1.f0(a930.G(this), null, null, new viu(this, null, (byte) 2), 3);
    }
}
