package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kef {
    public final rt60 a;

    public kef(rt60 rt60Var) {
        this.a = rt60Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Serializable a(long j, nqb nqbVar, yk6 yk6Var) throws Throwable {
        ief iefVar;
        String str;
        if (yk6Var instanceof ief) {
            iefVar = (ief) yk6Var;
            int i = iefVar.j;
            if ((i & Level.ALL_INT) != 0) {
                iefVar.j = i - Level.ALL_INT;
            } else {
                iefVar = new ief(this, yk6Var);
            }
        } else {
            iefVar = new ief(this, yk6Var);
        }
        Object objE = iefVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = iefVar.j;
        String str2 = null;
        int i3 = 1;
        if (i2 == 0) {
            hzg.W(objE);
            arb arbVar = new arb(psb.BestMatch, new oqb(j, nqbVar), new uob(luv.b(new aob())), new Integer(500), luv.b(vqb.Area), w52.a0(new uqb[]{uqb.Id, uqb.ObjectId, uqb.Geoloc, uqb.Name, uqb.ShortName, uqb.CityName, uqb.StateName, uqb.LocationLabel, uqb.AreaType, uqb.Popularity, uqb.TrailsCount, uqb.IsInteractive, uqb.Guides}), luv.b(zqb.SearchResults), null, false, null, null, 16256);
            iefVar.j = 1;
            objE = this.a.E(arbVar, null, iefVar);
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
        fqb fqbVar = (fqb) objE;
        if (!(fqbVar instanceof eqb)) {
            if (fqbVar instanceof cqb) {
                throw ((cqb) fqbVar).a;
            }
            if (Intrinsics.f(fqbVar, dqb.a)) {
                throw NetworkDisconnectedException.b;
            }
            k530.a();
            return null;
        }
        List<jsb> list = ((eqb) fqbVar).a.i;
        ArrayList arrayList = new ArrayList();
        for (jsb jsbVar : list) {
            vrb vrbVar = jsbVar instanceof vrb ? (vrb) jsbVar : null;
            if (vrbVar != null) {
                arrayList.add(vrbVar);
            }
        }
        ArrayList<vrb> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((vrb) obj).g == urb.National) {
                arrayList2.add(obj);
            }
        }
        int i4 = 10;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        for (vrb vrbVar2 : arrayList2) {
            long j2 = vrbVar2.a;
            String str3 = vrbVar2.b;
            String str4 = vrbVar2.c;
            String str5 = vrbVar2.n;
            if (str5 == null) {
                str5 = vrbVar2.l;
            }
            String str6 = str5;
            double d = vrbVar2.i;
            int i5 = lef.a[vrbVar2.g.ordinal()];
            if (i5 == i3) {
                str = "National Park";
            } else {
                if (i5 != 2) {
                    k530.a();
                    return str2;
                }
                str = str2;
            }
            List list2 = vrbVar2.p;
            ArrayList arrayList4 = new ArrayList(jz4.q(i4, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                srb srbVar = (srb) it.next();
                arrayList4.add(new igf(Long.valueOf(srbVar.a), srbVar.c, srbVar.d, srbVar.f, srbVar.g, srbVar.e));
                it = it;
                str2 = str2;
            }
            arrayList3.add(new jgf(j2, str3, str4, str6, d, str, arrayList4));
            i4 = 10;
            i3 = 1;
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007f -> B:29:0x0082). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable b(java.lang.String r7, java.util.ArrayList r8, defpackage.yk6 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.jef
            if (r0 == 0) goto L13
            r0 = r9
            jef r0 = (defpackage.jef) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            jef r0 = new jef
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.k
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L30
            java.util.Iterator r7 = r0.j
            java.util.Collection r8 = r0.i
            java.util.Collection r8 = (java.util.Collection) r8
            nqb r2 = r0.h
            defpackage.hzg.W(r9)
            goto L82
        L30:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r4
        L36:
            defpackage.hzg.W(r9)
            java.lang.String r9 = "country_id"
            boolean r9 = kotlin.jvm.internal.Intrinsics.f(r7, r9)
            if (r9 == 0) goto L44
            nqb r4 = defpackage.nqb.Country
            goto L4e
        L44:
            java.lang.String r9 = "state_id"
            boolean r7 = kotlin.jvm.internal.Intrinsics.f(r7, r9)
            if (r7 == 0) goto L4e
            nqb r4 = defpackage.nqb.State
        L4e:
            if (r4 != 0) goto L53
            y9a r6 = defpackage.y9a.b
            return r6
        L53:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r8 = r8.iterator()
            r2 = r8
            r8 = r7
            r7 = r2
            r2 = r4
        L60:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L88
            java.lang.Object r9 = r7.next()
            java.lang.Number r9 = (java.lang.Number) r9
            long r4 = r9.longValue()
            r0.h = r2
            r9 = r8
            java.util.Collection r9 = (java.util.Collection) r9
            r0.i = r9
            r0.j = r7
            r0.m = r3
            java.io.Serializable r9 = r6.a(r4, r2, r0)
            if (r9 != r1) goto L82
            return r1
        L82:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            defpackage.oz4.w(r8, r9)
            goto L60
        L88:
            java.util.List r8 = (java.util.List) r8
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.HashSet r6 = new java.util.HashSet
            r6.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r8 = r8.iterator()
        L9a:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Lb8
            java.lang.Object r9 = r8.next()
            r0 = r9
            jgf r0 = (defpackage.jgf) r0
            long r0 = r0.a
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r0)
            boolean r0 = r6.add(r2)
            if (r0 == 0) goto L9a
            r7.add(r9)
            goto L9a
        Lb8:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kef.b(java.lang.String, java.util.ArrayList, yk6):java.io.Serializable");
    }
}
