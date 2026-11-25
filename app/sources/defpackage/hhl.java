package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class hhl extends lhl implements lfh {
    @Override // defpackage.hw3
    public final aeh computeReflected() {
        return tos.a.e(this);
    }

    @Override // defpackage.zfh
    public final Object getDelegate() {
        return ((lfh) getReflected()).getDelegate();
    }

    @Override // defpackage.dgh
    public final yfh getGetter() {
        return ((lfh) getReflected()).getGetter();
    }

    @Override // defpackage.ofh
    public final kfh getSetter() {
        return ((lfh) getReflected()).getSetter();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return get();
    }
}
