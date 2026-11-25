package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x1w {
    public final zd8 a;
    public final tyk b;
    public final v8k c;
    public final e89 d;
    public final m45 e;
    public final qf4 f;
    public final wv g;

    public x1w(zd8 zd8Var, tyk tykVar, v8k v8kVar, e89 e89Var, m45 m45Var, qf4 qf4Var, wv wvVar) {
        zd8Var.getClass();
        tykVar.getClass();
        v8kVar.getClass();
        e89Var.getClass();
        this.a = zd8Var;
        this.b = tykVar;
        this.c = v8kVar;
        this.d = e89Var;
        this.e = m45Var;
        this.f = qf4Var;
        this.g = wvVar;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x020c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0212  */
    /* JADX WARN: Code duplicated, block: B:76:0x0215  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:84:0x027f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0284  */
    /* JADX WARN: Code duplicated, block: B:89:0x02da  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r19v4, types: [java.lang.Number] */
    public final Object a(b40 b40Var, ne1 ne1Var, m27 m27Var, ld3 ld3Var, boolean z, boolean z2, k84 k84Var, List list, t4i t4iVar, yk6 yk6Var) {
        w1w w1wVar;
        k84 k84Var2;
        b40 b40Var2;
        boolean z3;
        ne1 ne1Var2;
        boolean z4;
        m27 m27Var2;
        t4i t4iVar2;
        List list2;
        Object fctVar;
        boolean zBooleanValue;
        tyk tykVar;
        boolean z5;
        Object obj;
        ArrayList arrayList;
        k84 k84Var3;
        m27 m27Var3;
        ne1 ne1Var3;
        b40 b40Var3;
        v8k v8kVar;
        tyk tykVar2;
        String localPath;
        bb4 bb4Var;
        za4 za4Var;
        ArrayList arrayListS0;
        j27 j27Var;
        int iIndexOf;
        tfg tfgVarC0;
        tfg tfgVarA;
        tfg tfgVarB;
        oyk oykVar;
        Object objB;
        tfg tfgVar;
        tfg tfgVar2;
        k84 k84Var4;
        boolean z6;
        int i;
        tfg tfgVar3;
        oyk oykVar2;
        if (yk6Var instanceof w1w) {
            w1wVar = (w1w) yk6Var;
            int i2 = w1wVar.z;
            if ((i2 & Level.ALL_INT) != 0) {
                w1wVar.z = i2 - Level.ALL_INT;
            } else {
                w1wVar = new w1w(this, yk6Var);
            }
        } else {
            w1wVar = new w1w(this, yk6Var);
        }
        Object obj2 = w1wVar.x;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = w1wVar.z;
        tyk tykVar3 = this.b;
        apy apyVar = null;
        if (i3 == 0) {
            hzg.W(obj2);
            if (m27Var != null) {
                if (m27Var instanceof k27) {
                    di diVar = new di(ne1Var.a);
                    String name = b40Var.getName();
                    apy apyVar2 = name != null ? new apy(name) : null;
                    zd8 zd8Var = this.a;
                    String createdAt = b40Var.getMetadata().getCreatedAt();
                    if (createdAt != null) {
                        try {
                            ect ectVar = gct.c;
                            nop nopVar = nop.YearMonthDay;
                            zd8Var.getClass();
                            fctVar = new apy(zd8.a(zd8.b(createdAt, nopVar), oud.LongMonthDayYear));
                        } catch (Throwable th) {
                            ect ectVar2 = gct.c;
                            fctVar = new fct(th);
                        }
                        if (gct.b(fctVar) == null) {
                            apyVar = (apy) fctVar;
                        } else {
                            y.c("ShareMemoriesViewStateMapper", "Could not format date " + createdAt + " for remote map id " + b40Var.getRemoteId(), true);
                        }
                    }
                    return new s1w(diVar, apyVar2, apyVar, tykVar3.a(b40Var), z, ((k27) m27Var).a);
                }
                if (m27Var instanceof j27) {
                    w1wVar.h = b40Var;
                    w1wVar.i = ne1Var;
                    w1wVar.j = m27Var;
                    w1wVar.k = k84Var;
                    w1wVar.l = list;
                    w1wVar.m = t4iVar;
                    w1wVar.s = z;
                    w1wVar.t = z2;
                    w1wVar.z = 1;
                    Object objB2 = this.f.a.b(ggc.CopyStickerFromActivityShare, w1wVar);
                    if (objB2 != vo6Var) {
                        k84Var2 = k84Var;
                        obj2 = objB2;
                        b40Var2 = b40Var;
                        z3 = z2;
                        ne1Var2 = ne1Var;
                        z4 = z;
                        m27Var2 = m27Var;
                        t4iVar2 = t4iVar;
                        list2 = list;
                    }
                    return vo6Var;
                }
                if (m27Var instanceof l27) {
                    return new t1w(new di(hjd.a(ne1Var.a, 767)), tykVar3.a(b40Var), ld3Var.f, ((l27) m27Var).a);
                }
            }
            k530.a();
            return null;
        }
        if (i3 == 1) {
            z3 = w1wVar.t;
            z4 = w1wVar.s;
            t4iVar2 = w1wVar.m;
            list2 = w1wVar.l;
            k84Var2 = w1wVar.k;
            m27Var2 = w1wVar.j;
            ne1Var2 = w1wVar.i;
            b40Var2 = w1wVar.h;
            hzg.W(obj2);
        } else {
            if (i3 == 2) {
                boolean z7 = w1wVar.u;
                boolean z8 = w1wVar.t;
                z5 = w1wVar.s;
                arrayList = w1wVar.n;
                List list3 = w1wVar.l;
                k84Var3 = w1wVar.k;
                m27Var3 = w1wVar.j;
                ne1Var3 = w1wVar.i;
                b40Var3 = w1wVar.h;
                hzg.W(obj2);
                zBooleanValue = z7;
                z3 = z8;
                obj = obj2;
                tykVar = tykVar3;
                za4Var = new za4(new di(hjd.a(ne1Var3.a, 895)));
                arrayListS0 = CollectionsKt.s0(CollectionsKt.s0((List) obj, a.c(za4Var)), arrayList);
                j27Var = (j27) m27Var3;
                if (j27Var.b) {
                    iIndexOf = arrayListS0.indexOf(za4Var);
                } else {
                    iIndexOf = 0;
                }
                tfgVarC0 = isg.c0(arrayListS0);
                tfgVarA = tykVar.a(b40Var3);
                boolean z9 = zBooleanValue;
                tfgVarB = e89.b(this.d, false, true, z9, zBooleanValue, 4);
                oykVar = j27Var.a;
                w1wVar.h = null;
                w1wVar.i = null;
                w1wVar.j = null;
                w1wVar.k = k84Var3;
                w1wVar.l = null;
                w1wVar.m = null;
                w1wVar.n = null;
                w1wVar.o = tfgVarC0;
                w1wVar.p = tfgVarA;
                w1wVar.q = tfgVarB;
                w1wVar.r = oykVar;
                w1wVar.s = z5;
                w1wVar.t = z3;
                w1wVar.u = z9;
                w1wVar.w = iIndexOf;
                w1wVar.v = z3;
                w1wVar.z = 3;
                objB = this.g.a.b(ggc.ShareableAssetGrid, w1wVar);
                if (objB != vo6Var) {
                    tfgVar = tfgVarB;
                    tfgVar2 = tfgVarA;
                    k84Var4 = k84Var3;
                    obj2 = objB;
                    z6 = z3;
                    i = iIndexOf;
                    tfgVar3 = tfgVarC0;
                    oykVar2 = oykVar;
                }
                return vo6Var;
            }
            if (i3 != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z6 = w1wVar.v;
            i = w1wVar.w;
            oykVar2 = w1wVar.r;
            tfgVar = w1wVar.q;
            tfgVar2 = w1wVar.p;
            tfgVar3 = w1wVar.o;
            List list4 = w1wVar.l;
            k84Var4 = w1wVar.k;
            hzg.W(obj2);
        }
        return new r1w(tfgVar3, tfgVar2, tfgVar, oykVar2, z6, ((Boolean) obj2).booleanValue(), k84Var4, i);
        zBooleanValue = ((Boolean) obj2).booleanValue();
        List<a8k> mapPhotos = b40Var2.getMapPhotos();
        v8k v8kVar2 = this.c;
        v8kVar2.getClass();
        mapPhotos.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (a8k a8kVar : mapPhotos) {
            pd00 trailPhoto = a8kVar.getTrailPhoto();
            ?? ValueOf = trailPhoto != null ? Long.valueOf(trailPhoto.getRemoteId()) : apyVar;
            if (ValueOf != 0 && ValueOf.longValue() == 0) {
                ValueOf = apyVar;
            }
            vo6 vo6Var2 = vo6Var;
            List list5 = list2;
            if (ValueOf != 0) {
                long jLongValue = ValueOf.longValue();
                ri1 ri1Var = ri1.a;
                tykVar2 = tykVar3;
                Context context = v8kVar2.a;
                ri1Var.getClass();
                v8kVar = v8kVar2;
                localPath = new oeg(ri1.a(context), d6e.j(jLongValue, "photos/", "/image"), zdg.c, tdg.b, z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), false, null, false, false, null, null, null, null, null, null, 65504).p;
                d6e.C("Remote photo url mapped: ", localPath, "MapPhotosMapper");
                if (localPath == null) {
                }
                if (localPath != null) {
                    bb4Var = new bb4(localPath);
                } else {
                    bb4Var = null;
                }
                if (bb4Var != null) {
                    arrayList2.add(bb4Var);
                }
                v8kVar2 = v8kVar;
                vo6Var = vo6Var2;
                list2 = list5;
                tykVar3 = tykVar2;
                apyVar = null;
            } else {
                v8kVar = v8kVar2;
                tykVar2 = tykVar3;
            }
            pd00 trailPhoto2 = a8kVar.getTrailPhoto();
            localPath = trailPhoto2 != null ? trailPhoto2.getLocalPath() : null;
            if (localPath == null || localPath.length() == 0) {
                localPath = null;
            }
            d6e.C("Local photo url mapped: ", localPath, "MapPhotosMapper");
            if (localPath != null) {
                bb4Var = new bb4(localPath);
            } else {
                bb4Var = null;
            }
            if (bb4Var != null) {
                arrayList2.add(bb4Var);
            }
            v8kVar2 = v8kVar;
            vo6Var = vo6Var2;
            list2 = list5;
            tykVar3 = tykVar2;
            apyVar = null;
        }
        tykVar = tykVar3;
        w1wVar.h = b40Var2;
        w1wVar.i = ne1Var2;
        w1wVar.j = m27Var2;
        w1wVar.k = k84Var2;
        w1wVar.l = null;
        w1wVar.m = null;
        w1wVar.n = arrayList2;
        w1wVar.s = z4;
        w1wVar.t = z3;
        w1wVar.u = zBooleanValue;
        w1wVar.z = 2;
        Serializable serializableF = this.e.f(b40Var2, list2, t4iVar2, w1wVar);
        vo6Var = vo6Var;
        if (serializableF != vo6Var) {
            z5 = z4;
            obj = serializableF;
            arrayList = arrayList2;
            k84Var3 = k84Var2;
            m27Var3 = m27Var2;
            ne1Var3 = ne1Var2;
            b40Var3 = b40Var2;
            za4Var = new za4(new di(hjd.a(ne1Var3.a, 895)));
            arrayListS0 = CollectionsKt.s0(CollectionsKt.s0((List) obj, a.c(za4Var)), arrayList);
            j27Var = (j27) m27Var3;
            if (j27Var.b) {
                iIndexOf = arrayListS0.indexOf(za4Var);
            } else {
                iIndexOf = 0;
            }
            tfgVarC0 = isg.c0(arrayListS0);
            tfgVarA = tykVar.a(b40Var3);
            boolean z10 = zBooleanValue;
            tfgVarB = e89.b(this.d, false, true, z10, zBooleanValue, 4);
            oykVar = j27Var.a;
            w1wVar.h = null;
            w1wVar.i = null;
            w1wVar.j = null;
            w1wVar.k = k84Var3;
            w1wVar.l = null;
            w1wVar.m = null;
            w1wVar.n = null;
            w1wVar.o = tfgVarC0;
            w1wVar.p = tfgVarA;
            w1wVar.q = tfgVarB;
            w1wVar.r = oykVar;
            w1wVar.s = z5;
            w1wVar.t = z3;
            w1wVar.u = z10;
            w1wVar.w = iIndexOf;
            w1wVar.v = z3;
            w1wVar.z = 3;
            objB = this.g.a.b(ggc.ShareableAssetGrid, w1wVar);
            if (objB != vo6Var) {
                tfgVar = tfgVarB;
                tfgVar2 = tfgVarA;
                k84Var4 = k84Var3;
                obj2 = objB;
                z6 = z3;
                i = iIndexOf;
                tfgVar3 = tfgVarC0;
                oykVar2 = oykVar;
                return new r1w(tfgVar3, tfgVar2, tfgVar, oykVar2, z6, ((Boolean) obj2).booleanValue(), k84Var4, i);
            }
        }
        return vo6Var;
    }
}
