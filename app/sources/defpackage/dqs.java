package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dqs extends sfg {
    public final /* synthetic */ eqs d;

    public dqs(eqs eqsVar) {
        this.d = eqsVar;
    }

    @Override // java.util.List
    public final Object get(int i) {
        eqs eqsVar = this.d;
        ln1.z(i, eqsVar.g);
        Object[] objArr = eqsVar.f;
        int i2 = i * 2;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // defpackage.jfg
    public final boolean p() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d.g;
    }

    @Override // defpackage.sfg, defpackage.jfg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
