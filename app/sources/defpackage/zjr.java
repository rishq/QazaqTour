package defpackage;

import com.typesafe.config.ConfigException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zjr {
    public static ccw a(ns5 ns5Var, Set set) {
        HashMap map = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            if (key instanceof String) {
                String str = (String) key;
                int iLastIndexOf = str.lastIndexOf(46);
                String strSubstring = iLastIndexOf < 0 ? str : str.substring(iLastIndexOf + 1);
                int iLastIndexOf2 = str.lastIndexOf(46);
                String strSubstring2 = iLastIndexOf2 < 0 ? null : str.substring(0, iLastIndexOf2);
                nqp nqpVar = new nqp(strSubstring, null);
                while (strSubstring2 != null) {
                    int iLastIndexOf3 = strSubstring2.lastIndexOf(46);
                    String strSubstring3 = iLastIndexOf3 < 0 ? strSubstring2 : strSubstring2.substring(iLastIndexOf3 + 1);
                    int iLastIndexOf4 = strSubstring2.lastIndexOf(46);
                    strSubstring2 = iLastIndexOf4 < 0 ? null : strSubstring2.substring(0, iLastIndexOf4);
                    nqpVar = new nqp(strSubstring3, nqpVar);
                }
                map.put(nqpVar, entry.getValue());
            }
        }
        return b(ns5Var, map, true);
    }

    public static ccw b(ns5 ns5Var, HashMap map, boolean z) {
        HashSet hashSet = new HashSet();
        HashSet<nqp> hashSet2 = new HashSet();
        for (nqp nqpVar : map.keySet()) {
            hashSet2.add(nqpVar);
            for (nqp nqpVarC = nqpVar.c(); nqpVarC != null; nqpVarC = nqpVarC.c()) {
                hashSet.add(nqpVarC);
            }
        }
        if (z) {
            hashSet2.removeAll(hashSet);
        } else {
            for (nqp nqpVar2 : hashSet2) {
                if (hashSet.contains(nqpVar2)) {
                    throw new ConfigException.BugOrBroken("In the map, path '" + nqpVar2.d() + "' occurs as both the parent object of a value and as a value. Because Map has no defined ordering, this is a broken situation.", null);
                }
            }
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            map3.put((nqp) it.next(), new HashMap());
        }
        for (nqp nqpVar3 : hashSet2) {
            nqp nqpVarC2 = nqpVar3.c();
            Map map4 = nqpVarC2 != null ? (Map) map3.get(nqpVarC2) : map2;
            nqp nqpVar4 = nqpVar3;
            while (true) {
                nqp nqpVar5 = nqpVar4.b;
                if (nqpVar5 == null) {
                    break;
                }
                nqpVar4 = nqpVar5;
            }
            String str = nqpVar4.a;
            Object obj = map.get(nqpVar3);
            w0l bt5Var = z ? obj instanceof String ? new bt5(ns5Var, (String) obj) : null : qr5.b(map.get(nqpVar3), ns5Var, r1e.KEYS_ARE_PATHS);
            if (bt5Var != null) {
                map4.put(str, bt5Var);
            }
        }
        ArrayList<nqp> arrayList = new ArrayList();
        arrayList.addAll(hashSet);
        Collections.sort(arrayList, new y0o((byte) 9));
        for (nqp nqpVar6 : arrayList) {
            Map map5 = (Map) map3.get(nqpVar6);
            nqp nqpVarC3 = nqpVar6.c();
            Map map6 = nqpVarC3 != null ? (Map) map3.get(nqpVarC3) : map2;
            ccw ccwVar = new ccw(ns5Var, map5, s9t.RESOLVED, false);
            while (true) {
                nqp nqpVar7 = nqpVar6.b;
                if (nqpVar7 != null) {
                    nqpVar6 = nqpVar7;
                }
            }
            map6.put(nqpVar6.a, ccwVar);
        }
        return new ccw(ns5Var, map2, s9t.RESOLVED, false);
    }
}
