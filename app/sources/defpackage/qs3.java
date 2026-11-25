package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qs3 extends ls3 implements Iterable {
    @Override // defpackage.ls3
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final qs3 clone() {
        return (qs3) super.clone();
    }

    @Override // defpackage.ls3, defpackage.ms3
    /* JADX INFO: renamed from: clone */
    public final Object d() {
        return (qs3) super.clone();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ps3 ps3Var = new ps3();
        ps3Var.c = 0;
        ps3Var.d = this;
        return ps3Var;
    }
}
