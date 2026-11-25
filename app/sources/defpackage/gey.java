package defpackage;

import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class gey {
    private final Feature[] zaa;
    private final boolean zab;
    private final int zac;

    public gey(Feature[] featureArr, boolean z, int i) {
        this.zaa = featureArr;
        boolean z2 = false;
        if (featureArr != null && z) {
            z2 = true;
        }
        this.zab = z2;
        this.zac = i;
    }

    public static <A extends mh1, ResultT> fey builder() {
        fey feyVar = new fey();
        feyVar.b = true;
        feyVar.d = (short) 0;
        return feyVar;
    }

    public abstract void doExecute(mh1 mh1Var, hey heyVar);

    public boolean shouldAutoResolveMissingFeatures() {
        return this.zab;
    }

    public final Feature[] zaa() {
        return this.zaa;
    }

    public final int zab() {
        return this.zac;
    }

    public gey() {
        this.zaa = null;
        this.zab = false;
        this.zac = 0;
    }
}
