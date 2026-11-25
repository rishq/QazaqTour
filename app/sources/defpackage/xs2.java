package defpackage;

import com.mapbox.maps.MapController;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.geofencing.MapGeofencingConsent;
import com.mapbox.maps.module.MapTelemetry;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xs2 {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;

    public xs2(MapboxMap mapboxMap, MapController mapController, MapTelemetry mapTelemetry, MapGeofencingConsent mapGeofencingConsent) {
        mapboxMap.getClass();
        mapController.getClass();
        mapTelemetry.getClass();
        mapGeofencingConsent.getClass();
        this.b = mapboxMap;
        this.c = mapboxMap;
        this.d = mapboxMap;
        this.e = mapboxMap;
        this.f = myh.b(new xc4(this, mapTelemetry, mapGeofencingConsent, (byte) 1));
        this.g = mapController;
        this.h = mapboxMap;
        this.i = mapboxMap;
        this.j = mapboxMap;
        this.k = mapboxMap.getIndoor();
    }

    public static n7l c(m7l m7lVar, n7l n7lVar) {
        n7l n7lVarK;
        if (m7lVar instanceof w7l) {
            n7lVarK = ((w7l) m7lVar).k();
            n7lVarK.d = y4n.f(n7lVarK);
        } else {
            jz2 jz2Var = new jz2();
            jz2Var.d = y4n.d(m7lVar);
            jz2Var.p = m7lVar;
            new HashSet();
            n7lVarK = jz2Var;
        }
        if (n7lVarK.o) {
            gmg.b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        n7lVarK.j = true;
        n7l n7lVar2 = n7lVar.g;
        if (n7lVar2 != null) {
            n7lVar2.f = n7lVarK;
            n7lVarK.g = n7lVar2;
        }
        n7lVar.g = n7lVarK;
        n7lVarK.f = n7lVar;
        return n7lVarK;
    }

    public static n7l d(n7l n7lVar) {
        boolean z = n7lVar.o;
        if (z) {
            ugl uglVar = y4n.a;
            if (!z) {
                gmg.b("autoInvalidateRemovedNode called on unattached node");
            }
            y4n.a(n7lVar, -1, 2);
            n7lVar.Z0();
            n7lVar.T0();
        }
        n7l n7lVar2 = n7lVar.g;
        n7l n7lVar3 = n7lVar.f;
        if (n7lVar2 != null) {
            n7lVar2.f = n7lVar3;
            n7lVar.g = null;
        }
        if (n7lVar3 != null) {
            n7lVar3.g = n7lVar2;
            n7lVar.f = null;
        }
        n7lVar3.getClass();
        return n7lVar3;
    }

    public static void j(m7l m7lVar, m7l m7lVar2, n7l n7lVar) {
        if ((m7lVar instanceof w7l) && (m7lVar2 instanceof w7l)) {
            n7lVar.getClass();
            ((w7l) m7lVar2).n(n7lVar);
            if (n7lVar.o) {
                y4n.c(n7lVar);
                return;
            } else {
                n7lVar.k = true;
                return;
            }
        }
        if (!(n7lVar instanceof jz2)) {
            gmg.b("Unknown Modifier.Node type");
            return;
        }
        jz2 jz2Var = (jz2) n7lVar;
        boolean z = jz2Var.o;
        if (z) {
            if (!z) {
                gmg.b("unInitializeModifier called on unattached node");
            }
            if ((jz2Var.d & 8) != 0) {
                ((a41) ln1.z0(jz2Var)).A();
            }
        }
        jz2Var.p = m7lVar2;
        jz2Var.d = y4n.d(m7lVar2);
        if (jz2Var.o) {
            jz2Var.c1(false);
        }
        if (n7lVar.o) {
            y4n.c(n7lVar);
        } else {
            n7lVar.k = true;
        }
    }

    public void a(String str, String str2) {
        HashMap map = (HashMap) this.i;
        if (map != null) {
            map.put(str, str2);
        } else {
            k530.f("Property \"autoMetadata\" has not been set");
        }
    }

    public ys2 b() {
        String strConcat = ((String) this.b) == null ? " transportName" : "";
        if (((paa) this.f) == null) {
            strConcat = strConcat.concat(" encodedPayload");
        }
        if (((Long) this.g) == null) {
            strConcat = strConcat.concat(" eventMillis");
        }
        if (((Long) this.h) == null) {
            strConcat = strConcat.concat(" uptimeMillis");
        }
        if (((HashMap) this.i) == null) {
            strConcat = strConcat.concat(" autoMetadata");
        }
        if (strConcat.isEmpty()) {
            return new ys2((String) this.b, (Integer) this.d, (paa) this.f, ((Long) this.g).longValue(), ((Long) this.h).longValue(), (HashMap) this.i, (Integer) this.e, (String) this.c, (byte[]) this.j, (byte[]) this.k);
        }
        k530.f("Missing required properties:".concat(strConcat));
        return null;
    }

    public boolean e(int i) {
        return (((n7l) this.g).e & i) != 0;
    }

    public void f(n7l n7lVar, w4n w4nVar) {
        for (n7l n7lVar2 = n7lVar.f; n7lVar2 != null; n7lVar2 = n7lVar2.f) {
            if (n7lVar2 == ((q4n) this.c)) {
                bvh bvhVarW = ((bvh) this.b).w();
                w4nVar.r = bvhVarW != null ? (smg) bvhVarW.G.d : null;
                this.e = w4nVar;
                return;
            } else {
                if ((n7lVar2.d & 2) != 0) {
                    return;
                }
                n7lVar2.b1(w4nVar);
            }
        }
    }

    public void g() {
        for (n7l n7lVar = (n7l) this.g; n7lVar != null; n7lVar = n7lVar.g) {
            n7lVar.Y0();
            if (n7lVar.j) {
                ugl uglVar = y4n.a;
                if (!n7lVar.o) {
                    gmg.b("autoInvalidateInsertedNode called on unattached node");
                }
                y4n.a(n7lVar, -1, 1);
            }
            if (n7lVar.k) {
                y4n.c(n7lVar);
            }
            n7lVar.j = false;
            n7lVar.k = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:174:0x0142 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:40:0x010b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0128  */
    /* JADX WARN: Code duplicated, block: B:53:0x0140  */
    /* JADX WARN: Code duplicated, block: B:72:0x018a  */
    /* JADX WARN: Code duplicated, block: B:73:0x018d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0191  */
    /* JADX WARN: Code duplicated, block: B:76:0x0194  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:78:0x01a0
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public void h(int r32, defpackage.cil r33, defpackage.cil r34, defpackage.n7l r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 929
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs2.h(int, cil, cil, n7l, boolean):void");
    }

    public void i() {
        uuh uuhVar;
        zqo zqoVar;
        bvh bvhVar = (bvh) this.b;
        w4n w4nVar = (smg) this.d;
        for (n7l n7lVar = ((h9y) this.f).f; n7lVar != null; n7lVar = n7lVar.f) {
            suh suhVarH = ln1.h(n7lVar);
            if (suhVarH != null) {
                w4n w4nVar2 = n7lVar.i;
                if (w4nVar2 != null) {
                    uuhVar = (uuh) w4nVar2;
                    suh suhVar = uuhVar.T;
                    uuhVar.L1(suhVarH);
                    if (suhVar != n7lVar && (zqoVar = uuhVar.M) != null) {
                        ((p4f) zqoVar).f();
                    }
                } else {
                    uuhVar = new uuh(bvhVar, suhVarH);
                    n7lVar.b1(uuhVar);
                }
                w4nVar.r = uuhVar;
                uuhVar.q = w4nVar;
                w4nVar = uuhVar;
            } else {
                n7lVar.b1(w4nVar);
            }
        }
        bvh bvhVarW = bvhVar.w();
        w4nVar.r = bvhVarW != null ? (smg) bvhVarW.G.d : null;
        this.e = w4nVar;
    }

    public String toString() {
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder("[");
                n7l n7lVar = (n7l) this.g;
                h9y h9yVar = (h9y) this.f;
                if (n7lVar == h9yVar) {
                    sb.append("]");
                } else {
                    while (n7lVar != null && n7lVar != h9yVar) {
                        sb.append(String.valueOf(n7lVar));
                        if (n7lVar.g == h9yVar) {
                            sb.append("]");
                        } else {
                            sb.append(",");
                            n7lVar = n7lVar.g;
                        }
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ xs2() {
    }

    public xs2(bvh bvhVar) {
        this.b = bvhVar;
        q4n q4nVar = new q4n();
        q4nVar.e = -1;
        this.c = q4nVar;
        smg smgVar = new smg(bvhVar);
        this.d = smgVar;
        this.e = smgVar;
        h9y h9yVar = smgVar.T;
        this.f = h9yVar;
        this.g = h9yVar;
        this.j = new cil(new o7l[16]);
    }
}
