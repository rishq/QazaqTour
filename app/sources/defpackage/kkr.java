package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class kkr extends okr implements bgh {
    @Override // defpackage.hw3
    public final aeh computeReflected() {
        return tos.a.h(this);
    }

    @Override // defpackage.bgh
    public final Object getDelegate(Object obj) {
        return ((bgh) getReflected()).getDelegate(obj);
    }

    @Override // defpackage.dgh
    public final agh getGetter() {
        return ((bgh) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }
}
