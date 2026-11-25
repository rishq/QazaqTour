package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import ch.qos.logback.classic.Level;
import com.android.billingclient.api.Purchase;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mgq {
    public final to6 a;
    public final io6 b;
    public final s9 c;
    public final ki d;
    public final ofy e;
    public final v2y f;
    public final lng g;
    public final LinkedHashSet h;
    public final oil i;

    public mgq(to6 to6Var, io6 io6Var, s9 s9Var, ki kiVar, Context context, ofy ofyVar) {
        to6Var.getClass();
        io6Var.getClass();
        s9Var.getClass();
        kiVar.getClass();
        ofyVar.getClass();
        this.a = to6Var;
        this.b = io6Var;
        this.c = s9Var;
        this.d = kiVar;
        this.e = ofyVar;
        this.f = myh.b(new o0o(context, this, (byte) 20));
        this.g = new lng(ofyVar, new ecf((Object) this, (byte) 17));
        this.h = new LinkedHashSet();
        this.i = uq50.f();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(List list, yk6 yk6Var) {
        bgq bgqVar;
        Iterator it;
        List list2;
        if (yk6Var instanceof bgq) {
            bgqVar = (bgq) yk6Var;
            int i = bgqVar.l;
            if ((i & Level.ALL_INT) != 0) {
                bgqVar.l = i - Level.ALL_INT;
            } else {
                bgqVar = new bgq(this, yk6Var);
            }
        } else {
            bgqVar = new bgq(this, yk6Var);
        }
        Object obj = bgqVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bgqVar.l;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!((Purchase) obj2).c.optBoolean("acknowledged", true)) {
                    arrayList.add(obj2);
                }
            }
            it = arrayList.iterator();
            list2 = arrayList;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = bgqVar.i;
            list2 = bgqVar.h;
            hzg.W(obj);
        }
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            tfj.b(this.e.a(), "PlayBillingClientManager", "acknowledging purchases: " + list2, null, 12);
            ua3 ua3VarG = g();
            zfq zfqVar = new zfq(this, b);
            bgqVar.h = list2;
            bgqVar.i = it;
            bgqVar.l = 1;
            if (doj.w(ua3VarG, purchase, zfqVar, bgqVar) == vo6Var) {
                return vo6Var;
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x009f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0081, code lost:
    
        if (j(r10, r0) == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.yk6 r10) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r10 instanceof defpackage.cgq
            if (r0 == 0) goto L13
            r0 = r10
            cgq r0 = (defpackage.cgq) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            cgq r0 = new cgq
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L40
            if (r2 == r6) goto L38
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2e
            defpackage.hzg.W(r10)
            goto L84
        L2e:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r3
        L34:
            defpackage.hzg.W(r10)
            goto L6d
        L38:
            defpackage.hzg.W(r10)
            gct r10 = (defpackage.gct) r10
            java.lang.Object r10 = r10.b
            goto L5b
        L40:
            defpackage.hzg.W(r10)
            ofy r10 = r9.e
            tfj r10 = r10.a()
            java.lang.String r2 = "restorePurchases"
            r7 = 12
            java.lang.String r8 = "PlayBillingClientManager"
            defpackage.tfj.b(r10, r8, r2, r3, r7)
            r0.j = r6
            java.lang.Object r10 = r9.d(r0)
            if (r10 != r1) goto L5b
            goto L83
        L5b:
            ect r2 = defpackage.gct.c
            boolean r10 = r10 instanceof defpackage.fct
            if (r10 == 0) goto L64
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L64:
            r0.j = r5
            java.io.Serializable r10 = r9.k(r0)
            if (r10 != r1) goto L6d
            goto L83
        L6d:
            java.util.List r10 = (java.util.List) r10
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L87
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L7b
            goto L87
        L7b:
            r0.j = r4
            java.lang.Object r9 = r9.j(r10, r0)
            if (r9 != r1) goto L84
        L83:
            return r1
        L84:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L87:
            java.util.LinkedHashSet r9 = r9.h
            java.util.Iterator r9 = r9.iterator()
        L8d:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto Lc3
            java.lang.Object r10 = r9.next()
            xrr r10 = (defpackage.xrr) r10
            zrr r10 = r10.a
            vrr r0 = r10.h
            if (r0 == 0) goto La4
            qqr r1 = defpackage.qqr.b
            r0.r(r1)
        La4:
            g3i r0 = r10.e
            ofy r0 = r0.a
            tfj r1 = r0.a()
            qfj r2 = defpackage.qfj.ERROR
            pfj r0 = defpackage.pfj.a
            java.util.Set r7 = defpackage.luv.b(r0)
            r6 = 0
            r8 = 24
            java.lang.String r3 = "PurchasesManagerImpl"
            java.lang.String r4 = "purchase_error_no_purchases_to_restore"
            r5 = 0
            defpackage.tfj.j(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.b()
            goto L8d
        Lc3:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mgq.b(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x0104  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00fe, code lost:
    
        if (l(r2, r2, r13, r5, r6) == r0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0114, code lost:
    
        if (m(r11, r4, r6) == r0) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.y2r r12, defpackage.djx r13, defpackage.yk6 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mgq.c(y2r, djx, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0085 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x0029, B:31:0x007f, B:33:0x0085), top: B:40:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(yk6 yk6Var) throws Throwable {
        egq egqVar;
        mil milVar;
        Throwable th;
        mil milVar2;
        Object obj;
        if (yk6Var instanceof egq) {
            egqVar = (egq) yk6Var;
            int i = egqVar.k;
            if ((i & Level.ALL_INT) != 0) {
                egqVar.k = i - Level.ALL_INT;
            } else {
                egqVar = new egq(this, yk6Var);
            }
        } else {
            egqVar = new egq(this, yk6Var);
        }
        Object obj2 = egqVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = egqVar.k;
        try {
            if (i2 == 0) {
                hzg.W(obj2);
                if (g().r()) {
                    ect ectVar = gct.c;
                    return Unit.a;
                }
                milVar = this.i;
                egqVar.h = milVar;
                egqVar.k = 1;
                if (milVar.a(egqVar) != vo6Var) {
                }
                return vo6Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                milVar2 = egqVar.h;
                try {
                    hzg.W(obj2);
                    obj = ((gct) obj2).b;
                    ect ectVar2 = gct.c;
                    if (obj instanceof fct) {
                        tfj.k(this.e.a(), "PlayBillingClientManager", "Error connecting to BillingClient", gct.b(obj), null, null, 24);
                    }
                    milVar2.c(null);
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    milVar2.c(null);
                    throw th;
                }
            }
            mil milVar3 = egqVar.h;
            hzg.W(obj2);
            milVar = milVar3;
            ua3 ua3VarG = g();
            zfq zfqVar = new zfq(this, (byte) 4);
            qyn qynVar = new qyn(this, (byte) 22);
            egqVar.h = milVar;
            egqVar.k = 2;
            Object objX = doj.x(ua3VarG, zfqVar, qynVar, egqVar);
            if (objX != vo6Var) {
                milVar2 = milVar;
                obj = objX;
                ect ectVar3 = gct.c;
                if (obj instanceof fct) {
                    tfj.k(this.e.a(), "PlayBillingClientManager", "Error connecting to BillingClient", gct.b(obj), null, null, 24);
                }
                milVar2.c(null);
                return obj;
            }
            return vo6Var;
        } catch (Throwable th3) {
            th = th3;
            milVar2 = milVar;
            milVar2.c(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:47:0x012b  */
    /* JADX WARN: Code duplicated, block: B:49:0x012f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0131  */
    /* JADX WARN: Code duplicated, block: B:56:0x0143  */
    /* JADX WARN: Code duplicated, block: B:62:0x015e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0189  */
    /* JADX WARN: Code duplicated, block: B:65:0x018d  */
    /* JADX WARN: Code duplicated, block: B:66:0x018f  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00e2 -> B:42:0x00e4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(java.util.List r24, defpackage.yk6 r25) {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mgq.e(java.util.List, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(yk6 yk6Var) {
        ggq ggqVar;
        List arrayList;
        Object objD;
        List list;
        List<Purchase> list2;
        ArrayList<String> arrayList2;
        nnx nnxVarD;
        String str;
        if (yk6Var instanceof ggq) {
            ggqVar = (ggq) yk6Var;
            int i = ggqVar.k;
            if ((i & Level.ALL_INT) != 0) {
                ggqVar.k = i - Level.ALL_INT;
            } else {
                ggqVar = new ggq(this, yk6Var);
            }
        } else {
            ggqVar = new ggq(this, yk6Var);
        }
        Object obj = ggqVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = ggqVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            tfj.b(this.e.a(), "PlayBillingClientManager", "getPurchases", null, 12);
            arrayList = new ArrayList();
            ggqVar.h = arrayList;
            ggqVar.k = 1;
            objD = d(ggqVar);
            if (objD != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            List list3 = ggqVar.h;
            hzg.W(obj);
            objD = ((gct) obj).b;
            arrayList = list3;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = ggqVar.h;
            hzg.W(obj);
        }
        list2 = (List) obj;
        if (list2 != null) {
            for (Purchase purchase : list2) {
                ArrayList arrayListB = purchase.b();
                arrayList2 = new ArrayList();
                for (Object obj3 : arrayListB) {
                    str = (String) obj3;
                    str.getClass();
                    if (!StringsKt.T(str)) {
                        arrayList2.add(obj3);
                    }
                }
                for (String str2 : arrayList2) {
                    str2.getClass();
                    y20.Companion.getClass();
                    nnxVarD = b20.d(str2);
                    if (nnxVarD != null) {
                        list.add(new yd(nnxVarD, str2, purchase.c.optBoolean("autoRenewing")));
                    }
                }
            }
        }
        return list;
        ect ectVar = gct.c;
        if (objD instanceof fct) {
            return arrayList;
        }
        ggqVar.h = arrayList;
        ggqVar.k = 2;
        Object objK = k(ggqVar);
        if (objK != obj2) {
            List list4 = arrayList;
            obj = objK;
            list = list4;
            list2 = (List) obj;
            if (list2 != null) {
                while (r10.hasNext()) {
                    ArrayList arrayListB2 = purchase.b();
                    arrayList2 = new ArrayList();
                    while (r1.hasNext()) {
                        str = (String) obj3;
                        str.getClass();
                        if (!StringsKt.T(str)) {
                            arrayList2.add(obj3);
                        }
                    }
                    while (r1.hasNext()) {
                        str2.getClass();
                        y20.Companion.getClass();
                        nnxVarD = b20.d(str2);
                        if (nnxVarD != null) {
                            list.add(new yd(nnxVarD, str2, purchase.c.optBoolean("autoRenewing")));
                        }
                    }
                }
            }
            return list;
        }
        return obj2;
    }

    public final ua3 g() {
        Object value = this.f.getValue();
        value.getClass();
        return (ua3) value;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, yk6 yk6Var) throws Throwable {
        hgq hgqVar;
        if (yk6Var instanceof hgq) {
            hgqVar = (hgq) yk6Var;
            int i = hgqVar.j;
            if ((i & Level.ALL_INT) != 0) {
                hgqVar.j = i - Level.ALL_INT;
            } else {
                hgqVar = new hgq(this, yk6Var);
            }
        } else {
            hgqVar = new hgq(this, yk6Var);
        }
        Object objE = hgqVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hgqVar.j;
        if (i2 == 0) {
            hzg.W(objE);
            hgqVar.j = 1;
            objE = doj.E(g(), str, new zfq(this, (byte) 2), new zfq(this, (byte) 3), hgqVar);
            if (objE == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objE);
        }
        gcr gcrVar = (gcr) objE;
        if (gcrVar != null) {
            try {
                return new za3(gcrVar);
            } catch (Exception e) {
                tfj.k(this.e.a(), "PlayBillingClientManager", "ProductDetails missing critical data", e, null, luv.b(pfj.a), 8);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(yk6 yk6Var) throws Throwable {
        igq igqVar;
        Object objD;
        if (yk6Var instanceof igq) {
            igqVar = (igq) yk6Var;
            int i = igqVar.j;
            if ((i & Level.ALL_INT) != 0) {
                igqVar.j = i - Level.ALL_INT;
            } else {
                igqVar = new igq(this, yk6Var);
            }
        } else {
            igqVar = new igq(this, yk6Var);
        }
        Object obj = igqVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = igqVar.j;
        ofy ofyVar = this.e;
        if (i2 == 0) {
            hzg.W(obj);
            tfj.b(ofyVar.a(), "PlayBillingClientManager", "getBillingCountryCode", null, 12);
            igqVar.j = 1;
            objD = d(igqVar);
            if (objD != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        objD = ((gct) obj).b;
        ect ectVar = gct.c;
        if (objD instanceof fct) {
            return null;
        }
        igqVar.j = 2;
        d74 d74Var = new d74(1, ozg.b(igqVar));
        d74Var.q();
        try {
            ua3 ua3VarG = g();
            zxm zxmVar = new zxm(this, d74Var, (byte) 6);
            if (ua3.g(new os30(ua3VarG, zxmVar, (byte) 0), 30000L, new a6e(ua3VarG, zxmVar, (byte) 17), ua3VarG.s(), ua3VarG.f()) == null) {
                db3 db3VarV = ua3VarG.v();
                ua3VarG.z(do60.MISSING_RESULT_FROM_EXECUTE_ASYNC, 13, db3VarV);
                zxmVar.Q(db3VarV, null);
            }
        } catch (Exception e) {
            tfj.k(ofyVar.a(), "PlayBillingClientManager", "Error getting billing config", e, null, null, 24);
            if (d74Var.p() instanceof q6n) {
                ect ectVar2 = gct.c;
                d74Var.resumeWith(null);
            }
        }
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO == obj2 ? obj2 : objO;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object j(List list, yk6 yk6Var) {
        jgq jgqVar;
        yqr yqrVar;
        int iOptInt;
        List<Purchase> list2 = list;
        if (yk6Var instanceof jgq) {
            jgqVar = (jgq) yk6Var;
            int i = jgqVar.k;
            if ((i & Level.ALL_INT) != 0) {
                jgqVar.k = i - Level.ALL_INT;
            } else {
                jgqVar = new jgq(this, yk6Var);
            }
        } else {
            jgqVar = new jgq(this, yk6Var);
        }
        Object obj = jgqVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = jgqVar.k;
        String str = null;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            jgqVar.h = list2;
            jgqVar.k = 1;
            if (a(list2, jgqVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list2 = jgqVar.h;
            hzg.W(obj);
        }
        for (Purchase purchase : list2) {
            purchase.getClass();
            JSONObject jSONObject = purchase.c;
            String strOptString = jSONObject.optString("orderId");
            String str2 = TextUtils.isEmpty(strOptString) ? str : strOptString;
            if (str2 != null) {
                String strOptString2 = jSONObject.optString("packageName");
                strOptString2.getClass();
                Object obj3 = purchase.b().get(0);
                obj3.getClass();
                String str3 = (String) obj3;
                long jOptLong = jSONObject.optLong("purchaseTime");
                String strA = purchase.a();
                strA.getClass();
                String str4 = purchase.b;
                str4.getClass();
                try {
                    iOptInt = new JSONObject(purchase.a).optInt("purchaseState", 0);
                } catch (JSONException unused) {
                    iOptInt = jSONObject.optInt("purchaseState", 1) != 4 ? 1 : 2;
                }
                yqrVar = new yqr(str2, strOptString2, str3, jOptLong, strA, str4, iOptInt);
            } else {
                yqrVar = null;
            }
            if (yqrVar != null) {
                for (xrr xrrVar : this.h) {
                    xrrVar.getClass();
                    zrr zrrVar = xrrVar.a;
                    g3i g3iVar = zrrVar.e;
                    int i3 = yqrVar.g;
                    ofy ofyVar = g3iVar.a;
                    Continuation continuation = null;
                    tfj.b(ofyVar.a(), "PurchasesManagerImpl", fbu.f(i3, "onPurchaseComplete: purchaseState = "), null, 12);
                    tfj.b(ofyVar.a(), "PurchasesManagerImpl", "Account upgrade in process", null, 12);
                    vrr vrrVar = zrrVar.h;
                    if (vrrVar != null) {
                        vrrVar.v();
                    }
                    ln1.f0(zrrVar.f, zrrVar.g, null, new moq(zrrVar, yqrVar, continuation, b), 2);
                }
            }
            str = null;
        }
        return Unit.a;
    }

    public final Serializable k(yk6 yk6Var) {
        return doj.K(g(), new zfq(this, (byte) 5), new zfq(this, (byte) 6), yk6Var);
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0373 A[PHI: r0
  0x0373: PHI (r0v74 java.lang.String) = (r0v73 java.lang.String), (r0v76 java.lang.String) binds: [B:144:0x03a0, B:130:0x0371] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:180:0x044e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0462  */
    /* JADX WARN: Code duplicated, block: B:190:0x0466 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object l(String str, String str2, y2r y2rVar, cn40 cn40Var, yk6 yk6Var) throws Throwable {
        kgq kgqVar;
        y2r y2rVar2;
        cn40 cn40Var2;
        Activity activity;
        String str3;
        String str4;
        wn60 wn60Var;
        db3 db3Var;
        hn60 hn60Var;
        Object next;
        boolean z;
        boolean z2;
        boolean z3;
        Object obj;
        Object next2;
        String str5;
        Object next3;
        Object ya3Var;
        Object ya3Var2;
        String str6;
        if (yk6Var instanceof kgq) {
            kgqVar = (kgq) yk6Var;
            int i = kgqVar.n;
            if ((i & Level.ALL_INT) != 0) {
                kgqVar.n = i - Level.ALL_INT;
            } else {
                kgqVar = new kgq(this, yk6Var);
            }
        } else {
            kgqVar = new kgq(this, yk6Var);
        }
        Object obj2 = kgqVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = kgqVar.n;
        byte b = 2;
        LinkedHashSet linkedHashSet = this.h;
        if (i2 == 0) {
            hzg.W(obj2);
            WeakReference weakReference = this.d.d;
            Activity activity2 = weakReference != null ? (Activity) weakReference.get() : null;
            if (activity2 == null) {
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    ((xrr) it.next()).a(pqr.NoActivityFound);
                }
                return Unit.a;
            }
            kgqVar.h = str2;
            y2rVar2 = y2rVar;
            kgqVar.i = y2rVar2;
            cn40Var2 = cn40Var;
            kgqVar.j = cn40Var2;
            kgqVar.k = activity2;
            kgqVar.n = 1;
            Object objE = doj.E(g(), str, new zfq(this, b), new zfq(this, (byte) 3), kgqVar);
            if (objE == vo6Var) {
                return vo6Var;
            }
            activity = activity2;
            obj2 = objE;
            str3 = str2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            activity = kgqVar.k;
            cn40 cn40Var3 = kgqVar.j;
            y2rVar2 = kgqVar.i;
            str3 = kgqVar.h;
            hzg.W(obj2);
            cn40Var2 = cn40Var3;
        }
        gcr gcrVar = (gcr) obj2;
        if (gcrVar != null) {
            tfj.b(this.e.a(), "PlayBillingClientManager", "startPurchase for productDetails: " + gcrVar, null, 12);
            ua3 ua3VarG = g();
            zfq zfqVar = new zfq(this, (byte) 0);
            activity.getClass();
            y2rVar2.getClass();
            if (ua3VarG.p()) {
                db3 db3Var2 = cw40.a;
                db3 db3Var3 = ua3VarG.k ? cw40.i : cw40.l;
                do60 do60Var = do60.SUBSCRIPTIONS_NOT_SUPPORTED;
                str4 = null;
                if (db3Var3.a != 0) {
                    int i3 = nu40.a;
                    try {
                        cn60 cn60VarB = hn60.B();
                        yn60 yn60VarY = ho60.y();
                        yn60VarY.e(db3Var3.a);
                        yn60VarY.c(db3Var3.c);
                        yn60VarY.d(do60Var);
                        cn60VarB.c(yn60VarY);
                        cn60VarB.e(5);
                        ap60 ap60VarU = cp60.u();
                        ap60VarU.c(2);
                        cp60 cp60Var = (cp60) ap60VarU.a();
                        cn60VarB.b();
                        hn60.x((hn60) cn60VarB.c, cp60Var);
                        hn60Var = (hn60) cn60VarB.a();
                    } catch (Exception e) {
                        tq40.i("BillingLogger", "Unable to create logging payload", e);
                        hn60Var = null;
                    }
                    ua3VarG.j(hn60Var);
                } else {
                    int i4 = nu40.a;
                    try {
                        mn60 mn60VarZ = wn60.z();
                        mn60VarZ.d(5);
                        ap60 ap60VarU2 = cp60.u();
                        ap60VarU2.c(2);
                        cp60 cp60Var2 = (cp60) ap60VarU2.a();
                        mn60VarZ.b();
                        wn60.v((wn60) mn60VarZ.c, cp60Var2);
                        wn60Var = (wn60) mn60VarZ.a();
                    } catch (Exception e2) {
                        tq40.i("BillingLogger", "Unable to create logging payload", e2);
                        wn60Var = null;
                    }
                    ua3VarG.k(wn60Var);
                }
                db3Var = db3Var3;
            } else {
                db3Var = cw40.j;
                do60 do60Var2 = do60.SERVICE_CONNECTION_NOT_READY;
                if (db3Var.a != 0) {
                    ua3VarG.z(do60Var2, 5, db3Var);
                } else {
                    try {
                        int i5 = nu40.a;
                        ua3VarG.k(nu40.c(5, ro60.BROADCAST_ACTION_UNSPECIFIED));
                    } catch (Throwable th) {
                        tq40.i("BillingClient", "Unable to log.", th);
                    }
                }
                str4 = null;
            }
            if (db3Var.a == 0) {
                gcrVar.c.getClass();
                gcrVar.d.getClass();
                gcrVar.e.getClass();
                gcrVar.f.getClass();
                gcrVar.g.getClass();
                ArrayList arrayList = gcrVar.j;
                arrayList.getClass();
                Iterator it2 = arrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = str4;
                        break;
                    }
                    next = it2.next();
                    str6 = ((fcr) next).b;
                    if (str6 == null) {
                        break;
                    }
                } while (!StringsKt.T(str6));
                next.getClass();
                fcr fcrVar = (fcr) next;
                dcr dcrVar = (dcr) fcrVar.d.a.get(0);
                fcrVar.a.getClass();
                String str7 = fcrVar.c;
                str7.getClass();
                long j = dcrVar.b;
                dcrVar.c.getClass();
                dcrVar.a.getClass();
                dcrVar.d.getClass();
                ArrayList<fcr> arrayList2 = new ArrayList();
                for (Object obj3 : arrayList) {
                    if (((fcr) obj3).e.contains(wa3.Trial.getValue())) {
                        arrayList2.add(obj3);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (fcr fcrVar2 : arrayList2) {
                    dcr dcrVar2 = (dcr) CollectionsKt.W(0, fcrVar2.d.a);
                    if (dcrVar2 == null) {
                        ya3Var2 = str4;
                    } else {
                        String str8 = fcrVar2.b;
                        str8.getClass();
                        String str9 = fcrVar2.c;
                        str9.getClass();
                        long j2 = dcrVar2.b;
                        String str10 = dcrVar2.c;
                        str10.getClass();
                        String str11 = dcrVar2.a;
                        str11.getClass();
                        String str12 = dcrVar2.d;
                        str12.getClass();
                        ya3Var2 = new ya3(str8, str9, j2, str10, str11, str12, dcrVar2.f, dcrVar2.e, fcrVar2.e);
                    }
                    if (ya3Var2 != null) {
                        arrayList3.add(ya3Var2);
                    }
                    arrayList = arrayList;
                }
                ArrayList arrayList4 = arrayList;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj4 : arrayList4) {
                    ArrayList arrayList6 = ((fcr) obj4).e;
                    wa3.Companion.getClass();
                    Set set = wa3.c;
                    set.getClass();
                    if (!arrayList6.isEmpty() && !set.isEmpty()) {
                        HashSet hashSetK0 = CollectionsKt.K0(set);
                        if (!arrayList6.isEmpty()) {
                            Iterator it3 = arrayList6.iterator();
                            while (it3.hasNext()) {
                                if (hashSetK0.contains(it3.next())) {
                                    arrayList5.add(obj4);
                                    break;
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList7 = new ArrayList();
                for (Iterator it4 = arrayList5.iterator(); it4.hasNext(); it4 = it4) {
                    fcr fcrVar3 = (fcr) it4.next();
                    dcr dcrVar3 = (dcr) CollectionsKt.W(0, fcrVar3.d.a);
                    if (dcrVar3 == null) {
                        ya3Var = str4;
                    } else {
                        String str13 = fcrVar3.b;
                        str13.getClass();
                        String str14 = fcrVar3.c;
                        str14.getClass();
                        long j3 = dcrVar3.b;
                        String str15 = dcrVar3.c;
                        str15.getClass();
                        String str16 = dcrVar3.a;
                        str16.getClass();
                        String str17 = dcrVar3.d;
                        str17.getClass();
                        ya3Var = new ya3(str13, str14, j3, str15, str16, str17, dcrVar3.f, dcrVar3.e, fcrVar3.e);
                    }
                    if (ya3Var != null) {
                        arrayList7.add(ya3Var);
                    }
                }
                if (!(y2rVar2 instanceof x2r)) {
                    if (y2rVar2 instanceof u2r) {
                        Iterator it5 = arrayList3.iterator();
                        do {
                            if (!it5.hasNext()) {
                                next3 = str4;
                                break;
                            }
                            next3 = it5.next();
                        } while (!Intrinsics.f(((ya3) next3).a, ((u2r) y2rVar2).b));
                        ya3 ya3Var3 = (ya3) next3;
                        if (ya3Var3 != null && (str5 = ya3Var3.b) != null) {
                            str7 = str5;
                        }
                    } else {
                        if (!(y2rVar2 instanceof r2r)) {
                            k530.a();
                            return str4;
                        }
                        Iterator it6 = arrayList7.iterator();
                        do {
                            if (!it6.hasNext()) {
                                next2 = str4;
                                break;
                            }
                            next2 = it6.next();
                        } while (!Intrinsics.f(((ya3) next2).a, ((r2r) y2rVar2).b));
                        ya3 ya3Var4 = (ya3) next2;
                        if (ya3Var4 != null && (str5 = ya3Var4.b) != null) {
                            str7 = str5;
                        }
                    }
                }
                i550 i550Var = new i550((byte) 8, false);
                i550Var.c = gcrVar;
                if (gcrVar.a() != null) {
                    gcrVar.a().getClass();
                    String str18 = gcrVar.a().a;
                    if (str18 != null) {
                        i550Var.d = str18;
                    }
                }
                if (TextUtils.isEmpty(str7)) {
                    k530.l("offerToken can not be empty");
                    return str4;
                }
                i550Var.d = str7;
                List listC = a.c(new ab3(i550Var));
                in8 in8Var = new in8();
                in8Var.b = (byte) 0;
                in8Var.a = true;
                ArrayList arrayList8 = new ArrayList(listC);
                if (str3 == null) {
                    str3 = str4;
                }
                if (cn40Var2 != null) {
                    in8Var = new in8();
                    in8Var.c = (String) cn40Var2.c;
                    in8Var.b = cn40Var2.b;
                }
                boolean zIsEmpty = arrayList8.isEmpty();
                if (zIsEmpty) {
                    k530.l("Details of the products must be provided.");
                    return str4;
                }
                Iterator it7 = arrayList8.iterator();
                while (it7.hasNext()) {
                    if (((ab3) it7.next()) == null) {
                        k530.l("ProductDetailsParams cannot be null.");
                        return str4;
                    }
                }
                lp3 lp3Var = new lp3();
                if (zIsEmpty) {
                    z = false;
                } else {
                    z = false;
                    if (!((ab3) arrayList8.get(0)).a.d().isEmpty()) {
                        z2 = true;
                    }
                    lp3Var.b = z2;
                    lp3Var.c = str3;
                    if (TextUtils.isEmpty((String) in8Var.c) || !TextUtils.isEmpty(str4)) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    boolean zIsEmpty2 = TextUtils.isEmpty(str4);
                    if (z3 || zIsEmpty2) {
                        if (in8Var.a && !z3 && zIsEmpty2) {
                            k530.l("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        } else {
                            cn40 cn40Var4 = new cn40();
                            cn40Var4.c = (String) in8Var.c;
                            cn40Var4.b = in8Var.b;
                            obj = cn40Var4;
                        }
                        lp3Var.d = obj;
                        lp3Var.f = new ArrayList();
                        lp3Var.e = tl40.s(arrayList8);
                        ua3VarG.c(activity, lp3Var);
                    } else {
                        k530.l("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                    }
                    obj = str4;
                    lp3Var.d = obj;
                    lp3Var.f = new ArrayList();
                    lp3Var.e = tl40.s(arrayList8);
                    ua3VarG.c(activity, lp3Var);
                }
                z2 = z;
                lp3Var.b = z2;
                lp3Var.c = str3;
                if (TextUtils.isEmpty((String) in8Var.c)) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                boolean zIsEmpty3 = TextUtils.isEmpty(str4);
                if (z3) {
                    if (in8Var.a) {
                    }
                    cn40 cn40Var5 = new cn40();
                    cn40Var5.c = (String) in8Var.c;
                    cn40Var5.b = in8Var.b;
                    obj = cn40Var5;
                } else {
                    if (in8Var.a) {
                    }
                    cn40 cn40Var6 = new cn40();
                    cn40Var6.c = (String) in8Var.c;
                    cn40Var6.b = in8Var.b;
                    obj = cn40Var6;
                }
                lp3Var.d = obj;
                lp3Var.f = new ArrayList();
                lp3Var.e = tl40.s(arrayList8);
                ua3VarG.c(activity, lp3Var);
            } else {
                zfqVar.invoke("Subscription purchases not available - " + db3Var);
            }
        } else {
            Iterator it8 = linkedHashSet.iterator();
            while (it8.hasNext()) {
                ((xrr) it8.next()).a(pqr.UnableToFetchSubscriptionFromStore);
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        if (l(r10, r3, r11, null, r6) == r0) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(java.lang.String r10, defpackage.y2r r11, defpackage.yk6 r12) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.lgq
            if (r0 == 0) goto L14
            r0 = r12
            lgq r0 = (defpackage.lgq) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.l = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            lgq r0 = new lgq
            r0.<init>(r9, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.j
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            int r1 = r6.l
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L3f
            if (r1 == r3) goto L33
            if (r1 != r2) goto L2d
            defpackage.hzg.W(r12)
            goto L7a
        L2d:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r4
        L33:
            y2r r11 = r6.i
            java.lang.String r10 = r6.h
            defpackage.hzg.W(r12)
            gct r12 = (defpackage.gct) r12
            java.lang.Object r12 = r12.b
            goto L4f
        L3f:
            defpackage.hzg.W(r12)
            r6.h = r10
            r6.i = r11
            r6.l = r3
            java.lang.Object r12 = r9.d(r6)
            if (r12 != r0) goto L4f
            goto L79
        L4f:
            ect r1 = defpackage.gct.c
            boolean r12 = r12 instanceof defpackage.fct
            if (r12 == 0) goto L58
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L58:
            s9 r12 = r9.c
            hm2 r12 = r12.a
            ws10 r12 = r12.k
            r12.getClass()
            long r7 = r12.p()
            java.lang.String r3 = java.lang.String.valueOf(r7)
            r6.h = r4
            r6.i = r4
            r6.l = r2
            r5 = 0
            r1 = r9
            r2 = r10
            r4 = r11
            java.lang.Object r9 = r1.l(r2, r3, r4, r5, r6)
            if (r9 != r0) goto L7a
        L79:
            return r0
        L7a:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mgq.m(java.lang.String, y2r, yk6):java.lang.Object");
    }
}
