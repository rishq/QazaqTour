package defpackage;

import ch.qos.logback.classic.Level;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kdp {
    public final ijc a;
    public final mrc b;
    public final bbx c;
    public final g4y d;
    public final ofy e;
    public final io6 f;
    public final ijc g;
    public final oil h;

    public kdp(ijc ijcVar, mrc mrcVar, bbx bbxVar, g4y g4yVar, ofy ofyVar, io6 io6Var) {
        g4yVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.a = ijcVar;
        this.b = mrcVar;
        this.c = bbxVar;
        this.d = g4yVar;
        this.e = ofyVar;
        this.f = io6Var;
        this.g = new ijc((byte) 20);
        this.h = uq50.f();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:40:0x0100  */
    /* JADX WARN: Code duplicated, block: B:42:0x0111  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var) {
        idp idpVar;
        Object objH;
        z1e z1eVar;
        zax zaxVar;
        long jA;
        Long l;
        hdp hdpVar;
        ijc ijcVar;
        HashMap map;
        HashMap map2;
        int iIntValue;
        Object key;
        Integer num;
        if (yk6Var instanceof idp) {
            idpVar = (idp) yk6Var;
            int i = idpVar.l;
            if ((i & Level.ALL_INT) != 0) {
                idpVar.l = i - Level.ALL_INT;
            } else {
                idpVar = new idp(this, yk6Var);
            }
        } else {
            idpVar = new idp(this, yk6Var);
        }
        Object obj = idpVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = idpVar.l;
        Object obj2 = null;
        ofy ofyVar = this.e;
        if (i2 == 0) {
            hzg.W(obj);
            idpVar.h = j;
            idpVar.l = 1;
            objH = this.b.h(j, idpVar);
            if (objH != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            j = idpVar.h;
            hzg.W(obj);
            objH = ((gct) obj).b;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = idpVar.h;
            z1eVar = idpVar.i;
            hzg.W(obj);
        }
        zaxVar = (zax) obj;
        if (zaxVar instanceof yax) {
            jA = ((yax) zaxVar).a;
        } else {
            tfj.b(ofyVar.a(), "ParkDownloadsMetadataCacheManager", "Failed to store refreshed parks network metadata in database", null, 12);
            jA = ((duy) this.d).a();
        }
        tfj.b(ofyVar.a(), "ParkDownloadsMetadataCacheManager", d6e.j(wu9.f(jA), "Storing downloaded park meta in cache with expiration ", "ms"), null, 12);
        l = new Long(j);
        hdpVar = new hdp(jA, z1eVar);
        ijcVar = this.g;
        map = (HashMap) ijcVar.c;
        map2 = (HashMap) ijcVar.b;
        if (map2.containsKey(l)) {
            map2.put(l, hdpVar);
            ijcVar.q(l);
        } else {
            if (map2.size() >= 3) {
                Set<Map.Entry> setEntrySet = map.entrySet();
                setEntrySet.getClass();
                iIntValue = Integer.MAX_VALUE;
                for (Map.Entry entry : setEntrySet) {
                    entry.getClass();
                    key = entry.getKey();
                    Object value = entry.getValue();
                    value.getClass();
                    num = (Integer) value;
                    if (num.intValue() <= iIntValue) {
                        iIntValue = num.intValue();
                        obj2 = key;
                    }
                }
                if (obj2 != null) {
                    map2.remove(obj2);
                    map.remove(obj2);
                }
            }
            map2.put(l, hdpVar);
            map.put(l, 1);
        }
        return new ddp(z1eVar);
        if (gct.b(objH) != null) {
            tfj.h(ofyVar.a(), "ParkDownloadsMetadataCacheManager", "Failed to fetch parks metadata from network", null, null, null, 28);
            return bdp.a;
        }
        z1e z1eVar2 = (z1e) objH;
        idpVar.i = z1eVar2;
        idpVar.h = j;
        idpVar.l = 2;
        bbx bbxVar = this.c;
        Object objK0 = ln1.K0(bbxVar.c, new abx(bbxVar, z1eVar2, null), idpVar);
        if (objK0 != vo6Var) {
            z1eVar = z1eVar2;
            obj = objK0;
            zaxVar = (zax) obj;
            if (zaxVar instanceof yax) {
                jA = ((yax) zaxVar).a;
            } else {
                tfj.b(ofyVar.a(), "ParkDownloadsMetadataCacheManager", "Failed to store refreshed parks network metadata in database", null, 12);
                jA = ((duy) this.d).a();
            }
            tfj.b(ofyVar.a(), "ParkDownloadsMetadataCacheManager", d6e.j(wu9.f(jA), "Storing downloaded park meta in cache with expiration ", "ms"), null, 12);
            l = new Long(j);
            hdpVar = new hdp(jA, z1eVar);
            ijcVar = this.g;
            map = (HashMap) ijcVar.c;
            map2 = (HashMap) ijcVar.b;
            if (map2.containsKey(l)) {
                if (map2.size() >= 3) {
                    Set<Map.Entry> setEntrySet2 = map.entrySet();
                    setEntrySet2.getClass();
                    iIntValue = Integer.MAX_VALUE;
                    while (r12.hasNext()) {
                        entry.getClass();
                        key = entry.getKey();
                        Object value2 = entry.getValue();
                        value2.getClass();
                        num = (Integer) value2;
                        if (num.intValue() <= iIntValue) {
                            iIntValue = num.intValue();
                            obj2 = key;
                        }
                    }
                    if (obj2 != null) {
                        map2.remove(obj2);
                        map.remove(obj2);
                    }
                }
                map2.put(l, hdpVar);
                map.put(l, 1);
            } else {
                map2.put(l, hdpVar);
                ijcVar.q(l);
            }
            return new ddp(z1eVar);
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:43:0x0106  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(long j, yk6 yk6Var) {
        jdp jdpVar;
        Object objK0;
        long j2;
        Object obj;
        hdp hdpVar;
        long j3;
        String str;
        gdp gdpVar;
        if (yk6Var instanceof jdp) {
            jdpVar = (jdp) yk6Var;
            int i = jdpVar.l;
            if ((i & Level.ALL_INT) != 0) {
                jdpVar.l = i - Level.ALL_INT;
            } else {
                jdpVar = new jdp(this, yk6Var);
            }
        } else {
            jdpVar = new jdp(this, yk6Var);
        }
        Object obj2 = jdpVar.j;
        Object obj3 = vo6.COROUTINE_SUSPENDED;
        int i2 = jdpVar.l;
        Continuation continuation = null;
        ofy ofyVar = this.e;
        if (i2 == 0) {
            hzg.W(obj2);
            jdpVar.h = j;
            jdpVar.l = 1;
            ijc ijcVar = this.a;
            objK0 = ln1.K0((io6) ijcVar.c, new lv8(ijcVar, j, continuation, (byte) 2), jdpVar);
            if (objK0 != obj3) {
                j2 = j;
            }
            return obj3;
        }
        if (i2 == 1) {
            j2 = jdpVar.h;
            hzg.W(obj2);
            objK0 = obj2;
        } else {
            if (i2 == 2) {
                hzg.W(obj2);
                return obj2;
            }
            if (i2 != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j3 = jdpVar.h;
            hdpVar = jdpVar.i;
            hzg.W(obj2);
            obj = obj2;
            str = "Park ";
        }
        gdpVar = (gdp) obj;
        if (gdpVar instanceof bdp) {
            tfj.b(ofyVar.a(), "ParkDownloadsMetadataCacheManager", d6e.j(j3, str, " refresh failed, returning expired version of cache"), null, 12);
            return new cdp(hdpVar.b);
        }
        tfj.b(ofyVar.a(), "ParkDownloadsMetadataCacheManager", d6e.j(j3, str, " refresh successful"), null, 12);
        return gdpVar;
        if (!((Boolean) objK0).booleanValue()) {
            tfj.b(ofyVar.a(), "ParkDownloadsMetadataCacheManager", d6e.j(j2, "Park ", " is not a downloaded park, not attempting to cache"), null, 12);
            return fdp.a;
        }
        Long l = new Long(j2);
        ijc ijcVar2 = this.g;
        ijcVar2.q(l);
        hdp hdpVar2 = (hdp) ((HashMap) ijcVar2.b).get(l);
        if (hdpVar2 == null) {
            tfj.b(ofyVar.a(), "ParkDownloadsMetadataCacheManager", d6e.j(j2, str, " not in cache, attempting refresh"), null, 12);
            jdpVar.i = null;
            jdpVar.h = j2;
            jdpVar.l = 2;
            Object objA = a(j2, jdpVar);
            if (objA != obj3) {
                return objA;
            }
        } else {
            if (wu9.c(((duy) this.d).a(), hdpVar2.a) <= 0) {
                tfj.b(ofyVar.a(), "ParkDownloadsMetadataCacheManager", d6e.j(j2, str, " is in cache and up-to-date, returning"), null, 12);
                return new ddp(hdpVar2.b);
            }
            tfj.b(ofyVar.a(), "ParkDownloadsMetadataCacheManager", d6e.j(j2, str, " is in cache but expired, attempting refresh"), null, 12);
            jdpVar.i = hdpVar2;
            jdpVar.h = j2;
            jdpVar.l = 3;
            Object objA2 = a(j2, jdpVar);
            if (objA2 != obj3) {
                obj = objA2;
                hdpVar = hdpVar2;
                j3 = j2;
                gdpVar = (gdp) obj;
                if (gdpVar instanceof bdp) {
                    tfj.b(ofyVar.a(), "ParkDownloadsMetadataCacheManager", d6e.j(j3, str, " refresh failed, returning expired version of cache"), null, 12);
                    return new cdp(hdpVar.b);
                }
                tfj.b(ofyVar.a(), "ParkDownloadsMetadataCacheManager", d6e.j(j3, str, " refresh successful"), null, 12);
                return gdpVar;
            }
        }
        return obj3;
    }
}
