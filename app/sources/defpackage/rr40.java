package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rr40 extends tl40 {
    public final /* synthetic */ hs40 d;

    public rr40(hs40 hs40Var) {
        this.d = hs40Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        hs40 hs40Var = this.d;
        uhj.V(i, hs40Var.f);
        int i2 = i + i;
        Object obj = hs40Var.e[i2];
        Objects.requireNonNull(obj);
        Object obj2 = hs40Var.e[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // defpackage.zj40
    public final boolean n() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d.f;
    }
}
