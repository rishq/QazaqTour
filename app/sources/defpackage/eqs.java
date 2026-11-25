package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class eqs extends cgg {
    public final transient xfg e;
    public final transient Object[] f;
    public final transient int g;

    public eqs(xfg xfgVar, Object[] objArr, int i) {
        this.e = xfgVar;
        this.f = objArr;
        this.g = i;
    }

    @Override // defpackage.jfg, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.e.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.jfg
    public final int f(int i, Object[] objArr) {
        return d().f(i, objArr);
    }

    @Override // defpackage.jfg
    public final boolean p() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: q */
    public final oc10 iterator() {
        return d().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.g;
    }

    @Override // defpackage.cgg
    public final sfg u() {
        return new dqs(this);
    }

    @Override // defpackage.cgg, defpackage.jfg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
