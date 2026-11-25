package defpackage;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class y9l {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    /* JADX WARN: Code duplicated, block: B:21:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:22:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:25:0x015d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0170  */
    /* JADX WARN: Code duplicated, block: B:36:0x017f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0256  */
    /* JADX WARN: Code duplicated, block: B:44:0x025f A[LOOP:0: B:38:0x0244->B:44:0x025f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x0255 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x025e A[SYNTHETIC] */
    public static final neu a(Class cls) {
        r79 r79Var;
        z5t z5tVar;
        z5t z5tVar2;
        rv20 rv20Var;
        ConcurrentHashMap concurrentHashMap;
        kbh kbhVar;
        su suVarL;
        bfq bfqVarL;
        neu neuVar;
        rv20 rv20Var2;
        ConcurrentHashMap concurrentHashMap2;
        WeakReference weakReference;
        neu neuVar2;
        cls.getClass();
        ClassLoader classLoaderD = zms.d(cls);
        rv20 rv20Var3 = new rv20(classLoaderD);
        ConcurrentHashMap concurrentHashMap3 = a;
        WeakReference weakReference2 = (WeakReference) concurrentHashMap3.get(rv20Var3);
        if (weakReference2 != null) {
            neu neuVar3 = (neu) weakReference2.get();
            if (neuVar3 != null) {
                return neuVar3;
            }
            concurrentHashMap3.remove(rv20Var3, weakReference2);
        }
        vlf vlfVar = vlf.l;
        lns lnsVar = new lns(classLoaderD, (byte) 1);
        ClassLoader classLoader = Unit.class.getClassLoader();
        classLoader.getClass();
        lns lnsVar2 = new lns(classLoader, (byte) 1);
        byte b = 0;
        lns lnsVar3 = new lns(classLoaderD, (byte) 0);
        hct hctVar = hct.p;
        fcj fcjVar = new fcj("DeserializationComponentsForJava.ModuleData");
        kbh kbhVar2 = new kbh(fcjVar, hbh.FROM_DEPENDENCIES);
        aal aalVar = new aal(ckl.g("<" + ("runtime module for " + classLoaderD) + '>'), fcjVar, kbhVar2, 56);
        mcw mcwVar = fcjVar.a;
        mcwVar.lock();
        try {
            if (kbhVar2.a != null) {
                throw new AssertionError("Built-ins module is already set: " + kbhVar2.a + " (attempting to reset to " + aalVar + ")");
            }
            kbhVar2.a = aalVar;
            mcwVar.unlock();
            kbhVar2.f = new gbh(aalVar, b);
            r79 r79Var2 = new r79();
            c6j c6jVar = new c6j((byte) 19);
            q3y q3yVar = new q3y(fcjVar, aalVar);
            hct hctVar2 = hct.n;
            dnh dnhVar = new dnh(1, 9, 0);
            p6h p6hVar = o6h.d;
            dnh dnhVar2 = p6hVar.b;
            if (dnhVar2 != null) {
                r79Var = r79Var2;
                if (dnhVar2.e - dnhVar.e <= 0) {
                    z5tVar = p6hVar.c;
                }
                z5tVar.getClass();
                if (z5tVar == z5t.WARN) {
                    z5tVar2 = null;
                } else {
                    z5tVar2 = z5tVar;
                }
                dyg dygVar = new dyg(new zah(z5tVar, z5tVar2), new c1(dnhVar, (byte) 14));
                y9a y9aVar = y9a.b;
                ug5 ug5Var = new ug5(fcjVar, y9aVar);
                aps apsVar = new aps(aalVar, q3yVar);
                ug1 ug1Var = new ug1(dygVar);
                c66 c66Var = new c66(new ug5());
                a1n.b.getClass();
                b1n b1nVar = z0n.b;
                rv20Var = rv20Var3;
                concurrentHashMap = concurrentHashMap3;
                r79 r79Var3 = r79Var;
                rxh rxhVar = new rxh(new b00(fcjVar, lnsVar3, lnsVar, r79Var3, ug5Var, c6jVar, hctVar2, aalVar, apsVar, ug1Var, c66Var, b1nVar, dygVar, new pk5((byte) 4)));
                b3l b3lVar = b3l.g;
                b3lVar.getClass();
                s39 s39Var = new s39((Object) lnsVar, (Object) r79Var3, (byte) 12);
                xh xhVar = new xh(aalVar, q3yVar, fcjVar, lnsVar);
                xhVar.h = b3lVar;
                List listC = a.c(is8.a);
                listC.getClass();
                zkh zkhVar = aalVar.f;
                kbhVar = zkhVar instanceof kbh ? (kbh) zkhVar : null;
                vlf vlfVar2 = vlf.k;
                if (kbhVar != null || (suVarL = kbhVar.L()) == null) {
                    suVarL = w2l.d;
                }
                if (kbhVar != null || (bfqVarL = kbhVar.L()) == null) {
                    bfqVarL = chg.q;
                }
                b79 b79Var = new b79(fcjVar, aalVar, s39Var, xhVar, rxhVar, hctVar, vlfVar2, y9aVar, q3yVar, suVarL, bfqVarL, odh.a, b1nVar, new ug5(fcjVar, y9aVar), listC, vlfVar);
                r79Var3.a = b79Var;
                c6jVar.c = new un8((Object) rxhVar, (byte) 25);
                qbh qbhVarL = kbhVar2.L();
                qbh qbhVarL2 = kbhVar2.L();
                ug5 ug5Var2 = new ug5(fcjVar, y9aVar);
                qbhVarL.getClass();
                qbhVarL2.getClass();
                sbh sbhVar = new sbh(fcjVar, lnsVar2, aalVar);
                un8 un8Var = new un8((Object) sbhVar, (byte) 5);
                to3 to3Var = to3.m;
                sbhVar.c = new b79(fcjVar, aalVar, un8Var, new s39(aalVar, q3yVar, to3Var), sbhVar, iz4.j(new ro3(fcjVar, aalVar), new fbh(fcjVar, aalVar)), q3yVar, qbhVarL, qbhVarL2, to3Var.a, b1nVar, ug5Var2, 262144);
                List listX = w52.X(new aal[]{aalVar});
                listX.getClass();
                jaa jaaVar = jaa.b;
                jaaVar.getClass();
                aalVar.i = new c9j(listX, jaaVar, y9aVar, jaaVar);
                aalVar.j = new ll5(iz4.j(rxhVar, sbhVar), "CompositeProvider@RuntimeModuleData for " + aalVar);
                neuVar = new neu(b79Var, new c9j(r79Var3, lnsVar));
                while (true) {
                    rv20Var2 = rv20Var;
                    concurrentHashMap2 = concurrentHashMap;
                    weakReference = (WeakReference) concurrentHashMap2.putIfAbsent(rv20Var2, new WeakReference(neuVar));
                    if (weakReference == null) {
                        return neuVar;
                    }
                    neuVar2 = (neu) weakReference.get();
                    if (neuVar2 != null) {
                        return neuVar2;
                    }
                    concurrentHashMap2.remove(rv20Var2, weakReference);
                    rv20Var = rv20Var2;
                    concurrentHashMap = concurrentHashMap2;
                }
            } else {
                r79Var = r79Var2;
            }
            z5tVar = p6hVar.a;
            z5tVar.getClass();
            if (z5tVar == z5t.WARN) {
                z5tVar2 = null;
            } else {
                z5tVar2 = z5tVar;
            }
            dyg dygVar2 = new dyg(new zah(z5tVar, z5tVar2), new c1(dnhVar, (byte) 14));
            y9a y9aVar2 = y9a.b;
            ug5 ug5Var3 = new ug5(fcjVar, y9aVar2);
            aps apsVar2 = new aps(aalVar, q3yVar);
            ug1 ug1Var2 = new ug1(dygVar2);
            c66 c66Var2 = new c66(new ug5());
            a1n.b.getClass();
            b1n b1nVar2 = z0n.b;
            rv20Var = rv20Var3;
            concurrentHashMap = concurrentHashMap3;
            r79 r79Var4 = r79Var;
            rxh rxhVar2 = new rxh(new b00(fcjVar, lnsVar3, lnsVar, r79Var4, ug5Var3, c6jVar, hctVar2, aalVar, apsVar2, ug1Var2, c66Var2, b1nVar2, dygVar2, new pk5((byte) 4)));
            b3l b3lVar2 = b3l.g;
            b3lVar2.getClass();
            s39 s39Var2 = new s39((Object) lnsVar, (Object) r79Var4, (byte) 12);
            xh xhVar2 = new xh(aalVar, q3yVar, fcjVar, lnsVar);
            xhVar2.h = b3lVar2;
            List listC2 = a.c(is8.a);
            listC2.getClass();
            zkh zkhVar2 = aalVar.f;
            if (zkhVar2 instanceof kbh) {
            }
            vlf vlfVar3 = vlf.k;
            if (kbhVar != null) {
                suVarL = w2l.d;
            } else {
                suVarL = w2l.d;
            }
            if (kbhVar != null) {
                bfqVarL = chg.q;
            } else {
                bfqVarL = chg.q;
            }
            b79 b79Var2 = new b79(fcjVar, aalVar, s39Var2, xhVar2, rxhVar2, hctVar, vlfVar3, y9aVar2, q3yVar, suVarL, bfqVarL, odh.a, b1nVar2, new ug5(fcjVar, y9aVar2), listC2, vlfVar);
            r79Var4.a = b79Var2;
            c6jVar.c = new un8((Object) rxhVar2, (byte) 25);
            qbh qbhVarL3 = kbhVar2.L();
            qbh qbhVarL4 = kbhVar2.L();
            ug5 ug5Var4 = new ug5(fcjVar, y9aVar2);
            qbhVarL3.getClass();
            qbhVarL4.getClass();
            sbh sbhVar2 = new sbh(fcjVar, lnsVar2, aalVar);
            un8 un8Var2 = new un8((Object) sbhVar2, (byte) 5);
            to3 to3Var2 = to3.m;
            sbhVar2.c = new b79(fcjVar, aalVar, un8Var2, new s39(aalVar, q3yVar, to3Var2), sbhVar2, iz4.j(new ro3(fcjVar, aalVar), new fbh(fcjVar, aalVar)), q3yVar, qbhVarL3, qbhVarL4, to3Var2.a, b1nVar2, ug5Var4, 262144);
            List listX2 = w52.X(new aal[]{aalVar});
            listX2.getClass();
            jaa jaaVar2 = jaa.b;
            jaaVar2.getClass();
            aalVar.i = new c9j(listX2, jaaVar2, y9aVar2, jaaVar2);
            aalVar.j = new ll5(iz4.j(rxhVar2, sbhVar2), "CompositeProvider@RuntimeModuleData for " + aalVar);
            neuVar = new neu(b79Var2, new c9j(r79Var4, lnsVar));
            while (true) {
                rv20Var2 = rv20Var;
                concurrentHashMap2 = concurrentHashMap;
                weakReference = (WeakReference) concurrentHashMap2.putIfAbsent(rv20Var2, new WeakReference(neuVar));
                if (weakReference == null) {
                    return neuVar;
                }
                neuVar2 = (neu) weakReference.get();
                if (neuVar2 != null) {
                    return neuVar2;
                }
                concurrentHashMap2.remove(rv20Var2, weakReference);
                rv20Var = rv20Var2;
                concurrentHashMap = concurrentHashMap2;
            }
        } catch (Throwable th) {
            try {
                fcjVar.b.getClass();
                sao.V(th);
                throw null;
            } catch (Throwable th2) {
                mcwVar.unlock();
                throw th2;
            }
        }
    }
}
