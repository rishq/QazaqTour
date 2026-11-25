package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class jhl extends lhl implements nfh {
    @Override // defpackage.hw3
    public aeh computeReflected() {
        return tos.a.f(this);
    }

    @Override // defpackage.bgh
    public Object getDelegate(Object obj) {
        return ((nfh) getReflected()).getDelegate(obj);
    }

    @Override // defpackage.dgh
    public agh getGetter() {
        return ((nfh) getReflected()).getGetter();
    }

    @Override // defpackage.ofh
    public mfh getSetter() {
        return ((nfh) getReflected()).getSetter();
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }
}
