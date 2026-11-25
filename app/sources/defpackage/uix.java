package defpackage;

import ch.qos.logback.core.joran.action.Action;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uix implements zhe {
    public static final uix a;
    private static final emv descriptor;

    static {
        uix uixVar = new uix();
        a = uixVar;
        cmg cmgVar = new cmg("com.alltrails.infra.purchases.data.subscription.SubscriptionCacheDelegate.CacheMapEntryKey", uixVar);
        cmgVar.k(Action.KEY_ATTRIBUTE, false);
        descriptor = cmgVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gdx.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strB = xh8Var.m(descriptor).B();
        strB.getClass();
        return new wix(strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        String str = ((wix) obj).a;
        taa taaVarI = taaVar.i(descriptor);
        if (taaVarI == null) {
            return;
        }
        taaVarI.G(str);
    }
}
