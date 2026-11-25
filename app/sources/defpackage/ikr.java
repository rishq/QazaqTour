package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ikr extends okr implements zfh {
    @Override // defpackage.hw3
    public aeh computeReflected() {
        return tos.a.g(this);
    }

    @Override // defpackage.zfh
    public Object getDelegate() {
        return ((zfh) getReflected()).getDelegate();
    }

    @Override // defpackage.dgh
    public yfh getGetter() {
        return ((zfh) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return get();
    }
}
