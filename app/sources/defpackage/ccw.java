package defpackage;

import com.typesafe.config.ConfigException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ccw extends e2 implements Serializable {
    public static final ccw g = Z(ecw.f("empty config"));
    public final Map d;
    public final boolean e;
    public final boolean f;

    public ccw(ns5 ns5Var, Map map, s9t s9tVar, boolean z) {
        super(ns5Var);
        if (map == null) {
            yll.n("creating config object with null map", null);
            throw null;
        }
        this.d = map;
        this.e = s9tVar == s9t.RESOLVED;
        this.f = z;
        if (s9tVar == s9t.b(map.values())) {
            return;
        }
        gww.k(this, "Wrong resolved status on ");
        throw null;
    }

    public static final ccw Z(ns5 ns5Var) {
        return ns5Var == null ? g : new ccw(ns5Var, Collections.EMPTY_MAP);
    }

    private Object writeReplace() throws ObjectStreamException {
        return new wmv(this);
    }

    @Override // defpackage.i2
    public final i2 A(e2 e2Var) {
        I();
        if (!(e2Var instanceof ccw)) {
            yll.n("should not be reached (merging non-SimpleConfigObject)", null);
            return null;
        }
        ccw ccwVar = (ccw) e2Var;
        Map map = ccwVar.d;
        HashMap map2 = new HashMap();
        HashSet<String> hashSet = new HashSet();
        Map map3 = this.d;
        hashSet.addAll(map3.keySet());
        hashSet.addAll(map.keySet());
        boolean z = true;
        boolean z2 = false;
        for (String str : hashSet) {
            i2 i2Var = (i2) map3.get(str);
            i2 i2VarF = (i2) map.get(str);
            if (i2Var != null) {
                i2VarF = i2VarF == null ? i2Var : i2Var.f(i2VarF);
            }
            map2.put(str, i2VarF);
            if (i2Var != i2VarF) {
                z2 = true;
            }
            if (i2VarF.J() == s9t.UNRESOLVED) {
                z = false;
            }
        }
        s9t s9tVarA = s9t.a(z);
        boolean z3 = ccwVar.f;
        if (z2) {
            return new ccw(e2.S(Arrays.asList(this, ccwVar)), map2, s9tVarA, z3);
        }
        return (s9tVarA == s9t.a(this.e) && z3 == this.f) ? this : new ccw(this.b, map3, s9tVarA, z3);
    }

    @Override // defpackage.i2
    public final i2 E(nqp nqpVar) {
        try {
            return a0(new xbw(nqpVar, (byte) 1));
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            yll.n("unexpected checked exception", e2);
            return null;
        }
    }

    @Override // defpackage.i2
    public final void F(StringBuilder sb, int i, boolean z, us5 us5Var) {
        Map map = this.d;
        if (map.isEmpty()) {
            sb.append("{}");
            return;
        }
        int i2 = i + 1;
        sb.append("{");
        String[] strArr = (String[]) map.keySet().toArray(new String[map.size()]);
        Arrays.sort(strArr, new bcw());
        int length = strArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i4 < length) {
            String str = strArr[i4];
            StringBuilder sb2 = sb;
            ((i2) map.get(str)).G(sb2, i2, false, str, us5Var);
            sb2.append(",");
            i4++;
            i3 = 1;
            sb = sb2;
        }
        StringBuilder sb3 = sb;
        sb3.setLength(sb3.length() - i3);
        sb3.append("}");
    }

    @Override // defpackage.i2
    public final s9t J() {
        return s9t.a(this.e);
    }

    @Override // defpackage.i2
    public final l9t K(o8t o8tVar, r9t r9tVar) throws h2 {
        if (s9t.a(this.e) == s9t.RESOLVED) {
            return new l9t(o8tVar, this);
        }
        try {
            hys hysVar = new hys(o8tVar, r9tVar.d(this));
            ccw ccwVarA0 = a0(hysVar);
            l9t l9tVar = new l9t((o8t) hysVar.d, ccwVarA0);
            if (ccwVarA0 instanceof e2) {
                return l9tVar;
            }
            throw new ConfigException.BugOrBroken("Expecting a resolve result to be an object, but it was " + ccwVarA0, null);
        } catch (h2 e) {
            throw e;
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception e3) {
            yll.n("unexpected checked exception", e3);
            return null;
        }
    }

    @Override // defpackage.i2
    public final i2 O() {
        if (this.f) {
            return this;
        }
        s9t s9tVarA = s9t.a(this.e);
        return new ccw(this.b, this.d, s9tVarA, true);
    }

    @Override // defpackage.e2
    public final i2 Q(String str) {
        return (i2) this.d.get(str);
    }

    @Override // defpackage.e2
    /* JADX INFO: renamed from: R */
    public final i2 get(Object obj) {
        return (i2) this.d.get(obj);
    }

    @Override // defpackage.e2
    public final e2 T(s9t s9tVar, ecw ecwVar) {
        return new ccw(ecwVar, this.d, s9tVar, this.f);
    }

    @Override // defpackage.e2
    public final e2 V(nqp nqpVar) {
        try {
            return a0(new xbw(nqpVar, (byte) 1));
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            yll.n("unexpected checked exception", e2);
            return null;
        }
    }

    public final ccw a0(f2 f2Var) {
        Map map = this.d;
        HashMap map2 = null;
        for (String str : map.keySet()) {
            i2 i2Var = (i2) map.get(str);
            i2 i2VarC = f2Var.c(i2Var, str);
            if (i2VarC != i2Var) {
                if (map2 == null) {
                    map2 = new HashMap();
                }
                map2.put(str, i2VarC);
            }
        }
        if (map2 == null) {
            return this;
        }
        HashMap map3 = new HashMap();
        boolean z = false;
        for (String str2 : map.keySet()) {
            if (map2.containsKey(str2)) {
                i2 i2Var2 = (i2) map2.get(str2);
                if (i2Var2 != null) {
                    map3.put(str2, i2Var2);
                    if (i2Var2.J() == s9t.UNRESOLVED) {
                        z = true;
                    }
                }
            } else {
                i2 i2Var3 = (i2) map.get(str2);
                map3.put(str2, i2Var3);
                if (i2Var3.J() == s9t.UNRESOLVED) {
                    z = true;
                }
            }
        }
        return new ccw(this.b, map3, z ? s9t.UNRESOLVED : s9t.RESOLVED, this.f);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.d.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.d.containsValue(obj);
    }

    @Override // defpackage.gt5
    public final Map d() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.d.entrySet()) {
            map.put(entry.getKey(), ((i2) entry.getValue()).d());
        }
        return map;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : this.d.entrySet()) {
            hashSet.add(new AbstractMap.SimpleImmutableEntry(entry.getKey(), entry.getValue()));
        }
        return hashSet;
    }

    @Override // defpackage.i2, java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        if (!(obj instanceof ms5)) {
            return false;
        }
        ms5 ms5Var = (ms5) obj;
        if (this == ms5Var) {
            return true;
        }
        Set<String> setKeySet = keySet();
        if (setKeySet.equals(ms5Var.keySet())) {
            for (String str : setKeySet) {
                if (!((gt5) get(str)).equals(ms5Var.get(str))) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.i2, java.util.List, java.util.Collection
    public final int hashCode() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(keySet());
        Collections.sort(arrayList);
        Iterator it = arrayList.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((gt5) get((String) it.next())).hashCode();
        }
        return ((arrayList.hashCode() + 41) * 41) + iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.d.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.d.keySet();
    }

    @Override // defpackage.ia6
    public final boolean n(i2 i2Var) {
        Map map = this.d;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            if (((i2) it.next()) == i2Var) {
                return true;
            }
        }
        for (w0l w0lVar : map.values()) {
            if ((w0lVar instanceof ia6) && ((ia6) w0lVar).n(i2Var)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ia6
    public final i2 p(i2 i2Var, i2 i2Var2) {
        HashMap map = new HashMap(this.d);
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() == i2Var) {
                if (i2Var2 != null) {
                    entry.setValue(i2Var2);
                } else {
                    map.remove(entry.getKey());
                }
                return new ccw(this.b, map, s9t.b(map.values()), this.f);
            }
        }
        p7t.k("SimpleConfigObject.replaceChild did not find ", i2Var, " in ", this);
        return null;
    }

    @Override // java.util.Map
    public final int size() {
        return this.d.size();
    }

    @Override // defpackage.i2
    public final boolean t(gt5 gt5Var) {
        return gt5Var instanceof ms5;
    }

    @Override // java.util.Map
    public final Collection values() {
        return new HashSet(this.d.values());
    }

    @Override // defpackage.i2
    public final boolean x() {
        return this.f;
    }

    public ccw(ns5 ns5Var, Map map) {
        this(ns5Var, map, s9t.b(map.values()), false);
    }
}
