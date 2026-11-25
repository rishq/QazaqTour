package defpackage;

import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yn30 extends gey {
    public final /* synthetic */ fey a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn30(fey feyVar, Feature[] featureArr, boolean z, int i) {
        super(featureArr, z, i);
        this.a = feyVar;
    }

    @Override // defpackage.gey
    public final void doExecute(mh1 mh1Var, hey heyVar) {
        this.a.a.n(mh1Var, heyVar);
    }
}
